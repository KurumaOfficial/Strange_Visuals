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

The Soup `1.21.4` reference is `tests/golden/soup-1.21.4/blockhighlight.png`. The block silhouette,
`0.1` fill alpha, `2.0` outline width and pink client color match at GUI scale 2. Soup's
`ColorUtil.getClientColor()` can animate a multi-color theme while Kuruma uses the theme primary
color; with the Dark theme both resolve to the same pink. The automated same-version pixel diff is
still pending.
