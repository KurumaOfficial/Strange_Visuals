# Kuruma Other — Hand Tweaks

`offset.png` — `F045 HandTweaks` on Minecraft `1.21.11`, GUI scale `2`, `en_us`, with the swing
replacement off and a deliberately visible main-hand transform:
`mainhandx=0.25`, `mainhandy=0.12`, `mainhandz=-0.25`, `mainhandpitch=-12`, `mainhandyaw=18`,
`mainhandroll=8`, `mainhandscale=1.35`; `enableswing=false`. Survival in the clean `WatermarkWorld`
scene at the spawn viewpoint (`time=6000`, clear weather, first person, yaw `0`, pitch `0`), holding
a diamond sword in hotbar slot 0. All other Kuruma features are disabled.

The screenshot shows the sword shifted to the right and enlarged relative to the vanilla position,
with the hotbar selection unchanged. The default Soup settings are a no-op (all offsets `0`, scale
`1`, swing disabled), so a transformed pose is required to make the feature visible in a golden.

Smoke checks covered the offset/scale path, `Smooth` and `Custom` swing presets with a live attack,
and the swing-speed slider; no mixin apply, pipeline or pose errors were logged. Unit tests cover
the 26 setting defaults/ranges/visibility, scale selection, swing override selection and duration
scaling.

This is a Kuruma baseline, **not** a Soup parity diff yet: a Soup `1.21.4` golden is still missing.
Soup hooks `HeldItemRenderer` and `getHandSwingDuration`; 1.21.11 exposes `ItemInHandRenderer`,
`InteractionHand` and the private `getCurrentSwingDuration`, so the duration is scaled from the
vanilla value instead of being rebuilt from Soup's old hard-coded `6`-tick formula.
