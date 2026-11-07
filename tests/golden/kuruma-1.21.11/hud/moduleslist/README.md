# Kuruma HUD — ModulesList

`default.png` — `F013 ModulesList` on Minecraft `1.21.11`, GUI scale `2`, `en_us`, Soup defaults
(`sortmode=Length`, `showbackground=true`, `lowercase=false`, `gradienttext=true`,
`sideline=true`, `gradientsideline=true`), in survival in the clean `WatermarkWorld` scene
(`time=6000`, clear weather, no chat/toast/debug HUD).

The list is anchored at Soup's default top-right position (`x = guiWidth - 105`, `y = 3`). With the
current module catalogue only `Theme` is a non-HUD module, while enabling ModulesList itself counts
as an enabled HUD module, so the default list shows `Theme` and the `HUD` label. Rows are sorted by
text width descending, use the animated pink client-color side line/text gradient and a 70% panel.

This is a Kuruma baseline, **not** a Soup parity diff yet: a Soup `1.21.4` golden under the same
scene is still missing, and Soup's full module catalogue produces more rows. `Settings Count`
sorting, lowercase, no-background, no-side-line, non-gradient text and enable/disable reset were
smoke-tested. The 100 ms slide/fade, the `0.3` per-tick Y smoothing and the exact Soup animation
timing still need golden confirmation.
