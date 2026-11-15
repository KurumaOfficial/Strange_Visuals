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
| `api` | `api` | `setting` — настройки; `feature` — функции и `FeatureProvider`; `style` — стили; `service` — `ServiceRegistry`; `runtime` — `KurumaRuntime`; `client` — тик, ввод, меню, `Overrides`/`OverrideSlots`, `ClientTheme`, `VanillaHud`; `hud` — модель HUD (ADR-0010); `gui` — контракты стиля GUI |
| `render` | `render` | `dev.kuruma.render` — `Draw`, `Fonts`, `GuiTexture`, фигуры SDF, матовые панели, атласы TrueType, пулы элементов (ADR-0009, `007__RENDER.md`) |
| `core` | `core` | `CompositionRoot`; `feature` — `FeatureManager`; `style` — `StyleSlot`; `config` — `ConfigService`, `ConfigSection`; `hud` — `HudHost`; `client` — тик, ввод, `OverrideRegistry`, `DefaultTheme`; `module` — обнаружение модулей |
| `hooks` | `hooks` | `RuntimeBridge`; миксины: тик, клавиши, `Gui` (HUD и скрытие ванильных частей), чат (правка раскладки HUD), сброс кадра GUI, копия сцены, исходники шейдеров, туман, свет, время, проекция, огонь |
| `features-client` | `features` | keybind, language, aspectratio, nofire |
| `features-world` | `features` | fog, time, light, bright |
| `features-hud` | `features` | watermark — только данные элементов HUD; не зависит от `render` |
| `gui-soup` | `gui-style` | стиль клик-GUI `soup` (паритет с SOUP — B-16) |
| `hud-soup` | `hud-style` | стиль HUD `soup`: рендереры элементов |

Точки обнаружения и порядок запуска — `006__RUNTIME.md`.

### План

Модуль создаётся в тот момент, когда в нём появляется настоящий код. Пустых модулей-заготовок в
дереве нет и не будет: именно они в Holo RECODE выглядели как готовые темы, оставаясь пустыми.

| Модуль | Вид | Содержимое |
|---|---|---|
| `features-visuals` | `features` | 8 функций SOUP из категории Visuals |
| `features-world` | `features` | 9 функций: World (5) и Particles (4) |
| `features-client` | `features` | 12 функций: Client (4), Other (7), MCTiers (1) |
| `features-hud` | `features` | 20 функций категории HUD: данные и логика, без отрисовки стиля |
| `gui-soup` | `gui-style` | Первый стиль клик-GUI — по SOUP |
| `hud-soup` | `hud-style` | Первый стиль HUD — по SOUP |
| `devtools` | `devtools` | Отладочный API, только в debug-бандле |

Разбиение 49 функций SOUP по четырём пакетам предварительное и уточняется в фазе функций.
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
| `buildLogicTest` | `buildSrc/src/test` | Тесты самих гейтов |

`gradlew build` запускает всё перечисленное. Debug-бандл (`kuruma-<version>-debug.jar`) и
`verifyDebugBundle` появятся автоматически вместе с первым модулем вида `devtools`: пока его нет,
debug-бандл был бы копией релизного, поэтому он не собирается.

Тулчейн и причины выбора версий — в [`ADR/0001-toolchain.md`](ADR/0001-toolchain.md).
