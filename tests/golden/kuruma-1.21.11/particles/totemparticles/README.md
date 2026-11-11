# Kuruma Particles — Totem Particles

`default.png` — `F042 TotemParticles` on Minecraft `1.21.11`, GUI scale `2`, `en_us`, Soup defaults
(`colormode=Vanilla`, `colorcount=Solo`, Soup palette, `coloranimation=Wave`, `mode=Bloom`,
`physics=Fly`, `particlecount=30`, `emitterduration=30`, `lifetime=3`, `speed=0.5`, `scale=1.5`,
`linkdistance=1.0`). Night at the shoreline viewpoint (`-36.87 80 -74.49`, `time=18000`, clear
weather), first person, pitch `45`, looking down at the player.

Four devtools `totem` bursts were issued 250 ms apart and the screenshot was taken about 0.3 s after
the last burst. The Vanilla green/yellow additive Bloom glows are visible around the player. The
corrected Soup Bloom texture (`bloom_small.png`) is a soft radial glow; with the additive path the
default effect is now larger and brighter than before, but still smaller than Soup's much larger
glows. All other Kuruma features are disabled.

Smoke checks covered the real totem status path (via `TotemPop`'s fake key and the shared service),
the Cube wireframe mode, the Network mode with links, and the Vanilla/Sync/Custom color branches.
No material, batch or mixin errors were logged. Unit tests cover the 12 settings, visibility,
ranges, the shared particle update/expiry and the color helpers.

The Soup `1.21.4` reference `tests/golden/soup-1.21.4/totemparticles.png` uses the same four totem
bursts, night scene and pitch. Soup's Vanilla Bloom glows are still larger and softer; Kuruma now
uses the same additive `kuruma:pipeline/particle_additive` blend with white RGB + alpha masks, so
the white-hot accumulation and green/yellow color match much more closely. Exact particle scale,
Bloom texture size and the 18-mode glyph selection remain parity items. The Soup scene is the
platform while the Kuruma golden uses the shoreline; the particle cloud is the comparison focus.
