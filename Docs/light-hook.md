# `light` и `bright`: почему они не сделаны за один шаг

В 1.21.11 цвет освещения переехал из шейдеров в **систему атрибутов окружения**. Это меняет
точку хука и объясняет, почему `bright` через гамму дал всего +4% (см. `bright-attempts.md`).

## Что найдено

| Факт | Где |
|---|---|
| `LightTexture.updateLightTexture(float)` берёт значения из `Camera.attributeProbe().getValue(EnvironmentAttribute, float)` и `DimensionType.ambientLight()`, а не из `Options.gamma()` | `javap -c` по `LightTexture` |
| `ClientLevel.environmentAttributes()` — **публичный, но только на чтение**: `EnvironmentAttributeSystem implements EnvironmentAttributeReader` | `javap` по `ClientLevel` |
| Слои атрибутов собираются в приватном `ClientLevel.addEnvironmentAttributeLayers(Builder)` | `javap` по `ClientLevel` |
| Сеттера в `EnvironmentAttributeSystem` нет — только `builder()` при создании уровня | `javap` по `EnvironmentAttributeSystem` |

## Вывод

Ни `light`, ни настоящий `bright` нельзя сделать записью в публичный API: нужен слой атрибутов,
вставляемый в `addEnvironmentAttributeLayers`. Это один хук на два атрибута:

- `AMBIENT_LIGHT_COLOR` — цвет и сила общего освещения (это и есть «Bright»);
- `SKY_LIGHT_COLOR` — цвет небесного света (это «custom light color»).

Приёмка уже измерена и записана: ночной кадр при `time = 18000` имеет среднюю яркость **18.46**;
после настоящего fullbright она должна вырасти в разы, а не на 4%.

## Что делать в следующий раз (без повторной разведки)

1. `javap` по `EnvironmentAttributeSystem$Builder` и `EnvironmentAttributeLayer` — какие методы
   добавляют слой с фиксированными значениями.
2. `@Inject` в `addEnvironmentAttributeLayers` на `RETURN`, добавить слой из настроек.
3. Один контракт `LightColor` (`isActive`, `color`, `scale`) на обе функции.
4. Проверка: та же сцена, ночь, средняя яркость и снимок в `Docs/evidence/`.
