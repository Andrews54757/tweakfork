package com.github.andrews54757.tweakfork.mixin;

import com.github.andrews54757.tweakfork.Options;
import net.minecraft.client.render.block.entity.StructureBlockBlockEntityRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(StructureBlockBlockEntityRenderer.class)
abstract class MixinStructureRenderer {
    //? if >=26.1 {
    /* @Inject(method = "submit", at = @At("HEAD"), cancellable = true) */
    //? } else if >=1.21.5 || <1.15 {
    /* @Inject(method = "render", at = @At("HEAD"), cancellable = true) */
    //? } else {
    @Inject(method = "render(Lnet/minecraft/block/entity/StructureBlockBlockEntity;FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;II)V",
            at = @At("HEAD"), cancellable = true)
    //? }
    private void tweakfork$hideStructure(CallbackInfo ci) {
        if (Options.DISABLE_STRUCTURE_RENDERING.getBooleanValue()) {
            ci.cancel();
        }
    }
}
