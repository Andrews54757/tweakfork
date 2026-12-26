package com.github.andrews54757.tweakfork;

import fi.dy.masa.malilib.util.InfoUtils;
import net.minecraft.client.MinecraftClient;
//? if >=1.19 {
import net.minecraft.client.gui.screen.MessageScreen;
//? }
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
//? if >=1.19 {
import net.minecraft.text.Text;
//? }

final class AfkTimer {
    private static final int REARM_DELAY = 5 * 20;
    private int ticks;
    private int timeout;
    private float pitch, yaw;

    void input() {
        if (Options.AFK_IGNORE_INPUT.getBooleanValue()) {
            return;
        }
        if (ticks <= timeout || ticks > timeout + REARM_DELAY) {
            reset();
        }
    }

    void reset() {
        ticks = 0;
    }

    // Trigger on the first tick past the timeout, as in the fork. Ignore
    // camera jitter and the first five seconds of input following an action.
    int advance(float newPitch, float newYaw) {
        if (Math.abs(newPitch - pitch) > 1 || Math.abs(newYaw - yaw) > 1) {
            input();
        }
        pitch = newPitch;
        yaw = newYaw;
        if (timeout != Options.AFK_TIMEOUT.getIntegerValue() || !Options.TWEAK_AFK_TIMEOUT.getBooleanValue()) {
            timeout = Options.AFK_TIMEOUT.getIntegerValue();
            reset();
            return -1;
        }
        if (ticks > timeout) {
            if (ticks <= timeout + REARM_DELAY) {
                ticks++;
            }
            return -1;
        }
        return timeout - ticks++;
    }

    void tick(MinecraftClient client) {
        //? if <1.17 {
        /* int remaining = advance(client.player.getPitch(1.0F), client.player.getYaw(1.0F)); */
        //? } else {
        int remaining = advance(client.player.getPitch(), client.player.getYaw());
        //? }
        if (remaining < 0) {
            return;
        }
        if (remaining == 0) {
            perform(client, Options.AFK_ACTION.getStringValue().trim());
        } else if (remaining <= 600 && remaining % 2 == 0) {
            InfoUtils.printActionbarMessage("tweakfork.message.afk_detected", remaining / 20.0);
        }
    }

    enum Action { NONE, DISCONNECT, COMMAND, MESSAGE }

    static Action classify(String action) {
        if (action.isEmpty()) {
            return Action.NONE;
        }
        if (action.equals("/disconnect")) {
            return Action.DISCONNECT;
        }
        return action.startsWith("/") && action.length() > 1 ? Action.COMMAND : Action.MESSAGE;
    }

    private static void perform(MinecraftClient client, String action) {
        Action kind = classify(action);
        if (kind == Action.NONE) {
            return;
        }
        if (kind == Action.DISCONNECT) {
            disconnect(client);
            return;
        }
        //? if <1.19 {
        /* client.player.sendChatMessage(action); */
        //? } else {
        if (kind == Action.COMMAND) {
            client.player.networkHandler.sendChatCommand(action.substring(1));
        } else {
            client.player.networkHandler.sendChatMessage(action);
        }
        //? }
    }

    private static void disconnect(MinecraftClient client) {
        boolean local = client.isInSingleplayer();
        //? if >=1.21.6 {
        /*
        client.world.disconnect(Text.translatable("menu.disconnect"));
        Text reason = Text.translatable(local ? "menu.savingLevel" : "menu.disconnect");
        client.disconnect(new MessageScreen(reason), false);
        */
        //? } else if >=1.19 {
        client.world.disconnect();
        if (local) {
            client.disconnect(new MessageScreen(Text.translatable("menu.savingLevel")));
        } else {
            client.disconnect();
        }
        //? } else {
        /*
        client.world.disconnect();
        client.disconnect();
        */
        //? }

        TitleScreen title = new TitleScreen();
        var screen = local ? title : new MultiplayerScreen(title);
        //? if >=26.2 {
        /* client.gui.setScreen(screen); */
        //? } else if <1.17 {
        /* client.openScreen(screen); */
        //? } else {
        client.setScreen(screen);
        //? }
    }
}
