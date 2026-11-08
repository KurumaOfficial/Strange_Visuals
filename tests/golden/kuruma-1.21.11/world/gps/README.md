# Kuruma World — Gps

`default.png` — `F036 Gps` on Minecraft `1.21.11`, GUI scale `2`, `en_us`, Soup defaults
(`anchor=Point`, `arrowtype=Fill`, `arrowsize=16`, `arrowradius=50`, `showbeam=true`,
`markersize=16`, `showdistance=false`, auto-delete off). Survival in the clean `WatermarkWorld`
scene at the spawn viewpoint (`time=6000`, clear weather, full health/hunger, empty hotbar, no
chat). Fog, AspectRatio, ItemOverlay and all other Kuruma features are disabled.

The player faces south (`yaw=0`) and the target is set to `-36 80 -20` with the client command
`/gps -36 80 -20` (54 blocks ahead). The Fill arrow is anchored at the Soup Point position
(horizontal centre, one quarter of the GUI height) and rotated toward the target; the location
pin is projected from the target world position and drawn near the crosshair. Both use Soup's
vertical gradient: the full theme accent on top, `multDark(0.4) × alpha 0.5` at the bottom.

Smoke checks covered the `/gps clear`, `/gps x y z` and `/gps x z` command branches, Crosshair
anchor, Outline arrow, distance labels on the arrow (Above) and marker, and the auto-delete path
(target at the player position cleared on the next tick with the localized "target reached"
message). The sprint radius animation is covered by unit tests (0→12 over 150 ms).

This is a Kuruma baseline, **not** a Soup parity diff yet: a Soup `1.21.4` golden under the same
scene is still missing. Exact anchor offsets and the `ProjectionUtil` margin remain parity items.
