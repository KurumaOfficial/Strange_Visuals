# Kuruma World — Trails

`default.png` — `F033 Trails` on Minecraft `1.21.11`, GUI scale `2`, `en_us`, Soup defaults
(`colormode=Sync`, `colorcount=Solo`, Soup four-color palette, `coloranimation=Wave`,
`players=Trail`, `friends=false`, `onlyf5=false`, `style=Solid`, `renderhalf=false`,
`alphafactor=50`, `alpha=100`, `down=0`, `height=100`, `duration=1.5`, `debuglines=false`,
`linewidth=3`). Survival in the clean `WatermarkWorld` scene at the spawn viewpoint (`time=6000`,
clear weather, third person, yaw `0`, pitch `25`).

The devtools `move` command set a small sideways `deltaMovement` for eight client ticks, so the
player strafed left while the feature recorded subdivided position history. The screenshot shows the
Sync-colored `1.8`-block-high ribbon behind the player; all other Kuruma features are disabled.

Smoke checks covered the Tail mode (additive firefly billboards), a custom Quartet palette with
`Faded` style, debug lines with width `4.0`, and the disabled state. No pipeline, batch or mixin
errors were logged. Unit tests cover the 16 settings, visibility, ranges, trail interpolation,
lifetime/alpha and the color helpers.

The Soup `1.21.4` reference `tests/golden/soup-1.21.4/trails.png` uses the same third-person camera
and sideways movement. Soup's ribbon is longer and more translucent with a stronger gradient;
Kuruma's `debugQuads` ribbon is shorter and more solid. The pink Sync color matches. Soup uses a
custom no-cull/no-depth-write `POSITION_COLOR` layer; Kuruma reuses `debugQuads` for the ribbon,
which can introduce depth-write differences. Tail billboards now use the additive
`particle_additive` pipeline and the Soup grayscale firefly texture, matching Soup's additive blend.
Exact alpha/gradient, ribbon length and depth behavior remain parity items; the player skin/items
differ between the two saves.
