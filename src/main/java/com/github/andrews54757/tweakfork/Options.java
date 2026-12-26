package com.github.andrews54757.tweakfork;

import com.github.andrews54757.tweakfork.util.WeatherOverrideMode;
import com.google.common.collect.ImmutableList;
import com.google.gson.JsonObject;
import fi.dy.masa.malilib.config.ConfigUtils;
import fi.dy.masa.malilib.config.IConfigBase;
import fi.dy.masa.malilib.config.options.ConfigBoolean;
import fi.dy.masa.malilib.config.options.ConfigBooleanHotkeyed;
import fi.dy.masa.malilib.config.options.ConfigHotkey;
import fi.dy.masa.malilib.config.options.ConfigInteger;
import fi.dy.masa.malilib.config.options.ConfigOptionList;
import fi.dy.masa.malilib.config.options.ConfigString;
import fi.dy.masa.malilib.config.options.ConfigStringList;
import fi.dy.masa.malilib.hotkeys.KeybindSettings;
//? if >=1.21.11 {
/* import fi.dy.masa.malilib.util.data.json.JsonUtils; */
//? } else {
import fi.dy.masa.malilib.util.JsonUtils;
//? }
import fi.dy.masa.malilib.util.restrictions.BlockRestriction;
import fi.dy.masa.malilib.util.restrictions.UsageRestriction.ListType;
import fi.dy.masa.tweakeroo.gui.GuiConfigs.ConfigGuiTab;

public final class Options {
    private Options() {}

    public static final BlockRestriction RIGHT_CLICK = new BlockRestriction();

    public static final ConfigInteger DAY_CYCLE_OVERRIDE_TIME = new ConfigInteger(
            "dayCycleOverrideTime", 0, 0, 24000,
            "The day time to use when overriding the daylight cycle time");
    public static final ConfigOptionList WEATHER_OVERRIDE_OPTION = new ConfigOptionList(
            "weatherOverrideOption", WeatherOverrideMode.CLEAR,
            "The weather to use when overriding the client weather");
    public static final ConfigInteger CONTAINER_SCAN_MIN_ITEMS = new ConfigInteger(
            "containerScanMinItems", 1, 1, 100000,
            "Minimum items a container needs to have to be displayed");
    public static final ConfigInteger CONTAINER_SCAN_MIN_TYPES = new ConfigInteger(
            "containerScanMinTypes", 1, 1, 100000,
            "Minimum item types a container needs to have to be displayed");
    public static final ConfigInteger AFK_TIMEOUT = new ConfigInteger(
            "afkTimeout", 2400, 200, 200000,
            "Number of ticks for AFK timeout");
    public static final ConfigString AFK_ACTION = new ConfigString(
            "afkAction", "/disconnect",
            "The action to perform on AFK timeout. /disconnect is default.");
    public static final ConfigBoolean AFK_IGNORE_INPUT = new ConfigBoolean(
            "afkIgnoreInput", false,
            "If enabled, the AFK timeout will not be reset by player inputs");
    public static final ConfigBoolean NOTE_SCROLL = new ConfigBoolean(
            "noteblockScroll", true,
            "If enabled, then you can change the note of the noteblock using the scrollwheel.");
    public static final ConfigBoolean NOTE_EDIT_LETTERS = new ConfigBoolean(
            "noteEditLetters", false,
            "When enabled, can use letter keys to set noteblock notes");
    public static final ConfigBoolean NOTE_PLAY_KEY = new ConfigBoolean(
            "notePlayKey", false,
            "When enabled, use key specified in Hotkeys -> notePlayKey to play current noteblock note");
    //? if <1.21 {
    /*
    public static final ConfigInteger SCAFFOLD_DISTANCE = new ConfigInteger(
            "scaffoldPlaceDistance", 5, 1, 20,
            "Maximum scaffold length");
    public static final ConfigBoolean SCAFFOLD_VANILLA = new ConfigBoolean(
            "scaffoldPlaceVanilla", false,
            "Extend upwards or forwards from the targeted block");
    public static final ConfigBoolean AREA_ALL = new ConfigBoolean(
            "areaSelectionUseAll", false,
            "Include air when adding an area to a coordinate list");
    public static final ConfigBoolean NO_HIT = new ConfigBoolean(
            "selectiveBlocksNoHit", true,
            "Ignore hidden blocks when targeting");
    public static final ConfigBoolean TRACK_PISTONS = new ConfigBoolean(
            "selectiveBlocksTrackPistons", false,
            "Follow listed blocks when moved by pistons");
    public static final ConfigBoolean HIDE_PARTICLES = new ConfigBoolean(
            "selectiveBlocksHideParticles", true,
            "Hide particles in filtered positions");
    public static final ConfigBoolean HIDE_ENTITIES = new ConfigBoolean(
            "selectiveBlocksHideEntities", false,
            "Hide entities in hidden blocks");
    public static final ConfigOptionList SELECTIVE_TYPE = new ConfigOptionList(
            "selectiveBlocksListType", ListType.NONE,
            "Select a coordinate list");
    public static final ConfigString SELECTIVE_WHITE = new ConfigString(
            "selectiveBlocksWhitelist", "",
            "Visible coordinates, x,y,z separated by pipes");
    public static final ConfigString SELECTIVE_BLACK = new ConfigString(
            "selectiveBlocksBlacklist", "",
            "Hidden coordinates, x,y,z separated by pipes");
    public static final ConfigHotkey AREA_ADD = new ConfigHotkey(
            "areaSelectionAddToList", "",
            "Add selection to the list");
    public static final ConfigHotkey AREA_REMOVE = new ConfigHotkey(
            "areaSelectionRemoveFromList", "",
            "Remove selection from the list");
    public static final ConfigHotkey AREA_OFFSET = new ConfigHotkey(
            "areaSelectionOffset", "LEFT_SHIFT",
            "Select the adjacent block");
    public static final ConfigBooleanHotkeyed SCAFFOLD = new ConfigBooleanHotkeyed(
            "tweakScaffoldPlace", false, "",
            "Extend blocks in a line");
    public static final ConfigBooleanHotkeyed AREA = new ConfigBooleanHotkeyed(
            "tweakAreaSelector", false, "",
            "Set corners with left and right clicks");
    public static final ConfigBooleanHotkeyed SELECTIVE = new ConfigBooleanHotkeyed(
            "tweakSelectiveBlocksRendering", false, "",
            "Filter rendered blocks by position");
    public static final ConfigBooleanHotkeyed OUTLINE = new ConfigBooleanHotkeyed(
            "tweakSelectiveBlocksRenderOutline", false, "",
            "Outline listed blocks");
    */
    //? }
    public static final ImmutableList<IConfigBase> GENERIC = ImmutableList.of(
            //? if <1.21 {
            /* SCAFFOLD_DISTANCE, SCAFFOLD_VANILLA, AREA_ALL, NO_HIT, HIDE_ENTITIES, TRACK_PISTONS, HIDE_PARTICLES, */
            //? }
            DAY_CYCLE_OVERRIDE_TIME,
            WEATHER_OVERRIDE_OPTION,
            CONTAINER_SCAN_MIN_ITEMS,
            CONTAINER_SCAN_MIN_TYPES,
            AFK_TIMEOUT,
            AFK_ACTION,
            AFK_IGNORE_INPUT,
            NOTE_SCROLL,
            NOTE_EDIT_LETTERS,
            NOTE_PLAY_KEY);

    public static final ConfigOptionList BLOCK_TYPE_RCLICK_RESTRICTION_MODE = new ConfigOptionList(
            "blockTypeRClickRestrictionMode", ListType.NONE,
            "Restrict blocks you can right click on.");
    public static final ConfigStringList BLOCK_TYPE_RCLICK_WHITELIST = new ConfigStringList(
            "blockTypeRClickWhiteList", ImmutableList.of(),
            "The blocks that allow right-clicks");
    public static final ConfigStringList BLOCK_TYPE_RCLICK_BLACKLIST = new ConfigStringList(
            "blockTypeRClickBlackList", ImmutableList.of(),
            "The blocks that block right-clicks");
    public static final ImmutableList<IConfigBase> LISTS = ImmutableList.of(
            //? if <1.21 {
            /* SELECTIVE_TYPE, SELECTIVE_WHITE, SELECTIVE_BLACK, */
            //? }
            BLOCK_TYPE_RCLICK_RESTRICTION_MODE,
            BLOCK_TYPE_RCLICK_WHITELIST,
            BLOCK_TYPE_RCLICK_BLACKLIST);

    public static final ConfigBoolean CHEST_MIRROR_FIX = new ConfigBoolean(
            "chestMirrorFix", false,
            "Fixes chest mirroring(eg, with litematica)");
    public static final ConfigBoolean LAVA_DESTROY_FIX = new ConfigBoolean(
            "lavaDestroyFix", false,
            "Prevent client-side lava damage prediction");
    public static final ImmutableList<IConfigBase> FIXES = ImmutableList.of(
            CHEST_MIRROR_FIX,
            LAVA_DESTROY_FIX);

    public static final ConfigHotkey OPEN_ITEM_LIST = new ConfigHotkey("openItemList", "", "Opens the item list gui");
    public static final ConfigHotkey CONTAINER_SCANNER_CLEAR_CACHE = new ConfigHotkey(
            "containerScannerClearCache", "",
            "Clears the container scanner cache");
    public static final ConfigHotkey PLAY_KEY = new ConfigHotkey("notePlayKey", "", "Plays current noteblock note");
    public static final ConfigHotkey FLEXIBLE_BLOCK_PLACEMENT_HOLD = new ConfigHotkey(
            "flexibleBlockPlacementHold", "", KeybindSettings.RELEASE_ALLOW_EXTRA,
            "Hold flexible block placement offset & rotation");
    public static final ImmutableList<ConfigHotkey> HOTKEYS = ImmutableList.of(
            //? if <1.21 {
            /* AREA_ADD, AREA_REMOVE, AREA_OFFSET, */
            //? }
            OPEN_ITEM_LIST,
            CONTAINER_SCANNER_CLEAR_CACHE,
            PLAY_KEY,
            FLEXIBLE_BLOCK_PLACEMENT_HOLD);

    public static final ConfigBooleanHotkeyed DISABLE_PACKET_LIGHT_UPDATES = new ConfigBooleanHotkeyed(
            "disablePacketLightUpdates", false, "",
            "Disables all packet light updates");
    public static final ConfigBooleanHotkeyed DISABLE_LIVING_ENTITY_RENDERING = new ConfigBooleanHotkeyed(
            "disableLivingEntityRendering", false, "",
            "Disables all living entity rendering (all entities with a health bar)");
    public static final ConfigBooleanHotkeyed DISABLE_ITEM_ENTITY_RENDERING = new ConfigBooleanHotkeyed(
            "disableItemEntityRendering", false, "",
            "Prevents all items from rendering");
    public static final ConfigBooleanHotkeyed DISABLE_OTHER_PLAYER_RENDERING = new ConfigBooleanHotkeyed(
            "disableOtherPlayerRendering", false, "",
            "Disables rendering of all players except yourself");
    public static final ConfigBooleanHotkeyed DISABLE_CONTAINER_SCAN_OUTLINES = new ConfigBooleanHotkeyed(
            "disableContainerScanOutlines", false, "",
            "Disables rendering container scan outlines");
    public static final ConfigBooleanHotkeyed DISABLE_NAMETAGS = new ConfigBooleanHotkeyed(
            "disableNametags", false, "",
            "Disables rendering name tags");
    public static final ConfigBooleanHotkeyed DISABLE_STRUCTURE_RENDERING = new ConfigBooleanHotkeyed(
            "disableStructureRendering", false, "",
            "Disables structure block rendering");
    public static final ConfigBooleanHotkeyed DISABLE_PHANTOM_SPAWNING = new ConfigBooleanHotkeyed(
            "disablePhantomSpawning", false, "",
            "Disable phantom spawning in the integrated server");
    //? if <1.21 {
    /*
    public static final ConfigBooleanHotkeyed BLOCK_EVENTS = new ConfigBooleanHotkeyed(
            "disableClientBlockEvents", false, "",
            "Ignore client block events");
    */
    //? }
    //? if <1.19 {
    /*
    public static final ConfigBooleanHotkeyed BOSS_BAR = new ConfigBooleanHotkeyed(
            "disableBossBar", false, "",
            "Hide boss bars");
    */
    //? }
    //? if <1.17 {
    /*
    public static final ConfigBooleanHotkeyed SIDEBAR = new ConfigBooleanHotkeyed(
            "disableScoreboardRendering", false, "",
            "Hide the scoreboard sidebar");
    */
    //? }
    public static final ImmutableList<ConfigBooleanHotkeyed> DISABLES = ImmutableList.of(
            //? if <1.17 {
            /* SIDEBAR, */
            //? }
            //? if <1.19 {
            /* BOSS_BAR, */
            //? }
            //? if <1.21 {
            /* BLOCK_EVENTS, */
            //? }
            DISABLE_PACKET_LIGHT_UPDATES,
            DISABLE_LIVING_ENTITY_RENDERING,
            DISABLE_ITEM_ENTITY_RENDERING,
            DISABLE_OTHER_PLAYER_RENDERING,
            DISABLE_CONTAINER_SCAN_OUTLINES,
            DISABLE_NAMETAGS,
            DISABLE_STRUCTURE_RENDERING,
            DISABLE_PHANTOM_SPAWNING);

    public static final ConfigBooleanHotkeyed STACK_FLEXIBLE = new ConfigBooleanHotkeyed(
            "stackFlexible", false, "",
            "Set rotation and offset independently while holding both hotkeys");
    public static final ConfigBooleanHotkeyed TWEAK_DAY_CYCLE_OVERRIDE = new ConfigBooleanHotkeyed(
            "tweakDayCycleOverride", false, "",
            "Overrides the time of day on the client only");
    public static final ConfigBooleanHotkeyed TWEAK_WEATHER_OVERRIDE = new ConfigBooleanHotkeyed(
            "tweakWeatherOverride", false, "",
            "Overrides the weather on the client only");
    public static final ConfigBooleanHotkeyed TWEAK_NO_SNEAK_SLOWDOWN = new ConfigBooleanHotkeyed(
            "tweakNoSneakSlowdown", false, "",
            "Disables slowdown when sneaking");
    public static final ConfigBooleanHotkeyed TWEAK_CONTAINER_SCAN = new ConfigBooleanHotkeyed(
            "tweakContainerScan", false, "",
            "Scans containers");
    public static final ConfigBooleanHotkeyed TWEAK_CONTAINER_SCAN_COUNTS = new ConfigBooleanHotkeyed(
            "tweakContainerScanCounts", false, "",
            "Enables/disables container scan counts rendering");
    public static final ConfigBooleanHotkeyed TWEAK_AFK_TIMEOUT = new ConfigBooleanHotkeyed(
            "tweakAfkTimeout", false, "",
            "When enabled, will perform an action after afking for a while");
    public static final ConfigBooleanHotkeyed TWEAK_NOTEBLOCK_EDIT = new ConfigBooleanHotkeyed(
            "tweakNoteblockEdit", false, "",
            "Turns on noteblock editing mode");
    public static final ConfigBooleanHotkeyed TWEAK_STANDARD_ASPECT_RATIO = new ConfigBooleanHotkeyed(
            "tweakStandardAspectRatio", false, "",
            "Forces 16:9 aspect ratio for the game.");
    public static final ImmutableList<ConfigBooleanHotkeyed> TWEAKS = ImmutableList.of(
            //? if <1.21 {
            /* SCAFFOLD, AREA, SELECTIVE, OUTLINE, */
            //? }
            STACK_FLEXIBLE,
            TWEAK_DAY_CYCLE_OVERRIDE,
            TWEAK_WEATHER_OVERRIDE,
            TWEAK_NO_SNEAK_SLOWDOWN,
            TWEAK_CONTAINER_SCAN,
            TWEAK_CONTAINER_SCAN_COUNTS,
            TWEAK_AFK_TIMEOUT,
            TWEAK_NOTEBLOCK_EDIT,
            TWEAK_STANDARD_ASPECT_RATIO);

    public static ImmutableList<? extends IConfigBase> forTab(ConfigGuiTab tab) {
        return switch (tab) {
            //? if >=1.21.11 {
            /*
            case ALL -> ImmutableList.<IConfigBase>builder().addAll(GENERIC).addAll(FIXES).addAll(LISTS)
                    .addAll(TWEAKS).addAll(DISABLES).addAll(HOTKEYS).build();
            */
            //? }
            case GENERIC -> GENERIC;
            case FIXES -> FIXES;
            case LISTS -> LISTS;
            //? if <1.17 {
            /*
            case TWEAK_TOGGLES, TWEAK_HOTKEYS -> TWEAKS;
            case DISABLE_TOGGLES, DISABLE_HOTKEYS -> DISABLES;
            case PLACEMENT -> ImmutableList.of();
            */
            //? } else {
            case TWEAKS -> TWEAKS;
            case DISABLES -> DISABLES;
            //? }
            case GENERIC_HOTKEYS -> HOTKEYS;
        };
    }

    // Tweakeroo renamed the server sync settings and moved them to Generic.
    // Never replace an existing stock setting when importing a fork config.
    private static void migrateSync(JsonObject root) {
        JsonObject generic = JsonUtils.getNestedObject(root, "Generic", true);
        if (generic == null) {
            return;
        }
        if (!generic.has("entityDataSyncCacheTimeout") && generic.has("serverDataSyncCacheTimeout")) {
            generic.add("entityDataSyncCacheTimeout", generic.get("serverDataSyncCacheTimeout"));
            if (!generic.has("entityDataSyncCacheRefresh")) {
                generic.addProperty("entityDataSyncCacheRefresh", 0);
            }
        }
        JsonObject toggles = JsonUtils.getNestedObject(root, "TweakToggles", false);
        JsonObject keys = JsonUtils.getNestedObject(root, "TweakHotkeys", false);
        for (String suffix : new String[] {"", "Backup"}) {
            String old = "tweakServerDataSync" + suffix;
            String name = "entityDataSync" + suffix;
            if (!generic.has(name) && toggles != null && toggles.has(old)) {
                JsonObject option = new JsonObject();
                option.add("enabled", toggles.get(old));
                if (keys != null && keys.has(old)) {
                    option.add("hotkey", keys.get(old));
                }
                generic.add(name, option);
            }
        }
    }

    public static void read(JsonObject root) {
        migrateSync(root);
        ConfigUtils.readConfigBase(root, "Generic", GENERIC);
        ConfigUtils.readConfigBase(root, "Lists", LISTS);
        ConfigUtils.readConfigBase(root, "Fixes", FIXES);
        ConfigUtils.readConfigBase(root, "GenericHotkeys", HOTKEYS);
        ConfigUtils.readHotkeyToggleOptions(root, "TweakHotkeys", "TweakToggles", TWEAKS);
        ConfigUtils.readHotkeyToggleOptions(root, "DisableHotkeys", "DisableToggles", DISABLES);
        RIGHT_CLICK.setListType((ListType) BLOCK_TYPE_RCLICK_RESTRICTION_MODE.getOptionListValue());
        RIGHT_CLICK.setListContents(BLOCK_TYPE_RCLICK_BLACKLIST.getStrings(), BLOCK_TYPE_RCLICK_WHITELIST.getStrings());
    }

    public static void write(JsonObject root) {
        ConfigUtils.writeConfigBase(root, "Generic", GENERIC);
        ConfigUtils.writeConfigBase(root, "Lists", LISTS);
        ConfigUtils.writeConfigBase(root, "Fixes", FIXES);
        ConfigUtils.writeConfigBase(root, "GenericHotkeys", HOTKEYS);
        // The fork used FeatureToggle, whose values are plain booleans.
        ConfigUtils.writeHotkeys(root, "TweakHotkeys", TWEAKS);
        JsonObject toggles = JsonUtils.getNestedObject(root, "TweakToggles", true);
        TWEAKS.forEach(toggle -> toggles.addProperty(toggle.getName(), toggle.getBooleanValue()));
        ConfigUtils.writeHotkeyToggleOptions(root, "DisableHotkeys", "DisableToggles", DISABLES);
    }
}
