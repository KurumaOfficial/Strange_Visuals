# `light` и `bright`: модель освещения 1.21.11

> Примечание (2026-12-04, [ADR-0459](../../ADR/0459-product-name-strange-visuals.md)): продукт называется Strange Visuals; записи ниже — история, в них сохранено прежнее название «Kuruma Visuals» / «Kuruma».

В 1.21.11 свет — это **атрибуты окружения**, а гамма-яркость — **uniform световой текстуры**. Это
две разные поверхности, поэтому и функций две. Ниже — что проверено.

## Что найдено (javap + игра)

| Факт | Где |
|---|---|
| `LightTexture.updateLightTexture` берёт значения из `Camera.attributeProbe().getValue(EnvironmentAttribute, …)` и `DimensionType.ambientLight()` | `javap -c` по `LightTexture` |
| `ClientLevel.environmentAttributes()` публичный, но только на чтение | `javap` по `ClientLevel` |
| Слои собираются в приватном `ClientLevel.addEnvironmentAttributeLayers(Builder)` | `javap` по `ClientLevel` |
| В билдере есть `addConstantLayer(EnvironmentAttributeMap)` | `EnvironmentAttributeSystem$Builder` |
| Атрибуты света: `SKY_LIGHT_COLOR` (Integer), `SKY_LIGHT_FACTOR` (Float), `SKY_LIGHT_LEVEL` (Float) | `EnvironmentAttributes` |
| `BrightnessFactor` — седьмой float uniform-блока `LightmapInfo`; шейдер смешивает цвет с `notGamma(color)` | `lightmap.fsh` |
| `updateLightTexture` выполняется только когда поднят флаг из `tick()` | `javap -c` по `LightTexture` |

## `light` (цвет)

`@Inject` в `addEnvironmentAttributeLayers` на `RETURN`: при включённом цвете добавляется один
константный слой `EnvironmentAttributeMap.builder().set(SKY_LIGHT_COLOR, argb).build()`. При
выключенном — билдер возвращается нетронутым, ванильные атрибуты не меняются.

Стоимость в кадре — ноль: слои собираются один раз на уровень, не на кадр.

**Проверено в игре:** `Docs/evidence/light-red-night.png` — трава, земля и рука окрашены в красный,
небо осталось ночным (это и есть разница между «цветом небесного света» и «цветом неба»).

## `bright` (яркость)

`SKY_LIGHT_FACTOR` для этого не подходит: он умножает только небесный свет, а ночью тот тёмный и
упирается в кламп. Замер через него дал 1.81× (`Docs/evidence/light-brightness-5x.png`), это меньше
оригинального эффекта.

Правильная точка — `BrightnessFactor`. `LightTextureMixin` подменяет седьмой аргумент
`Std140Builder.putFloat` в `updateLightTexture`:

```text
возвращаемое = max(ванильное, значение_настройки * 10)
```

Это ровно формула оригинала. Настройка `bright` — float 0..1 с дефолтом 1.0, поэтому включение
функции сразу даёт полный эффект, а слайдер его ослабляет. Хук срабатывает при пересборке lightmap
(флаг ставится в `tick`, ~20 Гц), не в кадре, и ничего не аллоцирует.

**Проверено в игре:** та же ночь, та же область — 26.16 → 91.16, **3.48×**
(`Docs/evidence/bright-night-off.png`, `Docs/evidence/bright-night-on.png`). Разбор — `Fix/005`.
