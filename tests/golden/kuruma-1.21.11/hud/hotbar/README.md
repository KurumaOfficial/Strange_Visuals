# Kuruma HUD — HotBar

`default.png` — `F010 HotBar` on Minecraft `1.21.11`, GUI scale `2`, `en_us`, Soup defaults
(`statusbarsmode=Default`, `showbinds=false`, `barsglow=true`, `barstext=true`,
`experiencebar=false`), in survival in the clean `WatermarkWorld` scene (`time=6000`, clear weather,
no chat/toast/debug HUD).

Scene: selected slot `0`, diamond sword / apple ×16 / torch ×64 in the first three slots, diamond
armor equipped, experience level `3`. `Armor` and `Watermark` features are disabled for this
baseline; the armor icons above the hearts and the hearts/hunger rows are vanilla `Default` mode.

Geometry: Soup's 182×22 centered bar at `y = guiHeight - 27`, panel at `x-0.5/y-0.5` size 183×23,
20×20 selection ring at `x + selectItemX + 1, y+1`, nine slots at `x + i*20 + 2` with the item at
`slot + 1`, 23×23 offhand panel, and the Inter Bold 16 experience-level string at
`y - 9.5`. `Bars` mode (health/armor/food/air/experience bars and the four Soup icons) was smoke-
tested but is not the default baseline.

This is a Kuruma baseline, **not** a Soup parity diff yet: a Soup `1.21.4` golden under the same
scene is still missing. The vanilla selected-item-name and overlay-message text are currently left
on the vanilla path instead of Soup's custom `drawOverlayInfo`; spectator and vehicle hotbar paths
are not covered; the selection animation curve is a candidate. The item and armor sprites are
vanilla and may differ between versions; the mod overlay is the panel, selection, slot layout,
experience level and optional bars.
