# 005 — Карта переноса функций Holo → Strange Visuals

Источник: `Holo_Visuals_RECODE/Docs/Recode_Progres/002__FEATURE_TRANSFER_REGISTRY.md` (1602 строки,
50 функций F001–F050 + 16 систем S001–S016) и `Docs/008__FEATURE_CATALOG.md` Strange Visuals. Это **карта
соответствий**, а не перенос статусов: Holo `DONE` означает «класс написан и подключён», а не
«визуально совпадает с SOUP». Наш статус — только `VERIFIED` после теста/скриншота.

## 1. Что у нас уже есть

19 функций: 15 в `features-client`, 4 в `features-world`. Их Holo-аналоги:

| # | Strange Visuals id | Holo F | Holo-статус | Что брать | Что не брать |
|---:|---|---|---|---|---|
| 1 | `armor` | F006 | DONE | геометрия `82×22`, 4 слота, step `20`, padding `3`, ветка HotBar on/off | Holo-реестр потерял ветку HotBar off |
| 2 | `aspectratio` | F043 | DONE | 3 настройки, 4 пресета (`16:9 1.7777778`, `5:4 1.25`, `4:3 1.3333334`, `21:9 2.3333333`), хук проекции | Yarn-сигнатуру `getBasicProjectionMatrix` |
| 3 | `consumable` | F008 | DONE | 5 настроек, 13 типов, Line/Column/Table, padding `3` | id `itemTypes` вместо SOUP `itemtypes` |
| 4 | `cooldowns` | F009 | DONE | split-header, item scale `0.5`, `m:ss`, blink | «~1:1» при 300 мс вместо 150 мс |
| 5 | `crosshair` | F020 | DONE | 3 стиля, dynamic, colors, fill | таблицу настроек Holo: она не совпадает с SOUP `CrossHair.java` |
| 6 | `hotkeys` | F011 | DONE | 3 настройки, `80×16`, font 15/13, header x5/y6.5 | per-corner radius как «единый» без проверки API |
| 7 | `keybind` | F002 | **BLOCKED** у Holo | идею отдельного bind-файла | сам блокер: у нас уже работает без миксина |
| 8 | `language` | F003 | DONE | select, `ru_ru`/`en_us`, lifecycle | пути `.ini` и S004 |
| 9 | `moduleslist` | F013 | DONE | gradient fade 20/70, slide, corner `3` | 6 настроек, которые нигде не перечислены |
| 10 | `nofire` | F023 | DONE | 3 настройки, yOffset, alpha | категорию Holo (у нас `VISUALS`) |
| 11 | `notifications` | F014 | DONE | max 12, row 18, bell, auto-center | противоречие part_2/Part3 в реестре |
| 12 | `playerinfo` | F015 | IN_PROGRESS | TPS `clamp(20e9/delta,0,20)`, BPS, chatHide 250 | незавершённые blur/balanceLines |
| 13 | `potions` | F016 | DONE | header 16, fonts 15/13, sprite/sep offsets, blink | blink 120 тиков как точное совпадение |
| 14 | `targethud` | F018 | IN_PROGRESS | `100×36`/`120×46`, skin UV, hurt tint, health lerp 0.15 | две несовместимые схемы настроек |
| 15 | `watermark` | F019 | DONE | 6 настроек, Mono/Split, font 15, separator | захардкоженную роль и неверный separator |
| 16 | `bright` | F034 | **BLOCKED** у Holo | одну настройку | блокер: у нас `Options.gamma()` |
| 17 | `fog` | F035 | DONE | 3 настройки, distance 100 `[20..200]` | два HEAD-инжекта: в 1.21.11 нужен `setupFog` |
| 18 | `light` | F037 | **BLOCKED** у Holo | две настройки | блокер: у нас `LightFeature` |
| 19 | `time` | F038 | **BLOCKED** у Holo | одну настройку | `ClientWorldProperties` → `ClientLevelData` |

Итог: 13 Holo-`DONE`, 2 `IN_PROGRESS`, 4 Holo-`BLOCKED`, которые у нас уже закрыты иначе.
Четыре «блокера» Holo — артефакты 1.21.4/Yarn, а не ограничения 1.21.11.

## 2. Чего у нас ещё нет

31 функция. Приоритет — по зрелости и цене, а не по порядку Holo:

### Дешёвые и готовые у Holo

| Holo | Что | Настройки | Почему дешёво |
|---|---|---:|---|
| F007 BossBars | свои boss bar | 0 | нет пользовательских настроек |
| F012 Inventory | HUD-инвентарь | 2 | простая сетка |
| F017 ScoreBoard | sidebar | 2 | без миксина у Holo; проверить 1.21.11 |
| F021 Icons | иконки HUD | 3+enable | 5 рендереров, без PNG |
| F022 ItemOverlay | оверлей предмета | 15 | сложнее, но изолирован |
| F025 TotemPop | тотем-поп | 3–4 | один хук |
| F046 HitSounds | звуки удара | 8 | 16 вариантов, 2 миксина |
| F050 Balancer | MCTiers | 1 | одна настройка |

### Средние

F010 HotBar (5), F036 Gps (12), F049 Trinket (~28).

### Дорогие/рискованные

| Holo | Почему |
|---|---|
| F029 HandsShader | 38 настроек + GLSL; в 1.21.11 другой render stack |
| F001 FakePlayer | 3 миксина + entity rendering |
| F048 NameProtect | весь текстовый пайплайн |
| F033 Trails, F027 ChinaHat | world render + entity render |
| F028/F032 | почти дубликаты: friend-target и target-render |

### Уже покрыто архитектурой Strange Visuals

F004 StyleSwitcher и F005 Theme — `StyleService`/палитры; отдельные функции не нужны.
F002 KeyBind, F034 Bright, F037 Light, F038 Time — уже реализованы.

## 3. Ложные блокеры Holo

| Holo | Причина блокера | Почему у нас не блокер |
|---|---|---|
| F002 KeyBind | `KeyBindingMixin` | сырой GLFW-код в настройках, без Fabric API |
| F034 Bright | `LightmapTextureManagerMixin` | `Options.gamma()` — публичная опция |
| F037 Light | `LightmapTextureManagerMixin` | `LightFeature` уже есть |
| F038 Time | `ClientWorldPropertiesMixin` | `ClientLevelData` / API уровня |

Это важный урок: **не переносить `BLOCKED` из чужого проекта**. Блокер действителен только для
той архитектуры и той версии, где он возник.

## 4. Расхождения категорий и имён

- Holo использует `FeatureCategory.HUD` как раздел документа, а в runtime часть HUD-функций
  переведена в `CLIENT` (`002__FEATURE_TRANSFER_REGISTRY.md:328` против `:1593`). У нас `HUD` —
  настоящая категория (`003__FEATURES.md`).
- Holo-id с пробелами (`Theme 1`) нам не подходят: id — `[a-z][a-z0-9_]*` (`005__STYLES.md`).
- `PlayerInfo` — опасное имя: совпадает с mojmap `net.minecraft.client.multiplayer.PlayerInfo`.
  В коде/доках писать «HUD PlayerInfo», id оставить `playerinfo`.

## 5. Формат трекера для будущих функций

Если заводить `Docs/009__FEATURE_TRANSFER.md`, то только с колонками:

`kuruma id | Holo F | SOUP file:line | settings parity | behaviour parity | visual parity | hook |
evidence | status | notes`

Правила:

1. `kuruma id` — единственный ключ; `F0xx` — только кросс-ссылка.
2. Статусы: `NOT_STARTED`, `SCAFFOLDED`, `PARITY`, `VISUAL_PARITY`, `VERIFIED`,
   `BLOCKED(design)`. Слово `DONE` не использовать: у Holo оно означает разное в разных строках.
3. `VERIFIED` требует: ids/defaults/ranges сверены с SOUP; поведение при дефолтах; визуальные
   константы; хук на 1.21.11; evidence-скриншот; обновлённый документ.
4. Отдельная колонка `Holo claim` — фиксирует, где Holo ошибается, чтобы не доверять повторно.
5. `BLOCKED` — только «нужно решение», не «нет миксина».

## 6. Вывод

Holo-реестр полезен как **список идей и ловушек**, но не как источник статусов и настроек.
Для Strange Visuals истина — SOUP-код; для архитектуры — наши ADR. 19 текущих функций закрывают ядро
визуала; следующие 31 добавлять по одной, с проверкой SOUP и evidence, а не «пачкой по реестру».
