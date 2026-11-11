# Kuruma World — EndCrystal

`default.png` — `F044 EndCrystal` on Minecraft `1.21.11`, GUI scale `2`, `en_us`, Soup defaults
(`colormode=Sync`, `colorcount=Solo`, `coloranimation=Wave`, all three model parts,
`yoffset=0`, `size=2.0`, `animationspeed=1.0`, `breakduration=1.0`,
`breakscalemultiplier=0.5`). Survival in the clean `WatermarkWorld` scene at the spawn viewpoint
(`time=6000`, clear weather, full health/hunger, empty hotbar, no chat).

A summoned end crystal sits at `-36 82 -60`, 14 blocks south of the player. The Soup Sync color
tints it with the theme accent (`0xFFE91E63`), `size=2.0` doubles the vanilla model, and the
`alt_crystal` beacon-beam texture produces the glowing-cube appearance. All other Kuruma features
are disabled.

Smoke checks covered the Sync and custom `0xFF3366FF` colors, Wave and Vertex animations, the
`Cube`-only model-part selection, and the break phantom: killing the crystal with
`breakduration=0.1` produced an expanding, fading copy for 6 seconds before it was removed. The
phantom is tracked from `ClientLevel.removeEntity` and submitted after entities; its fade multiplies
the existing alpha with Soup's truncating `(int)` cast. `default.png` shows a live crystal only, so
the phantom fade is covered by the unit test rather than the image.

The Soup `1.21.4` reference `tests/golden/soup-1.21.4/endcrystal.png` shows the same summoned crystal
at `-36 82 -60` from the spawn viewpoint in first person; the stone target block was temporarily
removed to expose it. Soup's Sync cube is smaller and softer than Kuruma's larger flat-shaded custom
cube. Soup used `EndCrystalEntityRendererMixin.render`; 1.21.11 uses a submit collector, so exact
model scale, model-part visibility and texture sampling remain parity items. The Soup player's
armor/held items differ from the Kuruma save and are not part of the crystal comparison.
