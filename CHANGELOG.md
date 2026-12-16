# Changelog

All notable changes to Tiny Mob Farm Remastered are documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/).

## [2.0.0-PR1] - 2026-12-16

Backport of Tiny Mob Farm Remastered `9.1.0-PR2` (Minecraft 1.21.1) to Minecraft 1.20.1 on Fabric and Forge. Snapshot build, published to `https://maven.daqem.com/snapshots` only. The farms, lasso, config and fixes of `9.1.0-PR2` are kept, except for the differences below.

### Changed
- Backported to Minecraft 1.20.1 and Java 17 (Fabric API `0.92.13+1.20.1`, Fabric Loader `0.20.1`, Forge `47.4.29`, Parchment `2023.09.03`). Forge replaces NeoForge, so `tinymobfarm-neoforge` is now `tinymobfarm-forge`.
- Updated the DAQEM dependencies to their 1.20.1 snapshots: Knot `2.0.0-PR1`, UILib `2.0.0-PR1` and YAMLConfig `2.0.0-PR1`.
- The build uses `fabric-loom` `1.10.5`, ModDevGradle (`net.neoforged.moddev.legacyforge`) `2.0.150` and Gradle `8.14.9`. `tinymobfarm-fabric` is published with intermediary names and `tinymobfarm-forge` with SRG names, both with `tinymobfarm.refmap.json`. `tinymobfarm-common` keeps its Mojang names.
- CI: `publish.yml` runs on `1.20.1`, `publish-snapshot.yml` on `1.20.1-snapshot` and `test.yml` on both.
- The mc-test scenarios only run on Fabric, as mc-test can't launch Forge.
- Converted the recipes, loot tables and tags to the Minecraft 1.20.1 data format.

### Differences from 9.1.0-PR2
- Minecraft 1.20.1 has no item components. The captured mob is stored in the `capturedMob` NBT tag of the lasso, with the same fields as the `tinymobfarm:lasso_data` component. `LassoData` has `get`, `has`, `set` and `remove` methods instead of codecs.
- Lassos also accept Mending and Curse of Vanishing, like everything with durability in Minecraft 1.20.1.

### Fixed
- Mob farms with a sheep give wool again. They used the loot table of the entity type, which has no wool in this version. The loot table of the captured mob is used now.
- The message for a blacklisted mob showed its translation key.

### Removed
- Removed the unused `architectury.common.json`.

## [9.1.0-PR2] - 2026-12-15

Minecraft 1.21.1. Snapshot build, published to `https://maven.daqem.com/snapshots` only.

### Changed
- Updated Knot to `9.2.0-PR2` and YAMLConfig to `9.1.0-PR3`.

### Fixed
- Fixed a crash when opening a mob farm that was not placed by a player, for example with `/setblock`. `MobFarmBlockEntity` now takes its farm type from its block.
- Fixed the fake player used for loot and lasso damage staying in the first loaded level. `FakePlayerHelper` now keeps one per level and releases it when the level unloads.

### Removed
- Removed the unreachable lasso drop in `MobFarmBlock#playerDestroy`, as `onRemove` already drops it.
- Removed the `icon` entry from `fabric.mod.json`, which pointed to a file that does not exist.

## [9.1.0-PR1] - 2026-12-15

Minecraft 1.21.1. Snapshot build, published to `https://maven.daqem.com/snapshots` only.

### Added
- Added a `publish-snapshot.yml` workflow, which publishes `-PR` versions from the `1.21.1-snapshot` branch to the DAQEM snapshot Maven.

### Changed
- Backported Tiny Mob Farm Remastered `23.1.0` from Minecraft 26.4 to Minecraft 1.21.1 across Fabric and NeoForge (Java 21, Fabric API `0.116.19+1.21.1`, Fabric Loader `0.20.1`, NeoForge `21.1.268`, Parchment `2024.11.17`, Fabric Loom Remap `1.17.21`, ModDevGradle `2.0.150`, Gradle `9.9.4`, Knot `9.2.0-PR1`, UILib `9.1.0-PR2`, YAMLConfig `9.1.0-PR2`).
- Converted the recipes and block loot tables to the Minecraft 1.21.1 data format.
- `MobFarmRenderer` renders the captured mob directly from the block entity, as Minecraft 1.21.1 has no render states.
- `MobFarmBlock` drops its lasso in `onRemove`, as Minecraft 1.21.1 does not drop the contents of a removed container by itself.
- The config toggles that disable farms filter their recipes in `RecipeManager`, as Minecraft 1.21.1 has no `RecipeMap`.
- The mob farm blocks are registered for the cutout render layer on Fabric, as Minecraft 1.21.1 does not derive it from the textures.

### Removed
- Removed the `assets/tinymobfarm/items` definitions, as Minecraft 1.21.1 loads `models/item` directly.
- Removed `MobFarmRenderState`.

## [23.1.0] - 2026-12-13

### Changed
- Ported Tiny Mob Farm Remastered from Minecraft 26.3 to Minecraft 26.4 across Fabric and NeoForge (Fabric API `0.169.4+26.4`, Fabric Loader `0.20.1`, NeoForge `26.4.0.25-beta`, NeoForm `26.4-1`, Fabric Loom `1.20.2`, ModDevGradle `2.0.150`, Gradle `9.9.4`, Knot `23.2.11`, UILib `23.1.0`, YAMLConfig `23.1.0`).
- Updated `MobFarmScreen#extractLabels` and `EntityComponent` to Minecraft 26.4's GUI signatures, which no longer pass mouse coordinates and partial ticks alongside `GuiGraphicsExtractor`.
- Assigned the `Slot.Section` now required by the `Slot` constructor to the lasso, inventory, and hotbar slots in `MobFarmMenu` and `LassoSlot`.
- Updated `MobFarmBlockEntity#getUpdateTag` to accept `HolderGetter.Provider` instead of `HolderLookup.Provider`.
- Registered the mob farm screen and block entity renderer through Knot's `SCREEN_REGISTRY` and `BLOCK_ENTITY_RENDERER_REGISTRY` on both loaders.
- Updated `.github/workflows/publish.yml`, `.github/workflows/test.yml`, and the `mc-test` suite to target Minecraft 26.4.

### Removed
- Removed the `MobFarmScreen#extractRenderState` override, as container slots now draw their own tooltips.
- Removed the unused NeoForge `SideProxyNeoForge` class.
- Removed the redundant access widener and access transformer rules for `BlockEntityType.BlockEntitySupplier`, which is already public.

### Fixed
- Fixed the mob farm block loot tables using the outdated `conditions` list, which was ignored, so the `minecraft:survives_explosion` check never applied.

## [22.1.0] - 2026-12-13

### Changed
- Ported Tiny Mob Farm Remastered from Minecraft 26.2 to Minecraft 26.3 across Fabric and NeoForge (Fabric API `0.169.0+26.3`, Fabric Loader `0.20.1`, NeoForge `26.3.0.119`, NeoForm `26.3-1`, ModDevGradle `2.0.150`, Knot `22.2.10`, UILib `22.1.1`, YAMLConfig `22.1.1`).
- Updated `MobFarmBlock#playerDestroy` to accept `ServerLevel` and `ServerPlayer`, and removed obsolete `codec()` / `BlockBehaviour.propertiesCodec()` overrides removed in Minecraft 26.3.
- Migrated `MobFarmBlockItem` Shift-key tooltip check from GLFW `InputConstants.isKeyDown(Window, int)` to `Minecraft.getInstance().hasShiftDown()`.
- Migrated `MobFarmRenderer` entity rotation from removed `PoseStack#mulPose(Quaternionfc)` to `PoseStack#rotateDegrees(Axis, float)`.
- Rewrote `RecipeManagerMixin` to target `RecipeMap#create(HolderLookup)` via `@ModifyExpressionValue` on `HolderLookup#listElements()`, replacing the removed `RecipeManager#prepare` `LocalCapture` injection for Minecraft 26.3's data-driven recipe registry.
- Updated `tinymobfarm-common.mixins.json` compatibility level to `JAVA_25`, replaced deprecated `mandatory = true` with `type = "required"` in `neoforge.mods.toml`, and updated `.github/workflows/publish.yml` and `.github/workflows/test.yml` to target `26.3` / `26.3-dev`.

## [21.1.0] - 2026-07-30

### Changed
- Ported Tiny Mob Farm Remastered to Minecraft 26.2.

## [20.1.0] - 2026-07-29

### Changed
- Ported Tiny Mob Farm Remastered to Minecraft 26.1.2 (Java 25, Knot, UILib, YAMLConfig, and updated multi-loader Gradle setup).

## [19.1.1] - 2026-07-14

### Fixed
- Fixed mob farm description text.

## [19.1.0] - 2026-02-19

### Changed
- Improved Gradle build configuration.

### Fixed
- Fixed sources jar `archiveClassifier` naming.

## [19.0.1] - 2025-12-21

### Added
- Added additional language translations and expanded configuration options.
- Improved container support for mob farm output transfer.

### Changed
- Ported Tiny Mob Farm Remastered to Minecraft 1.21.11.

### Fixed
- Fixed incorrect translation entries.

## [19.0.0] - 2025-10-03

### Changed
- Ported Tiny Mob Farm Remastered to Minecraft 1.21.9.

## [1.5.2-1.21.6] - 2025-09-12

### Changed
- Ported Tiny Mob Farm Remastered to Minecraft 1.21.6.

### Fixed
- Fixed an issue in `EnchantmentMixin` preventing other items from being enchanted.

## [1.5.1-1.21.5] - 2025-07-11

### Changed
- Ported Tiny Mob Farm Remastered to Minecraft 1.21.5.

## [1.5-1.21] - 2025-01-27

### Changed
- Migrated configuration from SuperMartijn642's Config Lib to YAML Config.

## [1.4.1-1.21] - 2024-10-22

### Fixed
- Fixed datapack recipe and loot table issues.

## [1.4-1.21] - 2024-10-21

### Changed
- Ported Tiny Mob Farm Remastered to Minecraft 1.21 and updated loot parameter handling.

## [1.3-1.20.1] - 2024-10-19

### Fixed
- Removed redundant `.get()` call in `MobFarmBlockItem`.

## [1.2.1-1.20.1] - 2024-04-11

### Fixed
- Fixed configuration issue requiring config regeneration.

## [1.2-1.20.1] - 2024-04-07

### Fixed
- Fixed reported mob farm bug (#7).

## [1.1-1.20.1] - 2024-03-22

### Fixed
- Fixed item model and mod dependency declarations.

## [1.0-1.20.1] - 2024-03-19

### Added
- Added Chinese (`zh_cn`) translation and updated textures.

### Changed
- Improved mob farm screen and internal code structure.
- Removed chat message on item drop.

## [0.1-1.20.1] - 2024-03-13

### Added
- Initial release of Tiny Mob Farm Remastered for Minecraft 1.20.1 with tiered mob farms, Lasso capturing, Looting enchantment support, and configuration.
