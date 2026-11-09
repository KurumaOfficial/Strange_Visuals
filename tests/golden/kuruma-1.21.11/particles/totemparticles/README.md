# Kuruma Particles — Totem Particles

`default.png` — `F042 TotemParticles` on Minecraft `1.21.11`, GUI scale `2`, `en_us`, Soup defaults
(`colormode=Vanilla`, `colorcount=Solo`, Soup palette, `coloranimation=Wave`, `mode=Bloom`,
`physics=Fly`, `particlecount=30`, `emitterduration=30`, `lifetime=3`, `speed=0.5`, `scale=1.5`,
`linkdistance=1.0`). Survival in the clean `WatermarkWorld` scene at the spawn viewpoint
(`time=6000`, clear weather, third person, yaw `0`, pitch `10`).

The devtools `totem` command called the `TotemParticleService` directly. The screenshot was taken
about 0.45 s after the burst: the Vanilla green/yellow Bloom masks are rising around the player,
with the emitter still spawning per tick. All other Kuruma features are disabled.

Smoke checks covered the real totem status path (via `TotemPop`'s fake key and the shared service),
the Cube wireframe mode, the Network mode with links, and the Vanilla/Sync/Custom color branches.
No material, batch or mixin errors were logged. Unit tests cover the 12 settings, visibility,
ranges, the shared particle update/expiry and the color helpers.

This is a Kuruma baseline, **not** a Soup parity diff yet: a Soup `1.21.4` golden under the same
scene is still missing. Soup draws textured particles with additive blending; Kuruma uses the
vanilla `entityTranslucentEmissive` alpha path and `lines` for Cube/Pyramid/Network. Exact particle
scale, blend and the 18-mode glyph selection remain parity items.
