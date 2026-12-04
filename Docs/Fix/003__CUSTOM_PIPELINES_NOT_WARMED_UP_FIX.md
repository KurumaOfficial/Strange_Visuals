# 003 — Пользовательские пайплайны не прогревались

**Дата:** 2026-11-15 · **Модуль:** `render` · **Статус:** исправлено

## Симптом

В живом клиенте при первом тике:

```text
ERROR (Minecraft) Couldn't find source for VERTEX shader (kuruma:core/gui_solid)
ERROR (Minecraft) Couldn't find source for FRAGMENT shader (kuruma:core/gui_solid)
ERROR (Minecraft) Couldn't compile pipeline kuruma:pipeline/gui_solid: vertex shader kuruma:core/gui_solid was invalid
ERROR (kuruma/render) Kuruma pipeline kuruma:pipeline/gui_solid failed to compile
```

Все 12 пайплайнов Strange Visuals оказывались недееспособными, а их примитивы — пурпурными
placeholder'ами. Сборка и тесты при этом были зелёными: шейдеры существуют, формат верный.

## Причина

Две независимые ошибки, обе видны только в игре.

1. `GpuDevice.precompilePipeline(pipeline)` — перегрузка без `ShaderSource` — передаёт внутрь
   `null`. Движок ищет исходник только среди пайплайнов статического реестра
   (`RenderPipelines.getStaticPipelines()`), а пайплайн, собранный модом, туда не попадает.
   Публичного `RenderPipelines.register` в 1.21.11 нет, поэтому источник обязан передать сам мод.
2. Даже с источником, читающим файл через `ResourceManager`, файл не находится: в
   dev-окружении ресурсы мода лежат в его jar/каталоге классов, и `kuruma:shaders/...` не
   появляется в ресурс-паке. Проверено запуском: `Missing vertex shader source
   kuruma:shaders/core/gui_solid.vsh`.

## Исправление

`KurumaShaderSource` — реализация `ShaderSource`: читает `assets/<ns>/shaders/<path>.vsh|.fsh`
класс-лоадером модуля и кеширует текст на сессию. Прогрев вызывает
`precompilePipeline(pipeline, shaders)`.

Шейдеры Strange Visuals намеренно самодостаточны (нет `#moj_import`), поэтому сырой текст — полный шейдер.
Ресурс-пак их не переопределяет: это код мода, а не текстура (`ADR/0007`).

## Проверка

```text
[Render thread/INFO] (kuruma/render) Kuruma render pipelines warmed up:
kuruma:pipeline/gui_solid, kuruma:pipeline/sdf_panel, kuruma:pipeline/gui_text,
kuruma:pipeline/gui_invert, kuruma:pipeline/sdf_arc, kuruma:pipeline/gui_textured_additive,
kuruma:pipeline/gui_textured_screen, kuruma:pipeline/particle_additive,
kuruma:pipeline/particle_additive_overlay, kuruma:pipeline/particle_smoke,
kuruma:pipeline/trail_ribbon, kuruma:pipeline/target_circle_band
```

Живой клиент 1.21.11, `:devrun:runClient`, GPU-компиляция всех двенадцати пайплайнов.

## Как не повторить

Строка `Render ready`/`warmed up` в логе — обязательная проверка каждого гейта рендера. Тесты
сборки её не заменяют: они видят файлы, а не GLSL-компилятор.
