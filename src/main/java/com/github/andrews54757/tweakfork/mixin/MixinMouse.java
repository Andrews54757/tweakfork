package com.github.andrews54757.tweakfork.mixin;

import com.github.andrews54757.tweakfork.Options;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.Mouse;
//? if >=26.3 {
/* import org.lwjgl.sdl.SDLVideo; */
//? } else {
import org.lwjgl.glfw.GLFW;
//? }
import org.lwjgl.system.MemoryStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(Mouse.class)
abstract class MixinMouse {
    @ModifyVariable(method = "onCursorPos", at = @At("HEAD"), argsOnly = true, ordinal = 1)
    private double tweakfork$cursorY(double y, @Local(argsOnly = true) long handle) {
        if (handle == 0L || !Options.TWEAK_STANDARD_ASPECT_RATIO.getBooleanValue()) {
            return y;
        }
        // The cached Window size can lag a resize. Cursor coordinates are in
        // window units, which may also differ from framebuffer pixels.
        try (MemoryStack stack = MemoryStack.stackPush()) {
            var width = stack.callocInt(1);
            var height = stack.callocInt(1);
            //? if >=26.3 {
            /* SDLVideo.SDL_GetWindowSize(handle, width, height); */
            //? } else {
            GLFW.glfwGetWindowSize(handle, width, height);
            //? }
            int w = width.get(0), h = height.get(0);
            if (w <= 0 || h <= 0) {
                return y;
            }
            double aspect = 16.0 / 9.0;
            int offset = Math.max(h - (int) (w / aspect), 0);
            double correction = Math.max(aspect / ((double) w / h), 1.0);
            return (int) ((y - offset) * correction);
        }
    }
}
