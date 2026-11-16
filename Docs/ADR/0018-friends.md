# ADR-0018 — Друзья

**Статус:** принято · 2026-11-16

## Контекст

В SOUP друзья — список ников (`FriendUtils`), которым пользуются ChinaHat, Trails, Hitboxes,
KillEffect, FriendsTargetRender, TargetRender (приоритет) и TabList; правится на домашней
странице меню. Сохранение списка в SOUP не найдено.

## Решение

- `api/client/Friends` — список ников: совпадение точное, удаление без учёта регистра (как в
  SOUP), не больше 16 символов, без пустых и повторов; слушатели изменений.
- `core/client/FriendList` — реализация и блок `friends: {names: [...]}` конфига
  (`ConfigSection`), то есть список переживает перезапуск, в отличие от SOUP.
- `/friend add|remove|list|clear` через `ClientCommands`, ответы на языке клиента. Страница
  друзей в меню (B-16b) будет пользоваться тем же контрактом.
- Цвет друга — `Palette.friend` темы.
- Функции, рисующие маркеры целей, делят `TargetMarks` (Legacy, Circle, Ghosts): TargetRender
  и FriendsTargetRender отличаются только целями и настройками вида. Приоритет «друг» решает
  FriendsTargetRender, TargetRender его спрашивает.

## Последствия

Любая будущая функция с друзьями (в т.ч. из других клиентов) спрашивает `Friends`, а не держит
свой список.
