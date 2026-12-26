package com.github.andrews54757.tweakfork.mixin;

import com.github.andrews54757.tweakfork.Options;
import com.google.common.collect.ImmutableList;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import fi.dy.masa.malilib.gui.GuiConfigsBase.ConfigOptionWrapper;
import fi.dy.masa.tweakeroo.gui.GuiConfigs;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

import java.util.List;

@Mixin(value = GuiConfigs.class, remap = false)
abstract class MixinGuiConfigs {
    @Shadow
    private static GuiConfigs.ConfigGuiTab tab;

    @ModifyReturnValue(method = "getConfigs", at = @At("RETURN"))
    private List<ConfigOptionWrapper> tweakfork$append(List<ConfigOptionWrapper> original) {
        var additions = Options.forTab(tab);
        return ImmutableList.<ConfigOptionWrapper>builder().addAll(original)
                .addAll(ConfigOptionWrapper.createFor(additions)).build();
    }
}
