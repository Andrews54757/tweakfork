package com.github.andrews54757.tweakfork.mixin;

//? if <1.15 {
/*
import net.minecraft.block.ChestBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(ChestBlock.class)
public interface ChestAccess {
    @Invoker("isChestBlocked")
    static boolean tweakfork$blocked(net.minecraft.world.IWorld world, net.minecraft.util.math.BlockPos pos) {
        throw new AssertionError();
    }
}
*/
//? }
