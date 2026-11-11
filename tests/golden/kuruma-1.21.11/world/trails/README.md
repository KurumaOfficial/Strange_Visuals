# Kuruma World — Trails

`default.png` — `F033 Trails` on Minecraft `1.21.11`, GUI scale `2`, `en_us`, Soup defaults
(`colormode=Sync`, `colorcount=Solo`, Soup four-color palette, `coloranimation=Wave`,
`players=Trail`, `friends=false`, `onlyf5=false`, `style=Solid`, `renderhalf=false`,
`alphafactor=50`, `alpha=100`, `down=0`, `height=100`, `duration=1.5`, `debuglines=false`,
`linewidth=3`). Survival in the clean `WatermarkWorld` scene at the spawn viewpoint (`time=6000`,
clear weather, third person back, yaw `0`, pitch `25`).

The devtools `move` command set a small sideways `deltaMovement` for eight client ticks, followed by
one zero-movement tick to stop the ribbon at its final point, so the player strafed left while the
feature recorded subdivided position history. The screenshot shows the Sync-colored `1.8`-block-high
translucent ribbon behind the player; all other Kuruma features are disabled. Two floating test
blocks at `-37 79 -75` and `-37 81 -71` were set to air for the capture because they occluded the
ribbon, then restored to stone.

The ribbon batches through the custom `kuruma:pipeline/trail_ribbon` pipeline: `POSITION_COLOR`
quads, `LEQUAL` depth test, depth write off, no culling and `SRC_ALPHA, ONE_MINUS_SRC_ALPHA`
blending. It mirrors Soup's custom no-cull/no-depth-write `POSITION_COLOR` layer while reusing the
texture-free `core/gui_solid` shader. Debug edges use the vanilla `lines` render type. Tail
billboards use the additive `particle_additive` pipeline and the Soup grayscale firefly texture.

Smoke checks covered the Tail mode (additive firefly billboards), a custom Quartet palette with
`Faded` style, debug lines with width `4.0`, and the disabled state. No pipeline, batch or mixin
errors were logged. Unit tests cover the 16 settings, visibility, ranges, trail interpolation,
lifetime/alpha, the color helpers and the trail pipeline state.

The Soup `1.21.4` reference `tests/golden/soup-1.21.4/trails.png` uses the same third-person camera
and sideways movement, and both captures now show a broad translucent pink ribbon. Exact alpha
falloff, ribbon length and Tail bloom remain parity items; the player skin/items differ between the
two saves.
