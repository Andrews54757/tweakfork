package com.github.andrews54757.tweakfork;

import fi.dy.masa.malilib.util.KeyCodes;
import net.minecraft.block.BlockState;
import net.minecraft.block.NoteBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;

import java.util.function.IntUnaryOperator;

final class NoteEditor {
    private static final int PITCH_COUNT = 25;
    private static final int OCTAVE = 12;
    private static final int UNHANDLED = -1;
    // A through G, relative to the lowest F sharp.
    private static final int[] LETTER_PITCHES = {3, 5, 6, 8, 10, 11, 1};

    private NoteEditor() {}

    static int clicks(int key, int pitch, boolean lettersEnabled) {
        if (key >= KeyCodes.KEY_0 && key <= KeyCodes.KEY_9) {
            return switch (key - KeyCodes.KEY_0) {
                case 0 -> Math.floorMod(-pitch, PITCH_COUNT);
                case 1 -> 10;
                default -> key - KeyCodes.KEY_0;
            };
        }
        if (key == KeyCodes.KEY_MINUS) {
            return PITCH_COUNT - 1;
        }
        if (key == KeyCodes.KEY_EQUAL) {
            return 1;
        }
        if (key == KeyCodes.KEY_TAB) {
            // The highest F sharp wraps directly to the lowest one.
            if (pitch == PITCH_COUNT - 1) {
                return 1;
            }
            return pitch + OCTAVE < PITCH_COUNT ? OCTAVE : PITCH_COUNT - OCTAVE;
        }
        if (lettersEnabled && key >= KeyCodes.KEY_A && key <= KeyCodes.KEY_G) {
            int target = LETTER_PITCHES[key - KeyCodes.KEY_A];
            return Math.floorMod(target - pitch, PITCH_COUNT);
        }
        return UNHANDLED;
    }

    static boolean key(int key) {
        return edit(pitch -> clicks(key, pitch, Options.NOTE_EDIT_LETTERS.getBooleanValue()));
    }

    static boolean play() {
        // A full cycle plays the current note without changing its pitch.
        return edit(pitch -> PITCH_COUNT);
    }

    static boolean scroll(double amount) {
        return edit(pitch -> amount > 0 ? 1 : PITCH_COUNT - 1);
    }

    private static boolean edit(IntUnaryOperator clicksForPitch) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (!Options.TWEAK_NOTEBLOCK_EDIT.getBooleanValue() || !BlockInteraction.canInteract(mc)) {
            return false;
        }
        if (!(mc.crosshairTarget instanceof BlockHitResult hit) || hit.getType() != HitResult.Type.BLOCK) {
            return false;
        }

        BlockState state = mc.world.getBlockState(hit.getBlockPos());
        if (!(state.getBlock() instanceof NoteBlock)) {
            return false;
        }

        int count = clicksForPitch.applyAsInt(state.get(NoteBlock.NOTE));
        if (count == UNHANDLED) {
            return false;
        }
        for (int i = 0; i < count; i++) {
            BlockInteraction.useMainHand(mc, hit);
        }
        return true;
    }
}
