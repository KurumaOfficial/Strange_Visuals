# Сверка переноса SOUP Visuals 3.0.0-beta

**Дата:** 2026-11-16 · сверял: список модулей `ModuleRepository` SOUP против `Feature` всех модулей
Strange Visuals, элементы HUD (`implement/features/draggables`), меню (`implement/menu`), миксины.

## Повторная сверка 2026-11-24

Код `main` `7b089577`, скриптом по всем 49 модулям `ModuleRepository`: ключ каждой настройки SOUP
(`setting.<модуль>.<ключ>.name`) найден среди настроек одноимённой функции Strange Visuals, значения
каждого выбора совпадают с константами её `enum`. Исключения: `totempop.alpha` (прозрачность
всплывающего тотема, B-HUD-TOTEM) и `hitparticles.healcolor`/`damagecolor` — они относятся к
режиму `Text`, которого нет в списке выбора SOUP, то есть недоступны и в эталоне. Итог:
47 модулей полностью, TotemPop частично, Balancer вне объёма; меню — без значка игрока и
календаря активности. [Сводка полноты](2026-11-24-completeness.md)

## Функции (модули SOUP)

49 модулей SOUP, у нас 48 функций (кроме тестовой `probe`). Перенесены все, кроме:

| Модуль SOUP | Состояние |
|---|---|
| Language | перенесён как `LanguageFeature` (id задаётся константой, поэтому сверка по имени его не видит) |
| Balancer | не перенесён: в SOUP он влияет только на значок Discord RPC, а RPC у нас нет — решение владельца (B-DISCORD) |

## HUD

Все элементы SOUP есть в `hud-soup`: Armor, BossBars, Consumable, CoolDowns, HotBar, HotKeys,
Inventory, ModulesList, Notifications, PlayerInfo, Potions, ScoreBoard, TargetHud (вместе с 3D),
Watermark; кроме того CrossHair и Gps.

## Меню

Перенесено всё, кроме значка игрока (аватар Discord и роль) и страницы статистики (календарь
активности) — они ждут решений владельца по ролям, Discord и учёту активности (B-16b, B-HUD-1,
B-DISCORD).

## Что сознательно не переносится

| Часть SOUP | Почему |
|---|---|
| `ServerConfigManager` | в выложенном SOUP — заглушка: всё разрешено, связи с сервером нет; у нас поведение то же без кода |
| `ClientConnectionKickMixin` | разрывает каждое подключение к серверу («Server configurations not found») — защита сборки SOUP, а не функция |
| `FriendsScreen` | нигде не открывается; друзья — на домашней странице меню и в `/friend` |
| `MultiplayerScreenMixin` | вызывает только пустой `ServerConfigManager.refreshAll()` |

## Открытые пункты SOUP

- B-DISCORD — решение владельца (Balancer влияет только на значок Discord RPC).
- Закрыто 28 ноября 2026 по решению владельца «делать все»: роли и значок игрока (B-HUD-1, ADR-0239), статистика активности (ADR-0237), прозрачность предмета в руке (ADR-0238). B-HUD-TOTEM (альфа всплывающего тотема на экране) закрыт 2 декабря 2026 ([ADR-0293](../ADR/0293-totem-pop-opacity.md)): после предмета в руки настройка `popopacity` той же функции. [Карточка](../FEATURE_POOL/soup.md).
- B-HUD-TAB — подсветку друзей в списке игроков проверить на сервере с двумя игроками.
- B-PERF — замеры на компьютере владельца (в том числе HandsShader на видеокарте).
