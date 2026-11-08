# Kuruma HUD — Consumable

`default.png` — `F008 Consumable` on Minecraft `1.21.11`, GUI scale `2`, `en_us`, Soup defaults
(`layout=Line`, `showcount=true`, `scale=1.0`, `showbackground=true`; golden apples, enchanted
golden apples, totems and ender pearls selected). The panel sits at Soup's default `400,200` in a
1280×720 window (640×360 logical) and shows live inventory counts: 16 golden apples, 2 enchanted
golden apples, 1 totem and 32 ender pearls (the totem count `1` is hidden by the vanilla stack
overlay).

`table.png` — the same items with `layout=Table` and `scale=1.5`: cells are `16 × 1.5 + 2 = 26` px
and the four items form a 2×2 grid. `Column`, `showcount=false` and `showbackground=false` were
smoke-tested in-game. Counts are dynamic and reflect the persistent dev-world inventory.

The panel reuses the `sdf_rect`/`sdf_outline` background helpers; items use vanilla
`GuiGraphics.renderItem` and `renderItemDecorations` under the configured pose scale with a 3 px
padding. All other Kuruma HUD features are disabled for these baselines.

This is a Kuruma baseline, **not** a Soup parity diff yet: a Soup `1.21.4` golden under the same
scene is still missing. Exact cell offsets and scaled decoration baselines remain parity items.
