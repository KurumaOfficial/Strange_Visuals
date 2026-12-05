# FlowerLegit («EasyEnd Flower Client») — карточка источника

Снимок: `_flower_ref/` в ветке референсов (`8ed9a814`, архив владельца `FlowerLegit 1.21.11
BUILD.zip`, 2026-11-28). Minecraft 1.21.11, Fabric.

**Flower — чит-клиент.** Код — в нативной DLL (в снимок не взята); читаемы только строки
`client-offline.dll.strings.txt`: названия и описания модулей, подписи настроек, встроенный GLSL.
По правилу владельца переносятся лишь визуальные функции, разрешённые на серверах, урезанные:
ничего сквозь стены, метки не дальше 20 блоков, с проверкой глубины и прямой видимости; никакой
автоматизации. Ничего из снимка не собирается и не запускается.

Полный разбор модулей и решения — [аудит 2026-11-28](../audit/2026-11-28-flower.md).

## Шейдеры из строк

| Программа (строки) | Назначение | Strange Visuals |
| --- | --- | --- |
| skyfx (29191–29602) | небо 10 стилей, сияние, облака, мокрый мир с экранными отражениями, объёмный туман | `skycolor`, переключатель `atmosphere` — [ADR-0207](../ADR/0207-atmosphere-shader.md), [ADR-0208](../ADR/0208-flower-shader-sources.md) |
| glow (29603–29613) | свечение по мипам маски сущностей (ShaderESP) | режим `GLOW` у `playeroutlines`, маска только из видимых пикселей — [ADR-0210](../ADR/0210-player-glow.md) |
| blur (29963–29982) | 9-отводный гаусс | не переносится: у Strange Visuals есть своё размытие, ядро общеизвестное |

## Визуальные функции

| Flower | Strange Visuals | Статус |
| --- | --- | --- |
| Ambience: стиль неба, сияние, облака, мокрый мир, объёмный туман | `skycolor` (переключатель `atmosphere`) | перенесено, ADR-0207 |
| Ambience: Real time | `time`, пресет `REAL_TIME` | перенесено, ADR-0209 |
| Ambience: остальные пресеты времени | `time` | тики не читаются; близкие пресеты уже есть |
| Fullbright | `bright` | есть |
| JumpCircles, ChinaHat, ClientSounds, NameProtect | `jumpcircles`, `chinahat`, `modulesounds`, `nameprotect` | есть |
| Interface: Effects, TargetHUD, ArmorHUD, Keybinds, Notifications, Watermark, Info | `potions`, `targethud`, `armor`, `hotkeys`, `notifications`, `watermark`, `playerinfo` | есть |
| Interface: MusicHUD и тексты песен | — | ждёт решения по SMTC и сети **2026-12-05:** общий источник медиа (Windows SMTC через помощник) и общая карточка HUD «Музыка» во всех раскладках сделаны ([ADR-0461](../ADR/0461-media-smtc-helper-and-music-card.md)); собственный вид этого плеера эталона не перенесён (остаток, строится поверх `MediaPlayback`). |
| Particles, Trails, искры с неба | `hitparticles`, `totemparticles`, `ambientparticles`, `trails` | по описанию, формул и спрайтов нет — не переносится |
| Removals | `nofire` | сверить перечень отдельным срезом; камера сквозь блоки, прозрачная лава и снятие слепоты — нет |
| TargetESP (Souls, Lightning, Circle, Jello, Fog) | `targetrender` | по описанию — не переносится |
| NameTags, Predictions | `nametags`, `trajectories` | только урезанно (≤ 20 блоков, глубина); сквозь стены — нет |
| ShaderESP (свечение игроков) | `playeroutlines`, режим `GLOW` | перенесено урезанно, ADR-0210; дыхание и палитра — формул нет, не переносятся |
| Theme (27 палитр, стекло, блюр) | `theme`, стили GUI | цвета не читаются — не переносится |

## Не переносится

Бой, движение, инвентарь, пакеты, автопокупки, X-ray и поиск блоков, обнаружение невидимых,
расширение хитбоксов, ESP сквозь стены, скрытие от записи, второй клиент, сетевые сервисы
разработчика и сторонние API — см. аудит.
