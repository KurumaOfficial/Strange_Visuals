# Kuruma World — Light

`default.png` — `F037 Light` on Minecraft `1.21.11`, GUI scale `2`, `en_us`, Soup defaults
(`customlightcolor=false`, `lightcolor=0xFFD97757`). Survival in the clean `WatermarkWorld` scene
at the spawn viewpoint (`time=6000`, clear weather, full health/hunger, empty hotbar, no chat).
Bright, Fog, AspectRatio, Gps, ItemOverlay and all other Kuruma features are disabled.

With the custom color disabled the lightmap uses the theme accent (`0xFFE91E63`), so terrain,
foliage, water and the held hand receive the Soup pink light tint while the sky plane keeps its
normal blue. The smoke run also covered the custom `0xFF3366FF` color (blue light tint) and the
feature off (vanilla white light).

The Soup `1.21.4` reference `tests/golden/soup-1.21.4/light.png` shows the same effect at the spawn
viewpoint: terrain, water and the held hand are tinted while the sky stays blue. Soup's default theme
accent produces a magenta/purple tint, while Kuruma's Dark theme `0xFFE91E63` produces a red/pink
tint; theme colors are intentionally different. Soup's `Light` also modified the block-light
uniform; in 1.21.11 that value is the lightmap `AmbientColor` vector, mixed only by the dimension
ambient-light factor, so the overworld tint is dominated by `SkyLightColor`. Exact per-dimension
tint strength remains a parity item.
