# Pulse Visuals 1.21.11 — карточка источника

Снимок: `_pulse_ref/PulseVisuals-1.21.11/` в ветке референсов (архив
`PulseVisuals-1_21_11-SRC.zip`, сверка 2026-11-23). Minecraft 1.21.11, Yarn, Fabric.
Пакет `pulse`: функции `features/modules/{visuals,hud,utilities}`, ClickGUI
`ui/clickgui`, меню `ui/menu`, косметика `features/cosmetic`, эмоции `features/emote`,
граффити `features/graffiti`. Лицензия в снимке не указана: берутся поведение,
формулы и ассеты с записью в `THIRD_PARTY_NOTICES.md`, код не копируется.

## Интерфейс

| Pulse | Kuruma | Статус |
| --- | --- | --- |
| `ClickGuiScreen` с вкладками, категориями, поиском и панелью настроек | стиль GUI `pulse`, пресет дизайна `PULSE` | перенесено ([ADR-0081](../ADR/0081-pulse-dock-layout.md)); шрифт SF Pro Display |
| HUD (`PulseHudRenderer`, компоненты, острова) | раскладка HUD `pulse` | перенесено: Hot Keys, Potions, Cooldowns, остров водяного знака ([ADR-0082](../ADR/0082-pulse-hud-layout.md)); острова медиа и уведомлений — B-STYLES |
| Менеджер биндов (`keybind/*`) | окно клавиши в раскладке `pulse` | клавиша функции — перенесено; экран клавиатуры — в плане |
| Менеджер инвентаря (`invmanager/*`) | — | вне объёма: автоматизация инвентаря |
| Главное меню и пауза (`ui/menu`) | стартовые экраны (B-START) | в плане отдельно |

## Визуальные функции (`visuals`)

| Pulse | Kuruma | Статус |
| --- | --- | --- |
| Animations | `handtweaks`, `playeranimations` | сверить режимы взмаха |
| ArrowNametag | `arrownametag` | перенесено: имя переименованной стрелы в земле; метка без прохода сквозь стены, до 20 блоков |
| AspectRatio | `aspectratio` | есть |
| Atmosphere, WorldCustomizer | `time`, `fog`, `skycolor`, `worldtint` | сверить параметры |
| BlockOverlay | `blockhighlight` | сверить |
| BodyGlow | `playeroutlines` | сверить |
| ChinaHat | `chinahat` | есть |
| Crosshair | `crosshair` | сверить формы |
| CustomHand | `handsshader`, `handtweaks` | сверить |
| CustomSounds | `hitsounds`, `modulesounds` | сверить набор звуков |
| FullBright | `bright` | есть |
| HitBubble, HitColor, Particles | `hitbubbles`, `hitcolor`, `hitparticles` | сверить варианты |
| HitboxCustomizer | `hitboxes` | сверить |
| HitRange | — | решение владельца (боевая подсказка) |
| ItemPhysic | `itemphysics` | есть |
| JumpCircles | `jumpcircles` | сверить вид |
| KillEffect | `killeffect` | сверить варианты |
| MotionBlur | — | новая |
| Nimb | `chinahat`/косметика | сверить (нимб над головой) |
| NoFluid | `nofire` → «Скрыть воду на экране» | перенесено наложение воды; снятие подводного тумана не взято — оно открывает дальний обзор под водой |
| RenderTweaks | `nofire`, `optimization` | сверить |
| SeeInvisible | — | вне объёма: раскрывает скрытое |
| SelfNametag | `nametags` | сверить |
| TabCustomizer | `tablist` | сверить |
| TargetESP | `targetrender` | сверить режимы |
| Trails | `trails` | сверить |
| WorldParticles | `ambientparticles` | сверить |

## HUD (`hud`)

Armor, Cooldowns, Hotkeys, InventoryHud, Potions, Saturation, TargetHUD, Watermark —
представления Kuruma есть, нужен вид стиля `pulse`. ClientColor — `theme`.
EffectNotify — `potiontracker`/`notifications`. Новые элементы-кандидаты: HitCounter
(счёт ударов по цели), LowHp (предупреждение о низком здоровье), TNTTimer (таймер фитиля
видимого заряженного динамита — перенесено как `tnttimer` над самим ТНТ, только в прямой видимости и до 20 блоков), TotemBar (запас тотемов). Острова (Music, Notification,
ModuleToggle, EventStatus) — общее решение по медиа и уведомлениям.

## Утилиты (`utilities`)

Есть в Kuruma: ShulkerPreview, ItemScroller, Zoom, FreeLook, Optimization, ChatHelper,
AutoRespawn, FakePlayer, StreamerMode (`nameprotect`), TotemTracker (`totempop`),
ArmorNotifier (`lowarmornotify`), Cooldowns. Вне объёма как автоматизация боя, движения,
инвентаря или сервера: AutoEat, AutoPotion, AutoDuel, AutoLeave, AutoCommand, AutoInvest,
AutoReconnect, ElytraSwap, FastSwap, ItemSwap, FastExp, HealingHelper, MaceHelper, TapeMouse,
Sprint, LockSlot, AucHelper и серверные помощники FT/FC/HW/RW. Кандидаты на сверку:
ItemPickupLogger (уведомления), SoundController (громкость категорий), Predictions
(`trajectories`), ItemHighliter (подсветка предметов хотбара).

## Прочее

Косметика на моделях GeckoLib и эмоции BOBJ с музыкой — расширение `Cosmetics`
и `playeranimations` после отдельной сверки ассетов. Граффити (декали WebP) — новая
функция, только локальная.
