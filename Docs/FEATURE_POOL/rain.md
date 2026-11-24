# Rain Visuals — карточка источника

Снимок: `_rain_ref/RainVisuals/` в ветке референсов (архив `RainVisuals-java-project.zip`,
сверка 2026-11-23). Minecraft 1.21.11, Yarn, Fabric, Kotlin-рантайм. В `fabric.mod.json`
указана лицензия CC0-1.0. Правила проекта всё равно требуют собственной реализации;
ассеты записываются в `THIRD_PARTY_NOTICES.md`. Пакет `kotakbaz.rain`: функции
`module/modules/{hud,player,render}`, ClickGUI `ui/menu/ClickGuiScreen*`, HUD `ui/hud`,
главное меню `ui/mainmenu`, эмоции `emote`, точки пути `waypoint`.

## Интерфейс

| Rain | Kuruma | Статус |
| --- | --- | --- |
| `ClickGuiScreen` с выпадающими категориями, аватаром и облачными конфигами | стиль GUI `rain` | сделано: раскладка `rain` и дизайн `RAIN` ([ADR-0083](../ADR/0083-rain-layout.md)); облачные конфиги и аккаунты вне объёма; страницы конфигов и друзей Rain — B-RAIN-PAGES, темы Rain — B-RAIN-THEMES |
| HUD (`HudStyle`, `HudEntry`, анимации интерфейса) | стиль HUD `rain` | сделано для KeyBinds, Potions и Cooldowns ([ADR-0084](../ADR/0084-rain-hud-layout.md)); остальные элементы — B-RAIN-HUD |
| Главное меню с карточками аккаунтов | стартовые экраны | в плане отдельно, без аккаунтов |

## Визуальные функции (`render`)

Есть или сверить: AspectRatio, BlockOverlay (`blockhighlight`), BodyGlow (`playeroutlines`),
ColorSaturation (`screenfilters`), CustomFog (`fog`), CustomHitBox (`hitboxes`), CustomSky
(`skycolor`), Fullbright (`bright`), HitBubbles, HitColor, HitParticles, ItemHighliter
(подсветка хотбара), ItemPhysic, ItemViewModel (`handtweaks`), JumpCircle, NameTags,
Perspective (`camtweaks`), Predicts (`trajectories`), RenderTweaks (`nofire`/`optimization`),
ScoreBoard (`scoreboard`), SwingAnimation (`handtweaks`), TargetESP (`targetrender`),
TimeChanger (`time`), Trails, WorldParticles (`ambientparticles`), Zoom.

Новые-кандидаты: HitWaves (волны от удара), Souls (души из убитых), Menu3D (трёхмерный
фон меню), Traces, ThirdName (вторая подпись), NoFluid (скрыть жидкость), WayPoint
(локальные точки пути на экране с проверкой видимости и предела дальности).
FrameSync — ограничитель кадров, сверить с `optimization`. Blink — проверить: в чит-клиентах
так называют задержку пакетов, такой вариант вне объёма.

## HUD (`hud`)

Armor, Coordinates, ItemCooldowns, Keybinds, MediaPlayerInfo (решение по медиа), Notify,
PotionEffects, Saturation, TargetHUD, Watermark — представления Kuruma есть или близки;
Coordinates — новый элемент. InterfaceAnimation — анимации появления элементов HUD.
В раскладке `rain` (ADR-0084) по Rain нарисованы Keybinds, PotionEffects, ItemCooldowns, Watermark,
TargetHUD, Armor, Coordinates (через PlayerInfo) и Notify; медиа ждёт решения по SMTC (B-RAIN-HUD).

## Игрок (`player`)

Почти всё — автоматизация (AutoEat, AutoInvest, AutoResale, ElytraSwap, ItemSwap, FastExp,
BurHelper, серверные помощники) и вне объёма. Есть в Kuruma или кандидаты: ChatTranslation
(переводчик чата), ChatHistory, HitSounds, NameProtect, PickUpLogger, PingInChat, ShulkerHelper,
TotemTracker, FriendsColor, CrosshairHp, SoundsController, ItemScroller, FakePlayer.
