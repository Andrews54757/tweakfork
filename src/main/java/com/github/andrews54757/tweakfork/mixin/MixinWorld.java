package com.github.andrews54757.tweakfork.mixin;

import com.github.andrews54757.tweakfork.Options;
import com.github.andrews54757.tweakfork.util.WeatherOverrideMode;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(World.class)
abstract class MixinWorld {
    @Unique
    private WeatherOverrideMode tweakfork$weather() {
        return (Object) this instanceof ClientWorld && Options.TWEAK_WEATHER_OVERRIDE.getBooleanValue()
                ? (WeatherOverrideMode) Options.WEATHER_OVERRIDE_OPTION.getOptionListValue() : null;
    }

    //? if <26.1 {
    @ModifyReturnValue(method = "getTimeOfDay", at = @At("RETURN"))
    private long tweakfork$time(long original) {
        return (Object) this instanceof ClientWorld && Options.TWEAK_DAY_CYCLE_OVERRIDE.getBooleanValue()
                ? Options.DAY_CYCLE_OVERRIDE_TIME.getIntegerValue() : original;
    }
    //? }

    @ModifyReturnValue(method = "isRaining", at = @At("RETURN"))
    private boolean tweakfork$isRaining(boolean original) {
        WeatherOverrideMode mode = tweakfork$weather();
        return mode == null ? original : mode.isRaining();
    }

    @ModifyReturnValue(method = "isThundering", at = @At("RETURN"))
    private boolean tweakfork$isThundering(boolean original) {
        WeatherOverrideMode mode = tweakfork$weather();
        return mode == null ? original : mode.isThundering();
    }

    @ModifyReturnValue(method = "getRainGradient", at = @At("RETURN"))
    private float tweakfork$getRainGradient(float original) {
        WeatherOverrideMode mode = tweakfork$weather();
        if (mode == null) {
            return original;
        }
        return mode.isRaining() ? 1F : 0F;
    }

    @ModifyReturnValue(method = "getThunderGradient", at = @At("RETURN"))
    private float tweakfork$getThunderGradient(float original) {
        WeatherOverrideMode mode = tweakfork$weather();
        if (mode == null) {
            return original;
        }
        return mode.isThundering() ? 1F : 0F;
    }
}
