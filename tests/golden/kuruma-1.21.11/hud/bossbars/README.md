# Kuruma HUD — BossBars

`default.png` — `F007 BossBars` on Minecraft `1.21.11`, GUI scale `2`, `en_us`, in survival in the
clean `WatermarkWorld` scene (`time=6000`, clear weather, no chat input visible).

Three server boss bars are visible: `Kuruma Boss` at 65% (`red` -> `0xFF3737`), `Second Boss` at 30% (`green` -> `0x55FF55`) and `Full Boss` at 100% (`yellow` -> formatting `0xFFFFFF55`). Names are centred 18 px Inter Bold; bars are centred 156x3.5 with 22 px row steps. HotBar, Watermark, Armor, CrossHair, ModulesList, Potions, Inventory, ScoreBoard, PlayerInfo and TargetHud are disabled for this baseline. Boss names/progress are dynamic.

This is a Kuruma baseline, **not** a Soup parity diff yet: a Soup `1.21.4` golden under the same
scene is still missing. The Soup color table is preserved by name: PINK `0xFF5AB4`, PURPLE
`0x813CFF`, RED `0xFF3737`, BLUE `0x00A0FF`, GREEN `0x55FF55`; YELLOW and WHITE fall back to the
vanilla formatting RGB. An earlier Kuruma build shifted these values by switch order, which has been
corrected. Kuruma's integer SDF radius uses 2 instead of 1.75 and squares the growing right edge
with a solid cap, since the primitive does not expose Soup's per-corner fill radii.
