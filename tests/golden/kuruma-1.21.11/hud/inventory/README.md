# Kuruma HUD — Inventory

`default.png` — `F012 Inventory` on Minecraft `1.21.11`, GUI scale `2`, `en_us`, Soup defaults
(`showheader=true`, `darkenheader=true`), in survival in the clean `WatermarkWorld` scene
(`time=6000`, clear weather, no chat input visible).

The panel is the Soup 123×63 layout (16 px header + 47 px content) with 18 stacks in main
inventory slots `9..26`: the 9×3 grid uses a 13 px step, 4 px padding and half-size items
(`8×8` GUI pixels) with stack counts. The header shows `Inventory` and the animated client-color
`inv.png` icon. The capture uses `290,10` (a deliberate test override; Soup's `390,10` default is
clipped at GUI scale 2) so the full 123 px panel is visible. HotBar, Watermark, Armor, CrossHair, ModulesList, Potions and TargetHud are disabled
for this baseline. The preview reads the live inventory each client tick, so the captured item set is
dynamic.

The panel was captured at `290,10` instead of Soup's `390,10` default: at the 854×480 capture size
(scaled width 427) the Soup default would put the 123 px panel off-screen. The persisted HUD position
is the same drag mechanism a user would use on a narrower GUI.

This is a Kuruma baseline, **not** a Soup parity diff yet: a Soup `1.21.4` golden under the same
scene is still missing. The `showheader=false` (47 px, no header) and `darkenheader=false` paths were
smoke-tested in-game. Soup draws the header with top-only corners and the body with bottom-only corners; Kuruma now
encodes the corner mask in the SDF vertex stream, so the header and body meet with square seam
corners instead of two rounded seams.
