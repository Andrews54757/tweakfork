package com.github.andrews54757.tweakfork.mixin;

import com.github.andrews54757.tweakfork.Options;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.util.Window;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Window.class)
abstract class MixinWindow {
    @Shadow
    private int framebufferWidth;

    @ModifyReturnValue(method = "getFramebufferHeight", at = @At("RETURN"))
    private int tweakfork$crop(int height) {
        return Options.TWEAK_STANDARD_ASPECT_RATIO.getBooleanValue()
                ? Math.min(height, Math.max(1, framebufferWidth * 9 / 16)) : height;
    }

    @ModifyExpressionValue(method = {"calculateScaleFactor", "setScaleFactor"},
            at = @At(value = "FIELD", target = "Lnet/minecraft/client/util/Window;framebufferHeight:I"))
    private int tweakfork$scaledHeight(int height) {
        return tweakfork$crop(height);
    }
}
