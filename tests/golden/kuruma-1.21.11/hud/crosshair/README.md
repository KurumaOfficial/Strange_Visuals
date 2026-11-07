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
`ringroundness=0.15` and a full attack charge. The Ring now uses the dedicated `kuruma:pipeline/sdf_arc`
primitive; the sweep is `attackStrength × 360°`.

This is a Kuruma baseline, **not** a Soup parity diff yet: a Soup `1.21.4` golden under the same
scene is still missing. `Blob` and `Ring` were smoke-tested; Blob uses the SDF fill/outline path and
Ring uses the SDF arc attack-progress path. Dynamic drift, custom wave colors and the
`BlendFunction.INVERT` path are implemented but not part of this baseline. The target-entity color
transition and exact Soup easing curves still need golden comparison.
