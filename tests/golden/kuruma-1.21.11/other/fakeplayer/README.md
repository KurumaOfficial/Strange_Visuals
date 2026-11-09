# Kuruma Other — Fake Player

`default.png` — `F001 FakePlayer` on Minecraft `1.21.11`, GUI scale `2`, `en_us`, Soup defaults
(`autototem=false`, `regen=true`, `invisibility=false`, empty armor multiselect). Survival in the
clean `WatermarkWorld` scene (`time=6000`, clear weather, full health/hunger, empty hotbar, no
chat).

A small grass platform at `y=79` sits south of the spawn point. The dummy was spawned at
`-36.87 80 -71.5` and the camera is at the spawn viewpoint `-36.87 80 -74.49`, looking south. The
dummy renders through the vanilla player renderer with a synthetic `[Fake]` profile (default skin,
name tag above the head); `noGravity`/`noPhysics` keep it on the platform.

Smoke checks covered spawning/despawning, a local hit (hurt flash, no server packet), the netherite
armor multiselect, invisibility (name tag hidden, armor remains visible as in vanilla) and death
removal after repeated hits. FPS stayed at the scene baseline with the dummy enabled or disabled.
No entity, duplicate-UUID or render errors were logged.

This is a Kuruma baseline, **not** a Soup parity diff yet: a Soup `1.21.4` golden under the same
scene is still missing. Soup disables the module when the dummy dies; Kuruma keeps the module
enabled with no dummy until it is toggled off/on. The synthetic profile UUID avoids 1.21.11's
duplicate-entity warning, so the local player's skin is not reused.
