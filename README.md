<div align="center">

# Strange Visuals

**Модульный визуальный клиент для Minecraft 1.21.11 на Fabric**

![Minecraft](https://img.shields.io/badge/Minecraft-1.21.11-62B47A?style=flat-square)
![Fabric Loader](https://img.shields.io/badge/Fabric_Loader-0.20.1-DBD0B4?style=flat-square)
![Java](https://img.shields.io/badge/Java-21-E76F00?style=flat-square)
![Mappings](https://img.shields.io/badge/mappings-Mojang-5C6BC0?style=flat-square)
![Modules](https://img.shields.io/badge/modules-20-8E7CC3?style=flat-square)

<img src="Docs/media/readme/gui-style6.jpg" width="880" alt="Меню стиля 6">

</div>

Девять дизайнов меню, девять раскладок HUD, стартовые экраны, шейдерная погода и небо, руки, косметика и
около 250 функций. Дизайн меню и HUD выбирается независимо, всё переключается на лету. Каждый модуль —
отдельный Fabric-мод, вместе они упаковываются в один `Strange-<version>.jar`.

Реализация пишется с нуля. Эталоны (чужие моды) служат только образцом поведения и вида: их код сюда не
переносится, и это проверяет сборка (гейт `verifyProvenance`).

> В коде продукт называется **Kuruma**: id мода `kuruma`, пакеты `dev.kuruma`. «Strange Visuals» — имя продукта
> ([ADR-0459](Docs/ADR/0459-product-name-strange-visuals.md)); «Strange», «Strange Legacy», «Strange 2.0» без слова
> «Visuals» в документах — эталоны.

## Содержание

- [Галерея](#галерея)
- [Быстрый старт](#быстрый-старт)
- [Запуск клиента для разработки](#запуск-клиента-для-разработки)
- [Архитектура](#архитектура)
- [Стили](#стили)
- [Гейты сборки](#гейты-сборки)
- [Структура репозитория](#структура-репозитория)
- [Как вносить изменения](#как-вносить-изменения)
- [Сборка с ограниченным набором стилей](#сборка-с-ограниченным-набором-стилей)
- [Документация](#документация)

## Галерея

### Меню

| | | |
|:---:|:---:|:---:|
| <img src="Docs/media/readme/gui-style1.jpg" width="280"><br>**Стиль 1** | <img src="Docs/media/readme/gui-style2.jpg" width="280"><br>**Стиль 2** | <img src="Docs/media/readme/gui-style3.jpg" width="280"><br>**Стиль 3** |
| <img src="Docs/media/readme/gui-style4.jpg" width="280"><br>**Стиль 4** | <img src="Docs/media/readme/gui-style5.jpg" width="280"><br>**Стиль 5** | <img src="Docs/media/readme/gui-style6.jpg" width="280"><br>**Стиль 6** |
| <img src="Docs/media/readme/gui-style7.jpg" width="280"><br>**Стиль 7** | <img src="Docs/media/readme/gui-style9.jpg" width="280"><br>**Стиль 9** | <img src="Docs/media/readme/start-style5.jpg" width="280"><br>**Стартовый экран стиля 5** |

### HUD и плееры музыки

| | | |
|:---:|:---:|:---:|
| <img src="Docs/media/readme/hud-style5.jpg" width="280"><br>**HUD стиля 5, масштаб 1,5** | <img src="Docs/media/readme/hud-style9.jpg" width="280"><br>**HUD стиля 9, радуга** | <img src="Docs/media/readme/hud-style5-tab.jpg" width="280"><br>**Свой список игроков** |

<img src="Docs/media/readme/music-players.jpg" width="880" alt="Плееры музыки шести раскладок">

Плееры шести раскладок поверх общего источника Windows SMTC ([ADR-0466](Docs/ADR/0466-reference-music-players.md)).

### Мир

| | | |
|:---:|:---:|:---:|
| <img src="Docs/media/readme/world-blizzard.jpg" width="280"><br>**Шейдерная погода: метель** | <img src="Docs/media/readme/world-autumn.jpg" width="280"><br>**Осенняя погода** | <img src="Docs/media/readme/world-halloween.jpg" width="280"><br>**Небо «Хэллоуин»** |
| <img src="Docs/media/readme/world-cosmetics.jpg" width="280"><br>**Косметика** | <img src="Docs/media/readme/world-jumpcircle.jpg" width="280"><br>**Круги прыжка** | <img src="Docs/media/readme/start-style8.jpg" width="280"><br>**Главное меню стиля 8** |

Все кадры сняты в игре; полные наборы с описанием — в [`Docs/evidence/`](Docs/evidence/).

## Быстрый старт

Нужны **JDK 21** и Git. Gradle скачивается обёрткой.

```powershell
git clone https://github.com/KurumaOfficial/Kuruma-Visuals.git
cd Kuruma-Visuals
.\gradlew.bat build
```

Результат — `build/libs/Strange-0.1.0.jar`: положите его в папку `mods` клиента с Fabric Loader 0.20.1+ для 1.21.11.
Fabric API не нужен.

| Команда | Что делает |
|---|---|
| `.\gradlew.bat build` | Компиляция, все тесты, все гейты, сборка и проверка бандла |
| `.\gradlew.bat check` | Тесты и гейты без упаковки |
| `.\gradlew.bat :modules:render:test` | Тесты одного модуля |
| `.\gradlew.bat verifyStyleParity` | Один гейт (любой из [списка](#гейты-сборки)) |
| `.\gradlew.bat bundleJar -Pmodules=api,core` | Бандл из выбранных модулей |

Предупреждения компилятора — ошибки (`-Xlint:all -Werror`). Если сборке мало памяти, добавьте
`"-Dorg.gradle.jvmargs=-Xmx4g -XX:MaxMetaspaceSize=1G"`. В Windows-консоли с кириллицей задайте
`JAVA_TOOL_OPTIONS=-Dfile.encoding=UTF-8`.

## Запуск клиента для разработки

```powershell
.\gradlew.bat :devrun:runClient
.\gradlew.bat :devrun:runClient -Pwindow=1280x720 -PquickPlay=probe -Pprofile
```

| Свойство | Что делает |
|---|---|
| `-Pwindow=1280x720` | Фиксированный размер окна: раскладка HUD и кадры сравниваются в одном размере |
| `-PquickPlay=<мир>` | Сразу входит в одиночный мир из `devrun/run/saves` — одно и то же место для каждого замера |
| `-PquickPlayServer=host:port` | То же для сервера |
| `-Pprofile` | Включает `Timings` клиента: каждые 10 секунд в лог пишется время каждой части клиента в кадре |

Меню мода открывается клавишей `0` (меняется в функции «Клавиши»). Конфиг dev-клиента —
`devrun/run/config/kuruma/`. Замеры производительности — [`Docs/perf/`](Docs/perf/).

## Архитектура

```mermaid
flowchart LR
    api["api<br><sub>контракты, виды HUD</sub>"]
    render["render<br><sub>SDF-фигуры, текст, размытие</sub>"]
    core["core<br><sub>сервисы, конфиг, HUD-хост</sub>"]
    hooks["hooks<br><sub>миксины, мост рантайма</sub>"]
    features["features-*<br><sub>функции</sub>"]
    styles["gui-style* · hud-style* · menu-screens<br><sub>дизайны</sub>"]
    render --> api
    core --> api
    core --> render
    hooks --> api
    hooks --> render
    features --> api
    styles --> api
    styles --> render
```

Стрелка — «зависит от». Функции не знают о стилях, стили — о функциях: они встречаются через виды из `api`
(`HudView`, `InfoCardView`, `MusicView`…), а связывает их `core`. Закон зависимостей проверяет гейт
`verifyModule` сразу в трёх местах: Gradle, `fabric.mod.json` и импорты
([`Docs/009__ARCHITECTURE_LAWS.md`](Docs/009__ARCHITECTURE_LAWS.md)).

| Модуль | Вид | Что внутри |
|---|---|---|
| `api` | api | Настройки, функции, стили, сервисы, виды HUD, `CachedFormat`/`IntTexts` для текста без выделений памяти |
| `render` | render | Фигуры SDF и пулы элементов, TrueType-текст, матовые панели, размытие HUD, общие рисовальщики HUD |
| `core` | core | `ServiceRegistry`, `FeatureManager`, конфиг и профили, `HudHost`, локализация, `Timings` |
| `hooks` | hooks | Миксины Minecraft и `RuntimeBridge` — единственная граница с кодом игры |
| `features-client` | features | Тема, клавиши, руки и клипы рук, косметика, клиентские функции |
| `features-world` | features | Время и шейдерная погода, небо, метки и GPS |
| `features-hud` | features | Элементы HUD: музыка, метрики, график, падение, список модулей… |
| `features-visuals` | features | Визуальные эффекты в мире: следы, эффекты убийства, метки |
| `gui-style1` … `gui-style9` | gui-style | Дизайны меню (`gui-style8` нет: у стиля 8 только HUD и стартовые экраны) |
| `menu-screens` | menu-style | Стартовые экраны стилей 2, 5, 6, 7, 8 |
| `hud-style1` | hud-style | Раскладки HUD 1, 5, 6, 7, 9 |
| `hud-style2` | hud-style | Раскладки HUD 2, 8, 8 classic |
| `hud-style4` | hud-style | Раскладка HUD 4 |

Состав задаёт один файл — [`modules.json`](modules.json). Подробнее: модули и бандл —
[`001`](Docs/001__ARCHITECTURE.md), настройки — [`002`](Docs/002__SETTINGS.md), функции — [`003`](Docs/003__FEATURES.md),
конфиг — [`004`](Docs/004__CONFIG.md), стили — [`005`](Docs/005__STYLES.md), рантайм и потоки — [`006`](Docs/006__RUNTIME.md),
рендер — [`007`](Docs/007__RENDER.md).

## Стили

| № | В игре | Эталон | Меню | HUD | Стартовый экран |
|:---:|---|---|---|---|:---:|
| 1 | Компакт / Compact | SOUP | `style1` | `style1` | |
| 2 | Аметист / Amethyst | Strange Legacy | `style2`, `style2_new` | `style2` | ✓ |
| 3 | Капсула / Capsule | Strange 2.0 Beta | `style3` | | |
| 4 | Графит / Graphite | System | `style4` | `style4` | |
| 5 | Малахит / Malachite | Linken | `style5`, `style5_panel` | `style5` | ✓ |
| 6 | Сумрак / Dusk | Pulse | `style6` | `style6` | ✓ |
| 7 | Обсидиан / Obsidian | Rain | `style7` | `style7` | ✓ |
| 8 | Кварц / Quartz | Strange 2.0 | | `style8`, `style8_classic` | ✓ |
| 9 | Лаванда / Lavender | Mio | `style9` | `style9` | |

В коде стили называются только номерами ([ADR-0085](Docs/ADR/0085-numbered-style-names.md)), игрок видит
свои названия из столбца «В игре» ([ADR-0481](Docs/ADR/0481-own-style-names-for-the-player.md)): названий
чужих модов нет ни в исходниках, ни в текстах игры, это проверяет гейт `verifyModNames`. Покрытие каждого эталона —
[`Docs/REFERENCE_STATUS.md`](Docs/REFERENCE_STATUS.md) и [`Docs/TRANSFER_QUEUE.md`](Docs/TRANSFER_QUEUE.md).

## Гейты сборки

`build` и `check` запускают всё сразу; любой гейт можно вызвать отдельно.

| Гейт | Что проверяет |
|---|---|
| `verifyModule` | Зависимости модуля совпадают в Gradle, `fabric.mod.json` и импортах; миксины из `*.mixins.json` есть в исходниках; нет `TODO`/`FIXME` |
| `verifyBundle` | Метаданные бандла, список вложенных jar, нет дублей классов и ресурсов |
| `verifyProvenance` | Ни один файл не повторяет код запрещённых веток и эталонов (исключения — в [`provenance.txt`](provenance.txt)) |
| `verifyStyleParity` | Каждая раскладка HUD рисует каждый элемент и читает каждый метод вида — или причина записана в [`style-parity.txt`](style-parity.txt) |
| `verifyModNames` | В исходниках нет названий других модов и клиентов |
| `verifyStyleCatalog`, `verifyStyleSample` | Каталог стилей цел; сборка «только стиль 6» не несёт ничего от остальных |
| `buildLogicTest` | Тесты самих гейтов (`buildSrc`) |

CI ([`.github/workflows/build.yml`](.github/workflows/build.yml)) гоняет полный `build` на каждый пуш в `main`
и `agent/**` и на каждый pull request; jar выкладывается артефактом.

## Структура репозитория

```text
├── modules/            20 модулей: api, render, core, hooks, features-*, gui-style*, hud-style*, menu-screens
├── buildSrc/           плагины сборки и гейты (Kotlin) с тестами
├── devrun/             dev-клиент: runClient, миры для замеров, конфиг
├── tools/              генераторы ассетов (шрифты, иконки, эмодзи, косметика), помощник медиа, сверки
├── Docs/
│   ├── 000…009         правила, архитектура, настройки, функции, конфиг, стили, рантайм, рендер, законы
│   ├── ADR/            решения, по одному на файл (≈ 470)
│   ├── Fix/            баги: симптом, причина, исправление, проверка
│   ├── evidence/       кадры из игры по датам
│   ├── media/readme/   кадры этого README
│   ├── perf/           замеры производительности
│   ├── audit/          аудиты (производительность, проверки в игре)
│   └── Progress/       журнал фаз
├── modules.json        состав бандла
├── style-parity.txt    осознанные расхождения раскладок с причинами
└── provenance.txt      разрешённые совпадения для гейта происхождения
```

## Как вносить изменения

Коротко — ниже, полностью — в [`CONTRIBUTING.md`](CONTRIBUTING.md).

1. Ветка от `main`: `agent/<тема>` или `feature/<тема>`. В `main` — через merge после зелёного `build`.
2. Код в горячем пути не выделяет память в каждом кадре ([ADR-0323](Docs/ADR/0323-hot-path-rules.md)):
   строки пересобираются при смене данных, временные объекты переиспользуются.
3. Документ меняется в том же коммите, что и код. Решение — новый ADR, баг — файл в `Docs/Fix/`.
4. «Готово» пишется только после проверки в игре; кадры кладутся в `Docs/evidence/<дата>/`.
5. Ветки `legacy` и `limbo` не удаляются и не переписываются.

## Сборка с ограниченным набором стилей

Можно собрать мод только с выбранными стилями — другие не выбрать ни в меню, ни клавишами, ни старым конфигом
([ADR-0365](Docs/ADR/0365-style-restricted-build.md), [ADR-0366](Docs/ADR/0366-style-policy-runtime.md)):

```powershell
.\gradlew.bat build -Pkuruma_styles=style6                                          # только стиль 6
.\gradlew.bat build -Pkuruma_gui_styles=style6,style1 -Pkuruma_hud_styles=style6    # два меню, один HUD
.\gradlew.bat build -Pkuruma_gui_styles=style4 -Pkuruma_hud_styles=style4 -Pkuruma_start_styles=style5
```

- `kuruma_gui_styles`, `kuruma_hud_styles`, `kuruma_start_styles` — списки через запятую (`-P` или `gradle.properties`);
  `kuruma_styles` — один список для всех трёх. Пусто — все стили. Первый в списке — стиль по умолчанию.
- Номер открывает все раскладки стиля (`style2` → `style2` и `style2_new`); модули без разрешённых стилей в jar не попадают.
- Опечатка в номере — ошибка сборки. Это ограничение сборки, а не защита от декомпиляции (ADR-0366).

Имя продукта и файла задают `product_name` и `product_jar`:
`.\gradlew.bat build -Pproduct_name="Kuruma Visuals" -Pproduct_jar=kuruma` → `kuruma-0.1.0.jar`.
Своё имя клиента в меню и водяном знаке — `config/kuruma/client-names.json`
([ADR-0070](Docs/ADR/0070-client-display-name.md)). MCP-сервер для настроек видео — [`Docs/MCP.md`](Docs/MCP.md).

## Документация

| С чего начать | |
|---|---|
| [`Docs/README.md`](Docs/README.md) | Карта документации и правила её ведения |
| [`Docs/HANDOFF_2026-12-05.md`](Docs/HANDOFF_2026-12-05.md) | Свежая передача: что сделано, что осталось |
| [`Docs/009__ARCHITECTURE_LAWS.md`](Docs/009__ARCHITECTURE_LAWS.md) | Законы архитектуры — при расхождении действует этот документ |
| [`Docs/ADR/`](Docs/ADR/) | Почему сделано так, а не иначе |
| [`Docs/Progress/000__PHASE_LOG.md`](Docs/Progress/000__PHASE_LOG.md) | Журнал фаз с командами проверки |
| [`MASTER_PROMPT.md`](MASTER_PROMPT.md) | Исходное ТЗ; отступления от него — в ADR |

### Ветки

| Ветка | Содержимое |
|---|---|
| `main` | Рабочая ветка реализации |
| `agent/*` | Срезы работы; сливаются в `main` после зелёного `build` |
| `codex/references`, `codex/references-next` | Снимки эталонов и визуальные материалы для сверки |
| `limbo` (`90244af`) | Прежняя попытка на 1.21.11 — только для чтения |
| `legacy` (`aa3217d`) | Holo RECODE 1.21.4 — только для чтения |

Сторонние ассеты (шрифты, иконки) и их лицензии — [`Docs/THIRD_PARTY_NOTICES.md`](Docs/THIRD_PARTY_NOTICES.md).
