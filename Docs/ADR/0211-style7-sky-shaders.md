# ADR-0211 — Небо Rain (CustomSky) в SkyColor

Принято 2026-11-28.

## Сверка с эталоном

Эталон — `CustomSkyModule`, `render/shader/SkyShaderRenderer`, `SkyShaderUniforms` и
`MixinWorldRenderer.rain$renderCustomSky` Rain (CC0-1.0), шейдеры
`assets/rain/shaders/core/sky/{sky.vsh,sky,cinematic,nightfall,themed}.fsh`.

Настройка одна: «Шейдер» — Небесный (`sky`), Кинематографичный (`cinematic`), Сумеречный
(`nightfall`), Тематический (`themed`), по умолчанию первый.

- **Когда.** Хук на `HEAD` лямбды прохода неба `LevelRenderer` (`method_62215`; в ней диск неба,
  закат, солнце, луна, звёзды и тёмный диск, а в Энде — небо Энда). Если шейдер нарисован,
  лямбда отменяется: всё ванильное небо заменяется, солнце, луну, звёзды, облака неба и молнии
  шейдер рисует сам. Не нарисован (нет мира, камера не готова, шейдер не собрался) — ванильное
  небо остаётся.
- **Проход.** Экранный треугольник (`sky.vsh`: вершины из `gl_VertexID`, `ScreenPos` 0–2) без
  глубины, без записи глубины, без смешивания и отсечения граней, в основной кадр.
- **Uniform.** Время — секунды стенных часов с начала; цвет неба — `SkyRenderState.skyColor`;
  оси камеры — вперёд, влево, вверх (`Camera.forwardVector/leftVector/upVector`); солнце —
  `(−sin a, cos a, 0)` от угла солнца; `tan(fov/2)` и соотношение сторон; время суток —
  угол солнца по модулю 2π, делённый на 2π; дождь `1 − rainBrightness`, гроза — уровень грозы
  мира, оба прижаты к 0–1; туман — при включённом CustomFog цвет тумана и плотность / 100,
  иначе цвет неба и 0.

## Решение

`skycolor` получил вид шейдера `skyshadervariant` (`STYLE6` — небо Pulse поверх диска,
ADR-0179; `STYLE7` — небо Rain вместо прохода неба), режим `style7skymode`
(`SKY`, `CINEMATIC`, `NIGHTFALL`, `THEMED`, порядок эталона) и силу тумана на небе
`style7skyfog` (1; 0–1; шаг 0,01). Режим Pulse виден при виде `STYLE6`, режим и туман Rain —
при `STYLE7`, скорость `skyshaderspeed` — при обоих. Старые конфиги получают `STYLE6`, то есть
прежнее поведение.

`api/client/SkyShader` получил `replacesSky()` и `fogStrength()`. При `replacesSky()` хук
`SkyRendererMixin` (небо Pulse поверх диска) ничего не рисует, а новый хук
`LevelRendererMixin.kuruma$replaceSky` вызывает `RuntimeBridge.replaceSky` →
`render/Style7Sky.draw`. Мост берёт уровень грозы с учётом локальной погоды
(`VisualWeatherEnvironment`, как и дождь в `SkyRenderState`), а туман — из слота
`OverrideSlots.FOG`: если туман задан функцией `fog` и не убран (у варианта Pulse — не
`CLEAR` и не прозрачный цвет «оставить ванильный»), горизонт получает его цвет с силой
`style7skyfog`; иначе цвет неба и 0. Отрисовка без аллокаций: значения идут примитивами,
uniform-буфер один на всё время.

Шейдеры взяты из эталона (CC0-1.0, запись в `THIRD_PARTY_NOTICES.md`):
`style7_sky.vsh` — побайтно, `style7_sky_{sky,cinematic,nightfall,themed}.fsh` — строки 5–17
(тринадцать отдельных `uniform`) заменены одним блоком std140 `Style7Sky` с теми же именами и
порядком, остальной текст не менялся. Конвейеры Mojang принимают только блоки uniform.

## Сознательные отличия

- Небо Rain живёт в `skycolor`, а не в отдельной функции: у Strange Visuals одна функция неба, а цвет
  неба по-прежнему действует (он красит `skyColor`, который шейдер смешивает с зенитом).
- `tan(fov/2)` и соотношение сторон берутся из проекции, с которой рисуется мир (`1/m11` и
  `m11/m00`, как у неба Pulse): эталон считает их из угла обзора и окна, делённого на
  `AspectRatio.worldRatio`, а Strange Visuals меняет соотношение в самой матрице (`GameRendererMixin`),
  так небо совпадает с миром при любом соотношении.
- Время — общие часы шейдеров неба без предела шага (у Pulse 0,1 с), умноженные на
  `skyshaderspeed` (1 — как у эталона) и завёрнутые на 100 000 с; у эталона — время с запуска
  клиента без заворота. Начало отсчёта на вид не влияет.
- У эталона сила тумана — плотность CustomFog / 100 (по умолчанию 100). Своей плотности
  0–100 у тумана Strange Visuals нет, поэтому сила — отдельная настройка неба `style7skyfog` с тем же
  значением по умолчанию 1.

## Проверка

- `tools/verify/style7_sky_port_check.py <эталон>/shaders/core/sky
  modules/render/src/main/resources/assets/kuruma/shaders/core`: четыре неба × четыре направления
  камеры × четыре угла солнца × три сочетания дождя и грозы × туман вкл./выкл. × три времени
  (0; 37,25; 99 999,9) × два угла обзора и соотношения сторон — 2304 случая, все каналы всех
  пикселей float-кадра совпадают побитно (2026-11-28, llvmpipe, EGL): ALL IDENTICAL. Проверка
  ловит изменение константы экспозиции на 0,0001.
- `WorldFeaturesTest.style7SkyReplacesTheSkyWithFourModesItsOwnFogAndTheWallClock`,
  `style7SkyTimeFollowsTheWallClockWithoutTheSixthStylesLimit`, `SkyShaderClockTest`.
- [Игровые кадры](../evidence/2026-11-28/rain-port/README.md).
