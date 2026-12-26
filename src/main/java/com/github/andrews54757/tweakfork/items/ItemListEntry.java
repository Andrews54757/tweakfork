package com.github.andrews54757.tweakfork.items;

import com.github.andrews54757.tweakfork.ContainerScanner.ContainerEntry;
//? if >=1.21.11 {
/* import fi.dy.masa.malilib.util.data.ItemType; */
//? } else {
import fi.dy.masa.malilib.util.ItemType;
//? }
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

import java.util.HashSet;

public final class ItemListEntry {
    private final ItemType item;
    final HashSet<ContainerEntry> containers = new HashSet<>();
    int countTotal;
    int countBoxes;
    int countItemsInBoxes;

    ItemListEntry(ItemStack stack) {
        this.item = new ItemType(stack, false, false);
    }

    public String getItemName() {
        //? if >=26.1 {
        /* return this.getItem().getName(getStack()).getString(); */
        //? } else {
        return this.getItem().getName().getString();
        //? }
    }

    public ItemStack getStack() {
        return this.item.getStack();
    }

    public Item getItem() {
        return this.getStack().getItem();
    }

    public int getCountTotal() {
        return countTotal;
    }

    @Override
    public int hashCode() {
        return item.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        return obj instanceof ItemListEntry other && item.equals(other.item);
    }

    public int getCountContainers() {
        return this.containers.size();
    }

    public int getCountBoxes() {
        return this.countBoxes;
    }

    public int getCountItemsInBoxes() {
        return this.countItemsInBoxes;
    }
}
