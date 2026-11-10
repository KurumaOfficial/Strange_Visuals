# 003 — Render Stack 1.21.11

> **Статус:** `FROZEN`  
> **Основа:** `000__PROJECT_CONSTITUTION.md`, `001__ARCHITECTURE.md`, `002__VISUAL_PARITY.md`  
> **Платформа:** Minecraft `1.21.11`, Fabric, Java 21

---

## 1. Цель

Построить максимально быстрый рендер, который физически возможен для Fabric-мода на 1.21.11, **без потери визуала Soup**.

Ключевая формула:

> Не «больше технологий», а **ноль лишних draw call, ноль лишнего overdraw, ноль аллокаций в кадре**.

---

## 2. Обязательный API

Только официальный Blaze3D 1.21.11:

| Задача | API |
|---|---|
| Пайплайны | `RenderPipeline`, `RenderPipelines.register` |
| Регистрация | `com.mojang.blaze3d.pipeline.RenderPipeline` |
| Отрисовка | `RenderPass`, `CommandEncoder`, `GpuDevice` |
| Вершины | `GpuBuffer`, `ByteBufferBuilder`, `MeshData` |
| GUI | `GuiRenderState`, `SimpleGuiElementRenderState`, `Matrix3x2fStack` |
| Пост-эффекты | `PostEffectProcessor`, `assets/<ns>/post_effect/*.json` |
| Мир | `WorldRenderEvents` (extraction/render split) |
| Таймеры | `GpuQuery` через `CommandEncoder.timerQueryBegin/End` |

### 2.1. Запрещено

- `RenderSystem.setShader`, `ShaderProgramKeys`, `BufferRenderer`.
- Старые `.json`-описатели core-шейдеров.
- Прямые `GL11`/`GL20` вызовы, кроме документированных исключений.
- `MatrixStack` в GUI-коде (только `Matrix3x2fStack`).
- Полноэкранный blur каждый кадр.
- Per-shape и per-glyph draw call.
- AWT-шрифты в runtime.
- Свои FBO-цепочки на каждый элемент.

---

## 3. Архитектура рендера

```text
kuruma-render
├── pipeline/
│   ├── PipelineRegistry       регистрация и warm-up
│   ├── SdfPipelines           fill/stroke/gradient/shadow/arc
│   ├── MsdfPipeline           текст
│   ├── TexturePipelines       GUI-текстуры, иконки, скины
│   └── WorldPipelines         линии, заливки, текстуры мира
├── batch/
│   ├── ShapeBatch             SDF-квады
│   ├── TextBatch              MSDF-глифы
│   ├── TextureBatch           текстурированные квады
│   └── ScissorBatch           группировка по scissor
├── font/
│   ├── MsdfAtlas              офлайн-атлас
│   └── TextLayout             ширина, kerning, wrap
├── post/
│   ├── BlurChain              downsample + composite
│   └── EffectChain            glass/hand/screen
├── world/
│   ├── WorldBatch             3D-геометрия
│   └── ParticleBatch          частицы
└── util/
    ├── Projection              world → screen
    └── RenderMath              безопасная математика
```

Слои не знают о фичах. Фичи рисуют через публичный API `kuruma-render`.

---

## 4. Пайплайны

### 4.1. SDF

Один базовый пайплайн `kuruma:sdf_shape`:

- vertex: `POSITION_TEXTURE_COLOR_NORMAL` или эквивалент;
- fragment: SDF-функция;
- uniforms: размер, радиусы, толщина, softness, 4 цвета, outline;
- per-corner маска: отрицательный `UV2.x` хранит `(radius << 4) | mask`; `15` — все четыре угла, split-панели используют `3`/`12`;
- Soup `thickness`/`softness` задаются в физических пикселях; Kuruma SDF принимает GUI-пиксели, поэтому значения умножаются на `0.5` (2 -> 1, 3 -> 1.5);
- текст: Soup сдвигает глифы на `-3` GUI px перед масштабированием; `KurumaFont` повторяет этот baseline, поэтому координаты Soup можно передавать без ручной поправки;
- blend: translucent;
- depth: off для GUI/HUD, on для мира.

Варианты:

| Pipeline | Назначение |
|---|---|
| `sdf_shape_fill` | заливка, градиент, per-corner radius |
| `sdf_shape_outline` | обводка |
| `sdf_shape_shadow` | тень/glow |
| `sdf_arc` | дуги, кольца, progress |
| `sdf_inverted` | XOR/invert-режимы |

Правило: **один draw call на все фигуры одного пайплайна в кадре**, если scissor не меняется.

### 4.2. MSDF

`kuruma:msdf_text`:

- офлайн-атлас (Inter/аналог, кириллица, латиница, иконки);
- `median`-режим, range 8;
- один `GpuBuffer` на все глифы кадра;
- per-glyph данные в вершинах: позиция, UV, цвет;
- ширина текста кэшируется по `(font, size, text)`;
- нет AWT, нет `getAllFonts()`.

### 4.3. Текстуры

`kuruma:textured_quad`:

- GUI-иконки, скины, предметы;
- `POSITION_TEXTURE_COLOR`;
- sampler `Sampler0`;
- батчинг по текстуре;
- для предметов использовать ванильный `DrawContext.drawItem`, если батчинг невозможен без потери корректности.

### 4.4. Мир

| Pipeline | Назначение |
|---|---|
| `world_lines` | hitboxes, trails, outlines |
| `world_filled` | ESP-заливки |
| `world_textured` | иконки, скины, beam |
| `world_text` | MSDF в мире |

Правила:

- геометрия строится в extraction-фазе;
- рисование — в render-фазе;
- frustum culling до добавления вершин;
- LOD для частиц и trails;
- никаких per-entity `MatrixStack` без необходимости.

---

## 5. Батчинг

### 5.1. Общие правила

1. Один `GpuBuffer` на пайплайн на кадр.
2. Сортировка: pipeline → scissor → texture.
3. Минимум переключений состояния.
4. Никаких uniform-обновлений на каждый элемент: данные в вершинах или в одном UBO на кадр.
5. Пул `ByteBufferBuilder`/`Matrix4f`/`Vector4f`.
6. Ноль `new` в hot path.

### 5.2. GUI

- `GuiRenderState` собирает элементы.
- `SimpleGuiElementRenderState` — один объект на пачку, не на элемент.
- Scissor — через `DrawContext.enableScissor`.
- При смене scissor — flush пачки.
- Кэш статических слоёв: фон меню, панели, иконки.

### 5.3. Текст

- Строка → один `TextBatch.Entry`.
- Глифы пишутся в общий буфер.
- Кэш ширины и переносов.
- Никаких `String.format` в рендере; числа кэшируются.

### 5.4. Частицы

- Structure of Arrays: позиция, скорость, цвет, жизнь, размер.
- Пул фиксированного размера.
- Spatial grid для связей.
- Батч по текстуре/типу.
- Жёсткий cap: настраиваемый, по умолчанию безопасный.
- Никаких `Future.get()` в render thread.

---

## 6. Blur и пост-эффекты

### 6.1. Blur

- Только через `PostEffectProcessor` + `post_effect/blur.json`.
- Downsample: 1/2 → 1/4 → 1/8.
- Два прохода Gaussian (H/V).
- Только dirty-регионы, если возможно.
- Кэш: если сцена и регион не менялись — не пересчитывать.
- Полноэкранный blur каждый кадр запрещён.

### 6.2. Glass/hand

- `PostEffectProcessor` с color+depth sampler.
- Один проход на эффект.
- Не более одного full-screen прохода на эффект за кадр.
- Параметры — в UBO, не в per-draw uniform.

### 6.3. Память

- Все FBO — в разумном разрешении.
- Освобождение при resize/world disconnect.
- Бюджет VRAM: < 256 MB.
- Запрещено держать 7 full-res FBO, как в старом Holo.

---

## 7. Шейдеры Soup → 1.21.11

### 7.1. Инвентарь

| Группа | Шейдеры | Куда |
|---|---|---|
| `minecraft/core` | `round`, `round_inverted`, `blur`, `arc`, `arc_inverted` | `sdf_shape`, `sdf_arc`, `post/blur` |
| `holo/hand` | `chroma`, `solid`, `balatro`, `smoke`, `stripes`, `glow`, `glass`, `snow`, `blend` | post/hand pipelines |
| `minced/core` | `rectangle`, `circle`, `outline`, `blur`, `texture`, `msdf_font` | `sdf_shape`, `sdf_arc`, `textured_quad`, `msdf_text`, `post/blur` |
| include | `common.glsl` | общие SDF-функции |

### 7.2. Правила порта

- Каждый пайплайн получает уникальный `Identifier` в namespace `kuruma`; не использовать `minecraft:core/*` для своих шейдеров.
- Все пайплайны прогреваются после загрузки шейдеров, до первого кадра с HUD/GUI.
- Если шейдер не загрузился — видимый degraded-статус, не тихий fallback.
- Sampler/uniform имена фиксируются в одном месте и проверяются тестом.

- GLSL-математика сохраняется.
- Java-обёртки пишутся заново.
- `#version` и uniform-блоки приводятся к 1.21.11.
- Старые `.json`-описатели удаляются; пайплайн регистрируется кодом.
- Каждый шейдер получает визуальный тест.
- Список портированных шейдеров — в `Docs/SHADER_INVENTORY.md`.

---

## 8. Производительность

### 8.1. Бюджеты

| Метрика | Бюджет |
|---|---|
| HUD CPU | < 0.5 ms/кадр |
| HUD GPU | < 2 ms при 1080p |
| Draw calls HUD | 1–2 на пайплайн |
| Blur | только 1/4–1/8, dirty-регионы |
| VRAM | < 256 MB |
| Аллокации в кадре | 0 в hot path |
| FPS | 144+ на средней GPU при 1080p; 60+ при 4K с эффектами |

### 8.2. Измерение

- `GpuQuery` — GPU-время.
- JFR/Spark — CPU, аллокации.
- Счётчик draw call — собственный.
- VRAM — по размерам FBO/текстур.
- Профилирование на 1080p, 1440p, 4K.

### 8.3. Правило оптимизации

1. Сначала убрать лишние draw call.
2. Потом — overdraw.
3. Потом — аллокации.
4. Потом — математику.
5. Остановиться, когда GPU-bound.

---

## 9. Приёмка

- [ ] Все пайплайны зарегистрированы и прогреты.
- [ ] Нет запрещённых API.
- [ ] Нет per-shape/per-glyph draw call.
- [ ] Blur не выполняется каждый кадр без необходимости.
- [ ] Нет аллокаций в hot path.
- [ ] Бюджеты выполнены на 1080p/1440p/4K.
- [ ] Все 20 шейдеров Soup портированы.
- [ ] Визуальный diff = 0 для мод-пикселей.
- [ ] Game-test и bundle smoke зелёные.
