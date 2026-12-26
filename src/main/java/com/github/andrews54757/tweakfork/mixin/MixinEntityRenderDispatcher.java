package com.github.andrews54757.tweakfork.mixin;

import com.github.andrews54757.tweakfork.Options;
//? if >=1.21.9 {
/* import net.minecraft.client.render.entity.EntityRenderManager; */
//? } else {
import net.minecraft.client.render.entity.EntityRenderDispatcher;
//? }
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
//? if >=1.21.9 {
/* @Mixin(EntityRenderManager.class) */
//? } else {
@Mixin(EntityRenderDispatcher.class)
//? }
abstract class MixinEntityRenderDispatcher {
    @Inject(method = "shouldRender", at = @At("HEAD"), cancellable = true)
    private void tweakfork$entities(CallbackInfoReturnable<Boolean> cir, @Local(argsOnly = true) Entity entity) {
        //? if <1.21 {
        /*
        if (Options.HIDE_ENTITIES.getBooleanValue() &&
                com.github.andrews54757.tweakfork.LegacySelection.hidden(entity.getBlockPos())) {
            cir.setReturnValue(false);
        }
        */
        //? }
        if ((entity instanceof LivingEntity && Options.DISABLE_LIVING_ENTITY_RENDERING.getBooleanValue()) ||
                (entity instanceof ItemEntity && Options.DISABLE_ITEM_ENTITY_RENDERING.getBooleanValue()) ||
                (entity instanceof PlayerEntity player && !player.isMainPlayer() &&
                        Options.DISABLE_OTHER_PLAYER_RENDERING.getBooleanValue())) {
            cir.setReturnValue(false);
        }
    }
}
