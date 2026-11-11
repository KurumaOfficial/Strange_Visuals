# Kuruma World — Hitboxes

`default.png` — `F030 Hitboxes` on Minecraft `1.21.11`, GUI scale `2`, `en_us`, Soup defaults
(`rendermode=Both`, `eyesline=false`, `colormode=Sync`, `color=0xFFFFFFFF`,
`friendcolor=0xFF00FF00`). Survival in the clean `WatermarkWorld` scene at the spawn viewpoint
(`time=6000`, clear weather, full health/hunger, empty hotbar, no chat).

A small grass platform at `y=79` holds a `minecraft:cow` at `-38.5 80 -67` and a
`minecraft:pig` at `-35.5 80 -67`, both `NoAI`, seven blocks south of the player. The Soup Sync
color tints both boxes with the theme accent (`0xFFE91E63`); each box uses the `0.1` fill and the
`2.0` outline, and living boxes are tinted toward red by `hurtTime`. All other Kuruma features are
disabled.

`eyesline.png` repeats the shot with `eyesline=true`. The four red eye-level lines form a square
around each entity and read as a red bar from the front.

Smoke checks covered feature on/off, `Fill`/`Outline`/`Both` modes, the custom cyan color, the
eyes line, and a `damage` hit on the cow (the living box tint). FPS stayed at the scene baseline
with the feature enabled or disabled. No render or pipeline errors were logged.

The Soup `1.21.4` reference is `tests/golden/soup-1.21.4/hitboxes.png`. Soup only styles vanilla
hitboxes, so the reference was captured with the vanilla hitbox renderer enabled through the
test-only harness. The box silhouettes, `0.1` fill, `2.0` outline and pink Sync color match.
Kuruma draws the same boxes whenever the feature is enabled because 1.21.11 no longer exposes
`EntityRenderDispatcher.renderHitbox`. Soup skips entity types hidden in its box repository and
resolves friend colors through `FriendUtils`; Kuruma has no box repository yet and uses the
persistent `FriendService` (empty by default; `/kuruma friend add`). Multi-color theme animation is
represented by the theme primary color, and the automated same-version pixel diff is pending.
