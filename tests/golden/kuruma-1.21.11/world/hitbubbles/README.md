# Kuruma World — Hit Bubbles

`default.png` — `F040 HitBubbles` on Minecraft `1.21.11`, GUI scale `2`, `en_us`, Soup defaults
(`colormode=Sync`, `colorcount=Solo`, Soup four-color palette, `coloranimation=Wave`,
`bubblestyle=Portal`, `animationtype=Both`, `0.3/0.5/0.5` durations, `Bounce`/`Smooth`,
`rotatespeed=2.0`, `scale=0.75`, `onlycrits=false`). Survival in the clean `WatermarkWorld` scene
at the spawn viewpoint (`time=6000`, clear weather, full health/hunger, empty hotbar, no chat).

A `minecraft:cow` sits at `-36.87 81.2 -72`, directly under the crosshair, two blocks south of the
player. The screenshot was taken about 0.3 s after `attack` spawned the bubble: the Soup Sync color
tints the Portal ring with the theme accent (`0xFFE91E63`), the ring is billboarded at the
`EntityHitResult` point, and the `Both` animation is still in its hold phase. All other Kuruma
features are disabled.

Smoke checks covered the four textures (`Default`, `Bold`, `Portal`, `Aura`), the custom cyan color,
the three animation channels and the full appear/hold/disappear lifecycle. No texture, pipeline or
entity-render errors were logged. `Aura` is the Kuruma name for Soup's `Holo` style.

The Soup `1.21.4` reference `tests/golden/soup-1.21.4/hitbubbles.png` uses the same cow position and
attack timing. Soup's Portal ring is brighter and whiter with a stronger additive glow, while
Kuruma's ring is softer and pinker. Soup draws the circle textures with an additive blend; Kuruma
converts the white-on-black masks to white RGB + luminance alpha and uses the vanilla
`entityTranslucentEmissive` alpha blend. Additive glow, exact billboard tilt and stage timing remain
parity items. The Soup scene also shows the platform's stone target block behind the cow; the Kuruma
golden does not, but the cow and ring are the comparison focus.
