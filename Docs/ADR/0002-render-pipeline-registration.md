# ADR 0002 — RenderPipeline registration and first GUI primitive

> **Статус:** `PROPOSED` — требует подписи владельца.  
> **Дата:** 2026-11-06  
> **Связано:** `003__RENDER_STACK.md`, `001__ARCHITECTURE.md`, `ADR/0001-platform-and-toolchain.md`

---

## 1. Контекст

- `003__RENDER_STACK.md` требует `RenderPipeline` + `RenderPipelines.register`.
- В official Mojang mappings `1.21.11` у `net.minecraft.client.renderer.RenderPipelines` нет публичного `register`; есть только статические vanilla-пайплайны и `getStaticPipelines()`.
- `RenderPipeline` можно собрать через `RenderPipeline.builder()` и передать в `GuiGraphics.fill`.
- `GlRenderPass.setPipeline` вызывает `GlDevice.getOrCompilePipeline` и компилирует пользовательский пайплайн по требованию.
- Для разблокировки HUD/GUI-паритета нужен первый реальный GUI-примитив.

## 2. Решение

- `kuruma-render` владеет константами пайплайнов в `dev.kuruma.render.Pipelines`.
- Первый пайплайн — `kuruma:pipeline/gui_solid`:
  - `POSITION_COLOR`, `QUADS`;
  - translucent blend;
  - `NO_DEPTH_TEST`, без записи глубины, без cull;
  - UBO `DynamicTransforms` и `Projection`.
- Шейдеры: `assets/kuruma/shaders/core/gui_solid.vsh/.fsh`.
- `KurumaRender.warmUp()` вызывает `GpuDevice.precompilePipeline` при первом GUI-кадре и явно логирует ошибку, если пайплайн не скомпилировался.
- Отрисовка идёт через `GuiGraphics.fill(pipeline, ...)`, то есть через ванильный `ColoredRectangleRenderState`.
- SDF-радиусы/softness и произвольные vertex attributes требуют отдельного `GuiElementRenderState` и hooks-side bridge; это вынесено в следующую render-задачу.

## 3. Последствия

Положительные:

- Не мутируем статический реестр vanilla-пайплайнов.
- Пользовательский пайплайн компилируется тем же Blaze3D-путём, что и vanilla.
- Появился проверяемый GUI-примитив для будущих HUD/GUI-фич.
- Ошибка шейдера видна в логе до первого видимого рисования.

Отрицательные:

- Первый кадр может оплатить стоимость компиляции шейдера; warm-up выполняется один раз.
- Пока поддерживаются только сплошные прямоугольники; SDF-скругления — следующая задача.
- `RenderPipelines.register` из `003__RENDER_STACK.md` в `1.21.11` недоступен; документ требует уточнения после утверждения ADR.

## 4. Проверка

- `:modules:render:test` — 3 теста (pipeline state, shader assets, zero-size guard).
- Devtools overlay: `kuruma_devtools:render_smoke` рисует 96×16 ARGB `0xCCFF00FF` в `(8,8)`.
- Clean-client bundle smoke: 5 модулей, `Kuruma render pipeline warmed up: kuruma:pipeline/gui_solid`.
- Screenshot: `tests/golden/kuruma-1.21.11/infra/gui_solid.png` (инфраструктурный smoke, не parity-эталон Soup).

## 5. Условия пересмотра

ADR пересматривается, если:

- в `1.21.11`/`26.x` появится публичный API регистрации пайплайнов;
- SDF-примитив потребует другого способа submission;
- owner отклонит ленивую компиляцию и потребует предварительный реестр.
