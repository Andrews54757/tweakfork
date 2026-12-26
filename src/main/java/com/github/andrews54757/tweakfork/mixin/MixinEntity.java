package com.github.andrews54757.tweakfork.mixin;

import com.github.andrews54757.tweakfork.Options;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Entity.class)
abstract class MixinEntity {
    @Inject(method = "setOnFireFromLava", at = @At("HEAD"), cancellable = true)
    private void tweakfork$lava(CallbackInfo ci) {
        Entity entity = (Entity) (Object) this;
        //? if >=1.21.9 {
        /* boolean clientSide = entity.getEntityWorld().isClient(); */
        //? } else if <1.18 {
        /* boolean clientSide = entity.world.isClient; */
        //? } else {
        boolean clientSide = entity.getWorld().isClient;
        //? }
        if (clientSide && Options.LAVA_DESTROY_FIX.getBooleanValue()) {
            ci.cancel();
        }
    }
}
