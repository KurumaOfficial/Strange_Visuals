# Kuruma infrastructure screenshots

`gui_solid.png` — historical INFRA-03 screenshot: a `96x16` ARGB `0xCCFF00FF` solid rectangle at
`(8, 8)` drawn through `kuruma:pipeline/gui_solid`.

`gui_pipelines.png` — current clean-client bundle smoke on Minecraft `1.21.11` with the optional
`kuruma_devtools` module. The overlay draws:

- a `96x8` ARGB `0xCC00FFFF` solid rectangle at `(8, 8)` through `kuruma:pipeline/gui_solid`;
- a `96x16` ARGB `0xCCFF00FF` SDF rounded rectangle at `(8, 22)` with radius `4` and softness `1`
  through `kuruma:pipeline/sdf_rect`.

The SDF element is submitted through the hooks-side `GuiRenderBridge`; scissor propagation uses the
`kuruma_hooks.accesswidener` access widener.

This is **not** a Soup parity baseline. It only proves that the Kuruma GUI pipelines compile, warm up
and draw through the modern GUI render path. Soup golden screenshots live under
`tests/golden/soup-1.21.4/` and require a controlled scene per `002__VISUAL_PARITY.md`.
