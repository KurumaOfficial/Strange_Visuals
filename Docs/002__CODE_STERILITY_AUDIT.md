# 002 Code Sterility Audit

> Дата старта текущего прохода: 2026-03-14
> Статус: `COMPLETED`
> Формат работы: по одному модулю за проход
> Текущий завершённый модуль: `holo_hud_theme_3`

## A) Резюме

- Проверено модулей: `15 / 15`
- Прочитано файлов: `584 / 584`
	- `holo_api`: `114 / 114`
	- `holo_core`: `284 / 284`
	- `holo_gui_theme_1`: `71 / 71`
	- `holo_rendering`: `17 / 17`
	- `holo_hooks`: `18 / 18`
	- `holo_dev_gui`: `14 / 14`
	- `holo_mainmenu`: `17 / 17`
	- `holo_hud_theme_1`: `12 / 12`
	- `holo_features_part_1`: `7 / 7`
	- `holo_features_part_2`: `15 / 15`
	- `holo_features_part_3`: `3 / 3`
	- `holo_gui_theme_2`: `3 / 3`
	- `holo_gui_theme_3`: `3 / 3`
	- `holo_hud_theme_2`: `3 / 3`
	- `holo_hud_theme_3`: `3 / 3`
- Состав:
	- `holo_api`: `108` Java + `5` resources + `1` `build.gradle.kts`
	- `holo_core`: `25` Java + `258` resources + `1` `build.gradle.kts`
	- `holo_gui_theme_1`: `54` Java + `16` resources + `1` `build.gradle.kts`
	- `holo_rendering`: `8` Java + `8` resources + `1` `build.gradle.kts`
	- `holo_hooks`: `13` Java + `4` resources + `1` `build.gradle.kts`
	- `holo_dev_gui`: `12` Java + `1` resource + `1` `build.gradle.kts`
	- `holo_mainmenu`: `13` Java + `3` resources + `1` `build.gradle.kts`
	- `holo_hud_theme_1`: `11` Java + `1` resource + `1` `build.gradle.kts`
	- `holo_features_part_1`: `5` Java + `1` resource + `1` `build.gradle.kts`
	- `holo_features_part_2`: `13` Java + `1` resource + `1` `build.gradle.kts`
	- `holo_features_part_3`: `1` Java + `1` resource + `1` `build.gradle.kts`
	- `holo_gui_theme_2`: `1` Java + `1` resource + `1` `build.gradle.kts`
	- `holo_gui_theme_3`: `1` Java + `1` resource + `1` `build.gradle.kts`
	- `holo_hud_theme_2`: `1` Java + `1` resource + `1` `build.gradle.kts`
	- `holo_hud_theme_3`: `1` Java + `1` resource + `1` `build.gradle.kts`
- Прочитано строк:
	- `holo_api`: `7159` (`6962` Java + `173` resources + `24` build)
	- `holo_core`: `10800` (`6043` Java + `4730` text resources + `27` build)
	- `holo_gui_theme_1`: `12188` (`12155` Java + `20` resources + `13` build)
	- `holo_rendering`: `1601` (`1552` Java + `18` text resources + `31` build)
	- `holo_hooks`: `1590` (`1482` Java + `94` text resources + `14` build)
	- `holo_dev_gui`: `1912` (`1869` Java + `25` resources + `18` build)
	- `holo_mainmenu`: `1311` (`1235` Java + `63` resources + `13` build)
	- `holo_hud_theme_1`: `2407` (`2373` Java + `21` resources + `13` build)
	- `holo_features_part_1`: `1962` (`1928` Java + `20` resources + `14` build)
	- `holo_features_part_2`: `2756` (`2725` Java + `20` resources + `11` build)
	- `holo_features_part_3`: `48` (`21` Java + `17` resources + `10` build)
	- `holo_gui_theme_2`: `53` (`26` Java + `17` resources + `10` build)
	- `holo_gui_theme_3`: `53` (`26` Java + `17` resources + `10` build)
	- `holo_hud_theme_2`: `53` (`26` Java + `17` resources + `10` build)
	- `holo_hud_theme_3`: `53` (`26` Java + `17` resources + `10` build)
- Findings: `CRITICAL 0`, `HIGH 1`, `MEDIUM 7`, `LOW 7`
- Исправлено в этом проходе: `13`
- Проверка сборкой: `./gradlew.bat build` -> `BUILD SUCCESSFUL`

Top-3 подтверждённые проблемы текущего reopen-pass:

1. `holo_rendering` всё ещё остаётся split-package модулем: concrete rendering/font impl-классы физически живут вне `holo_api`, но публикуются в пакетах `Holo.Project.api.*`.
2. JavaDoc анимационного API показывал несуществующие статические вызовы `AnimationFactory`.
3. `DiagnosticsService` тащил мёртвый structured diagnostics surface (`collect()` + DTO records), не имевший живых call-sites.

## B) Инвентаризация модулей

| Модуль | Файлов (Java) | Файлов (ресурсы) | Строк кода | Краткое описание |
|--------|---------------|------------------|------------|------------------|
| `holo_api` | `108` | `5` | `7159` | Базовый API-модуль: контракты feature/settings/theme/hud/event/service + shader assets для round-rect pipeline |
| `holo_core` | `25` | `258` | `10800` | Core runtime: service registry, event bus, feature/theme/HUD orchestration, diagnostics, config persistence и file-backed fallback services |
| `holo_gui_theme_1` | `54` | `16` | `12188` | Production GUI theme: renderer, page/components, settings widgets, popup windows и локальные theme-resources |
| `holo_rendering` | `8` | `8` | `1601` | Rendering base: rounded-rect shader pipeline, scissor stack, string wrapping, custom font registry и glyph atlas generation |
| `holo_hooks` | `13` | `4` | `1590` | Infrastructure hook-layer: client entrypoint, keybind polling, Minecraft mixins, splash/connect render delegation и localized hook resources |
| `holo_dev_gui` | `12` | `1` | `1912` | Optional dev GUI theme: диагностический экран модулей/фич, settings widgets и theme renderer для developer-only workflows |
| `holo_mainmenu` | `13` | `3` | `1311` | Main menu surface: service registration, кастомный title-screen path, layout/render helpers, placeholder options screen и localized menu resources |
| `holo_hud_theme_1` | `11` | `1` | `2407` | Production HUD theme: renderer registry, shared HUD texture identifiers и themed renderers для armor/potions/watermark/modules/hotkeys/hotbar/cooldowns/consumable |
| `holo_features_part_1` | `5` | `1` | `1962` | Feature pack 1: feature provider, language/no-fire/style/theme features, ThemeColorService implementation и dynamic theme override surface |
| `holo_features_part_2` | `13` | `1` | `2756` | Feature pack 2: draggable HUD feature surface, animated state snapshots, HUD settings bridges и watermark/consumable helper enums |
| `holo_features_part_3` | `1` | `1` | `48` | Feature pack 3: scaffold-only placeholder module with explicit `[WIP]` metadata and empty `FeatureProvider` contract |
| `holo_gui_theme_2` | `1` | `1` | `53` | GUI theme 2: scaffold-only placeholder module with explicit `[WIP]` metadata and empty `GuiThemeProvider` contract |
| `holo_gui_theme_3` | `1` | `1` | `53` | GUI theme 3: scaffold-only placeholder module with explicit `[WIP]` metadata and empty `GuiThemeProvider` contract |
| `holo_hud_theme_2` | `1` | `1` | `53` | HUD theme 2: scaffold-only placeholder module with explicit `[WIP]` metadata and empty `HudThemeProvider` contract |
| `holo_hud_theme_3` | `1` | `1` | `53` | HUD theme 3: scaffold-only placeholder module with explicit `[WIP]` metadata and empty `HudThemeProvider` contract |

Инвентаризационные факты по `holo_api`:

- `build.gradle.kts` прочитан полностью.
- `fabric.mod.json` прочитан полностью.
- Shader resources `round_rect.*` и `include/common.glsl` прочитаны полностью.
- Полный raw inventory подтверждён через `rg --files src/modules/holo_api`.

Инвентаризационные факты по `holo_core`:

- `build.gradle.kts` прочитан полностью.
- `fabric.mod.json` прочитан полностью.
- Все `25` Java-файлов `src/main/java/Holo/Project/core/**` прочитаны line-by-line.
- Все `46` текстовых resource-файлов (`.json`, `.ini`, `.glsl`, `.vsh`, `.fsh`, `.svg`) прочитаны полностью.
- Полный raw inventory подтверждён через recursive file inventory: `25` Java + `258` resource files.

Инвентаризационные факты по `holo_gui_theme_1`:

- `build.gradle.kts` прочитан полностью.
- `fabric.mod.json` прочитан полностью.
- Все `54` Java-файла `src/main/java/Holo/Project/theme/gui/t1/**` и `src/main/java/Holo/Project/themes/gui1/**` прочитаны line-by-line.
- Все текстовые ресурсы модуля (`fabric.mod.json`) прочитаны полностью; `15` PNG инвентаризированы по path и usages через `GuiTextures` / shared identifiers.
- Подтверждён runtime/resource contract с `holo_core`: shared color-picker textures в `AlphaComponent` и `SaturationComponent` используются честно и подкреплены `fabric.mod.json` depends.

Инвентаризационные факты по `holo_rendering`:

- `build.gradle.kts` прочитан полностью.
- `fabric.mod.json` прочитан полностью.
- Все `8` Java-файлов `src/main/java/Holo/Project/api/system/font/**`, `src/main/java/Holo/Project/api/util/**` прочитаны line-by-line.
- Все `8` resource-файлов инвентаризированы; `7` `.otf`-шрифтов подтверждены по enum/lookup surface `Fonts.Type`, `1` текстовый metadata resource (`fabric.mod.json`) прочитан полностью.
- Подтверждён live usage surface: `StringUtil.wrapLines(...)`, `Fonts.init()`, `drawAnimatedGradientString(...)`, `ShapeRenderer.draw*` и `ScissorStack.push/pop(...)` реально используются consumer-модулями GUI/HUD/hooks.

Инвентаризационные факты по `holo_hooks`:

- `build.gradle.kts` прочитан полностью.
- Прочитаны все `4` text resources: `fabric.mod.json`, `holo_hooks.mixins.json`, `assets/holo_hooks/lang/en_us.json`, `assets/holo_hooks/lang/ru_ru.json`.
- Все `13` Java-файлов `src/main/java/Holo/Project/hooks/**` прочитаны line-by-line, включая `2` renderer helper-класса и `10` mixin-классов.
- Подтверждены mixin target-строки и live contracts для `mouseClicked`, `tick`, `setWorld`, `renderMainHud`, `renderExperienceLevel`, `renderStatusEffectOverlay`, `renderFireOverlay`, `ConnectScreen.render`, `DownloadingTerrainScreen.render` и `ItemCooldownManager#set(ItemStack,int)`.
- Подтверждён i18n/resource contract: loading/connect строки и keybind category реально потребляются из `holo_hooks` resources, hardcoded English drift не reopen'ится.

Инвентаризационные факты по `holo_dev_gui`:

- `build.gradle.kts` прочитан полностью.
- `fabric.mod.json` прочитан полностью.
- Все `12` Java-файлов `src/main/java/Holo/Project/devgui/**` прочитаны line-by-line.
- Единственный text resource модуля (`fabric.mod.json`) прочитан полностью.
- Подтверждён live contract модуля как optional GUI theme: `HoloDevGuiEntrypoint` регистрирует client entrypoint, `DevGuiThemeProvider` публикует `holo:theme_gui`, а `DevGuiThemeRenderer` действительно создаёт `DevMenuScreen` через `GuiThemeRegistration.withRenderer(...)`.

Инвентаризационные факты по `holo_mainmenu`:

- `build.gradle.kts` прочитан полностью.
- Прочитаны все `3` text resources: `fabric.mod.json`, `assets/holo_mainmenu/lang/en_us.json`, `assets/holo_mainmenu/lang/ru_ru.json`.
- Все `13` Java-файлов `src/main/java/Holo/Project/mainmenu/**` прочитаны line-by-line, включая entrypoint, `service`, `screen`, `component` и `util` surface.
- Подтверждены live runtime contracts для `MainMenuServiceImpl.openMainMenu()`, hook-driven redirect через `MainMenuService`, `GuiScreenService` fallback в `HoloMainMenuScreen` и localized placeholder semantics в `HoloOptionsScreen`.
- Подтверждён resource/metadata contract: `fabric.mod.json` честно декларирует `holo_api`, `holo_core`, `holo_rendering`, а menu/options labels целиком обслуживаются локальными lang resources без hardcoded drift.

Инвентаризационные факты по `holo_hud_theme_1`:

- `build.gradle.kts` прочитан полностью.
- Прочитан весь text-resource surface модуля: `fabric.mod.json`.
- Все `11` Java-файлов `src/main/java/Holo/Project/themes/hud1/**` прочитаны line-by-line, включая theme/provider registry, `HudTextures` и `8` themed HUD renderer'ов.
- Подтверждены live contracts для `HudTheme1.RENDERERS`, `HudTheme1Provider.provideThemes()`, service-backed settings resolution через `HoloCoreAccessor` и shared texture namespace `holo_core`.
- Подтверждено, что MVP/GAP-комментарии в renderer'ах честно описывают parity backlog и не маскируют завершённую 1:1 visual surface.

Инвентаризационные факты по `holo_features_part_1`:

- `build.gradle.kts` прочитан полностью.
- Прочитан весь text-resource surface модуля: `fabric.mod.json`.
- Все `5` Java-файлов `src/main/java/Holo/Project/features/part1/**` прочитаны line-by-line, включая provider и четыре live feature-класса.
- Подтверждены live contracts для `Part1FeatureProvider`, `LocalizationService.setLanguage(...)`, `NoFireSettings` service wiring, `StyleSwitcherFeature` theme-switch surface и `ThemeFeature` как `ThemeColorService` implementation.
- Подтверждено, что исторически закрытые missing-service / async system-theme findings остались закрытыми, а в reopen-pass обнаружен только один stale documentation comment.

Инвентаризационные факты по `holo_features_part_2`:

- `build.gradle.kts` прочитан полностью.
- Прочитан весь text-resource surface модуля: `fabric.mod.json`.
- Все `13` Java-файлов `src/main/java/Holo/Project/features/part2/**` прочитаны line-by-line, включая provider, `8` HUD feature-классов и helper enums/snapshots в `consumable` и `watermark` namespace.
- Подтверждены live contracts для `Part2FeatureProvider`, `HudManagerService` registration, `HotBarHudSettings`, `ConsumableHudSettings`, `CoolDownsHudSettings`, `HotKeysHudSettings`, `ModulesListHudSettings`, `PotionsHudState/PotionsHudSettings` и `WatermarkHudSettings`.
- Подтверждено, что historical parity/GAP markers в feature-pack честно документируют визуальные backlog'и themed renderer'ов и не masquerade'ят dead/silent runtime-path.

Инвентаризационные факты по `holo_features_part_3`:

- `build.gradle.kts` прочитан полностью.
- Прочитан весь text-resource surface модуля: `fabric.mod.json`.
- Единственный Java-файл `src/main/java/Holo/Project/features/part3/Part3FeatureProvider.java` прочитан line-by-line.
- Подтверждено, что scaffold-модуль честно маркирован как `[WIP]`, не публикует ни одной фичи (`return List.of()`), не содержит forbidden imports и не masquerade'ит незавершённую production surface.

Инвентаризационные факты по `holo_gui_theme_2`:

- `build.gradle.kts` прочитан полностью.
- Прочитан весь text-resource surface модуля: `fabric.mod.json`.
- Единственный Java-файл `src/main/java/Holo/Project/themes/gui2/GuiTheme2Provider.java` прочитан line-by-line.
- Подтверждено, что scaffold GUI-модуль честно маркирован как `[WIP]`, не публикует ни одной GUI-темы (`return List.of()`), не содержит forbidden imports и не masquerade'ит незавершённую production surface.

Инвентаризационные факты по `holo_gui_theme_3`:

- `build.gradle.kts` прочитан полностью.
- Прочитан весь text-resource surface модуля: `fabric.mod.json`.
- Единственный Java-файл `src/main/java/Holo/Project/themes/gui3/GuiTheme3Provider.java` прочитан line-by-line.
- Подтверждено, что scaffold GUI-модуль честно маркирован как `[WIP]`, не публикует ни одной GUI-темы (`return List.of()`), не содержит forbidden imports и не masquerade'ит незавершённую production surface.

Инвентаризационные факты по `holo_hud_theme_2`:

- `build.gradle.kts` прочитан полностью.
- Прочитан весь text-resource surface модуля: `fabric.mod.json`.
- Единственный Java-файл `src/main/java/Holo/Project/themes/hud2/HudTheme2Provider.java` прочитан line-by-line.
- Подтверждено, что scaffold HUD-модуль честно маркирован как `[WIP]`, не публикует ни одной HUD-темы (`return List.of()`), не содержит forbidden imports и не masquerade'ит незавершённую production surface.

Инвентаризационные факты по `holo_hud_theme_3`:

- `build.gradle.kts` прочитан полностью.
- Прочитан весь text-resource surface модуля: `fabric.mod.json`.
- Единственный Java-файл `src/main/java/Holo/Project/themes/hud3/HudTheme3Provider.java` прочитан line-by-line.
- Подтверждено, что scaffold HUD-модуль честно маркирован как `[WIP]`, не публикует ни одной HUD-темы (`return List.of()`), не содержит forbidden imports и не masquerade'ит незавершённую production surface.

## C) Findings

### 1.6 Code Quality / Contract Documentation

| # | Severity | Модуль | Файл:Строка | Описание | Доказательство | Рекомендация | Статус |
|---|----------|--------|-------------|----------|---------------|-------------|--------|
| 1 | MEDIUM | `holo_api` | `src/modules/holo_api/src/main/java/Holo/Project/api/animation/AnimationFactory.java:15-19`, `src/modules/holo_api/src/main/java/Holo/Project/api/animation/Animation.java:13-14` | JavaDoc-примеры показывали API, которого в интерфейсе нет: статические вызовы `AnimationFactory.hover()/expand()/decelerate(...)`. | Поиск по модулю: `rg -n "AnimationFactory\\.[A-Za-z]+\\(" src/modules/holo_api/src/main/java` дал only-doc hits. Реальный контракт — instance methods через `services.require(AnimationFactory.class)`. | Исправить примеры и убрать намёк на статические helper methods. | `VERIFIED` |
| 2 | MEDIUM | `holo_api` | `src/modules/holo_api/src/main/java/Holo/Project/api/hud/HudManagerService.java:18,22`, `src/modules/holo_api/src/main/java/Holo/Project/api/hud/HudElement.java:16,18` | JavaDoc HUD API противоречил `ServiceRegistry`: примеры использовали `ctx.services().get(HudManagerService.class)` как готовый сервис, хотя `get(...)` возвращает `Optional<T>`. | `src/modules/holo_api/src/main/java/Holo/Project/api/service/ServiceRegistry.java:57-68` фиксирует `get(...) -> Optional<T>` и `require(...)` как прямой контракт. | Привести примеры к `ctx.services().require(HudManagerService.class)`. | `VERIFIED` |
| 3 | MEDIUM | `holo_api` | `src/modules/holo_api/src/main/java/Holo/Project/api/event/CancellableEvent.java:1-6` | `CancellableEvent` выглядел как потенциальный zombie/ghost API: built-in implementers в текущем workspace нет, а назначение не было задокументировано. | Поиск по workspace показал only runtime branch в `src/modules/holo_core/src/main/java/Holo/Project/core/event/EventBusImpl.java` (`instanceof CancellableEvent`), но не дал встроенных event-реализаций. | Не удалять API-якорь; задокументировать как разрешённый extension-point. | `VERIFIED` |
| 4 | MEDIUM | `holo_api` | `src/modules/holo_api/src/main/java/Holo/Project/api/feature/Feature.java:1-32 -> 40`, `src/modules/holo_api/src/main/java/Holo/Project/api/feature/setting/Setting.java:1-22 -> 29`, `src/modules/holo_api/src/main/java/Holo/Project/api/service/ServiceRegistry.java:1-19 -> 26`, `src/modules/holo_api/src/main/java/Holo/Project/api/theme/ThemeManagerService.java:1-26 -> 35` | Значительная часть публичного API формально не имеет JavaDoc на самом типе: комментарий стоит до `package`, значит это package-level doc, а не doc типа. | Скриптовая проверка по модулю дала `Affected=80` публичных типов с таким паттерном. Примеры приведены в колонке `Файл:Строка`. | Вынести package-level описание в `package-info.java` там, где это нужно, а ключевым публичным типам повесить JavaDoc непосредственно над `public interface/class`. | `FOUND` |
| 5 | MEDIUM | `holo_core` | `src/modules/holo_core/src/main/java/Holo/Project/core/activity/ActivityServiceFileImpl.java:1-37`, `src/modules/holo_core/src/main/java/Holo/Project/core/activity/ActivityServiceFileImpl.java:89-163`, `src/modules/holo_core/src/main/java/Holo/Project/core/activity/ActivityServiceFileImpl.java:176-237` | Верхний JavaDoc и часть inline-комментариев были повреждены mojibake/сбитой кодировкой, из-за чего fallback-контракт модуля читался нечестно и с трудом. | Текущее содержимое показывает восстановленный текст; git diff фиксирует замену повреждённых фрагментов `РЎ...`/`Рђ...` на нормальные русские описания. Runtime-код при этом не менялся. | Держать documentation surface в UTF-8 и не смешивать doc-fix с runtime-правками. | `VERIFIED` |
| 7 | MEDIUM | `holo_gui_theme_1` | `src/modules/holo_gui_theme_1/src/main/java/Holo/Project/theme/gui/t1/component/ActivityCalendarComponent.java:1-28`, `src/modules/holo_gui_theme_1/src/main/java/Holo/Project/theme/gui/t1/component/ActivityCalendarComponent.java:53-84`, `src/modules/holo_gui_theme_1/src/main/java/Holo/Project/theme/gui/t1/component/ActivityCalendarComponent.java:223-441` | `ActivityCalendarComponent` содержал крупный mojibake documentation surface в JavaDoc и inline-комментариях. | Поиск по модулю по сигнатурам `РЎ|СЂ|в”Ђ` давал плотные hits только в этом файле; runtime-код и live usages не менялись, проблема была чисто documentation-level. | Восстановить UTF-8 комментарии без изменения поведения. | `VERIFIED` |
| 8 | LOW | `holo_gui_theme_1` | `src/modules/holo_gui_theme_1/src/main/java/Holo/Project/theme/gui/t1/window/package-info.java:13-18` | JavaDoc-пример `ColorWindow` был stale: показывал несуществующий третий строковый аргумент конструктора. | Реальный контракт подтверждён в `src/modules/holo_gui_theme_1/src/main/java/Holo/Project/theme/gui/t1/window/ColorWindow.java`; конструктор принимает supplier + consumer без title-строки. | Синхронизировать пример с актуальным API. | `VERIFIED` |
| 10 | LOW | `holo_rendering` | `src/modules/holo_rendering/src/main/java/Holo/Project/api/util/StringUtil.java:56-67`, `src/modules/holo_rendering/src/main/java/Holo/Project/api/util/StringUtil.java:101-103` | `StringUtil.wrapLines(...)` обещал неизменяемый список строк, но до правки возвращал mutable `ArrayList` для непустого результата. | JavaDoc метода фиксирует `@return неизменяемый список строк`; live call-sites найдены в `MultiSelectSettingComponent` и `MultiColorSettingComponent`, поэтому contract drift был реальным public-surface issue. | Возвращать `List.copyOf(lines)` для непустого результата. | `VERIFIED` |
| 11 | LOW | `holo_hooks` | `src/modules/holo_hooks/build.gradle.kts:8-11` | `build.gradle.kts` содержал stale комментарий про «зависимость ТОЛЬКО от API», хотя рядом уже был подключён `:holo_rendering`. | Текущее содержимое файла фиксирует фактический контракт: core-сервисы приходят через `HoloCoreAccessor`, а concrete render/font helpers подключаются отдельным модулем `holo_rendering`. Runtime dependency graph и `fabric.mod.json` этому соответствуют. | Синхронизировать комментарий с реальной dependency surface и не смешивать API/service access с Gradle module dependencies. | `VERIFIED` |
| 12 | LOW | `holo_dev_gui` | `src/modules/holo_dev_gui/build.gradle.kts:8-12` | `build.gradle.kts` содержал stale комментарии про «зависимость только от API» и устаревший текст про render-utils, хотя модуль уже явно зависит и от `:holo_rendering`. | Текущее содержимое файла теперь честно разделяет контракты: core/service access идёт через `HoloCoreAccessor` из API, а concrete render/font utils поставляет отдельный модуль `holo_rendering`. Это полностью совпадает с Gradle metadata и фактическими imports dev-gui screen/widgets. | Синхронизировать metadata comments с реальной module dependency surface. | `VERIFIED` |
| 13 | LOW | `holo_hud_theme_1` | `src/modules/holo_hud_theme_1/src/main/java/Holo/Project/themes/hud1/renderers/HotKeysHudRenderer.java:6`, `src/modules/holo_hud_theme_1/src/main/java/Holo/Project/themes/hud1/renderers/WatermarkHudRenderer.java:22-26` | Documentation surface модуля частично отставал от текущего runtime: комментарии всё ещё описывали keys icon как placeholder и утверждали, что icon surface watermark ещё не рендерится. | Полный reread подтвердил реальный контракт: `HotKeysHudRenderer` уже рисует `HudTextures.KEYS`, а `WatermarkHudRenderer` реально использует `HudTextures.HOLO` для client icon. Runtime-код давно был корректен, drift оставался только в комментариях. | Синхронизировать renderer comments с фактическим icon contract и оставить backlog только для ещё не реализованных component-specific icons. | `VERIFIED` |
| 14 | LOW | `holo_features_part_1` | `src/modules/holo_features_part_1/src/main/java/Holo/Project/features/part1/ThemeFeature.java:658-665` | В `ThemeFeature.querySystemDarkMode()` оставался stale комментарий от старой реализации, утверждавший использование `ProcessBuilder`, хотя текущий feature уже давно делегирует системный dark-mode probe в `SystemThemeService`. | Полный reread показал, что runtime path использует только `systemThemeService.isSystemDarkMode()`, а historical migration из feature-layer `ProcessBuilder` в service-layer уже зафиксирована в audit docs. Комментарий был не просто устаревшим, а искажённо висел после `return`, засоряя contract surface. | Удалить stale комментарий и держать feature-level docs синхронными с текущей service abstraction. | `VERIFIED` |
| 15 | LOW | `holo_features_part_2` | `src/modules/holo_features_part_2/src/main/java/Holo/Project/features/part2/WatermarkFeature.java:273-280` | `WatermarkFeature.separatorGradient` имел слишком слабое условие видимости: после включения `coloredSeparators` настройка могла оставаться видимой и в `Split`-режиме, хотя Mono-only contract уже не выполнялся. | Полный reread `WatermarkSettings` показал, что `coloredSeparators` скрывается по `style == MONO`, но `separatorGradient` зависел только от `coloredSeparators.value()`. Значит при сохранённом `true` значение утекало в UI вне Mono-режима, расходясь с собственным JavaDoc/setting contract. | Усилить `visibleWhen(...)` до проверки и `style == MONO`, и включённого `coloredSeparators`, не меняя runtime rendering semantics. | `VERIFIED` |

### 1.1 Dead Code

| # | Severity | Модуль | Файл:Строка | Описание | Доказательство | Рекомендация | Статус |
|---|----------|--------|-------------|----------|---------------|-------------|--------|
| 6 | MEDIUM | `holo_core` | `src/modules/holo_core/src/main/java/Holo/Project/core/diagnostics/DiagnosticsService.java:17-20`, `src/modules/holo_core/src/main/java/Holo/Project/core/diagnostics/DiagnosticsService.java:104-171` | `DiagnosticsService` содержал dead structured surface: `collect()` и records `DiagnosticsData`, `ModuleInfo`, `FeatureInfo` не участвовали в реальном runtime. | Поиск по workspace после pass показывает только конструирование/регистрацию самого `DiagnosticsService` в `HoloCoreEntrypoint`; call-sites для `collect()` и usages record-типов отсутствуют. Git diff подтверждает, что удалён только неиспользуемый DTO-layer, тогда как `printDiagnostics()`/`formatStatus(...)` сохранены. | Удалять подобные reporting/DTO surfaces, если они не имеют ни in-repo usages, ни documented external contract. | `VERIFIED` |

### 1.2 Hacks / 1.3 Duplication / 1.4 Architecture / 1.5 Layering / 1.7 Resources

| # | Severity | Модуль | Файл:Строка | Описание | Доказательство | Рекомендация | Статус |
|---|----------|--------|-------------|----------|---------------|-------------|--------|
| 9 | HIGH | `holo_rendering` | `src/modules/holo_rendering/src/main/java/Holo/Project/api/system/font/Fonts.java:1`, `src/modules/holo_rendering/src/main/java/Holo/Project/api/system/font/FontRenderer.java:1`, `src/modules/holo_rendering/src/main/java/Holo/Project/api/system/font/glyph/GlyphMap.java:1`, `src/modules/holo_rendering/src/main/java/Holo/Project/api/system/font/entry/DrawEntry.java:1`, `src/modules/holo_rendering/src/main/java/Holo/Project/api/util/StringUtil.java:1`, `src/modules/holo_rendering/src/main/java/Holo/Project/api/util/ShapeRenderer.java:34`, `src/modules/holo_rendering/src/main/java/Holo/Project/api/util/ScissorStack.java:36` | `holo_rendering` остаётся split-package модулем: concrete rendering/font implementation surface вынесен в отдельный physical module, но продолжает публиковаться в пространствах пакетов `Holo.Project.api.util*` и `Holo.Project.api.system.font*`, ассоциированных с `holo_api`. | Full inventory подтвердил `8` concrete classes в `src/modules/holo_rendering/src/main/java/Holo/Project/api/**`; workspace search по import/use surface дал `124` live hit'а в consumer-модулях (`holo_gui_theme_1`, `holo_hud_theme_1`, `holo_hooks`, `holo_features_part_2`, `holo_core`). `fabric.mod.json` уже честно декларирует `holo_api`, поэтому старый metadata drift закрыт, но package ownership mismatch остался. | Вынести concrete rendering impl из `api.*` в собственное namespace-пространство `rendering.*`/`font.*` с полным import migration либо формально зафиксировать package ownership как архитектурное исключение на уровне модульной стратегии. | `FOUND` |

### Явно проверенные non-findings / ALLOWED PLACEHOLDERS

| Объект | Причина не считать violation |
|--------|-------------------------------|
| `src/modules/holo_api/src/main/java/Holo/Project/api/feature/DescribedFeature.java` | Документированный production-контракт: `Feature` осознанно расширяет `DescribedFeature`. |
| `src/modules/holo_api/src/main/java/Holo/Project/api/feature/setting/impl/BindSettingImpl.java` | Осознанная часть live GUI/reference DSL surface, не ghost class. |
| `src/modules/holo_api/src/main/java/Holo/Project/api/feature/setting/impl/ButtonSettingImpl.java` | Осознанная часть live GUI/reference DSL surface, не ghost class. |
| `src/modules/holo_api/src/main/java/Holo/Project/api/feature/setting/impl/TextSettingImpl.java` | Осознанная часть live GUI/reference DSL surface, не ghost class. |
| `src/modules/holo_api/src/main/java/Holo/Project/api/theme/HudTheme.java:81` | `return null` — разрешённый placeholder/fallback-контракт theme-level API, не ложная production-имитация. |
| `src/modules/holo_api/src/main/java/Holo/Project/api/theme/GuiThemeProvider.java:58` | `List.of()` — честный scaffold/provider-контракт, не маскирующий runtime-функциональность. |
| `src/modules/holo_api/src/main/java/Holo/Project/api/feature/setting/impl/GroupSettingImpl.java:54,62` | `List.of()` в конструкторах — допустимый immutable default, не заглушка. |
| `src/modules/holo_api/src/main/java/Holo/Project/api/feature/setting/impl/AbstractFeatureSettings.java:106` | `Optional.empty()` — штатный typed lookup contract, не placeholder. |
| `src/modules/holo_core/src/main/java/Holo/Project/core/hud/HudManager.java:133-136,519-526` | Deprecated `settingsProvider` / `setSettingsProvider(...)` оставлены как явно документированная compatibility surface; живой enable-path идёт через `FeatureManagerService`. |
| `src/modules/holo_core/src/main/java/Holo/Project/core/activity/ActivityServiceFileImpl.java` | File-backed activity service — честный fallback до серверной системы, а не замаскированная production-реализация. |
| `src/modules/holo_core/src/main/java/Holo/Project/core/friend/FriendServiceFileImpl.java`, `src/modules/holo_core/src/main/java/Holo/Project/core/role/NicknameRoleServiceImpl.java` | TODO о замене fallback/file-backed хранения основной системой задокументированы и не маскируют завершённую интеграцию. |
| `src/modules/holo_rendering/build.gradle.kts`, `src/modules/holo_rendering/src/main/resources/fabric.mod.json`, `src/modules/holo_rendering/src/main/java/Holo/Project/api/util/ShapeRenderer.java:53-56` | Shared shader/resource contract `holo_rendering -> holo_api` для `round_rect` подтверждён metadata/build comments и больше не считается скрытым drift. |
| `src/modules/holo_rendering/src/main/java/Holo/Project/api/system/font/glyph/GlyphMap.java:59-66,146-174`, `src/modules/holo_rendering/src/main/java/Holo/Project/api/system/font/Fonts.java:24-52`, `src/modules/holo_rendering/src/main/java/Holo/Project/api/system/font/FontRenderer.java:44-64,88-111,434-437` | Runtime glyph/font caching использует постоянный session-scope cache без явного unload-path, но в текущем codebase не доказан как unbounded leak: `Fonts.init()` создаёт конечный пул renderer'ов, `glyphCache` и `COLOR_INTERP_CACHE` ограничены, а glyph pages растут только по реально встреченным Unicode-диапазонам. |
| `src/modules/holo_rendering/src/main/java/Holo/Project/api/system/font/glyph/GlyphMap.java:59-66` | System-font fallback (`GraphicsEnvironment.getAllFonts()` → `SansSerif`) остаётся host-dependent visual fallback, но не маскируется как deterministic branded output и поэтому в текущем reopen-pass не эскалируется выше documented fallback contract. |
| `src/modules/holo_rendering/src/main/java/Holo/Project/api/util/ShapeRenderer.java:317-384` | Explicit `enableBlend()/enableDepthTest()` и парный `finally`-reset в `ShapeRenderer` образуют грубый render-state contract, но по текущим GUI/HUD call-sites не доказаны как broken restore path или silent degradation. |
| `src/modules/holo_hooks/src/main/java/Holo/Project/hooks/mixin/MixinInGameHud.java:17-21,244-247`, `src/modules/holo_hooks/src/main/java/Holo/Project/hooks/mixin/MixinItemCooldownManager.java:8-14` | Hook-layer GAP notes про плоский `ctx.fill()` bars renderer и target-specific cooldown entrypoint остаются честной parity-документацией original-vs-recode, а не скрытым fallback-path. |
| `src/modules/holo_hooks/src/main/java/Holo/Project/hooks/mixin/MixinTitleScreen.java:26-58`, `src/modules/holo_hooks/src/main/java/Holo/Project/hooks/mixin/MixinConnectScreen.java:39-62`, `src/modules/holo_hooks/src/main/java/Holo/Project/hooks/mixin/MixinDownloadingTerrainScreen.java:35-56`, `src/modules/holo_hooks/src/main/java/Holo/Project/hooks/mixin/MixinSplashOverlay.java:71-92`, `src/modules/holo_hooks/src/main/java/Holo/Project/hooks/HoloHooksEntrypoint.java:56-65,165-181` | Abnormal fallback-ветки hook-layer уже поднимают one-shot `WARN/ERROR` и не являются silent degradation. Historical findings по этим веткам считаются закрытыми и в reopen-pass не подтверждены заново. |
| `src/modules/holo_hooks/src/main/resources/assets/holo_hooks/lang/en_us.json`, `src/modules/holo_hooks/src/main/resources/assets/holo_hooks/lang/ru_ru.json`, `src/modules/holo_hooks/src/main/java/Holo/Project/hooks/mixin/MixinConnectScreen.java:75-79`, `src/modules/holo_hooks/src/main/java/Holo/Project/hooks/mixin/MixinDownloadingTerrainScreen.java:71-77`, `src/modules/holo_hooks/src/main/java/Holo/Project/hooks/HoloHooksEntrypoint.java:75-80` | Loading/connect strings и keybinding labels уже вынесены в i18n resources, поэтому старый hooks-level hardcoded-string drift не reopen'ится. |
| `src/modules/holo_dev_gui/src/main/java/Holo/Project/devgui/screen/DevGuiThemeProvider.java:18-28`, `src/modules/holo_dev_gui/src/main/resources/fabric.mod.json:11-19` | `holo_dev_gui` как отдельная GUI-theme registration surface остаётся осознанным optional dev-tool contract: модуль публикует dev-only тему через `holo:theme_gui`, а не подменяет production GUI path насильно. |
| `src/modules/holo_dev_gui/src/main/java/Holo/Project/devgui/widget/SettingWidgetFactory.java:24-42`, `src/modules/holo_dev_gui/src/main/java/Holo/Project/devgui/widget/UnsupportedSettingWidget.java:1-63` | Unsupported settings больше не исчезают silently: read-only fallback widget остаётся честной diagnostic surface, а не dead/null-return path. |
| `src/modules/holo_dev_gui/src/main/java/Holo/Project/devgui/screen/DevMenuScreen.java:191-252,328-341,560-607` | Degraded rows (`HoloCoreAccessor is null`, missing `FeatureManagerService`, `Themes: unavailable`) и exception logging в `DevMenuScreen` — осознанный dev diagnostics contract, не маскирующий production readiness. |
| `src/modules/holo_mainmenu/src/main/java/Holo/Project/mainmenu/screen/HoloMainMenuScreen.java:246-270`, `src/modules/holo_mainmenu/src/main/java/Holo/Project/mainmenu/screen/HoloOptionsScreen.java:11-168`, `src/modules/holo_mainmenu/src/main/resources/assets/holo_mainmenu/lang/en_us.json`, `src/modules/holo_mainmenu/src/main/resources/assets/holo_mainmenu/lang/ru_ru.json` | Vanilla redirect для singleplayer/multiplayer и `HoloOptionsScreen` placeholder остаются честными backlog/preview-контрактами: экран явно маркирован как placeholder, fallback сопровождается `WARN`, строки локализованы, скрытого silent dead-path не найдено. |
| `src/modules/holo_hud_theme_1/src/main/java/Holo/Project/themes/hud1/HudTheme1.java`, `src/modules/holo_hud_theme_1/src/main/java/Holo/Project/themes/hud1/HudTheme1Provider.java`, `src/modules/holo_hud_theme_1/src/main/java/Holo/Project/themes/hud1/resources/HudTextures.java`, `src/modules/holo_hud_theme_1/src/main/java/Holo/Project/themes/hud1/renderers/*.java` | MVP/GAP/TODO markers в HUD renderer'ах остаются honest parity/backlog contract: модуль активен, рендереры реально зарегистрированы и вызываются, а упрощённая визуальная часть не маскируется под finished 1:1 implementation. |
| `src/modules/holo_features_part_1/src/main/java/Holo/Project/features/part1/Part1FeatureProvider.java`, `LanguageFeature.java`, `NoFireFeature.java`, `StyleSwitcherFeature.java`, `ThemeFeature.java` | Feature-pack surface остаётся живым production contract: provider реально публикует четыре feature, missing-service ветки уже не silent, `ThemeFeature` честно работает через `SystemThemeService`/`ThemeManagerService`, а оставшиеся backlog markers не маскируют мёртвую функциональность. |
| `src/modules/holo_features_part_2/src/main/java/Holo/Project/features/part2/*.java`, `src/modules/holo_features_part_2/src/main/java/Holo/Project/features/part2/consumable/*.java`, `src/modules/holo_features_part_2/src/main/java/Holo/Project/features/part2/watermark/*.java` | HUD feature-pack surface остаётся живым production contract: `Part2FeatureProvider` реально публикует `8` HUD feature'ов, animated snapshot/state services подключены, fallback `render(...)` методы честно пустые по theme-delegation design, а remaining parity markers относятся только к themed visual backlog. |
| `src/modules/holo_features_part_3/src/main/java/Holo/Project/features/part3/Part3FeatureProvider.java`, `src/modules/holo_features_part_3/src/main/resources/fabric.mod.json` | Scaffold-only feature pack остаётся allowed placeholder: `[WIP]` явно указан в metadata, provider честно возвращает `List.of()`, а TODO-маркеры прямо описывают незавершённость без маскировки под готовый runtime. |
| `src/modules/holo_gui_theme_2/src/main/java/Holo/Project/themes/gui2/GuiTheme2Provider.java`, `src/modules/holo_gui_theme_2/src/main/resources/fabric.mod.json` | Scaffold-only GUI theme pack остаётся allowed placeholder: `[WIP]` явно указан в metadata, provider честно возвращает `List.of()`, а TODO-маркеры прямо описывают отсутствие renderer/theme registration без маскировки под готовую GUI surface. |
| `src/modules/holo_gui_theme_3/src/main/java/Holo/Project/themes/gui3/GuiTheme3Provider.java`, `src/modules/holo_gui_theme_3/src/main/resources/fabric.mod.json` | Scaffold-only GUI theme pack остаётся allowed placeholder: `[WIP]` явно указан в metadata, provider честно возвращает `List.of()`, а TODO-маркеры прямо описывают отсутствие renderer/theme registration без маскировки под готовую GUI surface. |
| `src/modules/holo_hud_theme_2/src/main/java/Holo/Project/themes/hud2/HudTheme2Provider.java`, `src/modules/holo_hud_theme_2/src/main/resources/fabric.mod.json` | Scaffold-only HUD theme pack остаётся allowed placeholder: `[WIP]` явно указан в metadata, provider честно возвращает `List.of()`, а TODO-маркеры прямо описывают отсутствие renderer/theme registration без маскировки под готовую HUD surface. |
| `src/modules/holo_hud_theme_3/src/main/java/Holo/Project/themes/hud3/HudTheme3Provider.java`, `src/modules/holo_hud_theme_3/src/main/resources/fabric.mod.json` | Scaffold-only HUD theme pack остаётся allowed placeholder: `[WIP]` явно указан в metadata, provider честно возвращает `List.of()`, а TODO-маркеры прямо описывают отсутствие renderer/theme registration без маскировки под готовую HUD surface. |
| `src/modules/holo_gui_theme_1/src/main/java/Holo/Project/theme/gui/t1/window/component/AlphaComponent.java:41-42`, `src/modules/holo_gui_theme_1/src/main/java/Holo/Project/theme/gui/t1/window/component/SaturationComponent.java:37-38` | Shared color-picker assets из `holo_core` — осознанный pillar-resource contract; metadata dependency на `holo_core` задекларирована, ложного cross-module drift нет. |
| `src/modules/holo_gui_theme_1/src/main/java/Holo/Project/theme/gui/t1/component/ModuleCardComponent.java:1017-1036` | Переключение состояния feature идёт через `FeatureManagerService.enable()/disable()`, а не через direct mutation settings/state. |
| `src/modules/holo_gui_theme_1/src/main/java/Holo/Project/theme/gui/t1/component/FriendsListComponent.java`, `src/modules/holo_gui_theme_1/src/main/java/Holo/Project/theme/gui/t1/component/ConfigManagerComponent.java`, `src/modules/holo_gui_theme_1/src/main/java/Holo/Project/theme/gui/t1/component/PersonalInfoPageComponent.java` | TODO про server/config integration остаются честно задокументированным external dependency debt, не маскируют готовую production-функциональность. |

## D) Граф зависимостей (текстовый)

```text
holo_api <- holo_rendering
holo_api <- holo_core
holo_api <- holo_hooks
holo_api <- holo_dev_gui
holo_api <- holo_mainmenu
holo_api <- holo_features_part_1
holo_api <- holo_features_part_2
holo_api <- holo_features_part_3
holo_api <- holo_gui_theme_1
holo_api <- holo_gui_theme_2
holo_api <- holo_gui_theme_3
holo_api <- holo_hud_theme_1
holo_api <- holo_hud_theme_2
holo_api <- holo_hud_theme_3
holo_rendering <- holo_core
```

Проверка модульности:

- Подтверждено: `holo_api` не импортирует runtime-код из `holo_core`, feature-модулей или theme-модулей.
- Подтверждено: `holo_core` зависит только от `holo_api` и `holo_rendering`; forbidden imports в `theme`/`features` namespace в текущем pass не найдены.
- Подтверждено: shader assets `round_rect.*` реально нужны `holo_rendering`, поэтому они не dead resources.
- Подтверждено: `holo_gui_theme_1` не импортирует `Holo.Project.core.*` напрямую; сервисы получаютcя через `GuiThemeContext.services()`.
- Подтверждено: `holo_gui_theme_1` честно декларирует metadata dependency на `holo_core` из-за shared color-picker textures, а не из-за forbidden code-level coupling.

## E) Исправления (Diffs)

### FIX-1: Animation API JavaDoc

Файлы:

- `src/modules/holo_api/src/main/java/Holo/Project/api/animation/AnimationFactory.java`
- `src/modules/holo_api/src/main/java/Holo/Project/api/animation/Animation.java`

```diff
- Animation anim = AnimationFactory.decelerate(200);
+ AnimationFactory factory = services.require(AnimationFactory.class);
+ Animation anim = factory.decelerate(200);

- Animation hover = AnimationFactory.hover();
- Animation expand = AnimationFactory.expand();
+ Animation hover = factory.decelerate(200);
+ Animation expand = factory.backOut(250, 1.05);
```

Обоснование безопасности:

- Меняется только JavaDoc.
- Публичные сигнатуры и runtime-поведение не затронуты.

Проверка:

- `./gradlew.bat build` -> `BUILD SUCCESSFUL`

### FIX-4: удаление dead diagnostics DTO surface

Файл:

- `src/modules/holo_core/src/main/java/Holo/Project/core/diagnostics/DiagnosticsService.java`

```diff
- public DiagnosticsData collect() { ... }
- public record DiagnosticsData(...)
- public record ModuleInfo(...)
- public record FeatureInfo(...)
```

Обоснование безопасности:

- Поиск по workspace не дал ни одного живого call-site для `collect()` и record-типов.
- Runtime-путь `printDiagnostics()` сохранён без изменения.

Проверка:

- `./gradlew.bat build` -> `BUILD SUCCESSFUL`

### FIX-5: восстановление documentation surface в `ActivityServiceFileImpl`

Файл:

- `src/modules/holo_core/src/main/java/Holo/Project/core/activity/ActivityServiceFileImpl.java`

```diff
- * FALLBACK СЂРµР°Р»РёР·Р°С†РёСЏ ...
- * <h2>РќР°Р·РЅР°С‡РµРЅРёРµ</h2>
+ * FALLBACK реализация ...
+ * <h2>Назначение</h2>
```

Обоснование безопасности:

- Исправлены только комментарии и JavaDoc.
- Публичные сигнатуры и runtime-поведение не менялись.

Проверка:

- `./gradlew.bat build` -> `BUILD SUCCESSFUL`

### FIX-2: HUD service JavaDoc

Файлы:

- `src/modules/holo_api/src/main/java/Holo/Project/api/hud/HudManagerService.java`
- `src/modules/holo_api/src/main/java/Holo/Project/api/hud/HudElement.java`

```diff
- HudManagerService hud = ctx.services().get(HudManagerService.class);
+ HudManagerService hud = ctx.services().require(HudManagerService.class);

- ctx.services().get(HudManagerService.class).unregister(elementId());
+ ctx.services().require(HudManagerService.class).unregister(elementId());
```

Обоснование безопасности:

- Меняется только документация.
- Исправление синхронизирует JavaDoc с реальным контрактом `ServiceRegistry`.

Проверка:

- `./gradlew.bat build` -> `BUILD SUCCESSFUL`

### FIX-3: `CancellableEvent` as allowed extension point

Файл:

- `src/modules/holo_api/src/main/java/Holo/Project/api/event/CancellableEvent.java`

```diff
/**
 * Событие, которое можно отменить.
 *
+ * Reserved API extension point for modules that need cancellable events.
+ * EventBusImpl already honors this contract even when the base distribution
+ * has no built-in cancellable event classes.
 */
```

Обоснование безопасности:

- Удаление интерфейса было бы risk-change для downstream модулей.
- Документирование сохраняет совместимость и убирает ложный сигнал о ghost API.

Проверка:

- `./gradlew.bat build` -> `BUILD SUCCESSFUL`

### FIX-6: cleanup `ActivityCalendarComponent` documentation surface

Файл:

- `src/modules/holo_gui_theme_1/src/main/java/Holo/Project/theme/gui/t1/component/ActivityCalendarComponent.java`

```diff
- * 1:1 РїРѕСЂС‚ РѕСЂРёРіРёРЅР°Р»СЊРЅРѕРіРѕ ...
- // в”Ђв”Ђ Р“РµРѕРјРµС‚СЂРёСЏ ...
+ * 1:1 порт оригинального ...
+ // ── Геометрия ...
```

Обоснование безопасности:

- Меняются только JavaDoc и комментарии.
- Runtime-логика, сигнатуры и resource-usage не затронуты.

Проверка:

- `./gradlew.bat build` -> `BUILD SUCCESSFUL`

### FIX-7: sync `ColorWindow` example in `package-info`

Файл:

- `src/modules/holo_gui_theme_1/src/main/java/Holo/Project/theme/gui/t1/window/package-info.java`

```diff
- ColorWindow colorWindow = new ColorWindow(..., "Primary Color");
+ ColorWindow colorWindow = new ColorWindow(...);
```

Обоснование безопасности:

- Меняется только package-level JavaDoc пример.
- Исправление убирает ложный API-пример без затрагивания runtime.

Проверка:

- `./gradlew.bat build` -> `BUILD SUCCESSFUL`

## F) Итоговый статус

| Категория | Total | Fixed | Remaining | Blocked |
|-----------|-------|-------|-----------|---------|
| Dead Code | `1` | `1` | `0` | `0` |
| Hacks / Workarounds | `0` | `0` | `0` | `0` |
| Duplication | `0` | `0` | `0` | `0` |
| Architecture / Contracts | `2` | `2` | `0` | `0` |
| Code Quality / Docs | `5` | `4` | `1` | `0` |
| Resources / Config | `0` | `0` | `0` | `0` |

## G) Рекомендации для следующего чата

- Перейти к `holo_rendering` и повторить тот же line-by-line pass.
- Для `holo_api` отдельным небольшим проходом закрыть MEDIUM-долг по JavaDoc placement у `80` публичных типов.
- Не трогать документированные scaffold/placeholder-контракты без явного подтверждения, что они начали маскироваться под production surface.
- В `holo_core` не удалять deprecated compatibility anchors без доказательства external/binary non-usage; для `HudManager.setSettingsProvider(...)` такой anchor сейчас подтверждён.
