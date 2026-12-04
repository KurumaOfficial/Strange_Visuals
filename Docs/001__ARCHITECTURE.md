# 001 — Архитектура

## 1. Принцип

Каждый модуль — самостоятельный Fabric-мод со своим `fabric.mod.json`, своим пакетом и своими
ресурсами. Модули не импортируют реализации друг друга: они встречаются через контракты из `api`.
Игрок получает один файл `Strange-<version>.jar`, внутри которого модули лежат как вложенные JAR
(`META-INF/jars/`).
Имя файла и отображаемое имя бандла и модулей задаёт свойство сборки `product_name` ([ADR-0459](ADR/0459-product-name-strange-visuals.md)); id мода всегда `kuruma`.

## 2. Виды модулей и закон зависимостей

Вид модуля указывается в `modules.json` и определяет всё остальное: обязателен ли модуль, попадает
ли он только в debug-бандл и от кого он может зависеть.

| Вид | Сколько | Обязателен | Может компилироваться с | Может требовать только в рантайме |
|---|---|---|---|---|
| `api` | 1 | да | — | — |
| `render` | 1 | да | `api` | — |
| `core` | 1 | да | `api`, `render` | — |
| `hooks` | 1 | да | `api`, `render` | `core` |
| `features` | сколько угодно | нет | `api`, `render` | — |
| `gui-style` | сколько угодно | нет | `api`, `render` | `core` |
| `hud-style` | сколько угодно | нет | `api`, `render` | `core` |
| `menu-style` | сколько угодно | нет | `api`, `render` | `core` |
| `devtools` | 1 | нет, только debug | всё, кроме `devtools` | — |

Следствия:

- пакет функций не знает о стилях, стиль не знает о функциях, оба не знают о `core`;
- `core` — единственный корень композиции: он находит модули через entrypoint'ы Fabric и никогда не
  импортирует их классы;
- ни один модуль не зависит от `devtools`.

Закон хранится в коде сборки (`buildSrc/.../ModuleCatalog.kt`, `ModuleKind`) и проверяется на каждой
сборке, см. раздел 5.

## 3. Модули

Из имени модуля выводится всё остальное: проект `:modules:<имя>`, id мода `kuruma_<имя>`, пакет
`dev.kuruma.<имя>` (дефис превращается в `_` и в `.` соответственно), архив `kuruma-<имя>-<версия>.jar`.

### Существуют

| Модуль | Вид | Содержимое |
|---|---|---|
| `api` | `api` | `setting` — настройки; `feature` — функции и `FeatureProvider`; `style` — стили; `service` — `ServiceRegistry`; `runtime` — `KurumaRuntime`; `client` — тик, ввод, меню, `Overrides`/`OverrideSlots`, `ClientTheme`, `VanillaHud`; `hud` — модель HUD (ADR-0010); `start` — стартовые экраны (`StartScreenStyle`, `StartScreens`, ADR-0170); `gui` — контракты стиля GUI (с оверлеями стиля: `GuiOverlayRenderer`, `ChatBarView`, `ItemPreviewView`, `CosmeticsView`, сервис `GuiOverlays`); `anim` — `Easing`, `ColorCycles`; `client` также `WorldRender`, `PlayerDecorations`, `Cosmetics`, `Jumps`, `TotemPops`, `Sounds`, `Attacks`, `WorldProjection`, `ClientCommands`, `HandTransform`, `CrystalLook` (ADR-0015…0017), `HudOverlays`, `AvatarAnimation`, `LookCapture` (ADR-0183) |
| `render` | `render` | `dev.kuruma.render` — `Draw`, `Fonts`, `GuiTexture`, фигуры SDF, матовые панели, атласы TrueType, пулы элементов (ADR-0009, `007__RENDER.md`); GIF — `GifImage`, `GifPlayer`, текстура кадров `FrameTexture`, скруглённая картинка `Draw.roundSprite` (ADR-0171); мир — `WorldPipelines`, `WorldTexture` (ADR-0016); общие текстуры частиц и плоские частицы GUI `GuiParticles` (ADR-0019); эффекты на руке `HandEffects` (ADR-0020); общая раскладка полосы переводчика `ChatBarLayout` |
| `core` | `core` | `CompositionRoot`; `feature` — `FeatureManager`; `style` — `StyleSlot`; `config` — `ConfigService`, `ConfigSection`, выбор имени клиента (ADR-0070); `start` — `StartScreenHost`, выбор стартовых экранов (ADR-0170); `hud` — `HudHost`, независимые позиции для представлений одного типа (ADR-0071); `gui` — `GuiOverlaysImpl` (оверлеи активного стиля GUI); `client` — тик, ввод, `OverrideRegistry`, `DefaultTheme`, диспетчеры событий и мира; `perf` — `Timings`; `module` — обнаружение модулей |
| `hooks` | `hooks` | `RuntimeBridge`; миксины (полный список — `006__RUNTIME.md`, §5); встроенный пакет звуков |
| `features-client` | `features` | Client и Other без рендера: keybind, language, theme, aspectratio, nofire, nameprotect, hitsounds, handtweaks, fakeplayer, pvpsafe (ADR-0173) |
| `features-world` | `features` | fog, time, light, bright, gps |
| `features-hud` | `features` | функции категории HUD — только данные элементов; не зависит от `render` |
| `features-visuals` | `features` | мир и частицы (зависит от `render`): blockhighlight, hitboxes, chinahat, halo (ADR-0091), glint (ADR-0092), jumpcircles, targetrender, trails, hitparticles, totemparticles, hitbubbles, ambientparticles, killeffect, endcrystal, trinket (поверх инвентаря, ADR-0019), handsshader (ADR-0020), hitwaves и footprints (ADR-0086), emotes (`emote/`, ADR-0183), graffiti (`graffiti/`, ADR-0184); общие клипы костей и кривая открытия пикеров `anim/`; движок частиц `particles/` (ADR-0016) |
| `gui-style1` | `gui-style` | стиль клик-GUI 1 (`style1`; источник — SOUP, паритет B-16) |
| `gui-style2` | `gui-style` | стиль меню 2 (`style2`; Strange Legacy, ADR-0022) |
| `gui-style3` | `gui-style` | стиль меню 3 (`style3`; Strange 2.0 Beta, ADR-0069) |
| `gui-style4` | `gui-style` | стиль меню 4 (`style4`; System DLC, ADR-0027) |
| `gui-style5` | `gui-style` | стиль меню 5: раскладки `style5` (общий каталог) и `style5_panel` (Linken, ADR-0076, ADR-0079) |
| `gui-style6` | `gui-style` | стиль меню 6 (`style6`; Pulse): общий экран дока `DockMenuScreen` и строки `DockRows` в `render` (ADR-0081) |
| `gui-style7` | `gui-style` | стиль меню 7 (`style7`; Rain): экран `Style7MenuScreen` и строки `Style7Rows` в `render`, рисование стиля 7 (`Style7Look`, `Style7Blur`, `Style7Font`) там же (ADR-0083) |
| `menu-screens` | `menu-style` | стартовые экраны: главное меню, пауза и вопрос перед выходом; стиль 6 с движущимися GIF-фонами и выбором темы (ADR-0170–0172); выбор — общая настройка `theme.startscreen`, ванильные экраны — вариант |
| `hud-style1` | `hud-style` | раскладки HUD 1, 5, 6 и 7 на общих карточных рендерерах стиля 1 (ADR-0076, ADR-0082, ADR-0084); имя — по базовому стилю (ADR-0085) |
| `hud-style2` | `hud-style` | раскладки HUD `style2` (ADR-0023), `style8` и `style8_classic` (ADR-0075) |
| `hud-style4` | `hud-style` | стиль HUD 4 (`style4`; System DLC, ADR-0028) |

Номера стилей и их источники — `STYLE_PORTS.md` и ADR-0085. В коде стили называются только по
номеру; названия источников живут в отображаемых строках локализации и в `Docs/`.

Точки обнаружения и порядок запуска — `006__RUNTIME.md`.

### План

Модуль создаётся в тот момент, когда в нём появляется настоящий код. Пустых модулей-заготовок в
дереве нет и не будет: именно они в Holo RECODE выглядели как готовые темы, оставаясь пустыми.

| Модуль | Вид | Содержимое |
|---|---|---|
| HUD стиля 8 как отдельный модуль, стиль 9 | `hud-style`, `gui-style` | заметки в `modules/_planned/` и `STYLE_PORTS.md` |
| `devtools` | `devtools` | Отладочный API, только в debug-бандле |

Функции, которым нужен `render` (рисование в мире), живут в `features-visuals`; остальные — по
категориям, без зависимости от рендера.
Стили стартовых экранов (главное меню, пауза, вопрос перед выходом) живут в одном модуле вида
`menu-style` — `menu-screens`, каждый в своём пакете `styleN` (ADR-0170). Контракт — `api/start`,
выбор и хранение — `core/start/StartScreenHost`, хуки — `MinecraftMixin`, `TitleScreenMixin`,
`PauseScreenMixin`, `ScreenMixin`.

## 4. Как добавить модуль

Новый пакет функций, новый стиль клик-GUI, HUD или главного меню добавляются одинаково:

1. Строка в `modules.json`: `{ "name": "hud-neon", "kind": "hud-style" }`.
2. Папка `modules/hud-neon/` с `build.gradle.kts`:
   ```kotlin
   plugins { id("kuruma.fabric-module") }

   kurumaModule {
       displayName.set("Kuruma HUD Neon")
       description.set("...")
   }

   dependencies {
       implementation(project(path = ":modules:api", configuration = "namedElements"))
   }
   ```
   Слово `Kuruma` в начале `displayName` — кодовое имя: при сборке его заменяет `product_name`
   («Strange Visuals HUD Neon»).
3. `src/main/resources/fabric.mod.json` с плейсхолдерами `${module_id}`, `${version}`,
   `${module_name}`, `${module_description}`, `${minecraft_version}`, `${loader_version}` и блоком
   `depends`, где перечислены те же модули Strange Visuals, что и в `dependencies`.
4. Код в пакете `dev.kuruma.hud.neon`.

Остальные модули при этом не меняются. Если шаги 2–3 разойдутся между собой или с законом
зависимостей, сборка упадёт с перечнем нарушений.

Убрать необязательный модуль из бандла: `-Pmodules=<имена через запятую>` или удалить строку из
`modules.json`. Обязательный модуль убрать нельзя — сборка откажет.

Собрать мод только с выбранными стилями GUI, HUD и стартовых экранов: `-Pkuruma_styles=style6` (или `kuruma_gui_styles`, `kuruma_hud_styles`,
`kuruma_start_styles`). Модули неразрешённых стилей не попадут в jar, а реестры стилей в рантайме не примут и не применят неразрешённый номер,
даже если его модуль лежит рядом ([ADR-0365](ADR/0365-style-restricted-build.md), [ADR-0366](ADR/0366-style-policy-runtime.md)). Список стилей каждого
модуля — поле `styles` в `modules.json`.

## 5. Сборка и гейты

Логика сборки лежит в `buildSrc` и покрыта собственными тестами.

| Что | Где | Что делает |
|---|---|---|
| `kuruma.fabric-module` | `FabricModulePlugin.kt` | Единая настройка модуля: Loom, Java 21, Mojang mappings, JUnit, подстановка в `fabric.mod.json`, `-Xlint:all -Werror` |
| `verifyModule` | `ModuleGate.kt` | Три плоскости зависимостей согласованы: Gradle, `fabric.mod.json`, импорты — отдельно плоскость компиляции (`api`, `implementation`, `compileOnly`) и отдельно рантайма (`runtimeOnly`). Плюс запрещённые конструкции в исходниках |
| `kuruma.bundle` | `BundlePlugin.kt` | Собирает бандл из модулей `modules.json`, генерирует корневой `fabric.mod.json` |
| `verifyBundle` | `BundleVerifier.kt` | Корневые метаданные; список `jars` совпадает с содержимым; нет дублей классов и ресурсов между модулями; у каждого вложенного JAR есть `fabric.mod.json` и его mixin-конфиги; зависимости `kuruma_*` закрываются внутри бандла; посторонние зависимости запрещены |
| `verifyProvenance` | `VerifyProvenanceTask.kt`, `CodeProvenance.kt` | Ни один файл модуля не копия файла веток `limbo`/`legacy` (Docs/009 §2); код и шейдеры модулей не совпадают с кодом запрещённых референсов по нормализованным строкам и структуре токенов — порог, проекты и исключения с причинами в `provenance.txt` (ADR-0111) |
| `verifyStyleParity` | `StyleParity.kt` | Паритет стилей (ADR-0026, ADR-0145): каждая раскладка HUD кладёт рисовальщик на каждый тип `HudElements` и читает каждый метод каждого `*View` в том, что достигает её таблица (вызов на переменной типа представления, без комментариев); каждый стиль GUI знает каждый тип настройки; сознательные остатки — с причиной в `style-parity.txt`, устаревшая строка там тоже роняет сборку |
| `verifyModNames` | `ModNames.kt` | Правило имён (ADR-0085): в `modules/*/src/**`, `modules/*/build.gradle.kts`, `modules.json` и `style-parity.txt` нет названий других модов и клиентов — ни в путях, ни в тексте, а в файлах lang — в ключах. Слова и исключения с причинами — в `mod-names.txt`; исключение, которое больше ничего не покрывает, тоже роняет сборку |
| `buildLogicTest` | `buildSrc/src/test` | Тесты самих гейтов |

`gradlew build` запускает всё перечисленное. Debug-бандл (`Strange-<version>-debug.jar`) и
`verifyDebugBundle` появятся автоматически вместе с первым модулем вида `devtools`: пока его нет,
debug-бандл был бы копией релизного, поэтому он не собирается.

Тулчейн и причины выбора версий — в [`ADR/0001-toolchain.md`](ADR/0001-toolchain.md).
