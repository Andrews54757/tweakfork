package com.github.andrews54757.tweakfork.mixin;

//? if >=1.21 {
import fi.dy.masa.tweakeroo.config.Configs;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(value = Configs.Generic.class, remap = false)
abstract class MixinGeneric {
    @ModifyArgs(method = "<clinit>", at = @At(value = "INVOKE",
            target = "Lfi/dy/masa/malilib/config/options/ConfigFloat;<init>(Ljava/lang/String;FFF)V"))
    private static void tweakfork$cacheRange(Args args) {
        if ("entityDataSyncCacheTimeout".equals(args.get(0))) {
            args.set(1, 0.75f);
            args.set(2, 0.15f);
        } else if ("entityDataSyncCacheRefresh".equals(args.get(0))) {
            // Stock saved positive intervals remain explicit. Zero follows the fork's timeout.
            args.set(1, 0.0f);
            args.set(2, 0.0f);
        }
    }
}
//? }
