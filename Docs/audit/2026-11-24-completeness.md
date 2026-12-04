# Полнота переноса референсов — 2026-11-24

Поручение координатора (агент «completeness»): проверить по коду, что из каждого исходника-референса
реально перенесено в Strange Visuals, и привести карточки в порядок.

**Состояние, на котором проводилась сверка:** ветка `main` на коммите `7b089577`
(«Rain HUD: armor, coordinates and notifications (ADR-0084)»), снимок референсов `bac5fd7b`
(`codex/references-next`). Параллельно агенты `port-rain`, `port-pulse-mio`, `port-strange-linken`
переносят функции Rain, Pulse, Mio, Strange и Linken, агент `rename` переименовывает стили.
Их ветки в этой сверке **не учтены**: всё, что они перенесут, после слияния нужно вычеркнуть
из остатка ниже (строки со статусом «частично» и «нет»).

## Метод

1. **Перечень источника** — по коду, не по документам: реестры модулей (`ModuleRepository` SOUP,
   `module/api/Manager` Strange 1.6.0, `clickgui/ModuleRegistry` Strange 2.0, классы `module/*Module`
   DENTO, `managers/system/ModuleManager` Linken, `features/modules/ModuleRegistry` Pulse,
   `module/ModuleCatalog` Rain, классы `*Module` Mio с категорией `MioEnum1311`), элементы HUD,
   экраны и стили интерфейса.
2. **Соответствие в Strange Visuals** — по коду `modules/**`: класс функции, её настройки (`settings()…`),
   варианты (`enum Variant`) и режимы (`enum` под настройкой), раскладки GUI и HUD
   (`modules/gui-*`, `modules/hud-*`). Для SOUP идентификаторы настроек совпадают с ключами
   локализации SOUP, поэтому они сверены скриптом поштучно (все настройки и все значения выборов
   всех 49 модулей). Для остальных источников настройки и режимы сверены выборочно вручную по
   каждой строке; в столбце «Чего нет» перечислено найденное.
3. **Статусы.** «полностью» — у функции Strange Visuals есть все настройки и режимы источника (сознательно
   не перенесённые мёртвые настройки эталона отмечены); «частично» — часть поведения источника
   реализована, недостающее перечислено; «нет» — поведения этого источника в Strange Visuals нет (в столбце
   «База» указана общая функция, куда его следует добавить по правилу «не дублировать»);
   «вне объёма» — чит, автоматизация, раскрытие скрытого, служебное или решение владельца.
4. «Полностью» означает наличие кода. Игровая и попиксельная сверка — отдельные записи в карточках
   и `Docs/evidence/`; здесь она не утверждается.

Сокращения путей: `FC/` = `modules/features-client/src/main/java/dev/kuruma/features/client/`,
`FH/` = `modules/features-hud/src/main/java/dev/kuruma/features/hud/`,
`FV/` = `modules/features-visuals/src/main/java/dev/kuruma/features/visuals/`,
`FW/` = `modules/features-world/src/main/java/dev/kuruma/features/world/`,
`CORE/` = `modules/core/src/main/java/dev/kuruma/core/`. Класс функции —
`<Имя>Feature.java` (например, `FV/TrailsFeature`).

## Сводка

Строка «элемент» — один зарегистрированный модуль источника или один элемент интерфейса
(стиль GUI, стиль HUD, экран, набор ассетов), не учтённый в модулях.

| Источник | Всего | Полностью | Частично | Нет | Вне объёма |
|---|---:|---:|---:|---:|---:|
| SOUP 3.0.0-beta | 52 | 48 | 2 | 0 | 2 |
| Strange Legacy 1.6.0 (+ Legacy GUI 1.21.8) | 70 | 49 | 2 | 2 | 17 |
| Strange 2.0 (Beta, Classic) | 23 | 8 | 8 | 5 | 2 |
| System DLC by DENTO | 95 | 43 | 0 | 0 | 52 |
| Linken 2.0 | 91 | 20 | 26 | 9 | 36 |
| Pulse Visuals 1.21.11 (+ набор Halloween) | 98 | 24 | 29 | 15 | 30 |
| Rain Visuals | 82 | 24 | 27 | 15 | 16 |
| Mio (декомпиляция) | 201 | 0 | 0 | 59 | 142 |

### Вывод

- **Перенесены полностью (в допустимом объёме): System DLC by DENTO** — все визуальные модули,
  GUI и HUD; остаток — только чит-функции и решение владельца по списку стаффа.
- **Практически полностью: SOUP** — открыты только решения владельца (Discord, роль и аватар,
  статистика активности) и техническое ограничение прозрачности всплывающего тотема.
- **Практически полностью: Strange Legacy** — открыты стиль меню «Новый» из 1.6.0 (не был замечен
  прежними сверками), стартовое меню и музыкальная панель (решение по SMTC).
- **Нужна работа:** Strange 2.0 (косметика, Shaders, Target ESP, Hit/Kill Effect, Better Hands,
  Ambience, Custom Screens), Linken (26 частичных, 9 отсутствующих), Pulse и Rain (перенесены GUI,
  HUD и несколько функций; режимы и виды почти всех визуальных модулей ещё не перенесены),
  Mio (не перенесено ничего: нет ни стиля GUI/HUD, ни одного режима).
- **Новые исходники не нужны** для объёма, который сейчас не перенесён: в текущих снимках есть
  код, настройки и ассеты всех открытых строк. Единственный исходник, которого действительно
  не хватает, — **читаемые исходники Mio**: снимок восстановлен декомпиляцией, имена и строки
  настроек обфусцированы (`recoveredText$N`), поэтому настройки и режимы Mio сверить по коду
  нельзя — только по поведению в игре (а Mio по правилам не запускается). Для визуального паритета
  Pulse, Rain и Mio не хватает кадров эталонов (не исходников).

### Топ недостающего по приоритету

Приоритет: сначала то, что затрагивает уже поставляемые стили и общие функции многих источников,
затем новые функции, затем то, что ждёт решения владельца.

1. **Mio: стиль GUI и HUD** (раскладки `UI`/`HUD`, `Watermark`, `ModuleList`, `Notifications`) —
   единственный стиль из списка владельца без ни одной строки кода.
2. **Режимы Target ESP** — нет ни одного вида Strange 2.0 (Orbit, Cubes, Sweep), Linken (Original,
   Ghosts, Circles, Crystals), Pulse (6 режимов), Rain (5 стилей). База — `FV/TargetRenderFeature`.
3. **Kill Effect и Hit Effect** — Strange 2.0 Soul/Portal/Tornado, Impact/Shock/Bubble; Linken
   Storm/Spiral/Burst/Ascension; Pulse «Дух»; Rain Souls и HitWaves. База — `FV/KillEffectFeature`,
   `FV/HitParticlesFeature`, `FV/HitBubblesFeature`.
4. **Косметика** — Strange 2.0 Crown/Back/Aura, Linken (сферы, нимб, питомец и др.), Pulse
   (нимб, набор Halloween: крылья, питомцы, шапки, рюкзаки). База — `CORE/client/CosmeticsRegistry`
   и меню паузы (ADR-0065).
5. **Процедурное небо и цветокоррекция** — Strange 2.0 Shaders и Ambience (Look, Bloom), Rain
   CustomSky, Pulse WorldCustomizer (шейдер неба, цветокоррекция). База — `FW/SkyColorFeature`,
   `FV/ScreenFiltersFeature`.
6. **Масштаб элементов HUD** — у Pulse настройка «Масштаб» есть у Cooldowns, Hotkeys, Inventory,
   Potions; в Strange Visuals масштаба отдельного элемента нет (есть только у `consumable` и `targethud`).
   Общая настройка в `core/hud` закроет сразу несколько строк.
7. **Новые элементы HUD**: Pulse HitCounter, LowHp, TotemBar; Linken DynamicIsland и KillStreak;
   Mio Graph/Metrics/LagOMeter/Direction/PlayerModel.
8. **Стили меню и экраны**: Strange 1.6.0 «Новый» стиль меню, стартовые экраны (Strange Legacy,
   Strange 2.0 Custom Screens, Linken, Pulse, Rain) — B-START.
9. **Медиа** (Strange музыкальная панель, Strange 2.0 Media Player и 3D-текст, Pulse Music,
   Rain MediaPlayerInfo, Mio Music) — ждёт решения владельца по SMTC.
10. **Решения владельца**: HitRange (Linken, Pulse), Drochka (Linken), AllSkins (Linken),
    Discord (SOUP Balancer, Linken DiscordRPC, Mio Discord), прозрачность тотема SOUP.

## SOUP 3.0.0-beta

Реестр `padej/soup/api/feature/module/ModuleRepository` — 49 модулей. Скриптом сверены все
настройки и все значения выборов: у 47 модулей совпадают все ключи (`HitParticles.healcolor` и
`damagecolor` относятся к режиму `Text`, которого нет в списке выбора SOUP, то есть он недоступен
и в эталоне).

| Элементы | Кол-во | Strange Visuals | Статус | Чего нет / причина |
|---|---:|---|---|---|
| AmbientParticles, Armor, AspectRatio, BlockHighLight, BossBars, Bright, ChinaHat, Consumable, CoolDowns, CrossHair, EndCrystal, FakePlayer, Fog, FriendsTargetRender, Gps, HandTweaks, HandsShader, HitBubbles, HitParticles, HitSounds, Hitboxes, HotBar, HotKeys, Icons, Inventory, ItemOverlay, JumpCircles, KeyBind, KillEffect, Language, Light, ModulesList, NameProtect, NoFire, Notifications, PlayerInfo, Potions, ScoreBoard, TabList, TargetHud, TargetRender, Theme, Time, TotemParticles, Trails, Trinket, Watermark | 47 | одноимённые `*Feature` в `FC/`, `FH/`, `FV/`, `FW/` (id = имя SOUP в нижнем регистре; `FC/NoRenderFeature` = `nofire`) | полностью | TabList: подсветку друзей ещё проверить на сервере с двумя игроками (B-HUD-TAB) |
| TotemPop | 1 | `FH/TotemPopFeature` | частично | нет прозрачности всплывающего тотема (`alpha`): в 1.21.11 предмет рисуется без прозрачности (B-HUD-TOTEM) |
| Balancer | 1 | — | вне объёма | влияет только на значок Discord RPC; решение владельца (B-DISCORD) |
| GUI: меню (`implement/menu/MenuScreen`) | 1 | `modules/gui-soup` | частично | нет значка игрока (аватар Discord, роль) и календаря активности (B-16b, B-HUD-1, B-DISCORD) |
| HUD: раскладка SOUP (14 элементов `draggables`) | 1 | `modules/hud-soup`, раскладка `soup` | полностью | — |
| `FriendsScreen` | 1 | — | вне объёма | в эталоне нигде не открывается; друзья — на домашней странице и в `/friend` |

## Strange Legacy 1.6.0 и Strange Legacy GUI

Реестр `ru/strange/client/module/api/Manager` (1.6.0) — 60 модулей; Legacy GUI 1.21.8
(`strangemap`) — подмножество из 26 модулей. Настройки сверены по каждому модулю.

| Элементы | Кол-во | Strange Visuals | Статус | Чего нет / причина |
|---|---:|---|---|---|
| TimeSet, AspectRation, NoRender, FullBright, CustomFog, ScreenFilters, ColorReducer, ContrastBooster, ItemPhysics, ModuleSounds, NameProtect, SmoothCamera | 12 | `FW/TimeFeature`, `FC/AspectRatioFeature`, `FC/NoRenderFeature`, `FW/BrightFeature`, `FW/FogFeature`, `FV/ScreenFiltersFeature`, `FW/ItemPhysicsFeature`, `FC/ModuleSoundsFeature`, `FC/NameProtectFeature`, `FC/SmoothCameraFeature` | полностью | «Скрывать в Tab» NameProtect в эталоне ничего не делает |
| Optimization | 1 | `FC/OptimizationFeature` | полностью | «Target FX» в эталоне ничего не меняет (ADR-0024) |
| AutoRun, MiddleClick, ItemScroller, FreeLook, AutoRespawn, ChatHelper, FakePlayer, HitSound, ShulkerPreview | 9 | `FC/AutoRunFeature`, `FC/AddFriendFeature`, `FC/ItemScrollerFeature`, `FC/FreeLookFeature`, `FC/AutoRespawnFeature`, `FC/ChatHelperFeature`, `FC/FakePlayerFeature`, `FC/HitSoundsFeature`, `FV/ShulkerPreviewFeature` | полностью | — |
| PlayerParticles, Hat, Box, Trails, TargetESP, HitBubble, KillEffect, JumpCircle, ShaderHand, TotemPopCounter | 10 | варианты `STRANGE` в `FV/HitParticlesFeature`, `FV/ChinaHatFeature`, `FV/HitboxesFeature`, `FV/TrailsFeature`, `FV/TargetRenderFeature`, `FV/HitBubblesFeature`, `FV/KillEffectFeature`, `FV/JumpCirclesFeature`, `FV/HandsShaderFeature`; `FH/TotemPopFeature` | полностью | «На экране» TotemPopCounter в эталоне не читается |
| WorldParticles, Svetych, FireFly, BlockOutline, DashCubes, GPS, Ghost, JumpHit | 8 | `FV/AmbientParticlesFeature` (`STRANGE`), `FV/FlyingCubesFeature`, `FV/BlockHighlightFeature` (`STRANGE`), `FV/DashCubesFeature`, `FW/GpsFeature` (`STRANGE`), `FV/GhostFeature`, `FV/JumpHitFeature` | полностью | — |
| CustomCrosshair, SwingAnimation, BetterMinecraft, CursorParticles, SaturationHud | 5 | `FH/CrossHairFeature`, `FC/HandTweaksFeature`, `FC/SmoothInterfaceFeature`, `FV/CursorParticlesFeature`, `FH/SaturationFeature` | полностью | «Сглаживание камеры» и «Плавные экраны» BetterMinecraft в эталоне не работают (`isSmoothScreens()` возвращает `false`) |
| WaterMark | 1 | `FH/WatermarkFeature`, `modules/hud-strange-legacy` | частично | нет музыкальной панели (SMTC, клавиши F7–F9) — решение владельца |
| ClickGui | 1 | `modules/gui-strange-legacy`, `FC/ThemeFeature` | частично | нет стиля меню «Новый» (`ui/clickgui/newstyle`, панели категорий 125×240 с поиском); нет кнопки папки плащей. Настройка «Стиль HUD» в эталоне не читается |
| AucHelper, TapeMouse, FTHelper, AutoSwap, ShiftTap, PvPHelper, SpJoiner, FastExp, AutoEat, FakeHitboxes, SkeletonESP | 11 | — | вне объёма | автоматизация, боевые подсказки, серверные помощники — решение владельца |
| BlockRemover, SkyFog | 2 | — | вне объёма | в эталоне только настройки, никто их не читает (ADR-0024) |
| GUI: Legacy GUI (`strangemap`) | 1 | `modules/gui-strange-legacy` (ADR-0022) | полностью | — |
| GUI: стиль «Новый» 1.6.0 | 1 | — | нет | см. ClickGui выше; новый стиль меню, база — новая раскладка GUI |
| HUD: элементы 1.6.0 (`interfaces/hud/*`) | 1 | `modules/hud-strange-legacy`, раскладка `strange_legacy` (ADR-0023) | полностью | музыкальная панель учтена в WaterMark |
| Экраны: `ConfigManagerScreen`, `ItemShaderProfilesScreen` | 2 | профили конфига ядра; `itemthemes` в `FV/HandsShaderFeature` | полностью | — |
| Экраны: `StarterMenu` (главное меню, загрузка, плащи, игры, девлоги, фоны) | 1 | — | нет | B-START |
| Экраны: менеджер аккаунтов (`AltManagerScreen`) | 1 | — | вне объёма | аккаунты |
| `Nimb`, `PetModule`, `CapeModule` | 3 | — | вне объёма | в эталоне не зарегистрированы в `Manager` и нигде не вызываются |

## Strange 2.0 (Beta и Classic)

`clickgui/ModuleRegistry` — 15 объектов `ModuleInfo` (14 в `MODULES` и не попавший в список
`Custom Screens`), элементы `hud/HudManager`, экраны `ui/*`.

| Элементы | Кол-во | Strange Visuals | Статус | Чего нет / причина |
|---|---:|---|---|---|
| Name Tags | 1 | `FV/NameTagsFeature` (`size`, `showhands`) | полностью | — |
| Filters | 1 | `FV/ScreenFiltersFeature` | полностью | насыщенность Strange Visuals 0–2,2 (1,0), эталона Strange 0–2,5 (1,2) — сознательно не менялась ради старых конфигов |
| Config | 1 | профили конфига ядра | полностью | — |
| ClickGUI | 1 | `modules/gui-strange-legacy`, `modules/gui-strange-beta`, `FC/ThemeFeature` (`betamenuclose`) | частично | нет «Corner Rounding», «Accent Colour» и переключателей окраски Watermark/Hotbar/Potions/Keybinds |
| Better Animations | 1 | `FC/SmoothInterfaceFeature` (чат, таб, инвентарь, камера) | частично | нет пружины открытия и закрытия контейнера и свечения слота |
| Better Hands | 1 | общий редактор позы рук; `FV/HandsShaderFeature` | частично | нет контуров Line/Glow/Aura/Energy и следов Soft/Long/Smoke с силами |
| Hit Effect | 1 | `FV/HitParticlesFeature` (`STRANGE_SLASH`) | частично | нет Impact, Shock и экранного Bubble |
| Kill Effect | 1 | `FV/KillEffectFeature` (`SHATTER`) | частично | нет Soul, Portal, Tornado |
| Fake Player | 1 | `FC/FakePlayerFeature` | частично | нет режима урона Killable/Invincible, здоровья 10–200, повторного появления, подписи |
| Ambience | 1 | `FW/TimeFeature`, `FW/FogFeature`, `FV/ScreenFiltersFeature` | частично | нет пресетов Look (Natural, Cinematic, Cold Night, Golden Hour, Dream) и Bloom; пресеты времени 2.0 не сверены по тикам |
| Custom Screens | 1 | элементы HUD `hotbar`, `potions` | частично | нет своих экранов загрузки, списка серверов, настроек, паузы, главного меню (B-START) |
| Media Player | 1 | — | нет | обложка, панель, 3D-текст песен — решение по медиа |
| Cosmetics | 1 | меню паузы (ADR-0065) | нет | нет Crown (Halo, Orbit, Spires), Back (Kagune, Seraph, Tendrils), Aura (Shards, Embers, Runes) |
| Target ESP | 1 | база `FV/TargetRenderFeature` | нет | нет стилей Orbit, Cubes, Sweep, «React To Hits», «Hold» |
| Shaders | 1 | база `FW/SkyColorFeature` | нет | нет 11 процедурных небес (Veil…Corona), скорости, звёзд, дождя Fast/Quality |
| GUI: Classic | 1 | по уточнению владельца есть в Strange Visuals | полностью | — |
| GUI: Beta (`ClickGuiScreen` 496×271) | 1 | `modules/gui-strange-beta` (ADR-0069) | полностью | недостающие настройки ClickGUI — строкой выше |
| HUD: новый (`HudSurface`) | 1 | `modules/hud-strange-legacy`, раскладка `strange_2` (ADR-0075) | полностью | медиа и 3D-текст — в Media Player |
| HUD: Classic | 1 | раскладка `strange_classic` (ADR-0075) | полностью | — |
| Редактор HUD и рук (`ui/editor`, `hands/HandEditor`) | 1 | общий редактор HUD ядра | полностью | — |
| Главное меню (`MainMenuScreen`) | 1 | — | нет | B-START |
| `AltManagerScreen`, макросы (`macro/*`) | 2 | — | вне объёма | аккаунты; автоматизация команд |

## System DLC by DENTO

92 класса `module/*Module` (без базовых `Module`, `ModuleBase`, `ParticleModule` и служебных
обфусцированных классов), GUI `gui/`, HUD `hud/`. Сверка — `Docs/FEATURE_POOL/system.md`
(ADR-0027…0068); по коду подтверждено наличие каждой функции и варианта `SYSTEM`.

| Элементы | Кол-во | Strange Visuals | Статус | Чего нет / причина |
|---|---:|---|---|---|
| AspectRatio, BlockOutline, ChatTweaks, CustomFog, CustomTime, FakePlayer, FullBright, HandTweaks, HitParticles, HitboxTweaks, Hud, JumpParticles, MCF, NoOverlay, Particles, Protest, Sounds, SwingAnimation, TabTweaks, TargetESP, Trails, ViewModel, AutoRespawn, CleanHud, ClickGui, CustomTheme, Cape, Parrot | 28 | варианты `SYSTEM` и группы System в `FC/AspectRatioFeature`, `FV/BlockHighlightFeature`, `FC/ChatHelperFeature`, `FW/FogFeature`, `FW/TimeFeature`, `FC/FakePlayerFeature`, `FW/BrightFeature`, `FC/HandTweaksFeature`, `FV/HandsShaderFeature`, `FV/HitParticlesFeature`, `FV/HitboxesFeature`, `FV/JumpCirclesFeature`, `FC/AddFriendFeature`, `FC/NoRenderFeature`, `FV/AmbientParticlesFeature`, `FC/NameProtectFeature`, `FC/ModuleSoundsFeature`, `FH/TabListFeature`, `FV/TargetRenderFeature`, `FV/TrailsFeature`, `FC/AutoRespawnFeature`, `FC/ThemeFeature`, `FV/KurumaCapeFeature`, `FV/ShoulderParrotFeature` | полностью | урезано по правилам: глубина, прямая видимость, 20 блоков; плащ — с текстурой Strange Visuals |
| Zoom, WorldTint, PlayerScaler, PearlParticles, ItemRadius, Waypoints, CamTweaks, NameTags, PlayerOutlines, PlayerESP, ItemESP, Trajectories, Translator | 13 | `FC/ZoomFeature`, `FV/WorldTintFeature`, `FV/PlayerScalerFeature`, `FV/PearlTrail`, `FV/ItemRadiusFeature`, `FW/GpsFeature`, `FC/CameraTweaksFeature`, `FV/NameTagsFeature`, `FV/PlayerOutlinesFeature`, `FV/PlayerMarkers`, `FV/DroppedItemsFeature`, `FV/TrajectoriesFeature`, `CORE/client/ChatTranslator` | полностью | то же урезание |
| ItemScroller, Sprint | 2 | — | вне объёма | быстрое перемещение предметов; управление спринтом |
| Бой (14), движение и пакеты (17), игрок (12), сквозь стены (5), Panic | 49 | — | вне объёма | чит-функции, перечень — `FEATURE_POOL/system.md` |
| GUI System | 1 | `modules/gui-system` (ADR-0027, ADR-0051) | полностью | — |
| HUD System | 1 | `modules/hud-system` (ADR-0028) | полностью | — |
| `StaffListHudComponent` | 1 | — | вне объёма | решение владельца (2026-11-20) |

## Linken 2.0

`managers/system/ModuleManager.addModules` — 89 модулей. Настройки каждого визуального модуля
сверены с кодом Strange Visuals; подробности по перенесённым — `FEATURE_POOL/linken.md`.

| Элементы | Кол-во | Strange Visuals | Статус | Чего нет / причина |
|---|---:|---|---|---|
| AspectRatio, Zoom, SwingAnimation, SkyChanger, TimeChanger | 5 | режимы Linken в `FC/AspectRatioFeature`, `FC/ZoomFeature`, `FC/HandTweaksFeature`, `FW/SkyColorFeature`, `FW/TimeFeature` (пресеты и группа `glyphs`) | полностью | — |
| BlockOverlay, HitColor, FortniteDamage, MotionBlur, NoRender | 5 | `FV/BlockHighlightFeature` (`LINKEN`), `FV/HitColorFeature`, `FV/DamageNumbersFeature`, `FV/ScreenFiltersFeature` (`motionblur`), `FC/NoRenderFeature` | полностью | у FortniteDamage один стиль `FORTNITE`; боссбар NoRender — в варианте System |
| LowArmorNotify, PotionTracker, UseTracker, ChatHelper, DeathCoords | 5 | `FC/LowArmorNotifyFeature` (порог, интервал, один раз, пять слотов), `FC/PotionTrackerFeature`, `FC/UseTrackerFeature`, `FC/ChatHelperFeature` (`showtime`), `FC/AutoRespawnFeature` (`deathcoords`) | полностью | — |
| SelfNametags, ShulkerTooltip, ItemHelper, CameraSettings, Fullbright | 5 | `FV/NameTagsFeature` (`showself`), `FV/ShulkerPreviewFeature` (`previewmode`), `modules/render/.../hud/HotbarHighlight`, `FC/CameraTweaksFeature` (`smoothtransition`), `FW/BrightFeature` | полностью | Fullbright Linken очищает световую карту; Strange Visuals даёт ту же светлую сцену ночным зрением/гаммой — кадр не сравнивался |
| ViewModel | 1 | `FC/HandTweaksFeature` (`linkenmainmodel`, `linkenoffmodel`, Punchy) | частично | нет полного рига Punchy с клипами использования и смены экипировки, `PunchyConfigScreen` |
| HandSwap | 1 | `FC/HandTweaksFeature` (`swaphandkey`) | частично | нет уведомления о смене руки |
| Freelook | 1 | `FC/FreeLookFeature` | частично | нет выбора «удержание / переключение» |
| FogBlur | 1 | `FV/FogBlurFeature` (все 8 настроек) | частично | нет точки подключения при Improved Transparency, для облаков, осадков и поздних частиц (ADR-0077) |
| Optimization | 1 | `FC/OptimizationFeature` | частично | нет уровней Low/Medium/Ultra, отсечения сущностей и предела дальности Linken |
| ItemPhysics | 1 | `FW/ItemPhysicsFeature` (`itemscale`) | частично | нет скорости вращения |
| ItemRadius | 1 | `FV/ItemRadiusFeature` | частично | нет набора предметов Linken (глаз эндера, сахар, незеритовый лом, драконья ловушка, сушёная ламинария, снежок, взрывное зелье с радиусом) с отдельными цветами и цвета близости |
| Trajectories | 1 | `FV/TrajectoriesFeature` | частично | нет круга взрыва |
| WayPoints | 1 | `FW/GpsFeature` (точки) | частично | нет быстрой клавиши и авто-метки места смерти; авто-метки ивентов FunTime — вне объёма |
| ChinaHat | 1 | `FV/ChinaHatFeature` | частично | нет стилей Layered и Halo, радуги (показ на друзьях есть) |
| Crosshair | 1 | `FH/CrossHairFeature` (Cross/Circle/Dot, размер, отступ, толщина, динамика, цвет цели) | частично | нет «target range» и «hide vanilla» Linken, вид не сверен |
| CustomHitBox | 1 | `FV/HitboxesFeature` | частично | нет заливки с прозрачностью, бокса своего игрока и боксов предметов |
| CustomVitals | 1 | `FH/HotBarFeature` (`statusbarsmode` DEFAULT/BARS) | частично | нет стилей Stack и Segments, числа сегментов, ряда брони |
| HitSound | 1 | `FC/HitSoundsFeature` (`BELL`, только криты) | частично | нет звуков CRIME, NYA, UWU |
| KillEffect | 1 | `FV/KillEffectFeature` (молния, ударная волна) | частично | нет Storm, Spiral, Burst, Ascension |
| JumpCircles | 1 | `FV/JumpCirclesFeature` (размер, время жизни) | частично | нет вида Linken |
| Particles | 1 | `FV/AmbientParticlesFeature` (виды Bloom, Star, Snow, Firefly, Dollar, Cube) | частично | нет свечения с размером и скорости вращения Linken |
| DamageParticles | 1 | `FV/HitParticlesFeature` (вариант Strange: атака, бросок, тип, размер) | частично | нет вида и цвета Linken и `LegacyImpactParticlesFeature` |
| Trails | 1 | `FV/TrailsFeature` (длина, от первого лица) | частично | нет вида Linken |
| Hands | 1 | `FV/HandsShaderFeature` (сплошной и градиентный цвет) | частично | нет режимов Linken, синхронизации с темой, силы размытия |
| FakePlayer | 1 | `FC/FakePlayerFeature` (копия экипировки, тотем) | частично | нет имени, длительности, клавиши переноса |
| StreamerMode | 1 | `FC/NameProtectFeature` | частично | нет скрытия анархии, доната, монет, ников друзей по маске |
| TotemCounter, TotemTracker | 2 | `FH/ConsumableFeature`, `FH/TotemPopFeature` | частично | нет оформления и таймера Linken |
| UI | 1 | `modules/gui-linken` (`linken`, `linken_panel`), стили и формы HUD (ADR-0076, 0079, 0080) | частично | не сверены Boost FPS и пользовательские радиус, фон, прозрачность, масштаб |
| Elements | 1 | раскладка HUD `linken` в `modules/hud-soup` | частично | нет DynamicIsland |
| TargetEsp | 1 | база `FV/TargetRenderFeature` | нет | нет режимов Original, Ghosts, Circles, Crystals |
| CosmeticsModule | 1 | база — меню паузы | нет | нет сфер, нимба, питомца, «Наруто», скинов и др. (`cosmetic/CosmeticEffects`, 44 настройки) |
| KillStreak, Sounds | 2 | — | нет | серия убийств с плашкой и голосом; звуки боевых событий и низкого здоровья |
| ScoreboardHealth | 1 | база `FH/TargetHudFeature` | нет | чтение публичного счёта под именем цели |
| AllSkins, Drochka, HitRange | 3 | — | нет | ждут решения владельца (замена скинов; поза модели; кольцо дальности удара — боевая подсказка) |
| Ввод, команды, автоматизация, серверные помощники, служебное, подмена данных | 35 | — | вне объёма | перечень — `FEATURE_POOL/linken.md`, раздел «За пределами визуального переноса» |
| Экраны: главное меню, пауза, загрузка, список серверов, отключение, хаб настроек, паки | 1 | — | нет | B-START |
| Экран: `AccountSwitcherScreen` | 1 | — | вне объёма | аккаунты |

## Pulse Visuals 1.21.11 и набор Halloween

`pulse/features/modules/ModuleRegistry` — 87 модулей. Вариантов Pulse в функциях Strange Visuals нет:
перенесены раскладки GUI и HUD (ADR-0081, ADR-0082), `arrownametag`, `tnttimer` и наложение воды
в `nofire`. Остальные строки сопоставлены с общими функциями по настройкам.

| Элементы | Кол-во | Strange Visuals | Статус | Чего нет / причина |
|---|---:|---|---|---|
| ArrowNametag, TNTTimer, NoFluid | 3 | `FV/ArrowNametagFeature`, `FV/TntTimerFeature`, `FC/NoRenderFeature` (`wateroverlay`) | полностью | NoFluid: снятие подводного тумана сознательно не взято (открывает дальний обзор) |
| AspectRatio, FullBright, ItemPhysic, MotionBlur, SelfNametag, Crosshair, BodyGlow, ChinaHat, HitColor | 9 | `FC/AspectRatioFeature`, `FW/BrightFeature`, `FW/ItemPhysicsFeature`, `FV/ScreenFiltersFeature`, `FV/NameTagsFeature`, `FH/CrossHairFeature` (Lines), `FV/PlayerOutlinesFeature`, `FV/ChinaHatFeature` (Strange), `FV/HitColorFeature` | полностью | по настройкам; вид Pulse не сверен кадрами |
| ArmorNotifier, ItemScroller, TotemTracker, Zoom, FakePlayer, AutoRespawn, EffectNotify, SaturationHud, TargetHUD | 9 | `FC/LowArmorNotifyFeature`, `FC/ItemScrollerFeature`, `FH/TotemPopFeature`, `FC/ZoomFeature`, `FC/FakePlayerFeature`, `FC/AutoRespawnFeature`, `FC/PotionTrackerFeature`, `FH/SaturationFeature`, `FH/TargetHudFeature` | полностью | AutoRespawn: «команда после возрождения» — автоматизация, вне объёма |
| Animations | 1 | `FC/SmoothInterfaceFeature` | частично | нет анимации хотбара и длительностей таба/чата/перспективы Pulse |
| Atmosphere | 1 | `FW/TimeFeature` | частично | нет погоды «Снег» и «Гроза» |
| BlockOverlay | 1 | `FV/BlockHighlightFeature` | частично | нет шейдеров Pulse (Небула, Звёзды, Паутина, Плазма) и режимов анимации (пульсация, волна) |
| CustomHand | 1 | `FC/HandTweaksFeature`, `FV/HandsShaderFeature` | частично | нет 8 анимаций Pulse, шейдеров Pulse, следа руки |
| CustomSounds | 1 | `FC/HitSoundsFeature` | частично | нет UwU, Moan, Hit1–3 Pulse, звуков тотема, дезориентации, пыли, построек, затухания с расстоянием |
| HitBubble | 1 | `FV/HitBubblesFeature` | частично | нет текстур Pulse |
| HitboxCustomizer | 1 | `FV/HitboxesFeature` (`eyesline`) | частично | нет режима «Углы», заливки |
| JumpCircles | 1 | `FV/JumpCirclesFeature` | частично | нет пяти режимов Pulse (частицы, блоковая и шейдерная волна) |
| KillEffect | 1 | `FV/KillEffectFeature` | частично | нет эффекта «Дух», отдельного выбора животных, «цвета залпа» |
| Particles | 1 | `FV/HitParticlesFeature`, `FV/TotemParticlesFeature` | частично | нет индивидуальных настроек по условию и масштабов начала/пика/конца |
| RenderTweaks | 1 | `FC/NoRenderFeature` (System) | частично | нет «Чёрные сердца» |
| TabCustomizer | 1 | `FH/TabListFeature` | частично | нет подсветки себя и группы, голов, пинга «Полоски/Скрыто», друзей наверху |
| Trails | 1 | `FV/TrailsFeature` | частично | нет лент Pulse и частиц «по телу» |
| WorldCustomizer | 1 | `FW/FogFeature`, `FW/SkyColorFeature`, `FV/ScreenFiltersFeature` | частично | нет шейдера неба, «Vibrance» |
| WorldParticles | 1 | `FV/AmbientParticlesFeature` | частично | нет стиля «Звёзды», режимов физики, источника «Снаряды» |
| ArmorHud, CooldownsHud, Hotkeys, InventoryHud, Potions | 5 | `FH/ArmorFeature`, `FH/CooldownsFeature`, `FH/HotKeysFeature`, `FH/InventoryFeature`, `FH/PotionsFeature` | частично | нет масштаба элемента; у ArmorHud — режима прочности «Полоска/Проценты»; у InventoryHud — фонов |
| ClientColor | 1 | `FC/ThemeFeature` | частично | нет режимов «Астольфо» и «Радуга» |
| Watermark | 1 | раскладка `pulse` (ADR-0082) | полностью | — |
| ChatHelper | 1 | `FC/ChatHelperFeature` | частично | нет «Фикс раскладки команд» |
| Cooldowns | 1 | `FH/ItemOverlayFeature` (задержки в хотбаре) | частично | нет «Преобразовывать задержки», «Только в PvP», размера шрифта |
| FreeLook | 1 | `FC/FreeLookFeature` | частично | нет режима «Удержание/Переключение» |
| ItemHighliter | 1 | `FH/HotBarFeature` (`highlightitems`) | частично | нет выбора положительных/отрицательных зелий и их цветов, прозрачности |
| Optimization | 1 | `FC/OptimizationFeature` | частично | из 30 настроек нет динамического FPS, FPS в фоне, лимитов блок-сущностей, предметов, рамок, табличек |
| Predictions | 1 | `FV/TrajectoriesFeature` | частично | нет выбора снарядов, градиента, затухания, свечения, пульсации, следа частиц |
| ShulkerPreview | 1 | `FV/ShulkerPreviewFeature` | частично | нет «Только с Shift», названия, смещения, показа в мире |
| StreamerMode | 1 | `FC/NameProtectFeature` | частично | нет скрытия номера анархии и координат |
| TargetESP | 1 | база `FV/TargetRenderFeature` | нет | нет 6 режимов Pulse (Призраки, Круг, Квадратик, Орбита, Кольца, Ленты) |
| Nimb | 1 | база — косметика | нет | нимб |
| HitCounter, LowHp, TotemBar | 3 | — | нет | новые элементы HUD |
| ItemPickupLogger, SoundController | 2 | — | нет | журнал подобранного; громкость категорий звуков |
| HitRange | 1 | — | нет | ждёт решения владельца (боевая подсказка) |
| SeeInvisible | 1 | — | вне объёма | раскрывает скрытое |
| Автоматизация и серверные помощники (AucHelper, AutoCommand, AutoDuel, AutoEat, AutoInvest, AutoLeave, AutoPotion, AutoReconnect, CommandSafe, ElytraSwap, FCHelper, FTHelper, FastExp, FastSwap, FunTimeRegions, HWHelper, HWJoiner, HealingHelper, ItemSwap, LockSlot, MaceHelper, PVPSafe, RWHelper, RWJoiner, ShiftTab, Sprint, TapeMouse) | 27 | — | вне объёма | автоматизация боя, движения, инвентаря и сервера |
| GUI Pulse (`ui/clickgui`) | 1 | `modules/gui-pulse` (ADR-0081) | полностью | — |
| HUD Pulse (`PulseHudRenderer`) | 1 | раскладка `pulse` в `modules/hud-soup` (ADR-0082) | полностью | острова — отдельными строками |
| Острова Music, Notification, ModuleToggle | 3 | — | нет | медиа — решение по SMTC; уведомления и переключения модулей в виде острова |
| Остров EventStatus | 1 | — | вне объёма | статус серверных ивентов |
| Экран клавиатуры биндов (`keybind/*`) | 1 | — | нет | клавиша функции есть, экрана клавиатуры нет |
| Менеджер инвентаря (`invmanager/*`) | 1 | — | вне объёма | автоматизация инвентаря |
| Главное меню и пауза (`ui/menu`) | 1 | — | нет | B-START |
| Косметика GeckoLib, эмоции, граффити; набор Halloween (крылья, питомцы, шапки, граффити, рюкзаки) | 2 | — | нет | косметика и эмоции; граффити — только локально |

## Rain Visuals

`module/ModuleCatalog` — 79 модулей. Вариантов Rain в функциях Strange Visuals нет: перенесены раскладки
GUI и HUD (ADR-0083, ADR-0084). Остальные строки сопоставлены с общими функциями по настройкам.

| Элементы | Кол-во | Strange Visuals | Статус | Чего нет / причина |
|---|---:|---|---|---|
| CoordinatesHUD, ItemCooldowns, Keybinds, Notify, PotionEffects, TargetHUD, Watermark | 7 | раскладка `rain` в `modules/hud-soup` (ADR-0084); `FH/PlayerInfoFeature`, `FH/CooldownsFeature`, `FH/HotKeysFeature`, `FH/NotificationsFeature`, `FH/PotionsFeature`, `FH/TargetHudFeature`, `FH/WatermarkFeature` | полностью | — |
| AspectRatio, Fullbright, ItemPhysic, ColorSaturation, CustomFog, BlockOverlay, BodyGlow, ThirdName | 8 | `FC/AspectRatioFeature`, `FW/BrightFeature`, `FW/ItemPhysicsFeature`, `FV/ScreenFiltersFeature`, `FW/FogFeature`, `FV/BlockHighlightFeature` (System: переход, заливка, толщина), `FV/PlayerOutlinesFeature`, `FV/NameTagsFeature` (`showself`) | полностью | по настройкам; вид Rain не сверен кадрами |
| AutoRespawn, ChangeHand, ChatHistory, ChatTranslation, Cooldowns, ItemScroller, NameProtect, ShulkerHelper, TotemTracker | 9 | `FC/AutoRespawnFeature`, `FC/HandTweaksFeature` (`swaphandkey`, `swapafterattack`), `FC/ChatHelperFeature`, `CORE/client/ChatTranslator`, `FH/ItemOverlayFeature`, `FC/ItemScrollerFeature`, `FC/NameProtectFeature`, `FV/ShulkerPreviewFeature`, `FH/TotemPopFeature` | полностью | — |
| ArmorHUD | 1 | `FH/ArmorFeature` | частично | нет переключателя «Отображать прочность» |
| Saturation | 1 | `FH/SaturationFeature` | частично | нет «Отображать пустоту» |
| InterfaceAnimation | 1 | `FC/SmoothInterfaceFeature` | частично | нет анимации хотбара |
| Interface | 1 | `FC/ThemeFeature` | частично | общая настройка цветов есть; темы Rain — B-RAIN-THEMES |
| FakePlayer | 1 | `FC/FakePlayerFeature` | частично | нет никнейма |
| HitSounds | 1 | `FC/HitSoundsFeature` | частично | звуки Rain не сверены |
| Blink | 1 | `FV/GhostFeature` | частично | «визуальные слепки игрока»: нет заливки, пунктира, цвета клиента Rain |
| CustomHitBox | 1 | `FV/HitboxesFeature` | частично | нет заливки, пунктирной обводки, разрыва, эффекта урона |
| HitBubbles, HitParticles | 2 | `FV/HitBubblesFeature`, `FV/HitParticlesFeature` | частично | нет вида Rain; у HitParticles — режимов «Взрыв/Отскоки» и набора из 9 типов Rain |
| HitColor | 1 | `FV/HitColorFeature` | частично | нет «Плавность» |
| ItemHighliter | 1 | `FH/HotBarFeature` (`highlightitems`) | частично | нет скорости пульсации и прозрачности |
| ItemViewModel | 1 | `FC/HandTweaksFeature` | частично | нет интерактивного перемещения |
| JumpCircle | 1 | `FV/JumpCirclesFeature` (размер, время, появление, уход) | частично | нет вида Rain |
| NameTags | 1 | `FV/NameTagsFeature` | частично | нет теней текста |
| NoFluid | 1 | `FC/NoRenderFeature` (`wateroverlay`) | частично | нет «Под лавой»; снятие подводного тумана — вне объёма |
| Perspective | 1 | `FC/CameraTweaksFeature`, `FC/FreeLookFeature` | частично | нет режима удержания |
| Predicts | 1 | `FV/TrajectoriesFeature` | частично | нет выбора оружия (арбалет, лук, перл, трезубец) |
| RenderTweaks | 1 | `FC/NoRenderFeature` | частично | нет «тряски рук», «Убрать мобов», «Чёрные сердца» |
| ScoreBoard | 1 | `FH/ScoreboardFeature`, `FC/NoRenderFeature` | частично | нет «Убрать числа» и размера |
| SwingAnimation | 1 | `FC/HandTweaksFeature` | частично | нет пресета и силы Rain |
| TimeChanger | 1 | `FW/TimeFeature` | частично | имена пресетов совпадают, тики Dawn/Dusk не сверены |
| Trails, WorldParticles, WayPoint, Zoom | 4 | `FV/TrailsFeature`, `FV/AmbientParticlesFeature`, `FW/GpsFeature`, `FC/ZoomFeature` | частично | Trails: стили «Линия/Новый»; WorldParticles: «Кубы 3D» и типы Rain; WayPoint: размер, клавиши, затухание, метка смерти; Zoom: кинематографическая камера, сила скролла |
| TargetESP | 1 | база `FV/TargetRenderFeature` | нет | нет 5 стилей Rain (Кругляшок, Квадрат, Кольцо, Современный, Призраки) |
| HitWaves, Souls, Traces, Menu3D, CustomSky, FrameSync | 6 | — | нет | волны от удара; души; следы ходьбы; меню в мире; шейдерное небо (4 режима); ограничитель кадров |
| MediaPlayerInfo | 1 | — | нет | решение по медиа (B-RAIN-HUD) |
| CommandFix, CrosshairHp, FriendsColor, PickUpLogger, PingInChat, SoundsController | 6 | — | нет | раскладка команд; HP у прицела; друзья в цветной броне; журнал подобранного; звук упоминания; громкость отдельных звуков |
| AutoEat, AutoInvest, AutoRecconect, AutoResale, AutoSprint, BurHelper, ElytraSwap, FastExp, FuntimeHelper, HwAnarchyHelper, ItemSwap, LockSlot, SearchHelper, ShiftTap, TapeMouse | 15 | — | вне объёма | автоматизация и серверные помощники |
| GUI Rain | 1 | `modules/gui-rain` (ADR-0083) | частично | нет страниц конфигов и друзей Rain (B-RAIN-PAGES); облачные конфиги и аккаунты — вне объёма |
| Главное меню с карточками аккаунтов, эмоции | 1 | — | нет | B-START без аккаунтов; эмоции |
| Облачные конфиги и аккаунты | 1 | — | вне объёма | внешний сервис и аккаунты |

## Mio

201 класс `*Module` (без базового `Module`). Исходник восстановлен декомпиляцией: имена настроек
скрыты (`recoveredText$N`), поэтому сверка возможна только по назначению модуля.
**В Strange Visuals не перенесено ничего:** нет стиля GUI и HUD Mio и ни одного варианта Mio в функциях.

| Элементы | Кол-во | База в Strange Visuals | Статус | Чего нет / причина |
|---|---:|---|---|---|
| RENDER: Ambience, Animations, Blur, Borders, BreakHighlight, Crosshair, FreeLook, Glint, Highlight, Hitmarker, NameTags, NoBob, NoRender, Particles, Shader, Skybox, Tooltips, Trails, Trajectories, ViewModel, Waypoints, Zoom | 22 | `time`/`fog`, `handtweaks`, `theme` (размытие), `blockhighlight`, `crosshair`, `freelook`, `nametags`, `nofire`, `ambientparticles`, `handsshader`, `skycolor`, `shulkerpreview`, `trails`, `trajectories`, `gps`, `zoom`; Glint, Borders, BreakHighlight — новые | нет | Highlight и Shader перед переносом проверить на показ сквозь стены |
| CLIENT: Colors, Fonts, HUD, Notifications, Settings, UI | 6 | — | нет | стиль GUI Mio (`UIModule`, `ColorsModule`, `FontsModule`) и HUD Mio (`HUDModule`), выбор шрифта |
| MISC: BetterChat, ExtraTab, KillEffects, Swing, CustomDeathText, ExtraScreenshot, SkinFlicker, SoundBlocker, AntiSpam, ChatFilter, NoNarrator, AutoRespawn, MiddleClick | 13 | `chathelper`, `tablist`, `killeffect`, `handtweaks`, `autorespawn`, `addfriend` | нет | — |
| PLAYER: NameProtect, NoEffects | 2 | `nameprotect`, `nofire` | нет | — |
| HUD: Armor, Chat, Direction, Effects, Graph, Indicator, Inventory, LagOMeter, Metrics, ModuleList, Music, PlayerModel, Position, Totems, Watermark, Welcomer | 16 | общие представления HUD; Graph, Metrics, LagOMeter, Direction, PlayerModel, Welcomer — новые | нет | Music — решение по медиа |
| RENDER: Chams, ESP, HoleESP, LogoutSpots, PhaseESP, Search, Skeleton, Tracers, Tunnels, ViewClip, VoidESP, Xray | 12 | — | вне объёма | сквозь стены, раскрытие скрытого |
| HUD: Crypto, EntityList, Map, TextRadar | 4 | — | вне объёма | внешние данные; сущности и карта вне прямой видимости |
| CLIENT: AntiCheat, Baritone, Discord, IRC | 4 | — | вне объёма | служебное, автоматизация, внешние сервисы |
| MISC: Announcer, AntiAFK, AntiAim, AntiCyrillic, AntiQuit, AutoReconnect, AutoSign, ChestSearchBar, CoordLogger, Heaven, NoPacketKick, NoRotate, Spammer, StashFinder, VisualRange, WebhookNotifs | 16 | — | вне объёма | автоматизация, пакеты, раскрытие скрытого |
| PLAYER (кроме двух выше), EXPLOIT, COMBAT, MOVEMENT | 106 | — | вне объёма | чит-функции |

## Запись для журнала фаз

2026-11-24, агент completeness: сверка полноты переноса всех восьми референсов по коду `main`
`7b089577`. Сводка и остаток — `Docs/audit/2026-11-24-completeness.md`; карточки
`FEATURE_POOL/*`, `REFERENCE_STATUS.md` и `audit/SOUP_PORT_STATUS.md` приведены к статусам
«полностью / частично / нет / вне объёма». Найдено новое: стиль меню «Новый» Strange 1.6.0;
у Strange Legacy `Nimb`, `PetModule`, `CapeModule` не зарегистрированы в эталоне.
