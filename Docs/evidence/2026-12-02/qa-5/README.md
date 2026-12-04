# Игровой проход qa-5, 2026-12-02 (агент `qa-5`)

Клиент Fabric 1.21.11 из ветки `agent/qa-5` (от `main` после qa-4, затем слита `main` с `review-followup`), экран 1920×1080, программный GL (1–3 кадра/с), мир «New World», дисплей 149.
Пять запусков по ≤300 с (см. [ADR-0350](../../../ADR/0350-qa5-game-pass.md)). Кадры — JPEG, сжаты. Датапак не нужен; сценарии, выделенный сервер и временная печать — вне репозитория.
В журналах нет исключений Strange Visuals, ошибок шейдеров и миксинов (из ошибок — окружение: звук, вход в Mojang).

## 1. Раскладка HUD style4: верхний ряд ([ADR-0348](../../../ADR/0348-style4-top-row-cards-side-by-side.md))

Настройки: `styles.hud` = `styles.gui` = `style4`; привязки клавиш F6–F8 у трёх функций (для карточки «Binds»), два эффекта (скорость II, огнестойкость), снежок с перезарядкой 120 с.

| Кадр | Что показывает |
| --- | --- |
| [hud-style4-top-row-before](hud-style4-top-row-before.jpg) | **до** (кадр qa-4, пример карточек редактора, полоса сверху, увеличена): «Cooldowns», «Effects» и «Binds» лежат друг на друге, «Effects» закрыт «Binds», строки «…ed II», «…ength» обрезаны |
| [hud-style4-top-row-after](hud-style4-top-row-after.jpg) | **после** (полоса сверху в полном размере): «Cooldowns» (Snowball, 116 s) и «Effects» (Fire Resistance 49:25, Speed 2 49:15) рядом, правее центра «Binds» (F6, F7, F8) и «Inventory» |
| [hud-style4-editor-after](hud-style4-editor-after.jpg) | редактор HUD (чат) после изменения: те же места, подсказка «Free | Alt…» под рядом |

Замечание: слева кадра «до» — пример карточек редактора (пустые списки), справа — реальные данные; места карточек не зависят от содержимого.

## 2. `ProgressScreen` стиля 8 ([ADR-0349](../../../ADR/0349-style8-progress-screen-confirmed.md)) — подтверждён

| Кадр | Что показывает |
| --- | --- |
| [progress-screen-disconnect](progress-screen-disconnect.jpg) | выход с локального выделенного сервера: «Disconnect» в меню паузы, принудительный кадр `ProgressScreen` — знак, полоса, «0 %» на шейдере стиля 8 |
| [progress-screen-world-load](progress-screen-world-load.jpg) | вход в одиночный мир из списка миров: тот же экран перед `LevelLoadingScreen` |
| [progress-screen-world-load-sequence](progress-screen-world-load-sequence.jpg) | пять кадров подряд: «Preparing Resources…» (ванильная рамка) ×3 → `ProgressScreen` → «Loading terrain…» |

## 3. Kill Effect «Тюремное царство» после переделки ([ADR-0350](../../../ADR/0350-qa5-game-pass.md))

[kill-prison-scene-sheet](kill-prison-scene-sheet.jpg) — шесть кадров, слева направо и сверху вниз: хаск перед ударом; затем после удара (камера смотрит вниз — клик мыши сдвинул её): прутья по экрану,
красная фигура с белыми глазами в углу, серая, затем чистый кадр. Сверки с кадрами до переделки нет.
