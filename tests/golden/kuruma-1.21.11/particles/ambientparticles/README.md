# Kuruma Particles — Ambient Particles

`default.png` — `F039 AmbientParticles` on Minecraft `1.21.11`, GUI scale `2`, `en_us`, Soup
defaults (`colormode=Sync`, `colorcount=Solo`, Soup palette, `coloranimation=Wave`, `mode=Stars`,
`physics=Fly`, `regularcount=100`, `regularscale=2.5`, `fireflycount=30`, `fireflyscale=1`,
`firefly.traillength=20`, `geometricscount=50`, `geometricsscale=2`, `linkdistance=5`, `maxlinks=5`,
`spawnradius=25`, `spawnheight=4`). Day in the open forest clearing (`time=6000`, clear weather),
first person, pitch `-10`. The 100 Stars are scattered through the 50×50×4 spawn volume; the field
is intentionally sparse and subtle like Soup.

`firefly.png` — the same view with `mode=Firefly` only, after six seconds so the 20-tick trails are
established. The separate `FireflyParticle` renderer draws the Soup firefly texture as fading
camera-facing trail quads through `entityTranslucentEmissive`.

`network.png` — `mode=Network` only at the default five-block link distance and five-link cap. The
shared `lines` renderer receives a non-zero `maxLinks` style, so each particle contributes at most
five links.

Smoke checks covered Cube/Pyramid with Emerge physics, the all-19-mode stress run
(`regularcount=500`, `fireflycount=100`, `geometricscount=200`, scale 5, 40-tick trails, 10 links
per particle) and the default population maintenance. Frame time stayed near the baseline
(about 28–30 fps on the dev client). No missing textures or material errors were logged.

This is a Kuruma baseline, **not** a Soup parity diff yet: a Soup `1.21.4` golden under the same
scene is still missing. Soup draws textured particles with additive blending; Kuruma uses the
vanilla `entityTranslucentEmissive` alpha path and `lines` for Cube/Pyramid/Network. Exact firefly
trail size, blend and visibility culling remain parity items.
