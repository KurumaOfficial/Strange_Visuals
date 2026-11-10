# Kuruma HUD — PlayerInfo

`default.png` — `F015 PlayerInfo` on Minecraft `1.21.11`, GUI scale `2`, `en_us`, Soup defaults
(`position=Horizontal`, `style=Split`, `showbackground=true`, `coloredseparators=false`,
`separatorgradient=false`, all three components). The screenshot uses the shared 854×480 window (427×240 logical); the third XYZ box overlaps the
left edge of the vanilla hotbar exactly as Soup's horizontal split row does.

The panel is anchored at the Soup horizontal position (`guiHeight - 24`, fixed `x=3`) and shows
`0.0 BPS`, `20.0 TPS` and `-37, 80, -75` in three split boxes with 8 px animated client-color icons,
15 px Inter text and 5 px padding. HotBar, Watermark, Armor, CrossHair, ModulesList, Potions,
Inventory, ScoreBoard and TargetHud are disabled for this baseline. BPS/XYZ follow the local player
and will differ between captures.

TPS is measured from the vanilla `ClientboundSetTimePacket` cadence (one packet per second at 20
TPS) through `ClientPacketListenerMixin` → `ServerTpsServiceImpl` → `ServerTpsService`; the display
value eases towards the estimate. BPS is `sqrt(dx² + dy² + dz²) × 20` using the player's per-tick
position delta.

This is a Kuruma baseline, **not** a Soup parity diff yet: a Soup `1.21.4` golden under the same
scene is still missing. `Horizontal` Mono (with plain and colored separators), `Vertical` Split,
`Vertical` Mono and the 250 ms chat fade were smoke-tested in-game. The icon masks are alpha-normalized
LA textures; the exact text baselines and vertical chat easing remain parity items.
