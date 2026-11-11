# Kuruma HUD — CrossHair

`default.png` — `F020 CrossHair` on Minecraft `1.21.11`, GUI scale `2`, `en_us`, Soup defaults
(`style=Cross`, `width=4`, `height=1`, `attackindent=10`, `indent=0`, `dynamic=false`,
`invertcolor=false`, `colormode=Sync`, `targetcolor=#FF0000`), in survival in the clean
`WatermarkWorld` scene (`time=6000`, clear weather, no chat/toast/debug HUD).

The crosshair is a four-arm 4×1 colored cross with a 1 px black outline, centered on the GUI. The
default color is the active client color (`#E91E63`); the red target color is only blended in while
an entity is under the crosshair. `HotBar`, `Watermark` and `Armor` are disabled for this baseline,
so the vanilla hotbar/status rows remain visible.

`ring.png` is the same scene with `style=Ring`, default `ringsize=18`, `ringthickness=0.3`,
`ringroundness=0.15` and a full attack charge. The Ring uses the dedicated `kuruma:pipeline/sdf_arc`
primitive; the sweep is `attackStrength × 360°`. Soup's arc shader normalizes radius/thickness against
half the quad, so the radius fraction is `ringroundness × GUI scale` and the thickness is passed
unchanged; the shader AA is `3 / length(size)` in GUI pixels, matching Soup's 6 physical pixels at
GUI scale 2, and both band edges use Soup's one-sided ramps. Against the Soup `1.21.4` Ring capture
the resulting outer box (`417..436`) and inner/outer band runs match exactly at 2× scale.

This is a Kuruma baseline, **not** a strict Soup pixel diff yet: `tests/golden/soup-1.21.4/` now has a
qualitative Soup `1.21.4` capture of the same Ring/Blob defaults, but the automated same-version diff
is still pending. Blob uses the SDF fill/outline path and Ring uses the SDF arc attack-progress path.
Dynamic drift, custom wave colors and the `BlendFunction.INVERT` path are implemented but not part of
this baseline. The target-entity color transition and exact Soup easing curves still need golden
comparison.
