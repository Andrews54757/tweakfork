package com.github.andrews54757.tweakfork.gui.widgets;

import com.github.andrews54757.tweakfork.items.ItemList.SortCriteria;
import com.github.andrews54757.tweakfork.items.ItemList;
import com.github.andrews54757.tweakfork.items.ItemListEntry;
import fi.dy.masa.malilib.gui.GuiBase;
import fi.dy.masa.malilib.gui.MaLiLibIcons;
import fi.dy.masa.malilib.gui.widgets.WidgetListEntrySortable;
//? if <26.4 {
import fi.dy.masa.malilib.render.RenderUtils;
//? }
import fi.dy.masa.malilib.util.StringUtils;
import net.minecraft.client.MinecraftClient;
import org.jetbrains.annotations.Nullable;
//? if >=1.21.11 {
/* import fi.dy.masa.malilib.render.GuiContext; */
//? } else if >=1.20 {
import net.minecraft.client.gui.DrawContext;
//? }
//? if >=1.16 && <1.21.6 {
import net.minecraft.client.util.math.MatrixStack;
//? }
import net.minecraft.item.ItemStack;

import java.util.Collection;

public final class WidgetItemListEntry extends WidgetListEntrySortable<ItemListEntry> {
    private static final String[] HEADERS = new String[] {
            "tweakfork.gui.label.item_list.title.item",
            "tweakfork.gui.label.item_list.title.total",
            "tweakfork.gui.label.item_list.title.boxes",
            "tweakfork.gui.label.item_list.title.containers" };
    private static int maxNameLength;
    private static int maxCountLength1;
    private static int maxCountLength2;
    private static int maxCountLength3;

    private final ItemList itemList;
    private final WidgetListItemList listWidget;
    @Nullable private final ItemListEntry entry;
    @Nullable private final String header1;
    @Nullable private final String header2;
    @Nullable private final String header3;
    @Nullable private final String header4;
    private final String shulkerBoxAbbr;
    private final boolean isOdd;

    public WidgetItemListEntry(int x, int y, int width, int height, boolean isOdd,
            ItemList itemList, @Nullable ItemListEntry entry, int listIndex, WidgetListItemList listWidget) {
        super(x, y, width, height, entry, listIndex);

        this.columnCount = 4;
        this.entry = entry;
        this.isOdd = isOdd;
        this.listWidget = listWidget;
        this.itemList = itemList;

        this.shulkerBoxAbbr = StringUtils.translate("tweakfork.gui.label.item_list.abbr.shulker_box");

        if (this.entry != null) {
            this.header1 = null;
            this.header2 = null;
            this.header3 = null;
            this.header4 = null;
        } else {
            this.header1 = GuiBase.TXT_BOLD + StringUtils.translate(HEADERS[0]) + GuiBase.TXT_RST;
            this.header2 = GuiBase.TXT_BOLD + StringUtils.translate(HEADERS[1]) + GuiBase.TXT_RST;
            this.header3 = GuiBase.TXT_BOLD + StringUtils.translate(HEADERS[2]) + GuiBase.TXT_RST;
            this.header4 = GuiBase.TXT_BOLD + StringUtils.translate(HEADERS[3]) + GuiBase.TXT_RST;
        }
    }

    public static void setMaxNameLength(Collection<ItemListEntry> items) {
        maxNameLength   = StringUtils.getStringWidth(GuiBase.TXT_BOLD + StringUtils.translate(HEADERS[0]) + GuiBase.TXT_RST);
        maxCountLength1 = StringUtils.getStringWidth(GuiBase.TXT_BOLD + StringUtils.translate(HEADERS[1]) + GuiBase.TXT_RST);
        maxCountLength2 = StringUtils.getStringWidth(GuiBase.TXT_BOLD + StringUtils.translate(HEADERS[2]) + GuiBase.TXT_RST);
        maxCountLength3 = StringUtils.getStringWidth(GuiBase.TXT_BOLD + StringUtils.translate(HEADERS[3]) + GuiBase.TXT_RST);

        for (ItemListEntry entry : items) {
            int countTotal = entry.getCountTotal();
            int countBoxes = entry.getCountBoxes();
            int countContainer = entry.getCountContainers();

            maxNameLength   = Math.max(maxNameLength,   StringUtils.getStringWidth(entry.getItemName()));
            maxCountLength1 = Math.max(maxCountLength1, StringUtils.getStringWidth(String.valueOf(countTotal)));
            maxCountLength2 = Math.max(maxCountLength2, StringUtils.getStringWidth(String.valueOf(countBoxes)));
            maxCountLength3 = Math.max(maxCountLength3, StringUtils.getStringWidth(String.valueOf(countContainer)));
        }
    }

    @Override
    protected int getCurrentSortColumn() {
        return this.itemList.getSortCriteria().ordinal();
    }

    @Override
    protected boolean getSortInReverse() {
        return this.itemList.getSortInReverse();
    }

    @Override
    protected int getColumnPosX(int column) {
        int x1 = this.x + 4;
        int x2 = x1 + maxNameLength + 40; // item icon plus offset
        int x3 = x2 + maxCountLength1 + 20;
        int x4 = x3 + maxCountLength2 + 20;

        return switch (column) {
            case 1 -> x2;
            case 2 -> x3;
            case 3 -> x4;
            case 4 -> x4 + maxCountLength3 + 20;
            default -> x1;
        };
    }

    @Override
    //? if >=1.21.9 {
    /*
    protected boolean onMouseClickedImpl(net.minecraft.client.gui.Click click, boolean doubleClick) {
        int mouseX = (int) click.x(), mouseY = (int) click.y();
        if (super.onMouseClickedImpl(click, doubleClick)) {
    */
    //? } else {
    protected boolean onMouseClickedImpl(int mouseX, int mouseY, int mouseButton) {
        if (super.onMouseClickedImpl(mouseX, mouseY, mouseButton)) {
    //? }
            return true;
        }

        if (this.entry != null) {
            this.itemList.toggleEntrySelection(this.entry);
            return true;
        }

        int column = this.getMouseOverColumn(mouseX, mouseY);

        SortCriteria[] columns = SortCriteria.values();
        if (column < 0 || column >= columns.length) {
            return false;
        }
        this.itemList.setSortCriteria(columns[column]);
        this.listWidget.refreshEntries();

        return true;
    }

    @Override
    //? if <1.16 {
    /* public void render(int mouseX, int mouseY, boolean selected) { */
    //? } else if <1.20 {
    /* public void render(int mouseX, int mouseY, boolean selected, MatrixStack matrices) { */
    //? } else if >=26.4 {
    /* public void render(GuiContext drawContext, boolean selected) { */
    //? } else if >=1.21.11 {
    /* public void render(GuiContext drawContext, int mouseX, int mouseY, boolean selected) { */
    //? } else if >=1.21.6 {
    /* public void render(DrawContext drawContext, int mouseX, int mouseY, boolean selected) { */
    //? } else {
    public void render(int mouseX, int mouseY, boolean selected, DrawContext drawContext) {
    //? }
        //? if <1.16 {
        /* LegacyDraw drawContext = new LegacyDraw(); */
        //? } else if <1.20 {
        /* LegacyDraw drawContext = new LegacyDraw(matrices); */
        //? } else if >=26.4 {
        /* int mouseX = drawContext.mouseX(), mouseY = drawContext.mouseY(); */
        //? }
        if (this.entry != null) {
            selected = this.itemList.isEntrySelected(this.entry);
        }

        if (this.header1 == null && (selected || this.isMouseOver(mouseX, mouseY))) {
            drawContext.fill(this.x, this.y, this.x + this.width, this.y + this.height, 0xA0707070);
        } else if (this.isOdd) {
            drawContext.fill(this.x, this.y, this.x + this.width, this.y + this.height, 0xA0101010);
        } else {
            drawContext.fill(this.x, this.y, this.x + this.width, this.y + this.height, 0xA0303030);
        }

        int x1 = this.getColumnPosX(0);
        int x2 = this.getColumnPosX(1);
        int x3 = this.getColumnPosX(2);
        int x4 = this.getColumnPosX(3);
        int y = this.y + 7;
        int color = 0xFFFFFFFF;

        var font = MinecraftClient.getInstance().textRenderer;
        if (this.header1 != null) {
            if (!this.listWidget.getSearchBarWidget().isSearchOpen()) {
                drawContext.drawText(font, this.header1, x1, y, color, false);
                drawContext.drawText(font, this.header2, x2, y, color, false);
                drawContext.drawText(font, this.header3, x3, y, color, false);
                drawContext.drawText(font, this.header4, x4, y, color, false);

                //? if >=1.21.6 {
                /* this.renderColumnHeader(drawContext, mouseX, mouseY, MaLiLibIcons.ARROW_DOWN, MaLiLibIcons.ARROW_UP); */
                //? } else if <1.21.2 {
                /* this.renderColumnHeader(mouseX, mouseY, MaLiLibIcons.ARROW_DOWN, MaLiLibIcons.ARROW_UP); */
                //? } else {
                this.renderColumnHeader(mouseX, mouseY, MaLiLibIcons.ARROW_DOWN, MaLiLibIcons.ARROW_UP, drawContext);
                //? }
            }
        } else if (this.entry != null) {
            int countTotal = this.entry.getCountTotal();
            int countBoxes = this.entry.getCountBoxes();
            int countContainers = this.entry.getCountContainers();
            drawContext.drawText(font, this.entry.getItemName(), x1 + 20, y, color, false);
            drawContext.drawText(font, String.valueOf(countTotal), x2, y, color, false);
            drawContext.drawText(font, String.valueOf(countBoxes), x3, y, color, false);
            drawContext.drawText(font, String.valueOf(countContainers), x4, y, color, false);

            y = this.y + 3;
            drawContext.fill(x1, y, x1 + 16, y + 16, 0x20FFFFFF);
            drawContext.drawItem(this.entry.getStack(), x1, y);

            //? if <1.16 {
            /* super.render(mouseX, mouseY, selected); */
            //? } else if <1.20 {
            /* super.render(mouseX, mouseY, selected, matrices); */
            //? } else if >=26.4 {
            /* super.render(drawContext, selected); */
            //? } else if >=1.21.6 {
            /* super.render(drawContext, mouseX, mouseY, selected); */
            //? } else {
            super.render(mouseX, mouseY, selected, drawContext);
            //? }
        }
    }

    @Override
    //? if <1.16 {
    /* public void postRenderHovered(int mouseX, int mouseY, boolean selected) { */
    //? } else if <1.20 {
    /* public void postRenderHovered(int mouseX, int mouseY, boolean selected, MatrixStack matrices) { */
    //? } else if >=26.4 {
    /* public void postRenderHovered(GuiContext drawContext, boolean selected) { */
    //? } else if >=1.21.11 {
    /* public void postRenderHovered(GuiContext drawContext, int mouseX, int mouseY, boolean selected) { */
    //? } else if >=1.21.6 {
    /* public void postRenderHovered(DrawContext drawContext, int mouseX, int mouseY, boolean selected) { */
    //? } else {
    public void postRenderHovered(int mouseX, int mouseY, boolean selected, DrawContext drawContext) {
    //? }
        //? if <1.16 {
        /* LegacyDraw drawContext = new LegacyDraw(); */
        //? } else if <1.20 {
        /* LegacyDraw drawContext = new LegacyDraw(matrices); */
        //? } else if >=26.4 {
        /* int mouseX = drawContext.mouseX(), mouseY = drawContext.mouseY(); */
        //? }
        if (this.entry != null) {
            //? if >=1.16 && <1.21.6 {
            MatrixStack matrixStack = drawContext.getMatrices();
            matrixStack.push();
            matrixStack.translate(0, 0, 200);
            //? }

            String header1 = GuiBase.TXT_BOLD + StringUtils.translate(HEADERS[0]);
            String header2 = GuiBase.TXT_BOLD + StringUtils.translate(HEADERS[1]);
            String header3 = GuiBase.TXT_BOLD + StringUtils.translate(HEADERS[2]);

            ItemStack stack = this.entry.getStack();
            String stackName = stack.getName().getString();
            int total = this.entry.getCountTotal();
            int boxes = this.entry.getCountBoxes();
            String strCountTotal = this.getFormattedCountString(total, stack.getMaxCount());
            String strCountBoxes = boxes + " boxes containing " + entry.getCountItemsInBoxes() + " items";

            int w1 = Math.max(this.getStringWidth(header1),
                    Math.max(this.getStringWidth(header2), this.getStringWidth(header3)));
            int w2 = Math.max(this.getStringWidth(stackName) + 20,
                    Math.max(this.getStringWidth(strCountTotal), this.getStringWidth(strCountBoxes)));
            int totalWidth = w1 + w2 + 60;

            int x = mouseX + 10;
            int y = mouseY - 10;

            if (x + totalWidth - 20 >= this.width) {
                x -= totalWidth + 20;
            }

            int x1 = x + 10;
            int x2 = x1 + w1 + 20;

            //? if >=26.4 {
            /* drawContext.drawOutlinedBox(x, y, totalWidth, 60, 0xFF000000, GuiBase.COLOR_HORIZONTAL_BAR); */
            //? } else if >=1.21.6 {
            /* RenderUtils.drawOutlinedBox(drawContext, x, y, totalWidth, 60, 0xFF000000, GuiBase.COLOR_HORIZONTAL_BAR); */
            //? } else {
            RenderUtils.drawOutlinedBox(x, y, totalWidth, 60, 0xFF000000, GuiBase.COLOR_HORIZONTAL_BAR);
            //? }
            y += 6;
            int y1 = y;
            y += 4;

            var font = MinecraftClient.getInstance().textRenderer;
            drawContext.drawText(font, header1, x1, y, 0xFFFFFFFF, false);
            drawContext.drawText(font, stackName, x2 + 20, y, 0xFFFFFFFF, false);
            y += 16;

            drawContext.drawText(font, header2, x1, y, 0xFFFFFFFF, false);
            drawContext.drawText(font, strCountTotal, x2, y, 0xFFFFFFFF, false);
            y += 16;

            drawContext.drawText(font, header3, x1, y, 0xFFFFFFFF, false);
            drawContext.drawText(font, strCountBoxes, x2, y, 0xFFFFFFFF, false);

            drawContext.fill(x2, y1, x2 + 16, y1 + 16, 0x20FFFFFF); // light background for the item

            drawContext.drawItem(stack, x2, y1);

            //? if >=1.16 && <1.21.6 {
            matrixStack.pop();
            //? }
        }
    }

    private String getFormattedCountString(int total, int maxStackSize) {
        if (total <= maxStackSize) {
            return Integer.toString(total);
        }

        double boxes = total / (27.0 * maxStackSize);
        if (maxStackSize == 1) {
            return String.format("%d = %.2f %s", total, boxes, shulkerBoxAbbr);
        }

        int stacks = total / maxStackSize;
        int remainder = total % maxStackSize;
        if (remainder == 0) {
            return String.format("%d = %d x %d = %.2f %s", total, stacks, maxStackSize, boxes, shulkerBoxAbbr);
        }
        return String.format("%d = %d x %d + %d = %.2f %s",
                total, stacks, maxStackSize, remainder, boxes, shulkerBoxAbbr);
    }
}
