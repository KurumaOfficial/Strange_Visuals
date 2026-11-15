# `light` и `bright`: модель освещения 1.21.11

В 1.21.11 свет — это **атрибуты окружения**, а не опция гаммы и не шейдер. Ниже — что проверено.

## Что найдено (javap + игра)

| Факт | Где |
|---|---|
| `LightTexture.updateLightTexture` берёт значения из `Camera.attributeProbe().getValue(EnvironmentAttribute, …)` и `DimensionType.ambientLight()` | `javap -c` по `LightTexture` |
| `ClientLevel.environmentAttributes()` публичный, но только на чтение | `javap` по `ClientLevel` |
| Слои собираются в приватном `ClientLevel.addEnvironmentAttributeLayers(Builder)` | `javap` по `ClientLevel` |
| В билдере есть `addConstantLayer(EnvironmentAttributeMap)` | `EnvironmentAttributeSystem$Builder` |
| Атрибуты света: `SKY_LIGHT_COLOR` (Integer), `SKY_LIGHT_FACTOR` (Float), `SKY_LIGHT_LEVEL` (Float) | `EnvironmentAttributes` |

## Что сделано: `light` (цвет)

`@Inject` в `addEnvironmentAttributeLayers` на `RETURN`: при включённой функции добавляется один
константный слой `EnvironmentAttributeMap.builder().set(SKY_LIGHT_COLOR, argb).build()`. При
выключенной — билдер возвращается нетронутым, ванильные атрибуты не меняются.

Стоимость в кадре — ноль: слои собираются один раз на уровень, не на кадр.

**Проверено в игре:** `Docs/evidence/light-red.png` — трава, земля и рука окрашены в красный,
небо осталось ночным (это и есть разница между «цветом небесного света» и «цветом неба»).
Лог: `Kuruma runtime ready: 5 features from 2 modules`, ошибок миксинов нет.

## Что осталось: `bright` (яркость)

`bright` — это не цвет, а сила света; кандидаты в том же слое: `SKY_LIGHT_FACTOR` и
`SKY_LIGHT_LEVEL`. Планка приёмки измерена заранее:

- эталон: ночь (`time = 18000`), средняя яркость кадра **18.46** (`Docs/evidence/time-18000-night.png`);
- ванильная гамма на максимуме дала **19.22** (+4.1%) — это не fullbright, функция была снята;
- настоящий `bright` должен поднять яркость в разы.

Проверять — тем же способом: тот же мир, то же время, средняя яркость по одной и той же области.
