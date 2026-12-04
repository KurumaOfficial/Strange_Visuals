# Mio — карточка источника

Снимок: `_mio_ref/mio-sources/` в ветке референсов (архив `mio-sources.rar`, сверка
2026-11-23). Восстановленные декомпиляцией исходники Mio для Minecraft 1.21.11
(`SOURCE_STATUS.md`: имена частично обфусцированы, часть методов не восстановлена).
**Mio — чит-клиент.** По требованию владельца переносятся только визуальные функции,
разрешённые на серверах, урезанные так, чтобы ничего не было видно сквозь стены и дальше
обычного. Код только читается, не собирается и не запускается.

**Статус на 2026-12-04** (стиль 9: HUD голым текстом и режимы цвета — ADR-0411, 0435–0438). **Статус на 2026-12-02.** На 2026-11-24 (по коду `main` `7b089577`,
[сводка полноты](../audit/2026-11-24-completeness.md)) в Strange Visuals не было перенесено ничего: 201 класс
`*Module`, нет 59, вне объёма 142. С тех пор сделаны стиль GUI `style9`, раскладка HUD `style9`,
собственные элементы HUD, страница «Активность» и Hitmarker (таблицы ниже, ADR-0226–0230, 0258, 0259).
Имена настроек в снимке скрыты (`recoveredText$N`), поэтому сверка возможна только по назначению
модуля; перед переносом каждой строки нужно восстановить её настройки по байткоду.

## Интерфейс (статус на 2026-11-28)

| Mio | Что нужно |
| --- | --- |
| ClickGUI (`UIModule`, `ColorsModule`, `FontsModule`, `SettingsModule`) | сделано 2026-11-28: стиль GUI `style9` (ADR-0226), оформление и шрифт Liberation Sans (ADR-0227). сделано 2026-12-02: перекраска цветов настройками темы ([ADR-0395](../ADR/0395-style9-recolour.md)), звуки наведения и щелчков ([ADR-0396](../ADR/0396-style9-menu-sounds.md)), перетаскивание панелей с сохранением в конфиге ([ADR-0397](../ADR/0397-style9-draggable-panels.md)). Китайский язык меню не переносится: в эталоне нет переводов, только таблицы глифов шрифта ([ADR-0436](../ADR/0436-style9-armor-effects-assumptions.md)) |
| HUD (`HUDModule`, `WatermarkModule`, `ModuleListModule`, `NotificationsModule`) | сделано 2026-11-28: раскладка HUD `style9` на общих карточках в дизайне `STYLE9` (ADR-0228). Список модулей в цвете текста HUD с тенью ([ADR-0398](../ADR/0398-style9-hud-text-and-remainder.md)); остальные карточки стиля 9 — голый текст по эталону ([ADR-0411](../ADR/0411-style9-own-hud-cards-partial.md), Graph, Indicator, PlayerModel — [ADR-0437](../ADR/0437-style9-graph-indicator-playermodel.md)); режимы цвета «один / пульс / радуга / свои цвета» с тестами ([ADR-0435](../ADR/0435-style9-hud-color-tests-and-reference-check.md)); допущения по броне и эффектам — [ADR-0436](../ADR/0436-style9-armor-effects-assumptions.md) |
| Страница «Активность» (ADR-0237) | сделано 2026-12-01: кнопка и страница в меню стиля 9 (ADR-0258); значок игрока рисуется раскладкой HUD `style9` |

## Нет в Strange Visuals — визуальные кандидаты

| Mio | База Strange Visuals | Примечание |
| --- | --- | --- |
| Ambience | `time`, `fog`, `fogblur` | глубина резкости сделана 2026-12-02 режимом «Глубина резкости» функции Fog Blur (ADR-0314); время, погода, яркость уже есть |
| Animations, Swing, ViewModel | `handtweaks` | — |
| Blur | размытие меню и инвентаря в `theme` | — |
| Borders | `borders` | сделано 2026-12-02: границы чанков сеткой в пределах 20 блоков (ADR-0262) |
| BreakHighlight | `breakhighlight` | сделано 2026-12-02 (ADR-0312): рамка на гранях растёт с прогрессом ломания; свой блок и чужие в пределах 20 блоков при прямой видимости; прогресс читается интерфейсом `BlockCracks` у `LevelRenderer` |
| Crosshair, Hitmarker | `crosshair` (`hitmarker`) | Hitmarker сделан 2026-12-01 вариантом стиля 9 над любым прицелом, группа `style9hit` (ADR-0259; подтверждён в игре, ADR-0340); сам прицел Mio не перенесён |
| FreeLook, NoBob, Zoom | `freelook`, `nofire` (`style4walkbob`), `zoom` | — |
| Glint | `glint` (`GlintFeature`) | цвет зачарования |
| Highlight, Shader | `blockhighlight`, `handsshader` | перед переносом проверить, что ничего не видно сквозь стены |
| KillEffects, Particles, Trails, Trajectories | `killeffect`, `particletweaks`, `trails`, `trajectories` | сверка [2026-12-02](../audit/2026-12-02-mio-visuals.md): Trails — вариант стиля 9 (ADR-0260), Trajectories — вариант стиля 9 (ADR-0261); KillEffects: молния и частицы уже были, пепельный всплеск — вариант `STYLE9` (ADR-0313); Particles — функция `particletweaks` (ADR-0311): цвет, размер, скорость и количество ванильных частиц по семи видам |
| NameTags, NoRender, NoEffects | `nametags`, `nofire` | NameTags: вид таблички уже есть, здоровье, пинг, режим игры и чары — вне объёма (сверх ванильной таблички) |
| Skybox, Tooltips, Waypoints | `skycolor`, `shulkerpreview`, `gps` | — |
| BetterChat, AntiSpam, ChatFilter, ExtraTab | `chathelper`, `tablist` | — |
| AutoRespawn, MiddleClick, NameProtect | `autorespawn`, `addfriend`, `nameprotect` | — |
| CustomDeathText, ExtraScreenshot, SkinFlicker, SoundBlocker, NoNarrator | — | новые мелкие функции |
| HUD: Armor, Chat, Effects, Inventory, ModuleList, Position, Totems, Watermark | общие представления HUD | вид Mio |
| HUD: Direction, Metrics | `direction`, `metrics` (HUD, ADR-0229) | сделано 2026-12-01 во всех раскладках; счётчики сундуков и шалкеров эталона не перенесены |
| HUD: Graph, Indicator, LagOMeter, PlayerModel, Welcomer | `graph`, `indicator`, `lagmeter`, `playermodel`, `welcomer` (HUD, ADR-0230) | сделано 2026-12-01 во всех раскладках; только собственные эффекты, тишина обновлений времени сервера, своя модель |
| HUD: Music | — | решение по медиа |

## Вне объёма

Сквозь стены и раскрытие скрытого: Chams, ESP, HoleESP, LogoutSpots, PhaseESP, Search, Skeleton,
Tracers, Tunnels, ViewClip, VoidESP, Xray, EntityList, Map, TextRadar, VisualRange, StashFinder.
Служебное и внешние сервисы: AntiCheat, Baritone, Discord, IRC, Crypto, WebhookNotifs.
Автоматизация, чат и пакеты: Announcer, AntiAFK, AntiAim, AntiCyrillic, AntiQuit, AutoReconnect,
AutoSign, ChestSearchBar, CoordLogger, Heaven, NoPacketKick, NoRotate, Spammer. Все модули
категорий COMBAT (35), MOVEMENT (26), EXPLOIT (19) и PLAYER, кроме NameProtect и NoEffects (26).
