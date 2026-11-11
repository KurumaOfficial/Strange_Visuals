# Kuruma World — Time

`default.png` — `F038 Time` on Minecraft `1.21.11`, GUI scale `2`, `en_us`, Soup defaults
(`time=12.0` in `[0,24]`). Survival in the clean `WatermarkWorld` scene at the spawn viewpoint
(clear weather, full health/hunger, empty hotbar, no chat). Bright, Light, Fog, AspectRatio, Gps,
ItemOverlay and all other Kuruma features are disabled.

The value is Soup's raw day-time mapping: the mixin sets `ClientLevelData.dayTime` to
`(long) hours × 1000`, so `0` is sunrise, `6` noon, `12` sunset and `18` midnight. The default
`12.0` therefore shows the late-day/sunset view in the baseline rather than clock noon.

Smoke checks covered `0` (sunrise), `6` (noon), `12` (sunset), `18` (night) and the feature off
(server time `6000`). Disabling the feature immediately restores the server-driven time.

The Soup `1.21.4` reference is `tests/golden/soup-1.21.4/time.png` at the same `time=12.0` and spawn
viewpoint. The `hours × 1000` mapping matches (both show the sunset phase), but 1.21.11's sky and
lighting render cooler/bluer than 1.21.4, so the exact sky gradient remains a version-dependent
parity item.
