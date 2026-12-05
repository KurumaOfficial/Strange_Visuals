# Pulse Visuals 1.21.11 — карточка источника

Снимок: `_pulse_ref/PulseVisuals-1.21.11/` в ветке референсов (архив
`PulseVisuals-1_21_11-SRC.zip`, сверка 2026-11-23). Minecraft 1.21.11, Yarn, Fabric.
Пакет `pulse`: функции `features/modules/{visuals,hud,utilities}`, ClickGUI
`ui/clickgui`, меню `ui/menu`, косметика `features/cosmetic`, эмоции `features/emote`,
граффити `features/graffiti`. Лицензия в снимке не указана: берутся поведение,
формулы и ассеты с записью в `THIRD_PARTY_NOTICES.md`, код не копируется.

**Статус на 2026-12-02**. В таблицах учтены опубликованные изменения и текущая сверка; общая картина — [передача 2 декабря](../HANDOFF_2026-12-02.md).
Критерии закрытия и оставшиеся пакеты собраны в [очереди переноса](../TRANSFER_QUEUE.md).

## Перенесено

| Pulse | Код Strange Visuals | Примечание |
| --- | --- | --- |
| ~~`ClickGuiScreen`~~ (вкладки, категории, поиск, панель настроек) | `gui-style6`, пресет дизайна `STYLE6` ([ADR-0081](../ADR/0081-pulse-dock-layout.md)) | шрифт SF Pro Display |
| ~~HUD `PulseHudRenderer`, Watermark~~ | раскладка `style6` в `hud-style1`: Hot Keys, Potions, Cooldowns, остров водяного знака ([ADR-0082](../ADR/0082-pulse-hud-layout.md)) | остальные элементы — общие карточки в дизайне Pulse |
| ~~ArrowNametag~~ | `ArrowNametagFeature` | без прохода сквозь стены, до 20 блоков |
| ~~TNTTimer~~ | `TntTimerFeature` | над самим ТНТ, прямая видимость, до 20 блоков |
| ~~NoFluid~~ | `NoRenderFeature` (`wateroverlay`) | снятие подводного тумана не взято — открывает дальний обзор |
| ~~AspectRatio, FullBright, ItemPhysic, MotionBlur, SelfNametag~~ | `AspectRatioFeature` (16:9, 4:3, 21:9, 1:1, своё), `BrightFeature`, `ItemPhysicsFeature`, `ScreenFiltersFeature` (`motionblur`), `NameTagsFeature` (`showself`) | — |
| ~~Crosshair, BodyGlow, ChinaHat, HitColor~~ | `CrossHairFeature` (Lines), `PlayerOutlinesFeature` (свечение видимых частей моделей, [ADR-0122](../ADR/0122-pulse-body-glow.md)), `ChinaHatFeature`, `HitColorFeature` | вид Pulse требует сверки кадрами |
| ~~ArmorNotifier, TotemTracker, Zoom, FakePlayer, AutoRespawn~~ | `LowArmorNotifyFeature`, `TotemPopFeature`, `ZoomFeature` (`fov`), `FakePlayerFeature`, `AutoRespawnFeature` | команда после возрождения — автоматизация, не переносится; ItemScroller удалён решением владельца ([ADR-0112](../ADR/0112-owner-decisions-quality-audit.md)) |
| ~~EffectNotify, SaturationHud, TargetHUD~~ | `PotionTrackerFeature`, `SaturationFeature`, `TargetHudFeature` (`scale`, `livetime`) | — |
| Острова Notification и ModuleToggle | `Style6NotificationsRenderer` поверх общего HUD уведомлений | Переключения модулей, низкая прочность брони, конец эффекта и обычные локальные сообщения |
| WorldParticles | `AmbientParticlesFeature` | Классика, звёзды, след видимых снарядов и каркасные кубы и ромбы. [ADR-0126](../ADR/0126-pulse-world-particles.md) |
| TargetESP | `TargetRenderFeature`, `STYLE6` | Призраки, круг, квадрат, орбита, кольца и ленты. [ADR-0120](../ADR/0120-pulse-target-esp.md) |
| HitCounter, LowHp, TotemBar | Общие элементы HUD | [ADR-0115](../ADR/0115-shared-combat-status-hud.md); значок тотема в раскладке 6 — «Рисованный» или «Картинка» (две картинки эталона, [ADR-0332](../ADR/0332-totem-bar-picture-icons.md)) |
| Нимб и экран клавиш | Общая косметика ESC, экран клавиш Dock и ESC | [Нимб](../ADR/0091-halo-cosmetic.md) · [Клавиши](../ADR/0114-style6-key-manager.md) |
| ~~HitRange~~ | `HitRangeFeature` (`hitrange`), вариант `STYLE6`: круг радиуса досягаемости с заливкой и краем, зелёный при игроке в радиусе, красный иначе; свой и чужие круги | эталонные шейдеры не брались (свой `WorldVolume`, ADR-0427). Только игроки в прямой видимости, ≤ 20 блоков, с проверкой глубины. [ADR-0427](../ADR/0427-hit-range-circle.md) |
| Косметика `features/cosmetic` (модели GeckoLib) и набор Halloween | `ModelCosmeticsFeature` (`cosmeticmodels`) и свой загрузчик Bedrock `features-visuals/bedrock`: 84 модели бандла — 25 шапок, 20 крыльев, 24 питомца, 15 на спину, из них 21 модель Halloween — в общей косметике ESC, по одной на слот, только на своём игроке | Анимации по состояниям, кадры текстуры. Ключи без режима сглаживаются как у Pulse, `easing` читается. Плащи-картинки бандла перенесены ([ADR-0236](../ADR/0236-picture-capes.md)), граффити — локально ([ADR-0184](../ADR/0184-local-graffiti.md)); «Призрак» набора Halloween (только превью, без модели) остаётся открытым. Единое меню косметики со всех эталонов — [ADR-0423](../ADR/0423-cosmetics-all-inventory.md). [ADR-0174](../ADR/0174-bedrock-model-cosmetics.md) · [0175](../ADR/0175-bedrock-geometry.md) · [0176](../ADR/0176-bedrock-animations.md) · [0177](../ADR/0177-bedrock-model-rendering.md) |
| HitBubble, HitboxCustomizer, RenderTweaks | `HitBubblesFeature`, `HitboxesFeature`, `NoRenderFeature` | Текстуры пузырей, углы и заливка, чёрные сердца. [ADR-0100](../ADR/0100-pulse-in-existing-features.md) |
| TabCustomizer, ChatHelper, FreeLook | Общие функции | Подсветка себя и друзей, головы, режимы пинга, сортировка, исправление раскладки команды, удержание и переключение. [ADR-0100](../ADR/0100-pulse-in-existing-features.md) |
| Inventory HUD | `InventoryFeature` и сетка раскладки Style 6 | Общий фон, фон слотов и масштаб 0,8–2,0 |
| ArmorHud, CooldownsHud, Hotkeys, Potions | `ArmorFeature`, `CooldownsFeature`, `HotKeysFeature`, `PotionsFeature` | Полоска и проценты брони. Раздельные масштабы карточек Pulse 0,8–2,0. Для Potions масштаб действует на колонки и отдельные эффекты. «Донат-зелья» вне объёма |
| ClientColor | `ThemeFeature` | «Астольфо» и «Радуга» как режимы общего акцента |
| ItemHighliter | `HotBarFeature` (`highlightitems`, цвета зелий и отдельных предметов, прозрачность, пульсация) и `render/hud/SlotHighlight` | Одна палитра для хотбара, второй руки, карточки Inventory всех раскладок и видимых слотов открытых контейнеров. Тон лежит под предметом, счётчик, прочность, задержка, наведение и предмет на курсоре выше. Зелья в контейнерах окрашиваются цветом категории, а не белым, как в `DrawContextMixin`. Предмет на курсоре не окрашивается. [ADR-0160](../ADR/0160-shared-slot-highlights.md) |
| Atmosphere | `TimeFeature` (время, снег, гроза, `smoothweather`) | Плавная смена времени и погоды по тикам, как у Pulse. [ADR-0100](../ADR/0100-pulse-in-existing-features.md) · [ADR-0168](../ADR/0168-style6-smooth-weather.md) |
| Эмоции BOBJ (`features/emote`, `EmoteHandler`) | `EmotesFeature` (`emotes`: клавиша B, выбор колеса, громкость, камера спереди) | Только свой персонаж и только локально: 14 эмоций каталога, свой ридер рига и клипов, колесо с длительностями и кривыми Pulse, остановка по условиям Pulse, звук двух эмоций. Нет серверного каталога, синхронизации и разбиения брони ног. [ADR-0183](../ADR/0183-local-emotes.md) |
| Граффити (`features/graffiti`, `GraffitiHandler`) | `GraffitiFeature` (`graffiti`: клавиша G) | Только локально: 21 граффити каталога с анимацией, панель выбора, предпросмотр, 16 штук на 90 с, до 64 блоков с глубиной. Нет зарядов и ограничения 30 с, выбор виртуальным курсором. [ADR-0184](../ADR/0184-local-graffiti.md) |
| Эмодзи в чате (Pulse 2.0, `features/emoji`, 414 картинок `textures/emoji`) | `EmojiFeature` (`emoji`: «Клавиша палитры» Ctrl+`.`, «Кнопка палитры», «Эмодзи-символы», «Подсказка при наборе») | Коды `:имя:` (138 имён и псевдонимы) и присланные символы эмодзи показываются картинками при отображении чата у себя (глифы шрифтов `emoji_12|14|19`), палитра по кнопке или Ctrl+`.` вставляет код `:имя:`, недавние — до 12, колесо прокручивает. Отправляемый текст не меняется. При наборе `:имя` над строкой ввода список подходящих имён (↑/↓, Tab/Enter, Esc; эталон подсказки не показывает, вид по образцу подсказок игры). Эталон, вероятно, вставляет сам символ. [ADR-0385](../ADR/0385-chat-emoji-name-hint.md) · [ADR-0329](../ADR/0329-chat-emoji-display.md) · [0330](../ADR/0330-chat-emoji-palette.md) |
| Animations | `SmoothInterfaceFeature`, `variant=STYLE6` | Таб, чат, новые строки и перспектива с длительностями и кривыми Pulse по кадру; хотбар общий. [ADR-0166](../ADR/0166-style6-tab-and-chat-motion.md) |
| CustomHand | `HandTweaksFeature` (`swingtype=STYLE6_*`, сила и длительность, [ADR-0167](../ADR/0167-style6-hand-swings.md)), `HandsShaderFeature` (`variant=STYLE6`: узор, обводка, след, [ADR-0178](../ADR/0178-style6-hand-shaders.md)) | Узоры Небула, Звёзды, Паутина, Плазма поверх квадов предмета, обводка по маске после `doEntityOutline`, след из 14 поз; шейдеры эталона, вывод совпадает побитно ([ADR-0180](../ADR/0180-style6-shader-sources.md)). Размер и смещения рук — общая поза редактора HUD. `HandShaderRenderer` эталона не вызывается и не перенесён |
| Use Progress, Keystrokes (Pulse 2.0) | `UseProgressFeature` (`useprogress`), `KeystrokesFeature` (`keystrokes`), элементы HUD во всех раскладках | Кольцо стиля 6 — шейдер `progress_ring` 2.0, вывод совпадает до 1,25·10⁻⁶; «Размытие фона» перенесено на карточки стиля 6 ([ADR-0382](../ADR/0382-style6-hud-background-blur.md)–[0384](../ADR/0384-style6-blur-check-and-cost.md)). [ADR-0196](../ADR/0196-use-progress-hud.md) · [ADR-0197](../ADR/0197-keystrokes-hud.md) · [сверка 2.0](../audit/2026-11-28-pulse2-ui.md) |
| Док стиля 6 по справке 2.0 | `render/menu/DockMenuScreen`, `DockRows.Bind`, `DockLogic`; шрифт `style6_gui_icons.ttf` | Печать открывает поиск, Tab дополняет, Enter идёт к лучшему совпадению; средний щелчок по строке настройки — сброс; окно клавиши: Delete/Backspace и корзина снимают клавишу, предупреждение об общей клавише; значки интерфейса 2.0 в доке. Раскладка значков по страницам — выбор Strange Visuals. [ADR-0198](../ADR/0198-dock-2-0-behaviour.md) · [ADR-0199](../ADR/0199-style6-gui-icons.md) |
| Armor HUD: прочность (2.0) | `ArmorView.Durability` `NUMBERS`/`HIDDEN`, `hud-style1/ArmorRenderer` | Режимы «Очки» (остаток единиц прочности, цвет по проценту) и «Скрыть» к «Полоска»/«Проценты»; настройка только раскладки стиля 6, как была. [ADR-0200](../ADR/0200-armor-durability-modes.md) |
| Флаги карточек HUD (2.0) | `TimeBarMode`, `PotionsView`/`CooldownsView`/`ArmorView`/`TargetHudView`/`HitCounterView`, настройки в `features-hud` | «Названия», «Полоска времени», «Вертикально», «Фон», «Предметы и броня», «Прогресс использования», «Масштаб» Hit Counter — общие для всех восьми раскладок. [ADR-0250](../ADR/0250-card-flags-2-0.md) |
| TNT Timer и Fall Damage как карточки HUD | `InfoCardView`, `TntTimerFeature` (`card`), `FallDamageFeature`, рисунки во всех раскладках | Время ТНТ в прямой видимости и урон от падения «если приземлиться сейчас» по расчёту игры. [ADR-0251](../ADR/0251-tnt-and-fall-cards.md) |
| Правка HUD (2.0) | `HudHost`, `HudEditing` | Сетка 8, Ctrl+Z / Ctrl+Y, ALT — свободно, средний щелчок — на место. [ADR-0253](../ADR/0253-hud-editing.md) |
| Мышь 2.0, блик, дорожка альфы, значки 2.0 | `KeysScreen` + `MouseSprites`, `Style6Effects` (`style6_checker`, `style6_shine`), `DockRows.Swatch`, `Style6Kit.face` | Спрайты мыши по раскладке 1.x, шахматка под альфой в выборе цвета, блик на превью тем, значки 2.0 в экране клавиш и стартовых экранах. [ADR-0254](../ADR/0254-mouse-2-0.md) · [ADR-0255](../ADR/0255-card-shine-and-alpha-track.md) · [ADR-0256](../ADR/0256-icons-2-0-keys-and-start.md) |
| WorldCustomizer | `FogFeature`, `SkyColorFeature` (`skyshader`, [ADR-0179](../ADR/0179-style6-sky-shader.md)), `ScreenFiltersFeature` | Туман, Vibrance ([ADR-0124](../ADR/0124-pulse-fog.md), ADR-0093) и шейдер неба: семь режимов `post/skybox.fsh` и восьмой «Хэллоуин» из 2.0 ([ADR-0201](../ADR/0201-style6-sky-halloween.md)), скорость 0–5, время по кадру с шагом не больше 0,1 с, свечение BlackHole. Мёртвый `core/skybox.fsh` эталона не перенесён |

## Перенесено частично

| Pulse | Есть в Strange Visuals | Чего нет |
| --- | --- | --- |
| BlockOverlay | `BlockHighlightFeature`, стиль 6 | Обычная и четыре шейдерные заливки. [ADR-0121](../ADR/0121-pulse-shader-fills.md) |
| CustomSounds | `HitSoundsFeature`: Bell, Bonk, Bubble, Pop, свой файл, только криты; с 2 декабря девять записей Pulse побайтно (Bell, UwU, Bonk, Bubble, Pop, Moan из четырёх, Hit 1–3; [ADR-0318](../ADR/0318-style6-hit-sounds.md)) | Звуки тотема, дезориентации, явной пыли, построек и «тише на расстоянии» — у эталона это подмена ванильных звуков файлом из папки игрока, своих файлов нет; у нас общая громкость ванильных звуков (ADR-0150) |
| JumpCircles | `jumpcircles.variant=STYLE6` | круг, частицы, блоковая и [шейдерная волна](../ADR/0125-pulse-jump-shockwave.md), «Иней» из 2.0 ([ADR-0203](../ADR/0203-style6-jump-frost.md)); «Лотос» 2.0 перенесён ([ADR-0243](../ADR/0243-style6-jump-lotus.md)) |
| KillEffect | `killeffect.variant=SPIRIT`: дух, молния, ударная волна, выбор целей и звёздный залп | [ADR-0123](../ADR/0123-pulse-kill-effect.md) |
| Particles и Trails | `HitParticlesFeature`, `TotemParticlesFeature`, `TrailsFeature` | Проверить оставшиеся отличия размеров и событий. Индивидуальные условия, масштабы начала/пика/конца, частицы по телу и ленты уже есть. Текстуры Хэллоуина 2.0 — во всех выборах текстуры частиц стиля 6 ([ADR-0202](../ADR/0202-style6-halloween-particles.md)); «Искра» и «Блик объектива» (`sparkle.png`, `particle_flare_001.png`) — там же и в «Виде залпа» «Звёздного залпа» ([ADR-0331](../ADR/0331-pulse-star-textures.md)) |
| Item Pickup Logger | `itempickup`, общий чат и HUD | Прямой подбор готов, фильтр донат-предметов остаётся отдельным вопросом. [ADR-0149](../ADR/0149-local-item-pickups.md) |
| Cooldowns | `ItemOverlayFeature` (задержки в хотбаре) | «Преобразовывать задержки», «Только в PvP», размер шрифта |
| Локальные метки | Страница «Метки» в Dock и общее хранилище GPS (`waypointlook`, `waypointscale`, `waypointfade`) | Готовы создание и правка имени, координат, цвета, видимости и значка, а также удаление. В мире есть карточка Pulse с девятью значками и словесным расстоянием во всех раскладках HUD. Видимость ограничена 20 блоками и прямой видимостью. Метка смерти готова (`waypointdeath`). Быстрая метка по клавише (`waypointkey`, место `TARGET` — блок под прицелом до 500 блоков, зелёная, значок «бег») и удаление последней точки (`waypointremovekey`) готовы; имя — наименьшее свободное число. Авто-метки событий не переносятся. [ADR-0151](../ADR/0151-dock-waypoints-and-hotbar.md) · [ADR-0163](../ADR/0163-waypoint-icons-and-world-looks.md) · [ADR-0182](../ADR/0182-waypoint-keys.md) |
| SoundController | `ModuleSoundsFeature` (звуки мира) и `HitSoundsFeature` (обычные и критические удары, взмах) | Привязки серверных эффектов к звукам выключения маяка и повышения уровня остаются открытыми. [ADR-0150](../ADR/0150-world-sound-controls.md) |
| Optimization | `OptimizationFeature` | динамический FPS, FPS в фоне, лимиты блок-сущностей, предметов, рамок, табличек и частиц Pulse |
| Predictions | `TrajectoriesFeature` | выбор снарядов, градиент, затухание, свечение, пульсация, след частиц |
| ShulkerPreview | `ShulkerPreviewFeature` | «Только с Shift», название, смещение, показ в мире |
| StreamerMode | `NameProtectFeature` | скрытие номера анархии и координат |

## Нет в Strange Visuals

| Pulse | Что это | База для переноса |
| --- | --- | --- |
| Остров Music | медиа | решение по SMTC **2026-12-05:** общий источник медиа (Windows SMTC через помощник) и общая карточка HUD «Музыка» во всех раскладках сделаны ([ADR-0461](../ADR/0461-media-smtc-helper-and-music-card.md)); собственный вид этого плеера эталона не перенесён (остаток, строится поверх `MediaPlayback`). |
| Фразы (`features/phrase`, 13 голосовых MP3 в `cache/phrase_bundle.json`) | колесо фраз, пузырь над головой, звук у других игроков | нужен декодер MP3 (играть без перекодирования нечем) и решение по сети; [аудит звуков](../audit/2026-12-02-pulse-sounds.md) |
| Магазин, подарок, баланс и менеджер аккаунтов стартовых экранов (`ui/menu`) | сами стартовые экраны перенесены в `menu-screens` ([ADR-0170](../ADR/0170-start-screens-module.md)–0173) | не переносятся: вне объёма |

## Вне объёма

SeeInvisible (раскрывает скрытое); остров EventStatus и «донат» зелья (серверные данные);
менеджер инвентаря (`invmanager/*`); автоматизация боя, движения, инвентаря и сервера: AucHelper,
AutoCommand, AutoDuel, AutoEat, AutoInvest, AutoLeave, AutoPotion, AutoReconnect, CommandSafe,
ElytraSwap, FCHelper, FTHelper, FastExp, FastSwap, FunTimeRegions, HWHelper, HWJoiner,
HealingHelper, ItemSwap, LockSlot, MaceHelper, PVPSafe, RWHelper, RWJoiner, ShiftTab, Sprint,
TapeMouse.

## Pulse 2.0 «Aethereal» (Minecraft 26.3)

Снимок `_pulse2_ref`: тела методов нативные и не видны; видны описания модулей, константы,
шейдеры, текстуры и звуки. Полная сверка — [аудит 2026-11-28](../audit/2026-11-28-pulse2-features.md).
Перенесено: небо «Хэллоуин» ([ADR-0201](../ADR/0201-style6-sky-halloween.md)), текстуры частиц
Хэллоуина ([ADR-0202](../ADR/0202-style6-halloween-particles.md)), прыжок «Иней»
([ADR-0203](../ADR/0203-style6-jump-frost.md)), пункт Render Tweaks «Эффекты зелий»
([ADR-0204](../ADR/0204-style6-render-tweaks-effect-icons.md)), звуки удара «Кости» и «Тыква»
([ADR-0205](../ADR/0205-hit-sounds-bones-pumpkin.md)), форма шляпы «Ведьмы»
([ADR-0206](../ADR/0206-style6-china-hat-witch.md)). Второй заход: Kill Effect «Сгорание», «Заморозка»
и «Сингулярность» ([ADR-0240](../ADR/0240-style6-kill-forms.md)), Armor Color с режимом по прочности
([ADR-0241](../ADR/0241-armor-color.md)), типы следа «Пунктирный», «Затухающий» и «Эхо»
([ADR-0242](../ADR/0242-style6-trail-types.md)), прыжок «Лотос»
([ADR-0243](../ADR/0243-style6-jump-lotus.md)), «Сканер» Target ESP
([ADR-0244](../ADR/0244-style6-target-scanner.md)), блеск Custom Enchant в Glint
([ADR-0263](../ADR/0263-style6-custom-enchant-glint.md)), Totem Effect «Феникс» и «Душа» в Totem Particles
([ADR-0264](../ADR/0264-style6-totem-effect.md); «Феникс» и «Душа» сняты в игре), «Оковы» и «Сбой»
([ADR-0265](../ADR/0265-style6-totem-shackles-glitch.md)), «Джокер» ([ADR-0266](../ADR/0266-style6-totem-joker.md)); у каждого эффекта
свой цвет по умолчанию (у «Души» бледно-голубой). Игровая проверка 2026-12-02
([кадры](../evidence/2026-12-02/pulse2-rest-2/), [ещё кадры](../evidence/2026-12-02/pulse2-rest-3/)): «Сингулярность», «Пунктирный», «Сканер», блеск, правка HUD,
менеджер клавиш, блик и дорожка альфы; новым запуском — «Оковы», «Сбой», «Джокер», «Душа», средняя кнопка в правке HUD и другие
пункты из отчёта `pulse2-rest-3` (см. README кадров).
Звуки эталона подключены 2 декабря: сцены «Тюремное царство» и «Шахед» играют `prison_open|close.ogg` и `shahed_left|right.ogg` побайтно, с настройками «Звуки», «Громкость», «Звуки сцен»
([ADR-0315](../ADR/0315-kill-effect-sounds-setting.md), [ADR-0316](../ADR/0316-kill-scenes-reference-sounds.md)); звуки погоды (`weather/*`) — в предустановке погоды `time` и небе «Хэллоуин» ([ADR-0317](../ADR/0317-weather-and-halloween-sounds.md));
не подключён `kill/sever` (нет эффекта); `blizzard`, `blizzard_inside` и `autumn` играют из шейдерной погоды ([ADR-0409](../ADR/0409-blizzard-autumn-sounds-arbiter.md)); полная сверка ассетов — [аудит](../audit/2026-12-02-pulse-sounds.md).
Kill Effect «Тюремное царство» и «Шахед» сделаны ([ADR-0270](../ADR/0270-style6-kill-prison.md),
[ADR-0271](../ADR/0271-style6-kill-shahed.md), [ADR-0272](../ADR/0272-style6-kill-scenes-common.md)): режимы `PRISON` и `SHAHED`
настройки `spiriteffect` варианта «Pulse»; шейдеры эталона как есть (сверка по пикселям, `allow` и `THIRD_PARTY_NOTICES`), геометрия и
сценарии свои; сцена — только на месте смерти цели, ≤ 20 блоков, в прямой видимости. Взрыв дрона 2 декабря сделан объёмом: шейдеры эталона
`kill_shahed_fire` и `kill_shahed_up` на позднем проходе кадра ([ADR-0374](../ADR/0374-style6-shahed-volume-shaders.md)–[0377](../ADR/0377-style6-shahed-volume-in-game.md); сверка с эталоном при обращённой глубине, сценарий своё, частицы взрыва убраны и остались запасным путём, цена и разрешение объёма измерены); звуки эталона подключены (ADR-0316), ванильные остаются выбором «Звуки игры».
Шейдерная Weather сделана ([ADR-0369](../ADR/0369-shader-weather.md)–[0373](../ADR/0373-shader-weather-cost-and-check.md)): вариант погоды функции «Время» (`shaderweather`, режимы дождь/гроза/снег и метель; снимает запрет [ADR-0269](../ADR/0269-style6-shader-weather-decision.md)); шесть шейдеров эталона как есть и побитно равны ему на синтетической сцене, Java своя; объём по умолчанию в половину разрешения; дальше слои weather-2: следы на снегу ([ADR-0407](../ADR/0407-shader-weather-footprints.md)), режимы «Хэллоуин» и «Осень» с огоньками, углями, листьями и осенними тучами ([ADR-0408](../ADR/0408-shader-weather-halloween-autumn.md)), звуки `blizzard`, `blizzard_inside` и `autumn` через `LoopArbiter` ([ADR-0409](../ADR/0409-blizzard-autumn-sounds-arbiter.md)), кадры из игры ([ADR-0410](../ADR/0410-weather-2-game-check.md)); уровень `AutumnLite` сделан настройкой «Уровень осеннего тона» ([ADR-0449](../ADR/0449-autumn-lite-tone.md)); не сделано: звук не слушался (нет устройства вывода).
Остаётся открытым из нового или изменённого в 2.0: (размытие фона карточек HUD стиля 6 сделано, [ADR-0382](../ADR/0382-style6-hud-background-blur.md); остаток — кадр Target HUD, «Размытие в меню» и «Уровень ПК» не переносились); по игровой проверке 2 декабря — цвет частиц «Сгорания» (сине-фиолетовый вместо оранжевого) и кадр «Заморозки» ([qa-2](../audit/2026-12-02-qa-2.md)). Hand Animations сделаны режимом «Клипы рук» Hand Tweaks ([ADR-0307](../ADR/0307-hand-clips-view-model.md)–[0310](../ADR/0310-hand-clips-in-game.md); решение «не делать» [ADR-0268](../ADR/0268-style6-hand-animations-not-done.md) снято; добавлены hand_in, движение, копьё, трезубец, удочка, рог, ножницы, броски, осмотр, dual_handed, смена набора на лету — [ADR-0325](../ADR/0325-hand-clips-equip-and-moves.md)–[0328](../ADR/0328-hand-clips-in-game-2.md); поправки по предметам, поза пустой руки, метки `keep_arm_tuning`/`hide_item`, звуки, карты, клавиши осмотра меча — [ADR-0386](../ADR/0386-hand-clips-item-and-arm-poses.md)–[0389](../ADR/0389-hand-clips-sounds-and-game-check.md); остаток: анимации сетки предметов, предмет-призрак (стрела), клипы питомцев модов, лазание/плавание/лодка/лошадь без кадра).
HUD-функции 2.0 (Keystrokes, Use Progress, Fall Damage) — за оформлением HUD.
