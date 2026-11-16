# ADR-0014 — Расширения модели HUD для всех элементов SOUP

**Статус:** принято · 2026-11-16 · дополняет ADR-0010

## Контекст

Перенос оставшихся элементов HUD SOUP (B-HUD-2: Potions, Armor, BossBars, ScoreBoard,
Notifications, HotKeys, CoolDowns, Inventory, Consumable, HotBar, ModulesList, PlayerInfo,
TargetHud, CrossHair) и связанных функций (TotemPop, ItemOverlay) показал, что схемы ADR-0010
«функция даёт вид, стиль рисует, ядро размещает» мало в пяти местах.

## Решение

| Нужда | Решение | Где |
|---|---|---|
| Элемент показывается только при наличии данных | `HudView.hasContent()`; без содержимого элемент виден лишь в редакторе раскладки (чат) | `api/hud`, `HudHost` |
| Элемент стоит там, где решает рендерер (HotBar, Armor, CrossHair, PlayerInfo) | `HudBox.pin(x, y)` — целиком, такой элемент не перетаскивается; `pinX(x)` — по горизонтали; `pinY(y)` — по вертикали | `api/hud/HudBox`, `HudHost` |
| Элемент у правого края растёт влево | `HudBox.growLeftOnRightHalf()` | то же |
| Элемент по умолчанию у правого края (ModulesList) | отрицательный `defaultX` отсчитывается от правого края экрана при первом показе | `HudElementType`, `HudHost` |
| Украшения предметов во всех экранах (ItemOverlay) | `Hud.showItemOverlay(view)` / `hideItemOverlay()`; стиль даёт `HudStyle.itemDecorator()` (`ItemDecorator`: полоса прочности, количество, перезарядка); хуки `GuiGraphics.renderItemBar/Count/Cooldown` и масштаб в `renderItem` | `api/hud`, `HudHost`, `hooks/GuiGraphicsMixin` |
| Функции нужна своя клавиша (TotemPop) | сервис `KeyPresses`: слушатели получают нажатие, которое не взяли клавиша меню и переключатели функций; взятое не уходит в ваниль | `api/client`, `core/client/InputDispatcher` |
| TPS сервера (PlayerInfo) | `ServerTicks`: измеряется по промежуткам между пакетами времени (сервер шлёт их каждые 20 тиков); хук `ClientPacketListener.handleSetTime` | `api/client`, `core/client/ServerTickMeter`, `hooks` |

Рендер получил то, чего требовали элементы: `Draw.face` (лицо из скина со слоем шляпы в
скруглённом квадрате, выборка без сглаживания), `Draw.glowSprite` (аддитивная повёрнутая
текстура — частицы), `Draw.line`, `Draw.invertedRect` (инверсия как у ванильного прицела);
конвейеры `FACE`, `GLOW_SPRITE`, `SHAPE_INVERT`.

## Отличия от SOUP, сделанные сознательно

- **TPS** у SOUP после удаления обработки пакетов всегда 20; у нас измеряется.
- **CoolDowns** у SOUP пуст по той же причине; у нас читает перезарядки игрока на тике.
- **TargetHud**: частицы вылетают и при уроне по себе в предпросмотре (чат), чтобы настройки
  частиц можно было попробовать. Режим «3D» не перенесён (B-HUD-3D).
- **CrossHair**: «отставание» прицела при повороте нормировано на 60 кадров в секунду; у SOUP оно
  зависело от частоты кадров.
- **ItemOverlay**: число перезарядки, как у SOUP, — доля оставшегося времени, а не секунды.
  Шрифт количества у SOUP — SF Pro (лицензия Apple не позволяет распространять); у нас Inter Bold.
- **TotemPop**: прозрачность тотема не перенесена (B-HUD-TOTEM).
- **TabList** ждёт системы друзей (B-HUD-TAB).

## Последствия

- Все элементы HUD SOUP, кроме перечисленного выше, проверены в игре
  (`Docs/evidence/2026-11-16/kuruma_hud_*.png`, `kuruma_totempop.png`, `kuruma_itemoverlay.png`).
- Второй стиль HUD реализует те же `HudRenderer` и, по желанию, `ItemDecorator`; функции не
  меняются.
