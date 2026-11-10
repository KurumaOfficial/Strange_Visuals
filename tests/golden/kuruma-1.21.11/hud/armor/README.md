# Kuruma HUD — Armor

`default.png` — `F006 Armor` on Minecraft `1.21.11`, GUI scale `2`, `en_us`, default Armor settings
(the feature has no settings), with four diamond armor pieces equipped in the clean `WatermarkWorld`
scene at 854×480 (no chat, tutorial toast or debug HUD).

The element is hotbar-relative and non-draggable. With the optional `HotBar` feature disabled it
composes two `41x22` slices of the vanilla `minecraft:hud/hotbar` sprite around four armor slots
(`82x22`, `20` px step), matching the Soup `Armor` default path. With `HotBar` enabled it uses the
Soup-style rounded panel instead. The element is hidden when all four armor slots are empty.

This is a Kuruma baseline, **not** a Soup parity diff yet: a Soup `1.21.4` golden under the same
scene is still missing. The armor icons themselves are vanilla item textures and may differ
between versions; the mod overlay is the four-slot strip.
