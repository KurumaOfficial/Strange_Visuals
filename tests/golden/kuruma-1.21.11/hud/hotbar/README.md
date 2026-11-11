# Kuruma HUD — HotBar

`default.png` — `F010 HotBar` on Minecraft `1.21.11`, GUI scale `2`, `en_us`, Soup defaults
(`statusbarsmode=Default`, `showbinds=false`, `barsglow=true`, `barstext=true`,
`experiencebar=false`), in survival in the clean `WatermarkWorld` scene (`time=6000`, clear weather,
no chat/toast/debug HUD).

Scene: selected slot `0` (apple ×16), shield in the offhand, diamond armor equipped, experience
level `0`. `Armor` and `Watermark` features are disabled for this
baseline; the armor icons above the hearts and the hearts/hunger rows are vanilla `Default` mode.

Geometry: Soup's 182×22 centered bar at `y = guiHeight - 27`, panel at `x-0.5/y-0.5` size 183×23,
20×20 selection ring at `x + selectItemX + 1, y+1`, nine slots at `x + i*20 + 2` with the item at
`slot + 1`, 23×23 offhand panel, and the Inter Bold 16 experience-level string at
`y - 9.5`. `Bars` mode (health/armor/food/air/experience bars and the four Soup icons) is compared
qualitatively against `tests/golden/soup-1.21.4/hotbar-bars.png` but is not the default baseline. Its
glow softness follows Soup's physical-pixel values at GUI scale 2: `10 → 5` for the status bars and
`3 → 1.5` for the experience bar.

`item.png` — selected slot `1` after switching from slot `0`, so the Soup `drawOverlayInfo` held-item
row shows `Diamond Sword` at `guiHeight - 75`, with the 4 px horizontal / 3 px vertical padding,
70% rect fill and Soup's 10-tick fade. The vanilla selected-item-name path is suppressed while
HotBar is enabled.

`actionbar.png` — `/title @s actionbar` text rendered by the same custom row at
`guiHeight - 75 - 17`; the vanilla `renderOverlayMessage` path is suppressed.

`spectator.png` — spectator mode with HotBar enabled. Vanilla switches from
`Gui.renderItemHotbar` to `SpectatorGui.renderHotbar`; that path is suppressed too, so only the
Kuruma bar remains. Vehicle health stays on the vanilla path because vanilla keeps
`renderItemHotbar` while riding.

This is a Kuruma baseline, **not** a Soup parity diff yet: a Soup `1.21.4` golden under the same
scene is still missing. The selection animation curve is a candidate; the item and armor sprites
are vanilla and may differ between versions; the mod overlay is the panel, selection, slot layout,
experience level, optional bars and the selected-item/action-bar rows.
