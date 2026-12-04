# Игровой проход qa-2, 2026-12-02 (агент `qa-2`)

Клиент Fabric 1.21.11 из ветки `agent/qa-2`, экран 1920×1080 (кадры сжаты до 1600 по ширине, JPEG), программный GL
(1–3 кадра/с), мир «New World», дисплей 149. Запусков было несколько по ≤300 с; в каждом — один набор конфигурации
(стиль GUI, раскладка HUD, стартовые экраны, функции) и сценарий заранее. В журналах запусков нет исключений Strange Visuals, ошибок
шейдеров и миксинов (из ошибок — окружение: OpenAL, Realms). Меню снимались после анимации открытия (9 с после `0`,
3 с после каждого клика). Порядок стилей в меню (Ctrl+→) выровнен ADR-0303: style1, 2, 2_new, 3, 4, 5, 5_panel, 6, 7, 9.

## Меню (страницы)

| Стиль GUI | Главная | Темы | Друзья | Конфиги | Активность | Редактор HUD |
| --- | --- | --- | --- | --- | --- | --- |
| style1 | [кадр](style1-home.jpg) | список «Menu style» в шапке (не снят) | [кадр](style1-friends-configs.jpg) (общая страница) | там же | [кадр](style1-activity.jpg) | [в чате](style1-hud-editor-in-chat.jpg) |
| style2 | [кадр](style2-home.jpg) | [кадр](style2-themes.jpg) | [кадр](style2-friends.jpg) | [кадр](style2-configs.jpg) | [кадр](style2-activity.jpg) | [в чате](style2-hud-editor-in-chat.jpg) |
| style2_new | [кадр](style2_new-home.jpg) | [кадр](style2_new-themes.jpg) | [кадр](style2_new-friends.jpg) | [кадр](style2_new-configs.jpg) | [кадр](style2_new-activity.jpg) | [кадр](style2_new-editor.jpg) |
| style4 | [кадр](style4-home.jpg) | нет страницы (по замыслу: тема — настройка функции «Theme» в «Client») | [кадр](style4-friends.jpg) | [кадр](style4-configs.jpg) | [кадр](style4-activity.jpg) | [в чате](style4-hud-editor-in-chat.jpg) |
| style5 | [кадр](style5-home.jpg) | [кадр](style5-themes.jpg) | [кадр](style5-friends.jpg) | [кадр](style5-configs.jpg) | [кадр](style5-activity.jpg) | [кадр](style5-editor.jpg) |
| style5_panel | [кадр](style5_panel-home.jpg) | [кадр](style5_panel-themes.jpg) | [кадр](style5_panel-friends.jpg) | [кадр](style5_panel-configs.jpg) | [кадр](style5_panel-activity.jpg) | [кадр](style5_panel-editor.jpg) |
| style6 | [кадр](style6-home.jpg) | [кадр](style6-themes.jpg) | [кадр](style6-friends.jpg) | [кадр](style6-configs.jpg) | [кадр](style6-activity.jpg) | [кадр](style6-editor.jpg) (+ [точки](style6-waypoints.jpg)) |
| style7 | [кадр](style7-home.jpg) | см. ниже (L8) | см. ниже | [кадр](style7-page3-configs-friends-themes.jpg) | см. ниже | см. ниже |
| style9 | [кадр](style9-home.jpg) | [кадр](style9-themes.jpg) | [кадр](style9-friends.jpg) | [кадр](style9-configs.jpg) | [кадр](style9-activity.jpg) | [кадр](style9-editor-welcomer-lag.jpg) |

Редактор HUD в стилях 1, 2, 4 — перетаскивание в экране чата (`T`), а не страница меню; кадры «в чате» показывают его.
Страницы style1 по значкам рейки: [Visuals](style1-visuals.jpg), [Other](style1-other.jpg), [HUD](style1-hud.jpg);
пустая страница [MC Tiers](style1-mctiers-empty.jpg) — дефект, исправлен (ADR-0305). Стиль 4: [избранное](style4-favourites.jpg),
значки шапки [конфиги](style4-configs-gear.jpg) и [друзья](style4-friends-icon.jpg). Стиль 7: [рейка, страница 2](style7-page2-other-hud-activity.jpg),
[окно палитры](style7-palette-popup.jpg).

## Раскладки HUD и уведомления

| Что | Кадр | Результат |
| --- | --- | --- |
| style2, до исправления брони | [кадр](hud-style2-armor-overlap.jpg) | дефект: панель брони лежит на водяном знаке (ADR-0288) |
| style2, после | [кадр](hud-style2-after-0288-0304.jpg) | OK: водяной знак, показания, броня, инвентарь, приветствие не пересекаются |
| style8 | [кадр](hud-style8-after-0288.jpg) | OK после ADR-0288 (до ADR-0304) |
| style8_classic | [кадр](hud-style8_classic-after-0288.jpg), [приветствие поверх инвентаря](welcomer-hud-style8_classic-overlap.jpg) | дефект: приветствие лежит на карточке инвентаря; исправлено (ADR-0304) |
| style1 | [кадр](hud-style1.jpg) | OK |
| Welcomer | [style2](welcomer-hud-style2.jpg), [style8_classic](welcomer-hud-style8_classic-overlap.jpg), [редактор](style9-editor-welcomer-lag.jpg) | работает: «Good night, имя», с затуханием |
| Indicator | [кадр](indicator-hud-style2.jpg) | OK (две капсулы Resistance/Strength с таймерами) |
| LagMeter | [кадр](lagmeter-hud-style8_classic.jpg), [редактор](style9-editor-welcomer-lag.jpg) | OK: «Server not responding 6.7 s» при `/tick rate 1` |

## Паузы и стартовые экраны

| Стартовый стиль | Пауза | Заголовок |
| --- | --- | --- |
| style2 | [кадр](pause-start-style2.jpg) — ванильная + косметика (по замыслу: у эталона нет паузы) | [кадр](title-start-style2.jpg) — Strange Legacy, приветствие, 4 кнопки |
| style5 | [кадр](pause-start-style5.jpg) — своя «Menu» | не снят |
| style6 | [кадр](pause-start-style6.jpg) — своя, тёмное стекло | [кадр](title-start-style6.jpg) — Strange Visuals, тёмный фон, 4 кнопки |
| style7 | [кадр](pause-start-style7.jpg) — ванильная (по замыслу) | [кадр](title-start-style7.jpg) — тот же экран Strange Visuals, что у style6 |
| style8 | [кадр](pause-start-style8.jpg) — ванильная без «Feedback»/«Report Bugs» (по замыслу, ADR-0289) | не снят |

## Kill Effect (вариант «Pulse») и Trajectories

- «Сгорание»: [3](kill-burn-style6-3.jpg), [4](kill-burn-style6-4.jpg), [6](kill-burn-style6-6.jpg) — эффект запускается после смерти husk (`/summon husk`, Normal,
  `/kill`): виден рой плоских кубиков; их цвет сине-фиолетовый, а не оранжевый `burncolor` по умолчанию — **не подтверждено**, см. аудит.
- Trajectories, вид STYLE9 (ADR-0261, раньше в кадрах не виден): [кадр](trajectories-style9-preview.jpg) — виден диск места падения и линия до него.
