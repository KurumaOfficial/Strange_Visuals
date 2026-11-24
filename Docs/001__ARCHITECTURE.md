# 001 — Архитектура

## 1. Принцип

Каждый модуль — самостоятельный Fabric-мод со своим `fabric.mod.json`, своим пакетом и своими
ресурсами. Модули не импортируют реализации друг друга: они встречаются через контракты из `api`.
Игрок получает один файл `kuruma-<version>.jar`, внутри которого модули лежат как вложенные JAR
(`META-INF/jars/`).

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
| `api` | `api` | `setting` — настройки; `feature` — функции и `FeatureProvider`; `style` — стили; `service` — `ServiceRegistry`; `runtime` — `KurumaRuntime`; `client` — тик, ввод, меню, `Overrides`/`OverrideSlots`, `ClientTheme`, `VanillaHud`; `hud` — модель HUD (ADR-0010); `gui` — контракты стиля GUI (с оверлеями стиля: `GuiOverlayRenderer`, `ChatBarView`, `ItemPreviewView`, `CosmeticsView`, сервис `GuiOverlays`); `anim` — `Easing`, `ColorCycles`; `client` также `WorldRender`, `PlayerDecorations`, `Cosmetics`, `Jumps`, `TotemPops`, `Sounds`, `Attacks`, `WorldProjection`, `ClientCommands`, `HandTransform`, `CrystalLook` (ADR-0015…0017) |
| `render` | `render` | `dev.kuruma.render` — `Draw`, `Fonts`, `GuiTexture`, фигуры SDF, матовые панели, атласы TrueType, пулы элементов (ADR-0009, `007__RENDER.md`); мир — `WorldPipelines`, `WorldTexture` (ADR-0016); общие текстуры частиц и плоские частицы GUI `GuiParticles` (ADR-0019); эффекты на руке `HandEffects` (ADR-0020); общая раскладка полосы переводчика `ChatBarLayout` |
| `core` | `core` | `CompositionRoot`; `feature` — `FeatureManager`; `style` — `StyleSlot`; `config` — `ConfigService`, `ConfigSection`, выбор имени клиента (ADR-0070); `hud` — `HudHost`, независимые позиции для представлений одного типа (ADR-0071); `gui` — `GuiOverlaysImpl` (оверлеи активного стиля GUI); `client` — тик, ввод, `OverrideRegistry`, `DefaultTheme`, диспетчеры событий и мира; `perf` — `Timings`; `module` — обнаружение модулей |
| `hooks` | `hooks` | `RuntimeBridge`; миксины (полный список — `006__RUNTIME.md`, §5); встроенный пакет звуков |
| `features-client` | `features` | Client и Other без рендера: keybind, language, theme, aspectratio, nofire, nameprotect, hitsounds, handtweaks, fakeplayer |
| `features-world` | `features` | fog, time, light, bright, gps |
| `features-hud` | `features` | функции категории HUD — только данные элементов; не зависит от `render` |
| `features-visuals` | `features` | мир и частицы (зависит от `render`): blockhighlight, hitboxes, chinahat, jumpcircles, targetrender, trails, hitparticles, totemparticles, hitbubbles, ambientparticles, killeffect, endcrystal, trinket (поверх инвентаря, ADR-0019), handsshader (ADR-0020); движок частиц `particles/` (ADR-0016) |
| `gui-soup` | `gui-style` | стиль клик-GUI `soup` (паритет с SOUP — B-16) |
| `gui-strange-legacy` | `gui-style` | стиль меню `strange_legacy` (Strange Legacy GUI, ADR-0022) |
| `gui-strange-beta` | `gui-style` | стиль меню `strange_beta` (Strange 2.0 Beta, ADR-0069) |
| `gui-linken` | `gui-style` | Linken ClickGUI с общим каталогом и независимым пресетом (ADR-0076) |
| `gui-pulse` | `gui-style` | меню Pulse Visuals: общий экран дока `DockMenuScreen` и строки `DockRows` в `render` (ADR-0081) |
| `gui-rain` | `gui-style` | меню Rain Visuals: общий экран `RainMenuScreen` и строки `RainRows` в `render`, рисование Rain (`RainLook`, `RainBlur`, `RainFont`) там же (ADR-0083) |
| `hud-soup` | `hud-style` | раскладки SOUP, Linken, Pulse и Rain с общими представлениями (ADR-0076, ADR-0082, ADR-0084) |
| `hud-strange-legacy` | `hud-style` | раскладки HUD `strange_legacy` (ADR-0023), `strange_2` и `strange_classic` (ADR-0075) |
| `gui-system` | `gui-style` | стиль меню `system` (System DLC by DENTO, ADR-0027) |
| `hud-system` | `hud-style` | стиль HUD `system` (System DLC by DENTO, ADR-0028) |

Точки обнаружения и порядок запуска — `006__RUNTIME.md`.

### План

Модуль создаётся в тот момент, когда в нём появляется настоящий код. Пустых модулей-заготовок в
дереве нет и не будет: именно они в Holo RECODE выглядели как готовые темы, оставаясь пустыми.

| Модуль | Вид | Содержимое |
|---|---|---|
| `gui-pulse`, `hud-pulse` | `gui-style`, `hud-style` | заготовки описаны в `modules/_planned/` и `STYLE_PORTS.md` |
| `devtools` | `devtools` | Отладочный API, только в debug-бандле |

Функции, которым нужен `render` (рисование в мире), живут в `features-visuals`; остальные — по
категориям, без зависимости от рендера.
Модулей главного меню пока нет: у SOUP его нет. Вид `menu-style` заведён, чтобы первый стиль
главного меню добавился так же, как любой другой модуль.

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
3. `src/main/resources/fabric.mod.json` с плейсхолдерами `${module_id}`, `${version}`,
   `${module_name}`, `${module_description}`, `${minecraft_version}`, `${loader_version}` и блоком
   `depends`, где перечислены те же модули Kuruma, что и в `dependencies`.
4. Код в пакете `dev.kuruma.hud.neon`.

Остальные модули при этом не меняются. Если шаги 2–3 разойдутся между собой или с законом
зависимостей, сборка упадёт с перечнем нарушений.

Убрать необязательный модуль из бандла: `-Pmodules=<имена через запятую>` или удалить строку из
`modules.json`. Обязательный модуль убрать нельзя — сборка откажет.

## 5. Сборка и гейты

Логика сборки лежит в `buildSrc` и покрыта собственными тестами.

| Что | Где | Что делает |
|---|---|---|
| `kuruma.fabric-module` | `FabricModulePlugin.kt` | Единая настройка модуля: Loom, Java 21, Mojang mappings, JUnit, подстановка в `fabric.mod.json`, `-Xlint:all -Werror` |
| `verifyModule` | `ModuleGate.kt` | Три плоскости зависимостей согласованы: Gradle, `fabric.mod.json`, импорты — отдельно плоскость компиляции (`api`, `implementation`, `compileOnly`) и отдельно рантайма (`runtimeOnly`). Плюс запрещённые конструкции в исходниках |
| `kuruma.bundle` | `BundlePlugin.kt` | Собирает бандл из модулей `modules.json`, генерирует корневой `fabric.mod.json` |
| `verifyBundle` | `BundleVerifier.kt` | Корневые метаданные; список `jars` совпадает с содержимым; нет дублей классов и ресурсов между модулями; у каждого вложенного JAR есть `fabric.mod.json` и его mixin-конфиги; зависимости `kuruma_*` закрываются внутри бандла; посторонние зависимости запрещены |
| `verifyProvenance` | `VerifyProvenanceTask.kt`, `CodeProvenance.kt` | Ни один файл модуля не копия файла веток `limbo`/`legacy` (Docs/009 §2); код и шейдеры модулей не совпадают с кодом запрещённых референсов по нормализованным строкам и структуре токенов — порог, проекты и исключения с причинами в `provenance.txt` (ADR-0111) |
| `verifyStyleParity` | `StyleParity.kt` | Паритет стилей (ADR-0026): каждый стиль HUD читает каждый метод каждого `*View`, каждый стиль GUI знает каждый тип настройки; сознательные остатки — с причиной в `style-parity.txt`, устаревшая строка там тоже роняет сборку |
| `buildLogicTest` | `buildSrc/src/test` | Тесты самих гейтов |

`gradlew build` запускает всё перечисленное. Debug-бандл (`kuruma-<version>-debug.jar`) и
`verifyDebugBundle` появятся автоматически вместе с первым модулем вида `devtools`: пока его нет,
debug-бандл был бы копией релизного, поэтому он не собирается.

Тулчейн и причины выбора версий — в [`ADR/0001-toolchain.md`](ADR/0001-toolchain.md).
