# Kuruma World — FriendsTargetRender

`default.png` — `F028 FriendsTargetRender` on Minecraft `1.21.11`, GUI scale `2`, `en_us`. Day in the
open forest clearing (`time=6000`, clear weather), HUD hidden so the world render is unobstructed.

The feature was enabled with Soup defaults: Custom palette, `Legacy` with the `Capture` texture,
optimal aim off, legacy size `1.0`, priority `Friend`, show-on `Friends`, follow time `5` s,
animation speed `0.7` and a `128` block friend range. The local player `[Fake]` dummy was added with
`/kuruma friend add [Fake]`; the dummy stands at `-32.5 73 -88.5` and looks at a husk at
`-32.5 73 -85.5`. The camera is at `-34.5 73 -91.5` looking toward the pair.

The pink translucent `Capture` billboard around the husk is the Legacy friend target. The dummy is
the friend at the left of the frame. Smoke checks also rendered the Circle ring and Ghosts blobs at
the same target, and a 1.5 legacy size/optimal aim made the default Legacy shape more obvious.
Default Legacy on a small target is intentionally subtle because the billboard sits close to the
target's center.

This is a Kuruma baseline, **not** a Soup parity diff yet: a Soup `1.21.4` golden under the same
scene is still missing. The scene uses the dev-only `F001 FakePlayer` because a second real client
is not available; real friends are managed with `/kuruma friend add`. The feature reuses the shared
`TargetRenderRenderer` style snapshot and adds no new textures or shaders.
