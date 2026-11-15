# ADR-0008 — GUI theme contracts and the first screen

## Context

Phase 5 needs the client menu, but no `MenuService` implementation existed and the GUI style layer
was only a typed registry. The full Theme 1 specification (header widgets, icons, home/stats/search
pages, style picker, tooltips, drag, pixel parity) is much larger than one gate. It must be possible
to add the remaining pages and the second theme without rewriting the contract.

## Decision

- `GuiTheme extends Style` with `descriptionKey()` and `createScreen(GuiThemeContext)`. A theme
  creates a new screen for every open and never caches it.
- `GuiThemeProvider` is discovered through the `kuruma:theme_gui` entrypoint;
  `GuiThemeRegistry` stores metadata only. `StyleService` is the single source of truth for the
  active and default ids over the existing `StyleSlot`s.
- The GUI slot is typed `StyleSlot<GuiTheme>`; the HUD slot remains `StyleSlot<Style>` until HUD
  themes exist. Preferred ids are `kuruma_gui_theme_1` and `kuruma_hud_theme_1`.
- `MenuServiceImpl` resolves the active theme, creates one screen and contains failures: a theme
  that throws or returns no screen leaves the menu closed and logs the error. `MenuService` is only
  registered when at least one GUI theme is installed, so the menu key stays vanilla otherwise.
- `GuiThemeContext` exposes only services that exist today: `Minecraft`, `FeatureCatalog`,
  `LocalizationService`, `StyleService`, `GuiThemeRegistry`, and window metrics.
- The first theme module is `gui-soup` (`gui-style`). Its first screen draws the 322×233 panel, a
  category rail with the Soup icons (short labels remain as a fallback when a PNG is missing),
  two-column feature cards, scrolling, click-to-toggle, a search field and `MenuState`.

## Consequences

- The menu is live: `InputDispatcher` opens and closes it, and features can be toggled in game.
- The first screen is functional, not pixel-parity yet. Missing: icons and header widgets
  (home/search/user), Home/Stats/Search pages, style picker, tooltips, drag and the exact hover
  animations.
- Tests cover the registry, `StyleService`, layout geometry and the failure paths of `MenuService`.
  A successful open needs a real `Screen` (its constructor reads the live `Minecraft`), so it is
  verified in game with a temporary probe that opens the menu, clicks the WORLD rail and the first
  card, and confirms `fog` changes from off to on (`Docs/evidence/menu-theme1.png`).
