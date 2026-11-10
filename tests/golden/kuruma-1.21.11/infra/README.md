# Kuruma infrastructure screenshots

`gui_solid.png` — historical INFRA-03 screenshot: a `96x16` ARGB `0xCCFF00FF` solid rectangle at
`(8, 8)` drawn through `kuruma:pipeline/gui_solid`.

`gui_pipelines.png` — current clean-client bundle smoke on Minecraft `1.21.11` with the optional
`kuruma_devtools` module. The overlay is opt-in (`-Dkuruma.devtools.renderSmoke=true`) so feature
screens and goldens do not inherit the debug chrome. It reads the live `ThemeService` and draws:

- the first client color as a `96x8` solid rectangle at `(8, 8)` through
  `kuruma:pipeline/gui_solid`;
- `mainGuiColor` as a `96x16` SDF rounded rectangle at `(8, 22)` with radius `4` and softness `1`
  through `kuruma:pipeline/sdf_rect`;
- `textColor` as a `96x4` solid rectangle at `(8, 44)`;
- `Kuruma / Курума` in Inter Bold 14 at `(8, 54)`;
- the active palette name in Inter Bold 12 at `(8, 68)`.

The text path uses one batched render state per string with a single atlas texture; it is not one
draw call per glyph.

The SDF element is submitted through the hooks-side `GuiRenderBridge`; scissor propagation uses the
`kuruma_hooks.accesswidener` access widener. The colors come from the Theme feature and prove the
`ThemeService` wiring as well as the GUI pipelines.

This is **not** a Soup parity baseline. It only proves that the Kuruma GUI pipelines compile, warm up
and draw through the modern GUI render path. Soup golden screenshots live under
`tests/golden/soup-1.21.4/` and require a controlled scene per `002__VISUAL_PARITY.md`.

`hud_smoke.png` — INFRA-09 HUD bridge screenshot in the existing `New World` dev save. The debug-only
`kuruma_devtools:hud_smoke` element is rendered through Fabric `HudElementRegistry` at
`kuruma:hud`, reads its default position `(12, 36)` from `hudPositions`, and draws the theme panel,
accent bar and `Kuruma HUD` text through the same SDF/text pipelines as the GUI. It is a smoke
element, not a Soup feature and not a parity baseline.
