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

| Rain | Код Strange Visuals | Примечание |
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
| Menu3D | `ThemeFeature` (группа `style7world`), `MenuGhost`, `Style7MenuScreen` | Это не трёхмерное главное меню, а закрытое меню настроек, остающееся висеть в мире; рядом со стилем 3 «Осколки» ([MenuShatter](../../modules/render/src/main/java/dev/kuruma/render/menu/MenuShatter.java)). Только меню стиля 7. [ADR-0399](../ADR/0399-style7-menu-left-in-the-world.md) |

## Перенесено частично

| Rain | Есть в Strange Visuals | Чего нет |
| --- | --- | --- |
| GUI Rain | Раскладка `style7`, локальные страницы конфигов и друзей, быстрый выбор пресетов и своего цвета с плавным переходом. [ADR-0147](../ADR/0147-style7-local-pages.md) · [ADR-0148](../ADR/0148-style7-color-presets.md) | — |
| ArmorHUD | `ArmorFeature` | Всё перенесено: «Отображать прочность» — `armor.showdamage` в раскладке стиля 7, остальные раскладки показывают прочность полоской предмета. [ADR-0402](../ADR/0402-style7-presets-and-small-settings.md) |
| Saturation | `SaturationFeature` | Всё перенесено: «Отображать пустоту» — `saturation.showempty` во всех раскладках ([ADR-0401](../ADR/0401-saturation-empty-and-nofluid-lava.md)); значки «Голода» (`food_*_hunger` при эффекте) во всех раскладках с рядом иконок и подъём пузырей воздуха на ряд над рядом насыщения (слот `AIR_BUBBLES_LIFT`) — [ADR-0434](../ADR/0434-style7-rest-3-game-check.md) |
| Interface | `ThemeFeature` (шесть пресетов тем, быстрый выбор в окне) | Всё перенесено: темы Interface уже есть ([ADR-0148](../ADR/0148-style7-color-presets.md)); пункт карточки был устаревшим |
| FakePlayer | `FakePlayerFeature` | никнейм |
| HitSounds | `HitSoundsFeature` (только криты, громкость) | звуки Rain не сверены |
| Blink («визуальные слепки игрока») | `GhostFeature` (`time` остаётся до 3 с, `dashed` — бегущий пунктир в режиме «Боксы») | Пунктир перенесён ([ADR-0431](../ADR/0431-style7-custom-hitbox.md)); время до 5 с не сделано; заливка своя (`shaderfill`) ([ADR-0402](../ADR/0402-style7-presets-and-small-settings.md)) |
| CustomHitBox | `HitboxesFeature`, вариант `STYLE7` (`Style7Boxes`) | Всё перенесено: заливка ×0,25, пунктир и разрыв, эффект урона, «только игроки», толщина, предел 20 блоков ([ADR-0431](../ADR/0431-style7-custom-hitbox.md)) |
| HitBubbles | `HitBubblesFeature`, вариант `STYLE7` (`Style7Bubbles`) | Всё перенесено: портал-квадрат с текстурой эталона, цвет клиента или свой ([ADR-0432](../ADR/0432-style7-hit-bubbles-and-jump-circles.md)) |
| HitParticles | `HitParticlesFeature`, вариант `STYLE7` | Всё перенесено: режимы «Взрыв/Отскоки», 9 типов, гравитация, количество, размер, сила, время жизни. [ADR-0212](../ADR/0212-style7-particles-and-trails.md) |
| HitColor | `HitColorFeature`, вариант `STYLE7` (цвет клиента или свой, прозрачность, «Плавность») | «Плавность» перенесена как перекраска ванильного оверлея урона с нарастанием по ряду и своим прогрессом у каждой сущности ([ADR-0434](../ADR/0434-style7-rest-3-game-check.md)). Слой брони (`style7armor`, [ADR-0454](../ADR/0454-style7-hitcolor-armor-layer.md)) перенесён, в игре не снят; красная вспышка в игре снята, ход «Плавности» по кадрам не оценён |
| ItemHighliter | `HotBarFeature` (`highlightitems`, индивидуальные цвета, скорость пульсации и нижняя граница непрозрачности) | Открытые контейнеры и карточка Inventory используют ту же палитру. Тон лежит под предметом, как в `drawSlot` Rain ([ADR-0160](../ADR/0160-shared-slot-highlights.md)). Осталось сверить кадры с Rain |
| ItemViewModel | `HandTweaksFeature` (позы рук) | перетаскивание мышью есть: ручки рук в общем редакторе HUD (`HandLayoutEditor`, коммит `003702d55`) двигают и поворачивают позу вида по умолчанию, куда перенесены значения эталона; отдельного экрана, как в эталоне, нет (2026-12-05, HANDOFF_2026-12-05). «Время» Blink до 5 с сделано ([ADR-0462](../ADR/0462-release-leftovers-blink-p09-links-ci.md)) |
| JumpCircle | `JumpCirclesFeature`, вариант `STYLE7` (`Style7JumpCircles`: «Сияющий»/«Кольцо», размер, время жизни, появление, уход) | Всё перенесено ([ADR-0432](../ADR/0432-style7-hit-bubbles-and-jump-circles.md)) |
| NameTags | `NameTagsFeature` | Всё перенесено: «Добавить тени» — `nametags.textshadow`; «Убрать фон» — `alpha` = 0 ([ADR-0402](../ADR/0402-style7-presets-and-small-settings.md)) |
| NoFluid | `NoRenderFeature` (`wateroverlay`, `lavafog`) | «Под лавой» — `nofire.lavafog` ([ADR-0401](../ADR/0401-saturation-empty-and-nofluid-lava.md)); снятие подводного тумана вне объёма |
| Perspective | `CameraTweaksFeature`, `FreeLookFeature` (`activation` = удержание или переключение) | Всё перенесено: «режим удержания» уже был ([ADR-0402](../ADR/0402-style7-presets-and-small-settings.md)) |
| Predicts | `TrajectoriesFeature` (группа `weapons`) | Всё перенесено: выбор оружия — арбалет, лук, перл, трезубец ([ADR-0402](../ADR/0402-style7-presets-and-small-settings.md)) |
| ScoreBoard | `ScoreboardFeature` (`showscores`, `size`), `NoRenderFeature` | Всё перенесено: «Убрать числа» ([ADR-0402](../ADR/0402-style7-presets-and-small-settings.md)), «Размер» 0,1–3 одним масштабом в ядре для всех раскладок ([ADR-0433](../ADR/0433-scoreboard-size-hud-scaled.md)) |
| SwingAnimation | `HandTweaksFeature` | пресет и сила Rain |
| TimeChanger | `TimeFeature` (`STYLE7_DAWN` 23041, `STYLE7_DUSK` 12610) | Всё перенесено: тики сверены с эталоном ([ADR-0402](../ADR/0402-style7-presets-and-small-settings.md)) |
| Trails | `TrailsFeature`, вариант `STYLE7`, режим `style7mode` | Всё перенесено: «Линия» и «Новый» рядом со следами шагов. [ADR-0212](../ADR/0212-style7-particles-and-trails.md) |
| WorldParticles | `AmbientParticlesFeature`, вариант `STYLE7` | Всё перенесено: режимы «Частицы» (8 картинок) и «Кубы 3D». [ADR-0212](../ADR/0212-style7-particles-and-trails.md) |
| WayPoint | `GpsFeature` (точки, вид `STYLE7`, `waypointscale`, `waypointfade`, `waypointfadedistance`) | Перенесены панель Rain с изогнутым указателем, размер, затухание вблизи и метка смерти. [ADR-0163](../ADR/0163-waypoint-icons-and-world-looks.md). Клавиши создания на месте игрока (`waypointkey`, место `PLAYER`) и удаления последней точки (`waypointremovekey`) готовы ([ADR-0182](../ADR/0182-waypoint-keys.md)). Авто-метки FunTime вне объёма |
| Zoom | `ZoomFeature`, режим `STYLE7` | Перенесены кратность, сила скролла, кинематографическая камера ([ADR-0402](../ADR/0402-style7-presets-and-small-settings.md)). Увеличение интерфейса (Ctrl+Shift+клавиша в открытом экране, `style7guizoom`) перенесено, мышь отображается назад по-настоящему ([ADR-0453](../ADR/0453-style7-gui-zoom.md)); в игре не снято |
| PickUpLogger | `itempickup` (прямой подбор, рост содержимого шалкеров `shulkers`) | Фильтр «Только донат предметы». [ADR-0149](../ADR/0149-local-item-pickups.md) · [ADR-0215](../ADR/0215-shulker-pickups.md) |
| Главное меню (`ui/mainmenu`) | `menu-screens`, стиль `style7`: 11 фонов, название, приветствие, четыре стеклянные кнопки, смена фона, переход к ванильному меню, «Slide to exit» | Аккаунты, ссылки на каналы эталона и его звук — вне объёма; «Mods» открывает папку модов; паузы и вопроса перед выходом у эталона нет — ванильные. [ADR-0213](../ADR/0213-style7-start-screen.md) |

## Не переносится

| Rain | Что это | Решение |
| --- | --- | --- |
| FrameSync | ограничитель частоты кадров («до частоты монитора») с индикатором FPS | не визуальная функция; в снимке эталона не подключена (нет вызовов); пропуск кадров ухудшает вид; нужное есть в ванильном лимите, VSync и MCP. [ADR-0400](../ADR/0400-framesync-not-transferred.md) |

## Нет в Strange Visuals

| Rain | Что это | База для переноса |
| --- | --- | --- |
| MediaPlayerInfo | медиа в HUD | решение по медиа (B-RAIN-HUD) **2026-12-05:** общий источник медиа (Windows SMTC через помощник) и общая карточка HUD «Музыка» во всех раскладках сделаны ([ADR-0461](../ADR/0461-media-smtc-helper-and-music-card.md)); собственный вид этого плеера эталона не перенесён (остаток, строится поверх `MediaPlayback`). |
| CommandFix, CrosshairHp, FriendsColor, PingInChat | Раскладка команд, здоровье у прицела, друзья в цветной броне, звук упоминания | `chathelper`, `crosshair`, `hitboxes`, `notifications` |
| Эмоции (`emote/EmoteController`, колесо `ui/emote/EmoteWheel`) | локальные эмоции и колесо | Каталог эмоций эталон скачивает со своего сервера (`social/emote/EmoteCatalog`); в снимке нет ни одной эмоции. Перенос — через `emotes` (ADR-0183), когда будет источник анимаций; причины — [ADR-0214](../ADR/0214-style7-emotes-not-transferred.md) |

## Вне объёма

Облачные конфиги и аккаунты; автоматизация и серверные помощники: AutoEat, AutoInvest,
AutoRecconect, AutoResale, AutoSprint, BurHelper, ElytraSwap, FastExp, FuntimeHelper,
HwAnarchyHelper, ItemSwap, LockSlot, SearchHelper, ShiftTap, TapeMouse.
