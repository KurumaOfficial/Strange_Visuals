# Kuruma HUD - NoFire

`default.png` - `F023 NoFire` on Minecraft `1.21.11`, GUI scale `2`, `en_us`, Soup defaults
(`hidefire=false`, `yoffset=-0.2`, `firealpha=0.5`), in survival in the `WatermarkWorld` scene
(`time=6000`, clear weather, no chat/toast, other HUD features disabled). The player stands at
`-36.87, 80, -74.49`, yaw `0`, pitch `0`, with the floating stone target at `-37, 81, -71` and the
grass platform edge ahead. The player is burning from a temporary fire block that was removed after
ignition; fire resistance keeps the hearts full for the capture.

The NoFire overlay is the vanilla fire screen effect with Soup's alpha redirect and Y offset. At the
Soup default `yoffset=-0.2` the tint sits below the stone target and covers roughly the bottom
quarter of the frame; the stone target itself is untinted. The overlay's animated sprite alternates
between faint and stronger frames, so the golden is a frame with a clear tint and no flame particles
after the temporary fire block was removed.

The feature publishes `active/hidden/yOffset/alpha` to `FireOverlayService` each client tick.
`ScreenEffectRendererMixin` cancels `ScreenEffectRenderer.renderFire` when fire is hidden, injects
the extra Y translate after the first `PoseStack.translate`, and redirects the quad `setColor` alpha;
disabling the feature resets the volatile state and vanilla 0.9-alpha rendering returns. The
`yoffset` value is applied in the fire overlay's world-space pose, exactly like Soup's 1.21.4
`InGameOverlayRenderer.renderFireOverlay` injection, so the same `-0.2` constant is preserved.

The Soup `1.21.4` reference is `tests/golden/soup-1.21.4/nofire.png`: same scene, same default
settings, burning player, orange tint over the lower part of the frame below the stone target. This
is a qualitative reference, not an automated pixel diff yet; the two captures also differ in the
held item and platform-edge framing. The fully hidden path (`hidefire=true`) was smoke-tested
in-game.
