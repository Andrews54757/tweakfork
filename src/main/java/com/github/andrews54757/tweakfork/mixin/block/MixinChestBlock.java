package com.github.andrews54757.tweakfork.mixin.block;

import com.github.andrews54757.tweakfork.Options;
import net.minecraft.block.BlockState;
import net.minecraft.block.ChestBlock;
import net.minecraft.block.enums.ChestType;
import net.minecraft.util.BlockMirror;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({ ChestBlock.class })
public class MixinChestBlock {
    @Inject(method = "mirror", at = @At("HEAD"), cancellable = true)
    public void mirrorFixed(BlockState state, BlockMirror mirror, CallbackInfoReturnable<BlockState> c) {
        if (mirror != BlockMirror.NONE && Options.CHEST_MIRROR_FIX.getBooleanValue()) {
            ChestType type = state.get(ChestBlock.CHEST_TYPE);
            if (type != ChestType.SINGLE) {
                state = state.with(ChestBlock.CHEST_TYPE, type == ChestType.LEFT ? ChestType.RIGHT : ChestType.LEFT);

                state = state.rotate(mirror.getRotation(state.get(ChestBlock.FACING)));

                c.setReturnValue(state);
            }
        }
    }
}
