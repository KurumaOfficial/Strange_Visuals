# Backlog

Открытые вопросы и сознательно отложенное. Закрытый пункт удаляется, а результат переносится в
журнал фаз или в ADR.

## Решения владельца

| № | Вопрос | Почему важно |
|---|---|---|
| B-03 | **Коммит и пуш.** Claude коммитит в своей копии и отдаёт git-бандл (`kuruma-sessionNN.bundle`); когда компьютер владельца подключён к сессии, бандл кладётся в `WeTTeA_Projects` сам, иначе приходит файлом в чат. Пуш делает владелец со своего имени: `git pull ..\kuruma-sessionNN.bundle main`, затем `git push origin main`. Автоматический канал к OpenCode не строится (решение владельца) | Чтобы Claude пушил сам, нужен привязанный к Claude GitHub-аккаунт с доступом к приватному репозиторию |

## Проверки

| № | Что | Когда |
|---|---|---|
| B-BIND-MOD | Привязки с модификаторами. У эталона System привязка модуля принимает Ctrl/Shift/Alt + клавишу (пока модификатор зажат, полоса показывает «CTRL + SHIFT...»; отпущенный одиночный модификатор привязывается сам). У нас `KeyBindSetting` хранит один код. Нужно: модификаторы в настройке и конфиге, проверка в `InputDispatcher`, ввод во всех трёх стилях GUI (ADR-0026) | решение владельца |
| B-02 | Запустить `kuruma-0.1.0.jar` (три модуля) на чистом Fabric 1.21.11. Подтвердить: загрузку `kuruma`, `kuruma_api`, `kuruma_core`, `kuruma_hooks`; применение обоих миксинов; строку `Kuruma runtime ready`; появление `config/kuruma/client.json` после выхода; отсутствие ошибок при выходе | до фазы 4: миксины впервые попали в бандл и ни разу не запускались |
| B-07 | Сверить Приложение A `MASTER_PROMPT.md` с исходниками SOUP: id, типы, дефолты, диапазоны, списки опций. **`keybind` уже сверен**: одна настройка `openmenu`, дефолт `0` = `GLFW_KEY_0` | перед остальными функциями фазы 4, по каждой функции |
| B-09 | CI: `gradlew build` на Linux. Windows проверен в сессиях 3 и 4 | после пуша гейта фазы 3 |
| B-16b | **Остаток клик-GUI SOUP.** Сделано (B-16, сессия 27): рамка, рейка категорий, поиск, карточки, строки всех используемых настроек, группы и их окна, палитра, описания, перетаскивание; копирование карточки Ctrl+C/Ctrl+V (`FeatureTransfer`), раскрытые карточки между запусками (`MenuMemory`), кнопка «Домой» и домашняя страница: друзья и профили конфига (`ConfigProfiles`, ADR-0021). Осталось: значок игрока и страница статистики — ждут решений владельца по ролям и Discord (B-HUD-1, B-DISCORD) и учёта активности | по одному, со снимком рядом с SOUP |
| B-HUD-1 | Водяной знак перенесён целиком (иконка, имя с волной, роль, Split, перенос строк после 300 единиц). Осталось решение владельца: роли. SOUP брал их со своего сервера ролей и списков разработчиков/тестеров; у нас роль всегда USER со значком пользователя. Нужен ли свой источник ролей | решение владельца |
| B-VIS | **Мировые визуалы SOUP** (модуль features-visuals). Сделано: BlockHighlight, Hitboxes, ChinaHat (слой игрока `PlayerDecorations`), JumpCircles (`Jumps`, `WorldTexture`), TargetRender (Legacy, Circle, Ghosts), Trails (Trail, Tail), HitParticles (общий движок частиц `particles/`), TotemParticles (`TotemPops`), HitBubbles, AmbientParticles (светлячки, сеть с пределом связей), KillEffect (частицы, молния, звук), HandTweaks (`HandTransform`), EndCrystal (`CrystalLook`), FakePlayer, Gps (`ClientCommands`, `WorldProjection`), Trinket (`InventoryOverlays`, `GuiParticles`, ADR-0019), HandsShader (`HandPass`, `HandEffects`, ADR-0020); друзья (ADR-0018): FriendsTargetRender, приоритет TargetRender, ChinaHat и Trails на друзьях, цвет друзей в Hitboxes, убийства друзей в KillEffect. Мировые визуалы SOUP перенесены полностью | по одному, со снимком и замером `-Pprofile` |
| B-HUD-TAB | TabList сделан (подсветка друзей, `TAB_FRIEND_BACKGROUND`, `PlayerTabOverlayMixin`); подсветка и вариант System сняты в одиночном мире на синтетических записях обычного списка (ADR-0045). Внешний сервер с двумя реальными игроками ещё не проверен. Значки пользователей клиента — вместе с ролями (B-HUD-1) | проверить на сервере |
| B-HUD-TOTEM | TotemPop: прозрачность всплывающего тотема. В 1.21.11 предмет отправляется через `ItemStackRenderState.submit` без альфы; нужен свой полупрозрачный проход для предметов | если владелец сочтёт важным |
| B-THEME-L | Режим темы «System» читает тёмное оформление только Windows и macOS; на Linux он всегда светлый (SOUP спрашивал Swing, это тянет AWT в клиент) | если появятся пользователи Linux |
| B-SYSTEM | Слияние функций System по [таблице](FEATURE_POOL/system.md). Перенесены `aspectratio`, `blockhighlight`, `chathelper`, `fog`, `time` и `fakeplayer` (ADR-0029–0034). FullBright покрыт существующим `bright`. Перенесены смена стороны в `handtweaks` и эффекты `handsshader` (ADR-0035–0036). Перенесены хитбоксы (ADR-0037). Перенесены частицы удара `hitparticles` (ADR-0038). Перенесены звёзды и волны прыжка `jumpcircles` (ADR-0039). МСФ покрыта существующей `addfriend`. Перенесён визуальный вариант NoOverlay в `nofire` (ADR-0040). Перенесены фоновые частицы `ambientparticles` (ADR-0041). Перенесены настройки приватности `nameprotect` (ADR-0042). Перенесены события интерфейса `modulesounds` (ADR-0043). Перенесены взмахи System в `handtweaks` (ADR-0044). Перенесён список игроков System в `tablist` (ADR-0045). Перенесена отметка цели System в `targetrender` (ADR-0046). Перенесён след игрока в `trails` (ADR-0047). Перенесена модель рук System в `handtweaks` (ADR-0048). Перенесены координаты смерти (ADR-0049). ИтемЗсроллер пропущен как автоматизация инвентаря. Следующая строка — Зпринт (`autorun`) | по одной строке, с проверкой в игре |
| B-COSM | **Косметика в меню паузы (ESC)** — решение владельца 2026-11-16. Вся косметика живёт только там: кукла персонажа и рядом список по категориям (вокруг персонажа, шапки, питомцы и т. д.); категории и предметы будут приходить из портов других клиентов, поэтому нужен открытый контракт в `api` (категория — id, предмет — данные и рисование на кукле и в мире), меню рисует активный стиль GUI. ChinaHat переезжает из клик-GUI в категорию шапок (конфиг переносится). Других косметических функций сейчас нет. Расположение — как кукла в Strange Visuals 1.6.0 (`legacy-hud`, только кукла, без редактора): область справа — отступ от края около 1/40 ширины (не меньше 16), ширина около трети экрана (220…450), сверху около 1/12 высоты (не меньше 32), высота 220…320; кнопки меню паузы ванили остаются слева. Код Strange не переносится | после SOUP, до стилей Strange |
| B-STYLES | Стили Strange Legacy GUI/HUD, Strange, Linken, Pulse и слияние их пулов функций с нашими (`Docs/STYLE_PORTS.md`, заглушки в `modules/_planned/`) | после переноса SOUP |
| B-PERF | Встроенный замер и прогон на ПК владельца сделаны (`Timings`, `-Pprofile`, `Docs/perf/2026-11-16.md`; требования — `Docs/STYLE_PORTS.md`, «Производительность»). Контролируемый A/B на одной сцене: без HUD 609 FPS / 1.57 мс, с 9 рисующими элементами 522 FPS / 1.735 мс (**+0.165 мс, +26 КБ/кадр**), при 39 мкс в коде элементов. Осталось: оптимизировать построение вершин и вызовы GUI-прохода, повторить A/B, затем попиксельное «до/после» на неподвижной сцене; цена HandsShader на видеокарте (в облаке llvmpipe ~70 мс, ADR-0020) | до первой оптимизации |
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
