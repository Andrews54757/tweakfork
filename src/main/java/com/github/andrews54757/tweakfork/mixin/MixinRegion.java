package com.github.andrews54757.tweakfork.mixin;

//? if <1.21 {
/*
import com.github.andrews54757.tweakfork.LegacySelection;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.render.chunk.ChunkRendererRegion;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

// Filter only the render view. Real block states remain available to the server
// and client simulation, and chunk resends always see the same filter.
@Mixin(ChunkRendererRegion.class)
abstract class MixinRegion {
    @ModifyReturnValue(method = "getBlockState", at = @At("RETURN"))
    private BlockState tweakfork$visible(BlockState original, BlockPos pos) {
        return LegacySelection.hidden(pos) ? Blocks.AIR.getDefaultState() : original;
    }

    @ModifyReturnValue(method = "getFluidState", at = @At("RETURN"))
    private net.minecraft.fluid.FluidState tweakfork$fluid(net.minecraft.fluid.FluidState original, BlockPos pos) {
        return LegacySelection.hidden(pos) ? net.minecraft.fluid.Fluids.EMPTY.getDefaultState() : original;
    }
}
*/
//? }
