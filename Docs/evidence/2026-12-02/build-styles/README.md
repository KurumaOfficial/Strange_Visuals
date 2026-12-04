# Игровая проверка ограниченной сборки (агент `build-styles`, 2026-12-02)

Один запуск клиента Fabric 1.21.11 из ветки `agent/build-styles`, экран 1920×1080 (кадры уменьшены до 1280 px, JPEG), программный GL (около 2 кадров/с), дисплей 177, мир «New World».
Запуск: `./gradlew :devrun:runClient --offline -Pwindow=1920x1080 -Pkuruma_gui_styles=style3,style6 -Pkuruma_hud_styles=style6` — то есть **два GUI (стиль 3 и стиль 6) и один HUD (стиль 6)**,
стартовые экраны по умолчанию следуют GUI (`style3,style6`; у стиля 3 стартовых экранов нет, остаётся стиль 6). В `devrun` на classpath лежат **все** модули стилей, поэтому запуск проверяет именно
реестр: модули `gui-style1…9` и `hud-style2/4` присутствуют и их провайдеры вызываются, а в списках их нет. Журнал — `run-log.txt` (строки `kuruma/styles` и `kuruma/start`).

Старый конфиг (`client.json`, схема 3, `styles.gui = styles.hud = "system"`, то есть style4 после миграции; `startScreens.selected = "style5"`): все три выбора запрещены.

| Кадр | Что показывает |
| --- | --- |
| [01-title](01-title.jpg) | главное меню: сохранённый стартовый экран `style5` не разрешён → ванильное меню (журнал: `Saved start screen style 'style5' is not installed; vanilla's screens are used`) |
| [02-world](02-world.jpg) | мир сразу после входа |
| [03-menu](03-menu.jpg) | меню открыто клавишей `0`: стиль GUI — стиль 3 (первый в списке сборки), а не сохранённый запрещённый style4 и не `style1` (журнал: `The gui style 'style4' is not part of this build; keeping 'style3'`) |
| [04-themes](04-themes.jpg) | страница «Themes»: «Menu style» — только Strange Beta (стиль 3) и Pulse (стиль 6); «HUD style» — только Pulse (стиль 6); HUD в кадре — раскладка стиля 6 |
| [05-ctrl-right-1](05-ctrl-right-1.jpg) | `Ctrl+→` на странице «Themes»: меню стиля 6, в списках те же два GUI и один HUD |
| [06-ctrl-right-2](06-ctrl-right-2.jpg) | `Ctrl+→` ещё раз: обход замкнулся на стиле 3, а не ушёл в стили 4, 5, 7, 9 |
| [07-ctrl-left](07-ctrl-left.jpg) | `Ctrl+←`: снова стиль 6 |

Журнал смены стиля: `GUI style is now 'style6'` → `'style3'` → `'style6'` — ни одного другого номера. В журнале нет исключений Strange Visuals; из ошибок только окружение (звук `Error starting SoundSystem`, курсор X11).
Не проверено запуском: корневой хеш бандла (`custom."kuruma:styles"`) в настоящем загрузчике Fabric — в `devrun` корневого мода нет (это путь «без бандла»); он проверен юнит-тестами `StylePolicyTest` и гейтом `verifyBundle`.
