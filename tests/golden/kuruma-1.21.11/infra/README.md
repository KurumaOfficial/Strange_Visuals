# Kuruma infrastructure screenshots

`gui_solid.png` — clean-client bundle smoke on Minecraft `1.21.11` with the optional
`kuruma_devtools` module. The overlay draws a `96x16` ARGB `0xCCFF00FF` rectangle at `(8, 8)`
through `kuruma:pipeline/gui_solid` on the title screen.

This is **not** a Soup parity baseline. It only proves that the first Kuruma `RenderPipeline`
compiles, warms up and draws through the modern GUI render path. Soup golden screenshots live
under `tests/golden/soup-1.21.4/` and require a controlled scene per `002__VISUAL_PARITY.md`.
