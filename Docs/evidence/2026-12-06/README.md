# Кадры 2026-12-06

Снято на втором мониторе без фокуса и без нажатий: сцены `QaScreens` ([ADR-0479](../../ADR/0479-discord-art-and-qa-scenes.md)), снимок через PrintWindow, обрезано до клиентской области 1280×720.

| Кадр | Сцена и настройки | Что видно |
| --- | --- | --- |
| `style5-tab.jpg` | `tab+away+look=0`, стили GUI и HUD 5, свой Tab стиля 5 | Список игроков стиля 5: лицо, ник, очки, пинг; поверх карточек HUD |
| `rudy-run-back.jpg` | `back+away+run+jump+main=minecraft:diamond_sword`, «Руди» надет | Руди сзади на бегу, ноги шагают, меч в руке, брони и плаща нет ([ADR-0482](../../ADR/0482-rudy-character.md)) |
| `rudy-wardrobe-doll.jpg` | `wardrobe:rudycharacter` | Кукла гардероба в Руди с примеркой, предметы в обеих руках, компаньон рядом; в описании указано авторство модели |
| `trident-clips.jpg` | `main=minecraft:trident+off=minecraft:air+throw`, «Клипы рук» | Трезубец поднят для броска в режиме клипов, вторая рука пустая |
| `raven-scene-gather.jpg` | `back+away+act=companions.sceneplay@70`, ворон надет | Сцена ворона ([ADR-0483](../../ADR/0483-raven-scene.md)): ворон над головой, вороны с красными глазами слетаются к телу; дым ещё прежней, густой версии |
| `raven-scene-circle.jpg` | `back+away+act=companions.sceneplay@1`, ворон надет | Та же сцена с тонким дымом: стая кружит у тела слоями |
| `hands-shader-with-filters.jpg` | `main=minecraft:diamond_sword+look=20`, HandsShader вариант 2 и ScreenFilters с насыщенностью 0 | Кадр серый целиком, вместе с рукой в эффекте шейдера: фильтр лёг после прохода рук ([ADR-0484](../../ADR/0484-hand-pass-whole-frame-order.md)) |
| `style5-island-scale-1.0.jpg` | `notify`, стили 5, масштаб острова 1,0 | Остров уведомлений стиля 5 «Zoom enabled» вверху по центру |
| `style5-island-scale-1.3.jpg` | то же, масштаб 1,3 | Остров крупнее и остаётся по центру: масштаб вокруг центра ([ADR-0470](../../ADR/0470-style5-ui-rest-tab-blur-island-scale-soft-rim.md)) |
| `autumn-lite-tone.jpg` | шейдерная погода «Осень», тон «Лёгкий» | Тёплый тон, листья на земле и в воздухе |
| `halloween-sky-moon.jpg` | небо «Хэллоуин» | Красная луна и искры; летучих мышей в кадре нет |

Житель тестового мира стоит вплотную перед игроком (виден на кадрах острова и осени). Поэтому вид спереди у стоящего игрока упирается в него, а кадры Руди спереди сняты на кукле гардероба.

## Гардероб в новом виде и главное меню (ADR-0485, ADR-0486)

| Кадр | Сцена и настройки | Что видно |
| --- | --- | --- |
| `wardrobe-new-style3-grid.jpg` | `wardrobe`, меню style3, HUD style8 | Стеклянная панель, вкладки с пилюлями-счётчиками, сцена куклы со светом, карточки; у надетой — галочка и «Worn». Снято с карточками высотой 40, потом уменьшены до 34 |
| `wardrobe-new-style3-item.jpg` | `wardrobe:rudycharacter` | Экран предмета: «Назад», переключатель «Надето», описание шрифтом клиента |
| `wardrobe-new-style1.jpg` | `wardrobe`, меню style1 | Тот же вид в цветах стиля 1 (розовый акцент) |
| `wardrobe-new-pause-card.jpg` | `pause`, меню style3 | Карточка гардероба в меню паузы |
| `title-strange-vanilla.jpg` | `title`, стартовый стиль `style8_vanilla` | Логотип крупнее, «Strange Visuals» под ним, кнопка клиента на месте Realms, без копирайта и доступности (снято поверх мира: сцена открывает меню из игры). Кнопка «Strange Visuals menu» в углу — до исправления `TitleScreenMixin`, теперь её там нет |

