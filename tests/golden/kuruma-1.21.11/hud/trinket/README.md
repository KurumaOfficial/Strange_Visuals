# Kuruma HUD — Trinket

`default.png` — `F049 Trinket` on Minecraft `1.21.11`, GUI scale `2`, `en_us`. Survival inventory in
the open forest clearing (`time=6000`, clear weather), with the Kuruma HUD hidden so the inventory
screen is unobstructed.

The `trinket` feature was enabled with Soup defaults (`gravity=0.5`, `weight=1`, `friction=0.98`,
`bounce=0.7`, `groundfriction=0.9`, trail on, `icontype=Atom` at `16` px, `enableparticles=true`,
`particlemode=Bloom+Stars`). The screenshot was taken ten seconds after opening the inventory, once
the initial fall, bounce particles and trail had expired. The 16 px Atom icon rests on the top edge
of the `176×166` inventory panel, tinted by the active client color.

The renderer is driven by Fabric screen events on `InventoryScreen` only, matching Soup's
`SurvivalInventoryMixin`. Physics collides with the screen edges, the inventory rectangle, the
optional `147×166` recipe-book rectangle and the `120/32` px status-effect panels (step `33`, or
`132/(n−1)` for more than five effects). Smoke checks covered the fall and edge bounce, the seven
Bloom+Stars bounce particles, the four-step bloom trail above `0.5` speed, and the eight bounce
sound types without missing-resource errors. Drag/throw is wired through the same screen events but
was not automatable in this smoke run, so it remains a manual check.

This is a Kuruma baseline, **not** a Soup parity diff yet: a Soup `1.21.4` golden under the same
scene is still missing. Cube/Pyramid particles draw the `5 × size` `bloom_small.png` glow before their
wireframes. Particles and the bloom use the additive `gui_textured_additive` pipeline, and the trail
uses the `gui_textured_screen` pipeline, matching Soup's `SRC_ALPHA/ONE` and
`ONE/ONE_MINUS_SRC_COLOR` blends. The trail uses the separate opaque grayscale `trail.png` mask,
because the screen blend reads RGB rather than alpha; particles use the white-RGB additive masks.
Particle ordering now follows Soup: textured particles in spawn
order, then all Cube wireframes, then all Pyramid wireframes. Trail, particle and link alpha now use
Soup's truncating `(int) (alpha × 255)` replacement; this capture predates that one-step refinement,
so a recapture is pending. The additive particle masks were also re-normalized to white RGB with
their alpha preserved, avoiding the previous squared glow; this capture predates that fix too.
