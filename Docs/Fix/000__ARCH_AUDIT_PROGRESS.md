# 🏗️ ARCHITECTURE AUDIT PROGRESS

> **Документ создан:** 2026-02-04  
> **Автор:** GitHub Copilot  
> **Статус:** ✅ COMPLETED — 2026-03-14 holo_hud_theme_3 sterility refresh synced
> **Последнее обновление:** 2026-03-14 (holo_hud_theme_3 sterility reopen synced, scaffold HUD contract reconfirmed, build verified)

> **Важно:** предыдущие записи в этом документе, утверждавшие, что `holo_features_part_3`,
> `holo_gui_theme_2/3` и `holo_hud_theme_2/3` уже удалены из workspace/runtime,
> оказались stale относительно фактического HEAD. Актуальным источником истины
> считается refresh от 2026-03-12 ниже.

## 2026-03-14 Sterility audit reopen - holo_hud_theme_3

- Повторно прочитан весь `holo_hud_theme_3`: `1` Java + `1` resource + `build.gradle.kts` (`3` файла, `53` строки).
- Подтверждено:
  - `fabric.mod.json` честно маркирует модуль как `[WIP]` и декларирует только `holo_api` / `holo_rendering` dependency surface;
  - `HudTheme3Provider` остаётся intentional scaffold: `provideThemes()` возвращает `List.of()`, TODO-маркеры явно описывают future work, а hidden provider/runtime drift отсутствует;
  - forbidden imports в `Holo.Project.core.*`, feature/hook/mainmenu/devgui implementation namespaces не найдены.
- Новых findings не подтверждено: scaffold-only placeholder semantics остались честными и не требуют reopen-fix.
- Build после проверки: `./gradlew.bat :holo_hud_theme_3:compileJava` -> `BUILD SUCCESSFUL`, затем `./gradlew.bat build` -> `BUILD SUCCESSFUL`.

## 2026-03-14 Sterility audit reopen - holo_hud_theme_2

- Повторно прочитан весь `holo_hud_theme_2`: `1` Java + `1` resource + `build.gradle.kts` (`3` файла, `53` строки).
- Подтверждено:
  - `fabric.mod.json` честно маркирует модуль как `[WIP]` и декларирует только `holo_api` / `holo_rendering` dependency surface;
  - `HudTheme2Provider` остаётся intentional scaffold: `provideThemes()` возвращает `List.of()`, TODO-маркеры явно описывают future work, а hidden provider/runtime drift отсутствует;
  - forbidden imports в `Holo.Project.core.*`, feature/hook/mainmenu/devgui implementation namespaces не найдены.
- Новых findings не подтверждено: scaffold-only placeholder semantics остались честными и не требуют reopen-fix.
- Build после проверки: `./gradlew.bat :holo_hud_theme_2:compileJava` -> `BUILD SUCCESSFUL`, затем `./gradlew.bat build` -> `BUILD SUCCESSFUL`.

## 2026-03-14 Sterility audit reopen - holo_gui_theme_3

- Повторно прочитан весь `holo_gui_theme_3`: `1` Java + `1` resource + `build.gradle.kts` (`3` файла, `53` строки).
- Подтверждено:
  - `fabric.mod.json` честно маркирует модуль как `[WIP]` и декларирует только `holo_api` / `holo_rendering` dependency surface;
  - `GuiTheme3Provider` остаётся intentional scaffold: `provideThemes()` возвращает `List.of()`, TODO-маркеры явно описывают future work, а hidden provider/runtime drift отсутствует;
  - forbidden imports в `Holo.Project.core.*`, feature/hook/mainmenu/devgui implementation namespaces не найдены.
- Новых findings не подтверждено: scaffold-only placeholder semantics остались честными и не требуют reopen-fix.
- Build после проверки: `./gradlew.bat :holo_gui_theme_3:compileJava` -> `BUILD SUCCESSFUL`, затем `./gradlew.bat build` -> `BUILD SUCCESSFUL`.

## 2026-03-14 Sterility audit reopen - holo_gui_theme_2

- Повторно прочитан весь `holo_gui_theme_2`: `1` Java + `1` resource + `build.gradle.kts` (`3` файла, `53` строки).
- Подтверждено:
  - `fabric.mod.json` честно маркирует модуль как `[WIP]` и декларирует только `holo_api` / `holo_rendering` dependency surface;
  - `GuiTheme2Provider` остаётся intentional scaffold: `provideThemes()` возвращает `List.of()`, TODO-маркеры явно описывают future work, а hidden provider/runtime drift отсутствует;
  - forbidden imports в `Holo.Project.core.*`, feature/hook/mainmenu/devgui implementation namespaces не найдены.
- Новых findings не подтверждено: scaffold-only placeholder semantics остались честными и не требуют reopen-fix.
- Build после проверки: `./gradlew.bat :holo_gui_theme_2:compileJava` -> `BUILD SUCCESSFUL`, затем `./gradlew.bat build` -> `BUILD SUCCESSFUL`.

## 2026-03-14 Sterility audit reopen - holo_features_part_3

- Повторно прочитан весь `holo_features_part_3`: `1` Java + `1` resource + `build.gradle.kts` (`3` файла, `48` строк).
- Подтверждено:
  - `fabric.mod.json` честно маркирует модуль как `[WIP]` и декларирует только `holo_api` / `holo_rendering` dependency surface;
  - `Part3FeatureProvider` остаётся intentional scaffold: `provideFeatures()` возвращает `List.of()`, TODO-маркеры явно описывают future work, а hidden provider/runtime drift отсутствует;
  - forbidden imports в `Holo.Project.core.*`, theme/hook/mainmenu implementation namespaces не найдены.
- Новых findings не подтверждено: scaffold-only placeholder semantics остались честными и не требуют reopen-fix.
- Build после проверки: `./gradlew.bat :holo_features_part_3:compileJava` -> `BUILD SUCCESSFUL`, затем `./gradlew.bat build` -> `BUILD SUCCESSFUL`.

## 2026-03-14 Sterility audit reopen - holo_features_part_2

- Повторно прочитан весь `holo_features_part_2`: `13` Java + `1` resource + `build.gradle.kts` (`15` файлов, `2756` строк).
- Подтверждено:
  - direct runtime imports в `Holo.Project.core.*`, GUI/HUD renderer implementation namespaces, hooks и mainmenu отсутствуют;
  - `Part2FeatureProvider` публикует живой HUD feature surface из `ArmorFeature`, `ConsumableFeature`, `CoolDownsFeature`, `HotBarFeature`, `HotKeysFeature`, `ModulesListFeature`, `PotionsFeature`, `WatermarkFeature` без ghost/provider drift;
  - helper enums/snapshot contracts (`ConsumableLayout`, `ConsumableItemType`, `WatermarkClientInfo`, `WatermarkSystemInfo`, potion/cooldown/hotkeys/modules snapshots) реально потребляются themed HUD/runtime path'ами.
- Закрыт один LOW config-semantics finding:
  - `WatermarkFeature.separatorGradient` больше не остаётся видимым вне `Mono`-режима при сохранённом `coloredSeparators=true`; conditional visibility снова совпадает с declared watermark settings contract.
- Новых `CRITICAL`/`HIGH` нарушений и reopen'а старых HUD feature-pack drift'ов не подтверждено.
- Build после правок: `./gradlew.bat :holo_features_part_2:compileJava` -> `BUILD SUCCESSFUL`, затем `./gradlew.bat build` -> `BUILD SUCCESSFUL`.

## 2026-03-14 Sterility audit reopen - holo_dev_gui

- Повторно прочитан весь `holo_dev_gui`: `12` Java + `1` resource + `build.gradle.kts` (`14` файлов, `1912` строк).
- Подтверждено:
  - direct imports в `Holo.Project.core.*` / feature implementation namespaces отсутствуют;
  - модуль остаётся optional dev-tool темой: `fabric.mod.json` публикует `holo:theme_gui`, а `DevGuiThemeProvider` честно регистрирует `DevGuiThemeRenderer`;
  - `UnsupportedSettingWidget` и degraded diagnostic rows в `DevMenuScreen` остаются намеренной dev-only surface, а не silent fallback/dead path.
- Закрыт один LOW documentation-only finding:
  - `build.gradle.kts` больше не содержит stale комментарии про «зависимость только от API» и теперь честно описывает split между `holo_api` и `holo_rendering`.
- Новых `CRITICAL`/`HIGH` нарушений и reopen'а старых dev-gui drift'ов не подтверждено.
- Build после правок: `./gradlew.bat :holo_dev_gui:compileJava` -> `BUILD SUCCESSFUL`, затем `./gradlew.bat build` -> `BUILD SUCCESSFUL`.

## 2026-03-14 Sterility audit reopen - holo_hud_theme_1

- Повторно прочитан весь `holo_hud_theme_1`: `11` Java + `1` resource + `build.gradle.kts` (`12` файлов, `2407` строк).
- Подтверждено:
  - direct runtime imports в `Holo.Project.core.*`, hook/mainmenu/devgui implementation namespaces отсутствуют;
  - `HudTheme1` и `HudTheme1Provider` остаются живым production theme contract, а `HudTextures` честно маршрутизирует shared HUD/hotbar assets в namespace `holo_core`;
  - MVP/GAP/TODO-комментарии renderer'ов остаются honest parity markers и не masquerade'ят finished 1:1 visual surface.
- Закрыт один LOW documentation-only finding:
  - stale комментарии в `HotKeysHudRenderer` и `WatermarkHudRenderer` синхронизированы с фактическим icon contract (`HudTextures.KEYS`, `HudTextures.HOLO`).
- Новых `CRITICAL`/`HIGH` нарушений и reopen'а старых resource/runtime drift'ов не подтверждено.
- Build после правок: `./gradlew.bat :holo_hud_theme_1:compileJava` -> `BUILD SUCCESSFUL`, затем `./gradlew.bat build` -> `BUILD SUCCESSFUL`.

## 2026-03-14 Sterility audit reopen - holo_features_part_1

- Повторно прочитан весь `holo_features_part_1`: `5` Java + `1` resource + `build.gradle.kts` (`7` файлов, `1962` строки).
- Подтверждено:
  - direct runtime imports в `Holo.Project.core.*`, GUI/HUD implementation namespaces и hooks отсутствуют;
  - `Part1FeatureProvider` публикует живой runtime surface из `LanguageFeature`, `NoFireFeature`, `StyleSwitcherFeature`, `ThemeFeature` без ghost/provider drift;
  - ранее закрытые missing-service, async dark-mode probe и warning-hygiene fixes остаются валидными, новых runtime regressions не найдено.
- Закрыт один LOW documentation-only finding:
  - из `ThemeFeature.querySystemDarkMode()` удалён stale комментарий от старой `ProcessBuilder`-эпохи; current feature contract честно делегирует probe в `SystemThemeService`.
- Новых `CRITICAL`/`HIGH` нарушений и reopen'а старых feature-pack drift'ов не подтверждено.
- Build после правок: `./gradlew.bat :holo_features_part_1:compileJava` -> `BUILD SUCCESSFUL`, затем `./gradlew.bat build` -> `BUILD SUCCESSFUL`.

## 2026-03-14 Sterility audit reopen - holo_hooks

- Повторно прочитан весь `holo_hooks`: `13` Java + `4` resources + `build.gradle.kts` (`18` файлов, `1590` строк).
- Подтверждено:
  - код-уровневых forbidden imports в `Holo.Project.core.*` / theme / feature implementation namespaces нет;
  - `fabric.mod.json` и `holo_hooks.mixins.json` соответствуют фактическому hook-layer contract;
  - mixin targets и localized resources для connect/loading/keybind surface реально используются consumer-path'ами.
- Закрыт один LOW documentation-only finding:
  - `build.gradle.kts` больше не содержит stale комментарий про «зависимость только от API» и честно описывает реальный dependency split между `holo_api` и `holo_rendering`.
- Reconfirmed `NON-FINDING / ALLOWED CONTRACT`:
  - GAP-комментарии в `MixinInGameHud` / `MixinItemCooldownManager` остаются честной parity-документацией original-vs-recode;
  - one-shot `WARN/ERROR` fallback-ветки в loading/title/splash/bind polling уже не являются silent degradation;
  - i18n drift по loading/connect/keybind строкам остаётся закрытым: строки вынесены в `assets/holo_hooks/lang/*.json`.
- Build после правок: `./gradlew.bat :holo_hooks:compileJava` -> `BUILD SUCCESSFUL`.

## 2026-03-14 Sterility audit reopen - holo_rendering

- Повторно прочитан весь `holo_rendering`: `8` Java + `8` resources + `build.gradle.kts` (`17` файлов, `1601` строк).
- Подтверждено:
  - `fabric.mod.json` уже честно декларирует `holo_api`, поэтому старый metadata drift закрыт и не reopen'ится;
  - shared shader/resource contract `round_rect` между `holo_rendering` и `holo_api` явно описан в `build.gradle.kts` и не является скрытым нарушением;
  - `StringUtil.wrapLines(...)`, `Fonts.init()`, `ShapeRenderer.draw*`, `ScissorStack.push/pop(...)` и animated-gradient text surface имеют реальные live call-sites.
- Закрыт один LOW quality finding:
  - `StringUtil.wrapLines(...)` больше не расходится с собственным JavaDoc и теперь возвращает immutable result через `List.copyOf(...)`.
- Reconfirmed remaining HIGH TECH_DEBT:
  - `holo_rendering` всё ещё остаётся split-package модулем: concrete rendering/font impl-классы физически живут в отдельном модуле, но публикуются в `Holo.Project.api.*` namespace.
- Не эскалировано выше `NON-FINDING / ALLOWED CONTRACT` в текущем reopen-pass:
  - system-font fallback в `GlyphMap`;
  - explicit GL-state toggles в `ShapeRenderer`;
  - session-scope glyph texture cache без явного unload-path.
- Build после правок: `./gradlew.bat :holo_rendering:compileJava` -> `BUILD SUCCESSFUL`, затем `./gradlew.bat build` -> `BUILD SUCCESSFUL`.

## 2026-03-14 Sterility audit reopen - holo_core

- Повторно прочитан `holo_core`: `25` Java + `258` resources + `build.gradle.kts` (`284` файлов суммарно).
- Text surface дочитан полностью: `46` текстовых resource-файлов (`.json`, `.ini`, `.glsl`, `.vsh`, `.fsh`, `.svg`).
- Новых `CRITICAL`/`HIGH` архитектурных нарушений и cross-module import drift не подтверждено.
- Закрыты два MEDIUM quality/dead-surface findings:
  - `DiagnosticsService` больше не тащит мёртвый structured DTO surface (`collect()`, `DiagnosticsData`, `ModuleInfo`, `FeatureInfo`), который не имел live call-sites;
  - `ActivityServiceFileImpl` больше не содержит повреждённый mojibake documentation surface; комментарии и JavaDoc приведены к читаемому виду без изменения runtime.
- Дополнительно подтверждено как `ALLOWED / NON-FINDING`:
  - `HudManager.setSettingsProvider(...)` и legacy `settingsProvider` оставлены как документированная deprecated compatibility surface;
  - file-backed fallback services в `holo_core` остаются честными fallback-реализациями, а не маскируемым production-path.
- Build после правок: `./gradlew.bat build` -> `BUILD SUCCESSFUL`.

## 2026-03-14 Sterility audit reopen - holo_api

- Повторно прочитан весь `holo_api`: `108` Java + `5` resources + `build.gradle.kts` (`114` файлов, `7159` строк после текущих doc-fix'ов).
- Новых `CRITICAL`/`HIGH` архитектурных нарушений не подтверждено.
- Закрыты три MEDIUM contract-doc drift'а:
  - `AnimationFactory` / `Animation` больше не показывают несуществующие статические helper methods;
  - `HudManagerService` / `HudElement` приведены к реальному DI-контракту `ServiceRegistry.require(...)`;
  - `CancellableEvent` явно задокументирован как разрешённый API extension-point, а не dead interface.
- Подтверждён remaining MEDIUM TECH_DEBT: `80` публичных API-типов всё ещё несут package-level JavaDoc вместо type-level JavaDoc.
- Build после правок: `./gradlew.bat build` -> `BUILD SUCCESSFUL`.

## 2026-03-14 Sterility audit reopen - holo_gui_theme_1

- Повторно прочитан весь `holo_gui_theme_1`: `54` Java + `16` resources + `build.gradle.kts` (`71` файл, `12188` текстовых строк + `15` PNG resource paths).
- Новых `CRITICAL`/`HIGH` архитектурных нарушений и import drift не подтверждено.
- Подтверждено:
  - direct imports из `Holo.Project.core.*` отсутствуют;
  - feature toggle path идёт через `FeatureManagerService`, а не через direct mutation state;
  - shared color-picker textures из `holo_core` являются разрешённым pillar-resource contract и подкреплены `fabric.mod.json` depends.
- Закрыты два local documentation findings:
  - `ActivityCalendarComponent` больше не содержит mojibake documentation surface;
  - `window/package-info.java` больше не показывает stale `ColorWindow` ctor-example.
- Build после правок: `./gradlew.bat build` -> `BUILD SUCCESSFUL`.

## 2026-03-13 Final sync

- Полный sterility-аудит workspace закрыт: line-by-line прочитаны все `15` модулей, включая scaffold-only packs.
- `holo_features_part_2` дочитан целиком; подтверждён только один low-level layering scar в `HotBarFeature`, безопасно убран без изменения runtime semantics.
- `holo_features_part_3`, `holo_gui_theme_2/3`, `holo_hud_theme_2/3` перепроверены как **ALLOWED PLACEHOLDER**:
  - `fabric.mod.json` честно помечен `[WIP]`;
  - provider'ы возвращают `List.of()`;
  - production surface не маскируется;
  - `./gradlew.bat build` остаётся зелёным.
- `holo_hud_theme_1` дочитан целиком:
  - скрытый resource-contract `holo_hud_theme_1 -> holo_core` формализован: shared HUD/hotbar textures оставлены в `holo_core`, а тема теперь явно зависит от `holo_core` как pillar;
  - закрыты silent/debug-only degradation paths в themed HUD renderers: abnormal missing-service/service-failure branches теперь поднимают one-shot `WARN/ERROR`.
- Финальная верификация после полного прохода: `./gradlew.bat build` → `BUILD SUCCESSFUL`.
- Текущий архитектурный вывод: на активной workspace surface неподтверждённых нарушений модульности не осталось; остаток — только явно задокументированный TECH_DEBT и разрешённые placeholder-паки.

## 2026-03-12 Refresh

- Повторная инвентаризация HEAD показала, что `settings.gradle.kts` всё ещё включал
  scaffold-only модули `holo_features_part_3`, `holo_gui_theme_2/3`,
  `holo_hud_theme_2/3`, а `BuildREADY/mods` публиковал их JAR.
- Был выполнен пробный cleanup, но затем по явному решению пользователя scaffold-модули
  восстановлены как допустимая часть workspace/runtime surface.
- Актуальное решение на 2026-03-12:
  - scaffold-модули сохранены в `settings.gradle.kts` и source tree;
  - `ClientConfigService` Javadoc снова явно описывает отсутствие основной системы
    и наличие запасной реализации в `holo_core`;
  - `collectJars` по-прежнему очищает `BuildREADY/mods` перед копированием артефактов.
- Build после восстановления: `./gradlew.bat build` → `BUILD SUCCESSFUL`.
- Дополнительный refresh по `holo_api` (2026-03-12):
  - повторно прочитаны 100% файлов модуля: `106` Java + `5` resources + `build.gradle.kts`;
  - подтверждено: `holo_api` не импортирует runtime-код из `holo_core`/theme/feature модулей (`rg "^import Holo\\.Project\\.(?!api)"` → `0 hits`);
  - исправлен anti-fallback в `AbstractSetting.notifyListeners()`:
    listener exception больше не уходит в debug-only suppression, а логируется через `HoloLogger.error(...)`;
  - исправлен `this-escape`/warning-smell в `AbstractFeatureSettings`: `register(...)` сделан `final`, unchecked cast заменён на `type.cast(...)`;
  - 13 марта 2026 закрыты остаточные DSL/GUI-contract gaps:
    - `Feature` теперь расширяет `DescribedFeature`, а production feature-классы поставляют реальные `description()`;
    - в `holo_api` добавлены `BindSettingImpl` и `TextSettingImpl`, так что reference DSL снова покрывает live GUI surface.
- Дополнительный refresh по `holo_core` (2026-03-12):
  - повторно прочитаны 100% файлов модуля: `25` Java + `41` text resources + `build.gradle.kts`; бинарные ресурсы `217/217` проверены поштучно по path/reference;
  - восстановлен thread-safe lazy contract `ServiceRegistryImpl.get(...)`: lazy path синхронизирован, unchecked casts убраны, `supplier.get() == null` больше не маскируется;
  - `HudManager` больше не нарушает HUD-контракт: при отсутствии themed renderer используется vanilla fallback `HudElement.render(...)`, а не silent drop;
  - `EventBusImpl`, `ThemeManager`, `HudManager` и file-backed core-сервисы больше не режут диагностику до `e.getMessage()`: stack trace логируется целиком;
  - `SettingSerializer.safeApply(...)` больше не делает config-degradation silently when debug is off: invalid persisted value теперь поднимает `WARN`;
  - удалён dead resource `assets/holo_core/sounds/brick.ogg`;
  - build после core-pass: `./gradlew.bat build` → `BUILD SUCCESSFUL`.

### 2026-03-13: Sterility audit refresh — `holo_dev_gui`

- Повторно прочитаны 100% файлов модуля: `11` Java + `1` resource + `build.gradle.kts`.
- Подтверждён и закрыт runtime contract drift в `DevGuiThemeRenderer`: render-path больше не смешивает raw window mouse coordinates со scaled `Screen`-координатами.
- `DevMenuScreen.refreshData()` больше не держит stale `FeatureManagerService` после неуспешного refresh; диагностика feature collection теперь логирует полный exception и оставляет честную degraded row.
- Нижняя status-bar Dev GUI больше не деградирует silently: `buildThemeInfo()` показывает явный marker `Themes: unavailable`, а `resolveCoreServices()` больше не прячет exception за debug-only logging.
- Удалён подтверждённый dead UI surface в `DevMenuScreen` (`PANEL_RADIUS`, лишний `index` plumbing в `renderToggleButton(...)`).
- 13 марта 2026 закрыт остаточный TECH_DEBT модуля: `SettingWidgetFactory` больше не возвращает `null`, unsupported setting types показываются через read-only `UnsupportedSettingWidget`.
- Verification:
  - `./gradlew.bat :holo_dev_gui:compileJava` → `BUILD SUCCESSFUL`
  - `./gradlew.bat build` → `BUILD SUCCESSFUL`

### 2026-03-13: Sterility audit refresh — `holo_features_part_1`

- Повторно прочитаны 100% файлов модуля: `5` Java + `1` resource + `build.gradle.kts`.
- `StyleSwitcherFeature` больше не делает silent no-op при отсутствии `ThemeManagerService`: missing-service branch логируется через one-shot `WARN`, а feature автоматически досинхронизирует styles, если сервис появляется позже.
- `ThemeFeature` больше не фиксирует override settings surface в урезанном виде при поздней инициализации `ThemeManagerService`: `buildOverrides()` теперь допускает поздний sync новых targets, а health-check честно отдаёт degraded status, если менеджер тем недоступен.
- Async system-theme probe в `ThemeFeature` больше не режет failure до debug-only строки: abnormal completion теперь поднимает full error signal с one-shot защитой от spam.
- `NoFireFeature` / `NoFireFeatureSettings` сделаны `final`, чтобы убрать compile-warning `[this-escape]` и выровнять модуль по warning hygiene остальных feature settings.
- Verification:
  - `./gradlew.bat :holo_features_part_1:compileJava --rerun-tasks` → `BUILD SUCCESSFUL`
  - `./gradlew.bat build` → `BUILD SUCCESSFUL`

---

## 📋 Содержание

1. [Scope](#scope)
2. [Dependency Graph](#dependency-graph)
3. [Нарушения модульности](#нарушения-модульности)
4. [Нарушения импортов](#нарушения-импортов)
5. [Нарушения fallback политики](#нарушения-fallback-политики)
6. [План фиксов](#план-фиксов)
7. [История изменений](#история-изменений)

---

## Scope

### Проверяемые модули

| Модуль | Тип | Должен зависеть от | Статус проверки |
|--------|-----|-------------------|-----------------|
| `holo_api` | API | (ничего) | ✅ DONE |
| `holo_rendering` | Rendering Base | `holo_api` (metadata/resource contract) | ✅ DONE |
| `holo_core` | Core | `holo_api`, `holo_rendering` | ✅ DONE |
| `holo_hooks` | Infrastructure | `holo_api`, `holo_core`, `holo_rendering` | ✅ DONE |
| `holo_dev_gui` | Dev Tool | `holo_api`, `holo_rendering` | ✅ DONE |
| `holo_mainmenu` | Feature | `holo_api`, `holo_core`, `holo_rendering` | ✅ DONE |
| `holo_features_part_1` | Feature | `holo_api`, `holo_rendering` | ✅ DONE |
| `holo_features_part_2` | Feature | `holo_api`, `holo_rendering` | ✅ DONE |
| `holo_features_part_3` | Feature | `holo_api`, `holo_rendering` | ✅ DONE |
| `holo_gui_theme_1` | Theme | `holo_api`, `holo_rendering`, `holo_core` | ✅ FIXED |
| `holo_gui_theme_2` | Theme | `holo_api`, `holo_rendering` | ✅ DONE |
| `holo_gui_theme_3` | Theme | `holo_api`, `holo_rendering` | ✅ DONE |
| `holo_hud_theme_1` | Theme | `holo_api`, `holo_rendering`, `holo_core` | ✅ DONE |
| `holo_hud_theme_2` | Theme | `holo_api`, `holo_rendering` | ✅ DONE |
| `holo_hud_theme_3` | Theme | `holo_api`, `holo_rendering` | ✅ DONE |

---

## Dependency Graph

### Фактический граф (по build.gradle.kts)

```
                    ┌───────────┐
                    │ holo_api  │  ← 0 зависимостей
                    └─────┬─────┘
                          │
     ┌────────────────────┼────────────────────┐
     │                    │                    │
     ↓                    ↓                    ↓
┌─────────┐        ┌───────────┐        ┌─────────────┐
│holo_core│        │holo_hooks │        │holo_dev_gui │
└────┬────┘        └───────────┘        └─────────────┘
     │                                        
     │   (runtime linking via ServiceRegistry)
     ↓                                        
┌─────────────┐  ┌──────────────────┐  ┌────────────────┐
│holo_mainmenu│  │holo_features_p1-3│  │holo_gui_theme_*│
└─────────────┘  └──────────────────┘  └────────────────┘
```

### Анализ Gradle зависимостей

| Модуль | `implementation(project(...))` | Статус |
|--------|-------------------------------|--------|
| `holo_api` | — | ✅ OK |
| `holo_rendering` | — (`fabric.mod.json` зависит от `holo_api` ради shader-assets) | ✅ OK |
| `holo_core` | `:holo_api`, `:holo_rendering` | ✅ OK |
| `holo_hooks` | `:holo_api`, `:holo_rendering` | ✅ OK |
| `holo_dev_gui` | `:holo_api`, `:holo_rendering` | ✅ OK |
| `holo_mainmenu` | `:holo_api`, `:holo_rendering` | ✅ OK |
| `holo_features_part_1` | `:holo_api`, `:holo_rendering` | ✅ OK |
| `holo_features_part_2` | `:holo_api`, `:holo_rendering` | ✅ OK |
| `holo_features_part_3` | `:holo_api`, `:holo_rendering` | ✅ OK |
| `holo_gui_theme_1` | `:holo_api`, `:holo_rendering` | ✅ OK |
| `holo_gui_theme_2` | `:holo_api`, `:holo_rendering` | ✅ OK |
| `holo_gui_theme_3` | `:holo_api`, `:holo_rendering` | ✅ OK |
| `holo_hud_theme_1` | `:holo_api`, `:holo_rendering` | ✅ OK |
| `holo_hud_theme_2` | `:holo_api`, `:holo_rendering` | ✅ OK |
| `holo_hud_theme_3` | `:holo_api`, `:holo_rendering` | ✅ OK |

**Gradle уровень: ✅ ВСЕ МОДУЛИ СООТВЕТСТВУЮТ ПРАВИЛАМ**

---

## Нарушения модульности

### Fabric-level зависимости (`fabric.mod.json` → `depends`)

| Модуль | Зависимости в `depends` | Нарушение | Статус |
|--------|------------------------|-----------|--------|
| `holo_api` | `fabricloader`, `minecraft`, `java` | — | ✅ OK |
| `holo_rendering` | + `holo_api` | — | ✅ OK (shader/resource contract) |
| `holo_core` | + `holo_api`, `holo_rendering` | — | ✅ OK |
| `holo_hooks` | + `holo_api`, `holo_core`, `holo_rendering` | — | ✅ OK |
| `holo_dev_gui` | + `holo_api`, `holo_rendering` | — | ✅ OK |
| `holo_mainmenu` | + `holo_api`, `holo_core`, `holo_rendering` | — | ✅ OK |
| `holo_features_part_1` | + `holo_api`, `holo_rendering` | — | ✅ OK |
| `holo_features_part_2` | + `holo_api`, `holo_rendering` | — | ✅ OK |
| `holo_gui_theme_1` | + `holo_api`, `holo_rendering`, `holo_core` | — | ✅ OK |
| `holo_hud_theme_1` | + `holo_api`, `holo_rendering`, `holo_core` | — | ✅ OK |

### Детали обновлённого metadata-контракта: `holo_mainmenu` + `holo_rendering`

**Файлы:** `src/modules/holo_mainmenu/src/main/resources/fabric.mod.json`, `src/modules/*/src/main/resources/fabric.mod.json`

```json
"depends": {
    "holo_api": "*",
    "holo_core": "*",
    "holo_rendering": "*"
}
```

**Новый вывод sterility-аудита:** semantically incomplete metadata устранён в двух местах:
- `holo_mainmenu` теперь честно объявляет обязательный `holo_core`;
- все active consumer-модули, которые реально используют rendering-классы, теперь объявляют `holo_rendering` в `depends`.

**Рекомендация:**
1. не допускать расхождения `build.gradle.kts` ↔ `fabric.mod.json` при следующих split/cleanup-итерациях;
2. если shader-assets будут вынесены из `holo_api`, синхронно пересмотреть metadata-контракт `holo_rendering`.

---

## Нарушения импортов

### Код-уровень (import statements)

| Модуль | Импорты из `Holo.Project.core.*` | Статус |
|--------|----------------------------------|--------|
| `holo_gui_theme_1` | 0 | ✅ OK |
| `holo_features_part_1` | 0 | ✅ OK |
| `holo_features_part_2` | 0 | ✅ OK |
| `holo_features_part_3` | 0 | ✅ OK |
| `holo_dev_gui` | 0 | ✅ OK |
| `holo_hooks` | 0 | ✅ OK |
| `holo_mainmenu` | 0 | ✅ OK |
| `holo_hud_theme_*` | 0 | ✅ OK |
| `holo_gui_theme_2-3` | 0 | ✅ OK |

**Код-уровень: ✅ ВСЕ МОДУЛИ СООТВЕТСТВУЮТ ПРАВИЛАМ**

Предыдущий аудит (см. `002__MODULAR_ARCHITECTURE_FIX.md`) успешно устранил все нарушения импортов.

---

## Нарушения fallback политики

### Обнаруженные "тупые fallback"

| Файл | Строка | Тип нарушения | Описание | Статус |
|------|--------|---------------|----------|--------|
| `holo_gui_theme_1/.../Animations.java` | 49-50 | ✅ FIXED | Rate-limited логирование добавлено | ✅ DONE |
| `holo_core/.../HoloGuiHostScreen.java` | 81-89 | ✅ VISIBLE | `renderFallback()` показывает сообщение | ✅ OK |
| `holo_core/.../GuiScreenServiceImpl.java` | 92 | ✅ VISIBLE | Fallback на дефолтную тему с логом | ✅ OK |
| `holo_hooks/.../MixinTitleScreen.java` | 76 | ✅ FIXED | Debug-лог добавлен | ✅ DONE |
| `holo_core/.../FeatureManager.java` | 322 | ✅ FIXED | Debug-лог добавлен | ✅ DONE |
| `holo_dev_gui/.../DevMenuScreen.java` | 336 | ✅ FIXED | Debug-лог добавлен (Phase 4) | ✅ DONE |
| `holo_dev_gui/.../DevMenuHostScreen.java` | 234 | ✅ FIXED | Debug-лог добавлен (Phase 4) | ✅ DONE |
| `holo_api/.../AbstractSetting.java` | 150 | ✅ FIXED | Listener exception переведён из debug-only suppression в `ERROR` лог | ✅ DONE |

### Детали нарушений

#### 1. `Animations.java` — FallbackAnimationFactory (MEDIUM PRIORITY)

**Файл:** `src/modules/holo_gui_theme_1/src/main/java/Holo/Project/theme/gui/t1/util/Animations.java:49-50`

```java
// ❌ ПРОБЛЕМА: Создаёт fallback без логирования
if (factory == null) {
    // Fallback — создаём простую реализацию
    factory = new FallbackAnimationFactory();
}
```

**Нарушение:** Silent fallback — создаётся заменяющая реализация без:
- Логирования (даже однократного)
- Маркера DEGRADED статуса
- Видимого индикатора

**Решение:**
```java
if (factory == null) {
    // Логируем ОДИН раз
    HoloLogger.warn("AnimationFactory not available, using fallback (reduced animations)");
    factory = new FallbackAnimationFactory();
}
```

#### 2. `MixinTitleScreen.java` — Silent return (LOW PRIORITY)

**Файл:** `src/modules/holo_hooks/src/main/java/Holo/Project/hooks/mixin/MixinTitleScreen.java:76`

```java
if (holoScreen == null) {
    // Не удалось создать экран → fallback на ванильное меню
    return;  // ❌ Молча возвращается без сигнала
}
```

**Нарушение:** В release режиме пользователь не узнает, почему показано ванильное меню.

**Решение:** Это допустимый случай — ванильное меню — корректный fallback. Но добавить debug-лог:
```java
if (holoScreen == null) {
    HoloLogger.debug("Holo main menu screen creation returned null, showing vanilla menu");
    return;
}
```

#### 3. `FeatureManager.java` — Ignored exception (LOW PRIORITY)

**Файл:** `src/modules/holo_core/src/main/java/Holo/Project/core/feature/FeatureManager.java:322`

```java
try {
    entry.feature.settings().enabled().setValue(false);
    entry.feature.onDisable(featureContext);
} catch (Exception ignored) {
    // Игнорируем ошибки при аварийном отключении
}
```

**Нарушение:** Полностью глушит исключения при аварийном отключении фичи.

**Решение:** Логировать как DEBUG (не ERROR, чтобы не путать с основной проблемой):
```java
} catch (Exception e) {
    HoloLogger.debug("Error during emergency disable of '{}': {}", 
        entry.feature.id(), e.getMessage());
}
```

---

## План фиксов

### Phase 1: Fabric-level зависимость (HIGH)

| # | Задача | Файл | Статус |
|---|--------|------|--------|
| 1.1 | Удалить `"holo_core": "*"` из depends | `holo_mainmenu/.../fabric.mod.json` | ✅ DONE |
| 1.2 | Добавить `suggests` вместо `depends` | `holo_mainmenu/.../fabric.mod.json` | ✅ DONE |
| 1.3 | Проверить компиляцию | `gradlew build` | ✅ DONE |

### Phase 2: Fallback visibility (MEDIUM)

| # | Задача | Файл | Статус |
|---|--------|------|--------|
| 2.1 | Добавить лог при создании FallbackAnimationFactory | `Animations.java` | ✅ DONE |
| 2.2 | Rate-limit лог (только первый раз) | `Animations.java` | ✅ DONE |

### Phase 3: Silent catches (LOW)

| # | Задача | Файл | Статус |
|---|--------|------|--------|
| 3.1 | Добавить debug-лог в MixinTitleScreen | `MixinTitleScreen.java` | ✅ DONE |
| 3.2 | Добавить debug-лог при emergency disable | `FeatureManager.java` | ✅ DONE |

### Phase 4: Дополнительные silent catches (2026-02-04 вечер)

| # | Задача | Файл | Статус |
|---|--------|------|--------|
| 4.1 | Добавить debug-лог в DevMenuScreen.resolveCoreServices() | `DevMenuScreen.java:336` | ✅ DONE |
| 4.2 | Добавить debug-лог в DevMenuHostScreen.resolveCoreServices() | `DevMenuHostScreen.java:234` | ✅ DONE |
| 4.3 | Добавить debug-лог в AbstractSetting.notifyListeners() | `AbstractSetting.java:150` | ✅ DONE |

---

## История изменений

### 2026-02-04: Initial audit + All fixes completed

**Выполнено:**
- Полный аудит всех `build.gradle.kts` (14 файлов)
- Полный аудит всех `fabric.mod.json` (14 файлов)
- Код-аудит импортов во всех feature/theme модулях
- Поиск fallback-нарушений
- Создание документа прогресса

**Найдено:**
- 1 нарушение Fabric-level зависимости (`holo_mainmenu` → `holo_core`)
- 0 нарушений Gradle-level зависимостей (все исправлены ранее)
- 0 нарушений импортов на код-уровне (все исправлены ранее)
- 3 нарушения fallback политики (разной критичности)

**Исправлено (все 4 нарушения):**
1. ✅ `holo_mainmenu/fabric.mod.json` — заменил `depends` на `suggests` для `holo_core`
2. ✅ `Animations.java` — добавил rate-limited логирование при создании fallback
3. ✅ `MixinTitleScreen.java` — добавил debug-лог при fallback на vanilla
4. ✅ `FeatureManager.java` — заменил `ignored` на debug-лог

**Проверки:**
- ✅ `gradlew build` — успешно собрано 14 JAR файлов
- ✅ Все модули компилируются без ошибок (только deprecation warnings)
- ✅ Архитектура модульности соответствует правилам

**Следующие шаги (для следующего чата):**
- Runtime тестирование модуля без `holo_core`
- Проверка поведения fallback в реальной игре
- Аудит остальных потенциальных silent failures

### 2026-02-04 (вечер): Глубокий переаудит — Phase 4

**Выполнено:**
- Повторный полный аудит всех `build.gradle.kts` (14 файлов)
- Повторный полный аудит всех `fabric.mod.json` (14 файлов)
- Глубокий grep-аудит всех `catch` блоков в проекте
- Поиск silent returns без логирования

**Верифицировано:**
- ✅ 0 нарушений Gradle-level зависимостей
- ✅ 0 нарушений Fabric-level зависимостей (mainmenu использует suggests)
- ✅ 0 нарушений импортов кросс-модульных

**Найдено 3 НОВЫХ silent catch нарушения:**
1. `DevMenuScreen.java:336` — catch без лога в resolveCoreServices()
2. `DevMenuHostScreen.java:234` — catch без лога в resolveCoreServices()
3. `AbstractSetting.java:150` — catch без лога в notifyListeners()

**Исправлено (все 3 нарушения):**
1. ✅ `DevMenuScreen.java` — добавлен импорт HoloLogger + debug-лог
2. ✅ `DevMenuHostScreen.java` — добавлен импорт HoloLogger + debug-лог
3. ✅ `AbstractSetting.java` — добавлен импорт HoloLogger + debug-лог с id настройки

**Проверки:**
- ✅ `gradlew build` — успешно собрано 14 JAR файлов
- ✅ Все модули компилируются без ошибок (только 1 this-escape warning)

**Статус архитектуры: ✅ ПОЛНОСТЬЮ СООТВЕТСТВУЕТ ПРАВИЛАМ**

**Следующие шаги (для следующего чата):**
- Runtime тестирование всех fallback путей
- Stress-тест FeatureManager с намеренными ошибками
- Проверка DEGRADED статусов при отсутствии тем/ресурсов

### 2026-02-04 (ночь): Полный контрольный переаудит — Phase 5

**Выполнено:**
- Полный переаудит всех 14 `build.gradle.kts` модулей
- Полный переаудит всех 14 `fabric.mod.json` (src/main/resources)
- Глубокий grep-поиск всех `catch` блоков в рекоде
- Grep-поиск всех `fallback|Fallback|FALLBACK` вхождений
- Grep-поиск всех `return null` для анализа silent returns
- Grep-поиск `ignored|suppress|silence` паттернов
- Проверка кросс-модульных импортов:
  - `holo_features_*` → `Holo.Project.core.*` — 0 нарушений
  - `holo_gui_theme_*` → `Holo.Project.core.*` — 0 нарушений
  - `holo_hud_theme_*` → `Holo.Project.core.*` — 0 нарушений
  - `holo_mainmenu` → `Holo.Project.core.*` — 0 нарушений
  - `holo_dev_gui` → `Holo.Project.core.*` — 0 нарушений
- Проверка межмодульных импортов (feature→feature, theme→theme) — 0 нарушений

**Верифицированные файлы (Gradle):**
- ✅ `holo_api/build.gradle.kts` — 0 зависимостей проекта
- ✅ `holo_core/build.gradle.kts` — `:holo_api`, `:holo_rendering`
- ✅ `holo_hooks/build.gradle.kts` — `:holo_api`, `:holo_rendering`
- ✅ `holo_dev_gui/build.gradle.kts` — `:holo_api`, `:holo_rendering`
- ✅ `holo_mainmenu/build.gradle.kts` — `:holo_api`, `:holo_rendering`
- ✅ `holo_features_part_1/build.gradle.kts` — `:holo_api`, `:holo_rendering`
- ✅ `holo_features_part_2/build.gradle.kts` — `:holo_api`, `:holo_rendering`
- ✅ `holo_features_part_3/build.gradle.kts` — `:holo_api`, `:holo_rendering`
- ✅ `holo_gui_theme_1/build.gradle.kts` — `:holo_api`, `:holo_rendering`
- ✅ `holo_gui_theme_2/build.gradle.kts` — `:holo_api`, `:holo_rendering`
- ✅ `holo_gui_theme_3/build.gradle.kts` — `:holo_api`, `:holo_rendering`
- ✅ `holo_hud_theme_1/build.gradle.kts` — `:holo_api`, `:holo_rendering`
- ✅ `holo_hud_theme_2/build.gradle.kts` — `:holo_api`, `:holo_rendering`
- ✅ `holo_hud_theme_3/build.gradle.kts` — `:holo_api`, `:holo_rendering`

**Верифицированные файлы (Fabric):**
- ✅ `holo_core/fabric.mod.json` — `depends: holo_api, holo_rendering`
- ✅ `holo_mainmenu/fabric.mod.json` — `depends: holo_api, holo_core, holo_rendering`
- ✅ `holo_hooks/fabric.mod.json` — `depends: holo_api, holo_core, holo_rendering` (допустимо — инфраструктура)
- ✅ Все feature/theme модули, включая scaffold-only packs, объявляют `depends: holo_api, holo_rendering`; placeholder-паки дополнительно честно помечены `[WIP]`

**Проверенные catch-блоки (все с логированием):**
- `MainMenuServiceImpl.java:97,127` — ✅ LOGGER.error
- `DevMenuHostScreen.java:235` — ✅ HoloLogger.debug (Phase 4 fix)
- `DevMenuScreen.java:170,337` — ✅ HoloLogger.debug (Phase 4 fix)
- `AbstractSetting.java:151` — ✅ HoloLogger.debug (Phase 4 fix)
- `ThemeManager.java:146,176` — ✅ HoloLogger.error
- `HoloGuiHostScreen.java:325` — ✅ HoloLogger.error
- `EventBusImpl.java:84` — ✅ HoloLogger.error
- `FeatureManager.java:108,141,180,212,265,287,297,322` — ✅ все с HoloLogger
- `HoloConfig.java:85,108` — ✅ HoloLogger.error

**Допустимые NumberFormatException без лога (ожидаемый user input):**
- `ColorEditorComponent.java:375` — парсинг hex цвета от пользователя → fallback на текущий цвет ✅ OK
- `HoloApiVersion.java:59` — парсинг версии строки → return false ✅ OK

**Fallback-места (проверены на соответствие политике):**
- `Animations.java:53-59` — ✅ FallbackAnimationFactory с rate-limited логом
- `StyleSwitcherFeature.java:151,171,269,284` — ✅ fallback с HoloLogger.warn
- `MixinTitleScreen.java:77` — ✅ HoloLogger.debug (Phase 3 fix)
- `ThemeManager.java:39-41` — ✅ FALLBACK_*_THEME_ID — только дефолтные ID, с логом при использовании

**Результат проверки:**
```
gradlew build → BUILD SUCCESSFUL in 20s
100 actionable tasks: 100 up-to-date
```

**Статус: ✅ ВСЕ ПРАВИЛА СОБЛЮДЕНЫ. НАРУШЕНИЙ НЕ ОБНАРУЖЕНО.**

### 2026-03-07: Sterility audit refresh — `holo_api`

**Что перепроверено:**
- 100% исходников `holo_api` (`96` Java + `5` resources + `build.gradle.kts`)
- cross-module usages concrete типов из `holo_api`
- resource/config консистентность `holo_api`

**Новые результаты:**
- ⚠️ Обнаружено, что `holo_api` не является «чистым API» в строгом смысле:
    - `build.gradle.kts:10` декларирует слой чистых контрактов
    - фактически модуль содержит concrete/runtime классы: `AbstractSetting`, `AbstractFeatureSettings`, `ShapeRenderer`, `FontRenderer`, palette implementations
    - внешние модули импортируют concrete impl напрямую
- ⚠️ `Fonts.java:67` жёстко связан с `assets/holo_core/fonts/...`
- ✅ Удалена битая icon-ссылка из `holo_api/fabric.mod.json`
- ✅ Исправлена устаревшая документация в `ShapeRenderer.java`
- ✅ Усилено debug-логирование listener exception в `AbstractSetting.java`

**Верификация:**
```text
gradlew.bat build -> BUILD SUCCESSFUL
```

**Вывод:**
- Fabric/Gradle модульность между модулями по-прежнему в порядке.
- Но внутри boundary `holo_api` остаётся архитектурный TECH_DEBT: смешение контрактов и реализаций.
- Детальный отчёт перенесён в `Docs/002__CODE_STERILITY_AUDIT.md`.

### 2026-03-07: Sterility audit refresh — `holo_core`

**Что перепроверено:**
- 100% исходников `holo_core` (`29` Java + `269` resources + `build.gradle.kts`)
- service contracts, fallback/stub ветки, diagnostics wiring, sound registry coverage

**Новые результаты:**
- ⚠️ `ClientConfigServiceImpl` остаётся stub/fallback: `saveConfig()` пишет placeholder JSON, `loadConfig()` — no-op, `autoSave()` только обновляет timestamp
- ⚠️ `EventBusImpl.unsubscribeAll()` всё ещё не реализован по контракту; добавлен visible warning вместо silent no-op
- ✅ В `ClientConfigServiceImpl` добавлены one-shot WARN для fallback-режима
- ✅ Из `DiagnosticsService` удалена мёртвая зависимость `ServiceRegistry`
- ✅ Диагностика переведена с deprecated `getEnabledCount()` на `getEnabledFeatureCount()`

**Верификация:**
```text
gradlew.bat build -> BUILD SUCCESSFUL
```

**Вывод:**
- boundary `holo_core` остаётся функционально сильным, но содержит честно не закрытые runtime contracts
- основной TECH_DEBT смещается в сторону service semantics и anti-fallback visibility
- подробности и статус fixes — в `Docs/002__CODE_STERILITY_AUDIT.md`

### 2026-03-08: Sterility audit refresh — `holo_gui_theme_1`

**Что перепроверено:**
- 100% исходников `holo_gui_theme_1` (`55` Java + `1` resource + `build.gradle.kts`)
- theme provider contract, user profile fallback, config UI integration, resource ownership

**Новые результаты:**
- ✅ shared asset contract `holo_gui_theme_1 -> holo_core` формализован: `AlphaComponent`/`SaturationComponent` остаются на `holo_core` textures, а `fabric.mod.json` темы теперь явно зависит от `holo_core`
- ✅ sticky fallback в `Animations` устранён: fallback-фабрика больше не кешируется навсегда до инициализации core-services
- ✅ sticky fallback в `GuiSounds` устранён: `NoopGuiSoundService` больше не фиксируется в static field на всю сессию
- ✅ clipboard/config failures в `ModuleCardComponent` переведены из debug-only в production-visible logging
- ⚠️ `ConfigManagerComponent` поверх stub-реализации `ClientConfigService` всё ещё создаёт misleading UX, пока upstream config-service остаётся placeholder/fallback

**Верификация:**
```text
gradlew.bat build -> BUILD SUCCESSFUL
```

**Вывод:**
- GUI Theme 1 теперь отделён от `holo_core` не только на уровне Java imports, но и на уровне live resources/runtime fallback semantics
- remaining risk после pass сводится к явно задокументированным placeholder-ограничениям `ClientConfigService` и к внешнему warning-noise сторонних зависимостей, а не к неподтверждённым in-repo bugs
- подробности и line refs — в `Docs/002__CODE_STERILITY_AUDIT.md`

### 2026-03-08: Sterility audit refresh — `holo_hooks`

**Что перепроверено:**
- 100% исходников `holo_hooks` (`13` Java + `4` resources + `build.gradle.kts`)
- mixin wiring, locale resources, icon/accesswidener consistency, fallback ветки

**Новые результаты:**
- ✅ исправлен broken `en_us` locale keyspace для GUI-интеграции
- ✅ удалена битая icon-ссылка из `fabric.mod.json`
- ✅ loading/connect presentation вынесена из mixin-слоя в `HoloLoadingScreenRenderer`; mixins снова отвечают только за interception/gatekeeping
- ✅ abnormal fallback-ветки в `MixinTitleScreen`, `MixinConnectScreen`, `MixinDownloadingTerrainScreen`, `MixinSplashOverlay` больше не прячутся за debug-only logging
- ✅ `HoloHooksEntrypoint.handleFeatureBindKeys()` больше не выключается молча при отсутствии `HoloCore`/`FeatureManagerService`
- ✅ удалены stale mixin leftovers: `MixinTitleScreen.holo$shouldRedirect()`, `MixinSplashOverlay.progress`, `MixinSplashOverlay.reloadStartTime`

**Верификация:**
```text
gradlew.bat :holo_hooks:compileJava -> BUILD SUCCESSFUL
gradlew.bat build -> BUILD SUCCESSFUL
```

**Вывод:**
- hook-layer `holo_hooks` больше не держит подтверждённых HIGH anti-fallback/dead-code остатков
- 13 марта 2026 stale F010 suppression-path в `MixinInGameHud` удалён; hook-layer больше не держит подтверждённых residual runtime-degradation веток
- детали зафиксированы в `Docs/002__CODE_STERILITY_AUDIT.md` и `Docs/003__SESSION_CODE_STERILITY_AUDIT_2026-03-08.md`

### 2026-03-13: Sterility audit refresh — `holo_rendering`

**Что перепроверено:**
- 100% исходников `holo_rendering` (`8` Java + `8` resources + `build.gradle.kts`)
- `fabric.mod.json`, font resources, `ShapeRenderer`, `FontRenderer`, `Fonts`, `ScissorStack`, `StringUtil`, glyph atlas plumbing

**Новые результаты:**
- ✅ `ShapeRenderer` больше не оставляет `RenderSystem.enableDepthTest()` включённым после 2D GUI/HUD draw-пути; cleanup теперь выполняется в `finally`
- ✅ `FontRenderer.drawGradientString(...)` приведён к тому же denominator-контракту, что и animated gradient path, и больше не ломает single-character строки
- ✅ rendering-base не получил новых metadata/resource drift; `fabric.mod.json` и фактические font assets остаются согласованными

**Верификация:**
```text
gradlew.bat :holo_rendering:compileJava -> BUILD SUCCESSFUL
gradlew.bat build -> BUILD SUCCESSFUL
```

**Вывод:**
- `holo_rendering` больше не держит подтверждённый GL-state leak в GUI/HUD pipeline
- оставшийся риск смещён из runtime-bugs в API/documentation sterility debt

### 2026-03-14: Sterility audit reopen — `holo_mainmenu`

**Что перепроверено:**
- 100% исходников `holo_mainmenu` (`13` Java + `3` resources + `build.gradle.kts`)
- entrypoint/service wiring, `MainMenuService` live hook path, `HoloMainMenuScreen`, `HoloOptionsScreen`, render/layout helpers, metadata и lang resources

**Новые результаты:**
- ✅ новых CRITICAL/HIGH/MEDIUM/LOW findings в reopen-pass не подтверждено
- ✅ fallback в `HoloOptionsScreen` остаётся честным preview-path: есть `WARN`, явная placeholder-маркировка и i18n-ключи в `en_us`/`ru_ru`
- ✅ TODO в `openSingleplayer()` / `openMultiplayer()` не маскируют dead code: текущий runtime явно делегирует в vanilla screens и не ломает menu flow
- ✅ `fabric.mod.json` / `build.gradle.kts` и реальные imports остаются согласованными: code-level coupling идёт через `holo_api`, metadata честно требует `holo_core` и `holo_rendering`

**Верификация:**
```text
gradlew.bat :holo_mainmenu:compileJava -> BUILD SUCCESSFUL
gradlew.bat build -> BUILD SUCCESSFUL
```

**Вывод:**
- `holo_mainmenu` reopen-pass закрыт без новых runtime/documentation drift
- текущий риск по модулю ограничивается уже известной honest placeholder/backlog semantics и не эскалирует общий reopen backlog

### 2026-03-13: Sterility audit refresh — `holo_mainmenu`

**Что перепроверено:**
- 100% исходников `holo_mainmenu` (`13` Java + `3` resources + `build.gradle.kts`)
- entrypoint/service wiring, custom screen path, layout/render helpers, локальная palette surface и lang resources

**Новые результаты:**
- ✅ `MainMenuBackgroundRenderer` больше не держит write-only animation state, который не влиял на render pipeline
- ✅ `MainMenuLogoRenderer` и `HoloMainMenuScreen` очищены от мёртвого `maxWidth`/`getLogoWidth()` plumbing
- ✅ `MainMenuLayout` больше не публикует ghost-API для info-panels, который не использовался ни одним runtime path
- ✅ `MainMenuColors` сокращён до реально используемой palette surface; мёртвые constants/helper удалены
- ✅ compile-warning `lossy-conversions` в `MainMenuLogoRenderer` закрыт явным `float` cast, модуль собирается без локальных warning'ов

**Верификация:**
```text
gradlew.bat :holo_mainmenu:compileJava -> BUILD SUCCESSFUL
gradlew.bat build -> BUILD SUCCESSFUL
```

**Вывод:**
- `holo_mainmenu` больше не держит подтверждённый dead-code surface в layout/render helper слое
- оставшийся риск смещён из runtime wiring в documentation/placeholder semantics и будет покрываться уже следующим pass'ом

### 2026-03-08: Sterility audit refresh — `holo_mainmenu`

**Что перепроверено:**
- 100% исходников `holo_mainmenu` (`16` Java + `1` resource + `build.gradle.kts`)
- entrypoint/service wiring, runtime screen paths, loading API, placeholder screens, metadata consistency

**Новые результаты:**
- ✅ удалена битая icon-ссылка из `fabric.mod.json`
- ✅ fallback на `HoloOptionsScreen` больше не silent: добавлены warnings и явная метка `PREVIEW / PLACEHOLDER SCREEN`
- ⚠️ `holo_core` больше не нарушает Fabric JSON dependency rules, но остаётся фактически required по runtime semantics
- ⚠️ loading-screen service contract сейчас не является canonical runtime path
- ⚠️ `MainMenuEvent.Opened` публикуется не в фактическом hook-driven пути открытия меню
- ⚠️ `HoloWorldSelectScreen` и `HoloServerSelectScreen` остаются ghost/stub surface

**Верификация:**
```text
gradlew.bat build -> BUILD SUCCESSFUL
```

**Вывод:**
- `holo_mainmenu` стал честнее по UX и resource consistency
- но модуль всё ещё содержит заметный слой placeholder/dead-path логики и семантическую зависимость от `holo_core`
- подробности зафиксированы в `Docs/002__CODE_STERILITY_AUDIT.md` и `Docs/003__SESSION_CODE_STERILITY_AUDIT_2026-03-08.md`

### 2026-03-08: Sterility audit refresh — `holo_dev_gui`

**Что перепроверено:**
- 100% исходников `holo_dev_gui` (`10` Java + `1` resource + `build.gradle.kts`)
- theme provider wiring, dev settings widgets, compatibility host screen, resource consistency

**Новые результаты:**
- ✅ удалена битая icon-ссылка из `fabric.mod.json`
- ✅ unsupported setting types больше не исчезают полностью бесшумно: `FeatureSettingsPanel` теперь логирует пропуски
- ✅ `ValueSettingWidget` приведён к parity с основным GUI по поддержке `Long`
- ⚠️ `DevMenuHostScreen` остаётся legacy compatibility-shell без живого runtime path
- ⚠️ naming `collectFeaturesViaReflection()` больше не соответствует реальной API-based реализации

**Верификация:**
```text
gradlew.bat build -> BUILD SUCCESSFUL
```

**Вывод:**
- `holo_dev_gui` стал чище по resource consistency и честности диагностики
- но модуль всё ещё несёт legacy-слой, оставшийся после перехода на универсальный host-screen в `holo_core`
- детали зафиксированы в `Docs/002__CODE_STERILITY_AUDIT.md` и `Docs/003__SESSION_CODE_STERILITY_AUDIT_2026-03-08.md`

### 2026-03-08: Sterility audit refresh — `holo_features_part_1`

**Что перепроверено:**
- 100% исходников `holo_features_part_1` (`5` Java + `1` resource + `build.gradle.kts`)
- feature provider surface, HUD settings semantics, style switching, theme-color probing, placeholder/demo code

**Новые результаты:**
- ✅ placeholder `ExampleFeature` убран из runtime registration surface
- ✅ `ThemeFeature` больше не глушит platform-probe исключения полностью бесшумно
- ✅ Windows theme probe переведён с deprecated `Runtime.exec(String)` на `ProcessBuilder`
- ✅ `StyleSwitcherFeature.healthCheck()` теперь честно сигнализирует об отсутствии `ThemeManagerService`
- ✅ Позже закрыто: `ThemeFeature` был platform-coupled через Swing/OS-specific dark-mode detection, но в refresh 2026-03-09 это вынесено в `SystemThemeService`
- ✅ Позже закрыто: `HudFeature` сохраняет permissive fallback для неизвестных element ids только как diagnosable one-shot warning, без silent degradation

**Верификация:**
```text
gradlew.bat build -> BUILD SUCCESSFUL
```

**Вывод:**
- `holo_features_part_1` очищен от явного placeholder runtime surface и части silent degradation
- основной remaining risk смещён в область platform coupling и нестрогих service contracts
- детали зафиксированы в `Docs/002__CODE_STERILITY_AUDIT.md` и `Docs/003__SESSION_CODE_STERILITY_AUDIT_2026-03-08.md`

### 2026-03-08: Sterility audit refresh — `holo_features_part_2`

**Что перепроверено:**
- 100% исходников `holo_features_part_2` (`4` Java + `1` resource + `build.gradle.kts`)
- HUD draggable features, service registration, settings visibility semantics, leftover placeholder artifacts

**Новые результаты:**
- ✅ `ArmorFeature` и `PotionsFeature` больше не скрывают отсутствие `HudManagerService` в health diagnostics
- ✅ `PotionsFeature.darkenHeader` приведён к реально работающей conditional visibility
- ⚠️ рядом с `ArmorFeature` остаётся мёртвый placeholder-файл `ArmorSettings.java`
- ⚠️ Potions animations всё ещё отложены относительно заявленной parity с оригиналом
- ⚠️ provider всё ещё содержит roadmap-комментарий прямо в runtime surface

**Верификация:**
```text
gradlew.bat build -> BUILD SUCCESSFUL
```

**Вывод:**
- `holo_features_part_2` стал честнее по service diagnostics и config semantics
- remaining debt здесь уже локальный: dead placeholder file и незавершённая parity-работа по анимациям
- детали зафиксированы в `Docs/002__CODE_STERILITY_AUDIT.md` и `Docs/003__SESSION_CODE_STERILITY_AUDIT_2026-03-08.md`

### 2026-03-08: Sterility audit refresh — `holo_features_part_3`

**Что перепроверено:**
- 100% исходников `holo_features_part_3` (`1` Java + `1` resource + `build.gradle.kts`)
- фактическая feature surface, provider contract, runtime meaningfulness модуля

**Новые результаты:**
- ⚠️ модуль целиком сводится к одному пустому `FeatureProvider`, который не публикует ни одной фичи
- ⚠️ в runtime-классе остаются placeholder/backlog формулировки (`заглушка`, `будут добавляться при переносе`)
- ✅ кодовых safe-фиксов в этом блоке не делалось, т.к. проблема здесь продуктовая/дистрибуционная, а не локально-синтаксическая

**Верификация:**
```text
gradlew.bat build -> BUILD SUCCESSFUL
```

**Вывод:**
- `holo_features_part_3` сейчас представляет собой пустой scaffold-модуль
- дальнейшее решение должно быть архитектурным: либо убрать его из runtime surface до наполнения, либо принять как осознанный placeholder и явно зафиксировать это на уровне distribution policy
- детали зафиксированы в `Docs/002__CODE_STERILITY_AUDIT.md` и `Docs/003__SESSION_CODE_STERILITY_AUDIT_2026-03-08.md`

### 2026-03-08: Sterility audit refresh — `holo_gui_theme_2`

**Что перепроверено:**
- 100% исходников `holo_gui_theme_2` (`2` Java + `1` resource + `build.gradle.kts`)
- provider contract, theme metadata surface, runtime discoverability

**Новые результаты:**
- ⚠️ `GuiTheme2` реализован как metadata-class, но вообще не публикуется provider'ом
- ⚠️ `GuiTheme2Provider` остаётся placeholder-provider и не даёт ни metadata, ни renderer
- ⚠️ даже эта нереализованная тема уже использует display-name как runtime-id (`Theme 2`)
- ✅ safe-кодовых правок не делалось: публикация metadata-only темы без renderer ухудшила бы runtime semantics

**Верификация:**
```text
gradlew.bat build -> BUILD SUCCESSFUL
```

**Вывод:**
- `holo_gui_theme_2` сейчас — scaffold-модуль с неактивной темой
- для него требуется продуктовое решение: либо убрать из runtime/distribution, либо реализовать полноценный renderer и осознанно публиковать theme registration
- детали зафиксированы в `Docs/002__CODE_STERILITY_AUDIT.md` и `Docs/003__SESSION_CODE_STERILITY_AUDIT_2026-03-08.md`

### 2026-03-08: Sterility audit refresh — `holo_gui_theme_3`

**Что перепроверено:**
- 100% исходников `holo_gui_theme_3` (`2` Java + `1` resource + `build.gradle.kts`)
- provider contract, theme metadata surface, runtime discoverability

**Новые результаты:**
- ⚠️ `GuiTheme3` реализован как metadata-class, но вообще не публикуется provider'ом
- ⚠️ `GuiTheme3Provider` остаётся placeholder-provider и не даёт ни metadata, ни renderer
- ⚠️ даже эта нереализованная тема уже использует display-name как runtime-id (`Theme 3`)
- ✅ safe-кодовых правок не делалось: публикация metadata-only темы без renderer ухудшила бы runtime semantics

**Верификация:**
```text
gradlew.bat build -> BUILD SUCCESSFUL
```

**Вывод:**
- `holo_gui_theme_3` так же, как и `holo_gui_theme_2`, сейчас остаётся scaffold-only модулем
- для него требуется продуктовое решение: либо убрать его из runtime/distribution, либо реализовать полноценную тему и осознанно публиковать registration
- детали зафиксированы в `Docs/002__CODE_STERILITY_AUDIT.md` и `Docs/003__SESSION_CODE_STERILITY_AUDIT_2026-03-08.md`

### 2026-03-08: Sterility audit refresh — `holo_hud_theme_1`

**Что перепроверено:**
- 100% исходников `holo_hud_theme_1` (`4` Java + `1` resource + `build.gradle.kts`)
- provider contract, HUD theme metadata, renderer surface, соответствие feature settings contract

**Новые результаты:**
- ✅ `PotionsHudRenderer` переведён на API-first bridge `PotionsHudSettings` и теперь реально читает живые настройки `PotionsFeature`
- ✅ `HudTheme1Provider` больше не описан как пустая заглушка: documentation drift устранён
- ✅ `HudTheme1` documentation surface очищен от backlog leakage и синхронизирован с реальным набором renderer'ов
- ⚠️ `HudTheme1` повторяет системный smell: display-name используется как runtime-id (`Theme 1`)

**Верификация:**
```text
gradlew.bat build -> BUILD SUCCESSFUL
```

**Вывод:**
- `holo_hud_theme_1` является живым production-модулем, в отличие от scaffold-only theme 2/3
- documentation drift закрыт, а settings-gap между `PotionsFeature` и themed renderer устранён через новый API-контракт
- детали зафиксированы в `Docs/002__CODE_STERILITY_AUDIT.md` и `Docs/003__SESSION_CODE_STERILITY_AUDIT_2026-03-08.md`

### 2026-03-08: Sterility audit refresh — `holo_hud_theme_2`

**Что перепроверено:**
- 100% исходников `holo_hud_theme_2` (`2` Java + `1` resource + `build.gradle.kts`)
- provider contract, HUD theme metadata, влияние на runtime rendering semantics

**Новые результаты:**
- 🔴 `HudTheme2` публиковалась как рабочая тема, хотя не имела ни одного renderer и при выборе скрывала HUD-элементы
- ✅ safe-фиксом theme убрана из runtime discovery: `HudTheme2Provider` теперь возвращает пустой список
- ⚠️ модуль после этого остаётся scaffold-only, как и GUI theme 2/3
- ⚠️ `HudTheme2` уже повторяет smell с display-name как runtime-id (`Theme 2`)

**Верификация:**
```text
gradlew.bat build -> BUILD SUCCESSFUL
```

**Вывод:**
- основная production-проблема блока устранена: сломанная HUD theme больше не публикуется пользователю
- оставшийся риск уже продуктовый: либо довести `HudTheme2` до реального renderer surface, либо убрать scaffold из состава runtime/distribution
- детали зафиксированы в `Docs/002__CODE_STERILITY_AUDIT.md` и `Docs/003__SESSION_CODE_STERILITY_AUDIT_2026-03-08.md`

### 2026-03-08: Sterility audit refresh — `holo_hud_theme_3`

**Что перепроверено:**
- 100% исходников `holo_hud_theme_3` (`2` Java + `1` resource + `build.gradle.kts`)
- provider contract, HUD theme metadata, влияние на runtime rendering semantics

**Новые результаты:**
- 🔴 `HudTheme3` публиковалась как рабочая тема, хотя не имела ни одного renderer и при выборе скрывала HUD-элементы
- ✅ safe-фиксом theme убрана из runtime discovery: `HudTheme3Provider` теперь возвращает пустой список
- ⚠️ модуль после этого остаётся scaffold-only, как и GUI/HUD theme 2
- ⚠️ `HudTheme3` уже повторяет smell с display-name как runtime-id (`Theme 3`)

**Верификация:**
```text
gradlew.bat build -> BUILD SUCCESSFUL
```

**Вывод:**
- полная модульная волна sterility-аудита закрыта: все 14 модулей прочитаны и проверены на 100%
- основная production-проблема блока устранена: сломанная HUD theme больше не публикуется пользователю
- дальнейшая работа — уже не про inventory, а про закрытие накопленного TECH_DEBT и системных архитектурных smells

### 2026-03-09: Config/runtime sterility refresh

**Что перепроверено:**
- конфиг-пайплайн `holo_core` ↔ `holo_gui_theme_1` ↔ `holo_api`
- runtime-переключение feature enabled-state из GUI Theme 1
- platform-theme path `holo_features_part_1` ↔ `holo_api` ↔ `holo_core`
- документы аудита на предмет устаревших fallback/stub утверждений

**Новые результаты:**
- ✅ `ModuleCardComponent` больше не мутирует `enabled` напрямую: переключение и применение clipboard-состояния идут через `FeatureManagerService`
- ✅ в `DefaultGuiThemeRenderer` добавлен видимый degraded-marker и error-лог, если `FeatureManagerService` не зарегистрирован
- ✅ `ClientConfigServiceImpl` закреплён как реальный file-based persistence-service, а не fallback-заглушка
- ✅ `ClientConfigService.setActiveConfig()` удалён как мёртвый контракт; владельцем active-config остаётся сам сервис
- ✅ `autoSave()` больше не обновляет timestamp, если активного конфига нет
- ✅ `DefaultGuiTheme` использует стабильный machine-id `holo_gui_theme_1`, а не display-name
- ✅ GUI Theme 1 использует shared core-assets уже не скрыто: `fabric.mod.json` темы объявляет обязательный `depends` на `holo_core`, а временные локальные копии color-picker ассетов удалены
- ✅ `holo_mainmenu/fabric.mod.json` синхронизирован с runtime-требованием к `holo_core` через обязательный `depends`
- ✅ из `holo_hooks` удалён пустой `holo_hooks.accesswidener`: metadata и Loom-конфиг больше не держат header-only surface без правил
- ✅ misleading naming в `DevMenuScreen` убран: сборщик фич переименован в `collectFeaturesViaService()`
- ✅ повторная верификация закрыла stale-findings по `EventBus.unsubscribeAll()`, sound-id регистрации `module_enable/module_disable`, удалённым loading-screen/API хвостам и уже отсутствующему `ArmorSettings.java`
- ✅ loading/connect presentation вынесена из mixin-слоя `holo_hooks` в `HoloLoadingScreenRenderer`; mixins снова занимаются interception/gatekeeping
- ✅ в `MixinTitleScreen` / `MixinConnectScreen` / `MixinDownloadingTerrainScreen` abnormal fallback-пути подняты до one-shot `WARN`
- ✅ `MixinSplashOverlay` теперь тоже сигнализирует one-shot `WARN` при missing core/service вместо silent return
- ✅ `HoloHooksEntrypoint` поднимает one-shot `WARN`, если feature bind polling теряет `HoloCore` или `FeatureManagerService`
- ✅ `holo_hooks` loading/connect строки вынесены в `assets/holo_hooks/lang/*.json`
- ✅ `holo_mainmenu` получил `assets/holo_mainmenu/lang/*.json`; `HoloMainMenuScreen` и `HoloOptionsScreen` переведены на `Text.translatable(...)`
- ✅ stale-findings по `HoloWorldSelectScreen` / `HoloServerSelectScreen` закрыты: ghost-классы уже отсутствуют, маршруты ведут напрямую в vanilla screens
- ✅ scaffold-only `holo_features_part_3`, `holo_gui_theme_2/3`, `holo_hud_theme_2/3` удалены из `settings.gradle.kts`, source tree и `BuildREADY/mods`
- ✅ `PotionsFeature` больше не оставляет parity-gap по enter/exit анимациям: animation state вынесен в feature-owned snapshot `PotionsHudState`, а `PotionsHudRenderer` читает уже готовые animated entries
- ✅ `MainMenuService` больше не публикует nullable `createMainMenuScreen()`; dead nullable contract убран из `holo_api`, а screen-construction оставлен private detail в `MainMenuServiceImpl`
- ✅ `HudFeature` сохраняет permissive fallback для unknown `elementId`, но больше не делает его silent: обе ветки settings lookup теперь дают diagnosable one-shot warning
- ✅ `ThemeFeature` больше не держит platform/OS probing в feature-слое: введён `SystemThemeService` в `holo_api`, `holo_core` регистрирует `SystemThemeServiceImpl`, а feature получает системную тему только через `ServiceRegistry.require(...)`
- ✅ active consumer-модули синхронизированы с `holo_rendering`: Gradle/Fabric metadata теперь одинаково объявляют rendering-base dependency
- ✅ из `holo_rendering` удалены dead font-atlas ресурсы и legacy binary-дубликаты; Javadoc/metadata приведены к фактическому shader/resource contract

**Верификация:**
```text
gradlew.bat build -> BUILD SUCCESSFUL
```

**Вывод:**
- закрыт отдельный CRITICAL-класс ошибок, где GUI мог показывать одно состояние фичи, а runtime оставался в другом
- слой конфигов очищен от contract drift между API, GUI и core-реализацией
- закрыт скрытый metadata/resource drift вокруг `holo_gui_theme_1 -> holo_core`: `holo_core` теперь оформлен как явный pillar для shared assets; также синхронизированы `holo_mainmenu -> holo_core` и `holo_rendering` dependencies в Fabric metadata
- открытых архитектурных findings по активной workspace surface после этого прохода не осталось

---

## Примечания

### Архитектурные решения (из `002__MODULAR_ARCHITECTURE_FIX.md`)

1. **HoloCoreAccessor** — singleton в `holo_api`, реализация в `holo_core`. Модули получают сервисы через `HoloCoreAccessor.getInstance().services()`.

2. **AnimationFactory** — интерфейс в `holo_api`, реализация в `holo_core`, fallback в каждой теме.

3. **ServiceRegistry** — DI контейнер для runtime linking между модулями.

### Допустимые зависимости

- `holo_core` → `holo_api` ✅
- `holo_hooks` → `holo_api`, `holo_core` ✅ (hooks — инфраструктура, не feature)
- `holo_*` (feature/theme) → `holo_api` ✅
- `holo_*` (feature/theme) → `holo_core` ❌
- `holo_*` (feature/theme) → другой `holo_*` ❌
