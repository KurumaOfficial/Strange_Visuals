# Kuruma World — Fog

`default.png` — `F035 Fog` on Minecraft `1.21.11`, GUI scale `2`, `en_us`, Soup defaults
(`fogdistance=100`, `customfogcolor=false`, `fogcolor=0xFFD97757`). Survival in the clean
`WatermarkWorld` scene at the spawn viewpoint (`time=6000`, clear weather, full health/hunger,
empty hotbar, no chat, no status effects). All other Kuruma features are disabled.

The theme-synced fog (`0xFFE91E63`) starts at 2 blocks and ends at 100 blocks, replacing the
atmospheric terrain fog with Soup's spherical fog; cylindrical render-distance fog is disabled.
The shared vanilla fog color also tints the sky and cloud fog, while `FogSkyEnd`/`FogCloudsEnd`
stay vanilla. This produces the pink terrain and purple/pink horizon in the baseline.

Smoke checks covered `fogdistance=20` (near-total blue when combined with a custom color),
`fogdistance=200` (only far terrain fogged), custom `0xFF3366FF`, and blindness gating (vanilla
black blindness fog, no custom tint). Other gated cases are water/lava/powder-snow submersion and
darkness.

This is a Kuruma baseline, **not** a Soup parity diff yet: a Soup `1.21.4` golden under the same
scene is still missing. Soup's 1.21.4 `BackgroundRenderer` split is now a single `FogData` upload;
the exact sky tint and 2-block start remain parity items.
