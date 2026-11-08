# Kuruma HUD — NoFire

`default.png` — `F023 NoFire` on Minecraft `1.21.11`, GUI scale `2`, `en_us`, Soup defaults
(`hidefire=false`, `yoffset=-0.2`, `firealpha=0.5`), in survival in the clean `WatermarkWorld` scene
(`time=6000`, clear weather, no chat input visible). The local player is burning in a fire block, so
the vanilla fire overlay is visible at 50% alpha and shifted down by the Soup offset.

The feature publishes `active/hidden/yOffset/alpha` to `FireOverlayService` each client tick.
`ScreenEffectRendererMixin` cancels `ScreenEffectRenderer.renderFire` when fire is hidden, injects
the extra Y translate after the first `PoseStack.translate`, and redirects the quad `setColor` alpha;
disabling the feature resets the volatile state and vanilla 0.9-alpha rendering returns. HotBar,
Watermark, Armor, CrossHair, ModulesList, Potions, Inventory, ScoreBoard, PlayerInfo, BossBars and
TargetHud are disabled for this baseline.

This is a Kuruma baseline, **not** a Soup parity diff yet: a Soup `1.21.4` golden under the same
scene is still missing. The fully hidden path and the `firealpha=1.0`/`yoffset=0.0` path were
smoke-tested in-game. The captured orange overlay is the vanilla fire texture; only its alpha and
vertical offset are modified.
