# WIP (пауза): weather-2

## Сделано
- Следы на снегу (`SnowTracks`, `TrackTextures`, ADR-0407), режимы «Хэллоуин» и «Осень» (`WeatherState`, `ShaderWeather`, `AutumnRainCycle`, ADR-0408), звуки `blizzard`/`blizzard_inside`/`autumn` и дедупликация `LoopArbiter` (ADR-0409).
- Тесты на состояние написаны и проходили по отдельности; сверка шейдеров 35 = 0 (шейдеры не менялись).
- Игровая проверка проведена (второй заход), кадры в `Docs/evidence/2026-12-02/weather-2/`, ADR-0410 написан, TRANSFER_QUEUE, pulse.md, HANDOFF, ADR-0373 и COPYRIGHT_RISKS обновлены. `git merge main` сделан (fast-forward).

## В процессе (полная сборка красная)
`./gradlew build` падает на `verifyModNames`: слово `rain` запрещено в коде (mod-names.txt, новых `allow` для `.java` нельзя). Имена `AutumnRain`, `autumnRain`, `rains` в `modules/api/.../OverrideSlots.java` (строки 271–294). Остальные задачи сборки до этого прошли; тесты `:modules:core:test` и дальше не дошли до конца под этим прогоном.

## Следующий шаг
1. Переименовать `OverrideSlots.AutumnRain` и компонент `autumnRain` (например, в `AutumnWet`/`autumnWet`) во всех местах: `OverrideSlots`, `TimeFeature` (настройка `shaderweatherautumnrain` и enum), `ShaderWeather`, `AutumnRainCycle` (имя класса и тест тоже содержат `Rain`), lang-ключи при необходимости. Слова `rainbow`/`terrain` разрешены, `rain` как часть имени — нет.
2. `grep -rn -i "rain" modules/*/src --include=*.java` и сверить с mod-names.txt.
3. Полная сборка под замком (`flock /tmp/kv2-gradle.lock ./gradlew build --offline`), затем `git commit --amend`-не нужен: новый коммит без «WIP», обновить ADR-0408/0409 и README под новые имена.
4. Удалить этот файл при финальном коммите.

Не проверено: звук на слух (нет устройства), Хэллоуин шейдерной погоды вместе с небом «Хэллоуин» (только тесты), `AutumnLite` не портирован.
