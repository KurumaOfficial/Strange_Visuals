# Kuruma HUD — Potions

`default.png` — `F016 Potions` on Minecraft `1.21.11`, GUI scale `2`, `en_us`, Soup defaults
(`showheader=true`, `darkenheader=true`, `romannumerals=false`, `coloredeffects=true`), in survival
in the clean `WatermarkWorld` scene (`time=6000`, clear weather, no chat input visible). The panel is
at Soup's default `210,10` GUI position.

The capture shows three active effects: `Speed 2` (600 s, amplifier 1), `Regeneration 3` (1200 s,
amplifier 2) and `Poison` (120 s, amplifier 0). The rows use vanilla `mob_effect` sprites, the
13 px Inter name/duration text, the `m:SS` duration format, Soup's beneficial `0xFF55FF55` and
harmful `0xFFFF5555` name colors, and the animated client-color `potion.png` header icon.
HotBar, Watermark, Armor, CrossHair, ModulesList and TargetHud are disabled for this baseline;
the local player name and effect durations are dynamic and will differ between captures.

This is a Kuruma baseline, **not** a Soup parity diff yet: a Soup `1.21.4` golden under the same
scene is still missing. `showheader`, `darkenheader`, `romannumerals` and `coloredeffects` were
smoke-tested in-game. Soup draws the header with top-only corners and the body with bottom-only corners; Kuruma now
encodes the corner mask in the SDF vertex stream, so the header and body meet with square seam
corners instead of two rounded seams. The duration blink curve matches Soup's 1000 ms / 8-step triangle wave but
was not captured inside this baseline.
