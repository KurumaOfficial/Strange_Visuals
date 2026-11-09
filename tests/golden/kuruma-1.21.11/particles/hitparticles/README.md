# Kuruma Particles — Hit Particles

`default.png` — `F041 HitParticles` on Minecraft `1.21.11`, GUI scale `2`, `en_us`, Soup defaults
(`colormode=Sync`, `colorcount=Solo`, Soup four-color palette, `coloranimation=Wave`,
`mode=Stars+Hearts+Bloom`, `physics=Fly`, `scale=3`, `linkdistance=3`, `spawnloc=Hit Loc`,
`showself=true`, `onlycrits=false`, `amount=2`, `spawnfrequency=1`, `lifetime=2`, `speed=2`).
Survival in the open forest respawn clearing, `time=6000`, clear weather, first person, pitch `0`.

The devtools `attack` command hit an `armor_stand` placed three blocks ahead with `NoGravity` and
`ShowArms`. Three attacks were issued 250 ms apart and the screenshot was taken about 0.4 s after the
last hit: the default two particles per hit are visible as small magenta Stars/Hearts around the hit
point, with the corrected Soup `bloom_small.png` adding a much softer glow. All other Kuruma
features are disabled.

Smoke checks covered the `Center` spawn location, `Network` links with Custom/Duo/Wave colors,
`Glyph` textures, `Only Crits` (a ground hit spawns nothing), and an all-18-mode stress run with
`amount=5`, `spawnfrequency=10`, `lifetime=5`, `scale=5`, Quartet/Vertex colors. The stress run
rendered 250+ particles plus Network links without missing textures, material errors or frame-time
regression (about 30–32 fps before and during the burst on the dev client).

This is a Kuruma baseline, **not** a Soup parity diff yet: a Soup `1.21.4` golden under the same
scene is still missing. Soup draws textured particles with additive blending; Kuruma uses the
vanilla `entityTranslucentEmissive` alpha path and `lines` for Cube/Pyramid/Network. Exact blend,
particle scale and the hit-position offset remain parity items.
