package com.github.andrews54757.tweakfork.items;

import com.github.andrews54757.tweakfork.ContainerScanner.ContainerEntry;
import com.github.andrews54757.tweakfork.ContainerScanner;
import com.github.andrews54757.tweakfork.Options;
import fi.dy.masa.malilib.util.InventoryUtils;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public final class ItemList {
    public static final ItemList INSTANCE = new ItemList();

    public enum SortCriteria {
        NAME, COUNT_TOTAL, COUNT_BOXES, COUNT_CONTAINERS
    }

    private final Map<Item, ItemListEntry> itemListAll = new HashMap<>();
    private final Set<Item> selectedItems = new HashSet<>();
    private SortCriteria sortCriteria = SortCriteria.COUNT_TOTAL;
    private boolean reverse;
    private long countTotal;
    private long countBoxes;
    private long countItemsInBoxes;
    private long scanCount;
    private long containerCount;

    private ItemList() {}

    public String getTitle() {
        return "Container Scanned Items";
    }

    public void clearSelected() {
        selectedItems.clear();
        rebuildOverlayData();
    }

    public boolean isEntrySelected(ItemListEntry entry) {
        return selectedItems.contains(entry.getItem());
    }

    public Collection<ItemListEntry> getItemsAll() {
        return itemListAll.values();
    }

    public void reCreateItemList() {
        itemListAll.clear();
        containerCount = ContainerScanner.CACHE.size();
        scanCount = 0;

        for (ContainerEntry container : ContainerScanner.CACHE.values()) {
            if (container.status != ContainerScanner.Status.SCANNED) {
                continue;
            }
            scanCount++;
            for (ItemStack stack : container.contentList) {
                if (stack.isEmpty()) {
                    continue;
                }
                if (stack.getItem() instanceof BlockItem block && block.getBlock() instanceof ShulkerBoxBlock
                        && InventoryUtils.shulkerBoxHasItems(stack)) {
                    countBoxContents(stack, container);
                }
                recordStack(stack, container);
            }
        }
        updateCounts();
    }

    private void countBoxContents(ItemStack box, ContainerEntry container) {
        // Several stacks of the same item in one box only count as one box.
        Set<Item> seen = new HashSet<>();
        for (ItemStack stack : InventoryUtils.getStoredItems(box)) {
            if (stack.isEmpty()) {
                continue;
            }
            ItemListEntry entry = recordStack(stack, container);
            entry.countItemsInBoxes += stack.getCount();
            if (seen.add(stack.getItem())) {
                entry.countBoxes++;
            }
        }
    }

    private ItemListEntry recordStack(ItemStack stack, ContainerEntry container) {
        ItemListEntry entry = itemListAll.computeIfAbsent(stack.getItem(), item -> new ItemListEntry(stack));
        entry.countTotal += stack.getCount();
        entry.containers.add(container);
        return entry;
    }

    public SortCriteria getSortCriteria() {
        return sortCriteria;
    }

    public boolean getSortInReverse() {
        return reverse;
    }

    public void setSortCriteria(SortCriteria criteria) {
        if (sortCriteria == criteria) {
            reverse = !reverse;
        } else {
            sortCriteria = criteria;
            reverse = criteria == SortCriteria.NAME;
        }
    }

    private void updateCounts() {
        countTotal = 0;
        countBoxes = 0;
        countItemsInBoxes = 0;

        for (ItemListEntry entry : getItemsAll()) {
            countTotal += entry.getCountTotal();
            countBoxes += entry.getCountBoxes();
            countItemsInBoxes += entry.getCountItemsInBoxes();
        }
    }

    public long getCountTotal() {
        return countTotal;
    }

    public long getCountBoxes() {
        return countBoxes;
    }

    public long getCountItemsInBoxes() {
        return countItemsInBoxes;
    }

    public boolean getScanToggle() {
        return Options.TWEAK_CONTAINER_SCAN.getBooleanValue();
    }

    public boolean getCountsRenderToggle() {
        return Options.TWEAK_CONTAINER_SCAN_COUNTS.getBooleanValue();
    }

    public long getItemTypesCountTotal() {
        return itemListAll.size();
    }

    public long getScanCount() {
        return scanCount;
    }

    public long getContainerCount() {
        return containerCount;
    }

    public void clearCache() {
        ContainerScanner.clearContainerScanCache();
        reCreateItemList();
    }

    public void toggleCountsRender() {
        Options.TWEAK_CONTAINER_SCAN_COUNTS.toggleBooleanValue();
    }

    public void toggleScan() {
        Options.TWEAK_CONTAINER_SCAN.toggleBooleanValue();
    }

    public void rebuildOverlayData() {
        HashSet<Long> positions = new HashSet<>();
        for (Item item : selectedItems) {
            ItemListEntry entry = itemListAll.get(item);
            if (entry == null) {
                continue;
            }
            for (ContainerEntry container : entry.containers) {
                positions.add(container.pos.asLong());
            }
        }
        ContainerScanner.setContainerOverlayData(positions);
    }

    public void toggleEntrySelection(ItemListEntry entry) {
        if (isEntrySelected(entry)) {
            selectedItems.remove(entry.getItem());
        } else {
            selectedItems.add(entry.getItem());
        }

        rebuildOverlayData();
    }
}
