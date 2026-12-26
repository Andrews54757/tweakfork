package com.github.andrews54757.tweakfork.mixin;

//? if <1.19 {
/*
import com.github.andrews54757.tweakfork.Options;
import net.minecraft.client.gui.hud.BossBarHud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BossBarHud.class)
abstract class MixinBossBarHud {
    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void tweakfork$hide(CallbackInfo ci) {
        if (Options.BOSS_BAR.getBooleanValue()) {
            ci.cancel();
        }
    }
}
*/
//? }
