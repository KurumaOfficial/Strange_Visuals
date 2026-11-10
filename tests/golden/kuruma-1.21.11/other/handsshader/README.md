# Kuruma Other — HandsShader

`default.png` — `F029 HandsShader` on Minecraft `1.21.11`, GUI scale `2`, `en_us`. Day in the open
forest clearing (`time=6000`, clear weather), first person, vanilla HUD visible.

The feature was enabled with Soup defaults: `dualshadermode=true`, `mainshader=Glass`,
`shader1=Glow`, `shader2=Smoke`, `blendmode=Add`, `glasshidehand=true`. The first-person hand is
hidden by redirecting its colour output to a dummy target while the depth buffer keeps the hand
silhouette. The post chain copies the main colour, runs Glow and Smoke over the hand-shaped depth
mask, combines the two additive layers, and composites the effect alpha over the copied base colour.

`solid.png` uses `dualshadermode=false` and `mainshader=Solid` so the hand silhouette shows the
Soup pink/purple gradient. `glass.png` uses a single `Glass` shader with `glasshidehand=false`;
the hand texture stays visible under the liquid-glass effect. `glass_hidden.png` uses the same
single `Glass` shader with `glasshidehand=true` and the default `glassbackgroundblur=70`; only the
blurred scene behind the hidden hand remains inside the silhouette.

`HandShaderRenderer` builds the chain programmatically through the 1.21.11 `PostChain` API with
persistent colour targets and a final alpha composite pass. The shaders share one std140 `HandUniforms` block and use
`minecraft:globals.glsl` for time and screen size.

This is a Kuruma baseline, **not** a Soup parity diff: a Soup `1.21.4` golden under the same scene
is still missing. The default effect is intentionally the Soup dual `Glow + Smoke` / `Add` result;
the hidden-hand background-blur path is available through the Glass settings.
