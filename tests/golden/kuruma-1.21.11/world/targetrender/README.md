# Kuruma World — Target Render

`default.png` — `F032 TargetRender` Legacy mode on Minecraft `1.21.11`, GUI scale `2`, `en_us`, Soup
defaults (`colormode=Sync`, `colorcount=Solo`, Soup palette, `rendertype=Legacy`,
`legacytexture=Capture`, `optimalaim=false`, `staticmode=false`, `legacysize=1.0`,
`ghoststexture=Soft`, `ghostsblend=Plasma`, `ghostslength=1.3`, `ghoststrajectory=Standard`,
`ghostsradiusmodifier=1.6`, `ghostsstart/endsize=0.7/0.1`, `ghostscount=4`,
`ghostssubdivision=5`, `followtime=0`, `speedmod=0.5`, `maxdistance=64`). Survival at the shoreline
viewpoint (`-36.87 80 -74.49`, `time=6000`, clear weather, first person), facing a client-side
`[Fake]` RemotePlayer spawned by the devtools `target` command three blocks away.

The screenshot was taken about 0.32 s after the crosshair re-acquired the dummy, so the Capture
corner brackets are visible during the 500 ms fade. `circle.png` uses `rendertype=Circle` with the
animated ring and per-vertex gradient; `ghosts.png` uses `rendertype=Ghosts` with the Soft texture,
Plasma blend and Standard trajectory.

Smoke checks covered all three render modes, the Ghosts Plasma and Smoke blends, target
acquisition/loss and the last-target follow path. Unit tests cover the 20 settings,
visibility/ranges, texture namespaces, feature metadata and the color helpers.

This is a Kuruma baseline, **not** an automated parity diff: same-version pixel comparison is still
pending. The Soup `1.21.4` references `tests/golden/soup-1.21.4/targetrender.png`,
`targetrender-circle.png` and `targetrender-ghosts.png` use the same dummy, three-block distance,
first-person aim and defaults. Soup's legacy Capture reticle is the same bracket family tinted by
the theme; Kuruma now uses the additive `particle_additive` batch and the shared
`WorldBillboard.cameraFacing` helper, so the reticle has the same white-hot accumulation. It is still
wider and at a different rotation phase. Circle is a moving band around the target; both rings sit at
different `circleStep` phases. Ghosts Plasma is now additive and white-hot like Soup, with the Smoke
variant using the `particle_smoke` screen blend; Ghosts scale/trajectory phase remains a parity item.
