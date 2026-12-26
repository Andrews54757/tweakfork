package com.github.andrews54757.tweakfork;

import fi.dy.masa.malilib.util.InfoUtils;
//? if >=1.21.5 {
/* import fi.dy.masa.malilib.util.position.PositionUtils.HitPart; */
//? } else {
import fi.dy.masa.malilib.util.PositionUtils.HitPart;
//? }
import fi.dy.masa.tweakeroo.config.Hotkeys;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public final class FlexiblePlacement {
    private static Direction direction, heldDirection;
    private static BlockPos offset, heldOffset;
    public static boolean into, reverse;

    public static boolean allowScaffold(boolean flexible, boolean holding) {
        return !flexible || !holding;
    }

    public static boolean holding() {
        return Options.FLEXIBLE_BLOCK_PLACEMENT_HOLD.getKeybind().isKeybindHeld();
    }

    public static Direction rotation() {
        return direction != null ? direction : heldDirection;
    }

    public static BlockPos offset() {
        return offset;
    }

    static void tick() {
        if (!holding() && !Hotkeys.FLEXIBLE_BLOCK_PLACEMENT_ROTATION.getKeybind().isKeybindHeld() &&
                !Hotkeys.FLEXIBLE_BLOCK_PLACEMENT_ADJACENT.getKeybind().isKeybindHeld() &&
                !Hotkeys.FLEXIBLE_BLOCK_PLACEMENT_OFFSET.getKeybind().isKeybindHeld()) {
            direction = null;
            offset = null;
        }
    }

    static void reset() {
        direction = heldDirection = null;
        offset = heldOffset = null;
        into = reverse = false;
    }

    static void hold() {
        boolean newInto = Hotkeys.ACCURATE_BLOCK_PLACEMENT_IN.getKeybind().isKeybindHeld();
        boolean newReverse = Hotkeys.ACCURATE_BLOCK_PLACEMENT_REVERSE.getKeybind().isKeybindHeld();
        int cleared = countSettings(heldDirection != null && direction == null, heldOffset != null && offset == null,
                into && !newInto, reverse && !newReverse);
        heldDirection = direction;
        heldOffset = offset;
        into = newInto;
        reverse = newReverse;
        int count = countSettings(direction != null, offset != null, into, reverse);
        notifyPlayer("Holding " + count + " settings." + (cleared > 0 ? " Reset " + cleared : ""));
    }

    private static int countSettings(boolean... settings) {
        int count = 0;
        for (boolean enabled : settings) {
            if (enabled) {
                count++;
            }
        }
        return count;
    }

    // The first click with both modifiers locks rotation. Subsequent clicks
    // choose an offset independently, until the modifiers are released.
    public static boolean prepare(Direction side, Direction rotated, HitPart part, boolean rotate,
                                  boolean diagonal, boolean adjacent) {
        if (rotate && (diagonal || adjacent) && direction == null) {
            direction = rotated;
            if (Options.STACK_FLEXIBLE.getBooleanValue()) {
                notifyPlayer(rotated.asString() + " rotation set");
                return false;
            }
        } else if (rotate && !diagonal && !adjacent) {
            direction = rotated;
        }
        BlockPos delta = BlockPos.ORIGIN;
        if (adjacent && part != null && part != HitPart.CENTER) {
            delta = delta.offset(rotated.getOpposite());
        }
        if (diagonal) {
            delta = delta.offset(rotated.getOpposite()).offset(side);
        }
        offset = delta.equals(BlockPos.ORIGIN) ? heldOffset : delta;
        if (holding()) {
            notifyPlayer("Flexible placement set");
            return false;
        }
        return true;
    }

    private static void notifyPlayer(String message) {
        if (net.minecraft.client.MinecraftClient.getInstance() != null) {
            InfoUtils.printActionbarMessage(message);
        }
    }
}
