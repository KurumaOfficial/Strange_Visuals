# Kuruma Particles — Totem Particles

`default.png` — `F042 TotemParticles` on Minecraft `1.21.11`, GUI scale `2`, `en_us`, Soup defaults
(`colormode=Vanilla`, `colorcount=Solo`, Soup palette, `coloranimation=Wave`, `mode=Bloom`,
`physics=Fly`, `particlecount=30`, `emitterduration=30`, `lifetime=3`, `speed=0.5`, `scale=1.5`,
`linkdistance=1.0`). Night in the open forest clearing (`time=18000`, clear weather), first person,
pitch `45`, looking down at the player.

Four devtools `totem` bursts were issued 250 ms apart and the screenshot was taken about 0.3 s after
the last burst. The Vanilla green/yellow Bloom glows are visible around the player. The corrected
Soup Bloom texture (`bloom_small.png`) is a soft radial glow, so the default effect is intentionally
subtle; Stars/Hearts provide the harder highlights in the other particle goldens. All other Kuruma
features are disabled.

Smoke checks covered the real totem status path (via `TotemPop`'s fake key and the shared service),
the Cube wireframe mode, the Network mode with links, and the Vanilla/Sync/Custom color branches.
No material, batch or mixin errors were logged. Unit tests cover the 12 settings, visibility,
ranges, the shared particle update/expiry and the color helpers.

The Soup `1.21.4` reference `tests/golden/soup-1.21.4/totemparticles.png` uses the same four totem
bursts, night scene and pitch. Soup's Vanilla Bloom glows are much larger, softer and brighter than
Kuruma's small, dense dots; the green/yellow color matches. Soup draws textured particles with
additive blending; Kuruma uses the vanilla `entityTranslucentEmissive` alpha path and `lines` for
Cube/Pyramid/Network. The reference confirms that exact particle scale, Bloom texture size, blend and
the 18-mode glyph selection remain parity items. The Soup scene is the platform while the Kuruma
golden uses the forest clearing; the particle cloud is the comparison focus.
