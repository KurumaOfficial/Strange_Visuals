# 006 — Инвентаризация оригинала Holo (413 Java-файлов)

Источник: `Holo_Visuals_RECODE/Docs/FILE_CHECKLIST.md` (685 строк). Список описывает **оригинал**
`Holo_Visuals/padej/holo/`, а не RECODE и не Strange Visuals. Он нужен только для оценки объёма будущих
переносов; копировать из него код нельзя.

## 1. Проверка счётчика

Я пересчитал пункты `*.java` по разделам файла: ровно **413**, сумма сходится с заявленной в
`FILE_CHECKLIST.md:4`. Это внутренняя согласованность документа. Сам оригинальный репозиторий
`Holo_Visuals/padej/holo/` в рабочем окружении отсутствует, поэтому сверить список с деревом
оригинала нельзя; статус — «счётчик верен, внешняя инвентаризация не подтверждена».

## 2. Верхний уровень

| Пакет | Файлов | Что внутри |
|---|---:|---|
| `api/` | 122 | контракты, настройки, события, стили, системные интерфейсы |
| `base/` | 59 | утилиты: render, color, math, animation, particles, spatial |
| `core/` | 10 | ядро, клиентские/серверные слушатели |
| `implement/` | 185 | функции, HUD, меню, стили, события, файлы |
| `mixins/` | 36 | 34 миксина + 2 accessor |
| `tools/` | 1 | `TextureCryptoTool` |
| **Итого** | **413** | |

## 3. Ключевые подпакеты

### API (122)

| Подпакет | Файлов |
|---|---:|
| `api/feature/module/` | 9 |
| `api/feature/module/setting/` | 3 |
| `api/feature/module/setting/implement/` | 10 |
| `api/style/` + `gui/` + `hud/` + `theme/` + `user/` | 28 |
| `api/system/` (activity, animation, discord, draw, font, localization, logger, shape, sound) | 32 |
| `api/event/` (events, callables, types) | 7 |
| `api/file/` (base, exception, impl) | 12 |
| `api/repository/` (box, client, config, friend) | 7 |
| `api/feature/draggable/` | 3 |
| `api/accessor/` | 1 |

### Base (59)

| Подпакет | Файлов |
|---|---:|
| `base/util/render/` + `shader/` | 18 |
| `base/util/color/` | 7 |
| `base/util/other/` | 7 |
| `base/util/animation/` | 3 |
| `base/util/math/` | 3 |
| `base/util/particle/` | 3 |
| `base/util/spatial/` | 3 |
| `base/util/entity/`, `item/`, `logger/`, `texture/`, `world/`, `compat/` | 9 |
| `base/` + `base/trait/` | 6 |

### Implement (185)

| Группа | Файлов |
|---|---:|
| `implement/features/draggables/` (вкл. particles, playerinfo, watermark) | 29 |
| `implement/features/modules/` (client, hud, mctiers, other, particles, visuals, world) | 58 |
| `implement/menu/` (components, category, module, other, settings, window) | 43 |
| `implement/styles/` (gui, gui/minced, hud, hud/renderers) | 34 |
| `implement/events/` (container, item, keyboard, packet, player, render) | 18 |
| `implement/files/` | 1 |
| **Итого** | **185** |

### Mixins (36)

- 34 обычных миксина: `MinecraftClient`, `TitleScreen`, `SplashOverlay`, `InGameHud`, `GameRenderer`,
  `WorldRenderer`, `PlayerEntityRenderer`, `EntityRenderer`, `LightmapTextureManager`,
  `BackgroundRenderer`, `ClientWorld`, `ClientWorldProperties`, `PlayerListHud`, `Scoreboard`,
  `TextVisitFactory`, `MultiplayerScreen`, `KeyBinding`, `Keyboard`, `Mouse`, `HeldItemRenderer`,
  `ClientPlayerEntity`, `ClientPlayerInteractionManager`, `ClientPlayNetworkHandler`,
  `EndCrystalEntityRenderer`, `Entity`, `LivingEntity`, `ItemCooldownManager`, `DrawContext` и др.;
- 2 accessor-миксина.

Это снимок 1.21.4/Yarn. Имена и сигнатуры не переносятся: для 1.21.11 нужен отдельный слой
`Yarn → Mojang` и проверка каждого target по JAR.

## 4. Что из этого объёма реально относится к Strange Visuals

- 19 текущих функций Strange Visuals соответствуют 19 Holo-функциям (см. `005__FEATURE_TRANSFER_MAP.md`);
- ещё 31 функция Holo не реализована; часть из них — дубликаты или дорогие GLSL/entity-проекты;
- 3 GUI-стиля оригинала (`default`, `minimal`, `minced`) и 2 HUD-стиля (`default`, `minimal`)
  не равны трём темам RECODE: RECODE переименовал и перестроил их;
- 34 миксина оригинала — не цель: у Strange Visuals свои точки хуков, часть задач решается API 1.21.11
  без миксина (bright, keybind, time);
- 7 `.otf`-шрифтов и 15 PNG GUI-темы — это ресурсы оригинала, не автоматический перенос;
  для Strange Visuals нужны собственные атласы и provenance в `THIRD_PARTY_NOTICES.md`.

## 5. Как использовать

1. Как чек-лист «что ещё бывает», а не как очередь на порт.
2. Перед каждой функцией: найти её SOUP-класс, сверить id/типы/дефолты, затем решить, нужна ли она
   Strange Visuals.
3. Не переносить файл целиком: у нас другая модель функций (`Feature` + `settings()`), другой
   render stack и другие контракты GUI.
4. Не считать 413 файлов «объёмом проекта Strange Visuals»: это объём чужого оригинала, включая стили,
   Discord, activity, friends и dev-GUI, которых у нас может не быть вовсе.
