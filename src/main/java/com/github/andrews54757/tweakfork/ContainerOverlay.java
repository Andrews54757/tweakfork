package com.github.andrews54757.tweakfork;

import com.github.andrews54757.tweakfork.ContainerScanner.ContainerEntry;
import fi.dy.masa.malilib.interfaces.IRenderer;
//? if >=1.21.5 {
/*
import fi.dy.masa.malilib.render.RenderUtils;
import fi.dy.masa.malilib.util.data.Color4f;
*/
//? } else {
import com.mojang.blaze3d.systems.RenderSystem;
import fi.dy.masa.malilib.util.Color4f;
import fi.dy.masa.tweakeroo.renderer.RenderUtils;
//? }
//? if >=1.21 {
import fi.dy.masa.tweakeroo.util.MiscUtils;
//? }
import net.minecraft.client.MinecraftClient;
//? if <26.2 {
import net.minecraft.client.render.Camera;
//? }
//? if >=1.19.4 && <26.2 {
import net.minecraft.client.font.TextRenderer.TextLayerType;
//? }
//? if >=1.15 && <26.2 {
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.math.MatrixStack;
//? }
import net.minecraft.util.Formatting;
import net.minecraft.util.math.BlockPos;
//? if >=1.17 && <26.1 {
import org.joml.Matrix4f;
//? }

// Tweakeroo 0.23.6's outline and area renderers still require MaLiLib's legacy Color4f.
@SuppressWarnings("deprecation")
final class ContainerOverlay implements IRenderer {
    private static final Color4f SEARCH = new Color4f(0.9f, 0f, 0.7f, 0.25f);
    private static final Color4f UNKNOWN = new Color4f(0.1f, 0.7f, 0.1f, 0.25f);
    private static final Color4f BLOCKED = new Color4f(0.7f, 0.1f, 0.1f, 0.25f);
    private static final Color4f WAITING = new Color4f(1f, 0.0625f, 1f);

    static boolean showOutlines() {
        return (Options.TWEAK_CONTAINER_SCAN_COUNTS.getBooleanValue() || Options.TWEAK_CONTAINER_SCAN.getBooleanValue())
                && !Options.DISABLE_CONTAINER_SCAN_OUTLINES.getBooleanValue();
    }

    @Override
    //? if >=26.1 {
    /*
    public void onRenderWorldLast(com.mojang.blaze3d.pipeline.RenderTarget fb,
            //? if <26.3 {
            org.joml.Matrix4fc modelView,
            //? }
            net.minecraft.client.renderer.state.level.CameraRenderState cameraState,
            net.minecraft.client.renderer.culling.Frustum frustum, net.minecraft.client.renderer.RenderBuffers buffers,
            com.mojang.blaze3d.buffers.GpuBufferSlice terrainFog, org.joml.Vector4f fogColor,
            net.minecraft.util.profiling.ProfilerFiller profiler) {
    */
    //? } else if <1.15 {
    /* public void onRenderWorldLast(float delta) { */
    //? } else if <1.17 {
    /* public void onRenderWorldLast(float delta, MatrixStack matrices) { */
    //? } else if <1.20.5 {
    /* public void onRenderWorldLast(MatrixStack matrices, Matrix4f projection) { */
    //? } else {
    public void onRenderWorldLast(Matrix4f position, Matrix4f projection) {
    //? }
        MinecraftClient mc = MinecraftClient.getInstance();
        boolean counts = Options.TWEAK_CONTAINER_SCAN_COUNTS.getBooleanValue();
        boolean outlines = showOutlines();
        //? if <1.21 {
        /* boolean selection = Options.AREA.getBooleanValue() || Options.OUTLINE.getBooleanValue(); */
        //? } else {
        boolean selection = false;
        //? }
        if (mc.player == null || (!selection && !counts && !outlines && ContainerScanner.highlighted.isEmpty())) {
            return;
        }
        //? if <1.21.5 {
        //? if >=1.20.5 {
        RenderSystem.getModelViewStack().pushMatrix();
        //? }
        try {
            fi.dy.masa.malilib.render.RenderUtils.setupBlend();
            RenderSystem.disableDepthTest();
            RenderSystem.depthMask(false);
        //? }
            //? if <1.21 {
            /*
            if (selection) {
                for (long pos : LegacySelection.outlines(true)) {
                    LegacyBoxes.draw(BlockPos.fromLong(pos), UNKNOWN, false);
                }
                for (long pos : LegacySelection.outlines(false)) {
                    LegacyBoxes.draw(BlockPos.fromLong(pos), BLOCKED, false);
                }
                if (Options.AREA.getBooleanValue()) {
                    if (LegacySelection.first != null) {
                        LegacyBoxes.draw(LegacySelection.first, UNKNOWN, true);
                    }
                    if (LegacySelection.second != null) {
                        LegacyBoxes.draw(LegacySelection.second, BLOCKED, true);
                    }
                }
            }
            */
            //? }
            if (outlines) {
                for (ContainerEntry entry : ContainerScanner.CACHE.values()) {
                    Color4f color = switch (entry.status) {
                        case SCANNED -> null;
                        case BLOCKED -> BLOCKED;
                        case UNKNOWN -> UNKNOWN;
                        case WAITING -> WAITING;
                    };
                    if (color == null) {
                        continue;
                    }
                    //? if >=1.21.5 {
                    /* RenderUtils.renderBlockOutline(entry.pos, 0.001f, 2, color, true); */
                    //? } else if <1.21 {
                    /* LegacyBoxes.draw(entry.pos, color, false); */
                    //? } else {
                    RenderUtils.renderBlockOutline(entry.pos, 0.001f, 2, color, mc);
                    //? }
                }
            }
            for (long key : ContainerScanner.highlighted) {
                BlockPos pos = BlockPos.fromLong(key);
                //? if >=26.1 {
                /*
                RenderUtils.renderBlockOutline(pos, 0.001f, 8, SEARCH, true);
                RenderUtils.renderAreaSides(pos, pos, SEARCH, false);
                */
                //? } else if >=1.21.5 {
                /*
                RenderUtils.renderBlockOutline(pos, 0.001f, 8, SEARCH, true);
                RenderUtils.renderAreaSides(pos, pos, SEARCH, position, false);
                */
                //? } else if <1.21 {
                /* LegacyBoxes.draw(pos, SEARCH, true); */
                //? } else {
                RenderUtils.renderBlockOutline(pos, 0.001f, 8, SEARCH, mc);
                RenderUtils.renderAreaSides(pos, pos, SEARCH, position, mc);
                //? }
            }
            //? if <26.2 {
            if (counts) {
                renderContainerBoxesInfo(ContainerOverlay::drawString);
                //? if >=1.15 {
                mc.getBufferBuilders().getEntityVertexConsumers().draw();
                //? }
            }
            //? }
        //? if <1.21.5 {
        } finally {
            RenderSystem.lineWidth(1);
            RenderSystem.depthMask(true);
            RenderSystem.enableDepthTest();
            RenderSystem.disableBlend();
            //? if >=1.20.5 {
            RenderSystem.getModelViewStack().popMatrix();
            //? }
        }
        //? }
    }

    //? if >=26.2 {
    /*
    @Override
    public void onExtractGuiOverlayPost(fi.dy.masa.malilib.render.GuiContext ctx, float ticks,
                                        net.minecraft.util.profiling.ProfilerFiller profiler) {
        if (!Options.TWEAK_CONTAINER_SCAN_COUNTS.getBooleanValue() || MinecraftClient.getInstance().player == null) {
            return;
        }
        renderContainerBoxesInfo((text, pos, color, line) -> {
            var client = MinecraftClient.getInstance();
            var center = net.minecraft.world.phys.Vec3.atCenterOf(pos);
            if (client.player.distanceToSqr(center) > 256 * 256) {
                return;
            }
            var point = client.gameRenderer.projectPointToScreen(center);
            if (!(point.z > 0 && point.z <= 1)) {
                return;
            }
            int x = (int) ((1 + point.x) * ctx.guiWidth() - client.font.width(text)) / 2;
            int y = (int) ((1 - point.y) * ctx.guiHeight() / 2 + client.font.lineHeight * (-0.5F + 1.25F * line));
            drawHud(ctx, text, x, y, color);
        });
    }

    private static void drawHud(fi.dy.masa.malilib.render.GuiContext ctx, String text, int x, int y, int color) {
        ctx.drawString(MinecraftClient.getInstance().font, text, x, y, color, false);
    }
    */
    //? }

    private interface Label {
        void draw(String text, BlockPos pos, int color, float line);
    }

    private static void renderContainerBoxesInfo(Label label) {
        MinecraftClient mc = MinecraftClient.getInstance();
        int minItems = Options.CONTAINER_SCAN_MIN_ITEMS.getIntegerValue();
        int minTypes = Options.CONTAINER_SCAN_MIN_TYPES.getIntegerValue();

        for (ContainerEntry entry : ContainerScanner.CACHE.values()) {
            if (entry.status != ContainerScanner.Status.SCANNED) {
                continue;
            }

            boolean dim = entry.itemCount < minItems || entry.typeCount < minTypes;
            if (dim && !isNearby(mc, entry.pos)) {
                continue;
            }

            int color = dim ? 0x30FFFFFF : 0xFFFFAA00;
            if (dim && entry.itemCount == 0) {
                label.draw("Empty", entry.pos, color, -0.5F);
                continue;
            }
            String fullIndicator = dim ? " •" : Formatting.GREEN + " •";
            label.draw(entry.itemCount + " items" + (entry.isFull ? fullIndicator : ""), entry.pos, color, -0.5F);
            label.draw(entry.typeCount + " types" + (entry.areSlotsCovered ? fullIndicator : ""), entry.pos, color, 0.5F);
        }
    }

    private static boolean isNearby(MinecraftClient mc, BlockPos pos) {
        //? if <1.21 {
        /* return LegacySelection.isInReach(pos, mc.player, 10); */
        //? } else {
        return MiscUtils.isInReach(pos, mc.player, 10);
        //? }
    }

    //? if <26.2 {
    private static void drawString(String text,
            BlockPos pos, int color, float line) {

        MinecraftClient client = MinecraftClient.getInstance();
        //? if >=1.15 {
        MatrixStack matrixStack = new MatrixStack();
        VertexConsumerProvider.Immediate consumer = client.getBufferBuilders().getEntityVertexConsumers();
        //? }

        Camera camera = client.gameRenderer.getCamera();
        double MAX_RENDER_DISTANCE = 256.0D;
        float FONT_SIZE = 0.02f;

        if (camera.isReady() && client.player != null) {
            double x = (double) pos.getX() + 0.5D;
            double y = (double) pos.getY() + 0.5D;
            double z = (double) pos.getZ() + 0.5D;
            if (client.player.squaredDistanceTo(x, y, z) > MAX_RENDER_DISTANCE * MAX_RENDER_DISTANCE) {
                return;
            }
            //? if >=1.21.11 {
            /*
            double camX = camera.getCameraPos().x;
            double camY = camera.getCameraPos().y;
            double camZ = camera.getCameraPos().z;
            */
            //? } else {
            double camX = camera.getPos().x;
            double camY = camera.getPos().y;
            double camZ = camera.getPos().z;
            //? }

            //? if <1.15 {
            /*
            org.lwjgl.opengl.GL11.glPushMatrix();
            org.lwjgl.opengl.GL11.glTranslated(x - camX, y - camY, z - camZ);
            org.lwjgl.opengl.GL11.glRotatef(-camera.getYaw(), 0, 1, 0);
            org.lwjgl.opengl.GL11.glRotatef(camera.getPitch(), 1, 0, 0);
            org.lwjgl.opengl.GL11.glScalef(-FONT_SIZE, -FONT_SIZE, FONT_SIZE);
            */
            //? } else {
            matrixStack.push();
            matrixStack.translate((float) (x - camX), (float) (y - camY), (float) (z - camZ));
            matrixStack.multiply(camera.getRotation());
            matrixStack.scale(FONT_SIZE, -FONT_SIZE, FONT_SIZE);
            //? }

            //? if <1.16 {
            /* float renderX = -client.textRenderer.getStringWidth(text) * 0.5F; */
            //? } else {
            float renderX = -client.textRenderer.getWidth(text) * 0.5F;
            //? }
            float renderY = client.textRenderer.fontHeight * (-0.5F + 1.25F * line);

            //? if <1.15 {
            /*
            client.textRenderer.draw(text, renderX, renderY, color);
            org.lwjgl.opengl.GL11.glPopMatrix();
            */
            //? } else if <1.19.4 {
            /*
            client.textRenderer.draw(text, renderX, renderY, color, false, matrixStack.peek().getPositionMatrix(), consumer,
                    true, 0, 0xF000F0);
            matrixStack.pop();
            */
            //? } else {
            client.textRenderer.draw(text, renderX, renderY, color, false, matrixStack.peek().getPositionMatrix(), consumer,
                    TextLayerType.SEE_THROUGH, 0, 0xF000F0);

            matrixStack.pop();
            //? }
        }
    }
    //? }
}
