# Kuruma World — Jump Circles

`default.png` — `F031 JumpCircles` on Minecraft `1.21.11`, GUI scale `2`, `en_us`, Soup defaults
(`colormode=Sync`, `colorcount=Solo`, Soup four-color palette, `coloranimation=Wave`,
`circlestyle=Default`, `animationtype=Both`, `1.0/1.5/1.0` durations, `Bounce`/`Smooth`,
`rotatespeed=2.0`, `circlescale=1.0`). Survival in the clean `WatermarkWorld` scene at the spawn
viewpoint (`time=6000`, clear weather, full health/hunger, empty hotbar, no chat) with the camera in
`THIRD_PERSON_BACK`, yaw `180`, pitch `35`.

The devtools `jump` command called `LocalPlayer.jumpFromGround()`; the screenshot was taken about
0.55 s later, while the 1.0 s appear stage and 1.5 s hold stage still overlap the player. The Soup
Sync color tints the 2×2 ground quad with the theme accent (`0xFFE91E63`). The quad lies in the
world XZ plane at the take-off position plus `0.01`, the ground-plane equivalent of Soup's
camera-relative `X90` quad, and rotates with the per-circle random angular velocity. All other
Kuruma features are disabled.

Smoke checks covered the four textures (`Default`, `Bold`, `Portal`, `Aura`), a custom green/yellow
BOLD palette, `Wave`/`Vertex` colors, the three animation channels and the full
appear/hold/disappear lifecycle. No texture, pipeline or batch errors were logged. `Aura` is the
Kuruma name for Soup's `Holo` style.

The Soup `1.21.4` reference `tests/golden/soup-1.21.4/jumpcircles.png` uses the same camera and
position and shows the ring at the player's feet with the Sync pink. Kuruma uses the additive
`kuruma:pipeline/particle_additive` batch and the shared `WorldBillboard.groundPlane` helper, so the
ring shares Soup's white-hot accumulation and depth-write-off behavior. The default pink ring
measures `87 px` wide here against Soup's `86 px`, so the radius matches within a pixel. Soup's
ring measures taller (`99 px`) because its quad is composed in camera space: the `X90` rotation
combines with the camera pitch into a slightly viewer-facing ellipse. Kuruma intentionally draws a
true XZ decal, so the ring stays flat on the block surface instead of tilting with the camera; the
height difference is that deviation, not a radius mismatch. Both clients hook the local player's
jump (`LivingEntity.jump` in Soup, `LivingEntity.jumpFromGround` through `JumpService` in Kuruma),
so the spawn timing comes from the same event. Soup's player wears diamond armor and holds a
shield/torch; Kuruma's golden uses the save's skin/items, so those differences are not part of the
circle comparison.
