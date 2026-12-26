package com.github.andrews54757.tweakfork.items;

import java.util.Comparator;

public final class ItemListSorter implements Comparator<ItemListEntry> {
    private final ItemList itemList;

    public ItemListSorter(ItemList itemList) {
        this.itemList = itemList;
    }

    @Override
    public int compare(ItemListEntry first, ItemListEntry second) {
        int order = switch (itemList.getSortCriteria()) {
            case NAME -> first.getItemName().compareTo(second.getItemName());
            case COUNT_TOTAL -> Integer.compare(first.getCountTotal(), second.getCountTotal());
            case COUNT_BOXES -> Integer.compare(first.getCountBoxes(), second.getCountBoxes());
            case COUNT_CONTAINERS -> Integer.compare(first.getCountContainers(), second.getCountContainers());
        };
        if (order == 0) {
            return first.getItemName().compareTo(second.getItemName());
        }
        return itemList.getSortInReverse() ? order : -order;
    }
}
