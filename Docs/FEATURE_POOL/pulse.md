# Pulse Visuals 1.21.11 — карточка источника

Снимок: `_pulse_ref/PulseVisuals-1.21.11/` в ветке референсов (архив
`PulseVisuals-1_21_11-SRC.zip`, сверка 2026-11-23). Minecraft 1.21.11, Yarn, Fabric.
Пакет `pulse`: функции `features/modules/{visuals,hud,utilities}`, ClickGUI
`ui/clickgui`, меню `ui/menu`, косметика `features/cosmetic`, эмоции `features/emote`,
граффити `features/graffiti`. Лицензия в снимке не указана: берутся поведение,
формулы и ассеты с записью в `THIRD_PARTY_NOTICES.md`, код не копируется.

**Статус на 2026-11-24** — сверка по коду `main` `7b089577`
([сводка полноты](../audit/2026-11-24-completeness.md)). В `features/modules/ModuleRegistry`
87 модулей: перенесено полностью 22, частично 29, нет 8, вне объёма 28. Вариантов Pulse в
функциях Kuruma пока нет: перенесены раскладки GUI и HUD, `arrownametag`, `tnttimer` и наложение
воды; остальные строки сопоставлены с общими функциями по настройкам. Параллельный перенос
агента `port-pulse-mio` здесь не учтён.

## Перенесено

| Pulse | Код Kuruma | Примечание |
| --- | --- | --- |
| ~~`ClickGuiScreen`~~ (вкладки, категории, поиск, панель настроек) | `gui-pulse`, пресет дизайна `PULSE` ([ADR-0081](../ADR/0081-pulse-dock-layout.md)) | шрифт SF Pro Display |
| ~~HUD `PulseHudRenderer`, Watermark~~ | раскладка `pulse` в `hud-soup`: Hot Keys, Potions, Cooldowns, остров водяного знака ([ADR-0082](../ADR/0082-pulse-hud-layout.md)) | остальные элементы — общие карточки в дизайне Pulse |
| ~~ArrowNametag~~ | `ArrowNametagFeature` | без прохода сквозь стены, до 20 блоков |
| ~~TNTTimer~~ | `TntTimerFeature` | над самим ТНТ, прямая видимость, до 20 блоков |
| ~~NoFluid~~ | `NoRenderFeature` (`wateroverlay`) | снятие подводного тумана не взято — открывает дальний обзор |
| ~~AspectRatio, FullBright, ItemPhysic, MotionBlur, SelfNametag~~ | `AspectRatioFeature` (16:9, 4:3, 21:9, 1:1, своё), `BrightFeature`, `ItemPhysicsFeature`, `ScreenFiltersFeature` (`motionblur`), `NameTagsFeature` (`showself`) | — |
| ~~Crosshair, BodyGlow, ChinaHat, HitColor~~ | `CrossHairFeature` (Lines), `PlayerOutlinesFeature` (свечение видимых частей моделей, [ADR-0122](../ADR/0122-pulse-body-glow.md)), `ChinaHatFeature`, `HitColorFeature` | вид Pulse требует сверки кадрами |
| ~~ArmorNotifier, TotemTracker, Zoom, FakePlayer, AutoRespawn~~ | `LowArmorNotifyFeature`, `TotemPopFeature`, `ZoomFeature` (`fov`), `FakePlayerFeature`, `AutoRespawnFeature` | команда после возрождения — автоматизация, не переносится; ItemScroller удалён решением владельца ([ADR-0112](../ADR/0112-owner-decisions-quality-audit.md)) |
| ~~EffectNotify, SaturationHud, TargetHUD~~ | `PotionTrackerFeature`, `SaturationFeature`, `TargetHudFeature` (`scale`, `livetime`) | — |
| Острова Notification и ModuleToggle | `Style6NotificationsRenderer` поверх общего HUD уведомлений | Переключения модулей, низкая прочность брони, конец эффекта и обычные локальные сообщения |
| WorldParticles | `AmbientParticlesFeature` | Классика, звёзды, след видимых снарядов и каркасные кубы и ромбы. [ADR-0126](../ADR/0126-pulse-world-particles.md) |

## Перенесено частично

| Pulse | Есть в Kuruma | Чего нет |
| --- | --- | --- |
| Animations | `SmoothInterfaceFeature` (таб, чат, камера) | анимация хотбара, длительности Pulse |
| Atmosphere | `TimeFeature` (время, погода) | погода «Снег» и «Гроза» |
| BlockOverlay | `BlockHighlightFeature`, стиль 6 | Обычная и четыре шейдерные заливки. [ADR-0121](../ADR/0121-pulse-shader-fills.md) |
| CustomHand | `HandTweaksFeature`, `HandsShaderFeature` | 8 анимаций Pulse, шейдеры Pulse, след руки |
| CustomSounds | `HitSoundsFeature` (Bell, Bonk, Bubble, Pop, свой файл, только криты) | UwU, Moan, Hit1–3 Pulse; звуки тотема, дезориентации, явной пыли, построек; тише на расстоянии |
| HitBubble | `HitBubblesFeature` | текстуры Pulse |
| HitboxCustomizer | `HitboxesFeature` (линии взгляда) | режим «Углы», заливка |
| JumpCircles | `jumpcircles.variant=STYLE6` | круг, частицы, блоковая и [шейдерная волна](../ADR/0125-pulse-jump-shockwave.md) |
| KillEffect | `killeffect.variant=SPIRIT`: дух, молния, ударная волна, выбор целей и звёздный залп | [ADR-0123](../ADR/0123-pulse-kill-effect.md) |
| Particles | `HitParticlesFeature`, `TotemParticlesFeature` | индивидуальные настройки по условию, масштаб начала/пика/конца |
| RenderTweaks | `NoRenderFeature` (вариант System) | «Чёрные сердца» |
| TabCustomizer | `TabListFeature` (друзья, цвет, числовой пинг, шапка и подвал) | подсветка себя и группы, головы, пинг «Полоски/Скрыто», друзья наверху |
| Trails | `TrailsFeature` | ленты Pulse, частицы «по телу» |
| WorldCustomizer | `FogFeature`, `SkyColorFeature`, `ScreenFiltersFeature` | туман в стиле 6 добавлен ([ADR-0124](../ADR/0124-pulse-fog.md)); остаются шейдер неба и Vibrance |
| ArmorHud, CooldownsHud, Hotkeys, InventoryHud, Potions | `ArmorFeature`, `CooldownsFeature`, `HotKeysFeature`, `InventoryFeature`, `PotionsFeature` | масштаб элемента (в Kuruma нет у этих элементов); ArmorHud — прочность «Полоска/Проценты»; InventoryHud — общий фон и фон слотов. «Донат зелья» — серверное, вне объёма |
| ClientColor | `ThemeFeature` (цвета клиента) | режимы «Астольфо» и «Радуга» |
| ChatHelper | `ChatHelperFeature` | «Фикс раскладки команд» |
| Cooldowns | `ItemOverlayFeature` (задержки в хотбаре) | «Преобразовывать задержки», «Только в PvP», размер шрифта |
| FreeLook | `FreeLookFeature` | «Удержание / Переключение» |
| ItemHighliter | `HotBarFeature` (`highlightitems`, пульс) | положительные и отрицательные зелья с цветами, прозрачность |
| Optimization | `OptimizationFeature` | динамический FPS, FPS в фоне, лимиты блок-сущностей, предметов, рамок, табличек и частиц Pulse |
| Predictions | `TrajectoriesFeature` | выбор снарядов, градиент, затухание, свечение, пульсация, след частиц |
| ShulkerPreview | `ShulkerPreviewFeature` | «Только с Shift», название, смещение, показ в мире |
| StreamerMode | `NameProtectFeature` | скрытие номера анархии и координат |

## Нет в Kuruma

| Pulse | Что это | База для переноса |
| --- | --- | --- |
| TargetESP | 6 режимов: Призраки, Круг, Квадратик, Орбита, Кольца, Ленты | `TargetRenderFeature` |
| Nimb | нимб над головой | косметика ([ADR-0065](../ADR/0065-pause-cosmetics.md)) |
| HitCounter | счёт ударов по цели | новый элемент HUD |
| LowHp | предупреждение о низком здоровье | новый элемент HUD |
| TotemBar | запас тотемов | `ConsumableFeature` или новый элемент |
| ItemPickupLogger | уведомления о подобранном | `notifications` |
| SoundController | громкость категорий звуков | новая функция |
| HitRange | круг дальности удара | ждёт решения владельца (боевая подсказка) |
| Остров Music | медиа | решение по SMTC |
| Экран клавиатуры биндов (`keybind/*`) | экран дока и меню паузы на общем каталоге | клавиатура, мышь, быстрые назначения и история по ADR-0114 |
| Главное меню и пауза (`ui/menu`) | стартовые экраны | B-START |
| Косметика GeckoLib, эмоции BOBJ, граффити; набор Halloween (крылья, питомцы, шапки, граффити, рюкзаки) | косметика и эмоции | `Cosmetics`, `playeranimations`; граффити только локально |

## Вне объёма

SeeInvisible (раскрывает скрытое); остров EventStatus и «донат» зелья (серверные данные);
менеджер инвентаря (`invmanager/*`); автоматизация боя, движения, инвентаря и сервера: AucHelper,
AutoCommand, AutoDuel, AutoEat, AutoInvest, AutoLeave, AutoPotion, AutoReconnect, CommandSafe,
ElytraSwap, FCHelper, FTHelper, FastExp, FastSwap, FunTimeRegions, HWHelper, HWJoiner,
HealingHelper, ItemSwap, LockSlot, MaceHelper, PVPSafe, RWHelper, RWJoiner, ShiftTab, Sprint,
TapeMouse.
