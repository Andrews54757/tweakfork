package com.github.andrews54757.tweakfork.mixin;

//? if <1.21 {
/*
import com.github.andrews54757.tweakfork.LegacySelection;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.block.PistonBlock;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.List;

@Mixin(PistonBlock.class)
abstract class MixinPiston {
    @ModifyExpressionValue(method = "move", at = @At(value = "INVOKE", ordinal = 0,
            target = "Lnet/minecraft/block/piston/PistonHandler;getMovedBlocks()Ljava/util/List;"))
    private List<BlockPos> tweakfork$move(List<BlockPos> positions, World world, BlockPos base,
                                          Direction direction, boolean extending) {
        if (world instanceof ClientWorld) {
            LegacySelection.moved(positions, extending ? direction : direction.getOpposite());
        }
        return positions;
    }
}
*/
//? }
