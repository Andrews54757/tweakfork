package com.github.andrews54757.tweakfork.mixin;

import com.github.andrews54757.tweakfork.FlexiblePlacement;
import com.github.andrews54757.tweakfork.Options;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.ref.LocalBooleanRef;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import fi.dy.masa.malilib.hotkeys.IKeybind;
//? if >=1.21 {
import fi.dy.masa.malilib.util.game.BlockUtils;
//? }
//? if >=1.21.5 {
/* import fi.dy.masa.malilib.util.position.PositionUtils.HitPart; */
//? } else {
import fi.dy.masa.malilib.util.PositionUtils.HitPart;
//? }
import fi.dy.masa.tweakeroo.config.FeatureToggle;
import fi.dy.masa.tweakeroo.config.Hotkeys;
import fi.dy.masa.tweakeroo.tweaks.PlacementTweaks;
import net.minecraft.block.ComparatorBlock;
import net.minecraft.block.RepeaterBlock;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = PlacementTweaks.class, remap = false)
abstract class MixinPlacementTweaks {
    @Shadow
    private static BlockPos getPlacementPositionForTargetedPosition(World world, BlockPos pos,
            Direction side, ItemPlacementContext context) {
        throw new AssertionError();
    }

    @Shadow
    private static ActionResult processRightClickBlockWrapper(ClientPlayerInteractionManager controller,
            //? if >=1.21.11 {
            /* ClientPlayerEntity player, ClientWorld world, BlockPos pos, Direction side, Vec3d hit, Hand hand, boolean inside) { */
            //? } else {
            ClientPlayerEntity player, ClientWorld world, BlockPos pos, Direction side, Vec3d hit, Hand hand) {
            //? }
        throw new AssertionError();
    }

    @Inject(method = "onProcessRightClickBlock", at = @At("HEAD"), cancellable = true)
    private static void tweakfork$restrict(ClientPlayerInteractionManager controller, ClientPlayerEntity player,
            ClientWorld world, Hand hand, BlockHitResult hit, CallbackInfoReturnable<ActionResult> cir) {
        if (!Options.RIGHT_CLICK.isAllowed(world.getBlockState(hit.getBlockPos()).getBlock())) {
            cir.setReturnValue(ActionResult.PASS);
        }
    }

    //? if <1.21 {
    /*
    @Shadow
    private static boolean isFacingValidFor(Direction facing, ItemStack stack) {
        throw new AssertionError();
    }

    @Shadow
    private static Hand handFirst;
    @Shadow
    private static HitPart hitPartFirst;
    @Shadow
    private static Direction getRotatedFacing(Direction side, Direction horizontal, HitPart part) {
        throw new AssertionError();
    }

    @Unique
    private static BlockHitResult tweakfork$extend(ClientPlayerEntity player, ClientWorld world, Hand hand,
                                                    BlockHitResult hit, HitPart part) {
        Direction side = hit.getSide();
        Direction direction;
        if (part == HitPart.CENTER || Options.SCAFFOLD_VANILLA.getBooleanValue()) {
            direction = side.getAxis() == Direction.Axis.Y ? player.getHorizontalFacing() : Direction.UP;
        } else {
            direction = getRotatedFacing(side, player.getHorizontalFacing(), part).getOpposite();
        }
        BlockPos origin = hit.getBlockPos();
        BlockPos next = com.github.andrews54757.tweakfork.LegacySelection.scaffold(
                world, player, player.getStackInHand(hand), origin, direction);
        if (next == null) {
            return null;
        }
        BlockPos base = next.offset(direction.getOpposite());
        Vec3d moved = hit.getPos().add(
                base.getX() - origin.getX(), base.getY() - origin.getY(), base.getZ() - origin.getZ());
        return new BlockHitResult(moved, direction, base, false);
    }

    // Transform the initial locals before stock stores sideFirst, posFirst and
    // hitVecFirst. Preserve the original hit part for edge placement.
    @Inject(method = "onProcessRightClickBlock", at = @At(value = "INVOKE",
            target = "Lfi/dy/masa/tweakeroo/tweaks/PlacementTweaks;cacheStackInHand(Lnet/minecraft/util/Hand;)V"),
            cancellable = true)
    private static void tweakfork$scaffold(ClientPlayerInteractionManager controller, ClientPlayerEntity player,
            ClientWorld world, Hand hand, BlockHitResult hit, CallbackInfoReturnable<ActionResult> cir,
            @Local LocalRef<BlockPos> pos, @Local(ordinal = 0) LocalRef<Direction> side,
            @Local LocalRef<Vec3d> vec, @Local HitPart part) {
        if (!Options.SCAFFOLD.getBooleanValue()) {
            return;
        }
        if (FeatureToggle.TWEAK_FLEXIBLE_BLOCK_PLACEMENT.getBooleanValue() && (FlexiblePlacement.holding()
                || Hotkeys.FLEXIBLE_BLOCK_PLACEMENT_ROTATION.getKeybind().isKeybindHeld()
                || Hotkeys.FLEXIBLE_BLOCK_PLACEMENT_OFFSET.getKeybind().isKeybindHeld()
                || Hotkeys.FLEXIBLE_BLOCK_PLACEMENT_ADJACENT.getKeybind().isKeybindHeld())) {
            return;
        }
        var extended = tweakfork$extend(player, world, hand, hit, part);
        if (extended == null) {
            cir.setReturnValue(ActionResult.PASS);
            return;
        }
        pos.set(extended.getBlockPos());
        vec.set(extended.getPos());
        side.set(extended.getSide());
    }

    // The fast placement loop computes and validates its adjacent position
    // before tryPlaceBlock. Extend the fresh raycast exactly once here.
    @ModifyExpressionValue(method = "onUsingTick", at = @At(value = "FIELD",
            opcode = org.objectweb.asm.Opcodes.GETFIELD, remap = true,
            target = "Lnet/minecraft/client/MinecraftClient;crosshairTarget:Lnet/minecraft/util/hit/HitResult;"))
    private static net.minecraft.util.hit.HitResult tweakfork$repeat(net.minecraft.util.hit.HitResult trace) {
        if (!Options.SCAFFOLD.getBooleanValue() || !(trace instanceof BlockHitResult hit) ||
                trace.getType() != net.minecraft.util.hit.HitResult.Type.BLOCK || handFirst == null) {
            return trace;
        }
        var client = net.minecraft.client.MinecraftClient.getInstance();
        return tweakfork$extend(client.player, client.world, handFirst, hit, hitPartFirst);
    }
    */
    //? } else {
    @WrapOperation(method = "onProcessRightClickBlock", at = @At(value = "INVOKE",
            target = "Lfi/dy/masa/tweakeroo/config/FeatureToggle;getBooleanValue()Z"))
    private static boolean tweakfork$scaffold(FeatureToggle toggle, Operation<Boolean> original) {
        return original.call(toggle) && (toggle != FeatureToggle.TWEAK_SCAFFOLD_PLACE ||
                FlexiblePlacement.allowScaffold(FeatureToggle.TWEAK_FLEXIBLE_BLOCK_PLACEMENT.getBooleanValue(),
                        FlexiblePlacement.holding()));
    }
    //? }

    @WrapOperation(method = {"tryPlaceBlock", "processRightClickBlockWrapper"}, at = @At(value = "INVOKE",
            target = "Lfi/dy/masa/malilib/hotkeys/IKeybind;isKeybindHeld()Z"))
    private static boolean tweakfork$heldKeys(IKeybind key, Operation<Boolean> original) {
        return original.call(key) ||
                (FlexiblePlacement.into && key == Hotkeys.ACCURATE_BLOCK_PLACEMENT_IN.getKeybind()) ||
                (FlexiblePlacement.reverse && key == Hotkeys.ACCURATE_BLOCK_PLACEMENT_REVERSE.getKeybind()) ||
                (FlexiblePlacement.rotation() != null && key == Hotkeys.FLEXIBLE_BLOCK_PLACEMENT_ROTATION.getKeybind());
    }

    // Read the original hit part before stock clears it for offset-only clicks.
    @Inject(method = "tryPlaceBlock", cancellable = true, at = @At(value = "INVOKE", remap = true,
            target = "Lnet/minecraft/client/network/ClientPlayerEntity;getStackInHand(Lnet/minecraft/util/Hand;)Lnet/minecraft/item/ItemStack;"))
    private static void tweakfork$capture(ClientPlayerInteractionManager controller, ClientPlayerEntity player,
            ClientWorld world, BlockPos pos, Direction side, Direction rotated, float yaw, Vec3d hit, Hand hand,
            //? if >=1.21.11 {
            /*
            HitPart part, boolean first, boolean inside, CallbackInfoReturnable<ActionResult> cir,
            @Local(index = 21) boolean diagonal, @Local(index = 18) boolean adjacent) {
            */
            //? } else {
            HitPart part, boolean first, CallbackInfoReturnable<ActionResult> cir,
            @Local(index = 20) boolean diagonal, @Local(index = 17) boolean adjacent) {
            //? }
        boolean enabled = FeatureToggle.TWEAK_FLEXIBLE_BLOCK_PLACEMENT.getBooleanValue();
        boolean rotate = Hotkeys.FLEXIBLE_BLOCK_PLACEMENT_ROTATION.getKeybind().isKeybindHeld();
        boolean allowPlacement = enabled
                ? FlexiblePlacement.prepare(side, rotated, part, rotate, diagonal, adjacent)
                : !FlexiblePlacement.holding();
        if (!allowPlacement) {
            cir.setReturnValue(ActionResult.PASS);
        }
    }

    //? if >=1.20 {
    // The fork offsets the target block while retaining the original hit vector.
    @ModifyExpressionValue(method = "tryPlaceBlock", at = @At(value = "INVOKE", remap = true,
            target = "Lnet/minecraft/util/math/Vec3d;add(Lnet/minecraft/util/math/Vec3d;)Lnet/minecraft/util/math/Vec3d;"), require = 2)
    private static Vec3d tweakfork$keepHit(Vec3d moved, @Local(argsOnly = true) Vec3d original) {
        return original;
    }
    //? }

    // Replace the flexible result before the accurate-placement stage. Leave
    // Tweakeroo in charge of placement validation, restocking and fast clicks.
    @Inject(method = "tryPlaceBlock", at = @At(value = "FIELD",
            target = "Lfi/dy/masa/tweakeroo/config/FeatureToggle;TWEAK_ACCURATE_BLOCK_PLACEMENT:Lfi/dy/masa/tweakeroo/config/FeatureToggle;"))
    private static void tweakfork$flexible(ClientPlayerInteractionManager controller, ClientPlayerEntity player,
            ClientWorld world, BlockPos pos, Direction side, Direction rotated, float yaw, Vec3d hit, Hand hand,
            //? if >=1.21.11 {
            /*
            HitPart part, boolean first, boolean inside, CallbackInfoReturnable<ActionResult> cir,
            @Local(index = 12) LocalRef<Direction> facing, @Local(index = 13) LocalBooleanRef flexible,
            @Local(index = 14) LocalRef<BlockPos> target, @Local(index = 20) LocalBooleanRef rotate) {
            */
            //? } else {
            HitPart part, boolean first, CallbackInfoReturnable<ActionResult> cir,
            @Local(index = 11) LocalRef<Direction> facing, @Local(index = 12) LocalBooleanRef flexible,
            @Local(index = 13) LocalRef<BlockPos> target, @Local(index = 19) LocalBooleanRef rotate) {
            //? }
        if (!FeatureToggle.TWEAK_FLEXIBLE_BLOCK_PLACEMENT.getBooleanValue()) {
            return;
        }
        if (FlexiblePlacement.rotation() != null) {
            facing.set(FlexiblePlacement.rotation());
            rotate.set(true);
            flexible.set(true);
        }
        if (FlexiblePlacement.offset() != null) {
            var context = new ItemPlacementContext(new ItemUsageContext(player, hand,
                    new BlockHitResult(hit, side, pos, false)));
            BlockPos base = first ? getPlacementPositionForTargetedPosition(world, pos, side, context) : pos;
            target.set(base.add(FlexiblePlacement.offset()).offset(side.getOpposite()));
            flexible.set(true);
        }
    }

    // Andrew deliberately omitted the two temporary yaw packets.
    @Inject(method = "handleFlexibleBlockPlacement", at = @At("HEAD"), cancellable = true)
    private static void tweakfork$place(ClientPlayerInteractionManager controller, ClientPlayerEntity player,
            ClientWorld world, BlockPos pos, Direction side, float yaw, Vec3d hit, Hand hand, HitPart part,
            CallbackInfoReturnable<ActionResult> cir) {
        //? if >=1.21.11 {
        /* cir.setReturnValue(processRightClickBlockWrapper(controller, player, world, pos, side, hit, hand, false)); */
        //? } else {
        cir.setReturnValue(processRightClickBlockWrapper(controller, player, world, pos, side, hit, hand));
        //? }
    }

    @Unique
    private static boolean tweakfork$protocolBlock(ItemStack stack) {
        return stack.getItem() instanceof BlockItem item &&
                (item.getBlock() instanceof RepeaterBlock || item.getBlock() instanceof ComparatorBlock);
    }

    @ModifyExpressionValue(method = "tryPlaceBlock",
            slice = @Slice(from = @At(value = "FIELD",
                    target = "Lfi/dy/masa/tweakeroo/config/FeatureToggle;TWEAK_AFTER_CLICKER:Lfi/dy/masa/tweakeroo/config/FeatureToggle;")),
            at = @At(value = "INVOKE", ordinal = 0,
            target = "Lfi/dy/masa/tweakeroo/config/FeatureToggle;getBooleanValue()Z"))
    //? if <1.15 {
    /*
    private static boolean tweakfork$afterClick(boolean enabled,
            @Local(argsOnly = true) ClientPlayerEntity player, @Local(argsOnly = true) Hand hand) {
        ItemStack stack = player.getStackInHand(hand);
    */
    //? } else {
    private static boolean tweakfork$afterClick(boolean enabled, @Local ItemStack stack) {
    //? }
        return enabled && tweakfork$protocolBlock(stack);
    }

    // The fork reserves five low bits for orientation and placement flags.
    @ModifyConstant(method = {"tryPlaceBlock", "processRightClickBlockWrapper"},
            //? if <1.21 {
            /* constant = @Constant(intValue = 16), require = 2) */
            //? } else {
            constant = @Constant(intValue = 16), require = 3)
            //? }
    //? if <1.15 {
    /*
    private static int tweakfork$clickStride(int original,
            @Local(argsOnly = true) ClientPlayerEntity player, @Local(argsOnly = true) Hand hand) {
        ItemStack stack = player.getStackInHand(hand);
    */
    //? } else {
    private static int tweakfork$clickStride(int original, @Local ItemStack stack) {
    //? }
        return tweakfork$protocolBlock(stack) ? 32 : 0;
    }

    @ModifyArg(method = "tryPlaceBlock", index = 0, at = @At(value = "INVOKE", remap = true,
            target = "Lnet/minecraft/util/math/Vec3d;<init>(DDD)V"))
    //? if <1.15 {
    /*
    private static double tweakfork$protocolMarker(double x,
            @Local(argsOnly = true) ClientPlayerEntity player, @Local(argsOnly = true) Hand hand,
    */
    //? } else {
    private static double tweakfork$protocolMarker(double x, @Local ItemStack stack,
    //? }
            //? if >=1.21.11 {
            /*
            @Local(index = 27) boolean afterClicker, @Local(index = 28) Direction facing,
            @Local(index = 29) boolean accurate) {
            */
            //? } else if <1.15 {
            /*
            @Local(index = 25) boolean afterClicker, @Local(index = 26) Direction facing,
            @Local(index = 27) boolean accurate) {
            */
            //? } else {
            @Local(index = 26) boolean afterClicker, @Local(index = 27) Direction facing,
            @Local(index = 28) boolean accurate) {
            //? }
        //? if <1.15 {
        /* ItemStack stack = player.getStackInHand(hand); */
        //? }
        // Tweakeroo adds the marker only when it can encode a facing. A vertical
        // "In" click on a horizontal repeater still needs the after-click marker.
        //? if <1.21 {
        /* boolean hasFacing = accurate && isFacingValidFor(facing, stack); */
        //? } else {
        boolean hasFacing = accurate && BlockUtils.isFacingValidForDirection(stack, facing);
        //? }
        return afterClicker && !hasFacing ? x + 2 : x;
    }

    //? if <1.17 {
    /*
    @ModifyExpressionValue(method = "processRightClickBlockWrapper",
            slice = @Slice(from = @At(value = "FIELD", ordinal = 1,
                    target = "Lfi/dy/masa/tweakeroo/config/FeatureToggle;CARPET_ACCURATE_PLACEMENT_PROTOCOL:Lfi/dy/masa/tweakeroo/config/FeatureToggle;")),
            at = @At(value = "INVOKE", ordinal = 0, target = "Lfi/dy/masa/tweakeroo/config/FeatureToggle;getBooleanValue()Z"))
    */
    //? } else if <1.21 {
    /*
    @ModifyExpressionValue(method = "processRightClickBlockWrapper", at = @At(value = "INVOKE", ordinal = 2,
            target = "Lfi/dy/masa/malilib/config/options/ConfigBoolean;getBooleanValue()Z"))
    */
    //? } else {
    @ModifyExpressionValue(method = "processRightClickBlockWrapper", at = @At(value = "INVOKE", ordinal = 3,
            target = "Lfi/dy/masa/malilib/config/options/ConfigBoolean;getBooleanValue()Z"))
    //? }
    //? if <1.15 {
    /*
    private static boolean tweakfork$skipManualClicks(boolean protocol,
            @Local(argsOnly = true) ClientPlayerEntity player, @Local(argsOnly = true) Hand hand) {
        ItemStack stack = player.getStackInHand(hand);
    */
    //? } else {
    private static boolean tweakfork$skipManualClicks(boolean protocol, @Local ItemStack stack) {
    //? }
        return protocol && tweakfork$protocolBlock(stack);
    }
}
