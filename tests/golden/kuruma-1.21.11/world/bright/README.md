# Kuruma World — Bright

`default.png` — `F034 Bright` on Minecraft `1.21.11`, GUI scale `2`, `en_us`, Soup defaults
(`bright=1.0`). Survival in the clean `WatermarkWorld` scene at the spawn viewpoint at night
(`time=18000`, clear weather, full health/hunger, empty hotbar, no chat). All other Kuruma features
are disabled.

With the slider at `1.0` the lightmap gamma becomes `max(vanillaGamma, 10)`: terrain, foliage, water
and the held hand are fully lit while the sky stays night-dark. The smoke run also covered
`bright=0.5` (intermediate light) and `bright=0.0` (identical to vanilla); disabling the feature
immediately restores the vanilla gamma.

This is a Kuruma baseline, **not** a Soup parity diff yet: a Soup `1.21.4` golden under the same
scene is still missing. The exact night-light level produced by Soup's gamma override remains a
parity item.
