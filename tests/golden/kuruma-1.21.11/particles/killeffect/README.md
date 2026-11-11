# Kuruma Particles — Kill Effect

`default.png` — `F047 KillEffect` on Minecraft `1.21.11`, GUI scale `2`, `en_us`, Soup defaults
(`effecttype=Particles`, `friendeffecttype=Thunder`, `showforfriends=true`, `targettype=Both`,
`colormode=Sync`, `colorcount=Solo`, Soup palette, `coloranimation=Wave`,
`mode=Stars+Hearts+Bloom`, `physics=Emerge`, `scale=1.5`, `lifetime=3`, `speed=1`, `amount=30`,
`linkdistance=1`, `enablesound=false`, `soundtype=Neptune`, volume/pitch 1). Day at the shoreline
viewpoint (`-36.87 80 -74.49`, `time=6000`, clear weather), first person, pitch `0`.

A `NoAI` armor stand was summoned 2.5 blocks ahead, hit once with the devtools `attack`, then killed
with a generic damage command. The screenshot was taken about 0.7 s after death. The devtools
`vanilla_particles=MINIMAL` mode suppressed the vanilla poof; the 30-particle additive Emerge burst
is visible around the last entity center as a bright pink/white cloud.

`thunder.png` — the Thunder variant captured in the earlier forest-clearing setup, about 0.43 s after
death. The feature spawns a client-side visual-only `LightningBolt` at the entity center; the crit
particles from the setup attack had already faded.

Sound smoke used `enablesound=true` and `soundtype=Neptune`; the seven ported
`minecraft:kill_sounds/*` oggs are registered from `KillEffectFeature.onRegister` and no
unknown-sound or missing-resource errors were logged. The friend branch is wired to the persistent
`FriendService` and works once names are added with `/kuruma friend add`.

This is a Kuruma baseline, **not** a same-scene Soup parity diff: a Soup `1.21.4` golden under the
same scene is still missing. Kuruma now uses the additive `kuruma:pipeline/particle_additive` blend
with white RGB + alpha masks, matching Soup's textured-particle blend; the burst is much brighter
and whiter than the previous alpha path. Exact burst scale/lifetime, thunder lifetime and sound
timing remain parity items.
