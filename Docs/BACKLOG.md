# Backlog

Открытые вопросы и сознательно отложенное. Закрытый пункт удаляется, а результат переносится в
журнал фаз или в ADR.

## Решения владельца

| № | Вопрос | Почему важно |
|---|---|---|
| B-03 | **Коммит и пуш.** Из сессии Claude они недоступны: оболочка на компьютере не запускается (выключена аппаратная виртуализация), GitHub-аккаунт к Claude не привязан. Сейчас коммит делает владелец — сам или через свой OpenCode, вставляя готовый текст запроса. Автоматический канал от Claude к OpenCode не построен: среда Claude отклонила эту операцию | Чтобы Claude пушил сам на каждом гейте, нужен один из двух путей: привязать GitHub-аккаунт или включить виртуализацию |

## Проверки

| № | Что | Когда |
|---|---|---|
| B-02 | Запустить `kuruma-0.1.0.jar` (три модуля) на чистом Fabric 1.21.11. Подтвердить: загрузку `kuruma`, `kuruma_api`, `kuruma_core`, `kuruma_hooks`; применение обоих миксинов; строку `Kuruma runtime ready`; появление `config/kuruma/client.json` после выхода; отсутствие ошибок при выходе | до фазы 4: миксины впервые попали в бандл и ни разу не запускались |
| B-07 | Сверить Приложение A `MASTER_PROMPT.md` с исходниками SOUP: id, типы, дефолты, диапазоны, списки опций. **`keybind` уже сверен**: одна настройка `openmenu`, дефолт `0` = `GLFW_KEY_0` | перед остальными функциями фазы 4, по каждой функции |
| B-09 | CI: `gradlew build` на Linux. Windows проверен в сессиях 3 и 4 | после пуша гейта фазы 3 |
| B-16b | **Остаток клик-GUI SOUP.** Сделано (B-16, сессия 27): рамка, рейка категорий, поиск, карточки, строки всех используемых настроек, группы и их окна, палитра, описания, перетаскивание. Осталось: кнопка «Домой» и домашняя страница (друзья, конфиги), значок игрока и страница статистики, копирование настроек карточки Ctrl+C/Ctrl+V, сохранение раскрытых карточек между запусками | по одному, со снимком рядом с SOUP |
| B-HUD-1 | Водяной знак перенесён целиком (иконка, имя с волной, роль, Split, перенос строк после 300 единиц). Осталось решение владельца: роли. SOUP брал их со своего сервера ролей и списков разработчиков/тестеров; у нас роль всегда USER со значком пользователя. Нужен ли свой источник ролей | решение владельца |
| B-HUD-3D | TargetHud: режим «3D» SOUP (панель над целью в мире: якорь HEAD/BODY/FEET, смещение по X, частицы с поправкой на глубину). Нужна проекция мировой точки в экран, снятая при отрисовке мира (хука ещё нет) | после хука проекции |
| B-VIS | **Мировые визуалы SOUP** (модуль features-visuals). Сделано: BlockHighlight, Hitboxes, ChinaHat (слой игрока `PlayerDecorations`), JumpCircles (`Jumps`, `WorldTexture`), TargetRender (Legacy, Circle, Ghosts), Trails (Trail, Tail), HitParticles (общий движок частиц `particles/`), TotemParticles (`TotemPops`), HitBubbles, AmbientParticles (светлячки, сеть с пределом связей), KillEffect (частицы, молния, звук), HandTweaks (`HandTransform`), EndCrystal (`CrystalLook`), FakePlayer, Gps (`ClientCommands`, `WorldProjection`); друзья (ADR-0018): FriendsTargetRender, приоритет TargetRender, ChinaHat и Trails на друзьях, цвет друзей в Hitboxes, убийства друзей в KillEffect. Осталось: HandsShader, Trinket | по одному, со снимком и замером `-Pprofile` |
| B-HUD-TAB | TabList сделан (подсветка друзей, `TAB_FRIEND_BACKGROUND`, `PlayerTabOverlayMixin`); миксин применяется без ошибок, но в одиночной игре ванильный список игроков не показывается, поэтому снимок подсветки нужен с двумя игроками на сервере. Значки пользователей клиента — вместе с ролями (B-HUD-1) | проверить на сервере |
| B-HUD-TOTEM | TotemPop: прозрачность всплывающего тотема. В 1.21.11 предмет отправляется через `ItemStackRenderState.submit` без альфы; нужен свой полупрозрачный проход для предметов | если владелец сочтёт важным |
| B-THEME-L | Режим темы «System» читает тёмное оформление только Windows и macOS; на Linux он всегда светлый (SOUP спрашивал Swing, это тянет AWT в клиент) | если появятся пользователи Linux |
| B-STYLES | Стили Strange Legacy GUI/HUD, Strange, Linken, Pulse и слияние их пулов функций с нашими (`Docs/STYLE_PORTS.md`, заглушки в `modules/_planned/`) | после переноса SOUP |
| B-PERF | Встроенный замер сделан (`Timings`, `-Pprofile`, см. `Docs/STYLE_PORTS.md`). Осталось: прогон на компьютере владельца с FPS до/после, неподвижная сцена для попиксельного сравнения, проход по самым дорогим элементам HUD (`Docs/perf/2026-11-16.md`). Нужен, чтобы каждую оптимизацию доказывать цифрами (`Docs/STYLE_PORTS.md`, «Производительность») | до первой оптимизации |
| B-DISCORD | Balancer SOUP влияет только на значок Discord RPC; RPC у нас нет. Нужен ли Discord RPC | решение владельца |
| B-R1 | Тест метрик `FontFace` против ширин SOUP (нужен stb в тестах; `ShapeFormat`, `ElementBounds`, `CharacterSet`, `Argb` уже покрыты) | ближайший гейт рендера |

## Отложенный код

| № | Что | Условие появления |
|---|---|---|
| B-04 | Типы настроек `DOUBLE`, `BUTTON` (`GROUP` сделан — ADR-0012) | первая функция, которой они нужны (`ADR/0003`) |
| B-05 | `ServiceRegistry.registerLazy` | первый сервис, которому нужна ленивая инициализация |
| B-08 | Fabric API | первый модуль, который его использует (`ADR/0001`). Клавиша меню его не требует: читается сырой код GLFW |

## Чтение перед фазами

B-06. Осталось прочитать; читается перед указанной фазой.

| Документ | Перед фазой |
|---|---|
| `limbo:Docs/003__RENDER_STACK.md`, `SHADER_INVENTORY.md`, `ASSET_INVENTORY.md`, `ADR/0002` | 2 |
| `legacy:Docs/Recode_Progres/002__SHADER_REGISTRATION_PLAN.md` | 2 |
| `legacy:Docs/FILE_CHECKLIST.md`, `Recode_Progres/002__FEATURE_TRANSFER_REGISTRY.md`; `limbo:Docs/PARITY_MATRIX.md` | 4 |
| `legacy:Docs/ORIGINAL_GUI_HUD_STYLE_ANALYSIS.md`, `Recode_Progres/001__GUI_THEME_1_RECODE_PLAN.md`; `limbo:Docs/PARITY_CONSTANTS.md`, `002__VISUAL_PARITY.md`, `ADR/0005-vanilla-hud-suppression.md` | 5 |
| `limbo:Docs/005__DEBUG_API.md` | 8 |
| `limbo:Docs/000__PROJECT_CONSTITUTION.md`, `001__ARCHITECTURE.md`, `AGENT_PROMPT.md`, `SESSION_BOOTSTRAP_PROMPT.md`; `legacy:Docs/003__SESSION_CODE_STERILITY_AUDIT_2026-03-08.md` | 9 |
