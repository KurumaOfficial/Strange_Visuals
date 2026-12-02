# ADR-0396 — Звуки меню стиля 9

**Статус:** принято · 2026-12-02 · ветка `agent/mio-rest`. Единый сервис — [ADR-0352](0352-client-sounds-one-service-done.md).

## Решение

- 21 запись эталона (`hover`, `click`, `rclick`, `blip`, `blip2`, `pickup`, `pickup2`, `bodysplat`, `warning`, `toolbox`, `hl2`, `steam`, `whatsapp`, `vk`, `icq`, `stalker`, `quake`, `cod`, `css`, `kaban`, `rise`) положена побайтно в `modules/hooks/.../sounds/style9/`; события `style9/<имя>` в единственном `sounds.json`. Запись `neverlose.ogg` хранится как `rise.ogg` (имя чужого клиента запрещено в коде; в lang название «Rise»). Запись в `THIRD_PARTY_NOTICES.md`.
- `Style9Sound` (перечисление, `NONE` по умолчанию) и `Style9Sounds` (три выбора и три громкости) в `api`; `ClientTheme.style9Sounds()`. Настройки `style9hover`, `style9click`, `style9rightclick` и громкости (0–1 шагом 0,05, по умолчанию 0,5; видны, когда звук выбран) в группе `style9sounds` темы.
- `Style9MenuScreen` играет `context.sounds().playFlat(event, SoundSource.MASTER, volume, 1.0f)`: наведение — при переходе на другую строку (не каждый кадр), щелчки — левая и правая кнопки по заголовку или строке. По умолчанию всё выключено: событие `null`, ноль работы. Строка события строится один раз в перечислении, кадр не создаёт объектов. Игровые звуки интерфейса (`playInterface`) идут как раньше.

## Проверка

`Style9SoundAssetsTest`: SHA-256 21 файла, каждый выбор имеет событие и файл. На слух не проверялось: на машине нет аудиоустройства (как в [ADR-0340](0340-qa4-game-pass.md)).
