# Kuruma Other — HandsShader

`default.png` — `F029 HandsShader` on Minecraft `1.21.11`, GUI scale `2`, `en_us`. Day in the open
forest clearing (`time=6000`, clear weather), first person, vanilla HUD visible.

The feature was enabled with Soup defaults: `dualshadermode=true`, `mainshader=Glass`,
`shader1=Glow`, `shader2=Smoke`, `blendmode=Add`, `glasshidehand=true`. The first-person hand is
hidden by redirecting its colour output to a dummy target while the depth buffer keeps the hand
silhouette. The post chain copies the main colour, runs Glow and Smoke over the hand-shaped depth
mask, and blends the two additive layers back into the frame.

`HandShaderRenderer` builds the chain programmatically through the 1.21.11 `PostChain` API with
persistent colour targets. The shaders share one std140 `HandUniforms` block and use
`minecraft:globals.glsl` for time and screen size.

This is a Kuruma baseline, **not** a Soup parity diff: a Soup `1.21.4` golden under the same scene
is still missing. The default effect is intentionally the Soup dual `Glow + Smoke` / `Add` result;
the hidden-hand background-blur path is available through the Glass settings.
