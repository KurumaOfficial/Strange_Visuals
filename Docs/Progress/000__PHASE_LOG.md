# Журнал фаз

Фазы — по `MASTER_PROMPT.md` §23 с поправками из `ADR/0002`. В журнал попадает только то, что
проверено; рядом указано, чем.

## Сводка

| Фаза | Содержание | Статус |
|---|---|---|
| 0 | Репозиторий и тулчейн | гейт пройден, кроме запуска в игре |
| 1 | API, настройки, конфиг | гейт пройден |
| 2 | Рендер | собран: пайплайны, SDF, текст, батчи; ждёт проверки в игре |
| 3 | Жизненный цикл `core`, `hooks` | гейт пройден, кроме запуска в игре |
| 4 | Функции | не начата |
| 5 | Стиль GUI и стиль HUD по SOUP | не начата |
| 6+ | Переключение стилей, главное меню, devtools, приёмка | не начаты |

## 2026-11-15 — сессия 1

### Прочитано

Полностью, построчно:

- `MASTER_PROMPT.md` — все 4543 строки, включая приложения A–D; `README.md` репозитория.
- Holo RECODE: `README.md`, `PROMPT_GUIDE.md`, `Fix/001`, `Fix/002`, `Fix/004`,
  `000__STERILITY_AUDIT_BRIEF.md`.
- `limbo`: `004__STYLE_AND_MENU_GAP_AUDIT.md`, `ADR/0001`, `ADR/0003`, `ADR/0004`.
- SOUP: `LICENSE`, `build.gradle`, `gradle.properties`, состав каталога функций.

Частично (оглавление и разделы, относящиеся к архитектуре):

- Holo RECODE: `Fix/000`, `Fix/003`; `limbo`: `000__PROJECT_CONSTITUTION.md`, `001__ARCHITECTURE.md`.

Не прочитано — документы более поздних фаз, перечислены в `BACKLOG.md`, пункт B-06.

### Чеклист доступа (`MASTER_PROMPT.md` §0.0.9)

| Пункт | Результат |
|---|---|
| `origin` = `KurumaOfficial/Kuruma-Visuals` | да, по `.git/config` |
| `origin/limbo` = `90244af`, `origin/legacy` = `aa3217d` | да, по локальным ref'ам |
| Ветки доступны для `fetch` | не проверено: из рабочей среды нет доступа к GitHub-аккаунту |
| `limbo:Docs/`, `legacy:Docs/` читаются | да, извлечены из локального `.git` |
| `limbo:tests/golden/` | не проверялось, нужно к фазе 5 |
| `_soup_ref/soup-visuals-beta-3.0.0-master` | да |
| Java 21, Gradle 9.8.1, доступ к Maven | да |
| Второй монитор, тест без звука, debug-токен | относится к запуску игры; не проверялось |

### Фаза 0 — сделано

- Gradle-проект, wrapper Gradle 9.8.1 с контрольной суммой.
- `buildSrc`: плагины `kuruma.fabric-module` и `kuruma.bundle`, каталог модулей, гейты
  `verifyModule` и `verifyBundle`, тесты гейтов.
- Модули `api` и `core`; бандл `kuruma-0.1.0.jar` с двумя вложенными модулями.

### Фаза 1 — сделано

- `dev.kuruma.api.setting`: область `Settings`, 10 типов настроек, `MultiColor`, `MultiSelect`,
  `SelectOption`.
- `dev.kuruma.api.service.ServiceRegistry` и `dev.kuruma.core.service.DefaultServiceRegistry`.

Осталось в фазе 1: контракты функций, тем, HUD, стилей и главного меню; сервис конфига (схема,
атомарная запись, поток ввода-вывода, миграция, профили).

### Чем проверено

| Проверка | Результат |
|---|---|
| `gradlew clean build` | `BUILD SUCCESSFUL`; компиляция с `-Xlint:all -Werror` без предупреждений |
| Тесты | 48, все зелёные: 20 логики сборки, 22 настроек, 6 реестра сервисов |
| `verifyModule` для `api` и `core` | пройдено |
| `verifyBundle` | «kuruma-0.1.0.jar: 2 nested modules verified» |
| Проба гейта: `TODO` в исходнике и неверный id в `depends` модуля `core` | `verifyModule` упал с тремя нарушениями; правки отменены |
| `gradlew bundleJar -Pmodules=api` | отказ: «cannot remove required modules: core» |

### Не проверено

- **Запуск в игре.** В среде сборки нет клиента Minecraft. Бандл нужно положить в `mods` чистого
  Fabric 1.21.11 и убедиться, что Loader загрузил `kuruma`, `kuruma_api`, `kuruma_core`. Модули пока
  ничего не делают в игре — это только проверка упаковки. Пункт B-02.
- **Сборка на Windows.** Сборка выполнялась на Linux. `gradlew.bat` сгенерирован штатно, но не
  запускался.

### Замечания по окружению

Maven Central во время сессии отвечал `429 Too Many Requests` на адрес среды сборки. Сборка там шла
через официальное зеркало Google, подключённое init-скриптом вне репозитория. Файлы проекта не
менялись и используют стандартные репозитории.

### Коммит

Файлы записаны в рабочую папку. Коммит и пуш не выполнены: см. `BACKLOG.md`, пункт B-03.

## 2026-11-15 — сессия 2

### Решения владельца

- Ассеты SOUP переносить можно. Записано в `000__PROJECT_RULES.md` §2.
- Проект лежит в корне репозитория, а не во вложенной папке `kuruma/`. `ADR/0002` исправлен, файлы
  перенесены; старую папку `kuruma/` на компьютере нужно удалить перед коммитом.
- Пуш — через OpenCode владельца.

### Референсы в рабочей среде Claude

| Референс | Состояние |
|---|---|
| SOUP 3.0.0-beta | полностью: клон публичного репозитория, коммит `e05a533`, 571 файл |
| `legacy` (`aa3217d`) | полностью |
| `limbo` (`90244af`) | полностью: 1215 файлов, из них 241 эталонный снимок в `tests/golden`; получена бандлом от владельца |

### Фаза 1 — сделано

- `dev.kuruma.core.config.SettingCodec`: JSON-форма всех десяти типов настроек, разбор с тремя
  исходами (`APPLIED`, `REPAIRED`, `REJECTED`). Описание — `002__SETTINGS.md` §4.

- `dev.kuruma.api.feature`: `Feature`, `FeatureCategory`, `FeatureCatalog`, `FeatureRegistry`,
  `FeatureListener`; `dev.kuruma.core.feature.FeatureManager` — две фазы, изоляция сбоев, привязки
  клавиш. Описание — `003__FEATURES.md`, отступления от ТЗ — `ADR/0004`.

- `dev.kuruma.core.config`: `ConfigService` (файл `client.json`, загрузка с откатом к дефолтам,
  сохранение чужих ключей, миграция с версии 1, отложенная запись), `AtomicFiles`. Описание —
  `004__CONFIG.md`.
- `dev.kuruma.api.style` и `dev.kuruma.core.style.StyleSlot`: регистрация стилей поверхности, выбор
  активного, сохранение выбора в конфиге. Описание — `005__STYLES.md`, отступления от ТЗ —
  `ADR/0005`.

### Гейт фазы 1

Контракты и реализации настроек, функций, выбора стиля, реестра сервисов и конфига готовы и
покрыты тестами; в `api` нет рендера, файлового ввода-вывода и реализаций сервисов.

Из списка фазы 1 в ТЗ сознательно перенесено:

| Что | Куда | Почему |
|---|---|---|
| Контракты поведения стилей GUI, HUD и главного меню | фазы 5–7 | Зависят от рендера и модели элементов HUD; без потребителя были бы догадкой |
| `KurumaRuntime` и точки входа модулей | фаза 3 | Их единственные потребители — корень композиции и `hooks` |
| Профили конфигов, друзья, активность | фаза 5 | Это данные страниц Home и Stats клик-GUI |

### Чем проверено

`gradlew clean build` из корня репозитория — `BUILD SUCCESSFUL`. Тестов 87, все зелёные: 20 логики
сборки, 22 настроек, 6 реестра сервисов, 6 кодека, 10 менеджера функций, 3 атомарной записи,
13 сервиса конфига, 7 выбора стиля.

### Коммиты

- `2f62ef3` — фундамент, перенос в корень, кодек. Запушен владельцем через OpenCode.

## 2026-11-15 — сессия 3

### Прочитано

- `Docs/README.md`, `000__PROJECT_RULES.md`, `001__ARCHITECTURE.md`, `002__SETTINGS.md`,
  `003__FEATURES.md`, `004__CONFIG.md`, `005__STYLES.md`, `BACKLOG.md`, `Progress/000__PHASE_LOG.md`,
  все пять ADR — целиком.
- `MASTER_PROMPT.md`: §4 (архитектура и entrypoints), §5 (жизненный цикл), §16 (hooks и миксины),
  §23 (фазы), Приложение A для F002 (`keybind.openmenu` = 0).
- `legacy:Fix/000__ARCH_AUDIT_PROGRESS.md` — граф зависимостей и раздел о «тупых fallback»;
  `legacy:Fix/003__DEV_GUI_OPTIONAL_MODULE_FIX.md` — почему клавиша меню принадлежит `hooks`, а
  экран открывается сервисом ядра; `legacy:Docs/002__CODE_STERILITY_AUDIT.md` — разделы findings,
  dead code и разрешённых placeholder'ов.
- SOUP: `mixins/KeyboardMixin`, `features/modules/client/KeyBind` — поведение клавиши меню;
  `padej/soup/core/Main` — порядок запуска.
- Сигнатуры 1.21.11 сверены по intermediary-JAR: `KeyboardHandler.method_1466`, `class_11908`,
  `Minecraft.method_1574`, `class_310.field_1755`, `Window.method_4490`.

Не прочитаны и перенесены: `limbo:Docs/ADR/0005` (подавление ванильного HUD) — фаза 5,
`limbo:Docs/005__DEBUG_API.md` — фаза 8, `limbo:Docs/000__PROJECT_CONSTITUTION.md`,
`001__ARCHITECTURE.md`, `AGENT_PROMPT.md`, `SESSION_BOOTSTRAP_PROMPT.md` и
`legacy:Docs/003__SESSION_CODE_STERILITY_AUDIT_2026-03-08.md` — фаза 9; список обновлён в
`BACKLOG.md`. Их выводы уже перенесены в гейты сборки и в `ADR/0002`.

### Фаза 3 — сделано

Запуск и завершение клиента, обнаружение модулей, граница с ваниллой. Порядок шагов и причины —
`006__RUNTIME.md`, отступления от ТЗ — `ADR/0006`.

- `api`: `KurumaRuntime` (`publish` / `markReady` / `isReady` / `services` / `clear`),
  `ClientTick`, `ClientInput`, `MenuService`, `FeatureProvider` с ключом entrypoint.
- `core`: `KurumaCore` (точка входа Fabric) и `CompositionRoot` — весь порядок запуска и
  завершения; `ModuleSource` / `FabricModuleSource` — обнаружение модулей; `ClientTicker` и
  `InputDispatcher` — тик и разбор нажатия.
- `hooks`: новый обязательный модуль. Два миксина (`Minecraft.tick`, `KeyboardHandler.keyPress`) и
  `RuntimeBridge` — единственный переход из ванили в runtime. Точки входа `client` у модуля пока
  нет: миксинам она не нужна, а пустой инициализатор был бы заглушкой.
- `modules.json` и корневой бандл: три модуля вместо двух.

### Что теперь работает в игре

- `config/kuruma/client.json` создаётся при первом сохранении и переживает перезапуск.
- Клиентский тик доходит до функций и до отложенной записи конфига.
- Нажатие клавиши `0` распознаётся как клавиша меню и доходит до ядра. Экрана ещё нет (фаза 5),
  поэтому нажатие не потребляется: в лог уходит одна строка DEBUG, ванильное действие клавиши
  сохраняется.

### Чем проверено

| Проверка | Результат |
|---|---|
| `gradlew build` на Windows, JDK 21 | `BUILD SUCCESSFUL` |
| Тесты | 99, все зелёные: 20 логики сборки, 22 настроек, 3 `KurumaRuntime`, 6 реестра сервисов, 6 кодека, 3 атомарной записи, 13 сервиса конфига, 7 выбора стиля, 10 менеджера функций, 3 разбора ввода, 6 корня композиции |
| `verifyModule` для `api`, `core`, `hooks` | пройдено |
| `verifyBundle` | «kuruma-0.1.0.jar: 3 nested modules verified» |
| Маппинги миксинов | `MinecraftMixin` → `class_310.method_1574`, `KeyboardHandlerMixin` → `class_309.method_1466(JILnet/minecraft/class_11908;)V`; обе сигнатуры сверены с intermediary-JAR 1.21.11 |

### Не проверено

- **Запуск в игре.** Ни клиента, ни Fabric в среде сборки нет. Нужно проверить: загрузку трёх
  модов, применение обоих миксинов, строку `Kuruma runtime ready` в логе, создание
  `config/kuruma/client.json` после выхода и отсутствие ошибок при выходе. Пункт B-02.
- **Поведение клавиши меню** при открытом экране и в меню паузы — только чтением кода.

### Замечания

- Ветки `limbo` и `legacy` уже полные в локальном репозитории: 1215 и 695 файлов, из них 241
  эталонный снимок в `tests/golden`. Бандл `kuruma-all.bundle` не понадобился, пункт B-10 закрыт.
- Сборка на Windows прошла; CI на Linux остаётся открытым (B-09).
- Найден и исправлен баг завершения: запись конфига после остановки потока ввода-вывода —
  `Fix/002`.

### Коммит

Запушено: `feat: composition root, runtime accessor and hooks module, phase 3 gate`.

## 2026-11-15 — сессия 4

### Фаза 2 — сделано

Модуль `render` лежал в рабочей папке с 2026-11-14 незакоммиченным и частично несобранным; в этой
сессии он введён в сборку, сведён с `api` и `hooks`, покрыт гейтами и документацией. Подробности —
`007__RENDER.md`, решения — `ADR/0007`.

- `api`: контракт `dev.kuruma.api.render.GuiRenderBridge` и ключ entrypoint `kuruma:gui_render_bridge`.
- `render`: новый обязательный модуль — пайплайны, SDF-панели, дуги, обводки, градиенты, сплошные
  квады, батчи, `GuiCanvas`, атласы и метрики текста; собственный access widener на
  `RenderType.create`.
- `hooks`: `GuiRenderBridgeImpl` (через `GuiGraphicsAccessor` и AW на `scissorStack`), запись в
  entrypoint `kuruma:gui_render_bridge`; миксинов три, включая аксессор.
- `core`: корень находит мост, регистрирует его сервисом и отдаёт `KurumaRender`; клиентский тик
  греет пайплайны один раз.
- `modules.json` и бандл: четыре модуля.

### Чем проверено

| Проверка | Результат |
|---|---|
| `gradlew build` на Windows, JDK 21 | `BUILD SUCCESSFUL` |
| Тесты | 139, все зелёные; 40 из них — тесты `render` (пайплайны, геометрия SDF, батчи, границы, палитра, метрики шрифта) |
| `verifyModule` для четырёх модулей | пройдено |
| `verifyBundle` | «kuruma-0.1.0.jar: 4 nested modules verified» |
| `validateAccessWidener` | оба AW корректны |

### Не проверено

- **Компиляция шейдеров и прогрев на реальном клиенте.** В среде сборки нет GPU-контекста.
  Проверка — строка `Render ready: N usable pipeline(s), 0 degraded` в логе и отсутствие ERROR про
  пайплайны. Пункт B-14.
- **Видимая проверка примитивов.** До первого экрана (фаза 5) рисовать некуда: GUI-поверхности ещё
  нет. Снимки и попиксельная сверка — вместе со стилем GUI.

### Замечания

- Генератор атласов, которым получены `assets/kuruma/fonts/*`, в репозитории отсутствует — B-13.
  Гарнитура и лицензия зафиксированы в `THIRD_PARTY_NOTICES.md`.
- Пайплайны, у которых пока нет потребителя (частицы, ленты, текстуры мира), не объявлялись: они
  появятся вместе с функциями, которым нужны (`ADR/0007`).

## 2026-11-15 — сессия 5

### Первый запуск в живом клиенте

`gradlew :modules:core:runClient` на настоящем Minecraft 1.21.11 (Fabric Loader 0.20.1, JDK 21),
окно вынесено на второй монитор, звук выключен (`run/options.txt`).

Подтверждено логом и файлами, а не рассуждением:

| Что | Доказательство |
|---|---|
| Моды загружаются | `Loading 7 mods: … kuruma_api 0.1.0, kuruma_core 0.1.0, kuruma_render 0.1.0` |
| Runtime готов | `Kuruma runtime ready: 0 features from 0 modules`, `Active styles: gui 'none', hud 'none'` |
| Отсутствие моста обрабатывается видимо и без падения | `ERROR kuruma/core: No GUI render bridge is installed; the Kuruma GUI cannot draw` — и клиент продолжил работу |
| Конфиг пишется на выходе | `run/config/kuruma/client.json`: `{"schemaVersion": 2, "features": {}}` |
| Завершение вызывается | `kuruma-shutdown: Kuruma runtime stopping` |

### Гейт сборки: две плоскости зависимостей

`verifyModule` больше не смешивает компиляцию и рантайм: `api`/`implementation`/`compileOnly`
проверяются законом компиляции, `runtimeOnly` — законом рантайма (`ModuleKind.runtimeOnlyTargets`),
а `fabric.mod.json` обязан объявить обе плоскости. Импортировать рантайм-зависимость по-прежнему
нельзя. Покрыто тестами `ModuleGateTest` (+3 сценария: законный `runtimeOnly`, нарушение закона,
отсутствие записи в метаданных, запрет импорта).

### Не проверено и почему

- **Миксины `hooks` и прогрев пайплайнов.** `runClient` одного модуля не поднимает рантайм-соседей:
  `core` не видит `hooks`, поэтому тика нет и прогрев не вызывается. Нужен отдельный запуск всего
  стека — задача B-15. Попытка сделать проект `devrun` упёрлась в резолв Loom-плагина из
  `plugins {}` и откатана, чтобы не тащить в репозиторий нерабочую сборку.

## 2026-11-15 — сессия 6

### Полный стек в живом клиенте

Задача B-15 закрыта: `devrun` — отдельный проект (`kuruma.devrun` в `buildSrc`), который ставит
Loom, кладёт на класс-путь все четыре модуля и запускает `:devrun:runClient`. Не модуль, в
`modules.json` и бандл не входит.

Первый же запуск нашёл два настоящих бага (`Fix/003`): без явного `ShaderSource` движок не находит
шейдеры собственных пайплайнов, а ресурс-менеджер в dev-окружении их вообще не видит. После
исправления:

```text
Kuruma GUI render bridge installed
Kuruma runtime ready: 0 features from 0 modules
Kuruma render pipelines warmed up: gui_solid, sdf_panel, gui_text, gui_invert, sdf_arc,
gui_textured_additive, gui_textured_screen, particle_additive, particle_additive_overlay,
particle_smoke, trail_ribbon, target_circle_band
```

| Проверка | Результат |
|---|---|
| Четыре мода в дев-клиенте | `kuruma_api`, `kuruma_core`, `kuruma_hooks`, `kuruma_render` |
| Миксины `hooks` | применились, ошибок Mixin в логе нет |
| Мост | `Kuruma GUI render bridge installed` |
| Все 12 пайплайнов | скомпилированы GPU, ни одного `degraded` |
| Завершение | `kuruma-shutdown: Kuruma runtime stopping` |

Не проверено: видимая геометрия (первый экран — фаза 5) и замеры кадра (нет поверхности для
рисования; профилировать пока нечего).

## 2026-11-15 — сессия 7

### Фаза 4 начата: модуль `features-client` и функция `keybind`

- Новый модуль `features-client` (вид `features`), первый провайдер через entrypoint
  `kuruma:features`, первая функция `KeyBindFeature` (`openmenu`, по умолчанию `GLFW_KEY_0`,
  `alwaysEnabled`, без привязки).
- `Feature.setting(id)` — первый потребитель появился: ядру нужна одна известная настройка.
- `InputDispatcher` больше не хардкодит клавишу: читает её из функции, кеширует ссылку на настройку
  при первом нажатии (после заморозки регистрация невозможна), при отсутствии функции/настройки
  или не назначенной клавише работает `GLFW_KEY_0`. Нажатие по-прежнему не потребляется, пока нет
  поверхности меню.
- Тесты `InputDispatcherTest` — 7 сценариев: своя клавиша, unbound, отсутствие функции, чужой тип
  настройки с тем же id, отсутствие меню, посторонние клавиши.

### Проверено в живом клиенте

| Что | Доказательство |
|---|---|
| Модуль функций найден | `Loading … kuruma_features_client 0.1.0` |
| Функция зарегистрирована и включена | `Kuruma runtime ready: 1 features from 1 modules` |
| Настройка попала в конфиг по схеме | `"keybind": { "settings": { "openmenu": 48 } }`, без `enabled` и `bind` |
| Рендер не сломался | все 12 пайплайнов снова скомпилированы |

Тестов 146, все зелёные; бандл — 5 вложенных модулей.

### Не проверено

- Само нажатие клавиши в игре (нужен ввод в окно) и открытие меню — поверхности ещё нет.
- Остальные 48 функций: каталог Приложения A не сверен с SOUP (B-07).

### Коммит

`feat: features-client module with the keybind feature`

### Коммит

`fix: separate compile and runtime dependency planes in the module gate`.

