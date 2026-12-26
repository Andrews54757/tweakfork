package com.github.andrews54757.tweakfork.gui.widgets;

import com.github.andrews54757.tweakfork.gui.GuiItemList;
import com.github.andrews54757.tweakfork.items.ItemListEntry;
import com.github.andrews54757.tweakfork.items.ItemListSorter;
import com.google.common.collect.ImmutableList;
import fi.dy.masa.malilib.gui.LeftRight;
import fi.dy.masa.malilib.gui.MaLiLibIcons;
import fi.dy.masa.malilib.gui.widgets.WidgetListBase;
import fi.dy.masa.malilib.gui.widgets.WidgetSearchBar;
import org.jetbrains.annotations.Nullable;
//? if >=1.21.11 {
/* import fi.dy.masa.malilib.render.GuiContext; */
//? } else if >=1.20 {
import net.minecraft.client.gui.DrawContext;
//? } else if >=1.16 {
/* import net.minecraft.client.util.math.MatrixStack; */
//? }
//? if >=1.19.3 {
import net.minecraft.registry.Registries;
//? }
import net.minecraft.util.Identifier;

import java.util.Collection;
import java.util.Comparator;
import java.util.List;

public final class WidgetListItemList extends WidgetListBase<ItemListEntry, WidgetItemListEntry> {
    private static int lastScrollbarPosition;

    private final GuiItemList gui;
    private final ItemListSorter sorter;
    private boolean scrollbarRestored;

    public WidgetListItemList(int x, int y, int width, int height, GuiItemList parent) {
        super(x, y, width, height, null);

        this.browserEntryHeight = 22;

        this.gui = parent;
        this.widgetSearchBar = new WidgetSearchBar(x + 2, y + 8, width - 16, 14, 0, MaLiLibIcons.SEARCH, LeftRight.RIGHT);
        //? if <26.4 {
        this.widgetSearchBar.setZLevel(1);
        //? }
        this.sorter = new ItemListSorter(parent.getItemList());
        this.shouldSortList = true;

        this.setParent(parent);
    }

    @Override
    //? if <1.16 {
    /* public void drawContents(int mouseX, int mouseY, float partialTicks) { */
    //? } else if <1.20 {
    /* public void drawContents(MatrixStack drawContext, int mouseX, int mouseY, float partialTicks) { */
    //? } else if >=26.4 {
    /* public void drawContents(GuiContext drawContext) { */
    //? } else if >=1.21.11 {
    /* public void drawContents(GuiContext drawContext, int mouseX, int mouseY, float partialTicks) { */
    //? } else {
    public void drawContents(DrawContext drawContext, int mouseX, int mouseY, float partialTicks) {
    //? }
        //? if >=26.4 {
        /* super.drawContents(drawContext); */
        //? } else if <1.16 {
        /* super.drawContents(mouseX, mouseY, partialTicks); */
        //? } else {
        super.drawContents(drawContext, mouseX, mouseY, partialTicks);
        //? }
        lastScrollbarPosition = this.scrollBar.getValue();
    }

    @Override
    protected void offsetSelectionOrScrollbar(int amount, boolean changeSelection) {
        super.offsetSelectionOrScrollbar(amount, changeSelection);
        lastScrollbarPosition = this.scrollBar.getValue();
    }

    @Override
    protected WidgetItemListEntry createHeaderWidget(int x, int y, int listIndexStart, int usableHeight, int usedHeight) {
        int height = this.browserEntryHeight;

        if ((usedHeight + height) > usableHeight) {
            return null;
        }

        return this.createListEntryWidget(x, y, listIndexStart, true, null);
    }

    @Override
    protected Collection<ItemListEntry> getAllEntries() {
        return this.gui.getItemList().getItemsAll();
    }

    @Override
    protected Comparator<ItemListEntry> getComparator() {
        return this.sorter;
    }

    @Override
    protected List<String> getEntryStringsForFilter(ItemListEntry entry) {

        //? if <1.19.3 {
        /* Identifier rl = net.minecraft.util.registry.Registry.ITEM.getId(entry.getItem()); */
        //? } else {
        Identifier rl = Registries.ITEM.getId(entry.getItem());
        //? }

        if (rl != null) {
            return ImmutableList.of(entry.getItemName().toLowerCase(), rl.toString().toLowerCase());
        } else {
            return ImmutableList.of(entry.getItemName().toLowerCase());
        }
    }

    @Override
    protected void refreshBrowserEntries() {
        super.refreshBrowserEntries();

        if (!this.scrollbarRestored && lastScrollbarPosition <= this.scrollBar.getMaxValue()) {
            this.scrollBar.setValue(lastScrollbarPosition);
            this.scrollbarRestored = true;
            this.reCreateListEntryWidgets();
        }
    }

    @Override
    protected WidgetItemListEntry createListEntryWidget(int x, int y, int listIndex, boolean isOdd,
            @Nullable ItemListEntry entry) {
        return new WidgetItemListEntry(x, y, this.browserEntryWidth, this.getBrowserEntryHeightFor(entry),
                isOdd, this.gui.getItemList(), entry, listIndex, this);
    }
}
