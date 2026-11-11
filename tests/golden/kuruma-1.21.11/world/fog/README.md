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

The Soup `1.21.4` reference is `tests/golden/soup-1.21.4/fog.png` at the same spawn viewpoint.
Both show the pink theme-synced terrain fog, pink/purple horizon and tinted clouds with the default
`fogdistance=100`. Soup's `BackgroundRenderer` split is a single `FogData` upload in 1.21.11; the
exact sky tint and 2-block start remain version-sensitive parity items.
