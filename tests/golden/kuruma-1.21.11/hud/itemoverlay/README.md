# Kuruma HUD — ItemOverlay

`default.png` — `F022 ItemOverlay` on Minecraft `1.21.11`, GUI scale `2`, `en_us`, Soup defaults
(item scale off, custom durability bar + shadow, Sync bar color, custom stack count with custom
font and `x` prefix, custom cooldown Bar, Sync color, alpha `0.5`, number hidden). Survival in the
clean `WatermarkWorld` scene (`time=6000`, clear weather, full health/hunger, no chat, no item-name
tooltip).

Visible overlays:

- `Diamond Pickaxe` with `damage=1000`: custom durability bar at x+2, y+13, 13×1 with the black
  13×2 shadow, colored with the theme accent.
- `Snowball` ×16: custom count `x16` in the 18-size Inter bold font at x+17−width, y+10.
- `Snowball` with `minecraft:use_cooldown={seconds:30}`: custom cooldown Bar, bottom-anchored
  16×16 fill with the configured `0.5` alpha over the whole slot.

`ring.png` — same scene with `cooldownStyle=Ring` and a freshly used `Goat Horn`: the SDF ring is
drawn at x−2, y−2, 20×20 with radius `0.27` and thickness `0.25`; the number is hidden (Soup
default). Other smoke checks covered item scale `1.5`, Quartet wave colors, custom count/cooldown
colors, vanilla-font count, and the cooldown number (`0.9`).

This is a Kuruma baseline, **not** a Soup parity diff yet: a Soup `1.21.4` golden under the same
scene is still missing. The exact wave phase and the cooldown-number placement relative to Soup's
custom font remain parity items.
