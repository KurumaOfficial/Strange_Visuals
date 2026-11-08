# Kuruma HUD — ScoreBoard

`default.png` — `F017 ScoreBoard` on Minecraft `1.21.11`, GUI scale `2`, `en_us`, Soup defaults
(`showheader=true`, `darkenheader=true`), in survival in the clean `WatermarkWorld` scene
(`time=6000`, clear weather, no chat input visible).

The sidebar objective is `Kuruma Board` with six entries sorted by score descending: `Alpha` (100,
`red` team with the `RED ` prefix), `Bravo` (90, `blue` team with the ` AQ` suffix and aqua color),
`Charlie` (80), `Delta` (70), `Echo` (60) and `Foxtrot` (50). Scores are intentionally not drawn.
The panel uses Soup's default `10,100` position, a 14 px centred title and 11 px rows.
HotBar, Watermark, Armor, CrossHair, ModulesList, Potions, Inventory and TargetHud are disabled for
this baseline.

The vanilla sidebar is suppressed through `VanillaHudElement.SCOREBOARD` and the `GuiMixin`
cancellation of `Gui.renderScoreboardSidebar`, so only the Kuruma panel is visible.

This is a Kuruma baseline, **not** a Soup parity diff yet: a Soup `1.21.4` golden under the same
scene is still missing. The `showheader=false` (69 px, no title) and `darkenheader=false` paths were
smoke-tested in-game. Team colors are applied as one ARGB per row, so colors embedded in a
server-provided display name are flattened; per-span colors remain a parity item. The header/body
split uses the same two-radius-4 approximation as Potions/Inventory.
