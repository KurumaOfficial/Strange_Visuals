# Kuruma HUD — TargetHud

`default.png` — `F018 TargetHud` on Minecraft `1.21.11`, GUI scale `2`, `en_us`, Soup defaults
(`style=Default`, `displaymode=2D`, `livetime=1`, `scale=1`, `backalpha=0.5`,
`animationtype=Decelerate`, `animationmode=Both`, `animationspeed=200`, `particles=true`,
`particlecolormode=Sync`), in survival in the clean `WatermarkWorld` scene (`time=6000`, clear
weather, no chat input visible). The local player is retained as the Soup chat-target path for the
frame; the screenshot is taken immediately after closing chat, before the 1 s live-time expires.
HotBar, Watermark, Armor, CrossHair and ModulesList are disabled for this baseline.

The panel is at Soup's default `10,40` GUI position with the local player's skin face, name,
61 px health track and animated HP bar, the `20` HP string and the equipment row (the held sword).
The local player name is dynamic and will differ between captures.

This is a Kuruma baseline, **not** a Soup parity diff yet: a Soup `1.21.4` golden under the same
scene is still missing. `Round`, scale/fade, target retention and the Stars particle path were
smoke-tested. The 3D anchor projection is implemented but not golden-verified, only the Stars
particle texture is ported, and the remaining Soup particle textures are still pending. The
item-use progress arc reuses the verified `sdf_arc` pipeline; its in-game trigger was not captured
in this baseline.
