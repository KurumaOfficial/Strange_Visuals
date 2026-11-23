# Mio — карточка источника

Снимок: `_mio_ref/mio-sources/` в ветке референсов (архив `mio-sources.rar`, сверка
2026-11-23). Восстановленные декомпиляцией исходники Mio для Minecraft 1.21.11
(`SOURCE_STATUS.md`: имена частично обфусцированы, часть методов не восстановлена).
**Mio — чит-клиент.** По требованию владельца переносятся только визуальные функции,
разрешённые на серверах, урезанные так, чтобы ничего не было видно сквозь стены и дальше
обычного. Код только читается, не собирается и не запускается.

## Интерфейс

| Mio | Kuruma | Статус |
| --- | --- | --- |
| ClickGUI (`UIModule`, настройки `ColorsModule`, `FontsModule`) | стиль GUI `mio` | в плане |
| HUD (`HUDModule`, `WatermarkModule`, `ModuleListModule`, `NotificationsModule`) | стиль HUD `mio` | в плане |

## Визуальные функции-кандидаты

Ambience (`time`/`fog`), Animations и Swing (`handtweaks`), Blur (`screenfilters`/размытие
меню), Crosshair, Glint (цвет зачарования — новая), Hitmarker (новая), KillEffects,
Particles, PlayerModel, Shader (сверить с `handsshader`), Skybox (`skycolor`), Trails,
ViewModel (`handtweaks`), Tooltips (сверить), NoRender (`nofire`), NoBob (`camtweaks`),
Zoom, FreeLook, Totems (`totempop`), BetterChat и ExtraTab (сверить), Music (решение по
медиа), Graph и Metrics (график FPS и пинга — новый HUD-кандидат), BreakHighlight
(подсветка ломаемого блока своим игроком — сверить с `blockhighlight`).

## Вне объёма

Всё боевое, движение, пакеты, автоматизация и раскрытие скрытого: Aura, AutoCrystal,
Criticals, Velocity, Reach, Flight, Speed, Scaffold, Xray, ESP, Chams, Tracers, HoleESP,
LogoutSpots, NewChunks, StashFinder, VoidESP, PhaseESP, Skeleton, TextRadar, VisualRange,
Search, Nuker, AutoArmor, InventoryCleaner, ChestStealer и подобные.
