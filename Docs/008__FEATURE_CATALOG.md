# 008 — Сверка каталога функций с SOUP (B-07)

`MASTER_PROMPT.md` Приложение A написано ИИ и не вычитывалось. Перед реализацией каждой функции
её id, типы, дефолты и диапазоны сверяются с исходниками SOUP. Здесь фиксируется только
проверенное, по одной строке на функцию.

Как сверялось: объявления настроек в `_soup_ref/.../implement/features/modules/**` — ключи
локализации имеют вид `setting.<moduleKey>.<settingId>.name`, поэтому id настройки и её тип видны
непосредственно. Дефолты — в конструкторах `ValueSetting`/`BooleanSetting`/`ColorSetting`/
`SelectSetting`.

## Проверено

| Функция | Настройки в SOUP | Тип у нас | Совпадение с Приложением A |
|---|---|---|---|
| `keybind` (F002) | `openmenu` — bind, дефолт `0` (`GLFW_KEY_0`) | `KeyBindSetting` | да |
| `language` (F003) | `language` — enum/select, дефолт `EN_US`, варианты `en_us` / `ru_ru` | `EnumSetting` | да |
| `fog` (F035) | `fogdistance` (value), `customfogcolor` (bool), `fogcolor` (color) + `GroupSetting` | `FloatSetting`, `BooleanSetting`, `ColorSetting` | состав да; вариант System — [ADR-0032](ADR/0032-system-fog.md) |
| `bright` (F034) | `bright` (value 0.0..1.0, дефолт 1.0) — множитель `BrightnessFactor` световой текстуры (в SOUP: ×10) | `FloatSetting` | да |
| `consumable` (F008) | `itemtypes` (multiselect, 13 вариантов, дефолт яблоко/зачарованное яблоко/тотем/жемчуг), `layout` (LINE/COLUMN/TABLE, дефолт LINE), `showcount` (true), `scale` (1.0, 0.5..2.0), `showbackground` (true) | `MultiSelectSetting`, `EnumSetting`, `BooleanSetting`, `FloatSetting` | да |
| `blockhighlight` (F026, `features-visuals`) | обводка текущей формы блока цветом клиента, 2 px, полупрозрачная заливка; настроек у SOUP нет | варианты Strange и System, [ADR-0025](ADR/0025-strange-modes-in-existing-features.md) и [ADR-0030](ADR/0030-system-block-outline.md) | да |
| `aspectratio` (F043, `features-client`) | `usepreset` (false), `preset` (16:9, 5:4, 4:3, 21:9), `factor` (1,0; 0,5–1,5 без пресета) | `BooleanSetting`, `EnumSetting`, `FloatSetting`; дополнения Strange и System в [ADR-0025](ADR/0025-strange-modes-in-existing-features.md) и [ADR-0029](ADR/0029-system-aspect-ratio.md) | да |
| `time` (F038) | `time` (value, дефолт 12; 0–24, целая часть × 1000) | `FloatSetting`; пресеты Strange и тики System — [ADR-0033](ADR/0033-system-time.md) | да |
| `light` (F037) | `customlightcolor` (bool), `lightcolor` (color) + `GroupSetting` | `BooleanSetting`, `ColorSetting` | состав да; яркость — отдельная `bright` |
| `gps` (F036) | 12 настроек: `anchor`, `arrowtype`, `arrowsize`, `arrowradius`, `markersize`, `showdistance`, `distanceposition`, `distancetextposition`, `distancecolor`, `showbeam`, `autodelete`, `autodeletedistance` + 4 группы | enum/float/bool/color по смыслу | состав совпадает |

## Структурная находка: группы

SOUP оформляет связанные настройки `GroupSetting` (раскрывающаяся секция: Fog, Light, GPS ×4).
В нашей модели типа `GROUP` нет (`ADR/0003`: тип появляется вместе с потребителем), и он не нужен:
группа — это оформление списка, а не значение. Секции задаёт порядок объявления настроек в функции
плюс разметка стиля GUI; конфиг и кодек от этого не меняются.

Решение фиксируется здесь, а не в ADR: это не отступление от ТЗ, а следствие правила «нет типа без
потребителя». Если первый стиль GUI потребует сворачиваемых секций с отдельным состоянием — группа
вернётся в модель вместе с этим потребителем.

## Что осталось сверить

Функции F001, F003–F033, F039–F050 — по одной, перед реализацией каждой. Формат тот же.

## Разведка точек хука (1.21.11)

| Функция | Где живёт эффект | Что это значит для нас |
|---|---|---|
| `bright` | `Options.gamma()` — публичная `OptionInstance<Double>` | миксин не нужен, функция пишет опцию (сделано) |
| `fog` | `FogRenderer.setupFog(Camera, int, DeltaTracker, float, ClientLevel)` возвращает цвет и заполняет общий `GpuBuffer` через приватный `updateBuffer`; цвет считает приватный `computeFogColor` | одного «вернуть свой цвет» мало: дистанция и цвет пишутся в буфер внутри `setupFog`. Контракт `FogSettings` должен отдавать и цвет, и границы, а хук — подменять значения до `updateBuffer` (ModifyArgs/Redirect), а не отменять метод целиком |
