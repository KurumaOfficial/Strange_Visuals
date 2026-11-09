# Kuruma World — China Hat

`default.png` — `F027 ChinaHat` on Minecraft `1.21.11`, GUI scale `2`, `en_us`, Soup defaults
(`colormode=Sync`, `colorcount=Quartet`, Soup four-color palette, `centeralpha=1.0`,
`edgealpha=0.4`, `renderonfriends=true`, `rotationspeed=-0.2`). Survival in the clean
`WatermarkWorld` scene at the spawn viewpoint (`time=6000`, clear weather, full health/hunger, empty
hotbar, no chat), first person, yaw `0`, pitch `0`.

The `F001 FakePlayer` dummy was spawned at `-36.87 80 -71.5` in front of the player, so the
screenshot shows the Soup Sync cone on a real player model: theme accent `0xFFE91E63`, apex
`y=0.3` above the head, `0.65` brim radius, 9° segments, darker underside and the 4 px brim outline.
The local player is hidden because the hat is not drawn on the first-person self. All other Kuruma
features are disabled.

Smoke checks covered the Sync and custom rainbow palettes with every color count, the center/edge
alpha sliders and the rotation speed. No pipeline, batch or entity-render errors were logged.

This is a Kuruma baseline, **not** a Soup parity diff yet: a Soup `1.21.4` golden under the same
scene is still missing. Soup draws the hat in the player feature renderer; 1.21.11 does not expose
that renderer to mods, so Kuruma draws a world-space cone with `debugQuads`/`lines`. Exact cone
proportions, gradient direction and friend behavior remain parity items.
