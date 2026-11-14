# Kuruma GUI screenshots

`theme1/default.png` — default GUI Theme 1 on Minecraft `1.21.11`, GUI scale `2`, `en_us`, default
Theme settings (`DARK`, `SOLO`, `soft=false`). The screen shows the `322x233` menu shell, the
category rail, the localized `Client` title, and the Fake Player/Language/Theme/KeyBind feature
cards rendered through `kuruma:pipeline/gui_solid`, `kuruma:pipeline/sdf_rect` and the batched
`kuruma:pipeline/gui_text` path. The screenshot uses the 2x pre-baked Inter atlas, snapped glyph
positions and the opt-in devtools render-smoke overlay. Each toggleable feature header now shows
the Soup-style module bind box: `N/A` when unbound, or the current key/mouse name after a bind.
The header carries the `54x16` user card: local skin face, online dot, username and
`Singleplayer`/server subtitle; clicking it opens Personal Info and the active tab accents the card.

`theme1/home.png` — Home tab on the same build, captured through the debug `menu_tab home`
command instead of pixel clicks. It shows Soup's `120` px Friends panel at `menuX + 41` and
`140` px Config Manager panel at `menuX + 171`, both with the `18` px header, `15` px input,
`14` px rows, `2` px gap, `9` px padding and `130` px minimum height. Panels rest at Soup's `0.95`
hover scale with `0.56` outline alpha and grow to `1.0` on hover; input fields use the `0.5`→`0.8`
`guiRectColor` fill with a full outline. Titles and empty states match Soup (`Friends List`,
`Config Manager`, `No friends :(`, `Add friends here!`). The active `default` profile has a circular
accent dot; the row keeps the accent border/text and the ` (Active)` suffix, and its label is
width-clipped so the suffix never runs into the dot or icons. The built-in profile name stays
lowercase because it is the real profile id, unlike Soup's `Default`.

`theme1/friends-filter.png` — Friends filter with Steve/Alex/Notch present and `st` typed. Only
`Steve` remains; the instruction changes to `Enter to add friend`. Deleting the visible row removes
Steve (not the hidden Alex/Notch), and a query with no matches renders the centered `No matches`
state.

`theme1/config-edit.png` — inline profile rename started from the edit icon. The row replaces its
label with a caret-and-scroll text field clipped by a scissor window; Enter commits, Escape cancels,
and clicking the top filter, search field or header leaves the mode. The top input keeps its
filter/create role instead of being overwritten by the profile name.

`theme1/activity.png` — Personal Info (`Stats`) tab, captured through `menu_tab personal`. The view
is frameless, like Soup: the calendar sits directly on the menu background, starting at
`menuX+33 / menuY+35` with the grid at `+15/+15`. It uses 52 weeks of `4x4` cells with a `1.15` px
step, Soup's five intensity levels on the `#181820` base, `Mon`/`Wed`/`Fri` labels, every month
label, Soup `lighter(2)` hover, the `Less`/`More` legend and the total-playtime line. Cells and
legend are submitted as two batched SDF draws; measured label/total/legend boxes match
`tests/golden/soup-1.21.4/menu-stats.png` within 1–2 px from font rasterisation, and only the
playtime data differs.

`theme1/search.png` — Search tab captured through `menu_tab search` with `query=watermark`. It
shows the focused-state accent field, the `Search` title pill and the filtered `Watermark` card.
`theme1/search-typing.png` shows the expanded field while typing `water`: typed text is Soup's
description color, the dim `mark` suffix is the regular-Inter autocomplete suggestion accepted by
`Tab` (`0x77777777`), and the title pill shifts right by Soup's `61` px instead of disappearing.
Field bounds (`174..329 / 18..51`), typed-text and suffix brightness match `menu-search-typing.png`.
`Ctrl+F` focuses and clears the field; the same index also matches setting names/descriptions and
enum/multi-select option labels. `theme1/search-empty.png` shows the local `Nothing found` /
`Try another query` state; Soup's `menu-search-empty.png` leaves the content area blank, which is a
deliberate Kuruma adaptation rather than a layout difference.

`theme1/tooltip.png` — module description tooltip while hovering the `Fake Player` card. The box
uses the Soup-style rounded panel, 300 px word wrap, a 10 px screen clamp and the below-menu fallback
used when the window leaves no room above the menu. Hovering a setting row shows its own
`setting.<feature>.<setting>.desc` instead; the layout is cached per hover target.

`theme1/string-setting.png` — expanded `Name Protect` card in the search view. The `Name` row uses
Soup's `53x12` field with the default `Protect` value, and the reset icon is absent because the
setting is still at its default. `theme1/string-edit.png` shows the same field focused after Ctrl+A:
white text on the Soup `0xFF5585E8` selection, with the caret hidden while a selection is active.
Enter or an outside click commits, Escape cancels, and input stops at `Setting.maxLength()`
(16 for this row).

All card goldens are captured with the cursor parked at GUI `5,5`, so cards sit at Soup's idle
`0.95` scale and `0.56` outline alpha. `theme1/tooltip.png` hovers the `Fake Player` card and
therefore shows Soup's `1.0` hover scale. The menu uses Soup's integer centering, which places the
`322x233` panel at `52,4` in a `427x240` viewport.

`theme1/color-picker.png` — the floating Theme 1 color window opened from the first `Client Color`
swatch. It follows the Soup `ColorWindow` geometry: `150x154` panel (33 presets), `138x50` SV
square at `+6/+18.5`, `138x3` hue ruler at `+6/+73.5`, `138x4` alpha ruler at `+6/+83.5`, HEX row
at `+90.5`, and a `13x12` swatch grid starting at `+6/+117` (8px swatches, 11 per row). The editor
supports SV/hue/alpha dragging, a focusable eight-digit ARGB hex field, preset clicks and the
alpha-percent scroll box.

Module bind capture is covered by the same header control: clicking the box enters capture,
the next key or mouse button is stored, and Escape clears it without closing the menu.
`theme1/bind.png` shows the `World` category after `Time` was bound to `G`; the Time header
renders `G` while the other cards keep `N/A`.

This is a Kuruma baseline, **not** a Soup parity diff yet: the Soup 1.21.4 golden screenshot is
still missing, and Soup's baked `hue.png` has a different, non-uniform hue ramp than the
Kuruma-generated `hue.png`. The hex field now supports drag and Shift selection, Home/End, Ctrl+A/C/X/V, selection
replacement and the Soup `0xFF5585E8` highlight. `theme1/hex-selection.png` shows a Ctrl+A
selection on the eight-digit ARGB buffer; the cursor is hidden while a selection is active.
The remaining color-window work is the Soup golden diff.
