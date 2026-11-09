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

This is a Kuruma baseline, **not** a Soup parity diff yet: a Soup `1.21.4` golden under the same
scene is still missing. Soup draws textured particles with additive blending; Kuruma uses the
vanilla `entityTranslucentEmissive` alpha path and `lines` for Cube/Pyramid/Network. Exact particle
scale, blend and the 18-mode glyph selection remain parity items.
