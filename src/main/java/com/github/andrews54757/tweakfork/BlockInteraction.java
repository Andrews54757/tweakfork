package com.github.andrews54757.tweakfork;

import net.minecraft.client.MinecraftClient;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;

final class BlockInteraction {
    private BlockInteraction() {}

    static boolean canInteract(MinecraftClient client) {
        if (client.player == null || client.world == null || client.interactionManager == null) {
            return false;
        }
        //? if >=26.2 {
        /* return client.gui.screen() == null && !client.player.isSneaking(); */
        //? } else {
        return client.currentScreen == null && !client.player.isSneaking();
        //? }
    }

    static ActionResult useMainHand(MinecraftClient client, BlockHitResult hit) {
        //? if <1.19 {
        /* return client.interactionManager.interactBlock(client.player, client.world, Hand.MAIN_HAND, hit); */
        //? } else {
        return client.interactionManager.interactBlock(client.player, Hand.MAIN_HAND, hit);
        //? }
    }
}
