# Kuruma HUD — ModulesList

`default.png` — `F013 ModulesList` on Minecraft `1.21.11`, GUI scale `2`, `en_us`, Soup defaults
(`sortmode=Length`, `showbackground=true`, `lowercase=false`, `gradienttext=true`,
`sideline=true`, `gradientsideline=true`), in survival in the clean `WatermarkWorld` scene
(`time=6000`, clear weather, no chat/toast/debug HUD).

The list is anchored at Soup's default top-right position (`x = guiWidth - 105`, `y = 3`). With the
current module catalogue only `Theme` is a non-HUD module, while enabling ModulesList itself counts
as an enabled HUD module, so the default list shows `Theme` and the `HUD` label. Rows are sorted by
text width descending, use the animated pink client-color side line/text gradient and a 70% panel.

`categories.png` is the same scene with `KeyBind`, `Theme` and `ModulesList` enabled and every
other feature disabled. Soup groups HUD/World into category rows instead of listing their modules,
so the list shows `KeyBind`, `Theme` and `HUD` in that order. The row heights, padding, side line,
gradient and 12 px step match the Soup `1.21.4` reference
(`tests/golden/soup-1.21.4/moduleslist-categories.png`).

`categories_full.png` covers every feature category: `China Hat` (VISUALS), `Hit Bubbles`
(PARTICLES), `KeyBind`/`Theme` (CLIENT), `Hit Sounds` (OTHER), `Balancer` (MCTIERS), `Time` at
`6.0` (the WORLD category row) and `ModulesList` itself (the HUD category row). Rows are sorted by
text length and all eight fit at the default top-right anchor. `Time=6.0` matches the noon scene;
the other enabled modules have no first-person visual without a trigger. A fully populated
every-module list is not captured because the 12 px row step would overflow the 240 px GUI height;
the individual rows use this same renderer.

The list's right edge is `3` GUI px further right than Soup in this capture. The width comes from
the longest *non-HUD* module name (`Friends Target Render`), which Soup measures with AWT
`FontMetrics` at half-pixel precision while Kuruma uses its baked Inter atlas advances; the
accumulated difference shifts the cached width. Row contents and per-row geometry are unaffected.
`Settings Count` sorting, lowercase, no-background, no-side-line, non-gradient text and
enable/disable reset were smoke-tested. The 100 ms slide/fade, the `0.3` per-tick Y smoothing and
the exact Soup animation timing still need golden confirmation.
