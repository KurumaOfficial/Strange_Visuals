# Rain Visuals — карточка источника

Снимок: `_rain_ref/RainVisuals/` в ветке референсов (архив `RainVisuals-java-project.zip`,
сверка 2026-11-23). Minecraft 1.21.11, Yarn, Fabric, Kotlin-рантайм. В `fabric.mod.json`
указана лицензия CC0-1.0. Правила проекта всё равно требуют собственной реализации;
ассеты записываются в `THIRD_PARTY_NOTICES.md`. Пакет `kotakbaz.rain`: функции
`module/modules/{hud,player,render}`, ClickGUI `ui/menu/ClickGuiScreen*`, HUD `ui/hud`,
главное меню `ui/mainmenu`, эмоции `emote`, точки пути `waypoint`.

В `module/ModuleCatalog` 79 модулей. [Сверка от 24 ноября](../audit/2026-11-24-completeness.md)
зафиксировала их состояние на `main` `7b089577`. В таблицах ниже учтены и более поздние
переносы, включая звуки мира и локальный подбор предметов.

## Перенесено

| Rain | Код Kuruma | Примечание |
| --- | --- | --- |
| ~~`ClickGuiScreen`~~ (окно, боковая панель, карточки в две колонки) | `gui-style7`, пресет дизайна `STYLE7` ([ADR-0083](../ADR/0083-rain-layout.md)) | страницы конфигов и друзей — ниже; облачные конфиги и аккаунты вне объёма |
| ~~HUD: Keybinds, PotionEffects, ItemCooldowns, Watermark, TargetHUD, CoordinatesHUD, Notify~~ | раскладка `style7` в `hud-style1` ([ADR-0084](../ADR/0084-rain-hud-layout.md)); координаты — через `PlayerInfoFeature` | медиа — ниже |
| ~~AspectRatio, Fullbright, ItemPhysic, ColorSaturation, CustomFog~~ | `AspectRatioFeature`, `BrightFeature`, `ItemPhysicsFeature`, `ScreenFiltersFeature`, `FogFeature` (дальность, плотность, цвет) | — |
| ~~BlockOverlay, BodyGlow, ThirdName~~ | `BlockHighlightFeature`, режим ауры в `PlayerOutlinesFeature`, `NameTagsFeature` (`showself`) | аура своего игрока проверена в клиенте. [ADR-0086](../ADR/0086-rain-world-visuals.md) |
| ~~AutoRespawn, ChangeHand, ChatHistory, ChatTranslation, Cooldowns~~ | `AutoRespawnFeature`, `HandTweaksFeature` (`swaphandkey`, `swapafterattack`), `ChatHelperFeature`, `core/client/ChatTranslator` (входящие и отправка), `ItemOverlayFeature` | — |
| ~~NameProtect, ShulkerHelper, TotemTracker~~ | `NameProtectFeature`, `ShulkerPreviewFeature`, `TotemPopFeature` | ItemScroller удалён решением владельца (автоматизация инвентаря), [ADR-0112](../ADR/0112-owner-decisions-quality-audit.md) |
| HitWaves, Traces | `hitwaves` и следы шагов `trails.variant=STYLE7` | [ADR-0086](../ADR/0086-rain-world-visuals.md) |
| Souls | `killeffect.variant=SOULS` | [ADR-0087](../ADR/0087-rain-souls.md) |
| TargetESP | `targetrender.variant=STYLE7`, пять видов | [ADR-0088](../ADR/0088-rain-target-esp.md) |
| RenderTweaks | `nofire.variant=STYLE7`, десять переключателей | [ADR-0086](../ADR/0086-rain-world-visuals.md) |
| SoundsController | `modulesounds`, звуки мира | Фейерверки, возврат трезубца, раздельные бросок и разбивание пузырьков опыта и подбор сфер. [ADR-0150](../ADR/0150-world-sound-controls.md) |
| InterfaceAnimation | `SmoothInterfaceFeature` (чат, таб, инвентарь и хотбар) | Настраиваемая длительность рамки в общем HUD. [ADR-0151](../ADR/0151-dock-waypoints-and-hotbar.md) |
| CustomSky | `skycolor`, `skyshadervariant=STYLE7`, режимы `style7skymode` (Небесный, Кинематографичный, Сумеречный, Тематический), туман `style7skyfog` | Небо заменяет весь ванильный проход неба, шейдеры эталона совпадают побитно. [ADR-0211](../ADR/0211-style7-sky-shaders.md) |

## Перенесено частично

| Rain | Есть в Kuruma | Чего нет |
| --- | --- | --- |
| GUI Rain | Раскладка `style7`, локальные страницы конфигов и друзей, быстрый выбор пресетов и своего цвета с плавным переходом. [ADR-0147](../ADR/0147-style7-local-pages.md) · [ADR-0148](../ADR/0148-style7-color-presets.md) | — |
| ArmorHUD | `ArmorFeature` | переключатель «Отображать прочность» |
| Saturation | `SaturationFeature` | «Отображать пустоту» |
| Interface | `ThemeFeature` | темы Rain |
| FakePlayer | `FakePlayerFeature` | никнейм |
| HitSounds | `HitSoundsFeature` (только криты, громкость) | звуки Rain не сверены |
| Blink («визуальные слепки игрока») | `GhostFeature` | заливка, пунктир, время жизни Rain |
| CustomHitBox | `HitboxesFeature` | заливка, пунктирная обводка, разрыв, эффект урона, «только игроки» |
| HitBubbles | `HitBubblesFeature` | вид Rain |
| HitParticles | `HitParticlesFeature`, вариант `STYLE7` | Всё перенесено: режимы «Взрыв/Отскоки», 9 типов, гравитация, количество, размер, сила, время жизни. [ADR-0212](../ADR/0212-style7-particles-and-trails.md) |
| HitColor | `HitColorFeature` | «Плавность» |
| ItemHighliter | `HotBarFeature` (`highlightitems`, индивидуальные цвета, скорость пульсации и нижняя граница непрозрачности) | Открытые контейнеры и карточка Inventory используют ту же палитру. Тон лежит под предметом, как в `drawSlot` Rain ([ADR-0160](../ADR/0160-shared-slot-highlights.md)). Осталось сверить кадры с Rain |
| ItemViewModel | `HandTweaksFeature` (позы рук) | интерактивное перемещение |
| JumpCircle | `JumpCirclesFeature` (размер, время, появление, уход) | вид Rain |
| NameTags | `NameTagsFeature` | тени текста |
| NoFluid | `NoRenderFeature` (`wateroverlay`) | «Под лавой»; снятие подводного тумана вне объёма |
| Perspective | `CameraTweaksFeature`, `FreeLookFeature` | режим удержания |
| Predicts | `TrajectoriesFeature` | выбор оружия (арбалет, лук, перл, трезубец) |
| ScoreBoard | `ScoreboardFeature`, `NoRenderFeature` | «Убрать числа», размер |
| SwingAnimation | `HandTweaksFeature` | пресет и сила Rain |
| TimeChanger | `TimeFeature` | тики Dawn и Dusk не сверены |
| Trails | `TrailsFeature`, вариант `STYLE7`, режим `style7mode` | Всё перенесено: «Линия» и «Новый» рядом со следами шагов. [ADR-0212](../ADR/0212-style7-particles-and-trails.md) |
| WorldParticles | `AmbientParticlesFeature`, вариант `STYLE7` | Всё перенесено: режимы «Частицы» (8 картинок) и «Кубы 3D». [ADR-0212](../ADR/0212-style7-particles-and-trails.md) |
| WayPoint | `GpsFeature` (точки, вид `STYLE7`, `waypointscale`, `waypointfade`, `waypointfadedistance`) | Перенесены панель Rain с изогнутым указателем, размер, затухание вблизи и метка смерти. [ADR-0163](../ADR/0163-waypoint-icons-and-world-looks.md). Клавиши создания на месте игрока (`waypointkey`, место `PLAYER`) и удаления последней точки (`waypointremovekey`) готовы ([ADR-0182](../ADR/0182-waypoint-keys.md)). Авто-метки FunTime вне объёма |
| Zoom | `ZoomFeature` | кинематографическая камера, сила скролла |
| PickUpLogger | `itempickup` (прямой подбор, рост содержимого шалкеров `shulkers`) | Фильтр «Только донат предметы». [ADR-0149](../ADR/0149-local-item-pickups.md) · [ADR-0215](../ADR/0215-shulker-pickups.md) |
| Главное меню (`ui/mainmenu`) | `menu-screens`, стиль `style7`: 11 фонов, название, приветствие, четыре стеклянные кнопки, смена фона, переход к ванильному меню, «Slide to exit» | Аккаунты, ссылки на каналы эталона и его звук — вне объёма; «Mods» открывает папку модов; паузы и вопроса перед выходом у эталона нет — ванильные. [ADR-0213](../ADR/0213-style7-start-screen.md) |

## Нет в Kuruma

| Rain | Что это | База для переноса |
| --- | --- | --- |
| Menu3D | закрытое меню остаётся в мире и гаснет | новая |
| FrameSync | ограничение кадров частотой монитора | `OptimizationFeature` |
| MediaPlayerInfo | медиа в HUD | решение по медиа (B-RAIN-HUD) |
| CommandFix, CrosshairHp, FriendsColor, PingInChat | Раскладка команд, здоровье у прицела, друзья в цветной броне, звук упоминания | `chathelper`, `crosshair`, `hitboxes`, `notifications` |
| Эмоции (`emote/EmoteController`, колесо `ui/emote/EmoteWheel`) | локальные эмоции и колесо | Каталог эмоций эталон скачивает со своего сервера (`social/emote/EmoteCatalog`); в снимке нет ни одной эмоции. Перенос — через `emotes` (ADR-0183), когда будет источник анимаций; причины — [ADR-0214](../ADR/0214-style7-emotes-not-transferred.md) |

## Вне объёма

Облачные конфиги и аккаунты; автоматизация и серверные помощники: AutoEat, AutoInvest,
AutoRecconect, AutoResale, AutoSprint, BurHelper, ElytraSwap, FastExp, FuntimeHelper,
HwAnarchyHelper, ItemSwap, LockSlot, SearchHelper, ShiftTap, TapeMouse.
