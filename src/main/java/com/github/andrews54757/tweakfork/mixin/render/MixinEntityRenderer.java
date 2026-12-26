package com.github.andrews54757.tweakfork.mixin.render;

import com.github.andrews54757.tweakfork.Options;
import net.minecraft.client.render.entity.EntityRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntityRenderer.class)
abstract class MixinEntityRenderer {
    @Inject(method = "renderLabelIfPresent", at = @At("HEAD"), cancellable = true)
    private void tweakfork$nametag(CallbackInfo ci) {
        if (Options.DISABLE_NAMETAGS.getBooleanValue()) {
            ci.cancel();
        }
    }
}
