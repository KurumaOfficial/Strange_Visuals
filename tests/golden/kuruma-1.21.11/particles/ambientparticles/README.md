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

This is a Kuruma baseline, **not** an automated parity diff: same-version pixel comparison is still
pending. The Soup `1.21.4` references `tests/golden/soup-1.21.4/ambientparticles.png`,
`ambientparticles-firefly.png` and `ambientparticles-network.png` use the same defaults at
`-36.87 80 -74.49`, first person, pitch `-10`, day/clear. The Soup scene keeps the held shield and
hand item, so the backdrop differs; the particle field is the comparison focus.

`ambientparticles.png`: Soup's small theme-tinted Stars are sparse and subtle like Kuruma's; the
glyphs match (small pink star/flower shapes) and only the theme accent differs.

`ambientparticles-firefly.png`: the largest gap. Soup's 20-tick trails are long, soft, bright
pink-white streaks with a white-hot core; Kuruma's `entityTranslucentEmissive` path produces short,
saturated crimson blobs. Soup draws the firefly texture with additive `SRC_ALPHA, ONE` blending and
depth write off, while Kuruma still uses the alpha path. Exact trail size, additive blend and
visibility culling remain parity items.

`ambientparticles-network.png`: both draw thin theme-colored links with a similar density and
five-link cap; Soup is light pink, Kuruma crimson, because of the theme accent.
