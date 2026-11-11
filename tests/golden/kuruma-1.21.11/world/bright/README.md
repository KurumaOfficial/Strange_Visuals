# Kuruma World — Bright

`default.png` — `F034 Bright` on Minecraft `1.21.11`, GUI scale `2`, `en_us`, Soup defaults
(`bright=1.0`). Survival in the clean `WatermarkWorld` scene at the spawn viewpoint at night
(`time=18000`, clear weather, full health/hunger, empty hotbar, no chat). All other Kuruma features
are disabled.

With the slider at `1.0` the lightmap gamma becomes `max(vanillaGamma, 10)`: terrain, foliage, water
and the held hand are fully lit while the sky stays night-dark. The smoke run also covered
`bright=0.5` (intermediate light) and `bright=0.0` (identical to vanilla); disabling the feature
immediately restores the vanilla gamma.

The Soup `1.21.4` reference is `tests/golden/soup-1.21.4/bright.png` at the same night time and
spawn viewpoint. Both show fully lit terrain/water with a dark night sky, matching the `bright=1.0`
gamma override. The automated same-version pixel diff is still pending.
