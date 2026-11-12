# Kuruma World — Target Render

`default.png` — `F032 TargetRender` Legacy mode on Minecraft `1.21.11`, GUI scale `2`, `en_us`, Soup
defaults (`colormode=Sync`, `colorcount=Solo`, Soup palette, `rendertype=Legacy`,
`legacytexture=Capture`, `optimalaim=false`, `staticmode=false`, `legacysize=1.0`,
`ghoststexture=Soft`, `ghostsblend=Plasma`, `ghostslength=1.3`, `ghoststrajectory=Standard`,
`ghostsradiusmodifier=1.6`, `ghostsstart/endsize=0.7/0.1`, `ghostscount=4`,
`ghostssubdivision=5`, `followtime=0`, `speedmod=0.5`, `maxdistance=64`). Creative at the shoreline
viewpoint (`-36.87 80 -74.49`, `time=6000`, clear weather, first person), facing a client-side
`[Fake]` RemotePlayer spawned by the devtools `target` command three blocks away.

The screenshot was taken about 0.6 s after the feature re-acquired the dummy, during the 500 ms
fade. The Capture brackets draw through the depth-free additive overlay, matching Soup's non-depth
`TEXTURE` batch for a visible target; an invisible target falls back to the depth-tested additive
batch. The four corner colors use Soup's animated brighter/darker accent fade (`22/0/45/67` corner
indices).

Ghost geometry now matches Soup exactly: one billboard is `baseScale * animation` world units wide
(not twice that), the trajectory clock is the local player's interpolated `tickCount - 1`, the Spiral
multiplier is the configured `round(10 * length)` trail length, and the radius modifier comes from
`ghostsradiusmodifier` instead of a hardcoded `1.6`. The orbit math lives in `TargetGhostOrbit` so
the trajectory formulas are unit-tested and the render loop reuses one scratch vector per frame.

Smoke checks covered all three render modes, the Ghosts Plasma and Smoke blends, the visible/
invisible Legacy depth paths, target acquisition/loss and the last-target follow path. `circle.png`
uses `rendertype=Circle`; the two vertical ring positions use Soup's `|1 + sin(x)| / 2` wave rather
than a plain `|sin|`, the closing segment is clamped to the last table vertex like Soup's
`cosSin(i + 1, size)`, and the vertical wave is the same additive `POSITION_COLOR` triangle band as
Soup instead of separate line strokes. `ghosts.png` uses `rendertype=Ghosts` with the Soft texture,
Plasma blend and Standard trajectory. Sync Circle and Ghosts colors use Soup's animated
brighter/darker fade (`index × 4` for Circle, `ghostPosition × 180` for Ghosts). Unit tests cover
the 20 settings, visibility/ranges, texture namespaces, feature metadata, the color/fade helpers,
the `|1 + sin| / 2` wave, the clamped circle table and the Standard/Spiral/Atomic orbit math.

This is a Kuruma baseline, **not** an automated parity diff: same-version pixel comparison is still
pending. The Soup `1.21.4` references `tests/golden/soup-1.21.4/targetrender.png`,
`targetrender-circle.png` and `targetrender-ghosts.png` use the same dummy, three-block distance,
first-person aim and defaults. The Capture bracket family and additive white-hot accumulation now
match Soup; the exact rotation phase, Circle wave phase and Ghosts phase remain capture-dependent,
so they are not treated as fixed constants.
