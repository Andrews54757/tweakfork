package com.github.andrews54757.tweakfork.mixin;

import com.github.andrews54757.tweakfork.Options;
import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
//? if <1.15 {
/*
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
*/
//? } else {
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import org.spongepowered.asm.mixin.injection.At;
//? }

@Mixin(ClientPlayerEntity.class)
abstract class MixinClientPlayerEntity {
    //? if <1.15 {
    /*
    @ModifyConstant(method = "tickMovement",
            constant = @Constant(doubleValue = 0.3D), require = 2)
    private double tweakfork$slowdown(double original) {
        return Options.TWEAK_NO_SNEAK_SLOWDOWN.getBooleanValue() ? 1.0 : original;
    }
    */
    //? } else {
    //? if >=1.21.5 {
    /* @ModifyExpressionValue(method = "applyMovementSpeedFactors", at = @At(value = "INVOKE", */
    //? } else {
    @ModifyExpressionValue(method = "tickMovement", at = @At(value = "INVOKE",
    //? }
            //? if <1.16 {
            /* target = "Lnet/minecraft/client/network/ClientPlayerEntity;isHoldingSneakKey()Z")) */
            //? } else {
            target = "Lnet/minecraft/client/network/ClientPlayerEntity;shouldSlowDown()Z"))
            //? }
    private boolean tweakfork$slowdown(boolean original) {
        return original && !(Options.TWEAK_NO_SNEAK_SLOWDOWN.getBooleanValue() &&
                ((ClientPlayerEntity) (Object) this).isSneaking());
    }
    //? }
}
