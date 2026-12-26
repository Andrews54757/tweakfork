package com.github.andrews54757.tweakfork;

//? if <1.21 {
/*
import fi.dy.masa.malilib.config.options.ConfigString;
import fi.dy.masa.malilib.util.restrictions.UsageRestriction.ListType;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.StringJoiner;

// Older Tweakeroo builds have no area selector or scaffold placement.
public final class LegacySelection {
    static BlockPos first, second;
    // Keep original positions for config serialization. Pistons affect this
    // world's view only, and can move adjacent blocks in a single operation.
    private static final Positions white = new Positions(Options.SELECTIVE_WHITE);
    private static final Positions black = new Positions(Options.SELECTIVE_BLACK);
    private static boolean dirty;
    private static ListType lastType;
    private static boolean enabled;
    private static volatile Filter filter = new Filter(ListType.NONE, Set.of());

    private record Filter(ListType type, Set<Long> entries) {}

    static void bind() {
        Options.AREA_ADD.getKeybind().setCallback((action, key) -> edit(true));
        Options.AREA_REMOVE.getKeybind().setCallback((action, key) -> edit(false));
    }

    static void reset() {
        first = second = null;
        white.clear();
        black.clear();
        filter = new Filter(ListType.NONE, Set.of());
    }

    static boolean click(int button) {
        var client = MinecraftClient.getInstance();
        if (client.currentScreen != null || !Options.AREA.getBooleanValue() || (button != 0 && button != 1)) {
            return false;
        }
        if (client.crosshairTarget instanceof BlockHitResult hit && hit.getType() == HitResult.Type.BLOCK) {
            BlockPos pos = hit.getBlockPos();
            if (Options.AREA_OFFSET.getKeybind().isKeybindHeld()) {
                pos = pos.offset(hit.getSide());
            }
            if (button == 0) {
                first = pos;
            } else {
                second = pos;
            }
        }
        return true;
    }

    static Set<Long> parse(String text) {
        Set<Long> entries = new LinkedHashSet<>();
        for (String part : text.split("\\|")) {
            String[] xyz = part.trim().split(",");
            if (xyz.length < 3) {
                continue;
            }
            try {
                BlockPos pos = new BlockPos(Integer.parseInt(xyz[0]), Integer.parseInt(xyz[1]),
                        Integer.parseInt(xyz[2]));
                entries.add(pos.asLong());
            } catch (NumberFormatException ignored) {
                // Preserve the other coordinates while a field is being edited.
            }
        }
        return entries;
    }

    private static final class Positions {
        final ConfigString config;
        final Map<Long, Long> positions = new LinkedHashMap<>();
        String source;
        Set<Long> visible = Set.of();

        Positions(ConfigString config) {
            this.config = config;
        }

        void clear() {
            source = null;
            positions.clear();
            visible = Set.of();
        }

        void load() {
            String value = config.getStringValue();
            if (value.equals(source)) {
                return;
            }
            positions.clear();
            for (long key : parse(value)) {
                positions.put(key, key);
            }
            source = value;
            publish();
        }

        void publish() {
            visible = Set.copyOf(positions.values());
            dirty = true;
        }

        void save() {
            StringJoiner text = new StringJoiner("|");
            for (long key : positions.keySet()) {
                BlockPos pos = BlockPos.fromLong(key);
                text.add(pos.getX() + "," + pos.getY() + "," + pos.getZ());
            }
            source = text.toString();
            config.setValueFromString(source);
            publish();
        }

        void move(Set<Long> blocks, Direction direction) {
            load();
            if (Collections.disjoint(blocks, visible)) {
                return;
            }
            positions.replaceAll((original, current) -> blocks.contains(current)
                    ? BlockPos.fromLong(current).offset(direction).asLong() : current);
            publish();
        }
    }

    static boolean edit(boolean add) {
        var type = (ListType) Options.SELECTIVE_TYPE.getOptionListValue();
        if (first == null || second == null || type == ListType.NONE) {
            return false;
        }
        Positions data = type == ListType.WHITELIST ? white : black;
        data.load();
        if (add) {
            for (BlockPos pos : BlockPos.iterate(first, second)) {
                if (!Options.AREA_ALL.getBooleanValue() && MinecraftClient.getInstance().world.getBlockState(pos).isAir()) {
                    continue;
                }
                long key = pos.asLong();
                if (!data.visible.contains(key)) {
                    data.positions.putIfAbsent(key, key);
                }
            }
        } else {
            data.positions.values().removeIf(key -> inside(BlockPos.fromLong(key)));
        }
        data.save();
        return true;
    }

    public static void moved(List<BlockPos> blocks, Direction direction) {
        if (!Options.TRACK_PISTONS.getBooleanValue() || blocks.isEmpty() ||
                !(Options.SELECTIVE.getBooleanValue() || Options.OUTLINE.getBooleanValue())) {
            return;
        }
        Set<Long> keys = new HashSet<>();
        for (BlockPos pos : blocks) {
            keys.add(pos.asLong());
        }
        white.move(keys, direction);
        black.move(keys, direction);
    }

    static void tick(MinecraftClient client) {
        if (refresh()) {
            client.worldRenderer.reload();
        }
    }

    static boolean refresh() {
        ListType type = (ListType) Options.SELECTIVE_TYPE.getOptionListValue();
        white.load();
        black.load();
        Positions data = type == ListType.WHITELIST ? white : black;
        boolean active = Options.SELECTIVE.getBooleanValue();
        if (dirty || lastType != type || active != enabled) {
            boolean reload = active || enabled;
            enabled = active;
            lastType = type;
            dirty = false;
            // Worker threads only see a completed snapshot.
            filter = new Filter(active ? type : ListType.NONE, data.visible);
            return reload;
        }
        return false;
    }

    public static boolean hidden(BlockPos pos) {
        Filter snapshot = filter;
        return snapshot.type != ListType.NONE &&
                (snapshot.type == ListType.BLACKLIST) == snapshot.entries.contains(pos.asLong());
    }

    static Set<Long> outlines(boolean whitelist) {
        if (!Options.OUTLINE.getBooleanValue()) {
            return Set.of();
        }
        return whitelist ? white.visible : black.visible;
    }

    static boolean selected(BlockPos pos) {
        if (!Options.AREA.getBooleanValue() || first == null || second == null) {
            return true;
        }
        return inside(pos);
    }

    private static boolean inside(BlockPos pos) {
        return between(pos.getX(), first.getX(), second.getX()) && between(pos.getY(), first.getY(), second.getY())
                && between(pos.getZ(), first.getZ(), second.getZ());
    }

    private static boolean between(int n, int a, int b) {
        return n >= Math.min(a,b) && n <= Math.max(a,b);
    }

    static boolean isInReach(BlockPos pos, ClientPlayerEntity player, double reach) {
        //? if <1.15 {
        double x = player.x - pos.getX() - 0.5;
        double y = player.y + player.getEyeHeight(player.getPose()) - pos.getY() - 0.5;
        double z = player.z - pos.getZ() - 0.5;
        //? } else {
        double x = player.getX() - pos.getX() - 0.5;
        double y = player.getY() + player.getEyeHeight(player.getPose()) - pos.getY() - 0.5;
        double z = player.getZ() - pos.getZ() - 0.5;
        //? }
        return x * x + y * y + z * z <= reach * reach;
    }

    public static BlockPos scaffold(ClientWorld world, ClientPlayerEntity player, ItemStack stack,
                                    BlockPos pos, Direction side) {
        if (!(stack.getItem() instanceof BlockItem item)) {
            return null;
        }
        //? if >=1.20.5 {
        double reach = player.getBlockInteractionRange();
        //? } else {
        double reach = MinecraftClient.getInstance().interactionManager.getReachDistance();
        //? }
        for (int i = 0; i < Options.SCAFFOLD_DISTANCE.getIntegerValue(); i++) {
            pos = pos.offset(side);
            if (!isInReach(pos, player, reach)) {
                return null;
            }
            var state = world.getBlockState(pos);
            if (state.getBlock() != item.getBlock()) {
                //? if >=1.20 {
                return state.isAir() || state.isReplaceable() ? pos : null;
                //? } else {
                return state.isAir() || state.getMaterial().isReplaceable() ? pos : null;
                //? }
            }
        }
        return null;
    }
}
*/
//? }
