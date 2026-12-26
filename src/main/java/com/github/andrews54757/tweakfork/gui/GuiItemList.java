package com.github.andrews54757.tweakfork.gui;

import com.github.andrews54757.tweakfork.gui.widgets.WidgetItemListEntry;
import com.github.andrews54757.tweakfork.gui.widgets.WidgetListItemList;
import com.github.andrews54757.tweakfork.items.ItemList;
import com.github.andrews54757.tweakfork.items.ItemListEntry;
import com.github.andrews54757.tweakfork.items.ItemListSorter;
import fi.dy.masa.malilib.data.DataDump;
//? if <26.4 {
import fi.dy.masa.malilib.gui.GuiBase;
//? }
import fi.dy.masa.malilib.gui.GuiListBase;
import fi.dy.masa.malilib.gui.Message.MessageType;
import fi.dy.masa.malilib.gui.button.ButtonGeneric;
import fi.dy.masa.malilib.gui.button.ButtonOnOff;
import fi.dy.masa.malilib.util.FileUtils;
import fi.dy.masa.malilib.util.StringUtils;

//? if >=1.21 {
import java.nio.file.Path;
//? }
import java.util.ArrayList;
import java.util.List;

public final class GuiItemList extends GuiListBase<ItemListEntry, WidgetItemListEntry, WidgetListItemList> {
    public static final GuiItemList INSTANCE = new GuiItemList(ItemList.INSTANCE);

    private final ItemList itemList;

    public GuiItemList(ItemList itemList) {
        super(10, 44);

        this.itemList = itemList;
        this.title = this.itemList.getTitle();
        this.useTitleHierarchy = false;

        WidgetItemListEntry.setMaxNameLength(itemList.getItemsAll());
    }

    @Override
    protected int getBrowserWidth() {
        return this.width - 20;
    }

    @Override
    protected int getBrowserHeight() {
        return this.height - 80;
    }

    @Override
    public void initGui() {
        this.itemList.reCreateItemList();
        WidgetItemListEntry.setMaxNameLength(itemList.getItemsAll());
        super.initGui();

        int x = 12;
        int y = 24;

        int gap = 1;

        x += this.createButtonOnOff(x, y, -1, this.itemList.getScanToggle(), ButtonType.SCAN_TOGGLE) + gap;
        x += this.createButtonOnOff(x, y, -1, this.itemList.getCountsRenderToggle(),
                ButtonType.RENDER_COUNTS_TOGGLE) + gap;
        x += this.createButton(x, y, -1, ButtonType.CLEAR_SELECTED) + gap;
        x += this.createButton(x, y, -1, ButtonType.CLEAR_CACHE) + gap;
        this.createButton(x, y, -1, ButtonType.WRITE_TO_FILE);

        long itemCount = this.itemList.getCountTotal();
        long itemTypesCount = this.itemList.getItemTypesCountTotal();

        long blocksScanned = this.itemList.getScanCount();
        long containerCount = this.itemList.getContainerCount();

        String str = String.format("%d Items, %d Types. Scanned %d / %d",
                itemCount, itemTypesCount, blocksScanned, containerCount);
        int w = this.getStringWidth(str);
        this.addLabel(12, this.height - 36, w, 12, 0xFFFFFFFF, str);
    }

    private int createButton(int x, int y, int width, ButtonType type) {
        String label = type.getDisplayName();

        ButtonGeneric button = new ButtonGeneric(x, y, width, 20, label);

        if (type == ButtonType.WRITE_TO_FILE) {
            button.setHoverStrings("tweakfork.gui.button.hover.item_list.write_hold_shift_for_csv");
        }

        this.addButton(button, (btn, mouseButton) -> handleClick(type));

        return button.getWidth();
    }

    private int createButtonOnOff(int x, int y, int width, boolean isCurrentlyOn, ButtonType type) {
        ButtonOnOff button = new ButtonOnOff(x, y, width, false, type.getTranslationKey(), isCurrentlyOn);
        this.addButton(button, (btn, mouseButton) -> handleClick(type));
        return button.getWidth();
    }

    public ItemList getItemList() {
        return this.itemList;
    }

    @Override
    protected WidgetListItemList createListWidget(int listX, int listY) {
        return new WidgetListItemList(listX, listY, this.getBrowserWidth(), this.getBrowserHeight(), this);
    }

    public static DataDump getItemListDump(ItemList itemList, boolean csv) {
        DataDump dump = new DataDump(4, csv ? DataDump.Format.CSV : DataDump.Format.ASCII);

        List<ItemListEntry> list = new ArrayList<>(itemList.getItemsAll());
        list.sort(new ItemListSorter(itemList));

        for (ItemListEntry entry : list) {
            int total = entry.getCountTotal();
            int boxes = entry.getCountBoxes();
            int containers = entry.getCountContainers();
            dump.addData(entry.getItemName(), String.valueOf(total), String.valueOf(boxes), String.valueOf(containers));
        }

        dump.addTitle("Item", "Total", "Boxes", "Containers");
        dump.addHeader(itemList.getTitle());
        dump.setColumnProperties(1, DataDump.Alignment.RIGHT, true); // total
        dump.setColumnProperties(2, DataDump.Alignment.RIGHT, true); // boxes
        dump.setColumnProperties(3, DataDump.Alignment.RIGHT, true); // containers
        dump.setSort(false);
        dump.setUseColumnSeparator(true);

        return dump;
    }

    private boolean handleClick(ButtonType type) {
        switch (type) {
            case SCAN_TOGGLE -> itemList.toggleScan();
            case RENDER_COUNTS_TOGGLE -> itemList.toggleCountsRender();
            case CLEAR_SELECTED -> itemList.clearSelected();
            case CLEAR_CACHE -> {
                itemList.clearCache();
                this.addMessage(MessageType.SUCCESS, 3000, "tweakfork.message.cache_cleared");
            }
            case WRITE_TO_FILE -> writeToFile();
        }
        this.initGui();
        return true;
    }

    private void writeToFile() {
        //? if <1.21 {
        /* java.io.File dir = new java.io.File(FileUtils.getConfigDirectory(), "tweakfork"); */
        //? } else if >=1.21.11 {
        /* Path dir = FileUtils.getConfigDirectory().resolve("tweakfork"); */
        //? } else {
        Path dir = FileUtils.getConfigDirectoryAsPath().resolve("tweakfork");
        //? }
        //? if >=26.4 {
        /* boolean csv = fi.dy.masa.malilib.util.input.InputUtils.isShiftDown(); */
        //? } else {
        boolean csv = GuiBase.isShiftDown();
        //? }
        String ext = csv ? ".csv" : ".txt";
        var file = DataDump.dumpDataToFile(dir, "item_list", ext, getItemListDump(itemList, csv).getLines());

        if (file != null) {
            String key = "tweakfork.message.item_list_written_to_file";
            //? if <1.21 {
            /* this.addMessage(MessageType.SUCCESS, key, file.getName()); */
            //? } else {
            this.addMessage(MessageType.SUCCESS, key, file.getFileName().toString());
            //? }
            StringUtils.sendOpenFileChatMessage(this.mc.player, key, file);
        }
    }

    private enum ButtonType {
        CLEAR_SELECTED("tweakfork.gui.button.item_list.clear_selected"),
        CLEAR_CACHE("tweakfork.gui.button.item_list.clear_cache"),
        WRITE_TO_FILE("tweakfork.gui.button.item_list.write_to_file"),
        SCAN_TOGGLE("tweakfork.gui.button.item_list.scan_toggle"),
        RENDER_COUNTS_TOGGLE("tweakfork.gui.button.item_list.render_counts_toggle");

        private final String translationKey;

        ButtonType(String translationKey) {
            this.translationKey = translationKey;
        }

        public String getTranslationKey() {
            return this.translationKey;
        }

        public String getDisplayName(Object... args) {
            return StringUtils.translate(this.translationKey, args);
        }
    }

    public void onSelectionChange(ItemListEntry entry) {
        if (entry == null) {
            return;
        }

        this.itemList.toggleEntrySelection(entry);
    }
}
