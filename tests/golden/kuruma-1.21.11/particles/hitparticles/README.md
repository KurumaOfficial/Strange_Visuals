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

The Soup `1.21.4` reference `tests/golden/soup-1.21.4/hitparticles.png` uses the same armor-stand
target and three attacks 250 ms apart, captured 400 ms after the last hit. Soup's Stars/Hearts/Bloom
burst is larger, brighter and denser than Kuruma's small, sparse particles. The Soup player stands on
the platform with the stone target block, while the Kuruma golden uses the forest clearing; the armor
stand and hit timing are equivalent. Soup draws textured particles with additive blending; Kuruma
uses the vanilla `entityTranslucentEmissive` alpha path and `lines` for Cube/Pyramid/Network. The
reference confirms that exact blend, particle scale, bloom glow and hit-position offset remain parity
items.
