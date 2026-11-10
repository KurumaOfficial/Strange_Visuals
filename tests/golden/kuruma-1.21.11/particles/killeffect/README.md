# Kuruma Particles — Kill Effect

`default.png` — `F047 KillEffect` on Minecraft `1.21.11`, GUI scale `2`, `en_us`, Soup defaults
(`effecttype=Particles`, `friendeffecttype=Thunder`, `showforfriends=true`, `targettype=Both`,
`colormode=Sync`, `colorcount=Solo`, Soup palette, `coloranimation=Wave`,
`mode=Stars+Hearts+Bloom`, `physics=Emerge`, `scale=1.5`, `lifetime=3`, `speed=1`, `amount=30`,
`linkdistance=1`, `enablesound=false`, `soundtype=Neptune`, volume/pitch 1). Day in the open forest
clearing (`time=6000`, clear weather), first person, pitch `0`.

A `NoAI` villager was summoned three blocks ahead, hit once with the devtools `attack`, then killed
with a generic damage command. The screenshot was taken about 0.7 s after death, after the vanilla
critical-hit particles had faded but while the 30-particle Emerge burst was still visible around the
last entity center.

`thunder.png` — the same setup with `effecttype=Thunder`, captured about 0.43 s after death. The
feature spawns a client-side visual-only `LightningBolt` at the entity center; the crit particles
from the setup attack had already faded.

Sound smoke used `enablesound=true` and `soundtype=Neptune`; the seven ported
`minecraft:kill_sounds/*` oggs are registered from `KillEffectFeature.onRegister` and no
unknown-sound or missing-resource errors were logged. The friend branch is wired to the persistent
`FriendService` and works once names are added with `/kuruma friend add`.

This is a Kuruma baseline, **not** a Soup parity diff yet: a Soup `1.21.4` golden under the same
scene is still missing. Soup draws textured particles with additive blending; Kuruma uses the
vanilla `entityTranslucentEmissive` alpha path. Exact thunder lifetime, blend and sound timing
remain parity items.
