# Kuruma World — Block Highlight

`default.png` — `F026 BlockHighlight` on Minecraft `1.21.11`, GUI scale `2`, `en_us`, Soup defaults
(no settings; theme color `0xFFE91E63`, fill alpha `0.1`, line width `2.0`, depth on). Survival in
the clean `WatermarkWorld` scene at the spawn viewpoint (`time=6000`, clear weather, full
health/hunger, empty hotbar, no chat).

A single `minecraft:stone` block sits at `-37 81 -71`, 3.5 blocks south of the player and exactly
under the crosshair. The vanilla outline is replaced by the Soup-style themed fill and outline. All
other Kuruma features are disabled.

`partial.png` repeats the same shot with `minecraft:stone_stairs[facing=south,half=bottom]` to
exercise a non-cube outline shape with two fill boxes and the stair silhouette.

Smoke checks covered feature on/off (vanilla black outline returns when disabled), full-block and
stair shapes, and a clean log with no render or pipeline errors. FPS stayed at the scene baseline
(about 110 FPS on the same frame cadence) with the feature enabled or disabled.

This is a Kuruma baseline, **not** a Soup parity diff yet: a Soup `1.21.4` golden under the same
scene is still missing. Soup's `ColorUtil.getClientColor()` can animate a multi-color theme, while
Kuruma uses the theme primary color; exact fill shade and line thickness remain parity items.
