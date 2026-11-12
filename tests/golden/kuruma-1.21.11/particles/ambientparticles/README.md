# Kuruma Particles — Ambient Particles

`default.png` — `F039 AmbientParticles` on Minecraft `1.21.11`, GUI scale `2`, `en_us`, Soup
defaults (`colormode=Sync`, `colorcount=Solo`, Soup palette, `coloranimation=Wave`, `mode=Stars`,
`physics=Fly`, `regularcount=100`, `regularscale=2.5`, `fireflycount=30`, `fireflyscale=1`,
`firefly.traillength=20`, `geometricscount=50`, `geometricsscale=2`, `linkdistance=5`, `maxlinks=5`,
`spawnradius=25`, `spawnheight=4`). Day at the shoreline viewpoint (`-36.87 80 -74.49`,
`time=6000`, clear weather), first person, pitch `-10`, with the temporary stone target block
removed to match the Soup reference. The 100 Stars are scattered through the 50×50×4 spawn volume;
the field is intentionally sparse and subtle like Soup.

`firefly.png` — the same view with `mode=Firefly` only, after four to five seconds so the 20-tick
trails are established. The separate `FireflyParticle` renderer draws the Soup grayscale firefly
texture as fading camera-facing trail quads through the additive `kuruma:pipeline/particle_additive`
(`SRC_ALPHA, ONE`, depth test on, depth write off). Trail alpha uses Soup's truncating
`(int) (alpha × 255)` replacement; this capture includes that refinement.

`network.png` — `mode=Network` only at the default five-block link distance and five-link cap. The
shared `lines` renderer receives a non-zero `maxLinks` style, so each particle contributes at most
five links. Links use Soup's nearest-first order, the `+0.1` Y offset, the camera-distance link
cap/fade and per-endpoint colors; this capture includes those refinements.

Smoke checks covered Cube/Pyramid with Emerge physics, the all-19-mode stress run
(`regularcount=500`, `fireflycount=100`, `geometricscount=200`, scale 5, 40-tick trails, 10 links
per particle), the default population maintenance and the additive firefly batch at 10/0.3/5 and
30/1/20 settings. No missing textures, pipeline or batch errors were logged. Frame time stayed at
the 30 fps inactive-window cap during the captures. Particles and fireflies cache the extraction
frustum, skip off-screen work and age invisible fireflies by `2` per tick like Soup; regular world
particles freeze for 19 invisible ticks and then age by the accumulated count, matching
`AbstractParticle.update`. This capture includes that culling pass; the window was focused during
the capture pass so the results are not limited by the inactive-window cap.

This is a Kuruma baseline, **not** an automated parity diff: same-version pixel comparison is still
pending. The Soup `1.21.4` references `tests/golden/soup-1.21.4/ambientparticles.png`,
`ambientparticles-firefly.png` and `ambientparticles-network.png` use the same defaults at
`-36.87 80 -74.49`, first person, pitch `-10`, day/clear. The Soup scene keeps the held shield and
hand item, so the backdrop differs; the particle field is the comparison focus.

`ambientparticles.png`: Soup's small theme-tinted Stars are sparse and subtle like Kuruma's; the
glyphs match (small pink star/flower shapes) and only the theme accent differs. The shared textured
particle batch now uses the same additive path, so the Stars accumulate a white-hot core like Soup.

`ambientparticles-firefly.png`: Soup's 20-tick trails are long, soft, bright pink-white streaks with
a white-hot core. Kuruma now uses the same additive grayscale texture path, so the white-hot core and
theme tint match much more closely. Kuruma's streaks are still thicker/rounder and the visible
distribution differs because the spawn positions are random; exact trail thickness, bloom size and
per-frame near-camera culling remain parity items.

`ambientparticles-network.png`: both draw thin theme-colored links with a similar density and
five-link cap; Soup is light pink, Kuruma crimson, because of the theme accent.
