package com.github.andrews54757.tweakfork.mixin;

import com.github.andrews54757.tweakfork.ContainerScanner;
import com.github.andrews54757.tweakfork.Options;
//? if >=1.21 {
import com.bawnorton.mixinsquared.TargetHandler;
import com.github.andrews54757.tweakfork.SelectiveRendering;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
//? }
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.packet.s2c.play.InventoryS2CPacket;
import net.minecraft.network.packet.s2c.play.OpenScreenS2CPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = ClientPlayNetworkHandler.class, priority = 1100)
abstract class MixinClientPlayNetworkHandler {
    //? if >=1.21 {
    // Target only the handler merged by Tweakeroo (priority 990), never vanilla's
    // own section iteration. The generated prefix varies between installations.
    //? if >=1.21.11 {
    /* @TargetHandler(mixin = "fi.dy.masa.tweakeroo.mixin.network.MixinClientPacketListener", */
    //? } else {
    @TargetHandler(mixin = "fi.dy.masa.tweakeroo.mixin.network.MixinClientPlayNetworkHandler",
    //? }
            name = "tweakeroo_onChunkDataInject")
    @ModifyExpressionValue(method = "@MixinSquared:Handler", remap = false,
            at = @At(value = "INVOKE", remap = true,
                    target = "Lnet/minecraft/client/world/ClientWorld;sectionIndexToCoord(I)I"))
    private int tweakfork$sectionBottom(int section) {
        return SelectiveRendering.sectionBottom(section);
    }
    //? }

    //? if <1.21 {
    /*
    @Inject(method = "onBlockEvent", at = @At("HEAD"), cancellable = true)
    private void tweakfork$ignoreBlockEvents(CallbackInfo ci) {
        if (Options.BLOCK_EVENTS.getBooleanValue()) {
            ci.cancel();
        }
    }
    */
    //? }

    //? if <1.18 {
    /* @Inject(method = "onLightUpdate", at = @At("HEAD"), cancellable = true) */
    //? } else {
    @Inject(method = {"onLightUpdate", "readLightData"}, at = @At("HEAD"), cancellable = true, require = 2)
    //? }
    private void tweakfork$ignoreLight(CallbackInfo ci) {
        if (Options.DISABLE_PACKET_LIGHT_UPDATES.getBooleanValue()) {
            ci.cancel();
        }
    }

    @Inject(method = "onOpenScreen", cancellable = true, at = @At(value = "INVOKE",
            target = "Lnet/minecraft/network/packet/s2c/play/OpenScreenS2CPacket;getScreenHandlerType()Lnet/minecraft/screen/ScreenHandlerType;"))
    private void tweakfork$open(OpenScreenS2CPacket packet, CallbackInfo ci) {
        if (ContainerScanner.open(packet.getScreenHandlerType(), packet.getSyncId())) {
            ci.cancel();
        }
    }

    @Inject(method = "onInventory", cancellable = true, at = @At(value = "INVOKE", ordinal = 0,
            //? if >=1.21.5 {
            /* target = "Lnet/minecraft/network/packet/s2c/play/InventoryS2CPacket;syncId()I")) */
            //? } else if <1.16 {
            /* target = "Lnet/minecraft/network/packet/s2c/play/InventoryS2CPacket;getGuiId()I")) */
            //? } else {
            target = "Lnet/minecraft/network/packet/s2c/play/InventoryS2CPacket;getSyncId()I"))
            //? }
    private void tweakfork$inventory(InventoryS2CPacket packet, CallbackInfo ci) {
        //? if >=1.21.5 {
        /*
        if (ContainerScanner.inventory(packet.syncId(), packet.contents())) {
            ci.cancel();
        }
        */
        //? } else if <1.16 {
        /*
        if (ContainerScanner.inventory(packet.getGuiId(), packet.getSlotStacks())) {
            ci.cancel();
        }
        */
        //? } else {
        if (ContainerScanner.inventory(packet.getSyncId(), packet.getContents())) {
            ci.cancel();
        }
        //? }
    }
}
