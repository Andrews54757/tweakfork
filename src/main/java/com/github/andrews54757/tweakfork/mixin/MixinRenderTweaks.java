package com.github.andrews54757.tweakfork.mixin;

//? if >=1.21 {
import com.github.andrews54757.tweakfork.SelectiveRendering;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import fi.dy.masa.tweakeroo.tweaks.RenderTweaks;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = RenderTweaks.class, remap = false)
abstract class MixinRenderTweaks {
    // Tweakeroo 0.23.6 adds a local block Y to a section Y on a list/toggle reload.
    @ModifyExpressionValue(method = "reloadSelectiveInternal", at = @At(value = "INVOKE",
            target = "Lfi/dy/masa/tweakeroo/world/FakeWorld;sectionIndexToCoord(I)I"))
    private static int tweakfork$sectionBottom(int section) {
        return SelectiveRendering.sectionBottom(section);
    }
}
//? }
