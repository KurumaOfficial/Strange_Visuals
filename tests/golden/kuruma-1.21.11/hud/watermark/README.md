# Kuruma HUD — Watermark

`default.png` — `F019 Watermark` on Minecraft `1.21.11`, GUI scale `2`, `en_us`, Soup defaults
(`style=Mono`, `showbackground=true`, `coloredseparators=false`, `separatorgradient=false`,
`clientinfo=[]`, `systeminfo=[FPS]`), position `10,10`, in the clean `WatermarkWorld` singleplayer
scene (`time=6000`, clear weather, no chat/toast/debug HUD). The displayed `9 FPS` is the live
value of this software-rendered capture.

Default geometry is the Soup draggable path, not the disabled `DefaultWatermarkRenderer`:
a `16` px panel, `5` px padding, an `8x8` FPS icon at `x-1, y+4`, regular Inter `15` text at
`x+10, y+6.5`, and a panel width of `fontWidth(widest FPS digits) + 19`. The frame icon is tinted
with Soup's `ColorUtil.fade(8)` animation between the brighter and darker variants of
`#E91E63`. The panel is a 70% `#1C1C22` fill with a real 2 px SDF outline ring, so the sky is
visible through the interior exactly as with Soup's `round` shader.

This is a Kuruma baseline, **not** a Soup parity diff yet: a Soup `1.21.4` golden under the same
scene is still missing. The FPS value is dynamic, so a pixel diff must either run both clients at a
fixed frame rate or mask the numeric glyphs and compare geometry/colors separately. The icon is
currently rendered through vanilla `GUI_TEXTURED`; linear filtering must be validated against Soup
during the golden task.
