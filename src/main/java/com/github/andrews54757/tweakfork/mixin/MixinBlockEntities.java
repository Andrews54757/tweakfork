package com.github.andrews54757.tweakfork.mixin;

//? if <1.21 {
/*
import com.github.andrews54757.tweakfork.LegacySelection;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.client.render.block.entity.BlockEntityRenderDispatcher;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BlockEntityRenderDispatcher.class)
abstract class MixinBlockEntities {
    //? if <1.15 {
    @Inject(method = "render(Lnet/minecraft/block/entity/BlockEntity;FI)V", at = @At("HEAD"), cancellable = true)
    //? } else {
    @Inject(method = "render(Lnet/minecraft/block/entity/BlockEntity;FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;)V",
            at = @At("HEAD"), cancellable = true)
    //? }
    private void tweakfork$hide(CallbackInfo ci, @Local(argsOnly = true) BlockEntity entity) {
        if (LegacySelection.hidden(entity.getPos())) {
            ci.cancel();
        }
    }
}
*/
//? }
