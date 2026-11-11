# Kuruma HUD — TargetHud

`default.png` — `F018 TargetHud` on Minecraft `1.21.11`, GUI scale `2`, `en_us`, Soup defaults
(`style=Default`, `displaymode=2D`, `livetime=1`, `scale=1`, `backalpha=0.5`,
`animationtype=Decelerate`, `animationmode=Both`, `animationspeed=200`, `particles=true`,
`particlecolormode=Sync`), in survival in the clean `WatermarkWorld` scene (`time=6000`, clear
weather, no chat). `HotBar`, `Watermark`, `Armor`, `CrossHair` and `ModulesList` are disabled for
this baseline.

The target is the `F001 FakePlayer` dummy: it spawns at `-36.87 80 -71.49`, then the camera moves to
`-36.87 80 -74.49` and looks south, so the dummy is the live crosshair target. The panel sits at Soup's
default `10,40` GUI position and shows the dummy's synthetic skin, `[Fake]`, the `61` px health track
with the animated HP bar, the `20` HP string, and no equipment row because the dummy has no items.

`round.png` is the same live `[Fake]` target with `style=Round`: the `120×46` panel, `40 px` face at
`3,3`, `HP: 20` at `48,20.5`, and the `68×9` HP bar at `48,32` with Soup's `1 px` expanded glow and
`5 GUI` softness. Soup's Round geometry is captured in `tests/golden/soup-1.21.4/targethud-round.png`.

`3d_head.png` and `3d_body.png` use `displaymode=3D` with `anchor=HEAD`/`BODY` and `xoffset=0`. The
panel centre follows the projected 0.85/0.5-height anchor; the HP bar lands on the exact same screen
pixels as Soup (`x 395..516`, `y 223..225` for HEAD and `y 341..343` for BODY). Soup references:
`tests/golden/soup-1.21.4/targethud-3d-head.png` and `targethud-3d-body.png`. A `3°` off-centre
target kept the panel anchored and matched Soup's bar bounds within `1 px` (`377..497/498`), so the
projected bounding-box centre and anchor X agree to sub-pixel precision.

`3d_feet.png` uses `anchor3d=FEET` with the camera moved back to `-36.87 80 -77.49` and the live
`[Fake]` target at `-36.87 80 -72.49` (5 blocks away). The FEET anchor is Soup's `0.1` above the
entity's feet and the panel centre is `height / 2 + 5` GUI below the projected anchor, so the 100x36
panel lands fully in frame just above the hotbar; the HP bar occupies physical `y 408..411`. The
camera stands on a temporary stone block at `-37 79 -78`, removed after the capture. Soup's FEET
reference is not captured, but the anchor constant and placement are the audited Soup formula and
the projection is the same one verified by HEAD/BODY.

`particles.png` uses the live `[Fake]` target at 19 HP after the devtools `target_hit` action
(simulated client-side hurt), with `particlemode=Stars`,
`particlespawnloc=Face`, count `7`, size `6`, speed `3`, lifetime `2` and Sync color. Captured
~80 ms after the hit so the stars are still around the face. Soup's equivalent reference is
`tests/golden/soup-1.21.4/targethud-particles.png`; the star sprite shape, size, count and pink
client-color mix match, while the exact positions are random. Textured particles now use the
additive `gui_textured_additive` pipeline, matching Soup's `SRC_ALPHA/ONE` blend; they are grouped
by atlas, and the Cube/Pyramid wireframes flush after the textured batch like Soup's particle
batcher. Particle and Network2D link alpha now follow Soup's truncating `(int) (alpha × 255)`
replacement; these captures predate that one-step refinement, so a recapture is pending. The
additive particle masks were also re-normalized to white RGB with their alpha preserved, so Bloom,
Stars, Logo, Legacy Logo and Sword now reach the intended brightness instead of squared falloff;
these captures predate that fix as well. Particles and Network2D links now render after the panel
with only the user scale, matching Soup's independent particle pass; the panel appear/disappear
animation no longer fades or scales them, and Network2D links pick the nearest eligible particles
first within each node's link cap.

`particles_cube.png`, `particles_pyramid.png` and `particles_network.png` repeat the same hit with
`particlemode=Cube`, `Pyramid` and `Network2D`. The red wireframe cube/pyramid sizes and the
Network2D link web around the face match the Soup references
`targethud-particles-cube.png`, `targethud-particles-pyramid.png` and
`targethud-particles-network.png`. Cube/Pyramid also draw Soup's `5 × size` additive
`bloom_small.png` glow before the wireframes, and 3D mode applies Soup's `1 − depth / 10` particle
scale. The remaining textured
variants share the same sprite path as Stars but are not individually captured.

`equipment.png` uses the same scene but with the local player as the target through Soup's chat path:
open chat (which sets the local player as `lastTarget`) and capture immediately after closing it,
before the `1 s` live time expires. The equipment strip is drawn at `y - 13`, `count × 11` wide and
`11` high, with items at `0.5` scale at `y - 12.5`; this golden verifies that the icons stay inside
the strip instead of overlapping the panel. Soup's chat path leaves its HP bar empty because
`animatedHealth` is only updated while a real target is tracked; Kuruma keeps the bar filled, so this
difference is expected and is not being copied.

`long_name.png` uses the devtools `target` action to spawn a client-side `RemotePlayer` named
`LongTargetNameForScissorTest` at the dummy position (`-36.87 80 -71.49`). The TargetHud panel clips
the name at the panel edge (`LongTargetNa` is visible), exercising Soup's `60 px` scissor path; the
vanilla nametag above the target still shows the full name. The debug target is test-only and does
not change the production `[Fake]` dummy name.

`use_item.png` captures the item-use panel: the devtools `target` dummy is given a golden apple and
`target_use` sets the use progress to 50% (duration 32, 16 ticks remaining). The 24x24 panel slides in
next to the main panel and shows the apple while the dummy is in the eating pose. The arc is
submitted from the same progress through `sdf_arc`; at this 24 px size its band is largely overlapped
by the 16x16 item icon and the panel outline, so the golden documents the panel and use-trigger path
rather than a separable arc ring. The arc duration now follows Soup's `maxUseTick` table
(food/drink 32, crossbow/spear 10, bow 20, block suppressed) instead of always using the stack
duration.

Both panels were compared side by side with `tests/golden/soup-1.21.4/targethud.png` and
`targethud-equipment.png`: panel/face/name/HP-bar positions and the equipment strip geometry match at
GUI scale 2. Colors come from the Kuruma theme and are intentionally different from Soup's client
palette, and the synthetic `[Fake]` UUID selects a different default skin from Soup's local-player
profile copy.

This is a Kuruma baseline, **not** a strict Soup pixel diff yet: the Soup captures are qualitative
`1.21.4` references and the automated same-version diff is still pending. `Round`, scale/fade, target
retention and the textured/geometry particle paths were smoke-tested. 3D HEAD/BODY/FEET are
golden-verified. The item-use panel and use-trigger path are captured by `use_item.png` through the
devtools `target_use` action; the 24 px arc band itself is not separable from the item icon/outline
in that golden. The long-name scissor path is exercised by `long_name.png` through the devtools
`target` action.
