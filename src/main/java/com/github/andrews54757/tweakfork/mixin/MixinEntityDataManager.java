package com.github.andrews54757.tweakfork.mixin;

//? if >=1.21 {
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import fi.dy.masa.tweakeroo.config.Configs;
import fi.dy.masa.tweakeroo.data.EntityDataManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = EntityDataManager.class, remap = false)
abstract class MixinEntityDataManager {
    @ModifyReturnValue(method = "getCacheTimeout", at = @At("RETURN"))
    private long tweakfork$timeout(long original) {
        float seconds = Configs.Generic.ENTITY_DATA_SYNC_CACHE_TIMEOUT.getFloatValue();
        // Legacy sync uses the same timeout for both normal and backup queries.
        return seconds < 1 || Configs.Generic.ENTITY_DATA_SYNC_CACHE_REFRESH.getFloatValue() == 0
                ? (long) (seconds * 1000) : original;
    }

    //? if >=1.21.11 {
    /* @ModifyReturnValue(method = "getRefreshTime", at = @At("RETURN")) */
    //? } else {
    @ModifyReturnValue(method = "getCacheRefresh", at = @At("RETURN"))
    //? }
    private long tweakfork$refresh(long original) {
        if (Configs.Generic.ENTITY_DATA_SYNC_CACHE_REFRESH.getFloatValue() != 0) {
            return original;
        }
        return (long) (Configs.Generic.ENTITY_DATA_SYNC_CACHE_TIMEOUT.getFloatValue() * 1000) / 4;
    }
}
//? }
