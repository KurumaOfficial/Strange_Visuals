# Style & Menu Gap Audit — 2026-11-14

## Why this document exists

Earlier status messages described the **Theme 1 screen** as "GUI shell DONE" and implied the port was
close to the legacy feature set. That was wrong as a project-level statement: the legacy 1.21.4
recode also contained a **switchable GUI/HUD style stack** and a **custom main menu**, and those parts
have not been ported to the 1.21.11 tree yet. This audit records the exact gap so the project status
is not overstated again.

## Legacy 1.21.4 module map (`origin/legacy`, tag `legacy-1.21.4`, commit `aa3217d`)

| Legacy module | Purpose | Real or stub |
|---|---|---|
| `holo_api` | contracts, DTOs, theme/HUD/main-menu APIs | real |
| `holo_core` | service registry, config, theme manager, HUD manager | real |
| `holo_rendering` | render pipeline / primitives | real |
| `holo_hooks` | Minecraft mixins and bridges | real |
| `holo_dev_gui` | in-game developer screen | real |
| `holo_features_part_1..4` | feature modules | real |
| `holo_gui_theme_1` | primary GUI theme | real |
| `holo_gui_theme_2` | GUI theme provider | **stub** (`provideThemes()` returns `List.of()`) |
| `holo_gui_theme_3` | GUI theme provider | **stub** (`provideThemes()` returns `List.of()`) |
| `holo_hud_theme_1` | HUD style 1 with 14 element renderers | real |
| `holo_hud_theme_2` | HUD theme provider | **stub** (`provideThemes()` returns `List.of()`) |
| `holo_hud_theme_3` | HUD theme provider | **stub** (`provideThemes()` returns `List.of()`) |
| `holo_mainmenu` | custom title screen, loading-screen toggle, service | real |

Legacy `ThemeManagerService` exposed active GUI/HUD theme ids, available lists and setters.
`StyleSwitcherFeature` persisted the selected ids with a dynamic `SelectSetting` and applied them on
startup and on change. `ThemeFeature` also listed the available styles.

## Current 1.21.11 module map (`main`, `0b55bc1`)

| Current module | Purpose | Legacy counterpart |
|---|---|---|
| `api` | feature/setting/theme/palette/GUI contracts | `holo_api` (partial) |
| `core` | composition root, config, services | `holo_core` (partial) |
| `render` | GUI render pipelines/SDF/text | `holo_rendering` |
| `hooks` | Fabric/Minecraft bridges | `holo_hooks` |
| `features-client` | 28 client features | `holo_features_part_*` |
| `features-hud` | 21 HUD features + 17 direct renderers | `holo_features_part_*` |
| `themes-gui` | Theme 1 only | `holo_gui_theme_1` |
| `devtools` | HTTP debug API/harness | replaces `holo_dev_gui` |

## Confirmed missing pieces

1. **HUD theme layer** — no `HudTheme`, `HudThemeProvider`, `HudElementRenderer` or
   `HudThemeRegistry` in `api`/`core`. The 17 HUD renderers (`BossBarsRenderer`,
   `ConsumableRenderer`, `CoolDownsRenderer`, `CrosshairRenderer`, `GpsRenderer`,
   `HotBarRenderer`, `HotBarBarsRenderer`, `HotKeysRenderer`, `InventoryRenderer`,
   `ModulesListRenderer`, `NotificationsRenderer`, `PlayerInfoRenderer`, `PotionsRenderer`,
   `ScoreBoardRenderer`, `TargetHudRenderer`, `TrinketRenderer`, `WatermarkRenderer`) are called
   directly from their features and cannot be replaced by a style.
2. **Style selection service** — current `GuiThemeRegistry` only registers themes; there is no
   active id, no list query, no persistence, no HUD registry. `MenuService.openMenu()` always opens
   the first registered theme.
3. **Dynamic select setting** — legacy `StyleSwitcherFeature` used a `SelectSetting` with runtime
   options. Current `SettingType.ENUM` only supports fixed enum constants, so dynamic style lists
   cannot be rendered yet.
4. **StyleSwitcher UI/feature** — no GUI Style / HUD Style rows in the Theme card. `F004` is
   correctly `N/A` for Soup, but it is part of the recode-of-recode target and must be restored as a
   Kuruma extension.
5. **GUI theme 2/3 modules** — absent. Legacy modules existed but registered zero themes; restoring
   the modules first gives the same scaffolding, but does not provide alternative visuals by itself.
6. **HUD theme 2/3 modules** — absent for the same reason (legacy stubs registered zero themes).
7. **Main menu module** — absent. No `MainMenuService`, no custom title screen, no loading-screen
   toggle, no TitleScreen hook. `devtools` only reads `TitleScreen` to auto-open the feature menu.
8. **In-game dev screen** — legacy `holo_dev_gui` is replaced by the HTTP debug API; this is a
   deliberate architecture change, not a parity target.

## What the current tree does have

- 49 Soup features implemented in 1.21.11: 28 client + 21 HUD.
- A polished, genuine-Soup-compared Theme 1: header, cards, tooltips, Home, Stats, Search, text
  settings, hover scale, menu centering.
- Home profiles/friends/activity, config persistence, search index and debug harness.
- Real HUD feature rendering, but not yet theme-swappable.

## Honest completion view

- **Theme 1 surface:** high, continuously diffed against genuine Soup 1.21.4 captures.
- **Feature modules:** 49 present, but most are marked `IN_PROGRESS` until same-version Soup/HUD
  goldens are closed.
- **Style/menu subsystem:** **not ported** — this is the missing block that triggered the audit.
  It is not a small polish item; it needs new API, registry, persistence, UI, renderer extraction
  and a new main-menu module.

## Phased implementation plan

### Phase 1 — style contracts and registry (foundation, no visual change)

- `api/theme/HudTheme`, `HudThemeProvider`, `HudThemeRegistry`, `api/hud/HudElementRenderer`.
- `api/gui` registry extensions: enumerate themes, look up by id, active id.
- `StyleService` with available/active GUI+HUD ids and `set*` methods.
- Core implementations, entrypoint discovery (`kuruma:theme_hud`), Theme 1 registration as
  `kuruma_gui_theme_1`, config persistence keys.
- Tests for duplicate ids, missing ids, fallback and persistence.
- Acceptance: build green, menu still opens Theme 1, HUD visuals byte-identical.

### Phase 2 — HUD Theme 1 extraction

- New `themes-hud` module with `HudTheme1` and the 17 renderers moved/adapted from `features-hud`.
- Introduce the minimal typed element-state views needed by a theme renderer (no reflection, no
  settings duplication).
- Route `HudRenderServiceImpl` through the active HUD theme with native element fallback.
- Acceptance: all HUD goldens unchanged, frame time within noise, theme unregistration returns to
  native rendering.

### Phase 3 — GUI/HUD style switching

- Dynamic select setting type (runtime options + labels) and Theme 1 row rendering.
- `StyleSwitcherFeature` (Kuruma extension) with `GUI Style` and `HUD Style`, live apply, invalid id
  fallback, persistence.
- Register legacy-shaped `themes-gui-2/3` and `themes-hud-2/3` scaffolds (empty providers first,
  matching legacy), then decide whether to make them real.
- Acceptance: switching between registered ids updates menu/HUD, survives restart, invalid config
  falls back to Theme 1.

### Phase 4 — custom main menu

- `MainMenuService` + `mainmenu` module: title screen, background, logo, buttons, options/settings,
  enable toggle and loading-screen toggle.
- Hooks-side redirection from vanilla `TitleScreen` only when enabled.
- Acceptance: menu opens with sound off, vanilla controls still reachable, toggle persists.

### Phase 5 — optional theme content

- Decide whether GUI/HUD themes 2/3 become real visuals or remain legacy-shaped scaffolding. This
  requires design direction; it should not be faked.

## Verification rules

Every phase must keep:

- `gradlew build` green.
- Theme 1 goldens unchanged unless that phase intentionally changes them.
- HUD goldens unchanged for Phase 1–2.
- Frame-time samples before/after; no regression above noise.
- No new per-frame allocations in the HUD hot path; HUD fallback must stay allocation-free.
- Commit and push each phase atomically.
