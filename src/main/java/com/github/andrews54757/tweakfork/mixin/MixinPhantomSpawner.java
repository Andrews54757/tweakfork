package com.github.andrews54757.tweakfork.mixin;

import com.github.andrews54757.tweakfork.Options;
import net.minecraft.world.spawner.PhantomSpawner;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
//? if >=1.21.5 {
/* import org.spongepowered.asm.mixin.injection.callback.CallbackInfo; */
//? } else {
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
//? }

@Mixin(PhantomSpawner.class)
abstract class MixinPhantomSpawner {
    @Inject(method = "spawn", at = @At("HEAD"), cancellable = true)
    //? if >=1.21.5 {
    /*
    private void tweakfork$phantoms(CallbackInfo ci) {
        if (Options.DISABLE_PHANTOM_SPAWNING.getBooleanValue()) {
            ci.cancel();
        }
    }
    */
    //? } else {
    private void tweakfork$phantoms(CallbackInfoReturnable<Integer> cir) {
        if (Options.DISABLE_PHANTOM_SPAWNING.getBooleanValue()) {
            cir.setReturnValue(0);
        }
    }
    //? }
}
