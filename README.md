# Tweakfork

Tweakfork adds a few tweaks to [Tweakeroo](https://github.com/maruohon/tweakeroo) to make life a little easier.

## Installation

Put Tweakfork, Tweakeroo, MaLiLib and [Fabric API](https://modrinth.com/mod/fabric-api) in your Fabric `mods` folder.
If you're upgrading from the standalone fork, remove the old JAR and keep `config/tweakeroo.json`.
Open Tweakeroo's settings with **X + C**.

<details>
<summary>Supported Tweakeroo and MaLiLib by Minecraft Version</summary>

For a range, use the Tweakfork JAR named after the last version in the row.

| Minecraft | Tweakeroo | MaLiLib |
| --- | --- | --- |
| 26.4–26.4.1 | [0.31.2](https://modrinth.com/mod/tweakeroo/version/LLXaatVp) | [0.31.1](https://modrinth.com/mod/malilib/version/yh6oUbFh) |
| 26.3 | [0.30.2](https://modrinth.com/mod/tweakeroo/version/LNlRchs3) | [0.30.3](https://modrinth.com/mod/malilib/version/231JjEDd) |
| 26.2 | [0.29.6](https://modrinth.com/mod/tweakeroo/version/BHkDij3z) | [0.29.7](https://modrinth.com/mod/malilib/version/BnTeF91q) |
| 26.1–26.1.2 | [0.28.11](https://modrinth.com/mod/tweakeroo/version/SrsmejtG) | [0.28.13](https://modrinth.com/mod/malilib/version/DbwDFxI9) |
| 1.21.11 | [0.27.16](https://modrinth.com/mod/tweakeroo/version/cmR1ZmVH) | [0.27.21](https://modrinth.com/mod/malilib/version/LqY0Qpks) |
| 1.21.9–1.21.10 | [0.26.5](https://modrinth.com/mod/tweakeroo/version/cNQrsScQ) | [0.26.7](https://modrinth.com/mod/malilib/version/PdAcB2av) |
| 1.21.6–1.21.8 | [0.25.6](https://modrinth.com/mod/tweakeroo/version/gyi2D8hb) | [0.25.7](https://modrinth.com/mod/malilib/version/2kC79eY3) |
| 1.21.5 | [0.24.3](https://modrinth.com/mod/tweakeroo/version/fOZoIok9) | [0.24.3](https://modrinth.com/mod/malilib/version/YrRUsIk9) |
| 1.21.4 | [0.23.6](https://modrinth.com/mod/tweakeroo/version/tuipaoCU) | [0.23.5](https://modrinth.com/mod/malilib/version/ifi4uRpL) |
| 1.21.2–1.21.3 | [0.22.8](https://modrinth.com/mod/tweakeroo/version/uBGANpxg) | [0.22.8](https://modrinth.com/mod/malilib/version/YyAlxssn) |
| 1.21–1.21.1 | [0.21.61](https://modrinth.com/mod/tweakeroo/version/XweKE6fy) | [0.21.10](https://modrinth.com/mod/malilib/version/C99LEy6r) |
| 1.20.6 | [0.20.0](https://modrinth.com/mod/tweakeroo/version/OzjpoU5e) | [0.19.0](https://modrinth.com/mod/malilib/version/QMD2DLj9) |
| 1.20.4 | [0.19.4](https://modrinth.com/mod/tweakeroo/version/ZuvsKacQ) | [0.18.3](https://modrinth.com/mod/malilib/version/YYfmFXPZ) |
| 1.20.2 | [0.18.0](https://modrinth.com/mod/tweakeroo/version/IacoE7bY) | [0.17.0](https://modrinth.com/mod/malilib/version/wzI0QkCv) |
| 1.20.1 | [0.17.1](https://modrinth.com/mod/tweakeroo/version/mb6K7CK1) | [0.16.3](https://modrinth.com/mod/malilib/version/V7yLDtJV) |
| 1.19.4 | [0.16.0](https://modrinth.com/mod/tweakeroo/version/fi1NQ5q5) | [0.15.4](https://modrinth.com/mod/malilib/version/jYVl3riT) |
| 1.18.2 | [0.13.3](https://modrinth.com/mod/tweakeroo/version/FivAjAMb) | [0.12.1](https://modrinth.com/mod/malilib/version/V21ryIsV) |
| 1.17.1 | [0.11.0](https://modrinth.com/mod/tweakeroo/version/FCN35S1h) | [0.10.0-dev.26](https://modrinth.com/mod/malilib/version/HljUtdhE) |
| 1.16.5 | [0.10.0-dev.20210917.191839](https://modrinth.com/mod/tweakeroo/version/mDKIvyOt) | [0.10.0-dev.21+arne.8](https://modrinth.com/mod/malilib/version/Lav6afIY) |
| 1.15.2 | [0.10.0-dev.20210124.111151](https://modrinth.com/mod/tweakeroo/version/Jfl5MD5i) | [0.10.0-dev.21+arne.3](https://modrinth.com/mod/malilib/version/yn5ciBxa) |
| 1.14.4 | [0.10.0-dev.20191218.170529](https://modrinth.com/mod/tweakeroo/version/7oPKZeA4) | [0.10.0-dev.20+arne.2](https://modrinth.com/mod/malilib/version/ROauLEoP) |

</details>

## Tweaks

1. Multi-layer block break restriction -> can prevent you from making potholes in the ground when speedmining
2. Block break whitelist/blacklist restriction -> can prevent you from accidentally mining the wrong block and flooding your redstone
3. Block based right click whitelist/blacklist restriction -> can prevent you from accidentally placing water outside of cauldrons and flooding your redstone
4. Toggleable flexible block placement -> may save you from arthritis
5. Stacking flexible block placement -> apply rotation to adjacent/offset placements
6. tweakHideScoreboard -> may save your sanity when servers turn on sidebar scoreboards during big digs
7. disableClientBlockEvents -> stops client side piston lag
8. disableStructureRendering -> disables structure block rendering. (bounding box, etc)
9. Fixed afterClicker with accurate placement protocol -> so placing repeaters isn't pain
10. tweakDayCycleOverride -> Overrides the time of day client-side
11. tweakNoSneakSlowdown -> Doesnt slow you down when you sneak
12. tweakScaffoldPlace -> Place blocks in a similar way to how scaffold placing works.
13. disableNametags -> Disables nametag rendering for unobstrusive replays
14. disableBossBar -> Disables the boss bar rendering
15. chestMirrorFix -> Fixes wonky chest mirroring behavior (works with litematica).
16. lavaDestroyFix -> Fixes [MC-246465](https://bugs.mojang.com/browse/MC-246465).
17. tweakAfkTimeout -> Automatically disconnects you (or does command/send chat) when afk.
18. tweakWeatherOverride -> Overrides the weather client side
19. tweakContainerScan -> Scans containers and tells you how many items/types are in it. Useful for debugging storage tech.
    * Easily see which containers have items or not
    * Compile a list of all the items it found
    * Search the list and click to easily find the location of the items.
    * To use, set the `openItemList` hotkey in Hotkeys.
20. Selectively Visible Blocks -> Allows you to make nice replays/vids with transparent parts (Works with optifucked and sodium+iris). Selectively renders blocks depending on position based white/blacklists.
    * Lists.selectiveBlocksWhitelist and Lists.selectiveBlocksBlacklist -> strings encoding the white/blacklists. Format: `x,y,z|x2,y2,z2|...`
    * tweakAreaSelector -> allows you to add/remove selection from list easily with areaSelectionAddToList and areaSelectionRemoveFromList hotkeys. works in replay editor. Use areaSelectionOffset hotkey to offset selection box.
    * tweakSelectiveBlocksRendering -> Turns on selective block rendering with the lists. Turn on before you render replay.
    * tweakSelectiveBlocksRenderOutline -> Renders an outline over the listed positions. Allows you to see whats in the white/blacklists.
    * Generic.selectiveBlocksTrackPistons -> When enabled, the mod will track piston movements and update the position lists accordingly.
    * Generic.areaSelectionUseAll -> When enabled, the area selector will include air blocks.
    * Generic.selectiveBlocksNoHit -> When enabled, disables trace-hitting hidden blocks. (hint: can also use to build stuff in hard to reach places in survival mode)
    * Generic.selectiveBlocksHideEntities -> When enabled, selective block rendering will also hide entities.
    * Generic.selectiveBlocksHideParticles -> When enabled, selective block rendering will also hide particles.
21. Noteblock edit -> tune noteblocks without getting carpal tunnel
    * While looking at noteblock, press number keys to add the amount of notes. eg, for high F note 23, press 1 two times then press 3 (1 = 10, 0 = reset)
    * Use plus key to add 1, minus key to subtract 1.
    * Press letter keys A-G to set notes by letter name (only when Configs.Generic.noteEditLetters is set to true). Use Tab to toggle octave.
22. afkIgnoreInput -> if true, afk timeout ignores all player input and the timer never resets.
23. noteblockScroll -> use the scrollwheel to change noteblock pitch<
34. notePlayKey -> play the current noteblock pitch using the key specified under `Hotkeys -> notePlayKey`
35. disableOtherPlayerRendering -> Disables rendering of all players except yourself (only for multiplayer).
36. disableLivingEntityRendering -> Disables all living entity rendering (all entities with a health bar).
37. disableItemEntityRendering -> Disables item entity rendering.
38. disablePhantomSpawning -> Disables phantom spawning globally. Only works in singleplayer/server side.

*Using Selectively Visible Blocks for the [brewer](https://www.youtube.com/watch?v=1_jSkyq-WOs) video*
<img width="1280" alt="Screen Shot 2021-02-16 at 2 01 08 PM" src="https://user-images.githubusercontent.com/13282284/108109105-7742c280-705f-11eb-81cf-b5341ca740c3.png">

## Compiling

Use JDK 25 with a JDK 21 toolchain available. Run `./gradlew build` for 1.21.4 or `./gradlew -Ptargets=all build` for all versions.
[Stonecutter](https://stonecutter.kikugie.dev/) builds each JAR under `versions/<version>/build/libs/`.
