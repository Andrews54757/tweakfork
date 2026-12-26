package com.github.andrews54757.tweakfork.mixin;

//? if <1.21 {
/*
import com.github.andrews54757.tweakfork.LegacySelection;
import com.github.andrews54757.tweakfork.Options;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.RaycastContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(RaycastContext.class)
abstract class MixinRaycast {
    @ModifyReturnValue(method = "getBlockShape", at = @At("RETURN"))
    private VoxelShape tweakfork$skipHidden(VoxelShape shape, BlockState state, BlockView view, BlockPos pos) {
        return view == MinecraftClient.getInstance().world && Options.NO_HIT.getBooleanValue() &&
                LegacySelection.hidden(pos) ? VoxelShapes.empty() : shape;
    }
}
*/
//? }
