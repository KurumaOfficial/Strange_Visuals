# PARITY_CONSTANTS — реестр визуальных констант

> **Статус:** `ACTIVE`  
> **Назначение:** фиксировать каждую не-цветовую константу, перенесённую из Soup для 1:1.  
> **Правило:** без записи здесь константа считается нарушением R2/R3.

---

## 1. Политика

Разрешено переносить только:

- цвета;
- геометрию, без которой 1:1 физически невозможен;
- тайминги и easing;
- публичные имена и дефолты настроек.

Каждая константа должна иметь:

- источник в Soup (файл/класс/скриншот);
- причину, почему без неё нельзя 1:1;
- статус проверки.

Статусы:

- `VERIFIED` — подтверждено в Soup и golden screenshot.
- `CANDIDATE` — взято из аудита, требует проверки.
- `REJECTED` — не используется.

---

## 2. GUI Theme 1

| ID | Константа | Значение | Источник | Использование | Почему нужна | Статус |
|---|---|---|---|---|---|---|
| GUI-001 | `MENU_WIDTH` | 322 | AUDIT-RECODE | GUI Theme 1 | Ширина окна | `CANDIDATE` |
| GUI-002 | `MENU_HEIGHT` | 233 | AUDIT-RECODE | GUI Theme 1 | Высота окна | `CANDIDATE` |
| GUI-003 | `HEADER_HEIGHT` | 25 | AUDIT-RECODE | GUI Theme 1 | Drag-зона | `CANDIDATE` |
| GUI-004 | `OPEN_ANIMATION_MS` | 200 | AUDIT-RECODE | GUI Theme 1 | Анимация открытия | `CANDIDATE` |
| GUI-005 | `SLIDER_WIDTH` | 45 | AUDIT-RECODE | Slider | Ширина трека | `CANDIDATE` |
| GUI-006 | `SLIDER_THUMB` | 6 | AUDIT-RECODE | Slider | Размер бегунка | `CANDIDATE` |
| GUI-007 | `CHECKBOX_SIZE` | 8 | AUDIT-RECODE | Checkbox | Размер чекбокса | `CANDIDATE` |
| GUI-008 | `COLOR_PREVIEW` | 7 | AUDIT-RECODE | Color | Превью цвета | `CANDIDATE` |
| GUI-009 | `COLOR_WINDOW_W` | 150 | AUDIT-RECODE | ColorWindow | Ширина окна | `CANDIDATE` |
| GUI-010 | `COLOR_WINDOW_H` | 165 | AUDIT-RECODE | ColorWindow | Начальная высота при создании; фактическая высота с 33 пресетами — 154 | `CANDIDATE` |
| GUI-011 | `GROUP_WINDOW_W` | 137 | AUDIT-RECODE | GroupWindow | Ширина окна | `CANDIDATE` |
| GUI-012 | `GROUP_WINDOW_MAX_H` | 200 | AUDIT-RECODE | GroupWindow | Макс. высота | `CANDIDATE` |
| GUI-013 | `FONT_ATLAS_SCALE` | 2 | NEW | Text | Плотность pre-baked атласа | `CANDIDATE` |

`GUI-001..010` are implemented in `Theme1Screen`/`SettingRow`/`ColorPickerWindow`; they remain
`CANDIDATE` until the golden diff against Soup is available. The color window uses the Soup
`150x165` creation size and the Soup HSV layout below. `GUI-011..012` are pending the group window.

### 2.1. Color window (Theme 1, Soup `ColorWindow`)

| ID | Константа | Значение | Источник | Использование | Почему нужна | Статус |
|---|---|---|---|---|---|---|
| COLOR-001 | `COLOR_WINDOW_WIDTH` | 150 | `ColorComponent` / `ColorWindow` | Color window | Ширина окна | `CANDIDATE` |
| COLOR-002 | `COLOR_WINDOW_INITIAL_HEIGHT` | 165 | `ColorComponent` | Spawn clamp | Позиционирование до первого кадра | `CANDIDATE` |
| COLOR-003 | `COLOR_WINDOW_HEIGHT_33_PRESETS` | 154 | `ColorWindow` + `ColorPresetComponent` | Panel | `156 + yOffset - yOffset/2 - 20` при 33 пресетах | `CANDIDATE` |
| COLOR-004 | `COLOR_WINDOW_RADIUS` | 6 | `ColorWindow.drawWindow` | Panel | Скругление окна | `CANDIDATE` |
| COLOR-005 | `COLOR_HEADER_HEIGHT` | 17 | `ColorWindow.mouseClicked` | Drag zone | Зона перетаскивания | `CANDIDATE` |
| COLOR-006 | `COLOR_SV_X` | 6 | `HueComponent` | SV square | Левый отступ | `CANDIDATE` |
| COLOR-007 | `COLOR_SV_Y` | 18.5 | `HueComponent` | SV square | Верхний отступ | `CANDIDATE` |
| COLOR-008 | `COLOR_SV_WIDTH` | 138 | `HueComponent` | SV square | Ширина | `CANDIDATE` |
| COLOR-009 | `COLOR_SV_HEIGHT` | 50 | `HueComponent` | SV square | Высота | `CANDIDATE` |
| COLOR-010 | `COLOR_SV_RADIUS` | 2 | `HueComponent` | SV square | Скругление | `CANDIDATE` |
| COLOR-011 | `COLOR_HUE_Y` | 73.5 | `SaturationComponent` | Hue ruler | Позиция полосы | `CANDIDATE` |
| COLOR-012 | `COLOR_HUE_HEIGHT` | 3 | `SaturationComponent` | Hue ruler | Видимая высота изображения | `CANDIDATE` |
| COLOR-013 | `COLOR_ALPHA_Y` | 83.5 | `AlphaComponent` | Alpha ruler | Позиция полосы | `CANDIDATE` |
| COLOR-014 | `COLOR_ALPHA_HEIGHT` | 4 | `AlphaComponent` | Alpha ruler | Высота полосы | `CANDIDATE` |
| COLOR-015 | `COLOR_STRIP_WIDTH` | 138 | `SaturationComponent` / `AlphaComponent` | Rulers | Ширина полос | `CANDIDATE` |
| COLOR-016 | `COLOR_HEX_ROW_Y` | 90.5 | `ColorEditorComponent` | HEX row | Позиция ряда | `CANDIDATE` |
| COLOR-017 | `COLOR_HEX_BOX_HEIGHT` | 14 | `ColorEditorComponent` | HEX row | Высота боксов | `CANDIDATE` |
| COLOR-018 | `COLOR_HEX_LABEL_WIDTH` | 31 | `ColorEditorComponent` | HEX label | Ширина лейбла | `CANDIDATE` |
| COLOR-019 | `COLOR_HEX_FIELD_X` | 40 | `ColorEditorComponent` | HEX field | Левый отступ поля | `CANDIDATE` |
| COLOR-020 | `COLOR_HEX_FIELD_WIDTH` | 80 | `ColorEditorComponent` | HEX field | Ширина поля | `CANDIDATE` |
| COLOR-021 | `COLOR_ALPHA_BOX_X` | 122 | `ColorEditorComponent` | Alpha percent | Левый отступ | `CANDIDATE` |
| COLOR-022 | `COLOR_ALPHA_BOX_WIDTH` | 22 | `ColorEditorComponent` | Alpha percent | Ширина бокса | `CANDIDATE` |
| COLOR-023 | `COLOR_SWATCH_LABEL_Y` | 112 | `ColorPresetComponent` | Swatch label | Позиция подписи | `CANDIDATE` |
| COLOR-024 | `COLOR_SWATCHES_Y` | 117 | `ColorPresetComponent` | Swatches | Начало сетки | `CANDIDATE` |
| COLOR-025 | `COLOR_SWATCH_SIZE` | 8 | `ColorPresetButton` | Swatches | Размер образца | `CANDIDATE` |
| COLOR-026 | `COLOR_SWATCH_STEP` | 13 | `ColorPresetComponent` | Swatches | Шаг по X | `CANDIDATE` |
| COLOR-027 | `COLOR_SWATCH_COLUMNS` | 11 | `ColorPresetComponent` | Swatches | Образцов в ряд | `CANDIDATE` |
| COLOR-028 | `COLOR_SWATCH_ROW_STEP` | 12 | `ColorPresetComponent` | Swatches | Шаг по Y | `CANDIDATE` |
| COLOR-029 | `COLOR_WINDOW_FONT_SIZE` | 13 | `ColorEditorComponent` | HEX/alpha | Размер шрифта Soup | `CANDIDATE` |
| COLOR-030 | `COLOR_WINDOW_SWATCH_FONT_SIZE` | 11 | `ColorPresetComponent` | Swatch label | Размер шрифта Soup | `CANDIDATE` |
| COLOR-031 | `COLOR_SELECTION` | `0xFF5585E8` | Soup `TextComponent` | HEX field | Selection highlight | `CANDIDATE` |
| COLOR-032 | `COLOR_SELECTION_GEOMETRY` | `y+94`, height `8`, radius `1` | Soup `TextComponent` | HEX field | Selection rectangle | `CANDIDATE` |
| COLOR-033 | `SDF_CORNER_MASK` | `1=TL`, `2=TR`, `4=BL`, `8=BR`, `15=all` | Kuruma `SdfCorners` | SDF rects | Split panels | `CANDIDATE` |
| COLOR-034 | `SDF_CORNER_ENCODING` | negative `UV2.x` = `(radius << 4) | mask`; positive = uniform radius | Kuruma `SdfCorners` | SDF rects | Vertex packing | `CANDIDATE` |
| COLOR-035 | `SDF_SPLIT_RADIUS_MAX` | `15` px for split masks; uniform radius keeps the full range | Kuruma `SdfCorners` | SDF rects | Packing limit | `CANDIDATE` |
| COLOR-036 | `SDF_THICKNESS_UNIT` | Soup `thickness`/`softness` are physical pixels; Kuruma converts to GUI pixels (x0.5) | Soup `core/round.fsh` | HUD panels | Border thickness parity | `CANDIDATE` |
| COLOR-037 | `TEXT_BASELINE_OFFSET` | -3 GUI px before glyph scaling | Soup `FontRenderer.drawGlyphs` (`translate(x, y - 3F)`) | All text | Ink-row parity | `CANDIDATE` |

The 33 default swatch colors are the Soup `ColorSetting.DEFAULT_PRESETS` set and live in
`ColorPresets.DEFAULT`; they are colors, so they are registered here only by reference. The
hue/alpha strips are Kuruma-generated 2x textures (`tools/ColorStripGenerator.java`), not Soup
asset copies; a pixel diff against Soup's baked `hue.png` is still pending.

### 2.2. GUI render-state bounds

Every Kuruma GUI render state caches its `ScreenRectangle` at construction. Vanilla
`ScreenRectangle.transformMaxBounds(Matrix3x2fc)` allocates a temporary rectangle and four
`Vector2f` objects per call, and `GuiRenderState` calls `bounds()` repeatedly while it inserts each
element. With all 49 features enabled, the repeated HUD bound computation dominated the render
thread. `GuiBounds` reproduces the exact vanilla sequence (snap the source edges to whole pixels,
transform the four corners, then floor/ceil the transformed maximum) without the temporary objects,
and `GuiBoundsTest` compares it against vanilla for identity, rotated+scaled and integer poses.

A 63 s all-features JFR profile (`WatermarkWorld`, GUI scale 2, target/particles/jump/totem
activity) before the change attributed 549/4248 render-thread samples (12.9%) to
`ScreenRectangle.<init>`, 225 (5.3%) to `transformMaxBounds`, 123 (2.9%) to `KurumaFont.width` and
76 (1.8%) to `KurumaFont.height` - 973 samples, 22.9% of the render thread. After caching all four
methods are absent from the top 30, and `GuiRenderState.hasIntersection` fell from 374 to 274
samples. Allocation sampling dropped `ScreenRectangle` from 7.57% and `ScreenPosition` from 7.37%
of allocated objects to below the top-25 cutoff.

Whole-scene verification uses the `gui_bounds` debug switch on an uncapped 260 FPS client (same
49-feature scene, six interleaved 40 s phases, 24k samples per mode). Cached bounds measured
`5.0910 ms` mean / `4.654 ms` median / `196.4 FPS`; forced recomputation measured `5.2031 ms` /
`4.760 ms` / `192.2 FPS`. All three cached phases beat the following recompute phase (`-0.039`,
`-0.213`, `-0.083 ms`), so the ~2.2% gain is consistent and not a warm-up artifact. The earlier
120 FPS-capped run could not show CPU headroom because the frame limiter pinned frame time; uncapped
measurement is now the standard for HUD optimizations. The all-features screenshot renders every
HUD layer unchanged, and `GuiBoundsTest` proves the cached rectangle is identical to the previously
recomputed one.

Text-only batching of the ModulesList runs was also A/B tested on the same scene with an
experimental `gui_batch` switch (six interleaved uncapped 40 s phases). The aggregate medians were
`5.269 ms` for the batch and `4.951 ms` for individual states, but one batch phase was an outlier
and the remaining pairs stayed within `0.1 ms`; there was no consistent gain. The experiment was
reverted instead of keeping unmeasured complexity. The remaining `hasIntersection` cost is driven
by the panel/outline/side-line states, not by text state count.

Offscreen ModulesList row culling was A/B tested on the same list with a `moduleslist_cull` switch.
Visible rows were unchanged, but the cull-minus-nocull deltas in the two comparable phase pairs
were `-0.074 ms` and `+0.143 ms`, so there was no consistent direction; the culling branch was
reverted as well. The GUI render tree already discards offscreen work cheaply enough to keep the
visible panel/outline states as the only measured cost.

A per-row GUI stratum experiment (`hud_strata`) targeted the `hasIntersection` scan directly. The
bridge received a `nextStratum` call before each ModulesList row, which resets the vanilla scan
list while keeping strict submission order (a valid paint order). Pixel parity was verified on a
spectator view over a static stone platform with the module gradients disabled: the 1262×673
capture showed a zero-pixel difference in the module-list crop between strata and no strata. Two
uncapped ABBA A/Bs nevertheless rejected the change: the 29-row HUD scene measured `1.6340` versus
`1.5690 ms` mean (strata ~4% slower, three of four pairs), and the 49-feature scene measured
`4.3660` versus `4.3890 ms` (two of four pairs, +0.5% aggregate, inside noise). A 20 s JFR per mode
found `hasIntersection` at only `7` and `15` samples of about `1660`, because vanilla's `up()`
nesting already keeps each node's scan list short in these scenes; the extra stratum nodes and draw
groups cost more than the scan they remove. The experiment was reverted.

A GUI pose fast path (`gui_raw_pose`) tried to bypass `VertexConsumer.addVertexWith2DPose` for
scale+translation poses by computing `m00 * x + m20, m11 * y + m21` directly for solid, SDF,
outline, arc and font vertices. The arithmetic is bit-identical to JOML for axis-aligned poses, and
the unit test plus a static stone-platform capture confirmed a zero-pixel difference in the module
list crop. The uncapped A/B still rejected it: eight 30 s phases measured `2.6322` versus `2.6747 ms`
(raw 1.6% ahead but only two of four pairs), and a longer run's valid phases had equal medians
(`2.2510` versus `2.2480 ms`, three of four pairs slightly worse). JFR never showed
`Matrix3x2f.transformPosition` or the temporary `Vector2f` among the hot methods or allocation sites,
so C2 already inlines and scalar-replaces the vanilla call; the branch only adds work. The change was
reverted.

Merged fill/outline panel pipeline (`2026-11-12`). Every HUD panel submitted a fill state with
`SDF_RECT` and immediately an outline state with `SDF_OUTLINE`. The two pipelines were identical
except for the fragment shader, so each panel forced a pipeline switch and two draw passes. The
unified `SDF_PANEL` pipeline encodes the mode in the sign of the packed thickness in `UV2.y`
(positive = fill softness, negative = ring thickness); the shader branches to the exact original
fill or ring math. Fill and outline states now share a pipeline, keep their original vertex order,
and merge into one GUI draw. Pixel parity was captured in one session with the `sdf_panel` switch:
after the scene settled, merged and legacy captures of the 1262×673 static module-list scene were
pixel-identical (0 differing pixels); the first merged capture differed by ±1 in 26.5k pixels while
the theme fade was still settling, and the repeat capture was exact. The uncapped ABBA A/B
(8 × 30 s, all 49 features) measured `3.6410 ms` / `274.7 FPS` merged versus `3.7683 ms` /
`265.4 FPS` legacy; all four pairs favored merged, aggregate `3.4%` less frame time. A 20 s
allocation recording per mode attributes `29.7 MB` to `GlRenderPass.<init>` merged versus `36.4 MB`
legacy (-18.4%), with the per-pass `HashMap` node and key-iterator allocations dropping
proportionally.

ModulesList panel batching (`2026-11-12`) builds on the merged pipeline. Each row panel used to be
its own render state; the 49-row list therefore submitted 49 extra panel states and 49 extra draw
groups. `SdfPanelBatchRenderState` appends every row's fill and ring quads in row order into one
multi-quad state, computes their union bounds once, and submits it before the row lines and text.
The vertex sequence inside the batch is exactly the original fill/ring order, and lines are
x-disjoint from panels, so the whole 1262×673 frame is pixel-identical with the `panel_batch`
switch on and off (0 differing pixels on frozen time; the earlier ±1 drift was the daylight cycle,
not the batch). The uncapped ABBA A/B (8 × 30 s, all 49 features) measured `4.1009 ms` / `243.9 FPS`
batched versus `4.7909 ms` / `208.7 FPS` individual; all four pairs favored the batch, and the three
clean pairs were 6.4–9.5% faster. The final individual phase was a thermal outlier, so the aggregate
`14.4%` is an upper bound; the conservative clean-pair gain is about `8%`.

Batching the ModulesList row text (`text_batch`) fared better. `GuiTextBatchRenderState` appends
every row string of one font into one state and keeps the per-string glyph order; the whole
1262×673 frozen-time frame is pixel-identical with `text_batch` on and off (0 differing pixels).
Two uncapped ABBA runs: the first measured `4.4623` versus `4.5078 ms` (two of four pairs, +1.0%
aggregate), the second measured `4.0085` versus `4.0978 ms` with all four pairs positive (+2.2%
aggregate). Combined, six of eight pairs favor the batch and the aggregate gain is about `1.6%`.
The batch is kept; the smaller gain than the panel batch reflects that text states were already
cheap per draw, so only the state bookkeeping disappears. It also makes the row lines consecutive
in submission order, so the GUI renderer merges them into one draw without a dedicated solid batch.

Batching those side lines explicitly (`line_batch`, one multi-quad solid state instead of 39
individual `GUI_SOLID` states) was tested and rejected as redundant. The frozen-time capture was
pixel-identical, but two uncapped ABBA runs disagreed: the first measured `4.3222` versus
`4.3047 ms` aggregate with only the three post-warm-up pairs slightly positive (`+0.3–1.8%`), and
the second measured `4.7882` versus `4.6669 ms` with one of four pairs positive (-2.6% aggregate).
The 39 tiny line draws are too cheap relative to scene noise, so the extra state was reverted
instead of keeping an unmeasured branch. The same separate solid-state batch was retested on the
dedicated client at ~930 FPS with the focus loop held for the whole run: `1.0926` versus
`1.0744 ms` (2/4 pairs, -1.7% aggregate). The rejection holds even when native per-frame cost is
much smaller: the GUI renderer already merges the 39 consecutive states into one mesh and draw, so
the union-bounds state adds work without removing a draw.

A later side-line variant (`solid_batch`) kept the one-state idea but tracked the source rectangles'
union in GUI space and transformed that union once at build time, removing the per-quad bounds work
that made the first solid batch redundant. Pixel parity was exact: populated ModulesList, two
on/off pairs plus on/on and off/off repeat captures all matched with 0 differing pixels. Two dedicated ABBA runs
(8×30 s, ~620 FPS, focus loop held) nevertheless rejected it. Run 1: median `1.4960` vs
`1.5140 ms`, mean neutral (`1.6184` vs `1.6173`) and p95 worse (`2.6650` vs `2.5800`). Run 2:
mean `1.5547` vs `1.5131 ms`, median `1.4620` vs `1.4230` and p95 `2.4480` vs `2.3750 ms`, i.e.
2.7% slower in the aggregate. The O(1) union did not overcome the extra union state; the vanilla
GUI renderer already merges the 39 consecutive `GUI_SOLID` states into one mesh and draw. The
variant was reverted; the separate per-line states remain the faster path.

A second variant folded the lines into the existing panel batch instead of adding a state: a packed
mode `0` in `UV2.y` selected a hard-edged solid branch in `sdf_panel.fsh`, whose output matches
`gui_solid` exactly, so no new pipeline or draw was needed. The settled frozen-time frame was
pixel-identical (0 differing pixels; the first capture still had the 1-LSB theme-fade drift). The
uncapped ABBA result was again mixed: `3.6055` versus `3.4985 ms` in the first run (2/4 pairs, -3.1%
aggregate) and `3.4234` versus `3.4546 ms` in the second (2/4 pairs, +0.9% aggregate). The likely
cause is visible in the vertex path: the SDF format is 32 bytes per vertex with UV0/UV1/UV2 writes,
while `gui_solid` is 16 bytes with color only, so 39 lines pay more per vertex than they save in
state bookkeeping. The solid branch and `line_batch` switch were reverted; the existing separate
`GUI_SOLID` states remain the faster path.

A direct ghost mesh writer (`ghost_mesh`) was tested against the generic
`VertexConsumer` path. `RawQuadMesh` reserved one contiguous `ByteBufferBuilder` block, stored
`POSITION_TEX_COLOR` vertices at the known offsets and called `RenderType.draw(MeshData)` directly,
bypassing `BufferBuilder`'s per-element dispatch while keeping the same pipeline, texture, draw
state and vertex order. A unit test proved byte-identical vertices (four 24-byte records, including
the Position/UV0/Color order) against `BufferBuilder` for both identity and rotated billboards. The
uncapped ABBA runs nevertheless rejected it: `3.4021` versus `3.3062 ms` (2/4 pairs, -3.1%
aggregate) and `3.7838` versus `3.4251 ms` (3/4 clean pairs slower, -10.5% aggregate). The generic
path is already C2-optimized and writes the color as one RGBA word, while the first raw writer used
four byte stores; the direct writer was reverted rather than micro-tuned against a consistently
negative result.

A HUD-wide state collector (`hud_merge`) was tested last. It grouped all Kuruma HUD states by
pipeline, texture and scissor and moved a state before a compatible group only when its bounds were
disjoint from every state it passed, so intersecting states kept their submission order. Unit tests
covered the disjoint move, the intersecting no-move and the different-scissor case; the settled
static frame was pixel-identical with the switch on and off (0 differing pixels, including the
module-list crop). On the dedicated client at ~500 FPS the ABBA result was still negative in the
clean pairs: `2.0129` versus `1.9167`, `1.9319` versus `1.8893` and `1.9253` versus `1.8927 ms`
(three of four pairs, -1.7 to -5.0%); the aggregate `1.9649` versus `2.0462 ms` was only positive
because the last direct phase was a 2.62 ms outlier. The vanilla GUI renderer already merges
consecutive states, and the per-state bounds checks plus group bookkeeping cost more than the
remaining draw reduction. The collector and `hud_merge` switch were reverted.

A lighter variant deferred only `GUI_TEXT` states (`hud_text_merge`): a queued string was flushed
before any later non-text state whose bounds it intersected, so intersecting pairs kept their order
while disjoint strings could merge at the end. Unit tests covered the disjoint move, the
intersecting flush and multi-string order; the settled static frame was pixel-identical (0
differing pixels). The dedicated ABBA was still negative in all four pairs: `2.0385` versus
`1.9652`, `1.9657` versus `1.9349`, `1.9224` versus `1.8746` and `2.0378` versus `1.9815 ms`
(aggregate `1.9898` versus `1.9382 ms`, -2.7%). Deferring the strings broke the existing local
panel/text adjacency, and strings from different font atlases still could not merge, so the switch
was reverted.

The last line variant collapsed a fully settled, opaque, identically colored side line into one
union quad in the SDF panel batch (`line_union`, packed mode `0`). It removed 39 solid states, 152
vertices and the separate line draw, and the settled static frame was pixel-identical (0 differing
pixels), with a unit test for the solid packing. Two dedicated ABBA runs nevertheless disagreed:
the first measured `1.6330` versus `1.7109 ms` (2/4 pairs; medians `1.375` versus `1.426`), the
second `1.7543` versus `1.6950 ms` (union faster in two pairs with one 2.17 ms outlier; medians
`1.437` versus `1.417`). No consistent direction, so the union fast path was reverted; the side
line is simply too small relative to scene drift to measure reliably.

The end-to-end HUD cost was measured again with the `hide_gui` switch on the same all-features
scene after all three accepted changes: GUI visible `4.2629 ms` / 234.6 FPS versus hidden
`3.3987 ms` / 294.2 FPS, so the HUD now costs `0.864 ms` per frame. Before the panel work the same
comparison measured `4.3194` versus `3.0190 ms`, a `1.300 ms` HUD cost; the draw reduction removed
about `0.436 ms` (34%) of the HUD while every captured frame stayed pixel-identical.

#### Performance ceiling (2026-11-12)

Two measurements show where the remaining headroom is. First, the all-features scene was timed at
four window sizes on the same machine: `3.6484 ms` at 1280×720, `3.5940` at 800×450, `3.6141` at
480×270 and `3.6145` at 320×180 (two 20 s blocks each). Frame time is flat from 0.92 to 0.06
megapixels, so the scene is CPU-bound and GPU-side format or shader work cannot raise it.

Second, a 30 s `jdk.ExecutionSample` recording was split by sampled thread. The integrated server
thread took `1024` of `1626` samples (63%) and the render thread `570` (35%). On the render thread
the top self methods were `ByteBufferBuilder.ensureCapacity` 2.77% (the per-vertex reserve call, not
buffer growth), `BlockCollisions.computeNext` 1.72%, `ClientChunkCache.isValidChunk` 1.23%,
`TargetRenderRenderer.renderGhosts` 1.11%, `ParticleRenderer.render` 0.55% and
`GuiRenderState.hasIntersection` 0.43%. Every other Kuruma method was below the 0.4% cutoff. In
singleplayer, two thirds of the process CPU is vanilla integrated-server ticking, and Kuruma's own
render methods are a few percent of the render thread; a client-only benchmark against a remote
server removes the 63% share. That follow-up was run next.

A vanilla 1.21.11 server ran in a separate JVM (offline mode, superflat world, view-distance 16)
and the same dev client connected to `127.0.0.1` with the same options and the same 49-feature
scene. The client frame dropped to `1.5857 ms` / 630.6 FPS with the HUD visible and `1.2942 ms` /
772.7 FPS with `hide_gui`, so the HUD costs `0.2915 ms` (18% of the visible frame) when the server
is remote. The resolution sweep stayed flat on the dedicated client too: `1.5548 ms` at 1280×720,
`1.6986` at 640×360, `1.6631` at 320×180 and `1.6968` at 1280×720 again. Resolution does not move
the frame time, so the client is not GPU-fill-bound.

A 30 s JFR on the dedicated client collected only `96` render-thread execution samples, about 3%
duty over 30 s at 630 FPS. The top Java frames were `BufferBuilder.endLastVertex` 17 (12 of them
from `KurumaFont` glyph quads), `ByteBufferBuilder.reserve` 8 (all from `ModelPart.compile`),
`KurumaFont.width` 3, GUI tree navigation and `ScreenRectangle` 4, and
`GuiRenderer.addElementToMesh` 2. Render-thread snapshots during the same run were inside native
`glDeleteSync` from `MappableRingBuffer.rotate`, `glBindVertexBuffer` from
`ChunkSectionsToRender.renderGroup`, and `glBindBufferRange` from the chunk-section uniform upload.
The remaining 1.3–1.6 ms is native GL submission, GUI ring rotation and vanilla terrain draws, not
Kuruma Java.

A feature ablation on the dedicated client put ambient particles, target render, hitboxes, end
crystals, trails and the other world features inside ±0.06 ms of the baseline in the early focused
phases; the later `fakeplayer` phases were discarded because the focus keepalive expired and the
client fell to the 30 FPS AFK cap. The HUD is the only remaining block large enough to see, and its
accepted reductions are already in: batching the panel and text states took the singleplayer HUD
from `1.300` to `0.864 ms`; on the dedicated client it is `0.2915 ms`.

Focused HUD ablation after the allocation pass (`2026-11-13`): all 49 features on, no target and no
world entities, `1262x673`, eight balanced 15 s phases. HUD visible `0.6069 ms` / `1648 FPS`, hidden
`0.5345 ms` / `1871 FPS`, so the HUD costs `0.0723 ms` in that lighter scene. This is a scene-specific
measurement, not a replacement for the `0.2915 ms` dedicated baseline; the allocation-only changes
are visually neutral and no FPS improvement is claimed. Reducing it further would
require replacing the GUI mesh with an offscreen texture (native draw reduction) or changing
vanilla terrain submission, both of which carry a real pixel-parity risk and are outside the safe
scope of this pass.

A final all-features ablation measured the complete Kuruma cost on the dedicated client: all 49
features on `1.4705 ms` / 680 FPS versus all off `0.9604 ms` / 1041 FPS, a `0.510 ms` difference
(35% of the all-on frame). The HUD is `0.2915 ms` of that; the remaining ~`0.22 ms` is spread over
the world features, which is why the one-by-one ablation could not resolve any single one above
noise. The `0.510 ms` is native draw/state work and HUD mesh submission, not Java: at 630 FPS the
render thread spent about 3% of wall time in Java. The concentrated target is therefore the HUD
mesh, and the only safe next step is a native draw reduction (offscreen HUD texture or a vanilla
renderer change) behind a pixel-parity harness.

Conclusion: with a remote server the client runs at ~630–680 FPS and the remaining time is native,
not Java. No additional feature-side loop or vertex micro-optimization can move it; the next
meaningful optimization would have to reduce native draw calls in vanilla's GUI/terrain path, and
should be prototyped behind a pixel-parity harness before touching production.

#### Post-refactor hot-path audit (2026-11-12)

`all-profile.ps1` recorded 30 s of `jdk.ExecutionSample#period=1ms` and
`jdk.ObjectAllocationSample#throttle=1000/s` on the dedicated client after `a4767f9`, with all 49
features enabled and the stress loop (target hits, jumps, totem, item-use) running. The render
thread produced 1,676 execution samples, about 5.6% duty over the window; the setup snapshot was
`1.3036 ms` / 767 FPS, while the interaction + JFR window averaged `2.3677 ms` / 422 FPS, so the
window is a stress profile, not a new ceiling. Top self methods were
`Unsafe.copyMemory` 23.1%, `GuiRenderState.hasIntersection` 12.5%, `BufferBuilder.setColor` 3.0%,
`TargetRenderRenderer.renderGhosts` 2.9% and `KurumaFont.width` 1.9%; `ParticleRenderer.renderNetwork`
was 0.66%. Every other Kuruma method was below 1%.

Allocation sampling estimated `9.77 GB` in the window. The largest sites are vanilla:
`Vec3.atCenterOf` from `ClientLevel.doAnimateTick` / `EnvironmentAttributeReader` is 70.6%, and
`HashMap` nodes from `GlRenderPass.setPipeline`/`setUniform` are 6.4%. The largest Kuruma site is
`GuiSolidRenderState` at 1.0% (plus its `ScreenRectangle`/`ScreenPosition` bounds at 0.7%); no other
Kuruma allocation exceeds 1%. A steady `jstat -gc` run measured about `7 MB/s` of Eden growth with
zero full GCs, so the `Vec3` weight is a sampling burst in vanilla tick code, not a leak. The only
repeated Kuruma CPU site, the ModulesList row-width re-measurement, was 28 of the 32 `KurumaFont.width`
samples. `GuiTextBatchRenderState.Builder.add(..., width)` now accepts the width already cached in
`ModulesListRowState`, so those 28 scans per frame disappear while the bounds arithmetic stays
identical. This is a CPU-only cleanup: it is below frame-time noise and is not presented as an FPS
gain. A runtime capture after `bd93d6f` reproduced the same static ModulesList frame; the list
region differed only by the existing ≤8 LSB theme/fade drift and had no difference above 8/255,
so the cached width is visually neutral. The pre-sized batches added in `826d48a` were likewise
checked against the previous capture: the complete `1262×673` static frame had zero differing
pixels, so the capacity change is visually neutral. The audit therefore confirms the ceiling: after
the panel/text batches and the merged SDF pipeline, the remaining time is native submission, not
Kuruma Java or allocation pressure.

JFR follow-up (`2026-11-13`): the all-on HUD still showed `java.util.Formatter` allocations under
`TargetHudRenderer.healthString` (`26 MB` sampled in 30 s), from `String.format("%.1f", health)` on
every frame. The formatted string is now cached by the exact float health and recomputed only when
the value changes; a 10 s targethud JFR recorded 0 `healthString` samples, and the TargetHud panel
crop stayed pixel-identical to `current-hud/targethud.png` (0 differing pixels). The remaining
`Formatter` samples were devtools-only `DebugFrameLogger`, not production HUD. This is an allocation
reduction, not an FPS claim; the panel is unchanged.

GUI pose copy (`2026-11-13`): JFR also showed 34 `Matrix3x2f` samples / `68 MB` in 30 s, all from
`KurumaRender.text` copying `graphics.pose()` per state. `copyPose` now reuses the previous matrix
while all six components are unchanged; a changed pose allocates a fresh matrix instead of mutating
the cache, so already-submitted states keep their transform. The all-on JFR dropped to 4 samples /
`8 MB` in 10 s with 0 samples in the text path. ModulesList, hotbar, armor, bossbars and crosshair
frames and the TargetHud panel crop stayed at 0 differing pixels; the scoreboard/tablist differences
are the fixed `KurumaDev` username versus the old random-name baseline. No FPS claim.

Font cache (`2026-11-13`): `KurumaFonts.get` allocated a `FontKey` record on every lookup (`14 MB`
sampled in 30 s) even when the font was cached. The cache is now an `EnumMap` from family to a size
map, so cached lookups in the sizes used by the HUD allocate nothing. A 10 s targethud JFR recorded
0 `FontKey` samples, and the TargetHud panel crop stayed at 0 differing pixels. No FPS claim.

Crosshair solid batch (`2026-11-13`): the default `CROSS` style submitted four outline and four
inner `GUI_SOLID` states per frame; invert mode submitted four `GUI_INVERT` states. Both passes now
append to one `GuiSolidBatchRenderState` (`8 → 1` and `4 → 1`), preserving the per-quad vertex order
`(x0,y0), (x0,y1), (x1,y1), (x1,y0)`, colors, pose and scissor. The batch bounds are the raw union
rectangle; because `floor`/`ceil` are monotonic, that equals the union of the per-state bounds, so
culling behaves identically. Pixel parity used the static stone scene with the fixed `KurumaDev`
user and a fixed custom crosshair color: the full `1262×673` CROSS frame was byte-identical across
two batch-on, two batch-off and repeat captures (0 differing pixels), and the crosshair crop was
0 px in invert mode as well; full-frame invert diffs came only from unrelated entities/chat.
Two 30 s JFR pairs at `jdk.ObjectAllocationSample#throttle=4000/s` measured `90/82 MB` sampled
Kuruma allocation batched versus `118/146 MB` individual. In the individual runs
`GuiSolidRenderState` (`24 MB` each), `ScreenRectangle` (`6–10 MB`) and
`GuiRenderState$Node` (`10–16 MB`) were present; all three disappeared from the batched samples.
The 10×20 s alternating frame-time A/B at ~1250 FPS had one batched phase polluted by an external
`0.99 ms` outlier; excluding it, batched `0.7966 ms` versus individual `0.8011 ms` (0.6%, below
noise). The batch is kept for the allocation/state-count reduction, not as an FPS claim; vanilla
already merges consecutive same-pipeline states into one draw, so no native draw call is removed.

GUI vertex transform (`2026-11-13`): every GUI state used `VertexConsumer.addVertexWith2DPose`,
whose default method creates a temporary `Vector2f`, transforms it and reads it back before calling
`addVertex`. `GuiVertex.add` performs the same JOML arithmetic - `m00*x + m10*y + m20` and
`m01*x + m11*y + m21` in the same evaluation order - and submits directly. All solid, SDF, text and
GPS vertex paths now use it. `GuiVertexTest` compares the resulting float bits against
`Matrix3x2f.transformPosition` for identity, translation, scale and rotation poses, so the transform
is exact. A single-session toggle A/B on the all-on, no-target scene (8×20 s alternating, focus held)
measured `0.6139 ms` / `1629 FPS` direct versus `0.6222 ms` / `1607 FPS` vanilla; all four pairs
favored the direct path, a `1.33%` frame-time reduction. JFR showed no `Vector2f` samples in either
steady-state arm, so the gain is the removed temporary-vector path and call overhead, not an
allocation reduction claim. Static HUD goldens (armor, bossbars, crosshair, hotbar, itemoverlay,
moduleslist, moduleslist-populated, scoreboard, tablist) stayed at 0 differing pixels; the remaining
suite scenes are time-dependent (fire, notifications, 3D trinket, item/potion animations) and
direct-versus-vanilla captures had an identical alpha channel. No visual change.

Text atlas setup and height (`2026-11-13`): `KurumaRender.text`/`textBatch` created a new
`TextureSetup.singleTexture(...)` for every text state, although the atlas view and sampler are
immutable per `KurumaFont`. The setup is now created once at atlas upload and reused; the remaining
`TextureSetup` samples come from vanilla `graphics.blit` icons such as the player head.
`KurumaFont.height` also counted newlines with a per-character loop; it now uses the intrinsified
`String.indexOf('\n')` scan, with the same line count. A 25 s all-on no-target JFR measured
`TextureSetup` at `4 MB` / 2 samples, both vanilla blits, versus `16 MB` / 8 samples in the earlier
30 s profile that still included text states; `KurumaFont.height` disappeared from the self-time
list. The moduleslist frame stayed byte-identical (0 differing pixels, 0 alpha differences). This is
an allocation/CPU cleanup, not an FPS claim.

Rejected micro-optimizations (`2026-11-13`): after the accepted GUI changes, three further ideas were
implemented far enough to measure and then reverted. A direct-mapped geometry-bounds cache (reuse
`ScreenRectangle`/`ScreenPosition` for identical pose and edges) added a ten-int key hash per state;
the paired all-on A/B measured `1.1437` versus `1.1418 ms`, i.e. `0.17%` slower, so the hash cost was
not paid back. Scoreboard text batching was not implemented because the whole Scoreboard module with
15 rows measured `1720.7` versus `1727.0 FPS` on/off (inside the `±0.4%` scene noise), leaving no
budget to recover. A conservative TargetRender frustum cull using the same `END_EXTRACTION` context
as Hitboxes was prototyped behind a debug switch, but the off-screen benchmark could not keep the
debug target in the retained `followtime` window reliably enough to produce a clean A/B; no measured
gain was obtained, so the code and switch were reverted. The 11-argument bulk `VertexConsumer`
call for ghosts was also rejected: `POSITION_TEX_COLOR` takes BufferBuilder's generic path, and the
existing `GhostBillboardTest` correctly forbids writing the absent normal/overlay/light elements.
A UV-free ghost pipeline (`POSITION_COLOR` plus `particle_ghost.vsh` reconstructing the four atlas
corners from `gl_VertexID`) removed one UV write and eight bytes per vertex but measured `0.4737`
versus `0.4716 ms` (`0.44%` slower, two of four pairs) on the frozen Ghosts scene, so it was reverted
before production. The remaining Java samples are dominated by unavoidable `BufferBuilder` vertex
writes; no production branch was added for any rejected item. The ModulesList side-line batch was
also measured separately: collapsing its 49 consecutive `GUI_SOLID` states into one
`GuiSolidBatchRenderState` cost `0.8485` versus `0.8411 ms` (`0.89%` slower, two of four pairs) in
the 49-row list scene, because vanilla already merges those consecutive states while the per-frame
arrays and union bounds remain. Reverted.

Extraction frustum verification and trail culling (`2026-11-13/14`): the previous session suspected
that `WorldExtractionContext.frustum()` was null in normal frames, which would disable particle and
hitbox culling. A debug-only probe (`kuruma-devtools`) recorded 11,340 `END_EXTRACTION` frames with
`0` null frustums; a 0.5-block box 4 blocks in front of the camera was visible in
`11,340/11,340` frames and the same box behind the camera was visible in `0/11,340`. A separate
6,682-frame run added a `WorldCullFrustum` rebuilt from `viewMatrix` + `cullProjectionMatrix`; it
disagreed with the vanilla `Frustum` in `0/6,682` frames. The suspicion is rejected; particle and
hitbox culling already operate on a live frustum. Trails had no culling. Each ribbon segment, debug line and tail billboard
now tests an exact AABB against the same `cullProjection × view` intersection in
`WorldCullFrustum` (no `AABB` allocation, no matrix allocation per frame). A 2000-segment synthetic
off-screen trail (camera at `-36.87/200/-74.49`, yaw `0`, segments behind the camera, GUI hidden,
particles minimal, clouds off, ticks frozen, `854×480`) measured `1.0181 ms` mean over four no-cull
15 s phases versus `0.8489 ms` with culling, a `0.1692 ms` (`16.6%`) reduction; all four ABBA pairs
favored culling. The first no-cull phase included a warm-up outlier; the sustained no-cull phases
were `0.971–0.982 ms`, so the conservative sustained gain is about `0.13 ms` (`~13%`). The
on-screen frozen golden (2000 segments ahead,
`tests/golden/kuruma-1.21.11/current-world/trails-cull-{off,on}.png`) had `0` differing trail
pixels: the 363-pixel trail mask and its bounding box were identical, and the only 12 differing
pixels were non-trail pixels at `≤2/255` (capture noise; an off/off repeat differed by 6 pixels at
`≤1/255`). Soup renders trails with culling disabled; this is a Kuruma-only performance deviation
with zero trail-pixel change.

Native draw-reduction check (`2026-11-12`): after the merged SDF panel, the ModulesList panel and
text batches and the pre-sized builders, each HUD module submits at most one panel batch, one text
stack and one solid/line group, and the vanilla GUI renderer already merges consecutive
same-pipeline/same-texture states. Merging across module boundaries would reorder translucent HUD
layers, while an offscreen HUD or a unified text/particle atlas changes per-layer 8-bit rounding or
filtering and cannot be guaranteed bit-exact. No production change was made; a further native
reduction requires explicitly relaxing the `<1e-8%` pixel-loss constraint.

---

### 2.3. Home, config profiles and activity

| ID | Константа | Значение | Источник | Использование | Почему нужна | Статус |
|---|---|---|---|---|---|---|
| GUI-014 | `HOME_FRIENDS_X` | menuX + 41 | Soup `CategoryComponent.renderHomeContent` | Friends panel | Soup-позиция | `CANDIDATE` |
| GUI-015 | `HOME_FRIENDS_WIDTH` | 120 | Soup `FriendsListComponent` | Friends panel | Soup-ширина | `CANDIDATE` |
| GUI-016 | `HOME_CONFIG_X` | menuX + 171 | Soup `contentX + 130` | Configs panel | Soup-позиция | `CANDIDATE` |
| GUI-017 | `HOME_CONFIG_WIDTH` | 140 | Soup `150 - 10` | Configs panel | Soup-ширина | `CANDIDATE` |
| GUI-018 | `PANEL_HEADER_HEIGHT` | 18 | Soup `ConfigManagerComponent` | Home panels | Header/divider | `CANDIDATE` |
| GUI-019 | `PANEL_INPUT_HEIGHT` | 15 | Soup `ConfigManagerComponent` | Home panels | Text field | `CANDIDATE` |
| GUI-020 | `PANEL_ENTRY_HEIGHT` | 14 | Soup `ConfigManagerComponent` | Home panels | Row height | `CANDIDATE` |
| GUI-021 | `PANEL_ENTRY_SPACING` | 2 | Soup `ConfigManagerComponent` | Home panels | Row gap | `CANDIDATE` |
| GUI-022 | `PANEL_PADDING` | 9 | Soup `ConfigManagerComponent` | Home panels | Inner inset | `CANDIDATE` |
| GUI-023 | `PANEL_MIN_HEIGHT` | 130 | Soup `MIN_CARD_HEIGHT` | Home panels | Минимальная карточка | `CANDIDATE` |
| GUI-024 | `PANEL_REFRESH_MS` | 3000 | Soup `CONFIG_REFRESH_INTERVAL` | Home panels | Фоновое обновление | `CANDIDATE` |
| GUI-025 | `ACTIVITY_WEEKS` | 52 | Soup `ActivityCalendarComponent` | Calendar | Год | `CANDIDATE` |
| GUI-026 | `ACTIVITY_CELL` | 4 px | Soup `CELL_SIZE` | Calendar | Размер клетки | `CANDIDATE` |
| GUI-027 | `ACTIVITY_STEP` | 1.15 px | Soup `CELL_SPACING` | Calendar | Шаг сетки | `CANDIDATE` |
| GUI-028 | `ACTIVITY_LEVELS` | `0.0 / 0.25 / 0.40 / 0.60 / 0.85` | Soup `INTENSITY_LEVELS` | Calendar/legend | 5 уровней | `CANDIDATE` |
| GUI-029 | `ACTIVITY_CALENDAR_X` | menuX + 33 | Soup `contentX - 3` | Personal Info | Soup-позиция | `CANDIDATE` |
| GUI-030 | `ACTIVITY_PANEL_WIDTH` | 289 | menu width − 33 | Personal Info | Ширина панели | `CANDIDATE` |
| GUI-031 | `ACTIVITY_PANEL_HEIGHT` | 112 | Kuruma adaptation | Personal Info | Header + grid + legend + total | `CANDIDATE` |
| PROFILE-001 | `PROFILE_MAX_NAME_LENGTH` | 32 | Kuruma contract | Config profiles | Ограничение имени файла | `CANDIDATE` |
| PROFILE-002 | `PROFILE_NAME_PATTERN` | `[A-Za-z0-9 _-]+` | Kuruma contract | Config profiles | Безопасное имя файла | `CANDIDATE` |
| PROFILE-003 | `PROFILE_ACTIVE_FILE` | `active.json` | Kuruma contract | Config profiles | Метаданные активного профиля | `CANDIDATE` |
| PROFILE-004 | `PROFILE_SAVE_REFRESH` | after successful `client.json` write | Kuruma contract | Config profiles | Активный снимок не устаревает | `CANDIDATE` |
| PROFILE-005 | `PROFILE_INLINE_X` | rowX + 5 | Soup `renderInlineEditField` | Inline rename | Левый отступ поля | `CANDIDATE` |
| PROFILE-006 | `PROFILE_INLINE_WIDTH` | rowWidth − 2 × 9 − 50 | Soup `renderInlineEditField` | Inline rename | Ширина scissor-окна | `CANDIDATE` |
| PROFILE-007 | `PROFILE_INLINE_FONT` | 12 | Soup inline edit font | Inline rename | Размер текста/caret | `CANDIDATE` |
| PROFILE-008 | `PROFILE_ACTIVE_INDICATOR` | ` (Active)` / ` (Активен)` | Soup `ui.config.active_indicator` | Active row | Пометка активного профиля | `CANDIDATE` |
| FRIEND-001 | `FRIENDS_FILTER` | case-insensitive substring | Soup `FriendsListComponent` | Friends list | Фильтр по имени | `CANDIDATE` |
| FRIEND-002 | `FRIENDS_SCROLL_RESET` | on filter change | Kuruma adaptation | Friends list | Сброс скролла при новом запросе | `CANDIDATE` |
| FRIEND-003 | `FRIENDS_NO_MATCH` | `No matches` / `Нет совпадений` | Kuruma adaptation | Friends list | Пустой отфильтрованный список | `CANDIDATE` |
| USER-001 | `USER_CARD_X` | menuX + 262 | Soup `UserComponent` placement | Header | Левый край карты | `CANDIDATE` |
| USER-002 | `USER_CARD_Y` | menuY + 6 | Soup `UserComponent` placement | Header | Верхний край карты | `CANDIDATE` |
| USER-003 | `USER_CARD_SIZE` | 54×16 | Soup `UserComponent` | Header | Размер карты | `CANDIDATE` |
| USER-004 | `USER_FACE_SIZE` | 8×8, skin `u/v = 8/8` | Kuruma adaptation | Header | Локальный skin face | `CANDIDATE` |
| USER-005 | `USER_STATUS_DOT` | 3×3 green `0xFF26C68C` на 5×5 dark plate | Soup `UserComponent` dot | Header | Online-индикатор | `CANDIDATE` |
| STRING-001 | `STRING_BOX_SIZE` | 53×12, правый край `x + width - 8.5`, radius 2 | Soup `TextComponent` | Setting row | Поле строки | `CANDIDATE` |
| STRING-002 | `STRING_TEXT_INSET` | 3 px, font 12, вертикальный центр | Soup `TextComponent` | Setting row | Text origin | `CANDIDATE` |
| STRING-003 | `STRING_SELECTION` | `0xFF5585E8`, высота 8 px | Soup `TextComponent` | Setting row | Selection highlight | `CANDIDATE` |
| STRING-004 | `STRING_CARET` | 1×8 px white, blink 500 ms | Soup `TextComponent` | Setting row | Caret | `CANDIDATE` |
| STRING-005 | `STRING_MAX_LENGTH` | `Setting.maxLength()`; NameProtect = 16 | Kuruma adaptation | Setting row | Input limit | `CANDIDATE` |
| CARD-001 | `CARD_IDLE_SCALE` | 0.95 | Soup `ModuleComponent` hover animation | Feature card | Idle card scale | `CANDIDATE` |
| CARD-002 | `CARD_HOVER_SCALE` | 1.0, 200 ms decelerate | Soup `ModuleComponent` | Feature card | Hover scale | `CANDIDATE` |
| CARD-003 | `CARD_OUTLINE_ALPHA` | 0.56 | Soup `ModuleComponent` | Feature card | Idle outline | `CANDIDATE` |
| CARD-004 | `CARD_BODY_FILL` | main GUI (`1A1A20`), Soup body is transparent | Soup `ModuleComponent` | Feature card | Body fill | `CANDIDATE` |
| CARD-005 | `MENU_INITIAL_POS` | `W/2 - 161`, `H/2 - 116` | Soup `MenuScreen` | Menu | Centering | `CANDIDATE` |
| STATS-001 | `STATS_ORIGIN` | `menuX+33`, `menuY+35`; grid `+15/+15` | Soup `ActivityCalendarComponent` | Stats | View origin | `CANDIDATE` |
| STATS-002 | `STATS_CELL` | `4×4`, step `5.15`, radius 1, softness 0 | Soup `ActivityCalendarComponent` | Stats | Calendar cell | `CANDIDATE` |
| STATS-003 | `STATS_BASE_COLOR` | `rectDarkerColor` `#181820` | Soup `ActivityCalendarComponent` | Stats | Empty cell | `CANDIDATE` |
| STATS-004 | `STATS_LEVELS` | `0 / .25 / .40 / .60 / .85`; hover `lighter(2)` | Soup `ActivityCalendarComponent` | Stats | Intensity | `CANDIDATE` |
| STATS-005 | `STATS_TOTAL` | `(x+4, y+55)`, font 12, `Xh Ym` | Soup `ActivityCalendarComponent` | Stats | Total line | `CANDIDATE` |
| STATS-006 | `STATS_LEGEND` | `(gridX+103.5, gridY+7×step+5)`, font 8 | Soup `ActivityCalendarComponent` | Stats | Legend | `CANDIDATE` |
| STATS-007 | `STATS_TOOLTIP` | `guiRectColor` alpha `0.9`, 26 px, date `+6` / time `+18` | Soup `ActivityCalendarComponent` | Stats | Tooltip | `CANDIDATE` |
| HOME-001 | `HOME_PANEL_SCALE` | `0.95` idle → `1.0` hover, 200 ms | Soup `FriendsListComponent` / `ConfigManagerComponent` | Home | Panel scale | `CANDIDATE` |
| HOME-002 | `HOME_PANEL_OUTLINE` | alpha `0.56` | Soup Home components | Home | Outline | `CANDIDATE` |
| HOME-003 | `HOME_HEADER` | 18 px, `guiRectColor2`, top radius 5 | Soup Home components | Home | Header | `CANDIDATE` |
| HOME-004 | `HOME_INPUT_FILL` | `guiRectColor` alpha `0.5` idle / `0.8` active | Soup Home components | Home | Input field | `CANDIDATE` |
| HOME-005 | `HOME_PANEL_POS` | Friends `menuX+41` 120 px; Configs `+130` 140 px; `menuY+32` | Soup `CategoryComponent` | Home | Layout | `CANDIDATE` |
| SEARCH-001 | `SEARCH_FIELD_SIZE` | `17` collapsed / `78` expanded, height 17 | Soup `SearchComponent` | Search | Field | `CANDIDATE` |
| SEARCH-002 | `SEARCH_TEXT_COLOR` | description color, caret white | Soup `SearchComponent` | Search | Input text | `CANDIDATE` |
| SEARCH-003 | `SEARCH_AUTOCOMPLETE` | Inter regular 12, `0x77777777` | Soup `SearchComponent` | Search | Completion suffix | `CANDIDATE` |
| SEARCH-004 | `SEARCH_TEXT_ORIGIN` | `x+4`, `y+7`; caret `y+5`, 1×7 | Soup `SearchComponent` | Search | Text placement | `CANDIDATE` |
| SEARCH-005 | `SEARCH_TITLE_SHIFT` | `61` px × progress | Soup `BackgroundComponent` | Search | Title pill | `CANDIDATE` |
| SEARCH-006 | `SEARCH_EMPTY_STATE` | локальный `Nothing found` / `Try another query` | Kuruma adaptation | Search | No results | `CANDIDATE` |
| BUTTON-001 | `HEADER_BUTTON_HOVER_SCALE` | `1.0` → `1.15`, ~200 ms | Soup `HomeComponent` / `SearchComponent` | Header | Hover pop | `CANDIDATE` |
| BUTTON-002 | `HOVER_SCALE_RATE` | exponential `14/s`, snap `0.002` | Kuruma adaptation | GUI | Shared animation | `CANDIDATE` |
| ACTIVITY-001 | `ACTIVITY_FLUSH_MS` | 15000 | Kuruma contract | Playtime | Максимальная задержка записи | `CANDIDATE` |
| ACTIVITY-002 | `ACTIVITY_MAX_TICK_GAP_MS` | 1000 | Kuruma contract | Playtime | Защита от скачков часов | `CANDIDATE` |
| ACTIVITY-003 | `ACTIVITY_FILE` | `config/kuruma/activity.json` | Kuruma contract | Playtime | Persistence | `CANDIDATE` |

`GUI-014..030` перенесены из Soup-геометрии Home/Personal Info. `GUI-031` — осознанная
Kuruma-адаптация: панель добавляет header `Activity` и строку total playtime, которых нет в
Soup-компоненте календаря. `PROFILE-*`/`ACTIVITY-*` — контракты Kuruma, не Soup-константы; они
остаются `CANDIDATE` до same-version golden diff. `PROFILE-005..007` повторяют Soup inline-edit
геометрию; имя по-прежнему ограничено ASCII-набором `[A-Za-z0-9 _-]` и 32 символами.

### 2.4. Search field

| ID | Константа | Значение | Источник | Использование | Почему нужна | Статус |
|---|---|---|---|---|---|---|
| SEARCH-001 | `SEARCH_X` | menuX + 35 | Soup `SearchComponent.position` | Header | Soup-позиция | `CANDIDATE` |
| SEARCH-002 | `SEARCH_Y` | menuY + 5 | Soup `SearchComponent.position` | Header | Soup-позиция | `CANDIDATE` |
| SEARCH-003 | `SEARCH_COLLAPSED_WIDTH` | 17 | Soup `COLLAPSED_WIDTH` | Header | Свёрнутое поле | `CANDIDATE` |
| SEARCH-004 | `SEARCH_EXPANDED_WIDTH` | 78 | Soup `EXPANDED_WIDTH` | Header | Раскрытое поле | `CANDIDATE` |
| SEARCH-005 | `SEARCH_HEIGHT` | 17 | Soup `SearchComponent` | Header | Высота поля | `CANDIDATE` |
| SEARCH-006 | `SEARCH_ICON_SIZE` | 7 | Soup `ICON_SIZE` | Header | Размер иконки | `CANDIDATE` |
| SEARCH-007 | `SEARCH_EXPAND_SPEED` | 22 / s | Kuruma adaptation | Header | Скорость раскрытия | `CANDIDATE` |
| SEARCH-008 | `SEARCH_MAX_TEXT_LENGTH` | 48 | Kuruma contract | Header | Верхняя граница ввода | `CANDIDATE` |
| SEARCH-009 | `SEARCH_SHORTCUT` | `Ctrl+F` | Soup `MenuScreen.keyPressed` | Header | Фокус из любой вкладки | `CANDIDATE` |
| SEARCH-010 | `SEARCH_AUTOCOMPLETE_KEY` | `Tab` | Soup `SearchComponent` | Header | Принятие первого совпадения | `CANDIDATE` |
| SEARCH-011 | `SEARCH_MATCH_SCOPE` | module name, setting name/description, enum/multi-select labels | Soup `SearchComponent` + Kuruma index | Results | Полнота поиска | `CANDIDATE` |
| SEARCH-012 | `SEARCH_TITLE_SHIFT` | 61 px | Soup `BackgroundComponent.categoryOffsetX` | Header title | Сдвиг title при раскрытии поиска | `CANDIDATE` |

`SEARCH-001..006` and `SEARCH-009..012` follow Soup's header geometry and search scope.
`SEARCH-007` is a Kuruma timing: exponential expansion at 22/s instead of Soup's frame-rate
dependent lerp. `SEARCH-008` is defensive; the visible width still enforces the 59 px text budget.

### 2.5. Description tooltip

| ID | Константа | Значение | Источник | Использование | Почему нужна | Статус |
|---|---|---|---|---|---|---|
| TIP-001 | `DESCRIPTION_MAX_TEXT_WIDTH` | 300 px | Soup `ModuleDescriptionComponent` | Tooltip | Максимальная ширина строки | `CANDIDATE` |
| TIP-002 | `DESCRIPTION_FONT_SIZE` | 14 | Kuruma text scale (Soup `16` = 8 GUI px) | Tooltip | Размер текста | `CANDIDATE` |
| TIP-003 | `DESCRIPTION_LINE_HEIGHT` | 11 px | Kuruma adaptation | Tooltip | Вертикальный шаг строк | `CANDIDATE` |
| TIP-004 | `DESCRIPTION_PADDING` | 5 px | Soup `padding` | Tooltip | Внутренние отступы | `CANDIDATE` |
| TIP-005 | `DESCRIPTION_SCREEN_MARGIN` | 10 px | Soup screen clamp | Tooltip | Отступ от краёв экрана | `CANDIDATE` |
| TIP-006 | `DESCRIPTION_PLACEMENT` | above menu, else below, clamped | Soup `ModuleDescriptionComponent` | Tooltip | Позиционирование | `CANDIDATE` |
| TIP-007 | `DESCRIPTION_CACHE` | per hover target | Kuruma adaptation | Tooltip | Wrap/размер только при смене цели | `CANDIDATE` |

`TIP-001/004/005/006` are Soup geometry; `TIP-002` maps Soup's `16` font unit to Kuruma's GUI
scale, and `TIP-003` replaces Soup's suspicious 4 px line step with a readable 11 px baseline for
the same 7 px glyph height. `TIP-007` is a Kuruma performance contract, not a visual constant.

## 3. HUD

| ID | Константа | Значение | Источник | Использование | Почему нужна | Статус |
|---|---|---|---|---|---|---|
| HUD-001 | `HOTBAR_SLOT_STEP` | 20 | Soup `HotBar.drawDraggable` | HotBar | Шаг слотов | `CANDIDATE` |
| HUD-002 | `HOTBAR_WIDTH` | 182 | AUDIT-RECODE | HotBar | Ширина хотбара | `CANDIDATE` |
| HUD-003 | `ARMOR_ELEMENT_WIDTH` | 82 | AUDIT-RECODE | Armor | Ширина элемента | `CANDIDATE` |
| HUD-004 | `ARMOR_ELEMENT_HEIGHT` | 22 | AUDIT-RECODE | Armor | Высота элемента | `CANDIDATE` |
| HUD-005 | `WATERMARK_FONT` | 15 | AUDIT-RECODE | Watermark | Размер шрифта | `CANDIDATE` |
| HUD-006 | `MODULESLIST_FONT` | 15 | AUDIT-RECODE | ModulesList | Размер шрифта | `CANDIDATE` |
| HUD-007 | `NOTIFICATIONS_MAX` | 12 | AUDIT-RECODE | Notifications | Лимит | `CANDIDATE` |
| HUD-008 | `TARGETHUD_DEFAULT_W` | 100 | AUDIT-RECODE | TargetHud | Ширина | `CANDIDATE` |
| HUD-009 | `TARGETHUD_DEFAULT_H` | 36 | AUDIT-RECODE | TargetHud | Высота | `CANDIDATE` |
| HUD-010 | `TARGETHUD_ROUND_W` | 120 | AUDIT-RECODE | TargetHud | Ширина Round | `CANDIDATE` |
| HUD-011 | `TARGETHUD_ROUND_H` | 46 | AUDIT-RECODE | TargetHud | Высота Round | `CANDIDATE` |
| HUD-012 | `ARMOR_WIDTH` | 82 | Soup `Armor` | Armor | Ширина элемента | `CANDIDATE` |
| HUD-013 | `ARMOR_HEIGHT` | 22 | Soup `Armor` | Armor | Высота элемента | `CANDIDATE` |
| HUD-014 | `ARMOR_SLOT_STEP` | 20 | Soup `Armor.drawArmorStacks` | Armor | Шаг слотов | `CANDIDATE` |
| HUD-015 | `ARMOR_RIGHT_HAND_OFFSET` | 100 | Soup `Armor.drawDraggable` | Armor | Смещение при правой руке | `CANDIDATE` |
| HUD-016 | `ARMOR_LEFT_HAND_OFFSET` | -187 | Soup `Armor.drawDraggable` | Armor | Смещение при левой руке | `CANDIDATE` |
| HUD-017 | `ARMOR_HOTBAR_Y_OFFSET` | -19 | Soup `Armor.drawDraggable` | Armor | Y без HotBar | `CANDIDATE` |
| HUD-018 | `ARMOR_HOTBAR_ENABLED_Y_OFFSET` | -27 | Soup `Armor.drawDraggable` | Armor | Y с HotBar | `CANDIDATE` |
| HUD-019 | `ARMOR_HOTBAR_SLICE_WIDTH` | 41 | Soup `Armor.drawDraggable` | Armor | Ширина двух срезов hotbar | `CANDIDATE` |
| HUD-020 | `ARMOR_PANEL_RADIUS` | 3 | Soup `Armor.drawDraggable` | Armor | Радиус панели HotBar | `CANDIDATE` |
| HUD-021 | `ARMOR_PANEL_HEIGHT` | 23 | Soup `Armor.drawDraggable` | Armor | Высота панели HotBar | `CANDIDATE` |

### 3.1. Watermark (Soup `Watermark` draggable path)

| ID | Константа | Значение | Источник | Использование | Почему нужна | Статус |
|---|---|---|---|---|---|---|
| HUD-022 | `WATERMARK_DEFAULT_X` | 10 | Soup `Watermark` constructor | Position | Дефолтная позиция | `CANDIDATE` |
| HUD-023 | `WATERMARK_DEFAULT_Y` | 10 | Soup `Watermark` constructor | Position | Дефолтная позиция | `CANDIDATE` |
| HUD-024 | `WATERMARK_INITIAL_WIDTH` | 92 | Soup `Watermark` constructor | Draggable metadata | Стартовая ширина | `CANDIDATE` |
| HUD-025 | `WATERMARK_INITIAL_HEIGHT` | 16 | Soup `Watermark` constructor | Draggable metadata | Стартовая высота | `CANDIDATE` |
| HUD-026 | `WATERMARK_LINE_HEIGHT` | 16 | Soup `Watermark.drawMonoStyle` | Row | Высота строки/панели | `CANDIDATE` |
| HUD-027 | `WATERMARK_LINE_GAP` | 4 | Soup `Watermark.drawMonoStyle` | Multi-line | Расстояние между строками | `CANDIDATE` |
| HUD-028 | `WATERMARK_PADDING` | 5 | Soup `Watermark.drawMonoStyle` | Panel | Горизонтальный padding | `CANDIDATE` |
| HUD-029 | `WATERMARK_SEPARATOR_SPACING` | 10 | Soup `Watermark.drawMonoStyle` | Separators | Расстояние между компонентами | `CANDIDATE` |
| HUD-030 | `WATERMARK_ICON_GAP` | 4 | Soup `Watermark.drawMonoStyle` | Icon row | Разрыв после ClientIcon | `CANDIDATE` |
| HUD-031 | `WATERMARK_MAX_CONTENT_WIDTH` | 300 | Soup `Watermark.drawMonoStyle` | Wrapping | Порог переноса | `CANDIDATE` |
| HUD-032 | `WATERMARK_PANEL_RADIUS` | 3 | Soup `Watermark.drawMonoStyle` | Panel | Скругление | `CANDIDATE` |
| HUD-033 | `WATERMARK_PANEL_FILL_ALPHA` | 0.7 | Soup `ColorUtil.getRect(0.7F)` | Panel | Прозрачность фона | `CANDIDATE` |
| HUD-034 | `WATERMARK_FONT_SIZE` | 15 | Soup `Fonts.getSize(15, INTER_DEFAULT)` | Text | Размер шрифта | `CANDIDATE` |
| HUD-035 | `WATERMARK_TEXT_Y_OFFSET` | 6.5 | Soup component `font.drawString(..., y + 6.5F)` | Text | Вертикальное центрирование | `CANDIDATE` |
| HUD-036 | `WATERMARK_COMPONENT_ICON_SIZE` | 8 | Soup components `iconSize` | Icons | Размер иконок | `CANDIDATE` |
| HUD-037 | `WATERMARK_COMPONENT_ICON_X_OFFSET` | -1 | Soup components `xIconOffset` | Icons | Левый сдвиг | `CANDIDATE` |
| HUD-038 | `WATERMARK_COMPONENT_ICON_Y_OFFSET` | 4 | Soup components `yIconOffset` | Icons | Верхний сдвиг | `CANDIDATE` |
| HUD-039 | `WATERMARK_COMPONENT_ICON_TEXT_GAP` | 2 | Soup components `iconOffset = iconSize + 2` | Icons/text | Разрыв иконка→текст | `CANDIDATE` |
| HUD-040 | `WATERMARK_SEPARATOR_WIDTH` | 0.5 | Soup `Watermark.renderLineSeparators` | Divider | Толщина разделителя | `CANDIDATE` |
| HUD-041 | `WATERMARK_SEPARATOR_HEIGHT` | 8 | Soup `renderLineSeparators` | Divider | Высота разделителя | `CANDIDATE` |
| HUD-042 | `WATERMARK_SEPARATOR_Y_OFFSET` | 4 | Soup `renderLineSeparators` | Divider | Верхний отступ | `CANDIDATE` |
| HUD-043 | `WATERMARK_SEPARATOR_ALPHA` | 0.75 | Soup `ColorUtil.getOutline(0.75F, 0.5F)` | Divider | Прозрачность | `CANDIDATE` |
| HUD-044 | `WATERMARK_SEPARATOR_BRIGHTNESS` | 0.5 | Soup `ColorUtil.getOutline(0.75F, 0.5F)` | Divider | Яркость | `CANDIDATE` |
| HUD-045 | `WATERMARK_CLIENT_ICON_SIZE` | 14.8 | Soup `ClientIconComponent` | Icon component | Размер логотипа | `CANDIDATE` |
| HUD-046 | `WATERMARK_CLIENT_ICON_Y_OFFSET` | 0.5 | Soup `ClientIconComponent` | Icon component | Вертикальный сдвиг | `CANDIDATE` |
| HUD-047 | `WATERMARK_PANEL_THICKNESS` | 2 | Soup `Watermark.drawMonoStyle` `.thickness(2.0F)` | Panel outline | Толщина реальной SDF-обводки | `CANDIDATE` |

The Soup `Watermark` icons (`frame`, `user`, `server`, `ping`, `ram`, `cpu`, `role/user`,
`particles/holo_3`) are ported as `assets/kuruma_features_hud/textures/hud/watermark/*.png` with
Kuruma-owned names (`client_icon.png` replaces the legacy `holo_3.png` filename). They are visual
assets, allowed by constitution §4.1; provenance is recorded in `Docs/ASSET_INVENTORY.md`.
`F019` renders icons through vanilla `GUI_TEXTURED`. The bundled 256×256 textures have no
`.mcmeta`, so both Kuruma and Soup use the texture's default nearest sampler; the earlier
linear-filter note is resolved.

A `2026-11-12` measurement against `tests/golden/soup-1.21.4/watermark.png` found the default
Watermark panel at `89×32` physical px in Soup and `93×32` in the Kuruma golden at the same `(20,20)`
origin (GUI scale 2). The 4 physical px (2 GUI px) right-edge difference was entirely the font
metric. Both projects ship the byte-identical `inter.otf`, but Soup's `GlyphMap` uses
`FontRenderContext(transform, true, false)` and advances by
`ceil(getStringBounds(char).getWidth())`, while the old `tools/FontAtlasGenerator.java` used
fractional metrics and exact glyph-vector advances. At size 15 the width of `88 FPS` was `25.5` GUI
px in Soup and `27.5` in the old atlas; with the `10` px icon offset, `-1` FPS suffix and `5` px
padding this predicted exactly `44.5` versus `46.5` GUI px, i.e. the measured `89` versus `93`
physical px.

The atlases were regenerated on `2026-11-12` with Soup's metric mode. The generator now uses
fractional metrics off, draws the string-bounds cell at the baseline ascent, and stores the cell
width as the advance; `KurumaFont` samples the atlas with nearest filtering and skips the fully
transparent space cell without advancing the pen incorrectly. `88 FPS` now measures `25.5` GUI px,
so the two-digit panel is `89×32` physical, matching Soup. The same-day runtime captures showed no
clipping or overlap in the HUD, ModulesList, TargetHud, PlayerInfo or Theme1 GUI. The steady-state
all-features window after warm-up was `1.8139 ms` / `551 FPS`; the pre-change session measured
`2.2332 ms` / `448 FPS`, while the first post-change window (`2.4728 ms`) still contained warm-up,
so no frame-time claim is made. An adjacent dedicated-client A/B on the same server and scene
measured the pre-font `0ad9c36` at `2.1242 ms` / `470.8 FPS` and the current font at `1.8411 ms` /
`543.2 FPS`, each after a 30 s warm-up; the current run started second (hotter), so this is recorded
as no regression rather than as a speed-up. The 86 PNGs under `tests/golden/kuruma-1.21.11` predate
this migration and must be re-captured before they are used for a formal diff.

`Armor` — non-draggable элемент: позиция вычисляется от центра экрана, main arm и состояния
`HotBar`; запись в `hudPositions` для него не используется.

### 3.2. HotBar (Soup `HotBar` draggable + `HotBarStatusRenderer`)

| ID | Константа | Значение | Источник | Использование | Почему нужна | Статус |
|---|---|---|---|---|---|---|
| HOTBAR-001 | `HOTBAR_WIDTH` | 182 | Soup `HotBar` constructor | Panel | Ширина панели | `CANDIDATE` |
| HOTBAR-002 | `HOTBAR_HEIGHT` | 22 | Soup `HotBar` constructor | Panel | Высота панели | `CANDIDATE` |
| HOTBAR-003 | `HOTBAR_PANEL_HEIGHT` | 23 | Soup `HotBar.drawDraggable` | Panel | Высота фона с обводкой | `CANDIDATE` |
| HOTBAR-004 | `HOTBAR_BOTTOM_OFFSET` | 27 | Soup `HotBar.drawDraggable` | Position | `y = guiHeight - 27` | `CANDIDATE` |
| HOTBAR-006 | `HOTBAR_SLOT_PADDING` | 2 | Soup `HotBar.drawDraggable` | Slots | Отступ слота от панели | `CANDIDATE` |
| HOTBAR-007 | `HOTBAR_ITEM_INSET` | 1 | Soup `Render2DUtil.defaultDrawStack` | Items | Сдвиг предмета внутри слота | `CANDIDATE` |
| HOTBAR-008 | `HOTBAR_SELECTION_SIZE` | 20 | Soup `HotBar.drawDraggable` | Selection | Размер рамки | `CANDIDATE` |
| HOTBAR-009 | `HOTBAR_SELECTION_RADIUS` | 2.25 | Soup `HotBar.drawDraggable` | Selection | Скругление; Kuruma SDF API принимает int → 2 | `CANDIDATE` |
| HOTBAR-010 | `HOTBAR_SELECTION_THICKNESS` | 3 | Soup `HotBar.drawDraggable` | Selection | Толщина рамки | `CANDIDATE` |
| HOTBAR-011 | `HOTBAR_OFFHAND_RIGHT_OFFSET` | -28 | Soup `HotBar.drawDraggable` | Offhand | Смещение при правой руке | `CANDIDATE` |
| HOTBAR-012 | `HOTBAR_OFFHAND_LEFT_OFFSET` | 198 | Soup `HotBar.drawDraggable` | Offhand | Смещение при левой руке | `CANDIDATE` |
| HOTBAR-013 | `HOTBAR_OFFHAND_PANEL_SIZE` | 23 | Soup `HotBar.drawStack` | Offhand | Размер панели offhand | `CANDIDATE` |
| HOTBAR-014 | `HOTBAR_EXP_LEVEL_FONT` | 16 | Soup `HotBar.drawExperienceBar` | Experience | Размер шрифта уровня | `CANDIDATE` |
| HOTBAR-015 | `HOTBAR_EXP_LEVEL_Y_OFFSET` | 9.5 | Soup `HotBar.drawExperienceBar` | Experience | Позиция уровня над панелью | `CANDIDATE` |
| HOTBAR-016 | `HOTBAR_BARS_WIDTH` | 81 | Soup `HotBarStatusRenderer` | Bars | Ширина статус-бара | `CANDIDATE` |
| HOTBAR-017 | `HOTBAR_BARS_HEIGHT` | 9 | Soup `HotBarStatusRenderer` | Bars | Высота статус-бара | `CANDIDATE` |
| HOTBAR-018 | `HOTBAR_BARS_RADIUS` | 2 | Soup `HotBarStatusRenderer` | Bars | Скругление | `CANDIDATE` |
| HOTBAR-019 | `HOTBAR_BARS_OFFSET` | 91 | Soup `InGameHudMixin.renderCustomStatusBars` | Bars | Отступ от центра | `CANDIDATE` |
| HOTBAR-020 | `HOTBAR_BARS_TOP_OFFSET` | 55 | Soup `renderCustomStatusBars` | Bars | `healthY = guiHeight - 55 + 12` | `CANDIDATE` |
| HOTBAR-021 | `HOTBAR_BARS_ROW_OFFSET` | 12 | Soup `renderCustomStatusBars` | Bars | Внутренний сдвиг ряда | `CANDIDATE` |
| HOTBAR-022 | `HOTBAR_BARS_ROW_GAP` | 15 | Soup `renderCustomStatusBars` | Bars | Разрыв armor/air рядов | `CANDIDATE` |
| HOTBAR-023 | `HOTBAR_EXP_BAR_WIDTH` | 182 | Soup `renderCustomStatusBars` | Bars | Ширина полосы опыта | `CANDIDATE` |
| HOTBAR-024 | `HOTBAR_EXP_BAR_HEIGHT` | 4 | Soup `renderCustomStatusBars` | Bars | Высота полосы опыта | `CANDIDATE` |
| HOTBAR-025 | `HOTBAR_EXP_BAR_BOTTOM_OFFSET` | 33 | Soup `renderCustomStatusBars` | Bars | `y = guiHeight - 33` | `CANDIDATE` |
| HOTBAR-026 | `HOTBAR_BARS_TEXT_SIZE` | 12 | Soup `HotBarStatusRenderer` | Bars text | Размер текста | `CANDIDATE` |
| HOTBAR-027 | `OVERLAY_BOTTOM_OFFSET` | 75 | Soup `HotBar.drawOverlayInfo` | Overlay | `heightStart = guiHeight - 75` | `CANDIDATE` |
| HOTBAR-028 | `OVERLAY_SECOND_ROW_OFFSET` | 17 | Soup `HotBar.drawOverlayInfo` | Overlay | Action bar above the held-item row | `CANDIDATE` |
| HOTBAR-029 | `OVERLAY_PADDING` | 4 px horizontal, 3 px vertical | Soup `HotBar.drawOverlayInfo` | Overlay | Background padding | `CANDIDATE` |
| HOTBAR-030 | `OVERLAY_FONT` | Inter 14 regular | Soup `HotBar.drawOverlayInfo` | Overlay | Text row | `CANDIDATE` |
| HOTBAR-031 | `OVERLAY_FILL` | 70% rect fill, radius 2 | Soup `ColorUtil.getRect(0.7F)` | Overlay | Row background | `CANDIDATE` |
| HOTBAR-032 | `OVERLAY_FADE` | `clamp(ticks × 256 / 10 / 255, 0, 1)` | Soup `MathUtil.setAlpha` | Overlay | Fade | `CANDIDATE` |
| HOTBAR-033 | `SUPPRESSED_VANILLA` | selected-item name, overlay message, spectator hotbar | Soup `InGameHudMixin` | Hooks | No duplicate rows | `CANDIDATE` |

The HotBar bar icons (`hp`, `armor`, `food`, `air`) are ported from the decoded Soup assets to
`assets/kuruma_features_hud/textures/hud/hotbar/*.png`; provenance is in `ASSET_INVENTORY.md`.
`HOTBAR-005` is intentionally not duplicated: the 20-pixel slot step is registered as `HUD-001`.
The selected-item and action-bar rows are implemented through the same `HotBarRenderer`; the
vanilla selected-item name, overlay message and spectator hotbar are suppressed while HotBar is
enabled. The selection animation curve is a `CANDIDATE`: Kuruma currently uses per-frame exponential
smoothing, while Soup uses `MathUtil.interpolateSmooth(1.0, ...)`.

### 3.3. ModulesList (Soup `ModulesList` draggable)

| ID | Константа | Значение | Источник | Использование | Почему нужна | Статус |
|---|---|---|---|---|---|---|
| MODLIST-001 | `MODULES_LIST_PADDING` | 4.0 | Soup `ModulesList.drawDraggable` | Строка | Горизонтальный отступ текста | `CANDIDATE` |
| MODLIST-002 | `MODULES_LIST_LINE_HEIGHT` | 12.0 | Soup `ModulesList.drawDraggable` | Строка | Высота строки и шаг | `CANDIDATE` |
| MODLIST-003 | `MODULES_LIST_LINE_GAP` | 0.0 | Soup `ModulesList.drawDraggable` | Строка | Дополнительный шаг | `CANDIDATE` |
| MODLIST-004 | `MODULES_LIST_SIDE_LINE_WIDTH` | 2.5 | Soup `ModulesList.drawDraggable` | Side line | Ширина боковой линии | `CANDIDATE` |
| MODLIST-005 | `MODULES_LIST_ANIMATION_MS` | 100 | Soup `LinearAnimation().setMs(100)` | Строка | Длительность fade/slide | `CANDIDATE` |
| MODLIST-006 | `MODULES_LIST_SLIDE_DISTANCE` | 20.0 | Soup `ModulesList.drawDraggable` | Строка | Смещение при появлении | `CANDIDATE` |
| MODLIST-007 | `MODULES_LIST_Y_SMOOTHING` | 0.3 | Soup `ModulesList.updateSortedModules` | Строка | Интерполяция позиции за тик | `CANDIDATE` |
| MODLIST-008 | `MODULES_LIST_PLACEHOLDER_PADDING` | 5.0 | Soup `ModulesList.getPlaceholder` path | Placeholder | Отступ текста | `CANDIDATE` |
| MODLIST-009 | `MODULES_LIST_PLACEHOLDER_HEIGHT` | 16.0 | Soup `ModulesList.getPlaceholder` path | Placeholder | Высота панели | `CANDIDATE` |
| MODLIST-010 | `MODULES_LIST_PLACEHOLDER_TEXT_Y` | 5.5 | Soup `ModulesList.getPlaceholder` path | Placeholder | Смещение текста | `CANDIDATE` |
| MODLIST-011 | `MODULES_LIST_DEFAULT_RIGHT_OFFSET` | 105 | Soup `ModulesList.drawDraggable` | Позиция | `x = guiWidth - 105` | `CANDIDATE` |
| MODLIST-012 | `MODULES_LIST_DEFAULT_Y` | 3 | Soup `ModulesList` constructor | Позиция | Верхний отступ | `CANDIDATE` |
| MODLIST-013 | `MODULES_LIST_TEXT_Y_OFFSET` | 4.0 | Soup `ModulesList.drawDraggable` | Строка | Смещение текста в строке | `CANDIDATE` |
| MODLIST-014 | `MODULES_LIST_SIDE_LINE_EXTRA_HEIGHT` | 0.45 | Soup `ModulesList.drawDraggable` | Side line | `lineHeight + 0.45` | `CANDIDATE` |
| MODLIST-015 | `MODULES_LIST_RIGHT_GAP` | -0.4 | Soup `ModulesList.drawDraggable` | Right side | Сдвиг фона | `CANDIDATE` |
| MODLIST-016 | `MODULES_LIST_LEFT_GAP` | -2.1 | Soup `ModulesList.drawDraggable` | Left side | Сдвиг фона | `CANDIDATE` |
| MODLIST-017 | `MODULES_LIST_SIDE_LINE_GRADIENT_STEP` | 20 | Soup `ColorUtil.fade(index, 20)` | Side line | Фаза градиента | `CANDIDATE` |
| MODLIST-018 | `MODULES_LIST_TEXT_GRADIENT_STEP` | 70 | Soup `ColorUtil.fade(index, 70)` | Текст | Фаза градиента | `CANDIDATE` |
| MODLIST-019 | `MODULES_LIST_FONT_SIZE` | 15 | Soup `Fonts.getSize(15, INTER_BOLD)` | Строка | Размер шрифта | `CANDIDATE` |
| MODLIST-020 | `MODULES_LIST_PANEL_RADIUS` | 3 | Soup `blurShape().round(3.0F)` | Строка | Скругление фона | `CANDIDATE` |
| MODLIST-021 | `MODULES_LIST_PANEL_FILL_ALPHA` | 0.7 | Soup `ColorUtil.getRect(0.7F)` | Строка | Заливка фона | `CANDIDATE` |

Soup excludes `Language`, `Bright`, `Fog`, `Time` and `Light` from individual rows, hides all
`HUD`/`WORLD` features behind the synthetic `HUD`/`World` labels, and includes every other module in
the maximum-width cache whether enabled or not. `MODLIST-005..007` are `CANDIDATE` until a Soup
1.21.4 golden confirms the animation timing and the 0.3 per-tick Y smoothing.

### 3.4. CrossHair (Soup `CrossHair` module + `CrosshairRenderer`)

| ID | Константа | Значение | Источник | Использование | Почему нужна | Статус |
|---|---|---|---|---|---|---|
| CROSS-001 | `CROSSHAIR_WIDTH` | 4.0 | Soup `CrossHair.size1Setting` | Cross | Длина лучей | `CANDIDATE` |
| CROSS-002 | `CROSSHAIR_HEIGHT` | 1.0 | Soup `CrossHair.size2Setting` | Cross | Толщина лучей | `CANDIDATE` |
| CROSS-003 | `CROSSHAIR_ATTACK_INDENT` | 10.0 | Soup `CrossHair.attackSetting` | Cross | Сдвиг от перезарядки | `CANDIDATE` |
| CROSS-004 | `CROSSHAIR_INDENT` | 0.0 | Soup `CrossHair.indentSetting` | Cross | Базовый сдвиг | `CANDIDATE` |
| CROSS-005 | `CROSSHAIR_OUTLINE_PADDING` | 1.0 | Soup `CrosshairRenderer.renderCrosshairLines` | Cross | Чёрная обводка | `CANDIDATE` |
| CROSS-006 | `CROSSHAIR_OUTLINE_COLOR` | `0xFF000000` | Soup `ColorUtil.BLACK` | Cross | Цвет обводки | `CANDIDATE` |
| CROSS-007 | `CROSSHAIR_BLOB_SIZE` | 6.0 | Soup `CrossHair.blobSizeSetting` | Blob | Базовый размер | `CANDIDATE` |
| CROSS-008 | `CROSSHAIR_BLOB_THICKNESS` | 2.0 | Soup `CrossHair.blobThicknessSetting` | Blob | Настройка Soup (в рендерере не используется) | `CANDIDATE` |
| CROSS-009 | `CROSSHAIR_OUTLINE_THICKNESS` | 3.5 | Soup `CrossHair.outlineThicknessSetting` | Blob | Толщина outline | `CANDIDATE` |
| CROSS-010 | `CROSSHAIR_ATTACK_SIZE_MULTIPLIER` | 0.9 | Soup `CrossHair.attackSizeMultiplierSetting` | Blob | Рост при атаке | `CANDIDATE` |
| CROSS-011 | `CROSSHAIR_ENTITY_WIDTH_MULTIPLIER` | 0.7 | Soup `CrossHair.entityWidthMultiplierSetting` | Blob | Ширина на цели | `CANDIDATE` |
| CROSS-012 | `CROSSHAIR_ENTITY_HEIGHT_MULTIPLIER` | 0.2 | Soup `CrossHair.entityHeightMultiplierSetting` | Blob | Высота на цели | `CANDIDATE` |
| CROSS-013 | `CROSSHAIR_HIT_STRETCH_MULTIPLIER` | 3.0 | Soup `CrossHair.hitStretchMultiplierSetting` | Blob | Растяжение удара | `CANDIDATE` |
| CROSS-014 | `CROSSHAIR_FILL_MAX_ALPHA` | 0.5 | Soup `CrossHair.fillMaxAlphaSetting` | Blob | Максимальная заливка | `CANDIDATE` |
| CROSS-015 | `CROSSHAIR_COLOR_ANIMATION_SPEED` | 2.0 | Soup `CrossHair.colorAnimationSpeedSetting` | Blob | Скорость цвета | `CANDIDATE` |
| CROSS-016 | `CROSSHAIR_HIT_ANIMATION_SPEED` | 5.0 | Soup `CrossHair.hitAnimationSpeedSetting` | Blob | Скорость удара | `CANDIDATE` |
| CROSS-017 | `CROSSHAIR_RING_SIZE` | 18.0 | Soup `CrossHair.ringSizeSetting` | Ring | Размер кольца | `CANDIDATE` |
| CROSS-018 | `CROSSHAIR_RING_THICKNESS` | 0.3 | Soup `CrossHair.ringThicknessSetting` | Ring | Толщина кольца | `CANDIDATE` |
| CROSS-019 | `CROSSHAIR_RING_ROUNDNESS` | 0.15 | Soup `CrossHair.ringRoundnessSetting` | Ring | Внутренний радиус | `CANDIDATE` |
| CROSS-020 | `CROSSHAIR_DYNAMIC_RANGE` | 15.0 | Soup `CrossHair.dynamicRangeSetting` | Dynamic | Максимальный дрейф | `CANDIDATE` |
| CROSS-021 | `CROSSHAIR_DYNAMIC_SPEED` | 3.0 | Soup `CrossHair.dynamicSpeedSetting` | Dynamic | Скорость дрейфа | `CANDIDATE` |
| CROSS-022 | `CROSSHAIR_DYNAMIC_BACK_SPEED` | 5.0 | Soup `CrossHair.dynamicBackSpeedSetting` | Dynamic | Возврат к центру | `CANDIDATE` |
| CROSS-023 | `CROSSHAIR_TARGET_COLOR` | `0xFFFF0000` | Soup `CrossHair.targetColorSetting` | Colors | Цвет цели | `CANDIDATE` |
| CROSS-024 | `CROSSHAIR_COLOR_SMOOTHING_BASE` | 2.0 | Soup `CrosshairRenderer.render` | Colors | Скорость целевого цвета для Cross | `CANDIDATE` |
| CROSS-025 | `CROSSHAIR_DEFAULT_COLOR_COUNT` | `Solo` | Soup `CrossHair.customColorsCount` | Colors | Дефолт custom-режима | `CANDIDATE` |
| CROSS-026 | `CROSSHAIR_DEFAULT_COLOR_ANIMATION` | `Wave` | Soup `CrossHair.colorAnimation` | Colors | Дефолт custom-режима | `CANDIDATE` |

The 31 CrossHair settings are registered with Soup identifiers and defaults. Default `Cross` geometry
is implemented exactly; `Blob` uses the SDF fill/outline path, and `Ring` uses the new SDF arc
primitive with `attackStrength × 360°` sweep. The invert-color path uses
`Blaze3D BlendFunction.INVERT` (identical to Soup's blend).

### 3.6. SDF arc primitive (Soup `core/arc`)

| ID | Константа | Значение | Источник | Использование | Почему нужна | Статус |
|---|---|---|---|---|---|---|
| ARC-001 | `ARC_FRACTION_SCALE` | 10000 | Kuruma `SdfArcRenderState` | UV fixed point | Точность radius/thickness | `CANDIDATE` |
| ARC-002 | `ARC_ANGLE_SCALE` | 10 | Kuruma `SdfArcRenderState` | UV fixed point | Точность 0.1° | `CANDIDATE` |
| ARC-003 | `ARC_SOFTNESS` | `3 / length(size)` (GUI px), one-sided edge ramps | Soup `core/arc` | Edge AA | Мягкость края; Soup uses 6 physical px at GUI scale 2 | `CANDIDATE` |
| ARC-004 | `ARC_START` | 0 | Soup `Arc.start` default | Ring / item-use | Начало дуги | `CANDIDATE` |
| ARC-005 | `ARC_RING_SWEEP` | `attackStrength × 360` | Soup Ring intent | CrossHair Ring | Прогресс атаки | `CANDIDATE` |
| ARC-006 | `ARC_ITEM_USE_SIZE` | 24 | Soup `TargetHud.drawUsingItem` | Item-use | Размер панели | `CANDIDATE` |
| ARC-007 | `ARC_ITEM_USE_X` | `-(24 + 5) × anim` | Soup `TargetHud.drawUsingItem` | Item-use | Выезд слева | `CANDIDATE` |
| ARC-008 | `ARC_ITEM_USE_Y` | 6 | Soup `TargetHud.drawUsingItem` | Item-use | Верхний отступ | `CANDIDATE` |
| ARC-009 | `ARC_ITEM_USE_ROUND` | 0.4 | Soup `.round(0.4F)` | Item-use | Радиус кольца | `CANDIDATE` |
| ARC-010 | `ARC_ITEM_USE_THICKNESS` | 0.2 | Soup `.thickness(0.2F)` | Item-use | Толщина кольца | `CANDIDATE` |
| ARC-011 | `ARC_ITEM_USE_PANEL_ALPHA` | 0.7 | Soup `ColorUtil.getRect(0.7F)` | Item-use | Заливка панели | `CANDIDATE` |
| ARC-012 | `ARC_ITEM_USE_ANIMATION_MS` | 200 | Soup `TargetHud.animation` | Item-use | Длительность выезда | `CANDIDATE` |

The arc primitive is a new Kuruma Blaze3D pipeline (`kuruma:pipeline/sdf_arc`) that packs
radius/thickness in 1/10000 fixed-point UV shorts, sweep in 0.1° shorts and the second RGB color in
the normal attribute. Soup's per-draw uniform shader is therefore replaced by a batched GUI render
state. Soup's `radius` and `thickness` are normalized against half the physical quad size; Kuruma's
quad size is in GUI pixels, so `CrossHair.Ring` passes `roundness × GUI scale` as the radius fraction
and `ringthickness` unchanged, which reproduces Soup's `18 px` box at GUI scale 2. `ARC-005` is a
documented intent: Soup passes cooldown progress directly as degrees, which makes the visual ring
nearly disappear at full charge; Kuruma uses the intended 0..360° sweep.

---

## 4. Анимации

| ID | Константа | Значение | Источник | Использование | Почему нужна | Статус |
|---|---|---|---|---|---|---|
| ANIM-001 | `HOVER_MS` | 200 | AUDIT-RECODE | GUI hover | Тайминг | `CANDIDATE` |
| ANIM-002 | `SELECTION_MS` | 300 | AUDIT-RECODE | GUI selection | Тайминг | `CANDIDATE` |
| ANIM-003 | `CHECKBOX_ALPHA_MS` | 300 | AUDIT-RECODE | Checkbox | Тайминг | `CANDIDATE` |
| ANIM-004 | `CHECKBOX_STENCIL_MS` | 200 | AUDIT-RECODE | Checkbox | Тайминг | `CANDIDATE` |
| ANIM-005 | `SETTING_VISIBILITY_MS` | 350 | AUDIT-RECODE | Settings | Тайминг | `CANDIDATE` |
| ANIM-006 | `WINDOW_SCALE_MS` | 200 | AUDIT-RECODE | Windows | Тайминг | `CANDIDATE` |
| ANIM-007 | `NOTIFICATION_MS` | 300 | AUDIT-RECODE | Notifications | Тайминг | `CANDIDATE` |
| ANIM-008 | `PLAYERINFO_CHAT_HIDE_MS` | 250 | AUDIT-RECODE | PlayerInfo | Тайминг | `CANDIDATE` |

---

## 5. Цвета

Цвета ведутся отдельно в палитрах (`dev.kuruma.api.theme.ThemePalettes`: `DARK`, `LIGHT`, `SOFT_DARK`, `SOFT_LIGHT`, `custom(...)`) и не требуют записи в этот реестр, если они уже зафиксированы в `002__VISUAL_PARITY.md`/палитре. Значения перенесены из Soup `DarkPalette`, `LightPalette`, `SoftDarkPalette`, `SoftLightPalette` и `CustomPalette`. Любой цвет, взятый напрямую из Soup, фиксируется в палитре с комментарием-источником.

### 3.5. TargetHud (Soup `TargetHud` module + `TargetHudRenderer`)

| ID | Константа | Значение | Источник | Использование | Почему нужна | Статус |
|---|---|---|---|---|---|---|
| TARGET-001 | `TARGET_DEFAULT_W` | 100 | Soup `TargetHud.updateDimensionsForStyle` | Default | Ширина панели | `CANDIDATE` |
| TARGET-002 | `TARGET_DEFAULT_H` | 36 | Soup `TargetHud.updateDimensionsForStyle` | Default | Высота панели | `CANDIDATE` |
| TARGET-003 | `TARGET_ROUND_W` | 120 | Soup `TargetHud.updateDimensionsForStyle` | Round | Ширина панели | `CANDIDATE` |
| TARGET-004 | `TARGET_ROUND_H` | 46 | Soup `TargetHud.updateDimensionsForStyle` | Round | Высота панели | `CANDIDATE` |
| TARGET-005 | `TARGET_HEALTH_BAR_WIDTH` | 61 | Soup `TargetHudRenderer.renderStyleZenith` | Default | Ширина полосы HP | `CANDIDATE` |
| TARGET-006 | `TARGET_ROUND_HEALTH_BAR_WIDTH` | 68 | Soup `TargetHudRenderer.renderStyleAres` | Round | Ширина полосы HP | `CANDIDATE` |
| TARGET-007 | `TARGET_HEALTH_ANIMATION_MS` | 150 | Soup `TargetHud.healthAnimation` | HP | Длительность анимации HP | `CANDIDATE` |
| TARGET-008 | `TARGET_ANIMATION_MS` | 200 | Soup `TargetHud` scale animation | Panel | Дефолтная длительность scale/fade | `CANDIDATE` |
| TARGET-009 | `TARGET_LIVE_TIME` | 1.0 | Soup `TargetHud.liveTime` | Retention | Секунды после потери цели | `CANDIDATE` |
| TARGET-010 | `TARGET_BACK_ALPHA` | 0.5 | Soup `TargetHud.backAlpha` | Panel | Прозрачность фона | `CANDIDATE` |
| TARGET-011 | `TARGET_DEFAULT_X` | 10 | Soup `TargetHud` constructor | Position | Левый край | `CANDIDATE` |
| TARGET-012 | `TARGET_DEFAULT_Y` | 40 | Soup `TargetHud` constructor | Position | Верхний край | `CANDIDATE` |
| TARGET-013 | `TARGET_NAME_FONT` | 18 | Soup `Fonts.getSize(18)` | Name | Размер имени | `CANDIDATE` |
| TARGET-014 | `TARGET_DEFAULT_NAME_X` | 34 | Soup `renderStyleZenith` | Default | X имени и HP-бара | `CANDIDATE` |
| TARGET-015 | `TARGET_DEFAULT_FACE_SIZE` | 25 | Soup `renderFace(..., 25)` | Default | Размер головы | `CANDIDATE` |
| TARGET-016 | `TARGET_ROUND_FACE_SIZE` | 40 | Soup `renderFace(..., 40)` | Round | Размер головы | `CANDIDATE` |
| TARGET-017 | `TARGET_HP_FONT` | 14 | Soup `Fonts.getSize(14)` | Default | Размер строки HP | `CANDIDATE` |
| TARGET-018 | `TARGET_ROUND_HP_FONT` | 16 | Soup `Fonts.getSize(16, INTER_BOLD)` | Round | Размер строки HP | `CANDIDATE` |
| TARGET-019 | `TARGET_DEFAULT_BAR_Y` | 27 | Soup `renderStyleZenith` | Default | Y полосы HP | `CANDIDATE` |
| TARGET-020 | `TARGET_ROUND_BAR_Y` | 32 | Soup `renderStyleAres` | Round | Y полосы HP | `CANDIDATE` |
| TARGET-021 | `TARGET_TRACK_COLOR` | `0xFF060712` | Soup `renderStyleZenith` | HP | Цвет фоновой полосы | `CANDIDATE` |
| TARGET-022 | `TARGET_EQUIPMENT_Y` | -13 | Soup `renderArmorStyleZenith` | Equipment | Смещение ряда предметов | `CANDIDATE` |
| TARGET-023 | `TARGET_EQUIPMENT_STEP` | 11 | Soup `renderArmorStyleZenith` | Equipment | Шаг слотов | `CANDIDATE` |
| TARGET-024 | `TARGET_PARTICLE_COUNT` | 7 | Soup `TargetHud.particleCount` | Particles | Дефолтное число частиц | `CANDIDATE` |
| TARGET-025 | `TARGET_PARTICLE_SIZE` | 6 | Soup `TargetHud.particleSize` | Particles | Размер частицы | `CANDIDATE` |
| TARGET-026 | `TARGET_PARTICLE_LIFETIME` | 2.0 | Soup `TargetHud.particleLifetime` | Particles | Время жизни, секунды | `CANDIDATE` |
| TARGET-027 | `TARGET_PARTICLE_MAX_RADIUS` | 50 | Soup `TargetHud.particleMaxRadius` | Particles | Максимальный радиус | `CANDIDATE` |
| TARGET-028 | `TARGET_PARTICLE_SPEED` | 3 | Soup `TargetHud.particleSpeed` | Particles | Базовая скорость | `CANDIDATE` |
| TARGET-029 | `TARGET_3D_MAX_DISTANCE` | 16 | Soup `ProjectionUtil.canSeeEntity` | 3D | Максимальная дистанция | `CANDIDATE` |
| TARGET-030 | `TARGET_3D_HEAD_ANCHOR` | 0.85 | Soup `ProjectionUtil.getAnchorPos` | 3D HEAD | Доля высоты сущности | `CANDIDATE` |
| TARGET-031 | `TARGET_3D_BODY_ANCHOR` | 0.5 | Soup `ProjectionUtil.getAnchorPos` | 3D BODY | Доля высоты сущности | `CANDIDATE` |
| TARGET-032 | `TARGET_3D_FEET_ANCHOR` | 0.1 | Soup `ProjectionUtil.getAnchorPos` | 3D FEET | Смещение от ног | `CANDIDATE` |
| TARGET-033 | `TARGET_EQUIPMENT_ITEM_Y` | `-12.5` | Soup `renderArmorStyleZenith` | Equipment | Y предметов = ряд `-13` + `0.5` | `CANDIDATE` |
| TARGET-034 | `TARGET_NAME_CLIP_WIDTH` | `60` | Soup `renderStyleZenith`/`renderStyleAres` | Name | Scissor только для имени шире 60 px | `CANDIDATE` |
| TARGET-035 | `TARGET_DEFAULT_GLOW_SOFTNESS` | `2.0` (GUI) | Soup `softness(4)` physical | Default | Свечение HP-бара, 4 px → 2 GUI | `CANDIDATE` |
| TARGET-036 | `TARGET_ROUND_GLOW_SOFTNESS` | `5.0` (GUI) | Soup `softness(10)` physical | Round | Свечение HP-бара, 10 px → 5 GUI | `CANDIDATE` |
| TARGET-037 | `TARGET_ROUND_GLOW_EXPAND` | `1` | Soup `barX - 1`, `width + 2` | Round | Round-свечение шире заливки на 1 px | `CANDIDATE` |

The default `Default`/`2D` and `Round`/`2D` paths are implemented with the Soup panel, face, health
and equipment geometry. The live `[Fake]` target and equipment-row references in
`tests/golden/soup-1.21.4/` confirm the panel/face/name/HP/equipment geometry at GUI scale 2; the
equipment item row must use `-12.5` (panel `-13` plus the `0.5` item offset), which was corrected
after the first comparison. Round uses a wider `1 px` HP glow with `5 GUI` softness, while Default
uses no extra glow border and `2 GUI` softness. The name scissor path (`TARGET-034`) is ported but not
exercised by the short `[Fake]` name. The 3D HEAD/BODY projections are golden-verified against Soup:
the HP bar lands on the same screen pixels (`y 223..225` for HEAD, `341..343` for BODY). FEET uses
Soup's `0.1` offset but is not captured at this camera distance. All 18 particle modes are
implemented: textured atlases, random Glyph/Things variants, Cube/Pyramid wireframes and Network2D
links. `Stars` is reference-captured after a fake-player hit and matches Soup's sprite, count, size
and client-color mix; `Cube`, `Pyramid` and `Network2D` are also reference-captured and match their
wireframe/link geometry. The remaining textured variants share the Stars sprite path. The item-use
progress arc is implemented on `sdf_arc`. Particle and Network2D link alpha use Soup's raw
`(int) (alpha × 255)` replacement through `PaletteColor.withAlpha`, while panel fills keep
`ColorUtil.multAlpha`'s rounding. Textured additive masks use white RGB plus luminance alpha, pinned
by `TargetHudParticleAssetsTest`, so the tint is not attenuated twice. Particles and links render
after the panel with only the user scale, matching Soup's `renderParticlesAlways`; the panel's
appear/disappear scale and fade do not transform them. Network2D links pick the nearest eligible
particles first, matching Soup's distance-sorted spatial query and per-node link cap. Cube/Pyramid
vertices, edge tables and projections are shared with Trinket through `HudParticleGeometry`, which
reuses caller-provided buffers instead of allocating per frame. `HudParticleTextures` owns the shared
Bloom/trail identifiers and Glyph/Things name pools so the two HUDs cannot drift, and `HudParticle`
owns the shared Soup particle motion for TargetHud and Trinket. The 3D anchor projection also reuses
its view/rotation/clip vectors and `ScreenPoint` scratch, and lerps the entity position without a
per-frame `Vec3`. `TARGET-001..037` stay `CANDIDATE` until a Soup 1.21.4 pixel diff confirms the exact
geometry and animation curves.

### 3.7. Potions (Soup `Potions` draggable)

| ID | Константа | Значение | Источник | Использование | Почему нужна | Статус |
|---|---|---|---|---|---|---|
| POTION-001 | `POTION_DEFAULT_WIDTH` | 80 | Soup `Potions` constructor | Panel | Минимальная ширина | `CANDIDATE` |
| POTION-002 | `POTION_DEFAULT_HEIGHT` | 23 | Soup `Potions` constructor | Panel | Стартовая высота | `CANDIDATE` |
| POTION-003 | `POTION_HEADER_HEIGHT` | 16 | Soup `drawDraggable` | Header | Высота заголовка | `CANDIDATE` |
| POTION-004 | `POTION_BODY_OFFSET` | 7 | Soup `drawDraggable` | Panel | Отступ без заголовка | `CANDIDATE` |
| POTION-005 | `POTION_ROW_STEP` | 11 | Soup `offset += 11 × anim` | Rows | Шаг строки | `CANDIDATE` |
| POTION-006 | `POTION_PADDING` | 5 | Soup `padding` | Header | Левый отступ заголовка | `CANDIDATE` |
| POTION-007 | `POTION_ICON_SIZE` | 8 | Soup `iconSize` | Header | Размер иконки potion.png | `CANDIDATE` |
| POTION-008 | `POTION_ICON_PADDING` | 4 | Soup `iconPadding` | Header | Правый отступ иконки | `CANDIDATE` |
| POTION-009 | `POTION_EFFECT_ICON_X` | 5 | Soup `getX() + 5` | Rows | X иконки эффекта | `CANDIDATE` |
| POTION-010 | `POTION_EFFECT_ICON_Y` | `centerY - 2` | Soup `(int)centerY - 2` | Rows | Y иконки эффекта | `CANDIDATE` |
| POTION-011 | `POTION_DIVIDER_X` | 14 | Soup `getX() + 14` | Rows | X разделителя | `CANDIDATE` |
| POTION-012 | `POTION_DIVIDER_SIZE` | `0.5 × 7` | Soup `rectangle()` | Rows | Размер разделителя | `CANDIDATE` |
| POTION-013 | `POTION_DIVIDER_ALPHA` | 0.75 | Soup `getOutline(0.75F, 0.5F)` | Rows | Альфа разделителя | `CANDIDATE` |
| POTION-014 | `POTION_TEXT_X` | 18 | Soup `getX() + 18` | Rows | X текста эффекта | `CANDIDATE` |
| POTION-015 | `POTION_TEXT_Y` | `centerY + 1` | Soup `centerY + 1.0F` | Rows | Y текста эффекта | `CANDIDATE` |
| POTION-016 | `POTION_HEADER_FONT` | 15 | Soup `Fonts.getSize(15)` | Header | Размер заголовка | `CANDIDATE` |
| POTION-017 | `POTION_HEADER_TEXT_Y` | 6.5 | Soup `getY() + 6.5F` | Header | Y текста заголовка | `CANDIDATE` |
| POTION-018 | `POTION_ROW_FONT` | 13 | Soup `Fonts.getSize(13)` | Rows | Размер строки | `CANDIDATE` |
| POTION-019 | `POTION_HEADER_FILL_ALPHA` | 0.9 / 0.7 | Soup `getRectDarker(0.9F)` / `getRect(0.7F)` | Header | Заливка (darken on/off) | `CANDIDATE` |
| POTION-020 | `POTION_PANEL_FILL_ALPHA` | 0.7 | Soup `getRect(0.7F)` | Panel | Заливка панели | `CANDIDATE` |
| POTION-021 | `POTION_FADE_MS` | 150 | Soup `DecelerateAnimation().setMs(150)` | Rows | Длительность fade | `CANDIDATE` |
| POTION-022 | `POTION_DEFAULT_X` | 210 | Soup `Potions` constructor | Position | Левый край | `CANDIDATE` |
| POTION-023 | `POTION_DEFAULT_Y` | 10 | Soup `Potions` constructor | Position | Верхний край | `CANDIDATE` |
| POTION-024 | `POTION_BENEFICIAL_COLOR` | `0xFF55FF55` | Soup `-11141291` | Rows | Цвет полезных | `CANDIDATE` |
| POTION-025 | `POTION_HARMFUL_COLOR` | `0xFFFF5555` | Soup `-43691` | Rows | Цвет вредных | `CANDIDATE` |
| POTION-026 | `POTION_BLINK_MS` | 1000 | Soup `MathUtil.blinking(1000.0, 8.0F)` | Rows | Период мигания | `CANDIDATE` |
| POTION-027 | `POTION_BLINK_STEPS` | 8 | Soup `blinking(..., 8.0F)` | Rows | Шаги треугольной волны | `CANDIDATE` |
| POTION-028 | `POTION_BLINK_TICKS` | 120 | Soup `getDuration() <= 120` | Rows | Порог мигания | `CANDIDATE` |
| POTION-029 | `POTION_MAX_MINUTES` | 60 | Soup `mins <= 60` | Duration | Порог `**:**` | `CANDIDATE` |
| POTION-030 | `POTION_ICON_FADE_INDEX` | 8 | Soup `ColorUtil.fade(8)` | Header | Индекс анимации иконки | `CANDIDATE` |

The panel and rows reuse the verified `sdf_panel`/`gui_text`/`GUI_TEXTURED` paths; the
effect icons use `Gui.getMobEffectSprite` with vanilla's `mob_effect` atlas. Soup draws the header
with top-only rounding and the body with bottom-only rounding; Kuruma carries the corner mask in
`UV2.x` and draws the body after the header, so the seam has square corners and a single outline.
`POTION-001..030` stay `CANDIDATE` until a Soup 1.21.4 golden confirms the geometry and blink.

### 3.8. Inventory (Soup `Inventory` draggable)

| ID | Константа | Значение | Источник | Использование | Почему нужна | Статус |
|---|---|---|---|---|---|---|
| INV-001 | `INV_DEFAULT_WIDTH` | 123 | Soup `Inventory` constructor | Panel | Ширина панели | `CANDIDATE` |
| INV-002 | `INV_DEFAULT_HEIGHT` | 60 | Soup `Inventory` constructor | Panel | Стартовая высота | `CANDIDATE` |
| INV-003 | `INV_HEADER_HEIGHT` | 16 | Soup `drawDraggable` | Header | Высота заголовка | `CANDIDATE` |
| INV-004 | `INV_ITEMS_PER_ROW` | 9 | Soup `itemsPerRow` | Grid | Колонок в ряду | `CANDIDATE` |
| INV-005 | `INV_TOTAL_ITEMS` | 27 | Soup `totalItems` | Grid | Слотов 9×3 | `CANDIDATE` |
| INV-006 | `INV_ITEM_STEP` | 13 | Soup `itemSize` | Grid | Шаг слота | `CANDIDATE` |
| INV-007 | `INV_ITEM_PADDING` | 4 | Soup `itemPadding` | Grid | Отступ сетки | `CANDIDATE` |
| INV-008 | `INV_ITEM_SCALE` | 0.5 | Soup `defaultDrawStack(..., 0.5F)` | Grid | Масштаб предмета | `CANDIDATE` |
| INV-009 | `INV_ITEM_OFFSET` | 1 | Soup `translate(x + 1, y + 1)` | Grid | Смещение предмета | `CANDIDATE` |
| INV-010 | `INV_CONTENT_HEIGHT` | 47 | `3 × 13 + 2 × 4` | Panel | Высота контента | `CANDIDATE` |
| INV-011 | `INV_PANEL_HEIGHT` | 63 / 47 | Soup `headerHeight + contentHeight` | Panel | Высота с заголовком/без | `CANDIDATE` |
| INV-012 | `INV_DEFAULT_X` | 390 | Soup `Inventory` constructor | Position | Левый край | `CANDIDATE` |
| INV-013 | `INV_DEFAULT_Y` | 10 | Soup `Inventory` constructor | Position | Верхний край | `CANDIDATE` |
| INV-014 | `INV_SLOT_RANGE` | 9..35 | Soup `IntStream.range(9, 36)` | Grid | Слоты основной инвентарной сетки | `CANDIDATE` |
| INV-015 | `INV_HEADER_FILL_ALPHA` | 0.9 / 0.7 | Soup `getRectDarker(0.9F)` / `getRect(0.7F)` | Header | Заливка (darken on/off) | `CANDIDATE` |
| INV-016 | `INV_PANEL_FILL_ALPHA` | 0.7 | Soup `getRect(0.7F)` | Panel | Заливка панели | `CANDIDATE` |
| INV-017 | `INV_PADDING` | 5 | Soup `padding` | Header | Левый отступ заголовка | `CANDIDATE` |
| INV-018 | `INV_ICON_SIZE` | 8 | Soup `iconSize` | Header | Размер иконки inv.png | `CANDIDATE` |
| INV-019 | `INV_ICON_PADDING` | 4 | Soup `iconPadding` | Header | Правый отступ иконки | `CANDIDATE` |
| INV-020 | `INV_ICON_FADE_INDEX` | 8 | Soup `ColorUtil.fade(8)` | Header | Индекс анимации иконки | `CANDIDATE` |

The 27 slots are the main inventory (`container.9..35`), not the hotbar; empty stacks keep their grid
cell and are skipped in the draw loop. The header uses top-only corners and the body bottom-only
corners; the body is drawn after the header, matching Soup's square seam. `INV-001..020` stay
`CANDIDATE` until a Soup 1.21.4 golden confirms the grid offsets and item scale.

### 3.9. ScoreBoard (Soup `ScoreBoard` draggable)

| ID | Константа | Значение | Источник | Использование | Почему нужна | Статус |
|---|---|---|---|---|---|---|
| SCORE-001 | `SCORE_MIN_WIDTH` | 100 | Soup `drawDraggable` | Panel | Минимальная ширина | `CANDIDATE` |
| SCORE-002 | `SCORE_HEADER_HEIGHT` | 14 | Soup `headerHeight` | Header | Высота заголовка | `CANDIDATE` |
| SCORE-003 | `SCORE_PADDING` | 3 | Soup `padding` | Panel | Отступ контента | `CANDIDATE` |
| SCORE-004 | `SCORE_ROW_STEP` | 9 | Soup font line advance (`glyphHeight 20 -> (20 - 2) / 2`) | Rows | Шаг строки | `CANDIDATE` |
| SCORE-005 | `SCORE_WIDTH_PADDING` | 7 | `padding × 2 + 1` | Panel | Добавка к ширине текста | `CANDIDATE` |
| SCORE-006 | `SCORE_FONT` | 16 Inter Bold | Soup `Fonts.getSize(16)` (default `INTER_BOLD`) | Text | Размер и начертание заголовка/строк | `CANDIDATE` |
| SCORE-007 | `SCORE_HEADER_TEXT_Y` | 4.5 | Soup `getY() + padding + 1.5F` | Header | Y заголовка | `CANDIDATE` |
| SCORE-008 | `SCORE_HEADER_FILL_ALPHA` | 0.9 / 0.7 | Soup `getRectDarker(0.9F)` / `getRect(0.7F)` | Header | Заливка (darken on/off) | `CANDIDATE` |
| SCORE-009 | `SCORE_PANEL_FILL_ALPHA` | 0.7 | Soup `getRect(0.7F)` | Panel | Заливка панели | `CANDIDATE` |
| SCORE-010 | `SCORE_DEFAULT_X` | 10 | Soup `ScoreBoard` constructor | Position | Левый край | `CANDIDATE` |
| SCORE-011 | `SCORE_DEFAULT_Y` | 100 | Soup `ScoreBoard` constructor | Position | Верхний край | `CANDIDATE` |
| SCORE-012 | `SCORE_DEFAULT_HEIGHT` | 120 | Soup `ScoreBoard` constructor | Panel | Стартовая высота | `CANDIDATE` |
| SCORE-013 | `SCORE_SORT_SCORE` | descending | Soup `comparing(score).reversed()` | Rows | Порядок по очкам | `CANDIDATE` |
| SCORE-014 | `SCORE_SORT_NAME` | case-insensitive asc | Soup `thenComparing(name)` | Rows | Порядок при равенстве | `CANDIDATE` |
| SCORE-015 | `SCORE_RIGHT_PIN_HALF` | `x > guiWidth / 2` | Soup `drawDraggable` | Position | Прижатие правого края | `CANDIDATE` |
| SCORE-016 | `SPAN_SOURCE` | `Component.toFlatList(Style.EMPTY)`; explicit ARGB + bold per span | Kuruma `ScoreBoardSpans` | Rows | Per-span styles | `CANDIDATE` |
| SCORE-017 | `SPAN_MERGE` | adjacent spans with the same color/bold are merged | Kuruma `ScoreBoardSpans` | Rows | Fewer draw calls | `CANDIDATE` |
| SCORE-018 | `SCORE_CONTENT_LINE_HEIGHT` | 9.26 | Soup `font.getStringHeight(text) / 2.16F` | Body | Высота тела на строку | `CANDIDATE` |
| SCORE-019 | `SCORE_PANEL_SPLIT` | header top-only, body bottom-only | Soup `round(4,0,4,0)` / `round(0,4,0,4)` | Panel | Square seam corners | `CANDIDATE` |

Soup reads `DisplaySlot.SIDEBAR`, decorates each owner with `PlayerTeam.formatNameForTeam`, draws no
score values and hides the vanilla sidebar while the module is enabled. Kuruma mirrors this with
`Scoreboard.getDisplayObjective`/`listPlayerScores`/`getPlayersTeam`, a cached tick-time row list and
a narrow `GuiMixin` cancellation driven by `VanillaHudElement.SCOREBOARD`. Components are flattened
with inherited styles, so explicit prefix/suffix colors and bold survive; unstyled spans fall back to
the team color. Italic/underline/strikethrough are not rendered by the current Kuruma font atlas.
The header is drawn first with top-only corners, then the body with bottom-only corners, matching
Soup's draw order. `SCORE-001..019` stay `CANDIDATE` until a Soup 1.21.4 golden confirms the
width/height metrics and line baseline.

### 3.10. PlayerInfo (Soup `PlayerInfo` draggable)

| ID | Константа | Значение | Источник | Использование | Почему нужна | Статус |
|---|---|---|---|---|---|---|
| PFI-001 | `PFI_FONT` | 15 | Soup `Fonts.getSize(15)` | Text | Размер значений | `CANDIDATE` |
| PFI-002 | `PFI_ICON_SIZE` | 8 | Soup `iconSize` | Icons | Размер иконок | `CANDIDATE` |
| PFI-003 | `PFI_ICON_OFFSET` | 10 | `iconSize + 2` | Text | Смещение текста от иконки | `CANDIDATE` |
| PFI-004 | `PFI_ICON_X_OFFSET` | -1 | Soup `xIconOffset` | Icons | Смещение иконки | `CANDIDATE` |
| PFI-005 | `PFI_ICON_Y_OFFSET` | 4 | Soup `yIconOffset` | Icons | Смещение иконки | `CANDIDATE` |
| PFI-006 | `PFI_TEXT_Y` | 6.5 | Soup `font.drawString(..., y + 6.5F)` | Text | Базовая линия | `CANDIDATE` |
| PFI-007 | `PFI_PADDING` | 5 | Soup `padding` | Layout | Отступ контента | `CANDIDATE` |
| PFI-008 | `PFI_LINE_HEIGHT` | 16 | Soup `lineHeight` | Layout | Высота строки/панели | `CANDIDATE` |
| PFI-009 | `PFI_LINE_GAP` | 4 | Soup `lineGap` | Layout | Зазор между строками | `CANDIDATE` |
| PFI-010 | `PFI_MONO_SEPARATOR` | 10 | Soup `separatorSpacing` | Mono | Зазор под разделитель | `CANDIDATE` |
| PFI-011 | `PFI_SPLIT_GAP` | 4 | Soup `componentGap` | Split | Зазор между панелями | `CANDIDATE` |
| PFI-012 | `PFI_MAX_LINE_WIDTH` | 300 | Soup `maxWidth` | Layout | Порог переноса | `CANDIDATE` |
| PFI-013 | `PFI_VERTICAL_GAP` | 2 | Soup `lineGap` | Vertical | Зазор без общей панели | `CANDIDATE` |
| PFI-014 | `PFI_VERTICAL_GAP_MONO_BG` | -6 | Soup `lineGap` | Vertical Mono | Слияние строк в панель | `CANDIDATE` |
| PFI-015 | `PFI_CHAT_OFFSET` | -13 | Soup chat offset | Vertical | Сдвиг при открытом чате | `CANDIDATE` |
| PFI-016 | `PFI_CHAT_ANIMATION_MS` | 250 | Soup `chatHideAnimation` | Vertical | Длительность fade | `CANDIDATE` |
| PFI-017 | `PFI_HORIZONTAL_Y_OFFSET` | 24 | Soup `getScaledHeight() - 24` | Horizontal | Нижний якорь | `CANDIDATE` |
| PFI-018 | `PFI_VERTICAL_BOTTOM_OFFSET` | 5 | Soup `getScaledHeight() - totalHeight - 5` | Vertical | Нижний якорь | `CANDIDATE` |
| PFI-019 | `PFI_X` | 3 | Soup `PlayerInfo` constructor | Position | Фиксированный X | `CANDIDATE` |
| PFI-020 | `PFI_SEPARATOR_SIZE` | `0.5 × 8` | Soup `rectangle()` | Mono | Размер разделителя | `CANDIDATE` |
| PFI-021 | `PFI_ROUND_PRECISION` | 0.1 | Soup `MathUtil.round(value, 0.1F)` | BPS/TPS | Округление значений | `CANDIDATE` |
| PFI-022 | `PFI_TPS_PACKET_WINDOW` | 1 s / 20 ticks | `WorldTimeUpdateS2CPacket` cadence | TPS | Окно измерения | `CANDIDATE` |
| PFI-023 | `PFI_MAX_TPS` | 20 | Soup `ServerUtil` | TPS | Верхняя граница | `CANDIDATE` |

BPS is `sqrt(dx² + dy² + dz²) × 20` using the player's per-tick position delta; XYZ is the block
position; TPS eases towards the shared `ServerTpsService` value, which Kuruma measures from the
vanilla time-packet cadence (`ClientPacketListenerMixin` + `ServerTpsServiceImpl`). The render loop
caches strings and target widths, eases component widths with the render partial tick and reuses
fixed arrays for enabled components and line grouping. `PFI-001..023` stay `CANDIDATE` until a Soup
1.21.4 golden confirms the line baselines and vertical chat behavior.

### 3.11. BossBars (Soup `BossBars` draggable)

| ID | Константа | Значение | Источник | Использование | Почему нужна | Статус |
|---|---|---|---|---|---|---|
| BOSS-001 | `BOSS_WIDTH` | 156 | Soup `width` | Bar | Ширина бара | `CANDIDATE` |
| BOSS-002 | `BOSS_HEIGHT` | 3.5 | Soup `height` | Bar | Высота бара | `CANDIDATE` |
| BOSS-003 | `BOSS_RADIUS` | 1.75 | Soup `round(1.75F)` | Bar | Радиус скругления | `CANDIDATE` |
| BOSS-004 | `BOSS_NAME_Y` | 10 | Soup `y = 10` | Bar | Y имени первой строки | `CANDIDATE` |
| BOSS-005 | `BOSS_BAR_Y_OFFSET` | 10 | Soup `y + 10` | Bar | Смещение бара от имени | `CANDIDATE` |
| BOSS-006 | `BOSS_ROW_STEP` | 22 | Soup `y += 22` | Bar | Шаг строк | `CANDIDATE` |
| BOSS-007 | `BOSS_NAME_FONT` | 18 | Soup `Fonts.getSize(18)` | Name | Размер имени | `CANDIDATE` |
| BOSS-008 | `BOSS_TRACK_ALPHA` | 0.8 | Soup `getRect(0.8F)` | Bar | Заливка трека | `CANDIDATE` |
| BOSS-009 | `BOSS_COLOR_ALPHA` | 0.2 | Soup `multAlpha(color, 0.2F)` | Bar | Цветовая вуаль | `CANDIDATE` |
| BOSS-010 | `BOSS_PROGRESS_ALPHA` | 0.8 | Soup `multAlpha(color, 0.8F)` | Bar | Заливка прогресса | `CANDIDATE` |
| BOSS-011 | `BOSS_COLOR_PINK` | `0xFF5AB4` | Soup `Color(0xFF5AB4)` | Bar | Цвет PINK | `CANDIDATE` |
| BOSS-012 | `BOSS_COLOR_PURPLE` | `0x813CFF` | Soup `Color(0x813CFF)` | Bar | Цвет PURPLE | `CANDIDATE` |
| BOSS-013 | `BOSS_COLOR_RED` | `0xFF3737` | Soup `Color(0xFF3737)` | Bar | Цвет RED | `CANDIDATE` |
| BOSS-014 | `BOSS_COLOR_BLUE` | `0x00A0FF` | Soup `Color(0x00A0FF)` | Bar | Цвет BLUE | `CANDIDATE` |
| BOSS-015 | `BOSS_COLOR_GREEN` | `0x55FF55` | Soup `Color(0x55FF55)` | Bar | Цвет GREEN | `CANDIDATE` |
| BOSS-016 | `BOSS_DEFAULT_COLOR` | `BossBarColor.getFormatting()` | Soup `getTextFormat().getColorValue()` | Bar | YELLOW/WHITE fallback | `CANDIDATE` |
| BOSS-018 | `BOSS_NAME_STYLE` | 18 Inter Bold | Soup `Fonts.getSize(18)` | Name | Начертание имени | `CANDIDATE` |
| BOSS-017 | `BOSS_API_RADIUS` | 2 | Kuruma integer SDF radius | Bar | Округление 1.75 до int | `CANDIDATE` |

Soup's `BossBars` uses its own five-color table instead of vanilla colors; Kuruma keeps the same
named mapping (PINK `0xFF5AB4`, PURPLE `0x813CFF`, RED `0xFF3737`, BLUE `0x00A0FF`, GREEN `0x55FF55`).
YELLOW and WHITE use the modern `BossBarColor.getFormatting()` RGB. Soup draws the growing fill with per-corner radii (left cap
rounded, right edge flat); Kuruma's integer SDF rect rounds both ends and overlays a 1.75 px solid
cap on the right edge while progress is below 100%. The live event map is exposed by the hooks
`BossBarHudMixin` implementing `BossBarSource`; `BOSS-001..018` stay `CANDIDATE` until a Soup 1.21.4
golden confirms the row geometry.

### 3.12. NoFire (Soup `NoFire` module)

| ID | Константа | Значение | Источник | Использование | Почему нужна | Статус |
|---|---|---|---|---|---|---|
| FIRE-001 | `FIRE_HIDE_DEFAULT` | false | Soup `hideFire` | Setting | Скрывать огонь | `CANDIDATE` |
| FIRE-002 | `FIRE_Y_OFFSET_DEFAULT` | -0.2 | Soup `yOffset` | Fire | Смещение оверлея | `CANDIDATE` |
| FIRE-003 | `FIRE_Y_OFFSET_RANGE` | -0.5..0.0 | Soup `range(-0.5F, 0.0F)` | Setting | Границы слайдера | `CANDIDATE` |
| FIRE-004 | `FIRE_ALPHA_DEFAULT` | 0.5 | Soup `fireAlpha` | Fire | Прозрачность | `CANDIDATE` |
| FIRE-005 | `FIRE_ALPHA_RANGE` | 0.0..1.0 | Soup `range(0.0F, 1.0F)` | Setting | Границы слайдера | `CANDIDATE` |
| FIRE-006 | `FIRE_VANILLA_ALPHA` | 0.9 | Vanilla `renderFire` quad alpha | Fire | Значение при выключенной фиче | `CANDIDATE` |
| FIRE-007 | `FIRE_TRANSLATE_ORDINAL` | 0 | Soup mixin `ordinal = 0` | Fire | Инъекция Y-сдвига | `CANDIDATE` |
| FIRE-008 | `FIRE_SLIDER_VISIBILITY` | `!hideFire` | Soup `visible(...)` | Setting | Слайдеры скрыты при hide | `CANDIDATE` |

The feature publishes `active/hidden/yOffset/alpha` to `FireOverlayService` every client tick;
`ScreenEffectRendererMixin` cancels `renderFire` for the hidden path, injects the extra translate
after the first `PoseStack.translate`, and redirects the quad `setColor` alpha. On disable the
service resets so the vanilla 0.9 alpha and zero offset return. The dedicated-server overlay is
server-authoritative, so the golden harness keeps the player inside a fire block in creative mode
(no hurt-camera shake) with `vanilla_particles MINIMAL` and a static stone backdrop. Two runs
matched with 0 differing pixels for `current-hud/nofire-off.png` and `current-hud/nofire-hidden.png`;
`nofire-default.png` is animation-dependent because the half-alpha overlay exposes the animated fire
block underneath it. `FIRE-001..008` stay `CANDIDATE` until a Soup 1.21.4 pixel diff; the Soup
`1.21.4` reference `tests/golden/soup-1.21.4/nofire.png` confirms the default `-0.2` placement and
`0.5` alpha qualitatively.

### 3.13. Icons (Soup `Icons` module)

| ID | Константа | Значение | Источник | Использование | Почему нужна | Статус |
|---|---|---|---|---|---|---|
| ICONS-001 | `ICONS_SHOW_DEFAULT` | true | Soup `showIcons` | Settings | Показывать иконки | `CANDIDATE` |
| ICONS-002 | `ICONS_COLORED_DEFAULT` | true | Soup `coloredIcons` | Settings | Цветные иконки | `CANDIDATE` |
| ICONS-003 | `ICONS_GRADIENT_DEFAULT` | true | Soup `iconGradient` | Settings | Анимированный градиент | `CANDIDATE` |
| ICONS-004 | `ICONS_GRADIENT_INDEX` | 8 | Soup `ColorUtil.fade(8)` | Icons | Фаза градиента | `CANDIDATE` |
| ICONS-005 | `ICONS_TEXT_FALLBACK` | theme text | Soup `ColorUtil.getText()` | Icons | Цвет без colored icons | `CANDIDATE` |
| ICONS-006 | `ICONS_CLIENT_COLOR` | theme primary | Soup `ColorUtil.getClientColor()` | Icons | Цвет без градиента | `CANDIDATE` |
| ICONS-007 | `ICONS_SETTINGS_ONLY` | no element | Soup `Icons` module | Feature | Настройки без HUD | `CANDIDATE` |

Soup consumes the `Icons` settings directly from other draggables, independent of the module's
enable state. Kuruma mirrors this with a shared `IconStyle` object owned by `IconsFeature`: Watermark
component icons (visibility, width offset and tint), Potions/Inventory header icons (tint only, as in
Soup) and PlayerInfo component icons (visibility and tint) read the same values. The Watermark
client-icon art keeps its own animated gradient and is not governed by these settings.
`ICONS-001..007` stay `CANDIDATE` until a Soup 1.21.4 golden confirms the tint phase and show/hide
layout deltas.

### 3.14. Consumable (Soup `Consumable` draggable)

| ID | Константа | Значение | Источник | Использование | Почему нужна | Статус |
|---|---|---|---|---|---|---|
| CONS-001 | `CONSUMABLE_DEFAULT_X` | 400 | Soup constructor | Position | Левый край | `CANDIDATE` |
| CONS-002 | `CONSUMABLE_DEFAULT_Y` | 200 | Soup constructor | Position | Верхний край | `CANDIDATE` |
| CONS-003 | `CONSUMABLE_DEFAULT_WIDTH` | 140 | Soup constructor | Panel | Стартовая ширина | `CANDIDATE` |
| CONS-004 | `CONSUMABLE_DEFAULT_HEIGHT` | 80 | Soup constructor | Panel | Стартовая высота | `CANDIDATE` |
| CONS-005 | `CONSUMABLE_PADDING` | 3 | Soup `padding` | Layout | Отступ сетки | `CANDIDATE` |
| CONS-006 | `CONSUMABLE_ITEM_SIZE` | `16 × scale + 2` | Soup `itemSize` | Layout | Шаг ячейки | `CANDIDATE` |
| CONS-007 | `CONSUMABLE_SCALE_DEFAULT` | 1.0 | Soup `scale` | Setting | Масштаб | `CANDIDATE` |
| CONS-008 | `CONSUMABLE_SCALE_RANGE` | 0.5..2.0 | Soup `range` | Setting | Границы слайдера | `CANDIDATE` |
| CONS-009 | `CONSUMABLE_LAYOUT_DEFAULT` | Line | Soup `layout` | Layout | Линейный режим | `CANDIDATE` |
| CONS-010 | `CONSUMABLE_SHOW_COUNT_DEFAULT` | true | Soup `showCount` | Items | Оверлей количества | `CANDIDATE` |
| CONS-011 | `CONSUMABLE_BACKGROUND_DEFAULT` | true | Soup `showBackground` | Panel | Фон панели | `CANDIDATE` |
| CONS-012 | `CONSUMABLE_TABLE_COLUMNS` | `ceil(sqrt(n))` | Soup `Table` | Layout | Колонки таблицы | `CANDIDATE` |
| CONS-013 | `CONSUMABLE_DEFAULT_ITEMS` | 4 | Soup `selected(...)` | Settings | Golden/Enchanted/Totem/Pearl | `CANDIDATE` |
| CONS-014 | `CONSUMABLE_ITEM_TYPES` | 13 | Soup `value(...)` | Settings | Полный список типов | `CANDIDATE` |
| CONS-015 | `CONSUMABLE_COUNT_SOURCE` | inventory 0..size | Soup `countItem` | Counts | Сумма count по слотам | `CANDIDATE` |

Counts are summed across the full player inventory each client tick; a ready `ItemStack` per visible
type is cached so the render loop only performs item draws. `Line` uses one row, `Column` one column
and `Table` a `ceil(sqrt(n))` grid. Soup's item names are exposed through Kuruma translation keys so
the multi-select renders localized labels. `CONS-001..015` stay `CANDIDATE` until a Soup 1.21.4
golden confirms the cell offsets and scaled decorations.

### 3.15. CoolDowns (Soup `CoolDowns` draggable)

| ID | Константа | Значение | Источник | Использование | Почему нужна | Статус |
|---|---|---|---|---|---|---|
| COOL-001 | `COOLDOWNS_DEFAULT_X` | 120 | Soup constructor | Position | Левый край | `CANDIDATE` |
| COOL-002 | `COOLDOWNS_DEFAULT_Y` | 10 | Soup constructor | Position | Верхний край | `CANDIDATE` |
| COOL-003 | `COOLDOWNS_DEFAULT_WIDTH` | 80 | Soup constructor | Panel | Минимальная ширина | `CANDIDATE` |
| COOL-004 | `COOLDOWNS_DEFAULT_HEIGHT` | 23 | Soup constructor | Panel | Стартовая высота | `CANDIDATE` |
| COOL-005 | `COOLDOWNS_HEADER_HEIGHT` | 16 | Soup `headerHeight` | Header | Высота заголовка | `CANDIDATE` |
| COOL-006 | `COOLDOWNS_ROW_STEP` | 11 | Soup `offset += 11 × anim` | Rows | Шаг строки | `CANDIDATE` |
| COOL-007 | `COOLDOWNS_FONT` | 13 | Soup `Fonts.getSize(13)` | Rows | Размер строки | `CANDIDATE` |
| COOL-008 | `COOLDOWNS_HEADER_FONT` | 15 | Soup `Fonts.getSize(15)` | Header | Размер заголовка | `CANDIDATE` |
| COOL-009 | `COOLDOWNS_PADDING` | 5 | Soup `padding` | Panel | Отступ контента | `CANDIDATE` |
| COOL-010 | `COOLDOWNS_ITEM_X` | 4 | Soup `getX() + 4` | Rows | X иконки предмета | `CANDIDATE` |
| COOL-011 | `COOLDOWNS_ITEM_SCALE` | 0.5 | Soup `defaultDrawStack(..., 0.5F)` | Rows | Масштаб иконки | `CANDIDATE` |
| COOL-012 | `COOLDOWNS_DIVIDER` | `0.5 × 6` at x 15 | Soup `rectangle()` | Rows | Разделитель | `CANDIDATE` |
| COOL-013 | `COOLDOWNS_TEXT_X` | 18 | Soup `getX() + 18` | Rows | X имени | `CANDIDATE` |
| COOL-014 | `COOLDOWNS_WIDTH_EXTRA` | 30 | Soup `width(...) + 30` | Panel | Добавка к ширине | `CANDIDATE` |
| COOL-015 | `COOLDOWNS_FADE_MS` | 150 | Soup `DecelerateAnimation().setMs(150)` | Rows | Длительность fade | `CANDIDATE` |
| COOL-016 | `COOLDOWNS_BLINK_SECONDS` | 5 | Soup `time <= 5` | Rows | Порог мигания | `CANDIDATE` |
| COOL-017 | `COOLDOWNS_BLINK_COLOR` | `0xFF55FF55` | Soup `-11141291` | Rows | Цвет мигания | `CANDIDATE` |
| COOL-018 | `COOLDOWNS_BLINK_WAVE` | 1000 ms / 8 steps | Soup `MathUtil.blinking` | Rows | Форма мигания | `CANDIDATE` |
| COOL-019 | `COOLDOWNS_DURATION_FORMAT` | `m:SS` | Soup `StringUtil.getDuration` | Rows | Формат таймера | `CANDIDATE` |
| COOL-020 | `COOLDOWNS_FEED_LIMIT` | 64 | Kuruma queue implementation | Feed | Ограничение очереди | `CANDIDATE` |

Modern `ClientboundCooldownPacket` carries a cooldown group and a tick duration instead of an item.
`ClientPacketListenerMixin` forwards each packet to `CooldownFeedServiceImpl`; the feature resolves
the group against the main hand, off hand and full inventory through
`ItemCooldowns.getCooldownGroup`. Rows are retired when a newer packet replaces the same group and
fade even while the group is still cooling; rows otherwise live while
`ItemCooldowns.isOnCooldown(stack)` reports true. `COOL-001..020` stay `CANDIDATE` until a Soup
1.21.4 golden confirms the item offsets and blink phase.

### 3.16. ItemOverlay (Soup `ItemOverlay` module)

| ID | Константа | Значение | Источник | Использование | Почему нужна | Статус |
|---|---|---|---|---|---|---|
| IOV-001 | `ENABLE_ITEM_SCALE_DEFAULT` | `false` | Soup `enableItemScale` | Settings | Масштаб выключен | `CANDIDATE` |
| IOV-002 | `ITEM_SCALE_DEFAULT` | `1.0` in `[0.5, 2.0]` | Soup `itemScale` | Settings | Масштаб предметов | `CANDIDATE` |
| IOV-003 | `CUSTOM_DURABILITY_BAR_DEFAULT` | `true` | Soup `customDurabilityBar` | Settings | Своя полоса прочности | `CANDIDATE` |
| IOV-004 | `DURABILITY_BAR_SHADOW_DEFAULT` | `true` | Soup `durabilityBarShadow` | Settings | Чёрная подложка | `CANDIDATE` |
| IOV-005 | `BAR_COLOR_MODE_DEFAULT` | `Sync` | Soup `barColorMode` | Settings | Цвет из темы | `CANDIDATE` |
| IOV-006 | `BAR_COLOR_COUNT_DEFAULT` | `Solo` | Soup `customBarColorsCount` | Settings | Один цвет по умолчанию | `CANDIDATE` |
| IOV-007 | `BAR_GRADIENT_DEFAULTS` | `0xFFE91E63`, `0xFF3574F0`, `0xFF9B59B6`, `0xFFF9C12B` | Soup `customBarColors` | Settings | Пресет градиента | `CANDIDATE` |
| IOV-008 | `BAR_COLOR_ANIMATION_DEFAULT` | `Wave` | Soup `barColorAnimation` | Settings | Анимация градиента | `CANDIDATE` |
| IOV-009 | `CUSTOM_STACK_COUNT_DEFAULT` | `true` | Soup `customStackCount` | Settings | Свой счётчик | `CANDIDATE` |
| IOV-010 | `USE_CUSTOM_FONT_DEFAULT` | `true` | Soup `useCustomFont` | Settings | Шрифт счётчика | `CANDIDATE` |
| IOV-011 | `ADD_PREFIX_DEFAULT` | `true` | Soup `addPrefix` | Settings | Префикс `x` | `CANDIDATE` |
| IOV-012 | `CUSTOM_COLOR_DEFAULT` | `false` | Soup `enableCustomColor` | Settings | Цвет счётчика из темы | `CANDIDATE` |
| IOV-013 | `STACK_COUNT_COLOR_DEFAULT` | `0xFFFFFFFF` | Soup `stackCountColor` | Settings | Белый цвет | `CANDIDATE` |
| IOV-014 | `CUSTOM_COOLDOWN_DEFAULT` | `true` | Soup `customCooldown` | Settings | Свой кулдаун | `CANDIDATE` |
| IOV-015 | `COOLDOWN_STYLE_DEFAULT` | `Bar` | Soup `cooldownStyle` | Settings | Полоса по умолчанию | `CANDIDATE` |
| IOV-016 | `SHOW_COOLDOWN_NUMBER_DEFAULT` | `false` | Soup `showCooldownNumber` | Settings | Число выключено | `CANDIDATE` |
| IOV-017 | `COOLDOWN_COLOR_MODE_DEFAULT` | `Sync` | Soup `cooldownColorMode` | Settings | Цвет из темы | `CANDIDATE` |
| IOV-018 | `COOLDOWN_COLOR_DEFAULT` | `0xFFFFFFFF` | Soup `cooldownColor` | Settings | Белый цвет | `CANDIDATE` |
| IOV-019 | `COOLDOWN_ALPHA_DEFAULT` | `0.5` in `[0, 1]` | Soup `cooldownAlpha` | Settings | Полупрозрачный оверлей | `CANDIDATE` |
| IOV-020 | `BAR_GEOMETRY` | x+2, y+13, 13×1; shadow 13×2 | Soup `renderItemBar` | Durability | Геометрия полосы | `CANDIDATE` |
| IOV-021 | `COUNT_GEOMETRY` | size 18, x+17−width, y+10 custom / y+9 vanilla | Soup `renderStackCount` | Stack count | Позиция счётчика | `CANDIDATE` |
| IOV-022 | `COOLDOWN_RING` | x−2, y−2, 20×20, radius 0.27, thickness 0.25 | Soup `renderCooldownRing` | Cooldown | Геометрия кольца | `CANDIDATE` |
| IOV-023 | `COOLDOWN_BAR` | 16×16, bottom-anchored, y-scale = progress | Soup `renderCooldownBar` | Cooldown | Геометрия полосы | `CANDIDATE` |
| IOV-024 | `COOLDOWN_NUMBER` | size 14, x+8 centred, y+8 | Soup `renderCooldownNumber` | Cooldown | Позиция числа | `CANDIDATE` |
| IOV-025 | `WAVE_TIMING` | 8 ms per step (2 colors), 10 ms per step (3–4 colors) | Soup `getWaveColor` | Durability | Скорость волны | `CANDIDATE` |
| IOV-026 | `MIN_VISIBLE_PROGRESS` | `0.01` | Soup `renderCooldown*` | Cooldown | Порог отрисовки | `CANDIDATE` |

`ItemOverlayService` is registered by the HUD provider and resolved by `KurumaCore`; the
`GuiGraphicsMixin` hooks the private core `renderItem`, `renderItemBar`, `renderItemCount` and
`renderItemCooldown` methods of 1.21.11. The item scale wraps the single item-draw method exactly
once; custom bar/count/cooldown paths cancel only the matching vanilla decoration. `IOV-001..026`
stay `CANDIDATE` until a Soup 1.21.4 golden confirms the offsets and wave phase.

### 3.17. Fog (Soup `Fog` module)

| ID | Константа | Значение | Источник | Использование | Почему нужна | Статус |
|---|---|---|---|---|---|---|
| FOG-001 | `FOG_DISTANCE_DEFAULT` | `100` in `[20, 200]` | Soup `fogdistance` | Settings | Дальность тумана | `CANDIDATE` |
| FOG-002 | `CUSTOM_FOG_COLOR_DEFAULT` | `false` | Soup `customfogcolor` | Settings | Цвет из темы | `CANDIDATE` |
| FOG-003 | `FOG_COLOR_DEFAULT` | `0xFFD97757` | Soup `fogcolor` | Settings | Тёплый пресет | `CANDIDATE` |
| FOG-004 | `CUSTOM_FOG_START` | `2.0` | Soup `new Fog(2.0F, distance, SPHERE, ...)` | Terrain fog | Начало тумана | `CANDIDATE` |
| FOG-005 | `CUSTOM_FOG_SHAPE` | sphere | Soup `FogShape.SPHERE` | Terrain fog | Сферическая дистанция | `CANDIDATE` |
| FOG-006 | `RENDER_DISTANCE_FOG` | disabled while active | Soup replaces terrain `Fog` | Terrain fog | Убирает цилиндрический слой | `CANDIDATE` |
| FOG-007 | `SKY_CLOUD_ENDS` | vanilla | Soup `FOG_TERRAIN` only | Sky/clouds | Дальность неба/облаков | `CANDIDATE` |
| FOG-008 | `FOG_COLOR_SOURCE` | theme primary or custom | Soup `ColorUtil.getClientColor()` | Terrain fog | Цвет тумана | `CANDIDATE` |
| FOG-009 | `FOG_GATING` | atmospheric only | Soup `shouldntApplyCustomFog` | Terrain fog | Вода/лава/порошок/слепота/тьма | `CANDIDATE` |
| FOG-010 | `FOG_PUBLISH` | enable + each tick | Kuruma lifecycle | Service | Обновление состояния | `CANDIDATE` |
| FOG-011 | `FOG_DISTANCE_CLAMP` | `[20, 200]` | Kuruma service | Service | Защита uniform | `CANDIDATE` |
| FOG-012 | `FOG_COLOR_COMPONENTS` | `channel / 255.0` | Soup `ColorUtil.*f` | Terrain fog | ARGB → Vector4f | `CANDIDATE` |

Soup 1.21.4 exposes `BackgroundRenderer.getFogColor`/`applyFog`; 1.21.11 builds one `FogData` and
uploads it through `FogRenderer.updateBuffer`. Kuruma's `@ModifyArgs` handler edits the color and
the environmental/render-distance ends directly, so the shared fog color reaches terrain, sky and
cloud fog exactly as Soup's single color vector did. `FOG-001..012` stay `CANDIDATE` until a Soup
1.21.4 golden confirms the sky tint and the 2-block start.

### 3.18. AspectRatio (Soup `AspectRatio` module)

| ID | Константа | Значение | Источник | Использование | Почему нужна | Статус |
|---|---|---|---|---|---|---|
| AR-001 | `USE_PRESET_DEFAULT` | `false` | Soup `usepreset` | Settings | Кастомный factor по умолчанию | `CANDIDATE` |
| AR-002 | `PRESET_DEFAULT` | `16:9` | Soup `preset` | Settings | Пресет по умолчанию | `CANDIDATE` |
| AR-003 | `FACTOR_DEFAULT` | `1.0` in `[0.5, 1.5]` | Soup `factor` | Settings | Кастомный aspect | `CANDIDATE` |
| AR-004 | `PRESET_16_9` | `1.7777778` | Soup `getRatio` | Projection | 16:9 | `CANDIDATE` |
| AR-005 | `PRESET_5_4` | `1.25` | Soup `getRatio` | Projection | 5:4 | `CANDIDATE` |
| AR-006 | `PRESET_4_3` | `1.3333334` | Soup `getRatio` | Projection | 4:3 | `CANDIDATE` |
| AR-007 | `PRESET_21_9` | `2.3333333` | Soup `getRatio` | Projection | 21:9 | `CANDIDATE` |
| AR-008 | `RATIO_SOURCE` | preset or factor | Soup `getRatio` | Projection | Выбор значения | `CANDIDATE` |
| AR-009 | `PROJECTION_ELEMENT` | `m00 = m11 / ratio` | Soup perspective rebuild | Projection | Смена горизонтального FOV | `CANDIDATE` |
| AR-010 | `PROJECTION_PRESERVE` | near `0.05`, far `getDepthFar()` | Vanilla 1.21.11 | Projection | Сохранить глубину | `CANDIDATE` |
| AR-011 | `ZOOM_HANDLING` | none on 1.21.11 path | Soup `zoom/zoomX/zoomY` | Projection | В 1.21.11 нет этих полей | `CANDIDATE` |
| AR-012 | `ASPECT_PUBLISH` | enable + each tick | Kuruma lifecycle | Service | Обновление ratio | `CANDIDATE` |

Soup 1.21.4 overrode `GameRenderer.getBasicProjectionMatrix`; 1.21.11 builds the same perspective in
`GameRenderer.getProjectionMatrix`. The mixin mutates the returned matrix in place instead of
allocating a second `Matrix4f`, so culling and the level projection stay consistent. `AR-001..012`
stay `CANDIDATE` until a Soup 1.21.4 golden confirms the preset framing and the missing zoom path.

### 3.19. Gps (Soup `Gps` module)

| ID | Константа | Значение | Источник | Использование | Почему нужна | Статус |
|---|---|---|---|---|---|---|
| GPS-001 | `ANCHOR_DEFAULT` | `Point` | Soup `anchor` | Settings | Якорь стрелки | `CANDIDATE` |
| GPS-002 | `ARROW_TYPE_DEFAULT` | `Fill` | Soup `arrowtype` | Settings | Текстура стрелки | `CANDIDATE` |
| GPS-003 | `ARROW_SIZE_DEFAULT` | `16` in `[8, 32]` | Soup `arrowsize` | Arrow | Размер стрелки | `CANDIDATE` |
| GPS-004 | `ARROW_RADIUS_DEFAULT` | `50` in `[30, 100]` | Soup `arrowradius` | Arrow | Радиус Crosshair-якоря | `CANDIDATE` |
| GPS-005 | `MARKER_SIZE_DEFAULT` | `16` in `[8, 32]` | Soup `markersize` | Marker | Размер маркера | `CANDIDATE` |
| GPS-006 | `SHOW_DISTANCE_DEFAULT` | `false` | Soup `showdistance` | Distance | Текст дистанции | `CANDIDATE` |
| GPS-007 | `DISTANCE_POSITION_DEFAULT` | `Arrow` | Soup `distanceposition` | Distance | Где показывать дистанцию | `CANDIDATE` |
| GPS-008 | `DISTANCE_TEXT_POSITION_DEFAULT` | `Bottom` | Soup `distancetextposition` | Distance | Позиция текста | `CANDIDATE` |
| GPS-009 | `DISTANCE_COLOR_DEFAULT` | `0xFFFFFFFF` | Soup `distancecolor` | Distance | Цвет текста | `CANDIDATE` |
| GPS-010 | `SHOW_BEAM_DEFAULT` | `true` | Soup `showbeam` | Marker | Показ маркера | `CANDIDATE` |
| GPS-011 | `AUTO_DELETE_DEFAULT` | `false` | Soup `autodelete` | State | Автоудаление | `CANDIDATE` |
| GPS-012 | `AUTO_DELETE_DISTANCE_DEFAULT` | `5` in `[1, 10]` | Soup `autodeletedistance` | State | Порог удаления | `CANDIDATE` |
| GPS-013 | `POINT_ANCHOR` | center X, `guiHeight / 4` | Soup `onDraw` | Arrow | Позиция Point | `CANDIDATE` |
| GPS-014 | `CROSSHAIR_ANCHOR` | center, `centerY - radius` | Soup `onDraw` | Arrow | Позиция Crosshair | `CANDIDATE` |
| GPS-015 | `SPRINT_RADIUS` | 0→12, 150 ms decelerate | Soup `radiusAnim` | Arrow | Реакция на спринт | `CANDIDATE` |
| GPS-016 | `ARROW_ROTATION` | `-(atan2(dx, dz) * 180/π) - yaw` | Soup `getRotationToTarget` | Arrow | Поворот стрелки | `CANDIDATE` |
| GPS-017 | `DISTANCE_FORMAT` | `%.1fm`, font 15 | Soup `String.format` | Distance | Формат дистанции | `CANDIDATE` |
| GPS-018 | `MARKER_PROJECTION` | world +0.5, margin 100 | Soup `ProjectionUtil` | Marker | World→screen | `CANDIDATE` |
| GPS-019 | `TEXTURE_GRADIENT` | top accent, bottom `multDark(0.4)×alpha 0.5` | Soup vertex colors | Arrow/Marker | Градиент текстур | `CANDIDATE` |
| GPS-020 | `COMMAND_TREE` | `/gps clear`, `/gps x y z`, `/gps x z` | Soup `registerCommands` | Commands | Управление целью | `CANDIDATE` |
| GPS-021 | `TEXTURE_SIZES` | arrow 128×128, marker 64×64 | Soup 512/256 normalized | Assets | Размеры после ресемплинга | `CANDIDATE` |

1.21.11 has no `DrawEvent`; the arrow/marker render through the HUD bridge. `GpsTextureQuad`
implements `GuiElementRenderState` with four independent vertex colors, so the Soup bottom fade is
preserved without a new pipeline. `GPS-001..021` stay `CANDIDATE` until the automated same-version Soup 1.21.4 pixel diff confirms the
sub-pixel anchor offsets and projection margins; the qualitative reference already matches the
arrow/pin screen coordinates.

### 3.20. Bright (Soup `Bright` module)

| ID | Константа | Значение | Источник | Использование | Почему нужна | Статус |
|---|---|---|---|---|---|---|
| BR-001 | `BRIGHT_DEFAULT` | `1.0` in `[0, 1]` | Soup `bright` | Settings | Яркость | `CANDIDATE` |
| BR-002 | `GAMMA_MULTIPLIER` | `10` | Soup `bright * 10.0F` | Lightmap | Масштаб слайдера | `CANDIDATE` |
| BR-003 | `GAMMA_RESULT` | `max(vanillaGamma, bright × 10)` | Soup `Math.max` | Lightmap | Не затемнять светлее ванильного | `CANDIDATE` |
| BR-004 | `GAMMA_TARGET` | `LightTexture.updateLightTexture` local gamma | 1.21.11 adaptation | Lightmap | Точка применения | `CANDIDATE` |
| BR-005 | `BRIGHT_PUBLISH` | enable + each tick | Kuruma lifecycle | Service | Обновление состояния | `CANDIDATE` |
| BR-006 | `BRIGHT_CLAMP` | `[0, 1]` | Kuruma service | Service | Защита значения | `CANDIDATE` |

Soup 1.21.4 modified the gamma option read through `SimpleOption.getValue`. 1.21.11 stores the same
value in a local of `LightTexture.updateLightTexture`; the mixin replaces that local after its
store, so no shader or pipeline changes. `BR-001..006` stay `CANDIDATE` until a Soup 1.21.4 golden
confirms the night-light levels.

### 3.21. Light (Soup `Light` module)

| ID | Константа | Значение | Источник | Использование | Почему нужна | Статус |
|---|---|---|---|---|---|---|
| LT-001 | `CUSTOM_COLOR_DEFAULT` | `false` | Soup `customlightcolor` | Settings | Цвет из темы | `CANDIDATE` |
| LT-002 | `LIGHT_COLOR_DEFAULT` | `0xFFD97757` | Soup `lightcolor` | Settings | Тёплый пресет | `CANDIDATE` |
| LT-003 | `LIGHT_COLOR_SOURCE` | theme primary or custom | Soup `ColorUtil.getClientColor()` | Lightmap | Источник цвета | `CANDIDATE` |
| LT-004 | `SKY_LIGHT_COLOR` | first `putVec3` | Soup sky uniform | Lightmap | Цвет неба | `CANDIDATE` |
| LT-005 | `AMBIENT_LIGHT_COLOR` | second `putVec3` | Soup block uniform | Lightmap | Цвет ambient/block | `CANDIDATE` |
| LT-006 | `LIGHT_COMPONENTS` | `channel / 255.0` | Soup `ColorUtil.*f` | Lightmap | ARGB → Vector3f | `CANDIDATE` |
| LT-007 | `LIGHT_PUBLISH` | enable + each tick | Kuruma lifecycle | Service | Обновление цвета | `CANDIDATE` |
| LT-008 | `LIGHT_RESET` | vanilla white | Kuruma service | Service | Восстановление | `CANDIDATE` |

1.21.11 builds a lightmap UBO through `Std140Builder.putVec3`; the first vector is the sky light
color and the second the ambient/block color. The two `@ModifyArg` hooks replace both with the same
Soup color, matching Soup's pair of `Uniform.set` calls. `LT-001..008` stay `CANDIDATE` until a
Soup 1.21.4 golden confirms the tint strength.

### 3.22. Time (Soup `Time` module)

| ID | Константа | Значение | Источник | Использование | Почему нужна | Статус |
|---|---|---|---|---|---|---|
| TM-001 | `TIME_DEFAULT` | `12.0` in `[0, 24]` | Soup `time` | Settings | Значение по умолчанию | `CANDIDATE` |
| TM-002 | `TICKS_PER_HOUR` | `1000` | Soup `getInt() * 1000L` | World time | Масштаб слайдера | `CANDIDATE` |
| TM-003 | `HOUR_TRUNCATION` | `(long) hours` | Soup `getInt()` | World time | Отбрасывание дробной части | `CANDIDATE` |
| TM-004 | `TIME_TARGET` | `ClientLevelData.setDayTime` | 1.21.11 adaptation | World time | Точка применения | `CANDIDATE` |
| TM-005 | `TIME_PUBLISH` | enable + each tick | Kuruma lifecycle | Service | Обновление состояния | `CANDIDATE` |
| TM-006 | `TIME_CLAMP` | `[0, 24]` | Kuruma service | Service | Защита значения | `CANDIDATE` |
| TM-007 | `TIME_RESET` | server-driven | Kuruma service | Service | Восстановление | `CANDIDATE` |

Soup 1.21.4 cancelled `ClientWorld.Properties.setTimeOfDay` and wrote the fixed value. 1.21.11
stores the same field through `ClientLevel.ClientLevelData.setDayTime`; the mixin replaces the
argument on every tick/packet. The value is raw day time (`0` sunrise, `6` noon, `12` sunset,
`18` midnight), not clock hours. `TM-001..007` stay `CANDIDATE` until a Soup 1.21.4 golden
confirms the exact mapping.

### 3.23. EndCrystal (Soup `EndCrystal` module)

| ID | Константа | Значение | Источник | Использование | Почему нужна | Статус |
|---|---|---|---|---|---|---|
| EC-001 | `COLOR_MODE_DEFAULT` | `Sync` | Soup `colormode` | Settings | Цвет из темы | `CANDIDATE` |
| EC-002 | `COLOR_COUNT_DEFAULT` | `Solo` | Soup `colorcount` | Settings | Один цвет | `CANDIDATE` |
| EC-003 | `GRADIENT_DEFAULTS` | `0xFFE91E63`, `0xFF3574F0`, `0xFF9B59B6`, `0xFFF9C12B` | Soup `gradientcolors` | Settings | Пресет градиента | `CANDIDATE` |
| EC-004 | `COLOR_ANIMATION_DEFAULT` | `Wave` | Soup `coloranimation` | Settings | Анимация цвета | `CANDIDATE` |
| EC-005 | `MODEL_PARTS_DEFAULT` | all three | Soup `modelparts` | Model | Outer/Inner/Cube | `CANDIDATE` |
| EC-006 | `Y_OFFSET_DEFAULT` | `0` in `[-2, 2]` | Soup `yoffset` | Model | Смещение | `CANDIDATE` |
| EC-007 | `SIZE_DEFAULT` | `2.0` in `[0.5, 3.0]` | Soup `size` | Model | Масштаб | `CANDIDATE` |
| EC-008 | `ANIMATION_SPEED_DEFAULT` | `1.0` in `[0.1, 3.0]` | Soup `animationspeed` | Model | Скорость вращения | `CANDIDATE` |
| EC-009 | `BREAK_DURATION_DEFAULT` | `1.0` in `[0.1, 3.0]` | Soup `breakduration` | Phantom | Длительность | `CANDIDATE` |
| EC-010 | `BREAK_SCALE_DEFAULT` | `0.5` in `[0, 2]` | Soup `breakscalemultiplier` | Phantom | Расширение | `CANDIDATE` |
| EC-011 | `MODEL_TRANSFORM` | `T(-0.5+yOffset) · T(0.5) · S(size) · T(-0.5)` | Soup renderer | Model | Позиция и масштаб | `CANDIDATE` |
| EC-012 | `CRYSTAL_TEXTURE` | `alt_crystal.png` | Soup asset | Model | Своя текстура | `CANDIDATE` |
| EC-013 | `CRYSTAL_RENDER_TYPE` | `beaconBeam(texture, true)` | Soup `getBeaconBeam` | Model | Тип рендера | `CANDIDATE` |
| EC-014 | `BASE_OFFSET` | `(x+y+z)×100 % 360` | Soup renderer | Vertex colors | Фаза градиента | `CANDIDATE` |
| EC-015 | `VERTEX_OFFSETS` | `0/90/180/270` | Soup renderer | Vertex colors | Цвета частей | `CANDIDATE` |
| EC-016 | `WAVE_TIMING` | 8 ms (2 colors), 10 ms (3–4) | Soup particle util | Wave | Скорость волны | `CANDIDATE` |
| EC-017 | `PHANTOM_DURATION` | `600 / breakDuration` ms | Soup `addPhantomCrystal` | Phantom | Время жизни | `CANDIDATE` |
| EC-018 | `PHANTOM_ALPHA` | `1 − eased progress` | Soup renderer | Phantom | Затухание | `CANDIDATE` |
| EC-019 | `PHANTOM_SCALE` | `size × (1 + breakScale × progress)` | Soup renderer | Phantom | Расширение | `CANDIDATE` |
| EC-020 | `REMOVAL_MATCH` | `0.1` block | Soup `checkRemovedCrystal` | Phantom | Поиск позиции | `CANDIDATE` |
| EC-021 | `LAYER_SCALES` | inner glass `0.875`, cube `0.765625` | Vanilla `EndCrystalModel` | Model | Масштаб вложенных слоёв | `CANDIDATE` |
| EC-022 | `ANIMATION_MATH` | spin `age×3°`, tilt `60°` вокруг `(sin45, 0, sin45)`, bob `((v² + v)×0.4 − 1.4)×16`, где `v = sin(age×0.2)/2 + 0.5` | Vanilla `EndCrystalModel.setupAnim` | Animation | Точная анимация без аллокаций | `CANDIDATE` |

1.21.11 renders entities through `SubmitNodeCollector.submitCustomGeometry`; the service captures the
four `ModelPart` poses per crystal as raw position, rotation and scale channels and submits one
custom geometry pass. The raw capture preserves the baked layer scales (`0.875` on the inner glass
and `0.765625` on the cube); `PartPose.storePose()` drops them because it rebuilds through
`offsetAndRotation`, which made the inner layers look denser than Soup. Break phantoms are tracked
from `ClientLevel.removeEntity` and submitted in `WorldRenderEvents.AFTER_ENTITIES`. Phantom fades
multiply the existing alpha with Soup's raw `(int)` cast through
`PaletteColor.multiplyAlphaTruncated`, while live crystal colors keep the rounded palette path.
Crystal slots, pose buffers, color buffers and the deferred geometry callbacks are reused per
crystal, so the steady-state tracker allocates nothing (`EndCrystalRenderServiceTest` uses the
HotSpot allocation probe). `EC-001..022` stay `CANDIDATE` until an automated Soup 1.21.4 diff
confirms the texture appearance and break timing; the updated golden already matches the layered
model scale of the Soup reference.

Performance evidence (`2026-11-12`, `WatermarkWorld`, `854x480`, `hideGui`, `pauseOnLostFocus=false`,
clientside 120 FPS cap, fixed camera, 96 visible crystals, 7200 frame samples per phase): the custom
renderer measured `8.4194`/`8.4176 ms` mean and `8.4260`/`8.4250 ms` median in the two ON phases,
against `8.4156 ms` mean and `8.4130 ms` median with the same 96 crystals rendered by vanilla. The
`0.012-0.013 ms` median difference is inside the phase-to-phase spread, so the custom path does not
measurably change frame time. JFR (`jdk.ExecutionSample`, 30 s) contained the service in 345/2401
stacks (14.4%, the vanilla model/vertex work under the deferred callback) and only 1/2401 as the top
frame (0.04%). Allocation sampling (`jdk.ObjectAllocationSample`, 30 s) attributed `144.8 MB` to
service stacks, down from `249.9 MB` before the animation rewrite (`-42%`); the remaining sites are
vanilla `PoseStack.Pose` copies, `ModelPart` child iteration, `translateAndRotate` quaternions and
`CustomGeometrySubmit` nodes. `EndCrystalRenderServiceTest` asserts bit-identical model channels
against vanilla `setupAnim` for seven animation ages and zero allocation for steady-state
`trackPose`/`animateModel`.

### 3.24. BlockHighLight (Soup `BlockHighLight` module)

| ID | Константа | Значение | Источник | Использование | Почему нужна | Статус |
|---|---|---|---|---|---|---|
| BH-001 | `FILL_ALPHA` | `0.1` | Soup `drawBox` → `ColorUtil.multAlpha(color, 0.1F)` | Fill | Прозрачность заливки | `CANDIDATE` |
| BH-002 | `LINE_WIDTH` | `2.0` | Soup `drawShapeAlternative(..., 2.0F, ...)` | Outline | Толщина линий | `CANDIDATE` |
| BH-003 | `DEPTH` | `true` | Soup `drawShapeAlternative(..., true)` | Fill + outline | Depth-тест | `CANDIDATE` |
| BH-004 | `BOX_INFLATE` | `0.001` block | Soup `drawBox` → `box.expand(0.001)` | Fill | Защита от z-fighting | `CANDIDATE` |
| BH-005 | `FILL_QUADS` | 6 faces per box | Soup `drawBox` | Fill | Геометрия заливки | `CANDIDATE` |
| BH-006 | `OUTLINE_SHAPE` | `BlockState.getShape(level, pos)` | Soup `getOutlineShape(world, pos)` | Outline | Форма блока | `CANDIDATE` |
| BH-007 | `TARGET_FILTER` | `BlockHitResult.Type.BLOCK` | Soup `onWorldRender` | Target | Только блоки | `CANDIDATE` |
| BH-008 | `COLOR` | theme primary | Soup `ColorUtil.getClientColor()` | Fill + outline | Цвет темы | `CANDIDATE` |
| BH-009 | `SHAPE_BOX_CACHE` | per `VoxelShape` | Soup `SHAPE_OUTLINES` | Fill | Кэш боксов | `CANDIDATE` |

1.21.11 builds the vanilla outline in `LevelRenderer.renderBlockOutline` with a local
`MultiBufferSource.BufferSource`; the Fabric `BEFORE_BLOCK_OUTLINE` context exposes a different
consumer. The feature therefore publishes a `BlockHighlightService`, and a narrow hooks mixin calls
it with the exact local outline buffer, appends the themed `debug_quads` fill and `lines` outline,
and cancels the vanilla outline only after a successful draw. The mixin injects at the
`CameraRenderState.pos` read, after the `BlockOutlineRenderState == null` and
`isTranslucent() == renderOutline` guards. Vanilla calls the method twice per frame (opaque and
translucent); a `HEAD` injection drew the fill on both calls and double-blended the alpha, while the
current point draws exactly once and matches Soup's single `drawBox`. The extracted
`BlockOutlineRenderState` is used directly; vanilla skips the outline when it is null, so no hit-result
fallback is needed. The HUD must stay visible for the outline pass; `hide_gui` suppresses it, so the
two BlockHighlight captures use `hide_gui=false`. `current-world/blockhighlight.png` and
`blockhighlight-partial.png` matched with 0 differing pixels in same-session and cross-launch
tick-frozen runs with the fixed `KurumaDev` username. An on/off ablation on the uncapped dev client
(1600–1900 FPS, paired 15 s phases, block targeted, frozen tick) stayed below run-to-run drift:
paired deltas were `+9`, `-32`, `+67` and `+65` FPS with mixed signs. The single-draw change is
therefore justified by the removed duplicate fill batch and the byte-identical capture, not by an
FPS claim. `BH-001..009` stay `CANDIDATE` until a Soup
1.21.4 golden confirms the exact fill shade and line thickness. `WorldGeometry.drawBox` emits raw
fill/line vertices when the world pose is identity and keeps the pose path as a fallback; the
`raw_pose` debug switch A/B-tested the block outline with a mean channel delta below `0.1/255`,
inside the animated-background noise.

### 3.25. Hitboxes (Soup `Hitboxes` module)

| ID | Константа | Значение | Источник | Использование | Почему нужна | Статус |
|---|---|---|---|---|---|---|
| HT-001 | `RENDER_MODE_DEFAULT` | `Both` | Soup `rendermode` | Settings | Fill + outline | `CANDIDATE` |
| HT-002 | `EYES_LINE_DEFAULT` | `false` | Soup `eyesline` | Settings | Красный квадрат глаз | `CANDIDATE` |
| HT-003 | `COLOR_MODE_DEFAULT` | `Sync` | Soup `colormode` | Settings | Цвет темы | `CANDIDATE` |
| HT-004 | `HITBOX_COLOR_DEFAULT` | `0xFFFFFFFF` | Soup `color` | Settings | Белый custom-цвет | `CANDIDATE` |
| HT-005 | `FRIEND_COLOR_DEFAULT` | `0xFF00FF00` | Soup `friendcolor` | Settings | Зелёный friend-цвет | `CANDIDATE` |
| HT-006 | `LINE_WIDTH` | `2.0` | Soup `drawBox(..., 2.0F, ...)` | Outline | Толщина линий | `CANDIDATE` |
| HT-007 | `FILL_ALPHA` | `0.1` | Soup `drawBox` → `multAlpha(color, 0.1F)` | Fill | Прозрачность заливки | `CANDIDATE` |
| HT-008 | `BOX_INFLATE` | `0.001` block | Soup `drawBox` → `expand(0.001)` | Fill | Защита от z-fighting | `CANDIDATE` |
| HT-009 | `EYES_COLOR` | `0xFFFF0000` | Soup `ColorUtil.RED` | Eyes line | Красный квадрат | `CANDIDATE` |
| HT-010 | `EYES_WIDTH` | сущности `getWidth()` | Soup `renderBox` | Eyes line | Размер квадрата | `CANDIDATE` |
| HT-011 | `DAMAGE_TINT` | `clamp(hurtTime / 10, 0, 1)` → red | Soup `gradientToRed` | Living box | Цвет при уроне | `CANDIDATE` |
| HT-012 | `FRUSTUM_CULL` | `WorldExtractionContext.frustum()` | Soup `ProjectionUtil.canSee` | Render | Отсечение | `CANDIDATE` |
| HT-013 | `FIRST_PERSON_SELF` | skip local player | Soup `renderBox` | Render | Не рисовать себя | `CANDIDATE` |
| HT-014 | `ENTITY_FILTER` | all rendered entities | Soup `world.getEntities()` | Render | Область охвата | `CANDIDATE` |
| HT-015 | `FRIEND_LOOKUP` | `FriendService` (persistent) | Soup `FriendUtils` | Colors | Цвет друга | `CANDIDATE` |

1.21.11 no longer calls `EntityRenderDispatcher.renderHitbox`; the feature draws from
`WorldRenderEvents.AFTER_ENTITIES` and culls with the frustum captured in `END_EXTRACTION`. Fill and
outline are emitted in separate passes because the world buffer source ends the previous shared
batch when a different render type is requested. `HT-001..015` stay `CANDIDATE` until a Soup 1.21.4
golden confirms the exact box shade, eyes line and debug-flag behavior. `current-world/hitboxes-off.png`
and `hitboxes-on.png` now pin the Kuruma render path: the pair uses a static, gravity-free,
invulnerable armor stand on the stone platform, the off frame shows the bare entity and the on frame
adds the themed box; both matched with 0 differing pixels in same-session and cross-launch runs with
the fixed `KurumaDev` username. An armor stand is used instead of a mob because its model has no
head-tracking or idle animation, so the frame isolates the box rather than the entity pose.

Per-frame interpolation no longer allocates (`2026-11-12`). The renderer used to call
`entity.getPosition(partialTick)`, subtract `position()` and `AABB.move(offset)` in both passes, which
created two `Vec3` and one `AABB` per entity per pass; JFR attributed `204 MB` per 60 s to
`AABB.move` under `HitboxesRenderer.emitPass`. The offsets are now the three `Mth.lerp` components
computed directly from `xo/yo/zo`, the box is passed to `WorldGeometry.drawBox` with
`offset - camera` so no moved box is built, and the eyes square uses raw `getX/getEyeY/getZ` values.
The frustum first tests the current box and only builds a moved box when that test fails, so an entity
can never be culled while its interpolated box is visible. After the change the `AABB.move` stacks
from the hitbox scene contain only vanilla particle and entity-collision callers; the hitbox frame is
gone. Visible geometry is unchanged: the same box edges are combined with the same camera offset,
only the addition order differs in double precision.

### 3.26. HitSounds (Soup `HitSounds` module)

| ID | Константа | Значение | Источник | Использование | Почему нужна | Статус |
|---|---|---|---|---|---|---|
| HS-001 | `CUSTOM_SOUND_DEFAULT` | `false` | Soup `enablecustomsound` | Settings | Кастомный звук выключен | `CANDIDATE` |
| HS-002 | `SOUND_TYPE_DEFAULT` | `Hit` | Soup `soundtype` | Settings | Базовый звук | `CANDIDATE` |
| HS-003 | `VOLUME_DEFAULT` | `1.0` in `[0.1, 2.0]` | Soup `volume` | Custom sound | Громкость | `CANDIDATE` |
| HS-004 | `PITCH_DEFAULT` | `1.0` in `[0.5, 2.0]` | Soup `pitch` | Custom sound | Высота тона | `CANDIDATE` |
| HS-005 | `ONLY_CRITS_DEFAULT` | `false` | Soup `onlycrits` | Custom sound | Только криты | `CANDIDATE` |
| HS-006 | `SWEEP_VOLUME_DEFAULT` | `1.0` in `[0, 2]` | Soup `sweepvolume` | Vanilla mixin | Громкость взмаха | `CANDIDATE` |
| HS-007 | `CRIT_VOLUME_DEFAULT` | `1.0` in `[0, 2]` | Soup `critvolume` | Vanilla mixin | Громкость крита | `CANDIDATE` |
| HS-008 | `KNOCKBACK_VOLUME_DEFAULT` | `1.0` in `[0, 2]` | Soup `knockbackvolume` | Vanilla mixin | Громкость отбрасывания | `CANDIDATE` |
| HS-009 | `SOUND_PALETTE` | 16 IDs | Soup `soundtype` | Registry | `trinket_hit`, `8bit`, `glass`, `drum_bass`, `aimbooster_hit`, `plastic_ball`, `blip`, `pop`, `bell`, `bonk`, `bubble`, `get`, `magic_pok`, `off`, `on`, `squish` | `CANDIDATE` |
| HS-010 | `SOUND_NAMESPACE` | `minecraft` | Soup `SoundManager` | Registry | ID регистрируются в vanilla namespace | `CANDIDATE` |
| HS-011 | `ATTACK_HOOK` | `AttackEntityCallback` (pre) | Soup `EventAttack` pre | Custom sound | Точка удара | `CANDIDATE` |
| HS-012 | `CRIT_CHECK` | `cooldown>0.9` ∧ fall ∧ !ground ∧ !climb ∧ !water ∧ !blindness ∧ !sprint ∧ no vehicle | Soup `isCrit` | Only crits | Условие крита | `CANDIDATE` |
| HS-013 | `VANILLA_VOLUME_HOOK` | `@ModifyVariable` volume | Soup `ClientWorldMixin` | Vanilla sounds | Множители громкости | `CANDIDATE` |
| HS-014 | `SOUND_CATEGORY` | `MASTER` | Soup `playSound` | Custom sound | Канал звука | `CANDIDATE` |
| HS-015 | `ASSET_MERGE` | `assets/minecraft/sounds.json` | Soup distribution | Assets | 16 ogg + JSON | `CANDIDATE` |

1.21.11 exposes the client attack through Fabric's `AttackEntityCallback`, which fires at the
`MultiPlayerGameMode.attack` packet point (Soup's pre-attack event). The custom sound uses the
16 Soup ogg files registered under `minecraft:`; vanilla attack volumes are scaled by
`ClientLevelSoundMixin`. `HS-001..015` stay `CANDIDATE` until a Soup 1.21.4 audio comparison
confirms the exact sound set and volume behavior.

### 3.27. HitBubbles (Soup `HitBubbles` module)

| ID | Константа | Значение | Источник | Использование | Почему нужна | Статус |
|---|---|---|---|---|---|---|
| BB-001 | `COLOR_MODE_DEFAULT` | `Sync` | Soup `colormode` | Settings | Цвет темы | `CANDIDATE` |
| BB-002 | `COLOR_COUNT_DEFAULT` | `Solo` | Soup `colorcount` | Settings | Один цвет | `CANDIDATE` |
| BB-003 | `GRADIENT_DEFAULTS` | `0xFFE91E63`, `0xFF3574F0`, `0xFF9B59B6`, `0xFFF9C12B` | Soup `gradientcolors` | Settings | Пресет градиента | `CANDIDATE` |
| BB-004 | `COLOR_ANIMATION_DEFAULT` | `Wave` | Soup `coloranimation` | Settings | Анимация цвета | `CANDIDATE` |
| BB-005 | `BUBBLE_STYLE_DEFAULT` | `Portal` | Soup `bubblestyle` | Settings | Текстура | `CANDIDATE` |
| BB-006 | `ANIMATION_TYPE_DEFAULT` | `Both` | Soup `animationtype` | Settings | Fade + scale | `CANDIDATE` |
| BB-007 | `STAGE_DEFAULTS` | `0.3 / 0.5 / 0.5` s | Soup durations | Animation | Появление/жизнь/исчезновение | `CANDIDATE` |
| BB-008 | `INTERPOLATION_DEFAULTS` | `Bounce` / `Smooth` | Soup interpolation | Animation | Кривые | `CANDIDATE` |
| BB-009 | `ROTATE_DEFAULT` | `2.0` in `[0.5, 5.0]` | Soup `rotatespeed` | Animation | Скорость вращения | `CANDIDATE` |
| BB-010 | `SCALE_DEFAULT` | `0.75` in `[0.5, 2.0]` | Soup `scale` | Render | Размер | `CANDIDATE` |
| BB-011 | `ONLY_CRITS_DEFAULT` | `false` | Soup `onlycrits` | Spawn | Только криты | `CANDIDATE` |
| BB-012 | `QUAD_SIZE` | `2 × scale` | Soup renderer | Render | Сторона квада | `CANDIDATE` |
| BB-013 | `BILLBOARD` | camera rotation → hit yaw → pitch → roll | Soup renderer | Render | Ориентация | `CANDIDATE` |
| BB-014 | `HIT_POINT` | `EntityHitResult.location` или центр цели | Soup `getHitPos` | Spawn | Позиция пузыря | `CANDIDATE` |
| BB-015 | `ANGULAR_VELOCITY` | `random(1..3)` | Soup bubble | Animation | Направление/скорость | `CANDIDATE` |
| BB-016 | `WAVE_TIMING` | 8 ms (2 colors), 10 ms (3–4) | Soup renderer | Colors | Волна | `CANDIDATE` |
| BB-017 | `VERTEX_OFFSETS` | `0/90/180/270` | Soup renderer | Colors | Vertex-градиент | `CANDIDATE` |
| BB-018 | `ALPHA_SCALE` | `Fade/Both` → alpha=value; `Scale/Both` → scale×value | Soup renderer | Animation | Каналы | `CANDIDATE` |
| BB-019 | `TEXTURES` | Default/Bold/Portal/Aura | Soup circles | Render | 4 стиля | `CANDIDATE` |
| BB-020 | `DISAPPEAR_ROTATION` | roll × `(1 − disappearProgress)` | Soup renderer | Animation | Замедление | `CANDIDATE` |

1.21.11 has no per-frame immediate world renderer for this feature; the bubble uses
`kuruma:core/particle_additive` through `KurumaRenderTypes.additiveTextured` and the shared
`WorldBillboard.cameraFacing` helper with the Soup circle masks, flushing one batch after all
bubbles. The Soup `Holo` style is renamed `Aura` under the Kuruma naming rule. `BB-001..020` stay
`CANDIDATE` until the automated same-version Soup 1.21.4 pixel diff confirms the exact billboard
orientation and alpha/scale timing; the qualitative reference already shows the same bright additive
Portal ring.

### 3.28. FakePlayer (Soup `FakePlayer` module)

| ID | Константа | Значение | Источник | Использование | Почему нужна | Статус |
|---|---|---|---|---|---|---|
| FP-001 | `AUTO_TOTEM_DEFAULT` | `false` | Soup `autototem` | Settings | Авто-тотем | `CANDIDATE` |
| FP-002 | `REGEN_DEFAULT` | `true` | Soup `regen` | Settings | Регенерация | `CANDIDATE` |
| FP-003 | `INVISIBILITY_DEFAULT` | `false` | Soup `invisibility` | Settings | Невидимость | `CANDIDATE` |
| FP-004 | `ARMOR_DEFAULT` | empty | Soup `armor` | Settings | Броня | `CANDIDATE` |
| FP-005 | `PROFILE_NAME` | `[Fake]` | Soup `FakePlayerEntity` | Entity | Имя | `CANDIDATE` |
| FP-006 | `PROFILE_UUID` | synthetic from owner UUID | Soup profile copy (adapted) | Entity | Уникальный UUID | `CANDIDATE` |
| FP-007 | `SPAWN` | owner position/rotation/health | Soup `copyDataFromLocalPlayer` | Entity | Стартовое состояние | `CANDIDATE` |
| FP-008 | `PHYSICS` | `noGravity`, `noPhysics`, not pushable | Soup entity overrides | Entity | Стабильный манекен | `CANDIDATE` |
| FP-009 | `PROJECTILES` | `canBeHitByProjectile=false` | Soup entity override | Entity | Игнорировать снаряды | `CANDIDATE` |
| FP-010 | `ATTACK_CANCEL` | `AttackEntityCallback` → `FAIL` | Soup packet cancel | Combat | Локальный удар | `CANDIDATE` |
| FP-011 | `DAMAGE_TABLE` | sword/axe/pickaxe/shovel values | Soup `getDamageForItem` | Combat | Базовый урон | `CANDIDATE` |
| FP-012 | `STRENGTH_WEAKNESS` | `+3×(amp+1)` / `−4×(amp+1)` | Soup `calculateDamage` | Combat | Эффекты | `CANDIDATE` |
| FP-013 | `CRIT_MULTIPLIER` | `×1.5` | Soup `handleAttack` | Combat | Крит | `CANDIDATE` |
| FP-014 | `HURT_ANIMATION` | `hurtTime=10`, `hurtDuration=10` | Soup damage | Entity | Красный флеш | `CANDIDATE` |
| FP-015 | `REGEN_RATE` | every 10 ticks, `+10` up to `20` | Soup `onTick` | Entity | Восстановление | `CANDIDATE` |
| FP-016 | `TOTEM_POP` | `health+absorption <= damage` → `health=1`, `absorption=8` | Soup totem branch | Combat | Авто-тотем | `CANDIDATE` |
| FP-017 | `DEATH_REMOVE` | 10 ticks after death | Soup `deathTime` | Entity | Удаление | `CANDIDATE` |
| FP-018 | DEATH_BEHAVIOR | module disables through FeatureCatalog after the 10-tick death animation | Soup setState(false) | Lifecycle | Авто-отключение | CANDIDATE |

1.21.11 exposes the client attack through Fabric's `AttackEntityCallback`; returning `FAIL` cancels
the packet, so no `PlayerInteractEntityC2SPacket` reflection is needed. The dummy uses a synthetic
UUID to avoid the duplicate-entity warning when the local profile UUID is reused.
`FP-001..018` stay `CANDIDATE` until a Soup 1.21.4 golden confirms skin/name rendering and the
exact death/disable flow.

### 3.29. ChinaHat (Soup `ChinaHat` module)

| ID | Константа | Значение | Источник | Использование | Почему нужна | Статус |
|---|---|---|---|---|---|---|
| CH-001 | `COLOR_MODE_DEFAULT` | `Sync` | Soup `colormode` | Settings | Цвет темы | `CANDIDATE` |
| CH-002 | `COLOR_COUNT_DEFAULT` | `Quartet` | Soup `colorcount` | Settings | Четыре цвета | `CANDIDATE` |
| CH-003 | `GRADIENT_DEFAULTS` | `0xFFE91E63`, `0xFF3574F0`, `0xFF9B59B6`, `0xFFF9C12B` | Soup `gradientcolors` | Settings | Пресет градиента | `CANDIDATE` |
| CH-004 | `CENTER_ALPHA_DEFAULT` | `1.0` in `[0, 1]` | Soup `centeralpha` | Render | Прозрачность вершины | `CANDIDATE` |
| CH-005 | `EDGE_ALPHA_DEFAULT` | `0.4` in `[0, 1]` | Soup `edgealpha` | Render | Прозрачность краёв | `CANDIDATE` |
| CH-006 | `RENDER_ON_FRIENDS_DEFAULT` | `true` | Soup `renderonfriends` | Friends | Шляпа на друзьях | `CANDIDATE` |
| CH-007 | `ROTATION_SPEED_DEFAULT` | `-0.2` in `[-3, 3]` | Soup `rotationspeed` | Animation | Скорость вращения | `CANDIDATE` |
| CH-008 | `ANCHOR` | `playerY + bbHeight` | Soup player feature anchor | Render | Точка шляпы | `CANDIDATE` |
| CH-009 | `CONE_GEOMETRY` | apex `y=0.3`, brim `y=0`, radius `0.65` | Soup hat model | Render | Форма конуса | `CANDIDATE` |
| CH-010 | `CONE_SEGMENTS` | `360/9 = 40` | Soup hat model | Render | Треугольники | `CANDIDATE` |
| CH-011 | `HEAD_TRACKING` | yaw `yHeadRotO→yHeadRot`, pitch `xRotO→xRot` by partialTick | Soup player feature | Render | Наклон за головой | `CANDIDATE` |
| CH-012 | `UNDERSIDE_DARKEN` | center `−10%/step ×1`, edge `−10%/step ×4` | Soup `ColorUtil.darker` | Render | Тёмная изнанка | `CANDIDATE` |
| CH-013 | `OUTLINE` | `darker(angle, 1)`, alpha `0xFF`, width `4.0` | Soup hat outline | Render | Кромка | `CANDIDATE` |
| CH-014 | `SPIN_RATE` | `rotationSpeed × 360°/s` | Soup hat animation | Animation | Вращение | `CANDIDATE` |
| CH-015 | `FIRST_PERSON_SELF` | self hidden in first person | Soup player feature | Render | Не перекрывать камеру | `CANDIDATE` |
| CH-016 | `FRIEND_VISIBILITY` | self + friends only; `renderOnFriends` toggles friends | Soup `PLAYER_CACHE` | Visibility | Кому рисовать шляпу | `CANDIDATE` |

1.21.11 does not expose Soup's player feature renderer, so the hat is a world-space cone using
`RenderTypes.debugQuads` (fill, duplicated last vertex per triangle) and `RenderTypes.lines`
(brim outline), both flushed once per frame. Non-self players render only when they are in the
friend list and `renderonfriends` is on, matching Soup's friends-only cache. `CH-001..016` stay
`CANDIDATE` until a Soup 1.21.4 golden confirms the exact cone proportions and gradient direction.
`current-world/chinahat-off.png` and `chinahat-on.png` now pin the custom draw path: the scene uses
third-person survival with invisibility so the drifting body pose cannot contaminate the frame, and
`rotationspeed=0` freezes the `System.currentTimeMillis()` spin. The off frame is the empty stone
platform; the on frame shows the pink cone at the fixed head anchor. Both matched with 0 differing
pixels in same-session and cross-launch runs with the fixed `KurumaDev` username. The two draw passes
used to call `Entity.getPosition(partialTick)` for every player, allocating one `Vec3` per player per
pass. The anchor now uses the three `Mth.lerp` components of the same `xo/yo/zo → getX/getY/getZ`
interpolation, so the result is bit-identical and the per-frame allocation is gone; the 12-frame
capture stayed at 0 differing pixels. The feature is off by default, so no FPS claim is made.

### 3.30. JumpCircles (Soup `JumpCircles` module)

| ID | Константа | Значение | Источник | Использование | Почему нужна | Статус |
|---|---|---|---|---|---|---|
| JC-001 | `COLOR_MODE_DEFAULT` | `Sync` | Soup `colormode` | Settings | Цвет темы | `CANDIDATE` |
| JC-002 | `COLOR_COUNT_DEFAULT` | `Solo` | Soup `colorcount` | Settings | Один цвет | `CANDIDATE` |
| JC-003 | `GRADIENT_DEFAULTS` | `0xFFE91E63`, `0xFF3574F0`, `0xFF9B59B6`, `0xFFF9C12B` | Soup `gradientcolors` | Settings | Пресет градиента | `CANDIDATE` |
| JC-004 | `COLOR_ANIMATION_DEFAULT` | `Wave` | Soup `coloranimation` | Settings | Анимация цвета | `CANDIDATE` |
| JC-005 | `CIRCLE_STYLE_DEFAULT` | `Default` | Soup `circlestyle` | Settings | Текстура | `CANDIDATE` |
| JC-006 | `ANIMATION_TYPE_DEFAULT` | `Both` | Soup `animationtype` | Settings | Fade + scale | `CANDIDATE` |
| JC-007 | `STAGE_DEFAULTS` | `1.0 / 1.5 / 1.0` s | Soup durations | Animation | Появление/жизнь/исчезновение | `CANDIDATE` |
| JC-008 | `INTERPOLATION_DEFAULTS` | `Bounce` / `Smooth` | Soup interpolation | Animation | Кривые | `CANDIDATE` |
| JC-009 | `ROTATE_DEFAULT` | `2.0` in `[0.5, 5.0]` | Soup `rotatespeed` | Animation | Скорость вращения | `CANDIDATE` |
| JC-010 | `SCALE_DEFAULT` | `1.0` in `[0.5, 3.0]` | Soup `circlescale` | Render | Размер | `CANDIDATE` |
| JC-011 | `QUAD_SIZE` | `2 × scale` | Soup renderer | Render | Сторона квада | `CANDIDATE` |
| JC-012 | `ORIENTATION` | world XZ ground decal; Soup composes `X90` in camera space, so its quad tilts with the camera pitch | Soup `JumpCircleRenderer` | Render | Круг лежит на земле; ширина 87 px против 86 px у Soup | `CANDIDATE` |
| JC-013 | `SPAWN_POINT` | `playerX/Y+0.01/Z` at take-off | Soup `jump` event | Spawn | Позиция круга | `CANDIDATE` |
| JC-014 | `JUMP_DETECTION` | local player `LivingEntity.jumpFromGround` hook via `JumpService` (same take-off event as Soup) | Soup `LivingEntity.jump` | Spawn | Триггер | `CANDIDATE` |
| JC-015 | `ANGULAR_VELOCITY` | `random(1..3)` | Soup circle | Animation | Направление/скорость | `CANDIDATE` |
| JC-016 | `WAVE_TIMING` | 8 ms (2 colors), 10 ms (3–4) | Soup renderer | Colors | Волна | `CANDIDATE` |
| JC-017 | `VERTEX_OFFSETS` | `0/90/180/270` | Soup renderer | Colors | Vertex-градиент | `CANDIDATE` |
| JC-018 | `ALPHA_SCALE` | `Fade/Both` → alpha=value; `Scale/Both` → scale×value | Soup renderer | Animation | Каналы | `CANDIDATE` |
| JC-019 | `TEXTURES` | Default/Bold/Portal/Aura | Soup circles | Render | 4 стиля | `CANDIDATE` |
| JC-020 | `DISAPPEAR_ROTATION` | roll × `(1 − disappearProgress)` | Soup renderer | Animation | Замедление | `CANDIDATE` |
| JC-021 | `FRAME_DELTA` | clamp `0.1` s, normalize `1/60` s | Soup frame-time rotation | Animation | Скорость от времени | `CANDIDATE` |

The `LivingEntityMixin` publishes the local player's `jumpFromGround` position through `JumpService`;
the feature listens only while enabled, so no per-tick on-ground polling is needed. The circle
renders with `kuruma:core/particle_additive` through `KurumaRenderTypes.additiveTextured` and the
shared `WorldBillboard.groundPlane` helper with the Soup circle masks; the Soup `Holo` style is
renamed `Aura`. The default pink ring measures 87 px wide in the golden against Soup's 86 px; Soup's
taller 99 px measurement comes from composing `X90` in camera space, which tilts the quad with the
camera pitch. Kuruma keeps a true XZ decal on purpose, so the ring stays flat on the block surface.
`JC-001..021` stay `CANDIDATE` until the automated same-version Soup 1.21.4 pixel diff confirms the
remaining quad size and capture phase; the qualitative reference already shows the same additive
white-hot ring.

### 3.31. NameProtect (Soup `NameProtect` module)

| ID | Константа | Значение | Источник | Использование | Почему нужна | Статус |
|---|---|---|---|---|---|---|
| NP-001 | `NAME_DEFAULT` | `Protect` | Soup `name` | Settings | Замена по умолчанию | `CANDIDATE` |
| NP-002 | `NAME_MAX_LENGTH` | `16` | Soup `TextSetting.setMax(16)` | Settings | Лимит replacement | `CANDIDATE` |
| NP-003 | `FRIENDS_DEFAULT` | `true` | Soup `friends` | Settings | Скрывать ники друзей | `CANDIDATE` |
| NP-004 | `MATCH` | case-insensitive, whole word | Soup `TextFactoryEvent.replaceText` | Replacement | `\b`-границы | `CANDIDATE` |
| NP-005 | `REPLACE_OWN` | session username | Soup `mc.getSession().getUsername()` | Replacement | Локальный ник | `CANDIDATE` |
| NP-006 | `REPLACE_FRIENDS` | `FriendUtils.getFriends().name` | Soup friend repository | Replacement | Ники друзей | `CANDIDATE` |
| NP-007 | `TEXT_HOOK` | `StringDecomposer.iterateFormatted` args | Soup `TextVisitFactoryMixin` (1.21.4) | Mixin | Все rendered strings | `CANDIDATE` |
| NP-008 | `HOT_PATH` | original string when no match | Kuruma adaptation | Performance | Без лишних аллокаций | `CANDIDATE` |

1.21.11 renamed Soup's `TextVisitFactory` to `StringDecomposer`; the mixin rewrites the input
`String` at the head of the five-argument `iterateFormatted` overload, which the three- and
four-argument overloads delegate to. Friend names are exposed by the new
`FriendService.friendNames()` default method; the persistent repository is empty by default; once names are added,
both the session name and friend names are replaced. `NP-001..008` stay `CANDIDATE` until a
Soup 1.21.4 golden confirms chat, tab-list and nametag output.

### 3.32. HandTweaks (Soup `HandTweaks` module)

| ID | Константа | Значение | Источник | Использование | Почему нужна | Статус |
|---|---|---|---|---|---|---|
| HT-001 | `ENABLE_SWING_DEFAULT` | `false` | Soup `enableswing` | Settings | Кастомный замах выключен | `CANDIDATE` |
| HT-002 | `SWING_TYPE_DEFAULT` | `Vanilla` | Soup `swingtype` | Settings | Пресеты `Swipe`/`Down`/`Smooth`/`Power`/`Feast`/`Custom` | `CANDIDATE` |
| HT-003 | `SWING_SPEED_DEFAULT` | `1.0` in `[0.5, 2.0]` | Soup `swingspeed` | Duration | Длительность замаха | `CANDIDATE` |
| HT-004 | `CUSTOM_TRANSLATE_DEFAULT` | `0.56 / -0.32 / -0.72` in `[-2, 2]` | Soup custom translate | Swing | Базовая позиция Custom | `CANDIDATE` |
| HT-005 | `CUSTOM_ROTATE_DEFAULT` | `0 / 0 / 0` in `[-180, 180]` | Soup custom rotate | Swing | Базовый поворот Custom | `CANDIDATE` |
| HT-006 | `CUSTOM_SWING_ROTATE_DEFAULT` | `-60 / 0 / 0` in `[-180, 180]` | Soup custom swing rotate | Swing | Анимированный поворот Custom | `CANDIDATE` |
| HT-007 | `MAIN_OFFSET_DEFAULT` | `0 / 0 / 0`; X/Y `[-1, 1]`, Z `[-2.5, 2.5]` | Soup main position | Render | Смещение основной руки | `CANDIDATE` |
| HT-008 | `MAIN_ROTATION_DEFAULT` | `0 / 0 / 0` in `[-180, 180]` | Soup main rotation | Render | Поворот основной руки | `CANDIDATE` |
| HT-009 | `MAIN_SCALE_DEFAULT` | `1.0` in `[0.1, 2.0]` | Soup `mainhandscale` | Render | Масштаб основной руки | `CANDIDATE` |
| HT-010 | `OFF_OFFSET_DEFAULT` | `0 / 0 / 0`; X/Y `[-1, 1]`, Z `[-2.5, 2.5]` | Soup off position | Render | Смещение второй руки | `CANDIDATE` |
| HT-011 | `OFF_ROTATION_DEFAULT` | `0 / 0 / 0` in `[-180, 180]` | Soup off rotation | Render | Поворот второй руки | `CANDIDATE` |
| HT-012 | `OFF_SCALE_DEFAULT` | `1.0` in `[0.1, 2.0]` | Soup `offhandscale` | Render | Масштаб второй руки | `CANDIDATE` |
| HT-013 | `SWING_DURATION` | `max(1, (int) (vanilla × swingSpeed))` | Soup `SwingDurationEvent` (adapted) | Animation | Скорость замаха | `CANDIDATE` |
| HT-014 | `CROSSBOW_GUARD` | main-hand crossbow skips offsets | Soup `onHandOffset` | Render | Не ломать арбалет | `CANDIDATE` |
| HT-015 | `SWING_HOOK` | main-hand `swingArm` call, ordinal 2 | Soup `HeldItemRendererMixin` | Mixin | Замена анимации | `CANDIDATE` |
| HT-016 | `SCALE_HOOK` | `renderItem` wrap inside `renderArmWithItem` | Soup `HandScaleEvent` | Mixin | Масштаб предмета | `CANDIDATE` |

1.21.11 renamed Soup's `HeldItemRenderer` to `ItemInHandRenderer` and `Hand` to `InteractionHand`;
`getHandSwingDuration` no longer exists, so the duration hook targets the private
`getCurrentSwingDuration` and scales its result. The offset hook runs after the single
`PoseStack.pushPose` in `renderArmWithItem`. `HT-001..016` stay `CANDIDATE` until a Soup 1.21.4
golden confirms the six presets and crossbow behavior.

### 3.33. Trails (Soup `Trails` module)

| ID | Константа | Значение | Источник | Использование | Почему нужна | Статус |
|---|---|---|---|---|---|---|
| TR-001 | `COLOR_MODE_DEFAULT` | `Sync` | Soup `colormode` | Settings | Цвет темы | `CANDIDATE` |
| TR-002 | `COLOR_COUNT_DEFAULT` | `Solo` | Soup `colorcount` | Settings | Один цвет | `CANDIDATE` |
| TR-003 | `GRADIENT_DEFAULTS` | `0xFFE91E63`, `0xFF3574F0`, `0xFF9B59B6`, `0xFFF9C12B` | Soup `gradientcolors` | Settings | Пресет | `CANDIDATE` |
| TR-004 | `COLOR_ANIMATION_DEFAULT` | `Wave` | Soup `coloranimation` | Settings | Волна/вершины | `CANDIDATE` |
| TR-005 | `PLAYERS_DEFAULT` | `Trail` | Soup `players` | Settings | Режим | `CANDIDATE` |
| TR-006 | `FRIENDS_DEFAULT` | `false` | Soup `friends` | Settings | Только друзья | `CANDIDATE` |
| TR-007 | `ONLY_F5_DEFAULT` | `false` | Soup `onlyf5` | Settings | Скрыть себя в F5 | `CANDIDATE` |
| TR-008 | `STYLE_DEFAULT` | `Solid` | Soup `style` | Settings | Solid/Faded/Invert | `CANDIDATE` |
| TR-009 | `RENDER_HALF_DEFAULT` | `false` | Soup `renderhalf` | Settings | Половина ленты | `CANDIDATE` |
| TR-010 | `ALPHA_FACTOR_DEFAULT` | `50` in `[0, 100]` | Soup `alphafactor` | Invert | Инверсия alpha | `CANDIDATE` |
| TR-011 | `TRAIL_ALPHA_DEFAULT` | `100` in `[0, 100]` | Soup `alpha` | Render | Общая alpha | `CANDIDATE` |
| TR-012 | `DOWN_DEFAULT` | `0` in `[-1, 1]` | Soup `down` | Render | Вертикальный сдвиг | `CANDIDATE` |
| TR-013 | `HEIGHT_DEFAULT` | `100` in `[10, 100]` | Soup `height` | Render | Высота ленты | `CANDIDATE` |
| TR-014 | `DURATION_DEFAULT` | `1.5` s in `[1, 4]` | Soup `duration` | Lifetime | Время жизни | `CANDIDATE` |
| TR-015 | `DEBUG_LINES_DEFAULT` | `false` | Soup `debuglines` | Debug | Линии | `CANDIDATE` |
| TR-016 | `LINE_WIDTH_DEFAULT` | `3.0` in `[1.5, 5]` | Soup `linewidth` | Debug | Толщина | `CANDIDATE` |
| TR-017 | `SUBDIVISION` | `min(10, max(1, ceil(distance × 3)))` | Soup `updateTrails` | History | Плотность сегментов | `CANDIDATE` |
| TR-018 | `TAIL` | `0.6` half-size, `y + 0.9`, firefly texture | Soup `renderTailBatch` | Render | Хвост | `CANDIDATE` |
| TR-019 | `RIBBON` | height × entityHeight, center offset, `down` | Soup `renderTrailBatch` | Render | Лента | `CANDIDATE` |
| TR-020 | `SYNC_TAIL_TINT` | lerp toward white by `(1 − progress)²` | Soup `renderTailBatch` | Tail color | Затухание хвоста | `CANDIDATE` |
| TR-021 | `FRUSTUM_CULL` | exact segment AABB vs `cullProjection × view` | Kuruma `WorldCullFrustum` | Render | Пропуск невидимых сегментов | `VERIFIED` |

1.21.11 does not expose Soup's per-entity trail list; Kuruma keeps a client-side
`UUID → List<Trail>` map in the feature. Soup uses a custom `POSITION_COLOR` layer with culling
disabled and no depth write; Kuruma reproduces that contract with the `trail_ribbon` pipeline
(`POSITION_COLOR`, `LEQUAL` depth test, depth write off, no cull, `SRC_ALPHA, ONE_MINUS_SRC_ALPHA`)
and one batch flush, reuses `lines` for debug edges, and
`KurumaRenderTypes.additiveTextured` with the ported firefly texture for Tail billboards. The ribbon
alpha triplets and tail colors are written into reusable per-renderer buffers instead of allocating
per segment or per trail. Trail endpoints are stored as floats, so history creation and per-frame
interpolation do not allocate `Vec3` objects, and expired Trail instances are recycled through a pool
instead of being recreated every tick. Progress/alpha are evaluated from the renderer's single frame
timestamp, so a frame cannot mix lifetime values from different milliseconds. `TR-001..020` stay
`CANDIDATE` until the automated same-version Soup 1.21.4 pixel diff confirms the ribbon shading and
tail blend; the qualitative reference now shows a comparable broad translucent ribbon, with exact
alpha falloff and Tail bloom still open.

`TR-021` is a Kuruma-only performance deviation: Soup's `TrailRenderer` renders every queued
segment. Kuruma captures `viewMatrix` + `cullProjectionMatrix` in `END_EXTRACTION` and tests the
exact segment AABB (endpoint min/max X/Z, bottom/top Y, current/next entity height) with
`FrustumIntersection`; debug lines reuse the same box, and Tail billboards use a conservative
`0.6 × √2` radius. `WorldCullFrustumTest` compares the result with the vanilla `Frustum` for a grid
of boxes, and the debug probe saw `0/6,682` live-frame disagreements in the rebuilt-frustum run. The
culling A/B is recorded in section 2; it is invisible in the golden (0 differing trail pixels), so
the `VERIFIED` status covers the exactness and zero-visual-change claims, not Soup parity.

### 3.34. KeyBind (Soup `KeyBind` module)

| ID | Константа | Значение | Источник | Использование | Почему нужна | Статус |
|---|---|---|---|---|---|---|
| KB-001 | `OPEN_MENU_DEFAULT` | `0` (GLFW `0`) | Soup `openmenu` | Settings | Клавиша меню | `CANDIDATE` |
| KB-002 | `KEYBIND_TYPE` | GLFW code `-1..348` | Soup `BindSetting` | Settings | Хранимый формат | `CANDIDATE` |
| KB-003 | `ALWAYS_ON` | `true`, no GUI checkbox | Soup `Module(..., false)` | Lifecycle | Меню нельзя выключить | `CANDIDATE` |
| KB-004 | `DISPATCH` | press only, no screen | Soup `KeyEvent` | Input | Открытие меню | `CANDIDATE` |
| KB-005 | `ROW_CAPTURE` | next key, Esc cancels | Soup `BindSetting` UI | GUI | Переназначение | `CANDIDATE` |

1.21.11 has no public GLFW-code constructor on `InputConstants.Key`; the Theme 1 row reads the name
through `GLFW.glfwGetKeyName` and falls back to `InputConstants.Type.KEYSYM`. The always-on feature
registers one `KeyInputListener`; the core `KeyInputServiceImpl` dispatches every press, release and
repeat, and the feature consumes only a matching press with no screen open. `KB-001..005` stay
`CANDIDATE` until Soup's saved bind file is compared.

### 3.35. TotemPop (Soup `TotemPop` module)

| ID | Константа | Значение | Источник | Использование | Почему нужна | Статус |
|---|---|---|---|---|---|---|
| TP-001 | `SIZE_DEFAULT` | `0.4` in `[0.1, 1]` | Soup `size` | TotemParticles | Размер частиц | `CANDIDATE` |
| TP-002 | `ALPHA_DEFAULT` | `0.9` in `[0.1, 1]` | Soup `alpha` | TotemParticles | Прозрачность | `CANDIDATE` |
| TP-003 | `VOLUME_DEFAULT` | `1.0` in `[0, 1]` | Soup `volume` | Sound | Громкость | `CANDIDATE` |
| TP-004 | `FAKE_KEY_DEFAULT` | `80` (GLFW `P`) | Soup `fakekey` | Input | Ручной тотем | `CANDIDATE` |
| TP-005 | `PARTICLE_COUNT` | `30` | Soup vanilla fallback | Effect | Количество частиц | `CANDIDATE` |
| TP-006 | `SOUND` | `ITEM_TOTEM_USE` | Soup `playSound` | Effect | Звук | `CANDIDATE` |
| TP-007 | `FLOATING_ITEM` | totem of undying, self only | Soup `showFloatingItem` | Effect | Анимация предмета | `CANDIDATE` |

1.21.11 renamed `GameRenderer.showFloatingItem` to `displayItemActivation`. The vanilla fallback
spawns 30 `TOTEM_OF_UNDYING` particles around the entity, plays `TOTEM_USE` locally at `volume` and
shows the floating item for the local player. `size` and `alpha` are inert until `F042
TotemParticles` lands. `TP-001..007` stay `CANDIDATE` until a Soup 1.21.4 golden/audio comparison.

### 3.36. TargetRender (Soup `TargetRender` module)

| ID | Константа | Значение | Источник | Использование | Почему нужна | Статус |
|---|---|---|---|---|---|---|
| TG-001 | `COLOR_MODE_DEFAULT` | `Sync` | Soup `colormode` | Settings | Цвет темы | `CANDIDATE` |
| TG-002 | `COLOR_COUNT_DEFAULT` | `Solo` | Soup `colorcount` | Settings | Палитра | `CANDIDATE` |
| TG-003 | `RENDER_TYPE_DEFAULT` | `Legacy` | Soup `rendertype` | Settings | Legacy/Circle/Ghosts | `CANDIDATE` |
| TG-004 | `LEGACY_TEXTURE_DEFAULT` | `Capture` | Soup `legacytexture` | Settings | 10 текстур | `CANDIDATE` |
| TG-005 | `OPTIMAL_AIM_DEFAULT` | `false` | Soup `optimalaim` | Legacy | Ближайшая точка AABB от глаз игрока | `CANDIDATE` |
| TG-006 | `STATIC_MODE_DEFAULT` | `false` | Soup `staticmode` | Legacy | Фиксированный угол | `CANDIDATE` |
| TG-007 | `LEGACY_SIZE_DEFAULT` | `1.0` in `[0.5, 1.5]` | Soup `legacysize` | Legacy | Размер | `CANDIDATE` |
| TG-008 | `GHOST_TEXTURE_DEFAULT` | `Soft` | Soup `ghoststexture` | Ghosts | Bloom/Soft | `CANDIDATE` |
| TG-009 | `GHOST_BLEND_DEFAULT` | `Plasma` | Soup `ghostsblend` | Ghosts | Smoke/Plasma | `CANDIDATE` |
| TG-010 | `GHOST_LENGTH_DEFAULT` | `1.3` in `[0.5, 1.5]` | Soup `ghostslength` | Ghosts | Длина | `CANDIDATE` |
| TG-011 | `GHOST_TRAJECTORY_DEFAULT` | `Standard` | Soup `ghoststrajectory` | Ghosts | Стандарт/Спираль/Атом | `CANDIDATE` |
| TG-012 | `GHOST_RADIUS_DEFAULT` | `1.6` in `[0.5, 2]` | Soup `ghostsradiusmodifier` | Ghosts | Радиус | `CANDIDATE` |
| TG-013 | `GHOST_START_END_SIZE` | `0.7` / `0.1` | Soup ghost sizes | Ghosts | Масштаб | `CANDIDATE` |
| TG-014 | `GHOST_COUNT_DEFAULT` | `4` in `[1, 8]` | Soup `ghostscount` | Ghosts | Количество | `CANDIDATE` |
| TG-015 | `GHOST_SUBDIVISION_DEFAULT` | `5` in `[1, 8]` | Soup `ghostssubdivision` | Ghosts | Сглаживание | `CANDIDATE` |
| TG-016 | `FOLLOW_TIME_DEFAULT` | `0` in `[0, 10]` | Soup `followtime` | Tracking | Удержание цели | `CANDIDATE` |
| TG-017 | `SPEED_MOD_DEFAULT` | `0.5` in `[0.5, 2]` | Soup `speedmod` | Animation | Скорость | `CANDIDATE` |
| TG-018 | `MAX_DISTANCE_DEFAULT` | `64` in `[16, 128]` | Soup `maxdistance` | Tracking | Дистанция | `CANDIDATE` |
| TG-019 | `ANIMATION` | 500 ms fade, ESP/circle tick speeds | Soup animation | Render | Появление/вращение | `CANDIDATE` |
| TG-020 | `LEGACY_QUAD` | `(2.2 − animation) × size` | Soup `drawLegacy` | Legacy | Размер квада | `CANDIDATE` |
| TG-021 | `CIRCLE` | 90 segments, `width × 0.9`, `abs(1 + sin(x)) / 2` height wave, additive triangle-strip band, closing segment clamped to vertex 90, Sync `fade(index × 4)` | Soup `drawCircle` | Circle | Кольцо/лента/фейд | `CANDIDATE` |
| TG-022 | `TEXTURES` | 10 legacy + Bloom/Soft | Soup distribution | Render | Ассеты | `CANDIDATE` |
| TG-023 | `LEGACY_OVERLAY` | visible target → no depth test; invisible → depth test | Soup `drawLegacy` `!canSee` | Legacy | Перекрытие цели | `CANDIDATE` |
| TG-024 | `LEGACY_FADE` | brighter/darker accent, `(now / 8 + index × 4) mod 360`, folded at 180 | Soup `ColorUtil.fade` | Legacy | Угловой градиент | `CANDIDATE` |
| TG-025 | `GHOST_QUAD` | `baseScale × animation` world units; time `player.tickCount − 1 + partialTick`; spiral `baseLength`; radius from `ghostsradiusmodifier`; Sync `fade(ghostPosition × 180)` | Soup `drawGhosts` | Ghosts | Размер/фаза/радиус/фейд | `CANDIDATE` |

1.21.11 exposes no per-target immediate renderer, so Legacy uses
`KurumaRenderTypes.additiveOverlayTextured` for visible targets and
`KurumaRenderTypes.additiveTextured` for invisible ones, Ghosts Plasma uses the depth-tested additive
type, Ghosts Smoke uses `KurumaRenderTypes.smokeTextured`, and both share
`WorldBillboard.cameraFacing`; Circle uses `lines`. The ten legacy masks and two bloom masks are
stored as grayscale opaque Soup masks. The ghost orbit math lives in `TargetGhostOrbit` with
unit tests for the Standard/Spiral/Atomic formulas; the renderer reuses its orbit and `AtomicTrig`
scratch instead of allocating a rotation object per ghost or an orbit per frame, and
Legacy/Circle/Ghosts interpolate target positions from primitives instead of per-frame
`Vec3`/color arrays. The player eye position is only queried when Legacy optimal aim is enabled.
The Soup `1.21.4` references confirm the Capture/Circle/Ghosts families and the dummy framing.
`TG-001..025` stay `CANDIDATE` until the automated same-version Soup 1.21.4 pixel diff confirms the
capture-dependent rotation/wave/ghost phases. The fixed 90-segment Circle ring uses a
precomputed sine/cosine table, removing per-frame trigonometry without changing its coordinates;
the closing segment reuses vertex 90 exactly like Soup's clamped `cosSin(i + 1, size)`, the vertical
wave is an additive `POSITION_COLOR` quad band instead of per-segment lines, and Sync mode restores
Soup's animated `fade(index × 4)` for Circle and `fade(ghostPosition × 180)` for Ghosts instead of a
flat primary color.

### 3.37. TotemParticles (Soup `TotemParticles` module)

| ID | Константа | Значение | Источник | Использование | Почему нужна | Статус |
|---|---|---|---|---|---|---|
| TPP-001 | `COLOR_MODE_DEFAULT` | `Vanilla` | Soup `colormode` | Settings | Ванильные цвета | `CANDIDATE` |
| TPP-002 | `COLOR_COUNT_DEFAULT` | `Solo` | Soup `colorcount` | Settings | Палитра | `CANDIDATE` |
| TPP-003 | `GRADIENT_DEFAULTS` | `0xFFE91E63`, `0xFF3574F0`, `0xFF9B59B6`, `0xFFF9C12B` | Soup `gradientcolors` | Settings | Пресет | `CANDIDATE` |
| TPP-004 | `COLOR_ANIMATION_DEFAULT` | `Wave` | Soup `coloranimation` | Settings | Волна/вершины | `CANDIDATE` |
| TPP-005 | `MODE_DEFAULT` | `Bloom` | Soup `mode` | Settings | 18 режимов | `CANDIDATE` |
| TPP-006 | `PHYSICS_DEFAULT` | `Fly` | Soup `physics` | Settings | Fall/Fly | `CANDIDATE` |
| TPP-007 | `PARTICLE_COUNT_DEFAULT` | `30` in `[10, 70]` | Soup `particlecount` | Emitter | Количество | `CANDIDATE` |
| TPP-008 | `EMITTER_DURATION_DEFAULT` | `30` in `[10, 60]` | Soup `emitterduration` | Emitter | Длительность | `CANDIDATE` |
| TPP-009 | `LIFETIME_DEFAULT` | `3` s in `[1, 10]` | Soup `lifetime` | Particles | Жизнь | `CANDIDATE` |
| TPP-010 | `SPEED_DEFAULT` | `0.5` in `[0.1, 3]` | Soup `speed` | Motion | Скорость | `CANDIDATE` |
| TPP-011 | `SCALE_DEFAULT` | `1.5` in `[0.5, 3]` | Soup `scale` | Render | Размер | `CANDIDATE` |
| TPP-012 | `LINK_DISTANCE_DEFAULT` | `1.0` in `[0.5, 2]` | Soup `linkdistance` | Network | Связи | `CANDIDATE` |
| TPP-013 | `MOTION` | gaussian `0.1 × speed` | Soup `initMotion` | Physics | Разлёт | `CANDIDATE` |
| TPP-014 | `PHYSICS` | friction `0.9`, Fly gravity `−0.001`, Fall gravity `−0.001` | Soup `AbstractParticle` | Physics | Движение | `CANDIDATE` |
| TPP-015 | `AGE` | `lifeTime × 20 + random(0..20)` ticks | Soup `AbstractParticle` | Lifetime | Затухание | `CANDIDATE` |
| TPP-016 | `EMITTER` | initial burst + `max(1, count / duration)` per tick | Soup `TotemParticles` | Emitter | Поток | `CANDIDATE` |
| TPP-017 | `VANILLA_COLORS` | 25% warm `(0.6..0.8, 0.6..0.9, 0..0.2)`, else green `(0.1..0.3, 0.4..0.7, 0..0.2)` | Soup `getParticleColor` | Color | Ванильный разброс | `CANDIDATE` |
| TPP-018 | `RENDER_SCALE` | `0.07` world units × size | Soup `WorldParticle` | Render | Масштаб | `CANDIDATE` |
| TPP-019 | `TEXTURES` | 13 masks + 11 Glyph + 14 Things | Soup particle assets | Render | Ассеты | `CANDIDATE` |
| TPP-020 | `TOTEM_EVENT` | entity status `35` | Soup `ClientPlayNetworkHandlerMixin` | Hook | Реальный тотем | `CANDIDATE` |

1.21.11 exposes `ClientboundEntityEventPacket` status 35 through
`ClientPacketListener.handleEntityEvent`; the hook cancels vanilla handling, replays `TOTEM_USE` and
the floating item, and forwards the entity to the feature. The Soup `1.21.4` reference shows much
larger, softer and brighter additive Bloom glows than the previous alpha path; Kuruma now uses the
same additive `particle_additive` blend, so the white-hot core matches, but Soup's glows remain
larger/softer. `TPP-001..020` stay `CANDIDATE` until the automated same-version Soup 1.21.4 pixel
diff confirms the texture set, exact scale and emitter timing.

### 3.38. HitParticles (Soup `HitParticles` module)

| ID | Константа | Значение | Источник | Использование | Почему нужна | Статус |
|---|---|---|---|---|---|---|
| HP-001 | `COLOR_MODE_DEFAULT` | `Sync`, options `Sync`/`Custom` | Soup `colormode` | Settings | Только два режима | `CANDIDATE` |
| HP-002 | `COLOR_COUNT_DEFAULT` | `Solo` | Soup `colorcount` | Settings | Палитра | `CANDIDATE` |
| HP-003 | `GRADIENT_DEFAULTS` | `0xFFE91E63`, `0xFF3574F0`, `0xFF9B59B6`, `0xFFF9C12B` | Soup `gradientcolors` | Settings | Пресет | `CANDIDATE` |
| HP-004 | `COLOR_ANIMATION_DEFAULT` | `Wave` | Soup `coloranimation` | Settings | Волна/вершины | `CANDIDATE` |
| HP-005 | `MODE_DEFAULT` | `Stars`, `Hearts`, `Bloom` | Soup `mode` | Settings | 18 режимов, без `Text` | `CANDIDATE` |
| HP-006 | `PHYSICS_DEFAULT` | `Fly` | Soup `physics` | Settings | Fall/Fly | `CANDIDATE` |
| HP-007 | `SCALE_DEFAULT` | `3` in `[1, 10]` | Soup `scale` | Render | Размер | `CANDIDATE` |
| HP-008 | `HEAL_COLOR` | `0xFF2FD940` | Soup `healcolor` | Settings | Мёртвый Text-режим | `CANDIDATE` |
| HP-009 | `DAMAGE_COLOR` | `0xFFF12733` | Soup `damagecolor` | Settings | Мёртвый Text-режим | `CANDIDATE` |
| HP-010 | `LINK_DISTANCE_DEFAULT` | `3` in `[1, 10]` | Soup `linkdistance` | Network | Связи | `CANDIDATE` |
| HP-011 | `SPAWN_LOC_DEFAULT` | `Hit Loc` | Soup `spawnloc` | Emitter | Точка попадания | `CANDIDATE` |
| HP-012 | `SHOW_SELF_DEFAULT` | `true` | Soup `showself` | Hit filter | Удар по себе | `CANDIDATE` |
| HP-013 | `ONLY_CRITS_DEFAULT` | `false` | Soup `onlycrits` | Hit filter | Критический удар | `CANDIDATE` |
| HP-014 | `AMOUNT_DEFAULT` | `2` in `[1, 5]` | Soup `amount` | Emitter | Частиц за тик | `CANDIDATE` |
| HP-015 | `SPAWN_FREQUENCY_DEFAULT` | `1` in `[1, 10]` ticks | Soup `spawnfrequency` | Emitter | Длительность эмиттера | `CANDIDATE` |
| HP-016 | `LIFETIME_DEFAULT` | `2` s in `[1, 15]` | Soup `lifetime` | Particles | Жизнь | `CANDIDATE` |
| HP-017 | `SPEED_DEFAULT` | `2` in `[1, 20]` | Soup `speed` | Motion | Скорость | `CANDIDATE` |
| HP-018 | `MOTION` | gaussian `0.05 × speed` | Soup `HitParticles.initMotion` | Physics | Разлёт | `CANDIDATE` |
| HP-019 | `EMITTER` | `amount` particles per tick for `spawnfrequency` ticks | Soup `HitParticles` | Emitter | Поток | `CANDIDATE` |
| HP-020 | `CRIT` | attack strength `> 0.9`, falling, not grounded/climbing/in water/blind/vehicle/sprinting | Soup `isCrit` | Attack | Only Crits | `CANDIDATE` |

The `AttackEntityCallback` listener must be registered before `FakePlayer`, otherwise Fabric stops
the callback chain at FakePlayer's `FAIL` result and no hit particles spawn on the training dummy.
`HP-001..020` stay `CANDIDATE` until the automated same-version Soup 1.21.4 pixel diff confirms the
exact particle scale, bloom glow, spawn amount/timing and hit-position offset. Kuruma now uses the
additive `particle_additive` blend, so the per-hit white-hot spark matches Soup's blend; the
qualitative reference still shows a larger and denser burst.

### 3.39. AmbientParticles (Soup `AmbientParticles` module)

| ID | Константа | Значение | Источник | Использование | Почему нужна | Статус |
|---|---|---|---|---|---|---|
| AP-001 | `COLOR_MODE_DEFAULT` | `Sync`, options `Sync`/`Custom` | Soup `colormode` | Settings | Два режима | `CANDIDATE` |
| AP-002 | `COLOR_COUNT_DEFAULT` | `Solo` | Soup `colorcount` | Settings | Палитра | `CANDIDATE` |
| AP-003 | `GRADIENT_DEFAULTS` | `0xFFE91E63`, `0xFF3574F0`, `0xFF9B59B6`, `0xFFF9C12B` | Soup `gradientcolors` | Settings | Пресет | `CANDIDATE` |
| AP-004 | `COLOR_ANIMATION_DEFAULT` | `Wave` | Soup `coloranimation` | Settings | Волна/вершины | `CANDIDATE` |
| AP-005 | `MODE_DEFAULT` | `Stars` | Soup `mode` | Settings | 19 режимов, включая Firefly | `CANDIDATE` |
| AP-006 | `PHYSICS_DEFAULT` | `Fly` | Soup `physics` | Settings | Fall/Fly/Emerge | `CANDIDATE` |
| AP-007 | `REGULAR_COUNT_DEFAULT` | `100` in `[20, 500]` | Soup `regularcount` | Population | Количество | `CANDIDATE` |
| AP-008 | `REGULAR_SCALE_DEFAULT` | `2.5` in `[0.1, 15]` | Soup `regularscale` | Render | Размер | `CANDIDATE` |
| AP-009 | `FIREFLY_COUNT_DEFAULT` | `30` in `[10, 100]` | Soup `fireflycount` | Population | Светлячки | `CANDIDATE` |
| AP-010 | `FIREFLY_SCALE_DEFAULT` | `1.0` in `[0.3, 3]` | Soup `fireflyscale` | Render | Размер | `CANDIDATE` |
| AP-011 | `FIREFLY_TRAIL_DEFAULT` | `20` in `[5, 60]` ticks | Soup `firefly.traillength` | Trail | Длина следа | `CANDIDATE` |
| AP-012 | `GEOMETRICS_COUNT_DEFAULT` | `50` in `[10, 200]` | Soup `geometricscount` | Population | Cube/Pyramid | `CANDIDATE` |
| AP-013 | `GEOMETRICS_SCALE_DEFAULT` | `2.0` in `[0.5, 15]` | Soup `geometricsscale` | Render | Размер | `CANDIDATE` |
| AP-014 | `LINK_DISTANCE_DEFAULT` | `5` in `[2, 8]` | Soup `linkdistance` | Network | Связи | `CANDIDATE` |
| AP-015 | `MAX_LINKS_DEFAULT` | `5` in `[1, 10]` | Soup `maxlinks` | Network | Лимит связей | `CANDIDATE` |
| AP-016 | `SPAWN_RADIUS_DEFAULT` | `25` in `[10, 40]` | Soup `spawnradius` | Spawn | Радиус | `CANDIDATE` |
| AP-017 | `SPAWN_HEIGHT_DEFAULT` | `4` in `[2, 20]` | Soup `spawnheight` | Spawn | Высота | `CANDIDATE` |
| AP-018 | `BASE_MOTION` | Fall `(0, -0.2..-0.05, 0)`, Emerge `(±0.2, 0.4..0.7, ±0.2)`, Fly `(±0.4, ±0.1, ±0.4)` | Soup `AbstractParticle.initMotion` | Physics | Движение | `CANDIDATE` |
| AP-019 | `AMBIENT_LIFETIME` | `lifeTime=0` → age/maxAge `100..200` ticks | Soup `AbstractParticle` | Lifetime | Затухание | `CANDIDATE` |
| AP-020 | `FIREFLY_LIFETIME` | `100..300` ticks; `-4` when >10 blocks, `-8` inside a block | Soup `FireFlyParticle` | Lifetime | Жизнь | `CANDIDATE` |
| AP-021 | `FIREFLY_MOTION` | `±0.2` x/z, `±0.1` y, friction `0.99` | Soup `FireFlyParticle` | Physics | Движение | `CANDIDATE` |
| AP-022 | `FIREFLY_TRAIL` | one segment per tick, `1 - index/total` color position, size in world units, truncated `alpha × 255`, pooled float segments | Soup `FireFlyParticle` | Render | След | `CANDIDATE` |
| AP-023 | `SPAWN_POSITION` | x/z ±radius; y `player+2..height`; Emerge `player-1..-3` | Soup `spawnParticle` | Spawn | Позиция | `CANDIDATE` |
| AP-024 | `FIREFLY_RENDER` | `POSITION_TEX_COLOR`, depth test on, depth write off, `SRC_ALPHA/ONE`, grayscale opaque-alpha texture | Soup `ParticleBatchRenderer.renderFireflyBatch` | Render | Аддитивный след | `CANDIDATE` |

| AP-025 | `GEOMETRIC_BLOOM` | `5 × scale`, `bloom_small.png`, additive, behind Cube/Pyramid | Soup `drawCubeBloom`/`drawPyramidBloom` | Render | Свечение геометрии | `CANDIDATE` |
| AP-026 | `NETWORK_LINKS` | nearest-first, `Y+0.1`, cap `maxLinks`/half/quarter by camera distance² `<100`/`<400`/else, fade `max(0.1, 1−(d²−100)/300)`, per-endpoint colors | Soup `AmbientParticles.renderNetworkLinks` | Network | Связи | `CANDIDATE` |

`AP-001..026` remain `CANDIDATE` until the same-version pixel diff is automated. The Soup `1.21.4`
reference confirms the additive `SRC_ALPHA, ONE` blend with depth write off and the long, soft
firefly trail shape. Kuruma now consumes the grayscale `firefly.png` through
`kuruma:pipeline/particle_additive`, and the shared textured batch (Stars/Hearts/Bloom and the other
regular modes) uses the same additive pipeline. Cube/Pyramid also draw Soup's `5 × scale`
`bloom_small` glow through the same additive type; the remaining firefly gap is trail
thickness/bloom and the random visible distribution. Network links use Soup's nearest-first
distance cap, camera-distance fade and per-endpoint colors; the generic non-Ambient network modes
keep their unlimited pair set. Firefly Trail objects are pooled and store float coordinates, so the
per-tick trail growth and per-frame interpolation do not allocate vectors. Both regular and
firefly particles cache the extraction frustum and use Soup's visible-state aging; regular world
particles freeze for 19 invisible ticks and then age by the accumulated count, matching
`AbstractParticle.update`, while invisible fireflies lose two ticks per tick. The hot path
approximates Soup's tiny AABB with seven point tests instead of allocating a box per particle.
When the world pose is identity, Firefly and textured/bloom particle quads use a pre-rotated camera
basis while Cube/Pyramid/Network2D lines emit raw positions, skipping the per-object pose composition
and per-vertex matrix multiplies; non-identity poses retain the matrix fallback. On the all-modes
stress scene, JFR showed `renderNetwork` fall from 4.46% to 1.26% of execution samples and
`FireflyRenderer` from 2.23% to 1.32%; `Matrix4f.rotate` and `Vector3f.mulPosition` dropped out of
the top sample list after the raw-pose paths. A same-session `raw_pose` A/B on the frozen all-modes
scene measured `8.4166 ms` mean with raw paths versus `8.4239 ms` with the matrix fallback
(`118.82` versus `118.71 FPS` at the 120 FPS cap), so the fast paths do not regress frame time.
Textured world particles resolve their atlas identifier once at spawn through `ParticleTextures`;
the render loop reuses the cached `Identifier` and render type instead of building a path string every
frame. `WorldParticle` also stores its additive `RenderType`, and the renderer batches textures through
a reusable list rather than a cleared `LinkedHashSet`, removing per-frame map/lambda/node work.
Network2D collects visible endpoint positions, alphas and base colors once per frame and runs the
nearest-first search on flat arrays, so candidate scans do not repeat the per-particle interpolation
or palette math. Allocation probes cover the cached atlas lookup, TargetGhostOrbit dispatch, Trail
interpolation and the cached TargetRender style snapshot. The settings, population maintenance and
exact trail fade still need the same-version diff.

Line-geometry batching (`2026-11-12`): the shared renderer used to request
`RenderTypes.lines()` separately for every Cube/Pyramid particle. Vanilla
`MultiBufferSource.BufferSource` treats connected primitives as non-consolidating, so each request
flushed the previous line batch and produced one draw plus one
`DynamicUniforms.writeTransform` allocation per geometric particle. The renderer now stores
Cube/Pyramid line records in reusable flat arrays, flushes the textured/bloom batches, then acquires
the lines consumer once, emits every line record in particle order, appends Network2D links and ends
the batch. Line vertex order and the network order are unchanged; the draw sequence now mirrors
Soup's grouped batches (Bloom, textured, Cube/Pyramid/Network lines). A 63 s all-features JFR shows
`DynamicUniforms.writeTransform` allocation under feature stacks falling from `5.53 GB` to
`113.8 MB` (48x); the previous top AmbientParticles site (`5.47 GB`) is gone. The JFR-window frame
time stayed at `5.05 ms` / `197.8 FPS` against the cached-bounds baseline `5.09 ms` / `196.4 FPS`,
inside scene noise. A first attempt that cached the line `VertexConsumer` across other `getBuffer`
calls was rejected after it threw `IllegalStateException: Not building!`; only the two-phase design
keeps the builder valid.

TargetRender ghost billboards (`2026-11-12`): with the default Ghosts style the renderer composes
`4 ghosts × 13 steps × 5 subdivisions = 260` `pushPose/translate/mulPose/scale` billboard matrices per
frame. Each one rotated a full quad through the composed matrix even though the world pose is
identity. The `GhostBillboard` helper now pre-rotates the four corner offsets and the quad normal
once per frame from the camera rotation; each ghost only scales and translates them and writes the
same vertex order, UVs, ARGB colors, `FULL_BRIGHT` light, `NO_OVERLAY` and rotated normal as
`WorldBillboard.cameraFacing`. `GhostBillboardTest` compares the raw output against the PoseStack
path for a rotated/scaled pose (positions and normals within `1e-5`, UV/color/overlay/light equal)
and asserts zero allocation per quad after warm-up; non-identity world poses still take the matrix
fallback. In the all-features JFR, `Matrix4f.rotate` had 297 samples with 94% of them from
`TargetRenderRenderer.renderGhosts`; after the change it left the hot-method list and the raw emitter
took 3.59%. Three uncapped interleaved `ghost_raw` sessions on the default Ghosts scene measured
`2.5851` versus `2.6877 ms` (3 pairs), `2.5251` versus `2.5220 ms` (3 pairs, clock drift cancelled the
effect), and an ABBA-ordered `2.4389` versus `2.6035 ms` (4 pairs); 8 of 10 pairs and all four ABBA
pairs favored the raw path, aggregate about `3.5%` less frame time (`397` versus `384 FPS`). A final
post-refactor ABBA session stayed positive but was dominated by clock noise (`2.6171` versus
`2.6766 ms`). Both particle pipelines use `POSITION_TEX_COLOR`, which stores only position, color and
UV0; `BufferBuilder` drops normal/overlay/light writes for that format, so the raw emitter skips those
three no-op calls per vertex. `GhostBillboardTest` pins both pipeline formats and asserts the raw path
writes no auxiliary element, so the parity comparison covers exactly the bytes that reach the GPU.

### 3.40. KillEffect (Soup `KillEffect` module)

| ID | Константа | Значение | Источник | Использование | Почему нужна | Статус |
|---|---|---|---|---|---|---|
| KE-001 | `EFFECT_TYPE_DEFAULT` | `Particles` | Soup `effecttype` | Effect | Локальный килл | `CANDIDATE` |
| KE-002 | `FRIEND_EFFECT_TYPE_DEFAULT` | `Thunder` | Soup `friendeffecttype` | Effect | Килл друга | `CANDIDATE` |
| KE-003 | `SHOW_FOR_FRIENDS_DEFAULT` | `true` | Soup `showforfriends` | Filter | Друзья | `CANDIDATE` |
| KE-004 | `TARGET_TYPE_DEFAULT` | `Both` | Soup `targettype` | Filter | Mobs/Player/Both | `CANDIDATE` |
| KE-005 | `COLOR_MODE_DEFAULT` | `Sync` | Soup `colormode` | Settings | Два режима | `CANDIDATE` |
| KE-006 | `COLOR_COUNT_DEFAULT` | `Solo` | Soup `colorcount` | Settings | Палитра | `CANDIDATE` |
| KE-007 | `GRADIENT_DEFAULTS` | `0xFFE91E63`, `0xFF3574F0`, `0xFF9B59B6`, `0xFFF9C12B` | Soup `gradientcolors` | Settings | Пресет | `CANDIDATE` |
| KE-008 | `COLOR_ANIMATION_DEFAULT` | `Wave` | Soup `coloranimation` | Settings | Волна/вершины | `CANDIDATE` |
| KE-009 | `MODE_DEFAULT` | `Stars`, `Hearts`, `Bloom` | Soup `mode` | Settings | 18 режимов | `CANDIDATE` |
| KE-010 | `PHYSICS_DEFAULT` | `Emerge` | Soup `physics` | Settings | Fall/Fly/Emerge | `CANDIDATE` |
| KE-011 | `SCALE_DEFAULT` | `1.5` in `[0.5, 5]` | Soup `scale` | Render | Размер | `CANDIDATE` |
| KE-012 | `LIFETIME_DEFAULT` | `3` s in `[1, 10]` | Soup `lifetime` | Particles | Жизнь | `CANDIDATE` |
| KE-013 | `SPEED_DEFAULT` | `1` in `[0.1, 3]` | Soup `speed` | Motion | Скорость | `CANDIDATE` |
| KE-014 | `AMOUNT_DEFAULT` | `30` in `[10, 70]` | Soup `amount` | Particles | Количество | `CANDIDATE` |
| KE-015 | `LINK_DISTANCE_DEFAULT` | `1` in `[0.5, 2]` | Soup `linkdistance` | Network | Связи | `CANDIDATE` |
| KE-016 | `SOUND_ENABLED_DEFAULT` | `false` | Soup `enablesound` | Sound | Выключен | `CANDIDATE` |
| KE-017 | `SOUND_TYPE_DEFAULT` | `Neptune` | Soup `soundtype` | Sound | 7 звуков | `CANDIDATE` |
| KE-018 | `SOUND_VOLUME_DEFAULT` | `1` in `[0.1, 2]` | Soup `soundvolume` | Sound | Громкость | `CANDIDATE` |
| KE-019 | `SOUND_PITCH_DEFAULT` | `1` in `[0.5, 2]` | Soup `soundpitch` | Sound | Тон | `CANDIDATE` |
| KE-020 | `ATTACK_MEMORY` | `5000` ms | Soup `ATTACK_TIMEOUT` | Tracking | Недавняя атака | `CANDIDATE` |
| KE-021 | `KILL_TRIGGER` | recent local/friend attack or player kill credit; Both/Mobs/Player filter | Soup `onEntityKilled` | Tracking | Смерть | `CANDIDATE` |
| KE-022 | `PARTICLE_MOTION` | gaussian `0.05 × speed` | Soup `KillEffect.initMotion` | Physics | Разлёт | `CANDIDATE` |
| KE-023 | `THUNDER` | visual-only `LightningBolt` at the entity center | Soup `spawnThunderEffect` | Effect | Гром | `CANDIDATE` |
| KE-024 | `SOUNDS` | seven `minecraft:kill_sounds/*` oggs | Soup `SoundManager` | Sound | Ассеты | `CANDIDATE` |

`KE-001..024` stay `CANDIDATE` until a same-scene Soup 1.21.4 golden confirms the exact additive
burst scale/lifetime, thunder lifetime and sound timing. Kuruma now uses the additive
`particle_additive` blend, matching Soup's textured-particle blend; the friend branch is wired to
`FriendService` but cannot trigger until a friend repository exists.

### 3.41. Notifications (Soup `Notifications` module)

| ID | Константа | Значение | Источник | Использование | Почему нужна | Статус |
|---|---|---|---|---|---|---|
| NT-001 | `SETTINGS` | none, disabled by default | Soup `Notifications` | Feature | Настройки отсутствуют | `CANDIDATE` |
| NT-002 | `MAX_ROWS` | `12` | Soup `Notifications` | Stack | Лимит | `CANDIDATE` |
| NT-003 | `ROW_HEIGHT` | `15` px, gap `3` px | Soup `Notifications` | Layout | Строки | `CANDIDATE` |
| NT-004 | `PANEL` | radius `3`, padding `5`, icon `8`, icon gap `3`, font `12` | Soup `Notifications` | Render | Панель | `CANDIDATE` |
| NT-005 | `FADE` | `300` ms in, `300` ms out; row offset follows alpha | Soup `DecelerateAnimation` | Animation | Появление | `CANDIDATE` |
| NT-006 | `ENABLED_MESSAGE` | `Module %s - enabled!`, name `0xFF55FF55` | Soup `Module` | Text | Включение | `CANDIDATE` |
| NT-007 | `DISABLED_MESSAGE` | `Module %s - disabled!`, name `0xFFFF5555` | Soup `Module` | Text | Выключение | `CANDIDATE` |
| NT-008 | `DURATION` | `2000` ms | Soup `Module` | Lifetime | Время показа | `CANDIDATE` |
| NT-009 | `SOUNDS` | `minecraft:module_enable`, `minecraft:module_disable`, volume/pitch `1` | Soup `SoundManager` | Sound | Звук | `CANDIDATE` |
| NT-010 | `SAMPLE` | `Example Notification` while chat is open, infinite until close | Soup `setScreen(ChatScreen)` | Sample | Демо | `CANDIDATE` |
| NT-011 | `ORDER` | remove-time descending, largest first | Soup `addList` | Stack | Порядок | `CANDIDATE` |
| NT-012 | `POSITION` | default `y=50`, X centered | Soup `Notifications` draggable | Layout | Позиция | `CANDIDATE` |
| NT-013 | `BELL` | 32×32 Soup bell mask, tinted by `IconStyle` | Soup `textures/bell.png` | Render | Иконка | `CANDIDATE` |

`NT-001..013` stay `CANDIDATE` until a Soup 1.21.4 golden confirms the exact panel radius, text
offsets, animation curve and sound timing.

### 3.42. HotKeys (Soup `HotKeys` module)

| ID | Константа | Значение | Источник | Использование | Почему нужна | Статус |
|---|---|---|---|---|---|---|
| HK-001 | `MODE_DEFAULT` | `All`, options `Active`/`All` | Soup `mode` | Settings | Фильтр | `CANDIDATE` |
| HK-002 | `SHOW_HEADER_DEFAULT` | `true` | Soup `showheader` | Settings | Заголовок | `CANDIDATE` |
| HK-003 | `DARKEN_HEADER_DEFAULT` | `true` | Soup `darkenheader` | Settings | Тёмный заголовок | `CANDIDATE` |
| HK-004 | `HEADER_HEIGHT` | `16` px | Soup `HotKeys` draggable | Layout | Заголовок | `CANDIDATE` |
| HK-005 | `ROW_HEIGHT` | `11` px | Soup `HotKeys` draggable | Layout | Строки | `CANDIDATE` |
| HK-006 | `PADDING` | `5` px, row text at `6` px | Soup `HotKeys` draggable | Layout | Отступы | `CANDIDATE` |
| HK-007 | `MIN_WIDTH` | `80` px; row width = text + `15` px | Soup `HotKeys` draggable | Layout | Ширина | `CANDIDATE` |
| HK-008 | `FONTS` | header `15` Inter, rows `13` Inter / Inter Bold | Soup `HotKeys` draggable | Render | Шрифты | `CANDIDATE` |
| HK-009 | `ACTIVE_FILTER` | only enabled owning features | Soup `Active` mode | Filter | Активные | `CANDIDATE` |
| HK-010 | `BOLD` | bold row when `All` and the owning feature is enabled | Soup `HotKeys` draggable | Render | Активность | `CANDIDATE` |
| HK-011 | `KEY_NAME` | Soup `InputConstants` translation-key transformation; mouse codes `0..7` use `MOUSE *` | Soup `StringUtil.getBindName` | Render | Клавиша | `CANDIDATE` |
| HK-012 | `SOURCE` | module-level `FeatureBindings`; unbound `-1` skipped; non-bindable modules skipped | Soup `Module.getKey()` | Data | Модульные байнды | `CANDIDATE` |
| HK-013 | `POSITION` | default `300,10` | Soup `HotKeys` draggable | Layout | Позиция | `CANDIDATE` |
| HK-014 | `ICON` | 32×32 Soup keys mask, drawn at `8×8` | Soup `textures/keys.png` | Render | Иконка | `CANDIDATE` |
| HK-015 | `VISIBILITY` | hidden when no rows | Soup `HotKeys.visible()` | Layout | Пустой список | `CANDIDATE` |
| HK-016 | `BIND_DEFAULT` | `-1` / `N/A`; click the header bind box, then a key or mouse button; Esc clears | Soup `Module.key` + `drawBind` | Interaction | Управление | `CANDIDATE` |
| HK-017 | `MOUSE_THRESHOLD` | code `< 8` is a mouse button, otherwise a keyboard key | Soup `PlayerIntersectionUtil.getKeyType` | Input | Мышь | `CANDIDATE` |

`HK-001..017` stay `CANDIDATE` until a Soup 1.21.4 golden confirms the header split, row offsets
and icon color. The module-bind model and the GUI bind control are implemented. Binds are toggle-only:
Soup's `ModuleSwitcher` also handles only `type == 1`, while its Hold mode is not dispatched.

### 3.43. Trinket (Soup `Trinket` module)

| ID | Константа | Значение | Источник | Использование | Почему нужна | Статус |
|---|---|---|---|---|---|---|
| TR-001 | `GRAVITY_DEFAULT` | `0.5` in `[0, 2]` | Soup `gravity` | Physics | Гравитация | `CANDIDATE` |
| TR-002 | `WEIGHT_DEFAULT` | `1` in `[0, 1.5]` | Soup `weight` | Physics | Вес | `CANDIDATE` |
| TR-003 | `FRICTION_DEFAULT` | `0.98` in `[0.8, 1]` | Soup `friction` | Physics | Трение | `CANDIDATE` |
| TR-004 | `BOUNCE_DEFAULT` | `0.7` in `[0, 1]` | Soup `bounce` | Physics | Отскок | `CANDIDATE` |
| TR-005 | `GROUND_FRICTION_DEFAULT` | `0.9` in `[0.7, 1]` | Soup `groundfriction` | Physics | Трение о пол | `CANDIDATE` |
| TR-006 | `TRAIL_ENABLED_DEFAULT` | `true` | Soup `enabletrail` | Trail | Трейл | `CANDIDATE` |
| TR-007 | `TRAIL_COLOR_DEFAULT` | `Sync`, custom `0xFFFFFFFF` | Soup `trailcolormode`/`trailcolor` | Trail | Цвет | `CANDIDATE` |
| TR-008 | `MIN_SPEED_DEFAULT` | `0.5` in `[0.1, 5]` | Soup `minspeed` | Trail | Порог | `CANDIDATE` |
| TR-009 | `TRAIL_LENGTH_DEFAULT` | `15` in `[5, 30]` frames | Soup `traillength` | Trail | Длина | `CANDIDATE` |
| TR-010 | `TRAIL_SIZE_DEFAULT` | `1` in `[0.5, 2]` | Soup `trailsizemodifier` | Trail | Размер | `CANDIDATE` |
| TR-011 | `ICON_DEFAULT` | `Atom`, `16` px in `[8, 32]` | Soup `icontype`/`iconsize` | Icon | Иконка | `CANDIDATE` |
| TR-012 | `ICON_COLOR_DEFAULT` | `Sync`, custom `0xFFFFFFFF` | Soup `iconcolormode`/`iconcolor` | Icon | Цвет | `CANDIDATE` |
| TR-013 | `SOUND_DEFAULT` | `Default`, volume `1` in `[0, 2]` | Soup `soundtype`/`soundvolume` | Sound | Звук | `CANDIDATE` |
| TR-014 | `PARTICLES_DEFAULT` | `Bloom+Stars`, `7` × size `6`, speed `3`, radius `50`, lifetime `2` | Soup `enableparticles`/`particlemode`/... | Particles | Частицы | `CANDIDATE` |
| TR-015 | `PARTICLE_COLOR_DEFAULT` | `Sync`, `Solo`, Soup palette, `Wave` | Soup `particlecolormode`/... | Particles | Цвет | `CANDIDATE` |
| TR-016 | `NETWORK_DEFAULT` | link `50` in `[10, 150]`, max links `3` in `[1, 10]` | Soup `linkdistance`/`maxlinks` | Network2D | Связи | `CANDIDATE` |
| TR-017 | `PHYSICS` | `vy += gravity×weight×dt`, `friction^dt`, ground `groundfriction^dt`, rest `0.5`, bounce sound above `2`, `dt ≤ 3` frames | Soup `PhysicsIconRenderer` | Physics | Движение | `CANDIDATE` |
| TR-018 | `TRAIL_FRAME` | one frame per `16` ms, max age `traillength×16`, `4` interpolation steps, `progress=index/(frames×5+4)`, size `icon×(1−progress×0.66)×speedFactor×modifier+10`, alpha `(1−progress)×speedFactor×0.8` | Soup `PhysicsIconRenderer` | Trail | Формула | `CANDIDATE` |
| TR-019 | `BOUNCE_SOUND` | cooldown `100` ms, volume `min(speed/10,1)×volume`, pitch `0.8..1.2` | Soup `playBounceSound` | Sound | Отскок | `CANDIDATE` |
| TR-020 | `BOUNCE_PARTICLES` | `particlecount` at bounce, lifetime `×4`, radial slowdown `1−r²/radius²`, random mode | Soup `spawnBounceParticles` | Particles | Всплеск | `CANDIDATE` |
| TR-021 | `ICON_TEXTURES` | 9 × 64 px + MCTiers 32 px | Soup `textures/trinket/*.png` | Assets | Иконки | `CANDIDATE` |
| TR-022 | `DRAG` | 5-record mouse history, throw `1.2×`, max speed `25` | Soup `PhysicsIconRenderer` | Drag | Бросок | `CANDIDATE` |
| TR-023 | `SCREEN_SCOPE` | survival `InventoryScreen` only; inventory `176×166`, recipe book `147×166` when `invX>centerX+10`, status effects `120/32` px wide at `32` px tall, step `33` (`132/(n−1)` above five) | Soup `SurvivalInventoryMixin` | Collision | Панели | `CANDIDATE` |
| TR-024 | `PARTICLE_BLEND` | `SRC_ALPHA, ONE` | Soup `PhysicsIconRenderer` particles | Render | Аддитивные частицы | `CANDIDATE` |
| TR-025 | `TRAIL_BLEND` | `ONE, ONE_MINUS_SRC_COLOR` | Soup `PhysicsIconRenderer` trail | Render | Screen-трейл | `CANDIDATE` |
| TR-026 | `GEOMETRIC_BLOOM` | `5 × particleSize`, `bloom_small.png`, additive | Soup `TargetHudParticle.renderBloomEffect` | Render | Свечение Cube/Pyramid | `CANDIDATE` |

`TR-001..026` stay `CANDIDATE` until a Soup 1.21.4 golden confirms the exact trail/particle blend,
icon texture sizing and panel collision order.

Kuruma renders trinket particles independently of TargetHud's `particles` setting; Soup's
`TargetHudParticle.render` skips them when that setting is off. With Soup defaults both are on, so
the visible default behaviour matches, and the port avoids a cross-feature dependency. Trail,
particle and Network2D link alpha use Soup's truncating `(int) (alpha × 255)` replacement through
`PaletteColor.withAlpha`. Cube/Pyramid vertices, edge tables and projections come from the shared
`HudParticleGeometry` helper with reusable per-renderer buffers. Textured additive masks use white RGB
plus luminance alpha, so the tint is not attenuated twice. The screen-blended Trinket trail uses the
separate opaque grayscale `trail.png` mask, since `ONE, ONE_MINUS_SRC_COLOR` reads RGB.
`HudParticleTextures` owns the shared atlas paths, Bloom/trail identifiers and Glyph/Things pools;
`HudParticle` owns the shared Soup motion model used by both HUDs. Trinket trail frames and drag
`PositionRecord`s are pooled and reset instead of allocated every 16 ms / mouse event.

### 3.44. TabList (Soup `TabList` module)

| ID | Константа | Значение | Источник | Использование | Почему нужна | Статус |
|---|---|---|---|---|---|---|
| TL-001 | `FRIEND_COLOR_MODE_DEFAULT` | `Sync` | Soup `friendcolormode` | Settings | Режим цвета | `CANDIDATE` |
| TL-002 | `FRIEND_COLOR_DEFAULT` | `0xAA2ECC71` in Custom | Soup `friendcolor` | Settings | Цвет фона | `CANDIDATE` |
| TL-003 | `SYNC_COLOR` | `0xAA2ECC71` | Soup `getFriendBackgroundColor` | Render | Sync-цвет | `CANDIDATE` |
| TL-004 | `ROW_OVERLAY` | third `GuiGraphics.fill` call, name via `drawString(Font, Component, III)`, lookup by `profile.id` | Soup `PlayerListHudMixin` | Render | Подсветка строки | `CANDIDATE` |
| TL-005 | `FRIEND_STORAGE` | `config/kuruma/friends.json`, `/kuruma friend add/remove/list/clear` | Kuruma infrastructure | Persistence | Список друзей | `CANDIDATE` |
| TL-006 | `CLIENT_USER_BADGE` | `10×10` px icon at `(x, y−1)`, name shifted by `12` px, `0.9` alpha, theme tint | Soup `BadgeRenderer` | Render | Бейдж | `CANDIDATE` |
| TL-007 | `CLIENT_USER_STORAGE` | `config/kuruma/client-users.json`, `/kuruma clientuser add/remove/list/clear` | Kuruma infrastructure | Persistence | Список клиентов | `CANDIDATE` |

`TL-001..007` stay `CANDIDATE` until a Soup 1.21.4 golden confirms the row fill order, the
translucent alpha, the badge icon/role gradient and the name resolution. Soup's localization
describes Sync as the theme color, but its `getFriendBackgroundColor` returns the fixed
`0xAA2ECC71`; Kuruma follows the code. The badge source is a local list adaptation; Soup receives
client users from its presence backend.


### 3.45. FriendsTargetRender (Soup `FriendsTargetRender` module)

| ID | Константа | Значение | Источник | Использование | Почему нужна | Статус |
|---|---|---|---|---|---|---|
| FR-001 | `COLOR_DEFAULT` | `Custom`, `Solo`, Soup palette | Soup `colormode`/`colorcount`/`gradientcolors` | Style | Палитра | `CANDIDATE` |
| FR-002 | `LEGACY_DEFAULT` | `Legacy`, `Capture`, optimal aim `false`, size `1` in `[0.5,1.5]` | Soup `rendertype`/`legacytexture`/`optimalaim`/`legacysize` | Legacy | Стиль | `CANDIDATE` |
| FR-003 | `GHOSTS_DEFAULT` | `Soft`, `Plasma`, length `1.3` in `[0.5,1.5]`, `Standard`, radius `1.6` in `[0.5,2]`, end `0.1`, start `0.7`, count `4` in `[1,8]`, subdivision `5` in `[1,8]` | Soup ghost settings | Ghosts | Стиль | `CANDIDATE` |
| FR-004 | `PRIORITY_DEFAULT` | `Friend`; show-on `Friends` | Soup `priority`/`showon` | Behavior | Приоритет | `CANDIDATE` |
| FR-005 | `BEHAVIOR_DEFAULT` | follow `5` s in `[0,10]`, speed `0.7` in `[0.5,2]`, max distance `128` in `[16,128]` | Soup `followtime`/`speedmod`/`maxdistance` | Behavior | Дальность | `CANDIDATE` |
| FR-006 | `FRIEND_RAYCAST` | friend not self, `3.3` blocks (`5.3` creative), target alive/not spectator, line of sight and `≤16` blocks | Soup `getFriendTarget`/`canFriendSeeTarget` | Tracking | Захват | `CANDIDATE` |
| FR-007 | `RENDER` | 500 ms fade, unique target keeps max animation, Self priority skips the local target, red hurt tint | Soup `onWorldRender` | Render | Отрисовка | `CANDIDATE` |
| FR-008 | `SHARED_STYLE` | `TargetRenderStyle` snapshot consumed by the same `TargetRenderRenderer` | Kuruma refactor | Render | Переиспользование | `CANDIDATE` |

`FR-001..008` stay `CANDIDATE` until a Soup 1.21.4 golden confirms the friend raycast, fade and
Ghosts animation. The local TargetRender module keeps its own settings; F028 only supplies the
shared style snapshot and the friend-specific tracking.


### 3.46. HandsShader (Soup `HandsShader` module)

| ID | Константа | Значение | Источник | Область | Назначение | Статус |
|---|---|---|---|---|---|---|
| HS-001 | `DUAL_DEFAULT` | `true`, main `Glass`, shader1 `Glow`, shader2 `Smoke`, blend `Add`, intensity `1.0`, strengths `1.0` | Soup `HandsShader` | Settings | Режим | `CANDIDATE` |
| HS-002 | `MODE_ORDER` | `None`, `Solid`, `Chroma`, `Balatro`, `Smoke`, `Stripes`, `Glow`, `Glass`, `Snow` | Soup `SelectSetting` | Settings | Порядок | `CANDIDATE` |
| HS-003 | `SOLID_DEFAULT` | `0xFFE91E63` / `0xFF9B59B6`, speed `0.5` в `[0.1,1]` | Soup `solidColor*`/`gradientSpeed` | Solid | Градиент | `CANDIDATE` |
| HS-004 | `CHROMA_DEFAULT` | speed `0.3` в `[0.05,1]`, saturation `0.5` в `[0.1,1]`, brightness `1.0` в `[0.5,1.5]` | Soup `chroma*` | Chroma | Параметры | `CANDIDATE` |
| HS-005 | `BALATRO_DEFAULT` | speed `0.5` в `[0.1,2]`, `0xFFDE443B`/`0xFF006BB4`/`0xFF162325`/`0xFF596600` | Soup `balatro*` | Balatro | Палитра | `CANDIDATE` |
| HS-006 | `SMOKE_DEFAULT` | `0xFF95A5A6`, intensity `1.0` в `[0.1,3]`, speed `0.5` в `[0.1,2]` | Soup `smoke*` | Smoke | Параметры | `CANDIDATE` |
| HS-007 | `STRIPES_DEFAULT` | `0xFF778889`/`0xFF5A6566`, width `0.3` в `[0.05,0.5]`, speed `0.3` в `[0.1,2]` | Soup `stripes*` | Stripes | Параметры | `CANDIDATE` |
| HS-008 | `SNOW_DEFAULT` | white `0xFFFFFFFF`, intensity `1.0` в `[0.1,3]`, speed `1.0` в `[0.1,2]`, 500 flakes | Soup `snow*` | Snow | Параметры | `CANDIDATE` |
| HS-009 | `GLOW_DEFAULT` | fill `true`, radius `0.04` в `[0.01,0.2]`, power `0.75` в `[0.1,2]`, `0xFF3498DB`, dispersion `5` в `[1,10]` | Soup `glow*`/`fillGlow` | Glow | Параметры | `CANDIDATE` |
| HS-010 | `GLASS_DEFAULT` | blur `50` в `[5,200]`, quality `10` в `[3,20]`, direction `10` в `[4,16]`, refraction `1.0` в `[0,3]`, brightness `1.1` в `[0.5,2]`, chromatic `true`, distortion `false`, hide hand `true`, background blur `70` в `[10,100]` | Soup `glass*` | Glass | Параметры | `CANDIDATE` |
| HS-011 | `DEPTH_MASK` | 3×3 min depth, `smoothstep(0.99, 0.98)`, discard `< 0.01` | Soup hand shaders | Render | Маска руки | `CANDIDATE` |
| HS-012 | `POST_CHAIN` | programmatic `PostChain`; copy main colour to a persistent target, sample that copy plus main depth, output through the alpha composite pass | Kuruma 1.21.11 bridge | Render | Пост-эффект | `CANDIDATE` |
| HS-013 | `HIDE_HAND` | hand colour −> dummy colour target, main depth preserved | Kuruma 1.21.11 bridge | Render | Скрытие руки | `CANDIDATE` |
| HS-014 | `DUAL_PASS` | two persistent effect targets + final blend pass; effect alpha is composited over the copied base colour | Soup `renderDualShader` | Render | Двойной режим | `CANDIDATE` |

`HS-001..014` stay `CANDIDATE` until a Soup 1.21.4 golden confirms the animated shader output,
glass blur sampling and the dual blend result.

### 3.47. Balancer (Soup `Balancer` module)

| ID | Константа | Значение | Источник | Область | Назначение | Статус |
|---|---|---|---|---|---|---|
| BA-001 | `FIX_TYPE_DEFAULT` | `Vanilla`; варианты `Vanilla`, `UHC`, `Pot`, `NethOP`, `SMP`, `Sword`, `Axe`, `Mace` | Soup `Balancer.fixType` | Settings | Тип балансировки | `CANDIDATE` |
| BA-002 | `FIX_TYPE_IDS` | `vanilla`, `uhc`, `pot`, `nethop`, `smp`, `sword`, `axe`, `mace` | Soup `rpcIcon` | Metadata | RPC-идентификатор | `CANDIDATE` |
| BA-003 | `MODULE_SHELL` | категория `MCTIERS`, одна настройка, по умолчанию выключен; у Soup-модуля нет network/hotbar backend | Kuruma infrastructure | Runtime | Оболочка модуля | `CANDIDATE` |

`BA-001..003` stay `CANDIDATE` because the visual-golden rule does not apply to a settings-only
module. The Soup source audit (2026-11-12) shows its `Balancer` only exposes `fixType` and
`rpcIcon()`/`is*()` helpers; the sole consumer is `DiscordManager`, which sets the Discord small
image. There is no MCTiers request and no hotbar-balance action to compare. Kuruma persists and
exposes the selected fix type but intentionally has no Discord RPC subsystem;
`BalancerFeatureTest` pins the default, option order and lowercase IDs.

---

## 6. Правило обновления

1. Взять константу из Soup.
2. Подтвердить golden screenshot.
3. Записать в таблицу.
4. Добавить тест, который ломается при изменении.
5. Поставить `VERIFIED`.

Кандидаты из аудита RECODE **не являются** подтверждёнными значениями Soup. Их нельзя считать финальными до проверки в 1.21.4-эталоне.

## 7. Performance audit: TargetRender persistent ghost buffer (2026-11-12)

The current 1.21.11 build was profiled on the dedicated server with all 49 features, GUI scale 2,
vsync off and maxFps 260. JFR showed `ByteBufferBuilder.reserve` as the largest Java
execution-sample bucket in the TargetRender ghost path. A prototype moved ghosts to a dedicated
128 KiB persistent `ByteBufferBuilder`/`BufferSource` while keeping the same vertices and draw
order.

A/B with the `ghost_buffer` toggle, six 15 s phases (off/on/on/off/on/off), `frames.log`:

- persistent ON: n=20760, mean 2.4403 ms, median 2.140 ms, p95 3.543 ms
- persistent OFF: n=23400, mean 2.1817 ms, median 1.941 ms, p95 3.110 ms

Earlier 8 s ABBA runs were contradictory (ON 2.0565 vs OFF 1.9981; then ON 2.1188 vs OFF 2.3146),
so the difference is dominated by scene/thermal variance. The longer run does not show a win. The
JFR stack reaches `ByteBufferBuilder.reserve` from `BufferBuilder.beginVertex` per vertex, not
only from buffer growth, so a larger/persistent buffer cannot remove the sampled cost. The
prototype was reverted; no code or visual baseline change was kept. Future TargetRender work must
target per-vertex emission or the native/vanilla path, not buffer capacity.
## 9. Direct POSITION_TEX_COLOR ghost writer rejected (2026-11-12)

A second prototype replaced `BufferBuilder` for the ghost quads with `GhostMeshWriter`: one
reserved block per frame, native position/ABGR/UV writes and a hand-built `MeshData`/`DrawState`.
The vertex bytes and draw state matched `BufferBuilder` in `GhostMeshWriterTest`, and JFR proved
the path executed (4 native ghost-writer samples, `ByteBufferBuilder.reserve` 0 in the ON
recording). However, the fallback `GhostBillboard.emit(VertexConsumer)` still appeared (37
samples) on frames whose caller is not a `BufferSource`, and the direct path adds its own draw and
buffer upload.

A/B on the actually compiled classes, two opposite-order 15 s runs:

- ON, run A: mean 2.0976 ms, median 1.860 ms; OFF: mean 2.0131 ms, median 1.789 ms
- ON, run B: mean 2.0511 ms, median 1.838 ms; OFF: mean 2.0005 ms, median 1.784 ms
- combined ON 2.0737 ms (~482 FPS) vs OFF 2.0067 ms (~498 FPS): about 3.3% slower on the direct path

An earlier apparent 3.5% win was invalid: that client had been launched before `GhostMeshWriter`
was compiled, so `ghost_mesh` was a no-op and the runs measured the same renderer. The class
timestamps and the JFR stacks caught the mistake. The prototype was reverted in `d8886af`; no
code or visual baseline change is kept. Future profiling must verify the actual runtime path first,
then use opposite-order A/B plus JFR stack evidence.
## 10. Current all-features baseline and category ablation (2026-11-12)

After rejecting both TargetRender buffer prototypes, the current 1.21.11 build was re-measured on
the dedicated server (WatermarkWorld-style scene, GUI scale 2, vsync off, maxFps 260,
`frames.log`). The first all-on phase contains JIT/GC warm-up; the stable phases are the useful
baseline:

- all 49 features on, stable phases: mean 2.0459 / 2.0280 ms, median 1.824 / 1.804 ms
- all features off: mean 1.2218 / 1.1949 / 1.1437 ms, median 1.149 / 1.117 / 1.071 ms
- stable all-on approx. 2.037 ms (~491 FPS) vs all-off approx. 1.187 ms (~843 FPS); the full
  feature set costs roughly 0.85 ms in this stress scene

A category ablation (12 s phases, order HUD/WORLD/PARTICLES/VISUALS/OTHER/CLIENT) was affected by
thermal drift (baseline start 2.0352 ms, end 2.2577 ms), so it is directional only:

- without HUD (20): 1.6273 ms
- without VISUALS (8): 1.7136 ms
- without WORLD (5): 2.0217 ms
- without PARTICLES (4): 2.0633 ms
- without OTHER (7): 2.2625 ms
- without CLIENT (4): 2.1089 ms

HUD and VISUALS are the two largest contributors; the other categories are within drift. A targeted
ModulesList A/B (on/off/off/on, 15 s) gave ON 1.9554 ms / OFF 1.8346 ms mean, i.e. about 0.12 ms in
this 49-row stress case. Its panel/text batches are already merged; a glyph-mesh cache would need a
safe render-state lifetime design and was not attempted speculatively.

The allocation audit of the same scene found per-frame arrays in `SdfPanelBatchRenderState.Builder`,
GUI bounds/submission wrappers, HandShader frame graph work and particle matrices. GC pauses were
12 events over 20 s, total 31.8 ms with an 11.9 ms maximum; the cost is real but not dominated by a
single safe-to-pool allocation. No allocation refactor was kept. This section records the current
ceiling and the reasons no further code change was committed in this pass.

## 11. Exact GUI bounds and endpoint-color shortcuts (2026-11-14)

The 1 ms JFR profile of the all-features, tick-frozen scene still put `GuiVertex.add` at the top of
the Kuruma render-thread frames. Its callers were text glyphs (75 of 102 samples), SDF panels (19)
and solid states (4); the remaining render-thread vertex time was vanilla entity model compilation,
not Kuruma. The following changes remove duplicated work without touching any vertex value:

- `GuiBounds` now has exact fast paths for translation-only and axis-aligned poses and a
  `computeInto` variant used by `GuiTextBatchRenderState.Builder` and
  `SdfPanelBatchRenderState.Builder`. Identity bounds are returned directly; translation-only bounds
  use four adds; rotated poses keep the original four-corner transform. `GuiBoundsTest` compares
  every path against vanilla `ScreenRectangle.transformMaxBounds` for identity, fractional
  translation, positive/negative axis-aligned scale and rotated poses, and verifies
  `computeInto` equals `compute`.
- `PaletteColor.mix`, `multiplyAlpha`, `fade(brighter, darker, index, time)` and
  `WorldGeometry.lerpToRed` return the exact endpoint for `progress <= 0` / `>= 1`. The previous
  formulas already produce those endpoints, so the shortcuts are bit-identical;
  `PaletteColorTest` pins the endpoint values and the precomputed-fade equality for five accents
  and six phase offsets. `TargetRenderRenderer` uses the precomputed brighter/darker accent for
  every ghost quad instead of recomputing both endpoints per vertex; this is the same
  frame-local color snapshot Soup uses.

JFR method shares (render thread, 1 ms sampling, all 49 features, tick-frozen):

| Frame | Before (GUI 500x263) | After (GUI 620x335) |
|---|---:|---:|
| `GuiVertex.add` | 102 / 759 = 13.44% | 90 / 797 = 11.29% |
| `GuiTextBatchRenderState$Builder.add` | 18 / 759 = 2.37% | 8 / 797 = 1.00% |
| `SdfPanelBatchRenderState$Builder.add` | 5 / 759 = 0.66% | 2 / 797 = 0.25% |
| `GuiBounds.compute` | 3 / 759 = 0.40% | 1 / 797 = 0.13% |
| `GuiBounds.computeInto` | - | 2 / 797 = 0.25% |

The two recordings were taken at different window sizes because the secondary monitor switched to
125% DPI scaling during the session, so their FPS means are not comparable and no FPS gain is
claimed. At the matching 1262x672 framebuffer, the old and new all-features frames had 0 differing
pixels in the hotbar crop and 0 differing pixels in the crosshair ink; the rest of the frame could not
be byte-compared because the after capture was not at the same tick-frozen world state. The
committed `current-hud` goldens are 1262x673, while the 125% DPI window can only produce 1262x672 or
1262x674, and the dev client was terminated by a concurrent run before a complete matched HUD
harness could finish. The bounds equivalence is therefore pinned by the vanilla comparison tests,
not by a full-frame 0 px claim. No draw call, vertex order, texture or color formula changed; the
compile, unit tests and bundle verification are green.