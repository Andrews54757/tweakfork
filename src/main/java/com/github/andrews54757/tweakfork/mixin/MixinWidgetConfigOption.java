package com.github.andrews54757.tweakfork.mixin;

import fi.dy.masa.malilib.gui.GuiConfigsBase.ConfigOptionWrapper;
import fi.dy.masa.malilib.gui.widgets.WidgetConfigOptionBase;
//? if >=1.21 {
import fi.dy.masa.tweakeroo.config.Configs;
//? }
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = WidgetConfigOptionBase.class, remap = false)
abstract class MixinWidgetConfigOption {
    @Shadow
    protected int maxTextfieldTextLength;

    @Inject(method = "<init>", at = @At("RETURN"))
    private void tweakfork$longSelections(CallbackInfo ci) {
        if ((Object) this instanceof WidgetConfigOptionBase<?> widget &&
                widget.getEntry() instanceof ConfigOptionWrapper wrapper &&
                //? if <1.21 {
                /*
                (wrapper.getConfig() == com.github.andrews54757.tweakfork.Options.SELECTIVE_WHITE ||
                 wrapper.getConfig() == com.github.andrews54757.tweakfork.Options.SELECTIVE_BLACK)) {
                */
                //? } else {
                (wrapper.getConfig() == Configs.Lists.SELECTIVE_BLOCKS_WHITELIST ||
                 wrapper.getConfig() == Configs.Lists.SELECTIVE_BLOCKS_BLACKLIST)) {
                //? }
            maxTextfieldTextLength = Integer.MAX_VALUE;
        }
    }
}
