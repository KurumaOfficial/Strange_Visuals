# Kuruma Other — AspectRatio

`default.png` — `F043 AspectRatio` on Minecraft `1.21.11`, GUI scale `2`, `en_us`, Soup defaults
(`usepreset=false`, `preset=16:9`, `factor=1.0`). Survival in the clean `WatermarkWorld` scene at
the spawn viewpoint (`time=6000`, clear weather, full health/hunger, empty hotbar, no chat). Fog,
ItemOverlay and all other Kuruma features are disabled.

The `1.0` default factor produces a square level projection on the 854×480 window: compared with
the vanilla `854/480 ≈ 1.779` window aspect, the horizontal FOV is narrower while the vertical FOV
and the near/far planes stay unchanged. Soup's `16:9` preset is close to the vanilla aspect; `5:4`
and `4:3` are narrower and `21:9` is wider (smoke-tested at all four presets and at
`factor=0.5`/`1.5`).

This is a Kuruma baseline, **not** a Soup parity diff yet: a Soup `1.21.4` golden under the same
scene is still missing. Soup 1.21.4 also applied its `zoom`/`zoomX`/`zoomY` transform in
`getBasicProjectionMatrix`; 1.21.11 has no equivalent fields on the `getProjectionMatrix` path, so
that part is intentionally not reproduced and remains a parity item.
