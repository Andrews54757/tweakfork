package com.github.andrews54757.tweakfork;

//? if <1.21 {
/*
import com.mojang.blaze3d.systems.RenderSystem;
import fi.dy.masa.malilib.render.RenderUtils;
import fi.dy.masa.malilib.util.Color4f;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
//? if >=1.17 {
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.VertexFormat;
//? }
import net.minecraft.client.render.VertexFormats;

final class LegacyBoxes {
    static void draw(net.minecraft.util.math.BlockPos pos, Color4f color, boolean fill) {
        //? if <1.17 {
        RenderSystem.disableTexture();
        //? } else {
        RenderSystem.setShader(GameRenderer::getPositionColorProgram);
        //? }
        RenderSystem.lineWidth(fill ? 8 : 2);
        Tessellator tessellator = Tessellator.getInstance();
        BufferBuilder buffer = tessellator.getBuffer();
        buffer.begin(VertexFormat.DrawMode.DEBUG_LINES, VertexFormats.POSITION_COLOR);
        RenderUtils.drawBlockBoundingBoxOutlinesBatchedLines(pos, color, 0.001, buffer);
        tessellator.draw();
        if (fill) {
            buffer.begin(VertexFormat.DrawMode.QUADS, VertexFormats.POSITION_COLOR);
            RenderUtils.drawBlockBoundingBoxSidesBatchedQuads(pos, color, 0.002, buffer);
            tessellator.draw();
        }
        //? if <1.17 {
        RenderSystem.enableTexture();
        //? }
    }
}
*/
//? }
