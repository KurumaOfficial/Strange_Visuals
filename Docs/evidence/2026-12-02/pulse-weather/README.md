# Игровая проверка шейдерной погоды (агент `pulse-weather`, 2026-12-02)

Клиент Fabric 1.21.11 из ветки `agent/pulse-weather`, окно 960×540 на Xvfb, программный GL (около 3 кадров/с), мир «New World», `-Pprofile`. Настройка `shaderweather` включена, `weather` = `SERVER` (погоду ставили командами `/weather`). Запусков было четыре: первые два погибли от нехватки памяти на общей машине (убиты cgroup, не кодом), остальные описаны ниже. Кадры сняты `shot.sh` и сжаты в JPEG.

## Глубина (ADR-0370), запуск 1, проба `-Dkuruma.depthprobe`

| Кадр | Что |
| --- | --- |
| [run1_probe_terrain](run1_probe_terrain.jpg) | `TERRAIN`: расстояние в блоках (серый = блоки/64), небо пурпурное |
| [run1_probe_scene](run1_probe_scene.jpg), [run1_probe_frame](run1_probe_frame.jpg), [run1_probe_main](run1_probe_main.jpg) | `SCENE`, `FRAME`, главная цель |
| [run1_pig_terrain](run1_pig_terrain.jpg) / [run1_pig_scene](run1_pig_scene.jpg) | поросёнок в трёх блоках: в `TERRAIN` его нет, в `SCENE` есть |
| [run1_pig_clear](run1_pig_clear.jpg) | тот же кадр без пробы: дождь, мокрая земля, поросёнок без налёта (маска сущностей работает) |

## Погода

| Кадр | Что |
| --- | --- |
| [run1_clear](run1_clear.jpg) | дождь днём: полосы капель, капли на камере, мокрая земля, свои тучи (на земле видны синие квадраты — ванильные частицы-брызги; исправлено) |
| [run1_night2](run1_night2.jpg), [run2_storm_night](run2_storm_night.jpg) | гроза ночью: темно, дымка, дождь |
| [run1_roof](run1_roof.jpg) | под крышей из досок над головой, ночь |
| [run2_before_cloud_fix_rain](run2_before_cloud_fix_rain.jpg) | дождь днём **до** исправления: ванильные облака блоками просвечивают сквозь свои тучи |
| [r3_bolt_a](r3_bolt_a.jpg) | молния (режим `-Dkuruma.weatherhold=bolt`: одна молния на востоке в 90 блоках держится включённой) с ветками, свет вспышки на ландшафте, дождь, капли |
| [r3_rain_a](r3_rain_a.jpg), [r3_rain_b](r3_rain_b.jpg) | дождь днём после исправления: ванильных облаков нет, нет синих квадратов |
| [r3_roof](r3_roof.jpg) | под крышей днём: дымка у камеры реже, за краем навеса — полосы дождя и молния |
| [r3_snow_a](r3_snow_a.jpg), [r3_snow_b](r3_snow_b.jpg), [r3_snow_d](r3_snow_d.jpg) | снег (`/fillbiome snowy_plains` и `/weather rain`): снежинки, покров нарастает от кадра к кадру (≈10, 25, 55 секунд) на гранях и шапками на ступенях |
| [r4_snow_cover_after_merge](r4_snow_cover_after_merge.jpg) | после слияния с `main` (этап `LAYERS`, огонь шахеда): полный покров, снегопад |

Гром слышен только на машине со звуком; здесь звуковое устройство не открывается (`Failed to open OpenAL device` в журнале). Метель (`shaderweathermode = BLIZZARD`), Хэллоуин и осень в игре не снимались: проходы тумана этих режимов проверены только сверкой с эталоном (ADR-0372).
