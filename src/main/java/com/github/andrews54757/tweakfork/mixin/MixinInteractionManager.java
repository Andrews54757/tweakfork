package com.github.andrews54757.tweakfork.mixin;

import com.bawnorton.mixinsquared.TargetHandler;
import com.github.andrews54757.tweakfork.ContainerScanner;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.util.ActionResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = ClientPlayerInteractionManager.class, priority = 1100)
abstract class MixinInteractionManager {
    @Inject(method = "interactBlock", remap = true, at = @At("HEAD"))
    private void tweakfork$interaction(CallbackInfoReturnable<ActionResult> cir) {
        ContainerScanner.onInteraction();
    }

    // Stock cancels the break but reports success, which still plays breaking
    // effects. Reuse its area, camera and restriction checks exactly once.
    //? if <1.21 {
    /* @TargetHandler(mixin = "fi.dy.masa.tweakeroo.mixin.MixinClientPlayerInteractionManager", */
    //? } else {
    @TargetHandler(mixin = "fi.dy.masa.tweakeroo.mixin.network.MixinClientPlayerInteractionManager",
    //? }
            //? if >=1.21.9 {
            /* name = "tweakeroo_handleBreakingRestriction2") */
            //? } else {
            name = "handleBreakingRestriction2")
            //? }
    @ModifyArg(method = "@MixinSquared:Handler", remap = false, at = @At(value = "INVOKE",
            target = "Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable;setReturnValue(Ljava/lang/Object;)V"))
    private Object tweakfork$cancelBreak(Object result) {
        return Boolean.FALSE;
    }
}
