package com.github.andrews54757.tweakfork.gui.widgets;

//? if <1.20 {
/*
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawableHelper;
import net.minecraft.item.ItemStack;
//? if >=1.16 {
import net.minecraft.client.util.math.MatrixStack;
//? }

final class LegacyDraw {
    //? if >=1.16 {
    private final MatrixStack matrices;

    LegacyDraw(MatrixStack matrices) {
        this.matrices = matrices;
    }

    MatrixStack getMatrices() {
        return matrices;
    }
    //? }

    void fill(int left, int top, int right, int bottom, int color) {
        //? if >=1.16 {
        DrawableHelper.fill(matrices, left, top, right, bottom, color);
        //? } else {
        DrawableHelper.fill(left, top, right, bottom, color);
        //? }
    }

    void drawText(TextRenderer renderer, String text, int x, int y, int color, boolean shadow) {
        //? if >=1.16 {
        renderer.draw(matrices, text, x, y, color);
        //? } else {
        renderer.draw(text, x, y, color);
        //? }
    }

    void drawItem(ItemStack stack, int x, int y) {
        var renderer = MinecraftClient.getInstance().getItemRenderer();
        //? if >=1.19.4 {
        renderer.renderInGui(matrices, stack, x, y);
        //? } else if >=1.16 {
        renderer.renderInGui(stack, x, y);
        //? } else {
        renderer.renderGuiItem(stack, x, y);
        //? }
    }
}
*/
//? }
