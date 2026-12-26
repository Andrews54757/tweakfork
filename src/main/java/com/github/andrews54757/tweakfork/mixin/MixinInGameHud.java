package com.github.andrews54757.tweakfork.mixin;

//? if <1.17 {
/*
import com.github.andrews54757.tweakfork.Options;
import net.minecraft.client.gui.hud.InGameHud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
abstract class MixinInGameHud {
    @Inject(method = "renderScoreboardSidebar", at = @At("HEAD"), cancellable = true)
    private void tweakfork$hide(CallbackInfo ci) {
        if (Options.SIDEBAR.getBooleanValue()) {
            ci.cancel();
        }
    }
}
*/
//? }
