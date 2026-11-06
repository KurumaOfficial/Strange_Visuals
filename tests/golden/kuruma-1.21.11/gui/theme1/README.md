# Kuruma GUI screenshots

`theme1/default.png` — default GUI Theme 1 on Minecraft `1.21.11`, GUI scale `2`, `en_us`, default
Theme settings (`DARK`, `SOLO`, `soft=false`). The screen shows the `322x233` menu shell, the
category rail, the localized `Client` title, and the Language/Theme feature cards rendered through
`kuruma:pipeline/gui_solid`, `kuruma:pipeline/sdf_rect` and the batched `kuruma:pipeline/gui_text`
path. The screenshot uses the 2x pre-baked Inter atlas and snapped glyph positions.

This is an infrastructure/golden baseline for the GUI layer. It is **not** a Soup parity diff yet:
the color editor, search/home/user panels and the remaining Theme 1 widgets are still pending.

`theme1/color-picker.png` — the floating ARGB editor opened from the first `Client Color` swatch.
It shows the channel sliders and the live preview. The editor is intentionally implemented as four
RGBA channel sliders; the Soup HSV square is still a parity TODO.
