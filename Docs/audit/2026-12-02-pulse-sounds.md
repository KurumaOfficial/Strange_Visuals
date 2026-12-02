# Звуки и ассеты Pulse 1 и Pulse 2.0: полнота (2026-12-02)

Снимки: `_pulse_ref/PulseVisuals-1.21.11` (Pulse 1) и `_pulse2_ref` (Pulse 2.0 «Aethereal», тела методов нативные). Метод: SHA-256 и
пиксельный хэш каждого файла снимков против всех файлов репозитория, поиск имён файлов в коде эталона (где используется), чтение
`sounds.json` 2.0. Решения — [ADR-0315](../ADR/0315-kill-effect-sounds-setting.md), [0316](../ADR/0316-kill-scenes-reference-sounds.md),
[0317](../ADR/0317-weather-and-halloween-sounds.md), [0318](../ADR/0318-style6-hit-sounds.md). Слух в среде не проверен (нет аудиоустройства:
клиент пишет «Failed to open OpenAL device»); проверены байты, события, разбор `sounds.json` и отсутствие предупреждений ресурсов в журнале клиента.

## 1. Звуковые ассеты

Pulse 1: 12 WAV в `assets/pulse/sounds/`, `sounds.json` нет (звуки играет `SoundsUtils` по пути, без игры). Pulse 2.0: те же 12 WAV, два новых WAV,
21 Ogg (`sounds.json`, 17 событий).

| Файл эталона | Где у эталона | У нас было | Сейчас |
| --- | --- | --- | --- |
| `bell.wav`, `bonk.wav`, `bubble.wav`, `pop.wav` | Custom Sounds: звук удара «Bell», «Bonk», «Bubble», «Pop» | Другие записи в Ogg (`pop.ogg` 0,16 с против 0,43 с) | Байты Pulse: `style6_bell|bonk|bubble|pop.wav`, пункты `STYLE6_*` в `hitsounds` (ADR-0318) |
| `uwu.wav` | «UwU» | нет | `style6_uwu.wav`, `STYLE6_UWU` |
| `moan1–4.wav` | «Moan»: случайный из четырёх | нет | `style6_moan1–4.wav`, `STYLE6_MOAN` |
| `hit1–3.wav` | «Hit1–3» | `hit1–5.wav` Strange (другие байты) | `style6_hit1–3.wav`, `STYLE6_HIT_1–3` |
| `hit_bones.wav`, `hit_pumpkin.wav` (2.0) | «Кости», «Тыква» | `bones.wav`, `pumpkin.wav` (ADR-0205) | без изменений, байты равны |
| `kill/prison_open.ogg` | Kill Effect «Тюремное царство», начало | ванильный рёв Warden | событие `kill/prison_open`, играет с началом сцены (ADR-0316) |
| `kill/prison_close.ogg` | то же, падение куба | ванильные наковальня, взрыв, камень | `kill/prison_close`, за 0,8 с до падения |
| `kill/shahed_left.ogg`, `shahed_right.ogg` | «Шахед», пролёт и взрыв; сторона подлёта | ванильные пролёт фантома и взрыв | `kill/shahed_left|right`, за 1,75 с до удара, файл по стороне подлёта |
| `kill/sever.ogg` | эффект убийства; какой — нативный код, не видно | нет | положен, событие `kill/sever` записано, **не подключён** |
| `weather/rain`, `rain_inside` (у нас `downpour`, `downpour_inside`), `storm`, `snow` (24 с, петли) | шейдерная погода 2.0 | нет | `weather/…`, петля `WeatherSounds` в предустановке погоды `time` (ADR-0317) |
| `weather/halloween` (петля), `bell`, `moan1–2`, `gust1–3`, `leaves1–2` | погода «Хэллоуин» | нет | небо «Хэллоуин» в `skycolor`: петля и случайные звуки (ADR-0317) |
| `weather/blizzard`, `blizzard_inside`, `autumn` | погоды «Метель», «Осень» | нет | положены, события записаны, **не подключены**: у нас нет такой погоды, шейдерная погода не делается (ADR-0269) |

Настройки: у звуков удара — прежние `wavvolume`, режимы и «только криты»; у Kill Effect — «Звуки», «Громкость», «Звуки сцен» (ADR-0315); у погоды и
Хэллоуина — «Звуки …» (выкл.) и громкость 0,1–2. Паритет пула: настройки лежат в общем дереве, раскладки их не рисуют отдельно.

Что в эталоне **не найдено** в виде ассета, но есть в карточке: звуки тотема, дезориентации, явной пыли, построек и «тише на расстоянии» —
в Pulse это подмена ванильных звуков файлом из папки игрока (`pulse_sounds/*`), своих файлов у эталона нет; у нас эту роль играет
общая настройка громкости ванильных звуков (ADR-0150). Звуки тотема, прыжков и интерфейса в снимках Pulse не лежат ни файлами, ни событиями.

### Звук внутри бандлов (`cache/*.json`, base64)

- `emote_bundle.json`: 2 MP3 (`Я тебя могну`, `Новки`) — перенесены как `emote/mog.ogg`, `emote/nowkie.ogg` ещё в ADR-0183 **с перекодированием**
  (Minecraft не играет MP3, а декодера в проекте нет). Это существующее отступление от «без перекодирования», новых не добавлено.
- `phrase_bundle.json`: **13 MP3** голосовых фраз («Принц прибыл», «Короля не убить» и др., 27–98 КБ) — колесо фраз Pulse (пузырь над головой
  и звук у других игроков через сервис синхронизации). **Не перенесено**: функции фраз у нас нет (аудит 2026-11-24 §10 назвал её «вне объёма как отправка
  в чат»), играть MP3 без перекодирования нечем. Это самая большая оставшаяся звуковая крошка Pulse.
- `bundle.json` (151 запись косметики) и `graffiti_bundle.json` (21): звука нет.

## 2. Прочие ассеты (текстуры, модели, шрифты)

Файлы эталонов сравнивались побайтно и по пикселям со всем репозиторием. Итог: Pulse 1 — 203 файла, 46 найдены; Pulse 2.0 — 696 файлов, 88 найдены
(остальные — с другими именами или в обработанном виде: шейдеры, лэнг, бандлы, модели в виде собственных ридеров). Что не перенесено и не стоит в карточке
как «не переносится» до этого аудита:

| Что | Сколько | Где у эталона | Решение |
| --- | --- | --- | --- |
| `textures/emoji/*.png` + `emoji.json` (Pulse 2.0) | 414 PNG, 177 КБ | выбор эмодзи в чате (`dm`) | **Перенесено** 2026-12-02: функция `emoji`, палитра в окне чата, 414 PNG побайтно ([ADR-0329](../ADR/0329-chat-emoji-display.md), [0330](../ADR/0330-chat-emoji-palette.md)) |
| `particle/sparkle.png`, `particle/particle_flare_001.png` | 5,7 КБ и 174 КБ | `AeStar`: звёзды WorldParticles и «Звёздный залп» Kill Effect | **Перенесено** 2026-12-02: «Искра» и «Блик объектива» в общем выборе текстуры частиц и «Вид залпа» ([ADR-0331](../ADR/0331-pulse-star-textures.md)) |
| `textures/totem.png`, `totem_empty.png` | 2 КБ | TotemBar над хотбаром (`InGameHudMixin`) | **Перенесено** 2026-12-02: настройка «Значок» ряда тотемов стиля 6, вариант «Картинка» ([ADR-0332](../ADR/0332-totem-bar-picture-icons.md)) |
| `textures/keybind/m1–m8.png`, `kb_beam.png`, `kb_shine.png`, `vec_rad.png` | 12 | экран клавиш | Мышь — `style6/mouse/*` (ADR-0254, обработаны); остальное заменено своим рисунком |
| `textures/clickgui/*.png` (42) и `font/icons.ttf`, `brands.ttf`, `500.ttf`, `pulseicon.ttf` | 42 + 4 | значки ClickGUI Pulse 1 | Заменены шрифтами значков `style6_icons.ttf` и `style6_gui_icons.ttf` (ADR-0081, 0199), набор значков иной |
| `textures/pointer.png`, `speaker.png`, `loading*.png`, `pulse_logo.png`, `logo*.png`, `icon.png`, `light.png`, `pulse.png`, `misc/white.png` | 14 | значок пинга, остров Music, заглушки косметики, Discord RPC, фирменные значки | Не переносятся: функции вне объёма (пинг игрока, Music, RPC) или служебные |
| `textures/ui/inv/*clear_button.png`, `textures/clickgui/friends_overlay_bg.png`, `example_group.png` | 6 | менеджер инвентаря (вне объёма), профиль друга | Не переносятся |
| `textures/ui/agent_logo.png`, `textures/tutorial/{hero,finale}.png` (1 МБ) | 3 | обучение 2.0, агент | Нет функции; не переносятся |
| `handanim/*`, `minecraft/handanim/*` | 5 json | Hand Animations 2.0 | Зона другого агента (`hand-anims`), ADR-0268 |
| Шейдеры: `weather_*` (6), `kill_shahed_fire|up`, `hit_range_*`, `see_invisible`, `pearl_cam`, `clip_*`, `tutorial_spotlight`, `phrase_wheel`, `zone_*` | ~20 | погода, объёмный огонь дрона, HitRange, SeeInvisible, обзор жемчуга, запись клипа, обучение, колесо фраз | Решения прежних ADR (0269, 0272, карточка «Вне объёма»); `zone_*` и `pearl_cam` — в карточке не названы, функции в снимке нативные |
| `native/PulseCapture.dll` | 1 | захват экрана | Не берётся (нативная библиотека) |
| `font/SF…OTF`, дубль SFPRODISPLAYMEDIUM | 4 | шрифты в других форматах | Те же гарнитуры уже перенесены (`sf_pro_display_*.ttf`) |

Перенесено в этом срезе: все звуки таблицы 1, кроме `sever`, `blizzard*`, `autumn` и фраз. Ассеты текстур и шрифтов нового в этом срезе не переносились: в
существующих функциях для них нет места без нового выбора текстуры звёзд или новой функции (эмодзи, фразы).

## 3. Проверка

- `hooks:SoundAssetsTest` — SHA-256 21 Ogg и 12 WAV равны байтам эталона; каждое событие `sounds.json` указывает на файл; каждое `kill/…` и `weather/…` из кода есть в таблице; длинные петли с `stream`.
- `features-world:WeatherSoundsTest`, `features-visuals:EffectSoundsTest`, `features-client:HitSoundsAssetsTest` (девять новых пунктов, числа кадров).
- Короткий запуск клиента (дисплей 145): в журнале нет предупреждений о разборе `sounds.json` и о пропавших событиях; пакеты `kuruma_hooks_sounds`, `kuruma_features_visuals_sounds`
  загружены. Звуковой движок в среде выключен (нет OpenAL), поэтому предупреждения «Unable to play unknown soundEvent» при проигрывании в этом запуске невозможны; их исключает тест событий.
