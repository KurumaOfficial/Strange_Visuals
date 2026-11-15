# 005 — `bright`: яркость — это гамма lightmap, а не `SKY_LIGHT_FACTOR`

## Симптом

`light.brightness` = 1.0 на ночной сцене поднял среднюю яркость кадра с 26.16 до 47.42, то есть в
**1.81×**. Эффект заметен, но это не «Bright» из SOUP, который на максимуме должен выводить ночь
в почти дневную видимость. При этом `lightcolor` работал и продолжает работать.

## Причина (проверена по байткоду и шейдеру)

`SKY_LIGHT_FACTOR` — атрибут окружения, он умножает только небесный свет:

```glsl
sky_brightness = get_brightness(floor(texCoord.y * 16) / 15) * lightmapInfo.SkyFactor;
color += lightmapInfo.SkyLightColor * sky_brightness;
color = clamp(color, 0.0, 1.0);
```

Ночью `SkyLightColor` тёмный, поэтому даже большой множитель упирается в кламп и даёт лишь
несколько раз. SOUP «Bright» воздействует на другой uniform — `BrightnessFactor`, которым шейдер
подмешивает `notGamma(color)`:

```glsl
color = mix(color, notGamma(color), lightmapInfo.BrightnessFactor);
```

В SOUP значение настройки (0..1) превращается в `Math.max(gamma, value * 10)`. Ванильная опция гаммы
клампится на 1.0, поэтому запись в `Options.gamma()` и дала когда-то только +4.1%
(`Docs/bright-attempts.md`).

## Исправление

- `light` снова отвечает только за цвет: `LightOverride.set(customColor, color)`.
- `bright` — отдельная функция F034: настройка `bright` (float, 0..1, дефолт 1.0) публикуется в
  новый контракт `BrightOverride`.
- `LightTextureMixin` — `@ModifyArg` на седьмой вызов `Std140Builder.putFloat` в
  `LightTexture.updateLightTexture` (седьмой float UBO и есть `BrightnessFactor`). Возвращает
  `max(vanilla, value * 10)`, как в оригинале.
- Хук срабатывает при пересборке lightmap (флаг ставится в `tick`, ~20 Гц), **не в кадре**;
  аллокаций нет.

## Замер (тот же стенд, та же сцена, та же область)

| Кадр | Средняя яркость |
|---|---|
| `bright` выключен | 26.16 |
| `bright` = 1.0 | **91.16** |
| Отношение | **3.48×** |

Снимки: `Docs/evidence/bright-night-off.png`, `Docs/evidence/bright-night-on.png`. Прежняя
попытка: `Docs/evidence/light-brightness-5x.png` (1.81×, отвергнута).

Цвет после разделения контрактов: `Docs/evidence/light-red-night.png` — трава и земля красные,
небо ночное.

## Файлы

- `modules/api/src/main/java/dev/kuruma/api/client/BrightOverride.java`
- `modules/api/src/main/java/dev/kuruma/api/client/LightOverride.java`
- `modules/core/src/main/java/dev/kuruma/core/client/BrightOverrideService.java`
- `modules/core/src/main/java/dev/kuruma/core/client/LightOverrideService.java`
- `modules/features-world/src/main/java/dev/kuruma/features/world/BrightFeature.java`
- `modules/features-world/src/main/java/dev/kuruma/features/world/LightFeature.java`
- `modules/hooks/src/main/java/dev/kuruma/hooks/mixin/LightTextureMixin.java`
- `modules/hooks/src/main/java/dev/kuruma/hooks/mixin/ClientLevelLightMixin.java`
