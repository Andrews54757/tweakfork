package com.github.andrews54757.tweakfork.mixin;

//? if <1.21 {
/*
import com.github.andrews54757.tweakfork.LegacySelection;
import com.github.andrews54757.tweakfork.Options;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleManager;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ParticleManager.class)
abstract class MixinParticles {
    @Inject(method = "addParticle(Lnet/minecraft/particle/ParticleEffect;DDDDDD)Lnet/minecraft/client/particle/Particle;",
            at = @At("HEAD"), cancellable = true)
    private void tweakfork$hide(ParticleEffect effect, double x, double y, double z, double vx, double vy, double vz,
                                CallbackInfoReturnable<Particle> cir) {
        if (Options.HIDE_PARTICLES.getBooleanValue() && Options.SELECTIVE.getBooleanValue() &&
                LegacySelection.hidden(new BlockPos((int) Math.floor(x), (int) Math.floor(y), (int) Math.floor(z)))) {
            cir.setReturnValue(null);
        }
    }
}
*/
//? }
