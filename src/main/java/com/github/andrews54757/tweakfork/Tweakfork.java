package com.github.andrews54757.tweakfork;

import com.github.andrews54757.tweakfork.gui.GuiItemList;
import com.google.common.collect.ImmutableList;
import fi.dy.masa.malilib.event.InitializationHandler;
import fi.dy.masa.malilib.event.InputEventHandler;
import fi.dy.masa.malilib.event.RenderEventHandler;
import fi.dy.masa.malilib.event.TickHandler;
import fi.dy.masa.malilib.gui.GuiBase;
import fi.dy.masa.malilib.hotkeys.IHotkey;
import fi.dy.masa.malilib.hotkeys.IKeybindManager;
import fi.dy.masa.malilib.hotkeys.IKeybindProvider;
import fi.dy.masa.malilib.hotkeys.IKeyboardInputHandler;
import fi.dy.masa.malilib.hotkeys.IMouseInputHandler;
import fi.dy.masa.malilib.util.InfoUtils;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;

import java.util.List;

public final class Tweakfork implements ClientModInitializer, IKeybindProvider, IKeyboardInputHandler, IMouseInputHandler {
    private final List<IHotkey> keys = ImmutableList.<IHotkey>builder()
            .addAll(Options.TWEAKS).addAll(Options.DISABLES).addAll(Options.HOTKEYS).build();
    private ClientWorld world;
    private boolean aspectRatio;
    private final AfkTimer afk = new AfkTimer();

    @Override
    public void onInitializeClient() {
        InitializationHandler.getInstance().registerInitializationHandler(() -> {
            InputEventHandler.getKeybindManager().registerKeybindProvider(this);
            InputEventHandler.getInputManager().registerKeyboardInputHandler(this);
            InputEventHandler.getInputManager().registerMouseInputHandler(this);
            TickHandler.getInstance().registerClientTickHandler(this::tick);
            ContainerOverlay overlay = new ContainerOverlay();
            RenderEventHandler.getInstance().registerWorldLastRenderer(overlay);
            //? if >=26.2 {
            /* RenderEventHandler.getInstance().registerInGameGuiRenderer(overlay); */
            //? }
            //? if <1.21 {
            /* LegacySelection.bind(); */
            //? }
            Options.OPEN_ITEM_LIST.getKeybind().setCallback((action, key) -> {
                GuiBase.openGui(GuiItemList.INSTANCE);
                return true;
            });
            Options.CONTAINER_SCANNER_CLEAR_CACHE.getKeybind().setCallback((action, key) -> {
                ContainerScanner.clearContainerScanCache();
                InfoUtils.printActionbarMessage("tweakfork.message.cache_cleared");
                return true;
            });
            Options.FLEXIBLE_BLOCK_PLACEMENT_HOLD.getKeybind().setCallback((action, key) -> {
                FlexiblePlacement.hold();
                return true;
            });
            Options.PLAY_KEY.getKeybind().setCallback((action, key) ->
                    Options.NOTE_PLAY_KEY.getBooleanValue() && NoteEditor.play());
        });
    }

    private void tick(MinecraftClient client) {
        if (aspectRatio != Options.TWEAK_STANDARD_ASPECT_RATIO.getBooleanValue()) {
            aspectRatio = !aspectRatio;
            client.onResolutionChanged();
        }
        if (world != client.world) {
            world = client.world;
            ContainerScanner.clearContainerScanCache();
            //? if <1.21 {
            /* LegacySelection.reset(); */
            //? }
            FlexiblePlacement.reset();
            afk.reset();
        }
        if (world != null && client.player != null && !client.isPaused()) {
            FlexiblePlacement.tick();
            //? if <1.21 {
            /* LegacySelection.tick(client); */
            //? }
            ContainerScanner.tick(client);
            afk.tick(client);
        }
    }

    @Override
    public void addKeysToMap(IKeybindManager manager) {
        keys.forEach(key -> manager.addKeybindToMap(key.getKeybind()));
    }

    @Override
    public void addHotkeys(IKeybindManager manager) {
        manager.addHotkeysForCategory("Tweakfork", "tweakfork.hotkeys", keys);
    }

    @Override
    //? if >=1.21.9 {
    /*
    public boolean onKeyInput(net.minecraft.client.input.KeyInput event, boolean pressed) {
        //? if >=26.3 {
        int key = event.keycode();
        //? } else {
        int key = event.key();
        //? }
    */
    //? } else {
    public boolean onKeyInput(int key, int scanCode, int modifiers, boolean pressed) {
    //? }
        afk.input();
        if (Options.NOTE_PLAY_KEY.getBooleanValue() && Options.PLAY_KEY.getKeybind().isKeybindHeld()) {
            return false;
        }
        return pressed && NoteEditor.key(key);
    }

    @Override
    //? if >=1.21.9 {
    /* public boolean onMouseClick(net.minecraft.client.gui.Click click, boolean pressed) { */
    //? } else {
    public boolean onMouseClick(int x, int y, int button, boolean pressed) {
    //? }
        afk.input();
        //? if <1.21 {
        /*
        if (pressed && LegacySelection.click(button)) {
            return true;
        }
        */
        //? }
        return false;
    }

    @Override
    //? if >=1.21.9 {
    /* public boolean onMouseScroll(double x, double y, double amount) { */
    //? } else {
    public boolean onMouseScroll(int x, int y, double amount) {
    //? }
        afk.input();
        return amount != 0 && Options.NOTE_SCROLL.getBooleanValue() && NoteEditor.scroll(amount);
    }
}
