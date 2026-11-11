# Kuruma World — Target Render

`default.png` — `F032 TargetRender` Legacy mode on Minecraft `1.21.11`, GUI scale `2`, `en_us`, Soup
defaults (`colormode=Sync`, `colorcount=Solo`, Soup palette, `rendertype=Legacy`,
`legacytexture=Capture`, `optimalaim=false`, `staticmode=false`, `legacysize=1.0`,
`ghoststexture=Soft`, `ghostsblend=Plasma`, `ghostslength=1.3`, `ghoststrajectory=Standard`,
`ghostsradiusmodifier=1.6`, `ghostsstart/endsize=0.7/0.1`, `ghostscount=4`,
`ghostssubdivision=5`, `followtime=0`, `speedmod=0.5`, `maxdistance=64`). Survival in the clean
`WatermarkWorld` scene at the spawn viewpoint (`time=6000`, clear weather, first person), facing an
`F001 FakePlayer` dummy three blocks away.

The screenshot was taken about 0.32 s after the crosshair re-acquired the dummy, so the Capture
corner brackets are visible during the 500 ms fade. `circle.png` uses `rendertype=Circle` with the
animated ring and per-vertex gradient; `ghosts.png` uses `rendertype=Ghosts` with the Soft
texture and Standard trajectory.

Smoke checks covered all three render modes, target acquisition/loss and the last-target follow
path. Unit tests cover the 20 settings, visibility/ranges, texture namespaces, feature metadata and
the color helpers.

This is a Kuruma baseline, **not** an automated parity diff: same-version pixel comparison is still
pending. The Soup `1.21.4` references `tests/golden/soup-1.21.4/targetrender.png`,
`targetrender-circle.png` and `targetrender-ghosts.png` use the same FakePlayer dummy, three-block
distance, first-person aim and defaults. Soup's legacy Capture reticle is the same bracket family
tinted by the theme (pink vs crimson), but it is tighter and rotated across the chest, while the
Kuruma baseline shows wider arcs; the texture, size and rotation phase still differ. Circle is a
moving band around the target: Soup's ring sits at chest height and Kuruma's baseline ring sits
around the legs because `circleStep` is at a different phase. Ghosts shows a compact bright ring in
Soup and larger trailing blobs in the Kuruma baseline, so the Ghosts blend/scale/trajectory phase
remains a parity item. Soup draws Legacy/Ghosts through additive textured batches with a depth
flag; Kuruma uses `entityTranslucentEmissive` and `lines`.
