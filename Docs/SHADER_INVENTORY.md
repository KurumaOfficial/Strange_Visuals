# SHADER_INVENTORY — шейдеры Soup → 1.21.11

> **Статус:** `ACTIVE`  
> **Правило:** все шейдеры Soup переносятся и адаптируются под 1.21.11.  
> **Java-обёртки** пишутся заново; GLSL-математика сохраняется.
>
> **Историческая справка:** таблицы 1.1/1.3/1.4 — исходный план порта. Финальная архитектура
> заменила отдельные Soup-шейдеры объединёнными K1/K2/K5/K7 из раздела 2; статусы `TODO` в этих
> таблицах не описывают текущее состояние.

---

## 1. Инвентарь

### 1.1. `assets/minecraft/shaders/core`

| # | Шейдер | Пара | Целевой пайплайн | Статус |
|---|---|---|---|---|
| 1 | `round` | `.vsh` / `.fsh` / `.json` | `kuruma:sdf_shape_fill` | `TODO` |
| 2 | `round_inverted` | `.vsh` / `.fsh` / `.json` | `kuruma:sdf_inverted` | `TODO` |
| 3 | `blur` | `.vsh` / `.fsh` / `.json` | `kuruma:post/blur` | `TODO` |
| 4 | `arc` | `.vsh` / `.fsh` / `.json` | `kuruma:sdf_arc` | `TODO` |
| 5 | `arc_inverted` | `.vsh` / `.fsh` / `.json` | `kuruma:sdf_arc_inverted` | `TODO` |

### 1.2. `assets/holo/shaders/hand`

| # | Шейдер | Пара | Целевой пайплайн | Статус |
|---|---|---|---|---|
| 6 | `chroma` | `.vsh` / `.fsh` | `kuruma_features_client:hand/chroma` | `PORTED` |
| 7 | `solid` | `.vsh` / `.fsh` | `kuruma_features_client:hand/solid` | `PORTED` |
| 8 | `balatro` | `.vsh` / `.fsh` | `kuruma_features_client:hand/balatro` | `PORTED` |
| 9 | `smoke` | `.vsh` / `.fsh` | `kuruma_features_client:hand/smoke` | `PORTED` |
| 10 | `stripes` | `.vsh` / `.fsh` | `kuruma_features_client:hand/stripes` | `PORTED` |
| 11 | `glow` | `.vsh` / `.fsh` | `kuruma_features_client:hand/glow` | `PORTED` |
| 12 | `glass` | `.vsh` / `.fsh` | `kuruma_features_client:hand/glass` | `PORTED` |
| 13 | `snow` | `.vsh` / `.fsh` | `kuruma_features_client:hand/snow` | `PORTED` |
| 14 | `blend` | `.vsh` / `.fsh` | `kuruma_features_client:hand/blend` | `PORTED` |
| 14a | `composite` | `.fsh` | `kuruma_features_client:hand/composite` | `PORTED` |

### 1.3. `assets/minced/shaders/core`

| # | Шейдер | Пара | Целевой пайплайн | Статус |
|---|---|---|---|---|
| 15 | `rectangle` | `.vsh` / `.fsh` / `.json` | `kuruma:sdf_shape_fill` | `TODO` |
| 16 | `circle` | `.vsh` / `.fsh` / `.json` | `kuruma:sdf_circle` | `TODO` |
| 17 | `outline` | `.vsh` / `.fsh` / `.json` | `kuruma:sdf_shape_outline` | `TODO` |
| 18 | `blur` | `.vsh` / `.fsh` / `.json` | `kuruma:post/blur` | `TODO` |
| 19 | `texture` | `.vsh` / `.fsh` / `.json` | `kuruma:textured_quad` | `TODO` |
| 20 | `msdf_font` | `.vsh` / `.fsh` / `.json` | `kuruma:msdf_text` | `TODO` |

### 1.4. Include

| Файл | Назначение | Статус |
|---|---|---|
| `assets/minced/shaders/include/common.glsl` | SDF-функции | `TODO` |
| `assets/minecraft/shaders/include/common.glsl` | SDF-функции | `TODO` |

---

## 2. Kuruma infrastructure shaders

These are new Kuruma shaders, not Soup ports. They exist to validate the modern Blaze3D path before
the Soup shader port starts.

| # | Шейдер | Пара | Целевой пайплайн | Статус |
|---|---|---|---|---|
| K1 | `kuruma:core/gui_solid` | `.vsh` / `.fsh` | `kuruma:pipeline/gui_solid`, `kuruma:pipeline/trail_ribbon` | `PORTED` (new) |
| K2 | `kuruma:core/sdf_panel` | `.vsh` (`sdf_rect.vsh`) / `.fsh` | `kuruma:pipeline/sdf_panel` | `PORTED` (merged fill/outline) |
| K3 | `kuruma:core/gui_text` | `.vsh` / `.fsh` | `kuruma:pipeline/gui_text` | `PORTED` (new) |
| K5 | `kuruma:core/sdf_arc` | `.vsh` / `.fsh` | `kuruma:pipeline/sdf_arc` | `PORTED` (new) |
| K6 | `kuruma:core/particle_textured` | `.vsh` / `.fsh` | `kuruma:pipeline/particle_additive`, `kuruma:pipeline/particle_additive_overlay`, `kuruma:pipeline/particle_smoke` | `PORTED` (new) |
| K7 | `kuruma:core/gui_textured` | `.vsh` / `.fsh` | `kuruma:pipeline/gui_textured_additive`, `kuruma:pipeline/gui_textured_screen` | `PORTED` (new) |

K6 is the first world-space Kuruma shader: Soup's textured quad batch (`POSITION_TEX_COLOR`, depth
test on, depth write off, no cull). Three pipelines share it: additive `SRC_ALPHA, ONE` for
particles, circles, Ghosts Plasma and the depth-tested Legacy reticle, the same blend without a
depth test for the visible Legacy reticle, and the screen blend `ONE, ONE_MINUS_SRC_COLOR` for
Ghosts Smoke.
The features consume them through cached `KurumaRenderTypes.additiveTextured`/`smokeTextured` render
types; `KurumaRender.warmUp` precompiles both pipelines together with the GUI pipelines.

K2 now also carries per-vertex four-corner colors through
`SdfGradientRectangleRenderState`; this is the same shader and pipeline, not a separate Soup
port. The HSV picker uses it for the SV square and the alpha overlay. Evidence:
`SdfGradientRectangleRenderStateTest`, `ColorPickerGeometryTest` and
`tests/golden/kuruma-1.21.11/gui/theme1/color-picker.png`.

The `F019 Watermark` component icons use vanilla `RenderPipelines.GUI_TEXTURED`; no new Kuruma
shader or pipeline is introduced. A linear-filter check against Soup's image renderer remains part
of the Watermark golden task.

The `F010 HotBar` items, status-bar icons and experience icon use the vanilla item/`GUI_TEXTURED`
paths; the HotBar panel/selection/bars reuse `sdf_panel` and `gui_text`. No new shader
is introduced.

The `F020 CrossHair` default Cross uses `GuiSolidRenderState` on the existing `gui_solid` shader;
invert mode uses the same shader with Blaze3D `BlendFunction.INVERT` (`kuruma:pipeline/gui_invert`).
Blob reuses `sdf_panel`; Ring attack progress uses the new `core/sdf_arc` shader. The new
`sdf_arc.vsh`/`sdf_arc.fsh` pair and `kuruma:pipeline/sdf_arc` are introduced for this primitive.

The `F013 ModulesList` rows reuse `sdf_panel` for the 3 px rounded panel, `gui_solid`
for the 2.5 px side line and `gui_text` for the Inter 15 names. No new shader file is introduced.

The `F018 TargetHud` panel/health bar reuse `sdf_panel`, names and HP strings use
`gui_text`, the skin face uses vanilla `GUI_TEXTURED`, and the textured particle atlases now use K7's
`gui_textured_additive` pipeline with alpha-normalized RGBA textures. Cube/Pyramid particles draw
the `5 × size` bloom before their wireframes, and Network2D links use `KurumaRender.line` on the
existing `gui_solid` pipeline. The item-use progress ring reuses the new `core/sdf_arc` shader.

The `F016 Potions` panel/header reuse `sdf_panel`, the header and effect rows use
`gui_text`, and the header icon plus vanilla `Gui.getMobEffectSprite` effect sprites use
`RenderPipelines.GUI_TEXTURED`. No new shader or pipeline is introduced.

The `F012 Inventory` panel/header reuse `sdf_panel` and the header uses `gui_text` plus
the `GUI_TEXTURED` icon. Live inventory stacks are drawn through vanilla `GuiGraphics.renderItem`
and `renderItemDecorations` under a 0.5 pose scale; no Kuruma shader is introduced.

The `F017 ScoreBoard` panel/header reuse `sdf_panel` and all title/entry text uses
`gui_text`. The replacement panel is accompanied by a new `VanillaHudElement.SCOREBOARD` bit and a
`GuiMixin` cancellation of the vanilla sidebar; no shader or pipeline is introduced.

The `F015 PlayerInfo` panels reuse `sdf_panel`, values use `gui_text`, separators use
the `gui_solid` quad and the LA icon masks use `GUI_TEXTURED` after alpha normalization. TPS is fed
by a read-only `ClientPacketListenerMixin` hook on `handleSetTime`; no shader or pipeline is
introduced.

The `F007 BossBars` tracks/washes/progress fills reuse `sdf_panel`, the squared growing edge and
names use `gui_solid`/`gui_text`. The vanilla overlay is suppressed by `BossBarHudMixin`, which also
exposes the live `events` map through the `BossBarSource` interface; no shader or pipeline is
introduced.

The `F023 NoFire` feature does not add GUI draws: `ScreenEffectRendererMixin` edits the vanilla fire
overlay pass (cancel, pose translate, quad alpha) through the `FireOverlayService` volatile state. No
shader or pipeline is introduced.

The `F021 Icons` feature has no draws of its own. Its shared `IconStyle` only selects the tint passed
to existing `GUI_TEXTURED` icon blits and toggles Watermark/PlayerInfo component icons; no shader or
pipeline is introduced.

The `F008 Consumable` panel reuses `sdf_panel`; item cells use vanilla
`GuiGraphics.renderItem` and `renderItemDecorations` under the configured pose scale. No shader or
pipeline is introduced.

The `F009 CoolDowns` panel/header reuse `sdf_panel`, names/timers use `gui_text`, the
clock icon uses `GUI_TEXTURED` and row item icons use `GuiGraphics.renderItem` at half scale.
Cooldown data arrives through a read-only `ClientPacketListenerMixin` hook on `handleItemCooldown`
and the `CooldownFeedService` queue; no shader or pipeline is introduced.

The `F022 ItemOverlay` durability bar and cooldown bar use vanilla `GuiGraphics.fill` with
`RenderPipelines.GUI`, the cooldown ring reuses `kuruma:pipeline/sdf_arc`, the stack count uses
`gui_text` (or the vanilla font) and the item scale is a pose transform around the core item draw.
No shader or pipeline is introduced.

The `F035 Fog` feature reuses the vanilla `Fog` UBO shader path: `FogRendererMixin` only rewrites
the color and distance args before `FogRenderer.updateBuffer`. No shader or pipeline is introduced.

The `F043 AspectRatio` feature reuses the vanilla level perspective shader path: `GameRendererMixin`
only replaces the `m00` element of the matrix built by `GameRenderer.getProjectionMatrix`. No shader,
pipeline or extra matrix allocation is introduced.

The `F036 Gps` arrow and marker use vanilla `GUI_TEXTURED` through a custom `GuiElementRenderState`
with four per-vertex colors (`GpsTextureQuad`); the distance text uses `gui_text`. No shader or
pipeline is introduced.

The `F034 Bright` feature reuses the vanilla lightmap path: `LightTextureMixin` only replaces the
gamma local before the lightmap UBO is rebuilt. No shader or pipeline is introduced.

The `F037 Light` feature reuses the same lightmap path: two `@ModifyArg` hooks replace the
`SkyLightColor` and `AmbientColor` vectors in the vanilla lightmap UBO. No shader or pipeline is
introduced.

The `F038 Time` feature reuses the vanilla client-world time path: `ClientLevelDataMixin` only
replaces the `setDayTime` argument. No shader or pipeline is introduced.

The `F044 EndCrystal` feature reuses the vanilla `beaconBeam` entity render type through
`SubmitNodeCollector.submitCustomGeometry`; only the model texture, pose snapshots and per-part
colors are custom. No shader or pipeline is introduced.

The `F026 BlockHighLight` feature reuses the vanilla `debug_quads` and `lines` render types in the
`BEFORE_BLOCK_OUTLINE` pass; the fill and 2 px outline are emitted as ordinary vertices through the
world `MultiBufferSource`. No shader or pipeline is introduced.

The `F030 Hitboxes` feature reuses the same `debug_quads` and `lines` render types in
`WorldRenderEvents.AFTER_ENTITIES`, emitted in separate passes because a shared world buffer source
ends the previous batch when another render type is requested. No shader or pipeline is
introduced.

The `F046 HitSounds` feature registers 16 vanilla-namespace sound events and reuses
`ClientLevel.playSound` through one volume `@ModifyVariable`; it introduces no shader, render type
or pipeline.

The `F040 HitBubbles` feature reuses `kuruma:core/particle_additive` through
`KurumaRenderTypes.additiveTextured` and the shared `WorldBillboard.cameraFacing` helper with the four
circle masks. It reuses the K6 pipeline instead of introducing a separate shader or render type.

The `F001 FakePlayer` feature reuses the vanilla `RemotePlayer` entity and player renderer. It
introduces no custom shader, render type or pipeline.

The `F031 JumpCircles` feature reuses `kuruma:core/particle_additive` through
`KurumaRenderTypes.additiveTextured` and the shared `WorldBillboard.groundPlane` helper with the four
circle masks and one batch flush per frame. It reuses the K6 pipeline instead of introducing a
separate shader or render type.

The `F027 ChinaHat` feature reuses the vanilla `debugQuads` (cone fill, both sides) and `lines`
(brim outline) render types in `WorldRenderEvents.AFTER_ENTITIES`, with one flush after both passes.
It introduces no custom shader, render type or pipeline.

The `F048 NameProtect` feature rewrites the input string of `StringDecomposer.iterateFormatted`
before the existing GUI/text pipelines consume it. It introduces no shader, render type or
pipeline.

The `F029 HandsShader` feature adds ten Kuruma shaders under `assets/kuruma_features_client/shaders/hand/` (`solid`, `chroma`, `balatro`, `smoke`, `stripes`, `snow`, `glow`, `glass`, `blend`, `composite`). They reuse the vanilla `core/screenquad` vertex shader and `minecraft:globals.glsl`, and share one std140 `HandUniforms` block. `HandShaderRenderer` builds a programmatic `PostChain`: a `post/blit` pass copies the main colour into a persistent target, effect passes sample that copy plus the main depth buffer, a final `hand/blend` pass combines dual-mode effects, and `hand/composite` applies the effect alpha over the copied base colour before writing `minecraft:main`. Glass hide-hand redirects hand colour to a dummy `TextureTarget` while depth stays in the main target. The chain is rebuilt when a setting changes.

The `F045 HandTweaks` feature only transforms the existing first-person item pose through
`PoseStack`; the vanilla item render types and pipelines stay in use. It introduces no shader,
render type or pipeline.

The `F033 Trails` feature batches ribbons through `kuruma:pipeline/trail_ribbon`, a second pipeline
on the texture-free `core/gui_solid` shader: `POSITION_COLOR` quads, `LEQUAL` depth test, depth
write off, no cull and `SRC_ALPHA, ONE_MINUS_SRC_ALPHA` blending, mirroring Soup's custom
`POSITION_COLOR` layer. Debug edges reuse `lines`. Tail billboards use
`kuruma:core/particle_textured` through `KurumaRenderTypes.additiveTextured` with the Soup firefly
texture, matching Soup's additive `SRC_ALPHA, ONE` Tail batch. `KurumaRender.warmUp` precompiles
`trail_ribbon` as well.

The `F032 TargetRender` feature uses `KurumaRenderTypes.additiveOverlayTextured` for a visible
Legacy target and `KurumaRenderTypes.additiveTextured` for an invisible one or Ghosts Plasma,
`KurumaRenderTypes.smokeTextured` for Ghosts Smoke and the shared `WorldBillboard.cameraFacing`
helper; Circle uses `lines`. `PARTICLE_ADDITIVE_OVERLAY` is a third pipeline on the same K6 shader,
with the depth test disabled for Soup's visible-target reticle. `F028 FriendsTargetRender` shares
the same renderer and style snapshot, so it adds no new shader or pipeline either.

The shared particle engine (`F042 TotemParticles`, `F041 HitParticles`, `F039 AmbientParticles`
and `F047 KillEffect`) uses `kuruma:core/particle_textured` for textured modes and `lines` for
Cube/Pyramid/Network. Cube/Pyramid also emit Soup's `5 × scale` `bloom_small` glow through the same
additive render type before their line geometry. The Ambient firefly trail and Trails Tail also use
the same additive pipeline through `KurumaRenderTypes.additiveTextured`, matching Soup's
textured-particle blend.

`F014 Notifications` reuses the existing HUD SDF panels, `GUI_TEXTURED` for the bell icon and the
Inter font. It introduces no custom shader, render type or pipeline.

`F011 HotKeys` reuses the same HUD SDF panel and `GUI_TEXTURED` for the keys icon, with the Inter
fonts. It introduces no custom shader, render type or pipeline.

`F024 TabList` reuses vanilla `GuiGraphics.fill`, `GUI_TEXTURED` for the 10 px client-user badge and
the vanilla font for the tab-list overlay. It introduces no custom shader, render type or pipeline.

`F049 Trinket` draws the inventory icon, trail points and textured particles through vanilla
`RenderPipelines.GUI_TEXTURED`; Cube/Pyramid wireframes and Network2D links reuse `gui_solid` through
`KurumaRender.line`. Cube/Pyramid particles draw the `5 × size` `bloom.png` glow before their
wireframes. K7 reuses the vanilla `POSITION_TEX_COLOR` textured-quad contract with two Soup blends:
`gui_textured_additive` (`SRC_ALPHA, ONE`) for particles/bloom and `gui_textured_screen`
(`ONE, ONE_MINUS_SRC_COLOR`) for the trail. The icon still uses the vanilla `GUI_TEXTURED` path; no
per-frame pipeline allocation is introduced and both pipelines are precompiled in `KurumaRender`
warm-up.

K2 also draws the real border ring: a negative packed thickness selects the outline branch, which
subtracts the inner SDF from the outer SDF, so a panel's 70% fill stays translucent instead of being
covered by an opaque outline rectangle. Fills and outlines therefore share one pipeline, and a
fill submitted immediately before its outline merges into a single draw. `HudPaint.panel` uses it
for every HUD panel. The vertex order and fragment math of both branches are unchanged; pixel
parity was verified on the static module-list capture.

Evidence: `:modules:render:test`, clean-client bundle smoke and
`tests/golden/kuruma-1.21.11/infra/gui_pipelines.png`. These are infrastructure smokes, not Soup
parity baselines.

`gui_text` is the first batched text path. Inter and Inter Bold atlases are generated offline by
`tools/FontAtlasGenerator.java` and shipped as PNG + JSON; the runtime only uploads the atlas and
builds quads, with no AWT classes loaded. Every string submits one render state with one quad per
glyph. Font sizes use the Soup convention (`14` = 7 GUI pixels).

The default GUI Theme 1 shell is captured in
`tests/golden/kuruma-1.21.11/gui/theme1/default.png`. It exercises all three pipelines, the category
rail, feature cards and the enum/boolean/number setting rows.

---

## 3. Правила порта

1. Удалить старый `.json`-описатель; пайплайн создаётся кодом.
2. Привести `#version` и uniform-блоки к 1.21.11.
3. Сохранить визуальную математику:
   - радиусы;
   - softness;
   - толщина;
   - градиенты;
   - blur taps;
   - distortion/refraction;
   - blend-режимы.
4. Каждый пайплайн получает:
   - `RenderPipeline` с `withLocation`, `withVertexShader`, `withFragmentShader`, `withSampler`, `withUniform`, `withBlend`, `withVertexFormat`;
   - warm-up;
   - визуальный тест.
5. Никаких `RenderSystem.setShader`/`BufferRenderer`.
6. Никаких глобальных GL-состояний.
7. Для пост-эффектов — `PostEffectProcessor` + `post_effect/*.json`.

---

## 4. Чек-лист шейдера

- [ ] GLSL-файлы на месте.
- [ ] Pipeline создан и прогрет.
- [ ] Sampler/uniform объявлены.
- [ ] Blend/depth/cull заданы.
- [ ] Warm-up без ошибок.
- [ ] Визуальный тест Soup vs Kuruma.
- [ ] Нет запрещённых API.
- [ ] Нет per-frame allocations в обёртке.
- [ ] Статус `PORTED` + ссылка на тест.
