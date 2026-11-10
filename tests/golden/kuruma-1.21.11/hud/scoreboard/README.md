# Kuruma HUD — ScoreBoard

`default.png` — `F017 ScoreBoard` on Minecraft `1.21.11`, GUI scale `2`, `en_us`, Soup defaults
(`showheader=true`, `darkenheader=true`), in survival in the clean `WatermarkWorld` scene
(`time=6000`, clear weather, no chat input visible).

The sidebar objective is `Kuruma Board` with six entries sorted by score descending: `Alpha` (100,
`red` team with the `RED ` prefix), `Bravo` (90, `blue` team with the ` AQ` suffix and aqua color),
`Charlie` (80), `Delta` (70), `Echo` (60) and `Foxtrot` (50). Scores are intentionally not drawn.
The panel uses Soup's default `10,100` position, a 14 px centred Inter Bold title and 9 px rows (Soup's `glyphHeight 20 -> (20 - 2) / 2` line advance).
HotBar, Watermark, Armor, CrossHair, ModulesList, Potions, Inventory and TargetHud are disabled for
this baseline.

`spans.png` — a dedicated `Kuruma Spans` objective with a `light_purple` title, a `red` team whose
suffix is explicitly `gold`, and an `aqua` team whose suffix is explicitly `light_purple`. The
summary row is `R Alpha!` in red with a gold `!`, `A Bravo!` in aqua with a light-purple `!`, and
the unstyled `Charlie` row in the theme text color. This verifies per-span colors and bold state
from nested component styles instead of flattening the whole line to one team color.

The vanilla sidebar is suppressed through `VanillaHudElement.SCOREBOARD` and the `GuiMixin`
cancellation of `Gui.renderScoreboardSidebar`, so only the Kuruma panel is visible.

This is a Kuruma baseline, **not** a Soup parity diff yet: a Soup `1.21.4` golden under the same
scene is still missing. The `showheader=false` (69 px, no title) and `darkenheader=false` paths were
smoke-tested in-game. The header uses top-only corners and the body bottom-only corners; the body is
drawn after the header so the seam has square corners. The previous two-radius approximation is
retired. Italic/underline/strikethrough flags are not yet rendered by the Kuruma font atlas; color
and bold are preserved.
