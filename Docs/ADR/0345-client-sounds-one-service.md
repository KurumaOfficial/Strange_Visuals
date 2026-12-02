# ADR-0345 — Звуки клиента: один сервис вместо трёх построений `SimpleSoundInstance`

**Дополнение 2026-12-02 ([ADR-0357](0357-weather-loops-take-turns.md)):** владелец решил вопрос B-2: фоновые петли погоды звучат по очереди; общий арбитр сделан.

**Статус:** выполнено в [ADR-0352](0352-client-sounds-one-service-done.md) (кроме вопроса владельцу о двух циклах погоды) · предложено 2026-12-02 · ветка `agent/code-review`.

## Контекст

В `api` есть сервис `Sounds` (`play(name, volume, pitch)`, `playInterface`, `playWav`), его реализует
`core/client/ClientSounds`: он держит кеш `SoundEvent` пространства `kuruma` и проигрывает звук у игрока в категории
`BLOCKS`. Звуки, добавленные 2 декабря (ADR-0315…0318, 0317), его **обходят** и строят объекты звука сами:

| Место | Что строит | Категория, затухание |
| --- | --- | --- |
| `features-visuals/EffectSounds.playFile` | `new SimpleSoundInstance(Identifier("kuruma", event), …, Attenuation.NONE, relative)` и гейн по расстоянию | `PLAYERS`, без затухания |
| `features-world/WeatherSounds.tick` (всплески «Хэллоуина») | то же построение | `WEATHER`, без затухания |
| `features-world/WeatherSounds.Loop` | `AbstractTickableSoundInstance` с `SoundEvent.createVariableRangeEvent(Identifier("kuruma", …))` и плавным входом | `WEATHER`, без затухания |
| `core/client/ClientSounds.event` | `SoundEvent.createVariableRangeEvent(Identifier("kuruma", …))` | `BLOCKS`, у игрока |

Следствия:

1. Один и тот же приём — «событие `kuruma:<имя>`, не привязанное к миру, в категории X» — написан три раза в двух модулях;
   свойства (`relative`, `Attenuation.NONE`, `RandomSource.create()`, `delay`) разъезжаются при правке одного места.
2. `EffectSounds` не получает `Sounds` из реестра (создаётся как `new EffectSounds()` в `KillEffectFeature`), хотя функция
   сервис уже держит; `WeatherSounds` создаётся дважды (`TimeFeature`, `SkyColorFeature`) и не знает о сервисе вовсе.
3. Две `WeatherSounds` — это два независимых цикла: «Хэллоуин» в небе и дождь в погоде могут играть одновременно, хотя в
   описании класса «один цикл за раз» (относится к экземпляру). Задуманное ли это — нигде не записано.
4. Поля `EffectSounds` помечены `volatile`, а класс описан «Render thread»; все записи идут из главного потока (слушатели
   настроек и тик), так что `volatile` вводит в заблуждение о потоках (находка LOW).

## Предложение

Расширить `Sounds` (контракт в `api`, реализация в `core`), не меняя то, что уже работает:

- `void playFlat(String event, SoundSource category, float volume, float pitch)` — звук события клиента, не привязанный к миру
  (`relative`, `Attenuation.NONE`). Заменяет построения в `EffectSounds.playFile` и всплесках `WeatherSounds`.
- `LoopHandle loop(String event, SoundSource category)` с `fadeTo(float volume)` и `stop()` — цикл с плавным входом и
  выходом; перенести в `core` класс `Loop` из `WeatherSounds`.
- Кеш `SoundEvent` остаётся в `ClientSounds` (уже есть).
- `EffectSounds` и `WeatherSounds` оставляют себе **политику**: гейн по расстоянию (`distanceGain`), выбор «файлы / ванильные»,
  таймер всплесков; конструктор принимает `Sounds`.
- Решить и записать: один владелец погодных циклов (например, `WeatherSounds` как сервис `features-world`) или два, которые
  допустимо играют вместе.

Проверка: тест-двойник `Sounds` вместо `Minecraft` в `EffectSoundsTest` и `WeatherSoundsTest` (сейчас они проверяют только
чистые функции `event`, `distanceGain`); кадры не нужны, звук в среде не проверить (OpenAL не открывается, HANDOFF §5.3),
поэтому остаётся риск на стороне владельца: слушать погоду и сцены убийства до и после.

## Почему не сделано в срезе ревью

Правка меняет контракт `api` и два модуля, а проверить её на слух нельзя; правило «качество без потерь» требует проверки
инструментами, которых здесь нет для звука. Предложение безопасно выполнять отдельным срезом с проверкой у владельца.
