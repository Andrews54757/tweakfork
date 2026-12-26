package com.github.andrews54757.tweakfork;

import com.github.andrews54757.tweakfork.items.ItemList;
//? if >=1.21 {
import fi.dy.masa.tweakeroo.config.FeatureToggle;
import fi.dy.masa.tweakeroo.tweaks.RenderTweaks;
import fi.dy.masa.tweakeroo.util.MiscUtils;
//? }
import net.minecraft.block.*;
//? if >=26.1 {
/* import net.minecraft.world.level.block.state.BlockState; */
//? }
import net.minecraft.block.entity.LockableContainerBlockEntity;
import net.minecraft.block.entity.ShulkerBoxBlockEntity;
import net.minecraft.block.enums.ChestType;
import net.minecraft.client.MinecraftClient;
//? if >=1.18 {
import net.minecraft.entity.mob.ShulkerEntity;
//? }
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.util.ActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Direction;
//? if <1.19 || >=26.2 {
/* import net.minecraft.util.math.Vec3d; */
//? }
import net.minecraft.world.chunk.WorldChunk;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class ContainerScanner {
    public static final Map<Long, ContainerEntry> CACHE = new HashMap<>();
    static final Set<Long> highlighted = new HashSet<>();
    // Both halves may be in reach, or only the left half may be selected.
    // Keep a single entry for totals and resolve either hit to that entry.
    private static final Map<Long, ContainerEntry> targets = new HashMap<>();
    private static ContainerEntry pending;
    private static int syncId = -1;
    private static int waitTicks;
    private static int refresh;
    private static boolean requesting;
    private static int cooldown;

    public enum Status { UNKNOWN, WAITING, SCANNED, BLOCKED }

    public static final class ContainerEntry {
        public final BlockPos pos;
        public ItemStack[] contentList;
        public Status status = Status.UNKNOWN;
        int itemCount, typeCount;
        boolean areSlotsCovered, isFull;
        private final ScreenHandlerType<?> screen;
        private final int slots;
        private long retryAt;

        ContainerEntry(BlockPos pos, ScreenHandlerType<?> screen, int slots) {
            this.pos = pos;
            this.screen = screen;
            this.slots = slots;
        }

        void record(List<ItemStack> stacks) {
            contentList = new ItemStack[slots];
            Set<Item> types = new HashSet<>();
            itemCount = 0;
            areSlotsCovered = isFull = true;
            for (int i = 0; i < slots; i++) {
                ItemStack stack = stacks.get(i);
                contentList[i] = stack;
                if (stack.isEmpty()) {
                    areSlotsCovered = isFull = false;
                } else {
                    types.add(stack.getItem());
                    itemCount += stack.getCount();
                    if (stack.getCount() < stack.getMaxCount()) {
                        isFull = false;
                    }
                }
            }
            typeCount = types.size();
            status = Status.SCANNED;
        }
    }

    static ContainerEntry describe(BlockPos pos, BlockState state) {
        Block block = state.getBlock();
        if (block instanceof ChestBlock) {
            ChestType type = state.get(ChestBlock.CHEST_TYPE);
            if (type == ChestType.LEFT) {
                pos = pos.offset(ChestBlock.getFacing(state));
            }
            if (type != ChestType.SINGLE) {
                return new ContainerEntry(pos, ScreenHandlerType.GENERIC_9X6, 54);
            }
            return new ContainerEntry(pos, ScreenHandlerType.GENERIC_9X3, 27);
        }
        if (block instanceof BarrelBlock) {
            return new ContainerEntry(pos, ScreenHandlerType.GENERIC_9X3, 27);
        }
        if (block instanceof DispenserBlock) {
            return new ContainerEntry(pos, ScreenHandlerType.GENERIC_3X3, 9);
        }
        if (block instanceof HopperBlock) {
            return new ContainerEntry(pos, ScreenHandlerType.HOPPER, 5);
        }
        if (block instanceof FurnaceBlock) {
            return new ContainerEntry(pos, ScreenHandlerType.FURNACE, 3);
        }
        if (block instanceof BlastFurnaceBlock) {
            return new ContainerEntry(pos, ScreenHandlerType.BLAST_FURNACE, 3);
        }
        if (block instanceof SmokerBlock) {
            return new ContainerEntry(pos, ScreenHandlerType.SMOKER, 3);
        }
        if (block instanceof BrewingStandBlock) {
            return new ContainerEntry(pos, ScreenHandlerType.BREWING_STAND, 5);
        }
        if (block instanceof ShulkerBoxBlock) {
            return new ContainerEntry(pos, ScreenHandlerType.SHULKER_BOX, 27);
        }
        //? if >=1.20.4 {
        if (block instanceof CrafterBlock) {
            return new ContainerEntry(pos, ScreenHandlerType.CRAFTER_3X3, 9);
        }
        //? }
        return null;
    }

    private static boolean selected(BlockPos pos) {
        //? if <1.21 {
        /* return LegacySelection.selected(pos); */
        //? } else {
        var area = RenderTweaks.AREA_SELECTION;
        return !FeatureToggle.TWEAK_AREA_SELECTOR.getBooleanValue() ||
                area.pos1 == null || area.pos2 == null || RenderTweaks.isInSelection(pos);
        //? }
    }

    private static void discover(MinecraftClient client) {
        targets.clear();
        //? if <1.18 {
        /* int radius = client.options.viewDistance; */
        //? } else if <1.19 {
        /* int radius = client.options.getViewDistance(); */
        //? } else {
        int radius = client.options.getViewDistance().getValue();
        //? }
        //? if <1.17 {
        /* ChunkPos center = new ChunkPos(client.player.getBlockPos()); */
        //? } else {
        ChunkPos center = client.player.getChunkPos();
        //? }
        for (int x = center.x - radius; x <= center.x + radius; x++) {
            for (int z = center.z - radius; z <= center.z + radius; z++) {
                //? if <1.15 {
                /*
                WorldChunk chunk = client.world.getChunkManager().getChunk(
                        x, z, net.minecraft.world.chunk.ChunkStatus.FULL, false);
                */
                //? } else {
                WorldChunk chunk = client.world.getChunkManager().getWorldChunk(x, z);
                //? }
                if (chunk == null) {
                    continue;
                }
                for (var be : chunk.getBlockEntities().values()) {
                    BlockPos pos = be.getPos();
                    if (be instanceof LockableContainerBlockEntity && selected(pos)) {
                        ContainerEntry next = describe(pos, be.getCachedState());
                        if (next == null) {
                            continue;
                        }
                        ContainerEntry entry = CACHE.get(next.pos.asLong());
                        if (entry == null || entry.screen != next.screen) {
                            entry = next;
                            CACHE.put(entry.pos.asLong(), entry);
                        }
                        targets.put(pos.asLong(), entry);
                    }
                }
            }
        }
    }

    private static boolean chestBlocked(MinecraftClient mc, BlockPos pos) {
        //? if <1.15 {
        /* return com.github.andrews54757.tweakfork.mixin.ChestAccess.tweakfork$blocked(mc.world, pos); */
        //? } else {
        return ChestBlock.isChestBlocked(mc.world, pos);
        //? }
    }

    private static boolean blocked(MinecraftClient mc, BlockPos pos, BlockState state) {
        if (state.getBlock() instanceof ChestBlock) {
            if (chestBlocked(mc, pos)) {
                return true;
            }
            return state.get(ChestBlock.CHEST_TYPE) != ChestType.SINGLE
                    && chestBlocked(mc, pos.offset(ChestBlock.getFacing(state)));
        }
        if (mc.world.getBlockEntity(pos) instanceof ShulkerBoxBlockEntity box && !mc.player.isSpectator() &&
                box.getAnimationStage() == ShulkerBoxBlockEntity.AnimationStage.CLOSED) {
            Direction facing = state.get(ShulkerBoxBlock.FACING);
            //? if <1.18 {
            /*
            // Only check the half-block swept by the lid.
            int dx = facing.getOffsetX();
            int dy = facing.getOffsetY();
            int dz = facing.getOffsetZ();
            var lid = new net.minecraft.util.math.Box(pos).offset(dx * 0.75, dy * 0.75, dz * 0.75)
                    .expand(-Math.abs(dx) * 0.25, -Math.abs(dy) * 0.25, -Math.abs(dz) * 0.25);
            */
            //? } else if <1.20.5 {
            /* var lid = ShulkerEntity.calculateBoundingBox(facing, 0F, 0.5F).offset(pos); */
            //? } else if <1.21.4 {
            /* var lid = ShulkerEntity.calculateBoundingBox(1F, facing, 0F, 0.5F).offset(pos); */
            //? } else if >=26.2 {
            /* var lid = ShulkerEntity.calculateBoundingBox(1F, facing, 0F, 0.5F, Vec3d.atBottomCenterOf(pos)); */
            //? } else {
            var lid = ShulkerEntity.calculateBoundingBox(1F, facing, 0F, 0.5F, pos.toBottomCenterPos());
            //? }
            return !mc.world.isSpaceEmpty(lid.contract(1.0E-6));
        }
        return false;
    }

    private static BlockHitResult hitAtCenter(BlockPos pos) {
        //? if <1.19 {
        /* var center = new Vec3d(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5); */
        //? } else if >=26.2 {
        /* var center = Vec3d.atCenterOf(pos); */
        //? } else {
        var center = pos.toCenterPos();
        //? }
        return new BlockHitResult(center, Direction.UP, pos.toImmutable(), false);
    }

    static void tick(MinecraftClient mc) {
        if (pending != null) {
            if (++waitTicks >= 100 || !Options.TWEAK_CONTAINER_SCAN.getBooleanValue()) {
                finish(false);
            }
            return;
        }
        if (cooldown > 0) {
            cooldown--;
            return;
        }
        if (!Options.TWEAK_CONTAINER_SCAN.getBooleanValue() || !BlockInteraction.canInteract(mc)
                || mc.player.isUsingItem()) {
            return;
        }
        if (refresh-- <= 0) {
            discover(mc);
            refresh = 40;
        }
        //? if <1.20.5 {
        /* double reach = mc.interactionManager.getReachDistance(); */
        //? } else {
        double reach = Math.min(mc.player.getBlockInteractionRange(), 6);
        //? }
        //? if <1.21 {
        /* BlockPos head = mc.player.getBlockPos().up(); */
        //? } else {
        BlockPos head = MiscUtils.getPlayerHeadPos(mc.player);
        //? }
        int r = (int) Math.ceil(reach);
        //? if <1.16 {
        /* for (BlockPos pos : BlockPos.iterate(head.add(-r, -r, -r), head.add(r, r, r))) { */
        //? } else if >=26.3 {
        /* for (BlockPos pos : BlockPos.withinManhattan(head, r * 3)) { */
        //? } else {
        for (BlockPos pos : BlockPos.iterateOutwards(head, r, r, r)) {
        //? }
            ContainerEntry entry = targets.get(pos.asLong());
            if (entry == null || entry.status == Status.SCANNED || entry.retryAt > mc.world.getTime()) {
                continue;
            }
            //? if <1.21 {
            /* boolean inReach = LegacySelection.isInReach(pos, mc.player, reach); */
            //? } else {
            boolean inReach = MiscUtils.isInReach(pos, mc.player, reach);
            //? }
            if (!inReach || !selected(pos)) {
                continue;
            }
            BlockState state = mc.world.getBlockState(pos);
            ContainerEntry current = describe(pos, state);
            if (current == null || current.screen != entry.screen || !current.pos.equals(entry.pos)) {
                targets.remove(pos.asLong());
                continue;
            }
            if (blocked(mc, pos, state)) {
                entry.status = Status.BLOCKED;
                continue;
            }
            begin(entry);
            try {
                sent(BlockInteraction.useMainHand(mc, hitAtCenter(pos)));
            } catch (RuntimeException | Error failure) {
                requesting = false;
                finish(false);
                throw failure;
            }
            return;
        }
    }

    static void begin(ContainerEntry entry) {
        pending = entry;
        waitTicks = 0;
        entry.status = Status.WAITING;
        requesting = true;
    }

    static void sent(ActionResult result) {
        requesting = false;
        if (pending != null && (result == ActionResult.FAIL || result == ActionResult.PASS)) {
            finish(false);
        }
    }

    // The screen packet has no block position. An intervening user click
    // invalidates our attribution even if it opens the same kind of container.
    public static void onInteraction() {
        if (!requesting) {
            if (pending != null) {
                finish(false);
            }
            // Give manual block interactions priority even between scans.
            if (Options.TWEAK_CONTAINER_SCAN.getBooleanValue()) {
                cooldown = 20;
            }
        }
    }

    // Both callbacks run after vanilla's main-thread handoff. Leave unrelated
    // screens and the player's own inventory packets to vanilla.
    public static boolean open(ScreenHandlerType<?> screen, int id) {
        if (pending == null) {
            return false;
        }
        if (id <= 0 || syncId != -1 || screen != pending.screen || !Options.TWEAK_CONTAINER_SCAN.getBooleanValue()) {
            finish(false);
            return false;
        }
        syncId = id;
        return true;
    }

    public static boolean inventory(int id, List<ItemStack> stacks) {
        if (pending == null || syncId < 0 || syncId != id) {
            return false;
        }
        if (stacks.size() >= pending.slots) {
            pending.record(stacks);
        }
        finish(pending.status == Status.SCANNED);
        return true;
    }

    private static void finish(boolean success) {
        if (!success) {
            // A denied or unanswered request must not starve other containers in reach.
            cooldown = 20;
            pending.status = Status.BLOCKED;
            var world = MinecraftClient.getInstance().world;
            if (world != null) {
                pending.retryAt = world.getTime() + 100;
            }
        }
        var network = MinecraftClient.getInstance().getNetworkHandler();
        if (syncId >= 0 && network != null) {
            network.sendPacket(new CloseHandledScreenC2SPacket(syncId));
        }
        syncId = -1;
        pending = null;
    }

    public static void clearContainerScanCache() {
        if (pending != null) {
            finish(false);
        }
        cooldown = 0;
        targets.clear();
        CACHE.clear();
        ItemList.INSTANCE.clearSelected();
        refresh = 0;
    }

    public static void setContainerOverlayData(Set<Long> positions) {
        highlighted.clear();
        highlighted.addAll(positions);
    }
}
