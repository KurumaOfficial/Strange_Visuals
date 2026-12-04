# Legacy ↔ Current — byte and file audit (2026-11-14)

## Purpose

This document records a factual comparison between:

- the legacy **Holo Visuals RECODE** tree at `origin/legacy` (`aa3217d`, Minecraft 1.21.4), and
- the current **Strange Visuals** tree at `main` (`90244af`, Minecraft 1.21.11).

The goal is to stop estimating “readiness” from feature counts or from the state of GUI Theme 1.
The comparison answers three questions:

1. How much source code is actually shared byte-for-byte?
2. Which assets are genuinely carried over?
3. Which subsystem is genuinely missing and must be designed from scratch?

## Method

- Both trees were exported directly from Git with `git archive`; build outputs and untracked files were excluded.
- Every file was hashed with **SHA-256** and measured in bytes; every text file was line-counted.
- Module boundaries were derived from `src/modules/<name>/...` (legacy) and `modules/<name>/...` (current).
- Java classes were compared by fully-qualified name and by simple class name.
- Raw inventories and match lists are stored under `Docs/audit/`.

Reference commits:

| Tree | Ref | Commit |
|---|---|---|
| Legacy Holo RECODE | `origin/legacy` | `aa3217d7f12cbd9179d33229527f66a8f858f30e` |
| Current Strange Visuals | `main` | `90244af92d3b8f6476c352283b81209684b87817` |
| Backup of current Strange Visuals | `origin/limbo` | `90244af92d3b8f6476c352283b81209684b87817` |

## 1. Tree totals

| Metric | Legacy 1.21.4 | Current 1.21.11 |
|---|---:|---:|
| All tracked files | 695 | 1,215 |
| Total bytes | 17,891,327 | 92,095,799 |
| Gradle modules | 16 | 8 |
| Java files (all) | 346 | 671 |
| Java files under `src/main` | 346 | 477 |
| Java lines under `src/main` | 62,942 | 53,852 |
| Java test files | 0 | 192 |
| Java test lines | 0 | 16,586 |
| Documentation files | 15 | 18 |
| Documentation bytes | 767,489 | 648,961 |
| Runtime resource files (`src/main/resources`) | 306 | 255 |
| Runtime resource bytes | 7,322,618 | 4,883,227 |

The current tree is **not smaller because it has fewer features**. It has more Java source files than
the legacy tree, but fewer lines because the legacy Theme 1 renderer is a small number of very large
files. The current tree is a separate implementation with a different decomposition.

## 2. Byte-identical files

**Result: 117 byte-identical pairs.**

- 113 distinct legacy files,
- 71 distinct current files,
- **all of them binary assets**,
- **zero `.java` files, zero `.md` files, zero `.json` files, zero shader sources.**

| Extension | Identical pairs | What they are |
|---|---:|---|
| `.png` | 90 | GUI icons, category icons, HUD icons, trinket/particle textures |
| `.ogg` | 25 | hit sounds, kill sounds, module enable/disable sounds, trinket sound |
| `.otf` | 2 | Inter regular and Inter Bold source fonts (current `tools/fonts`) |
| **Total** | **117** | |

By current module:

| Current module | Identical pairs |
|---|---:|
| `features-hud` | 61 |
| `themes-gui` | 28 |
| `features-client` | 26 |
| `tools` | 2 |

By legacy module:

| Legacy module | Identical pairs |
|---|---:|
| `holo_core` | 101 |
| `holo_gui_theme_1` | 14 |
| `holo_rendering` | 2 |

Consequences:

- The current source is **not** a line-by-line port of the legacy source. No source file can be
  copied byte-for-byte, and no documentation was carried over unchanged.
- 90 of the current runtime PNGs and **all 25 current runtime OGGs** are genuine byte-level carries
  from the legacy asset pool. These are safe reusable assets.
- The shared assets are exactly what the master prompt can treat as “already proven”: icons,
  sounds, particle masks, and the Inter font sources. Everything else must be rebuilt.

The full 117-row list is in `Docs/audit/exact_byte_matches.csv`.

## 3. Same-path comparison

There are only 10 files at the same relative path in both trees; **none are byte-identical**.

| Path | Legacy bytes | Current bytes | Same bytes |
|---|---:|---:|---|
| `.gitattributes` | 11 | 248 | no |
| `.gitignore` | 5,939 | 218 | no |
| `Docs/README.md` | 13,242 | 3,329 | no |
| `build.gradle.kts` | 6,014 | 7,568 | no |
| `gradle.properties` | 2,237 | 421 | no |
| `gradle/wrapper/gradle-wrapper.jar` | 45,633 | 48,462 | no |
| `gradle/wrapper/gradle-wrapper.properties` | 289 | 281 | no |
| `gradlew` | 7,788 | 8,656 | no |
| `gradlew.bat` | 2,285 | 2,848 | no |
| `settings.gradle.kts` | 3,461 | 444 | no |

This is expected: the legacy tree uses Yarn mappings and Minecraft 1.21.4; the current tree uses
Mojang mappings and Minecraft 1.21.11.

## 4. Module comparison

### Legacy 1.21.4 — 16 modules

| Module | Files | Java files | Java lines |
|---|---:|---:|---:|
| `holo_api` | 139 | 133 | 10,215 |
| `holo_rendering` | 30 | 21 | 4,420 |
| `holo_core` | 286 | 25 | 6,043 |
| `holo_hooks` | 29 | 24 | 3,296 |
| `holo_dev_gui` | 14 | 12 | 1,869 |
| `holo_mainmenu` | 17 | 13 | 1,455 |
| `holo_features_part_1` | 13 | 11 | 4,247 |
| `holo_features_part_2` | 18 | 16 | 3,999 |
| `holo_features_part_3` | 14 | 12 | 5,772 |
| `holo_features_part_4` | 6 | 4 | 2,185 |
| `holo_gui_theme_1` | 71 | 54 | 14,201 |
| `holo_gui_theme_2` | 3 | 1 | 31 |
| `holo_gui_theme_3` | 3 | 1 | 31 |
| `holo_hud_theme_1` | 19 | 17 | 5,116 |
| `holo_hud_theme_2` | 3 | 1 | 31 |
| `holo_hud_theme_3` | 3 | 1 | 31 |

`holo_gui_theme_2/3` and `holo_hud_theme_2/3` are **empty providers** (`provideThemes()` returns
`List.of()`), and at HEAD they do not even declare entrypoints. They are not finished themes. The
only real themed content in the legacy tree is:

- `holo_gui_theme_1` — one GUI theme,
- `holo_hud_theme_1` — one HUD theme with renderers.

### Current 1.21.11 — 8 modules

| Module | Files | Java files | Java lines |
|---|---:|---:|---:|
| `api` | 85 | 83 | 3,544 |
| `core` | 63 | 59 | 6,777 |
| `render` | 92 | 33 | 5,463 |
| `hooks` | 29 | 25 | 1,463 |
| `features-client` | 310 | 216 | 22,315 |
| `features-hud` | 292 | 214 | 21,565 |
| `themes-gui` | 47 | 28 | 7,156 |
| `devtools` | 14 | 11 | 2,155 |

Java counts here include test sources. Under `src/main` only, the current tree has 477 Java files and
53,852 lines across the eight modules.

## 5. Class inventory

- Fully-qualified class names in common: **0**. The package roots differ (`Holo.Project.*` vs
  `dev.kuruma.*`), so there is no exact FQN overlap.
- Simple class names present in both trees: **68**.
- Simple class names only in the legacy tree: **267**.
- Simple class names only in the current tree: **599**.

The 68 shared simple names are the recognizable domain vocabulary, not shared code:

`Feature`, `FeatureCategory`, `FeatureContext`, `FeatureManager`, `FeatureProvider`, `Setting`,
`SettingType`, `ServiceRegistry`, `GuiTheme`, `GuiThemeContext`, `GuiThemeProvider`,
`HudElement`, `HudPosition`, `LocalizationService`, `FriendService`, `ThemeFeature`,
`WatermarkFeature`, `PotionsFeature`, `ArmorFeature`, `TargetHudFeature`, `ModulesListFeature`,
`BossBarsFeature`, `ConsumableFeature`, `CoolDownsFeature`, `HotBarFeature`, `HotKeysFeature`,
`InventoryFeature`, `PlayerInfoFeature`, `NoFireFeature`, `NotificationsFeature`,
`ItemOverlayFeature`, `TrinketFeature`, and others.

This confirms the current tree covers the same feature vocabulary but has diverged structurally.
The full comparison is in `Docs/audit/class_simple_names.csv`.

## 6. Feature and settings counts

| Metric | Legacy source | Legacy registry target | Current `limbo` |
|---|---:|---:|---:|
| Feature classes (`*Feature.java`, `src/main`) | 34 (33 features + `Feature` interface) | 50 | 50 (49 features + `Feature` interface) |
| Client features | — | 5 + visual/world/particle/other/mctiers | 28 |
| HUD features | — | — | 21 |
| Settings declarations | — | 450 | 434 `Settings.*` call sites (448 runtime instances) |
| GUI themes | 1 real + 2 empty stubs | — | **1 real** |
| HUD themes | 1 real + 2 empty stubs | — | **0** |

Important: the legacy **registry** describes 50 features and 450 settings, but the legacy **source**
contains only 33 concrete feature classes (34 `*Feature.java` files including the `Feature`
interface), and only one real GUI theme plus one real HUD theme. The registry is a port plan, not
proof that the legacy runtime implemented all of it.

The current `limbo` tree implements **49 features and 434 `Settings.*` declarations (448 runtime
settings)** - more real feature code than
the legacy source. Its gap is concentrated in the style/menu subsystem, not in the feature catalogue.

## 7. Documentation comparison

| Metric | Legacy 1.21.4 | Current 1.21.11 |
|---|---:|---:|
| Files under `Docs/` | 15 | 18 |
| Total lines | ~7,650 | ~6,055 |
| Total bytes | 767,489 | 648,961 |
| Byte-identical documents | 0 | 0 |

The legacy documentation set contains the architecture/sterility audits and the original GUI/HUD
style analysis. The current documentation set contains the architecture, visual parity, render stack,
debug API, asset inventory, ADRs and parity matrix. They overlap conceptually but share no bytes.

The legacy docs are not a substitute for the current docs, and the current docs do not describe the
missing style/menu layer. Both must be read.

## 8. What is genuinely missing in the current tree

These are confirmed by file and symbol search, not by estimate:

1. **HUD theme API** — no `HudTheme`, `HudThemeProvider`, `HudThemeRegistry`, or
   `HudElementRenderer` in `api`/`core`.
2. **HUD theme implementation** — zero registered HUD themes. The 17 HUD renderers are hard-wired
   inside `features-hud`:
   `BossBarsRenderer`, `ConsumableRenderer`, `CoolDownsRenderer`, `CrosshairRenderer`,
   `GpsRenderer`, `HotBarRenderer`, `HotBarBarsRenderer`, `HotKeysRenderer`,
   `InventoryRenderer`, `ModulesListRenderer`, `NotificationsRenderer`, `PlayerInfoRenderer`,
   `PotionsRenderer`, `ScoreBoardRenderer`, `TargetHudRenderer`, `TrinketRenderer`,
   `WatermarkRenderer`.
3. **Style selection** — `GuiThemeRegistry` can register a theme but has no available-list,
   active-id, default-id, lookup, fallback, listener, or persistence contract.
4. **Dynamic select setting** — the current settings DSL supports fixed enums only; the legacy
   `StyleSwitcherFeature` required runtime option lists.
5. **StyleSwitcher feature/UI** — no GUI Style / HUD Style rows in the menu, no live switching.
6. **Second GUI theme** — only `kuruma_gui_theme_1` exists. There is no real Theme 2, and the
   legacy Theme 2/3 were empty stubs.
7. **Second HUD theme** — none. The legacy HUD Theme 2 was also an empty stub.
8. **Main menu module** — no `MainMenuService`, no custom title screen, no custom loading screen,
   no `TitleScreen` redirection.
9. **Startup order** — the current core loads features before GUI themes. The legacy architecture
   required themes before features so a persisted style could be applied during feature
   registration. The new architecture must fix this.

The current tree does **not** need a feature rewrite: 49 features, 434 `Settings.*` declarations and
448 runtime settings are real and reusable. It needs a new style/menu layer, a HUD theme extraction,
a main-menu module, and a lifecycle order that supports all three.

## 9. What can be reused safely

| Asset class | Reuse decision |
|---|---|
| 90 PNGs byte-identical to legacy | Reuse; verify license/provenance once |
| 25 OGGs byte-identical to legacy | Reuse; verify license/provenance once |
| Inter OTF sources | Reuse; SIL OFL 1.1 |
| 49 feature implementations in `limbo` | Reuse behavior/settings, refactor into the new module law |
| Theme 1 implementation in `limbo` | Reuse as the behavioral reference for GUI Theme 1 |
| 17 HUD renderers in `limbo` | Move/adapt into HUD Theme 1, do not leave in `features-hud` |
| Golden captures and parity constants | Reuse as test evidence/reference |
| Legacy 1.21.4 source | Reference only; do not copy Yarn/Minecraft 1.21.4 code |
| Legacy empty theme modules | Do not recreate; no empty themes |

## 10. Conclusion

The current tree is a genuine 1.21.11 implementation, not a shallow copy. Its feature layer is ahead
of the legacy source; its style/menu layer is behind the legacy architecture. The byte audit proves
that there is no hidden shared source to “recover”: the new architecture must be built, with the
current feature behavior and the 71 carried assets as inputs.

The correct reset is therefore:

1. preserve `main` at `90244af` in `origin/limbo`;
2. keep the 49 features, 434 `Settings.*` declarations (448 runtime settings), Theme 1 behavior,
   17 HUD renderers, tests and goldens as reference;
3. clear `main` to a bootstrap containing the master prompt and this audit;
4. build the new architecture from that prompt, reusing assets and behavior — never pretending that
   an empty theme or a stub module is finished work.
