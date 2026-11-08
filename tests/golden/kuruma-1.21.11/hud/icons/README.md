# Kuruma HUD — Icons

`default.png` — `F021 Icons` on Minecraft `1.21.11`, GUI scale `2`, `en_us`, Soup defaults
(`showicons=true`, `coloredicons=true`, `icongradient=true`). Because the Soup module owns no HUD
element, the capture is a composite proving every consumer: Watermark at `10,10`
(`ICON`/`Client Name`/`ROLE`/`USER` + `FPS`), Potions at `210,10` (Poison, Speed 2, Regeneration 3)
and PlayerInfo at the bottom edge (`0.0 BPS`, `20.0 TPS`, coordinates). All component/header icons use
the animated client-color gradient; the Watermark client-icon art keeps its own gradient, as in Soup.

`noicons.png` — the same scene with `showicons=false`: Watermark component icons and their 10 px
width offsets disappear, PlayerInfo icons and offsets disappear, while the Potions header icon stays
visible (Soup only gates component icons). Vanilla hotbar/status rows remain visible; all other
Kuruma HUD features are disabled. Effect particles are hidden for the capture.

The shared `IconStyle` is read by Watermark, Potions, Inventory and PlayerInfo regardless of the
`icons` feature enable state, matching Soup's settings-only module. The `coloredicons=false` path
(theme-text tint on every icon) was smoke-tested in-game.

This is a Kuruma baseline, **not** a Soup parity diff yet: a Soup `1.21.4` golden under the same
scene is still missing. Exact gradient phase and per-component width deltas remain parity items.
