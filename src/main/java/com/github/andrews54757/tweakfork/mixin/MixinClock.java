package com.github.andrews54757.tweakfork.mixin;

//? if >=26.1 {
/*
import com.github.andrews54757.tweakfork.Options;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
//? if >=26.3 {
@Mixin(targets = "net.minecraft.client.ClientClockManager$ClientClockInstance")
//? } else {
@Mixin(net.minecraft.client.ClientClockManager.class)
//? }
abstract class MixinClock {
    //? if >=26.3 {
    @ModifyReturnValue(method = "totalTicks", at = @At("RETURN"))
    //? } else {
    @ModifyReturnValue(method = "getTotalTicks", at = @At("RETURN"))
    //? }
    private long tweakfork$time(long original) {
        return Options.TWEAK_DAY_CYCLE_OVERRIDE.getBooleanValue()
                ? Options.DAY_CYCLE_OVERRIDE_TIME.getIntegerValue() : original;
    }
}
*/
//? }
