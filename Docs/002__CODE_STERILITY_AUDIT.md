# 002__CODE_STERILITY_AUDIT

> Дата: 2026-03-13  
> Статус: COMPLETED  
> Последний завершённый модуль: `holo_hud_theme_1`  
> Режим этого прохода: полная инвентаризация workspace + 100% чтение всех `15` модулей (`holo_api`, `holo_core`, `holo_gui_theme_1`, `holo_gui_theme_2`, `holo_gui_theme_3`, `holo_hooks`, `holo_rendering`, `holo_mainmenu`, `holo_dev_gui`, `holo_features_part_1`, `holo_features_part_2`, `holo_features_part_3`, `holo_hud_theme_1`, `holo_hud_theme_2`, `holo_hud_theme_3`) + фиксы всех подтверждённых CRITICAL/HIGH findings

---

## A) Резюме (Summary)

- Инвентаризировано модулей workspace: **15**.
- На текущем проходе полностью прочитаны line-by-line все `15` модулей workspace, включая production-паки и scaffold-only placeholder-паки.
- Проверено файлов: **602/602**.
  - `holo_api`: `112/112` (`106` Java + `5` resources + `1` build/config)
  - `holo_core`: `284/284` (`25` Java + `258` resources + `1` build/config)
- `holo_gui_theme_1`: `73/73` (`54` Java + `18` resources + `1` build/config)
- `holo_hooks`: `18/18` (`13` Java + `4` resources + `1` build/config)
- `holo_rendering`: `17/17` (`8` Java + `8` resources + `1` build/config)
- `holo_mainmenu`: `17/17` (`13` Java + `3` resources + `1` build/config)
- `holo_dev_gui`: `13/13` (`11` Java + `1` resource + `1` build/config)
- `holo_features_part_1`: `7/7` (`5` Java + `1` resource + `1` build/config)
- `holo_features_part_2`: `15/15` (`13` Java + `1` resource + `1` build/config)
- `holo_features_part_3`: `3/3` (`1` Java + `1` resource + `1` build/config)
- `holo_gui_theme_2`: `3/3` (`1` Java + `1` resource + `1` build/config)
- `holo_gui_theme_3`: `3/3` (`1` Java + `1` resource + `1` build/config)
- `holo_hud_theme_1`: `31/31` (`11` Java + `19` resources + `1` build/config)
- `holo_hud_theme_2`: `3/3` (`1` Java + `1` resource + `1` build/config)
- `holo_hud_theme_3`: `3/3` (`1` Java + `1` resource + `1` build/config)
- Text LOC, прочитанных 100%: **42117**.
  - `holo_api`: `7958`
  - `holo_core`: `9464`
- `holo_gui_theme_1`: `12187`
- `holo_hooks`: `1403`
- `holo_rendering`: `1411`
- `holo_mainmenu`: `1115`
- `holo_dev_gui`: `1539`
- `holo_features_part_1`: `1622`
- `holo_features_part_2`: `2731`
- `holo_features_part_3`: `48`
- `holo_gui_theme_2`: `53`
- `holo_gui_theme_3`: `53`
- `holo_hud_theme_1`: `2427`
- `holo_hud_theme_2`: `53`
- `holo_hud_theme_3`: `53`
- Дополнительно по `holo_core`: бинарные ресурсы `217/217` проверены поштучно по path/reference, shader/sound consistency и dead-resource search.
- Дополнительно по `holo_gui_theme_1`: бинарные ресурсы перепроверены; color-picker assets закреплены как shared resources в `holo_core`, а metadata темы теперь явно зависит от `holo_core`.
- Дополнительно по `holo_hud_theme_1`: бинарные ресурсы перепроверены; HUD/hotbar icons закреплены как shared resources в `holo_core`, а metadata темы теперь явно зависит от `holo_core`.
- Findings по всем пятнадцати модулям:
  - **HIGH:** 30
  - **MEDIUM:** 7
  - **LOW:** 2
- Top-3 самые серьёзные проблемы текущего прохода:
  1. **HIGH:** `holo_gui_theme_1` использовал shared color-picker ресурсы `holo_core` через `AlphaComponent`/`SaturationComponent`, но не объявлял `holo_core` как обязательный pillar в Fabric metadata.
  2. **HIGH:** `holo_hud_theme_1` использовал shared HUD/hotbar icons `holo_core` через `HudTextures`, но не объявлял `holo_core` как обязательный pillar в Fabric metadata.
  3. **HIGH:** `HudManager` нарушал HUD-контракт и при отсутствии themed renderer тихо терял элемент вместо vanilla fallback.

---

## B) Инвентаризация модулей

| Модуль | Файлов (Java) | Файлов (ресурсы) | Строк кода | Краткое описание |
|--------|---------------|------------------|------------|------------------|
| `holo_api` | 106 | 5 | 7958 | Публичные контракты, DTO, event/theme/hud/service API и reference-реализации settings DSL |
| `holo_core` | 25 | 258 | 9464 | Core runtime: service registry, event bus, config persistence, feature/theme/HUD orchestration, diagnostics и file-backed сервисы |
| `holo_gui_theme_1` | 54 | 18 | 12187 | Production GUI theme: renderer, страницы/компоненты, окна, setting-компоненты, локальные util/resources |
| `holo_hooks` | 13 | 4 | 1403 | Client entrypoint и mixin-хуки для GUI, splash/loading screens, HUD interception и cooldown bridge |
| `holo_rendering` | 8 | 8 | 1411 | Rendering-base: ShapeRenderer, FontRenderer, Fonts, ScissorStack, StringUtil и font atlas plumbing |
| `holo_mainmenu` | 13 | 3 | 1115 | Main menu module: entrypoint, service bridge, custom title/options screens, layout/render widgets и локализация |
| `holo_dev_gui` | 11 | 1 | 1539 | Dev GUI module: theme provider/renderer, diagnostic screen, feature settings panel и setting widgets для отладки runtime surface |
| `holo_features_part_1` | 5 | 1 | 1622 | Feature pack 1: language/localization, no-fire hooks bridge, style switcher и theme/color service implementation |
| `holo_features_part_2` | 13 | 1 | 2731 | Feature pack 2: HUD features `armor`, `consumable`, `cool_downs`, `hot_bar`, `hot_keys`, `modules_list`, `potions`, `watermark` и их settings/state contracts |
| `holo_features_part_3` | 1 | 1 | 48 | Scaffold-only feature pack: WIP provider с пустым `List.of()` и честной `[WIP]` metadata |
| `holo_gui_theme_2` | 1 | 1 | 53 | Scaffold-only GUI theme pack: WIP provider без зарегистрированных тем |
| `holo_gui_theme_3` | 1 | 1 | 53 | Scaffold-only GUI theme pack: WIP provider без зарегистрированных тем |
| `holo_hud_theme_1` | 11 | 19 | 2427 | Production HUD theme: provider, theme registry, texture registry и renderers для `armor`, `consumable`, `cool_downs`, `hot_bar`, `hot_keys`, `modules_list`, `potions`, `watermark` |
| `holo_hud_theme_2` | 1 | 1 | 53 | Scaffold-only HUD theme pack: WIP provider без зарегистрированных тем |
| `holo_hud_theme_3` | 1 | 1 | 53 | Scaffold-only HUD theme pack: WIP provider без зарегистрированных тем |

### Прочитанные поверхности `holo_api`

- `build.gradle.kts`
- `src/main/resources/fabric.mod.json`
- `src/main/resources/assets/minecraft/shaders/include/common.glsl`
- `src/main/resources/assets/minecraft/shaders/core/round_rect.vsh`
- `src/main/resources/assets/minecraft/shaders/core/round_rect.fsh`
- `src/main/resources/assets/minecraft/shaders/core/round_rect.json`
- Весь `src/main/java/Holo/Project/api/**`

### Прочитанные поверхности `holo_core`

- `build.gradle.kts`
- `src/main/resources/fabric.mod.json`
- `src/main/resources/assets/holo_core/sounds.json`
- `src/main/resources/assets/holo_core/lang/*.ini`
- `src/main/resources/assets/holo_core/shaders/**/*.json|*.fsh|*.vsh|*.glsl`
- Весь `src/main/java/Holo/Project/core/**`
- Все бинарные ресурсы `assets/holo_core/**`:
  - поштучно инвентаризированы;
  - проверены namespace/path;
  - прогнаны через reference-check для sounds/shaders;
  - отдельно выполнен поиск dead resources.

### Прочитанные поверхности `holo_gui_theme_1`

- `build.gradle.kts`
- `src/main/resources/fabric.mod.json`
- Весь `src/main/java/Holo/Project/themes/gui1/**`
- Весь `src/main/java/Holo/Project/theme/gui/t1/**`
- Все ресурсы `src/main/resources/assets/holo_gui_theme_1/**`

### Прочитанные поверхности `holo_hooks`

- `build.gradle.kts`
- `src/main/resources/fabric.mod.json`
- `src/main/resources/holo_hooks.mixins.json`
- `src/main/resources/assets/holo_hooks/lang/*.json`
- Весь `src/main/java/Holo/Project/hooks/**`

### Прочитанные поверхности `holo_rendering`

- `build.gradle.kts`
- `src/main/resources/fabric.mod.json`
- Все ресурсы `src/main/resources/assets/holo_rendering/fonts/*`
- Весь `src/main/java/Holo/Project/api/system/font/**`
- Весь `src/main/java/Holo/Project/api/util/**`

### Прочитанные поверхности `holo_mainmenu`

- `build.gradle.kts`
- `src/main/resources/fabric.mod.json`
- `src/main/resources/assets/holo_mainmenu/lang/*.json`
- Весь `src/main/java/Holo/Project/mainmenu/**`

### Прочитанные поверхности `holo_dev_gui`

- `build.gradle.kts`
- `src/main/resources/fabric.mod.json`
- Весь `src/main/java/Holo/Project/devgui/**`

### Прочитанные поверхности `holo_features_part_1`

- `build.gradle.kts`
- `src/main/resources/fabric.mod.json`
- Весь `src/main/java/Holo/Project/features/part1/**`

### Прочитанные поверхности `holo_features_part_2`

- `build.gradle.kts`
- `src/main/resources/fabric.mod.json`
- Весь `src/main/java/Holo/Project/features/part2/**`

### Прочитанные поверхности `holo_features_part_3`

- `build.gradle.kts`
- `src/main/resources/fabric.mod.json`
- `src/main/java/Holo/Project/features/part3/Part3FeatureProvider.java`

### Прочитанные поверхности `holo_gui_theme_2`

- `build.gradle.kts`
- `src/main/resources/fabric.mod.json`
- `src/main/java/Holo/Project/themes/gui2/GuiTheme2Provider.java`

### Прочитанные поверхности `holo_gui_theme_3`

- `build.gradle.kts`
- `src/main/resources/fabric.mod.json`
- `src/main/java/Holo/Project/themes/gui3/GuiTheme3Provider.java`

### Прочитанные поверхности `holo_hud_theme_1`

- `build.gradle.kts`
- `src/main/resources/fabric.mod.json`
- Весь `src/main/java/Holo/Project/themes/hud1/**`
- Все ресурсы `src/main/resources/assets/holo_hud_theme_1/**`

### Прочитанные поверхности `holo_hud_theme_2`

- `build.gradle.kts`
- `src/main/resources/fabric.mod.json`
- `src/main/java/Holo/Project/themes/hud2/HudTheme2Provider.java`

### Прочитанные поверхности `holo_hud_theme_3`

- `build.gradle.kts`
- `src/main/resources/fabric.mod.json`
- `src/main/java/Holo/Project/themes/hud3/HudTheme3Provider.java`

### Важные allowed surfaces (не findings)

- `src/modules/holo_api/src/main/java/Holo/Project/api/feature/setting/impl/package-info.java`
  - пакет `feature.setting.impl` намеренно живёт в `holo_api` как zero-dependency reference DSL для feature-модулей;
  - concrete settings-реализации сами по себе не считаются нарушением модульности.
- `settings.gradle.kts`
  - root SSOT явно описывает `holo_api` как модуль с `DTO и default-реализациями feature settings`.
- `src/modules/holo_api/src/main/java/Holo/Project/api/hud/HudManagerService.java:145-179`
  - `HudElementSettingsProvider` оставлен как legacy-совместимость; отсутствие implementer'а не классифицируется как мусор без дополнительного runtime-вреда.
- `src/modules/holo_features_part_3/**`, `src/modules/holo_gui_theme_2/**`, `src/modules/holo_gui_theme_3/**`, `src/modules/holo_hud_theme_2/**`, `src/modules/holo_hud_theme_3/**`
  - scaffold-only модули подтверждены как **ALLOWED PLACEHOLDER**: provider'ы честно возвращают `List.of()`, `fabric.mod.json` помечен `[WIP]`, runtime surface не маскируется под production и root-build остаётся зелёным.

---

## C) Findings

### 1.1) Мёртвый код / 1.4) Контрактные расхождения

| # | Severity | Модуль | Файл:Строка | Описание | Доказательство | Рекомендация | Статус |
|---|----------|--------|-------------|----------|---------------|-------------|--------|
| 2 | MEDIUM | `holo_api` | `src/modules/holo_api/src/main/java/Holo/Project/api/feature/DescribedFeature.java:1-21`, `src/modules/holo_api/src/main/java/Holo/Project/api/feature/Feature.java:1-54`, `src/modules/holo_core/src/main/java/Holo/Project/core/gui/DefaultGuiDataSource.java:58-74` | `DescribedFeature` был подключён к GUI-цепочке, но оставался мёртвым контрактом без in-repo implementer'ов | Контракт сделан live: `Feature` теперь расширяет `DescribedFeature`, `DefaultGuiDataSource` берёт `feature.description()`, production feature-классы из `holo_features_part_1/2` добавили реальные описания | Оставить единый description-contract на базовом `Feature` и не возвращать GUI к `instanceof`-ветке | FIXED |
| 3 | MEDIUM | `holo_api` | `src/modules/holo_api/src/main/java/Holo/Project/api/feature/setting/BindSetting.java:1-52`, `src/modules/holo_api/src/main/java/Holo/Project/api/feature/setting/TextSetting.java:1-51`, `src/modules/holo_api/src/main/java/Holo/Project/api/feature/setting/impl/BindSettingImpl.java:1-42`, `src/modules/holo_api/src/main/java/Holo/Project/api/feature/setting/impl/TextSettingImpl.java:1-72` | Settings surface был неполным: GUI поддерживал `BindSetting` и `TextSetting`, но в репозитории не было их reference-реализаций | В `holo_api` добавлены in-repo DSL-реализации `BindSettingImpl` и `TextSettingImpl`; GUI surface и reference DSL снова совпадают по типам | Держать эти типы в reference DSL синхронно с GUI-компонентами и не оставлять interface-only surface без реализаций | FIXED |
| 10 | HIGH | `holo_core` | `src/modules/holo_core/src/main/java/Holo/Project/core/service/ServiceRegistryImpl.java:54-85` | Lazy service resolution нарушал собственное обещание thread-safe registry | `get(...)` читал lazy supplier вне синхронизации, мог дважды инициализировать сервис и опирался на unchecked casts; `supplier.get() == null` тоже не защищался | Синхронизировать lazy path, заменить casts на `serviceType.cast(...)`, запретить `null` из supplier'а | FIXED |
| 17 | HIGH | `holo_hooks` | `src/modules/holo_hooks/src/main/java/Holo/Project/hooks/mixin/MixinTitleScreen.java:61-72`, `src/modules/holo_hooks/src/main/java/Holo/Project/hooks/mixin/MixinSplashOverlay.java:46-57` | После предыдущих выносов логики в mixin-слое остались мёртвые helper/shadow члены | Поиск по модульному дереву дал `0` usage для `holo$shouldRedirect`; `progress` и `reloadStartTime` в `MixinSplashOverlay` больше не читались после делегирования рендера в `HoloSplashRenderer` | Удалить stale helper и неиспользуемые shadow-поля | FIXED |

### 1.2) Костыли и временные решения / Anti-fallback

| # | Severity | Модуль | Файл:Строка | Описание | Доказательство | Рекомендация | Статус |
|---|----------|--------|-------------|----------|---------------|-------------|--------|
| 1 | HIGH | `holo_api` | `src/modules/holo_api/src/main/java/Holo/Project/api/feature/setting/impl/AbstractSetting.java:147-154` | Listener-исключения settings DSL подавлялись почти молча | `catch (Exception e)` + логирование только через `HoloLogger.debug(...)`; при `debugEnabled == false` production-лог молчал | Оставить изоляцию listener-ошибок, но поднимать их в production-лог | FIXED |
| 6 | HIGH | `holo_core` | `src/modules/holo_core/src/main/java/Holo/Project/core/event/EventBusImpl.java:94-129` | Event bus изолировал handler failures, но до фикса терял полную диагностику | `publish(...)` ловил `Exception` вокруг handler'а; логирование было усечённым и прятало контекст отказа | Логировать throwable целиком и локализовать unchecked-cast в helper | FIXED |
| 7 | HIGH | `holo_core` | `src/modules/holo_core/src/main/java/Holo/Project/core/config/SettingSerializer.java:283-290` | Некорректные persisted values тихо деградировали в текущие/default значения | `safeApply(...)` изолирует ошибки десериализации; до фикса сигнал уходил не в production-visible поток, поэтому bad config маскировался | Сохранить изоляцию, но поднимать деградацию хотя бы на `WARN` | FIXED |
| 8 | HIGH | `holo_core` | `src/modules/holo_core/src/main/java/Holo/Project/core/hud/HudManager.java:421-447,499-512,666-677` | При отсутствии themed HUD renderer элемент не рендерился вовсе, хотя контракт допускает vanilla fallback | API/Javadoc и provider-комментарии ожидают fallback через `HudElement.render(...)`; фактическая ветка только предупреждала и пропускала render | Восстановить vanilla fallback и сохранить отдельный disable-path только для intentional hide state | FIXED |
| 9 | HIGH | `holo_core` | `src/modules/holo_core/src/main/java/Holo/Project/core/activity/ActivityServiceFileImpl.java:208,236`, `src/modules/holo_core/src/main/java/Holo/Project/core/config/ClientConfigServiceImpl.java:104,164,245`, `src/modules/holo_core/src/main/java/Holo/Project/core/config/FeatureStatePersistence.java:224,265,288,310,347`, `src/modules/holo_core/src/main/java/Holo/Project/core/config/HoloConfig.java:86,109`, `src/modules/holo_core/src/main/java/Holo/Project/core/friend/FriendServiceFileImpl.java:127,148`, `src/modules/holo_core/src/main/java/Holo/Project/core/hud/HudManager.java:447,677`, `src/modules/holo_core/src/main/java/Holo/Project/core/role/NicknameRoleServiceImpl.java:132,157`, `src/modules/holo_core/src/main/java/Holo/Project/core/theme/ThemeManager.java:141,171` | Ключевые runtime/persistence/discovery пути обрезали диагностику до `e.getMessage()` | Поиск по `holo_core` дал message-only `HoloLogger.error(..., e.getMessage())` в theme discovery, HUD render, config/file services и persistence | Поднимать throwable целиком через `HoloLogger.error(message, e)` | FIXED |
| 13 | HIGH | `holo_gui_theme_1` | `src/modules/holo_gui_theme_1/src/main/java/Holo/Project/theme/gui/t1/util/Animations.java:28-61` | `Animations` permanently кешировал fallback-фабрику до инициализации core-services | В отличие от `GuiLocalization`, метод `factory()` записывал `new FallbackAnimationFactory()` в static field; ранний вызов до `HoloCoreAccessor.isInitialized()` оставлял тему на упрощённых анимациях до перезапуска | Не кешировать fallback, а возвращать его временно и кешировать только реальный `AnimationFactory` | FIXED |
| 14 | HIGH | `holo_gui_theme_1` | `src/modules/holo_gui_theme_1/src/main/java/Holo/Project/theme/gui/t1/util/GuiSounds.java:112-128` | `GuiSounds` permanently кешировал `NoopGuiSoundService` и мог выключить звуки темы на всю сессию | Метод `service()` записывал `NoopGuiSoundService.INSTANCE` в static field, хотя `GuiLocalization` уже документирует правильный anti-sticky fallback pattern | Возвращать no-op временно, но не кешировать его в static field | FIXED |
| 15 | HIGH | `holo_gui_theme_1` | `src/modules/holo_gui_theme_1/src/main/java/Holo/Project/theme/gui/t1/component/ModuleCardComponent.java:792-864` | Ошибки copy/paste module-config были production-silent | `copyModuleConfig()` и `pasteModuleConfig()` ловили `Exception`, но логировали только через `HoloLogger.debug(...)`; при `debugEnabled=false` пользователь получал молчаливый провал clipboard/config flow | Поднять ошибки в production-visible лог с throwable, сохранив error isolation | FIXED |
| 18 | HIGH | `holo_hooks` | `src/modules/holo_hooks/src/main/java/Holo/Project/hooks/HoloHooksEntrypoint.java:165-182` | Polling feature-binds молча выключался при отсутствии обязательного runtime-контракта | `handleFeatureBindKeys(...)` делал `if (core == null || !core.isInitialized()) return;` и `if (featureManager == null) return;`; это silently ломало toggle по binds без какого-либо сигнала | Добавить one-shot `WARN` на оба abnormal path, сохранив безошибочный hot-path | FIXED |
| 19 | HIGH | `holo_hooks` | `src/modules/holo_hooks/src/main/java/Holo/Project/hooks/mixin/MixinTitleScreen.java:27-58` | Main menu fallback был почти silent в production | Отсутствие `HoloCore`/`MainMenuService` и отказ `openMainMenu()` логировались только через `HoloLogger.debug(...)`, который не виден при `debugEnabled=false` | Сохранить one-shot rate-limit, но перевести abnormal branches в `WARN`; intentional disable-path оставить debug-only | FIXED |
| 20 | HIGH | `holo_hooks` | `src/modules/holo_hooks/src/main/java/Holo/Project/hooks/mixin/MixinConnectScreen.java:40-55`, `src/modules/holo_hooks/src/main/java/Holo/Project/hooks/mixin/MixinDownloadingTerrainScreen.java:36-51` | Connect/terrain loading silently деградировали в vanilla при отсутствии обязательных сервисов | Оба mixin-класса переключались на vanilla `ConnectScreen` / `DownloadingTerrainScreen`, но abnormal branches (`core missing`, `MainMenuService missing`) оставались debug-only | Сделать missing-core/missing-service деградацию production-visible через one-shot `WARN`, оставив user-disabled loading screen debug-only | FIXED |
| 21 | HIGH | `holo_hooks` | `src/modules/holo_hooks/src/main/java/Holo/Project/hooks/mixin/MixinSplashOverlay.java:71-95` | Splash overlay откатывался на vanilla полностью без сигнала | `MixinSplashOverlay.render(...)` просто `return` при `core == null` и `menuService == null`; пользователь получал vanilla Mojang splash без предупреждения, хотя сервисный контракт уже сломан | Добавить one-shot `WARN` на abnormal branches и сохранить silent return только для intentional `isLoadingScreenEnabled()==false` | FIXED |
| 39 | HIGH | `holo_hud_theme_1` | `src/modules/holo_hud_theme_1/src/main/java/Holo/Project/themes/hud1/renderers/ConsumableHudRenderer.java:156-167`, `src/modules/holo_hud_theme_1/src/main/java/Holo/Project/themes/hud1/renderers/CoolDownsHudRenderer.java:206-238`, `src/modules/holo_hud_theme_1/src/main/java/Holo/Project/themes/hud1/renderers/HotBarHudRenderer.java:226-236`, `src/modules/holo_hud_theme_1/src/main/java/Holo/Project/themes/hud1/renderers/HotKeysHudRenderer.java:218-248`, `src/modules/holo_hud_theme_1/src/main/java/Holo/Project/themes/hud1/renderers/ModulesListHudRenderer.java:231-261`, `src/modules/holo_hud_theme_1/src/main/java/Holo/Project/themes/hud1/renderers/PotionsHudRenderer.java:259-265`, `src/modules/holo_hud_theme_1/src/main/java/Holo/Project/themes/hud1/renderers/WatermarkHudRenderer.java:420-430` | HUD renderers silently деградировали в default/layout-false paths при missing services или service-resolution failures | Настройки HUD и layout mode читались через `orElse(...)`/`return false`, а часть abnormal branches логировалась только в debug-path или не логировалась вовсе; пользователь получал default HUD без явного сигнала о сломанном контракте | Оставить fallback-рендер безопасным, но сделать деградацию production-visible через one-shot `WARN/ERROR` | FIXED |

### 1.5) Наслоения от переписывания / 1.6) Качество кода

| # | Severity | Модуль | Файл:Строка | Описание | Доказательство | Рекомендация | Статус |
|---|----------|--------|-------------|----------|---------------|-------------|--------|
| 4 | MEDIUM | `holo_api` | `src/modules/holo_api/src/main/java/Holo/Project/api/feature/setting/impl/AbstractFeatureSettings.java:50-65,101-105` | Базовый контейнер settings вызывал overridable-метод из конструктора и прятал generic-cast через `@SuppressWarnings("unchecked")` | До фикса build выдавал `warning: [this-escape] possible 'this' escape before subclass is fully initialized`; `get(...)` опирался на unchecked cast | Сделать `register(...)` final и заменить unchecked cast на `type.cast(...)` | FIXED |
| 11 | MEDIUM | `holo_core` | `src/modules/holo_core/src/main/java/Holo/Project/core/feature/FeatureManager.java:105,139,179,294,309-317,464` | `FeatureManager` тащил следы layering: write-only state и урезанную диагностику core lifecycle | Внутриклассовый usage analysis показал мёртвые поля старой wiring-схемы; параллельно repeated-error path мог записывать `Too many errors: null` | Удалить мёртвые поля и нормализовать runtime diagnostics без изменения feature lifecycle | FIXED |
| 22 | HIGH | `holo_rendering` | `src/modules/holo_rendering/src/main/java/Holo/Project/api/util/ShapeRenderer.java:321-324,382-384` | `ShapeRenderer` декларировал stateless utility, но оставлял depth-test включённым после 2D GUI/HUD render-пути | Поиск по `src/modules` дал единственное `RenderSystem.enableDepthTest()` в `ShapeRenderer` и `0` `disableDepthTest()`; все in-repo usage `ShapeRenderer.draw*` находятся в GUI/HUD overlay-рендерерах | Восстанавливать depth-state симметрично через `finally`, вместе с existing blend cleanup | FIXED |
| 23 | HIGH | `holo_rendering` | `src/modules/holo_rendering/src/main/java/Holo/Project/api/system/font/FontRenderer.java:232-246` | `drawGradientString(...)` расходился по контракту с animated-path и ломал строки длины `1` | Метод делил на `textLength - 1`, что даёт zero denominator для single-character строки; соседний `drawAnimatedGradientString(...)` уже использует `Math.max(1, textLength - 1)` | Нормализовать denominator по тому же правилу, что и в animated gradient path | FIXED |
| 24 | HIGH | `holo_mainmenu` | `src/modules/holo_mainmenu/src/main/java/Holo/Project/mainmenu/component/MainMenuBackgroundRenderer.java:31-55` | `MainMenuBackgroundRenderer` держал write-only animation state, который не влиял ни на render, ни на particle update | Поиск по `src/modules` подтвердил единственную запись в бывшее поле `time` внутри `tick()` и `0` чтений; render-path использует только `particles` | Удалить write-only field и пустой animation tick | FIXED |
| 25 | HIGH | `holo_mainmenu` | `src/modules/holo_mainmenu/src/main/java/Holo/Project/mainmenu/component/MainMenuLogoRenderer.java:26-44`, `src/modules/holo_mainmenu/src/main/java/Holo/Project/mainmenu/screen/HoloMainMenuScreen.java:83-107` | Логотипный path тащил мёртвый `maxWidth`-контракт через layout и screen wiring | Поиск по `src/modules` дал `0` чтений поля `maxWidth`; единственный call-site передавал `layout.getLogoWidth()`, которое не влияло на рендер текста | Срезать неиспользуемый ctor parameter и связанный dead getter | FIXED |
| 26 | HIGH | `holo_mainmenu` | `src/modules/holo_mainmenu/src/main/java/Holo/Project/mainmenu/util/MainMenuLayout.java:11-54` | `MainMenuLayout` накапливал мёртвый API от несостоявшихся info-panels и старого layout surface | Поиск по `src/modules` дал `0` usage для `getScreenWidth()`, `getScreenHeight()`, `getCenterY()`, `getPanelWidth()`, `getStatusPanelX()`, `getStatusPanelY()`, `getInfoPanelX()`, `getInfoPanelY()` | Удалить неиспользуемые getters и связанный cached state | FIXED |
| 27 | HIGH | `holo_mainmenu` | `src/modules/holo_mainmenu/src/main/java/Holo/Project/mainmenu/util/MainMenuColors.java:11-41` | Палитра main menu держала пакет мёртвых констант и helper, оставшихся после вырезанных экранов/панелей | Workspace search дал `0` usage для `ACCENT_SECONDARY`, `TEXT_DIM`, `LOGO_GLOW`, `PROGRESS_BAR_BACKGROUND`, `PROGRESS_BAR_BORDER` и `MainMenuColors.lerp(...)` | Оставить только реально используемую palette surface | FIXED |
| 28 | MEDIUM | `holo_mainmenu` | `src/modules/holo_mainmenu/src/main/java/Holo/Project/mainmenu/component/MainMenuLogoRenderer.java:40-44` | `MainMenuLogoRenderer` оставлял compile-warning на implicit `double -> float` narrowing в анимационной фазе | `./gradlew.bat :holo_mainmenu:compileJava` после dead-code cleanup дал `warning: [lossy-conversions] implicit cast from double to float in compound assignment is possibly lossy` на `glowPhase -= Math.PI * 2` | Явно привести выражение к `float`, чтобы warning не оставался нормой модуля | FIXED |
| 29 | HIGH | `holo_dev_gui` | `src/modules/holo_dev_gui/src/main/java/Holo/Project/devgui/screen/DevGuiThemeRenderer.java:38-44,109-116` | Dev GUI renderer нарушал GUI-scale contract и передавал в `Screen` raw window-space mouse coordinates | `DevGuiThemeRenderer.render(...)` брал `client.mouse.getX/Y()`, тогда как `DevMenuScreen` живёт в scaled `Screen`-координатах; проект уже использует каноническую конвертацию в `DefaultGuiThemeRenderer` | Конвертировать mouse coordinates в scaled-space перед передачей в `screen.render(...)` | FIXED |
| 30 | HIGH | `holo_dev_gui` | `src/modules/holo_dev_gui/src/main/java/Holo/Project/devgui/screen/DevMenuScreen.java:148-179` | Refresh-path Dev GUI держал stale `FeatureManagerService` и маскировал сбой generic degraded row без полного сигнала | `refreshData()` не сбрасывал `featureManagerService` перед новым сбором, поэтому после предыдущего успешного refresh toggle-path оставался активным даже при следующем сбое; catch добавлял только `"No features loaded"` | Сбрасывать service state перед refresh и логировать полный exception, сохраняя visible degraded row | FIXED |
| 31 | HIGH | `holo_dev_gui` | `src/modules/holo_dev_gui/src/main/java/Holo/Project/devgui/screen/DevMenuScreen.java:324-340,575-604` | Theme/status info внизу экрана исчезал silently при проблемах с core/services | `resolveCoreServices()` резал exception до debug-only logging и возвращал `false`, а `buildThemeInfo()` просто возвращал `null`, убирая правую часть status-bar без release-visible marker | Делать сбой visible: логировать service-resolution exception полноценно и показывать явную degraded theme marker в status-bar | FIXED |
| 32 | MEDIUM | `holo_dev_gui` | `src/modules/holo_dev_gui/src/main/java/Holo/Project/devgui/widget/SettingWidgetFactory.java:28-46`, `src/modules/holo_dev_gui/src/main/java/Holo/Project/devgui/widget/UnsupportedSettingWidget.java:1-57`, `src/modules/holo_dev_gui/src/main/java/Holo/Project/devgui/widget/FeatureSettingsPanel.java:31-44` | Settings widget factory покрывал только часть settings surface и оставлял неподдержанные типы на `TODO + return null` | `SettingWidgetFactory` больше не возвращает `null`: unsupported settings получают read-only `UnsupportedSettingWidget`, а `FeatureSettingsPanel` перестал silently пропускать элементы | Сохранять visible degraded path вместо `null`-контракта; при добавлении новых setting-типов расширять отдельными виджетами без возврата `null` | FIXED |
| 33 | HIGH | `holo_features_part_1` | `src/modules/holo_features_part_1/src/main/java/Holo/Project/features/part1/StyleSwitcherFeature.java:66-99,121-182,317-320` | `StyleSwitcherFeature` silently no-op'ил при отсутствии `ThemeManagerService`, хотя пользователь продолжал видеть живые selector-ы GUI/HUD стилей | `onRegister()`, `onTick()`, `refreshAvailableStyles()`, `applyGuiStyle()` и `applyHudStyle()` уходили в `return` без единого runtime marker; health-check падал только в diagnostics, но пользовательский change-path молчал | Добавить one-shot `WARN` на missing `ThemeManagerService` и повторный sync стилей при позднем появлении сервиса | FIXED |
| 34 | HIGH | `holo_features_part_1` | `src/modules/holo_features_part_1/src/main/java/Holo/Project/features/part1/ThemeFeature.java:142-168,205-207,414-443,661-664` | `ThemeFeature` мог навсегда застрять в урезанном override-surface, если `ThemeManagerService` отсутствовал в момент регистрации | `onRegister()` вызывал `buildOverrides()` даже при `themeManager == null`; старый guard `overridesInitialized` больше не позволял досинхронизировать options/bundles, а health-check при этом сообщал `OK` | Разрешить повторный sync override target'ов, честно помечать degraded health и логировать missing `ThemeManagerService` один раз | FIXED |
| 35 | HIGH | `holo_features_part_1` | `src/modules/holo_features_part_1/src/main/java/Holo/Project/features/part1/ThemeFeature.java:176-190` | Async system-theme probe в `ThemeFeature` деградировал debug-only и скрывал real failure system-mode branch | При exception в `CompletableFuture<Boolean>` feature резал сигнал до `HoloLogger.debug(... e.getMessage())`, поэтому release-сборка теряла причину, почему system-theme mode перестал обновляться | Поднимать full error signal и гасить повторный spam через one-shot flag | FIXED |
| 36 | MEDIUM | `holo_features_part_1` | `src/modules/holo_features_part_1/src/main/java/Holo/Project/features/part1/NoFireFeature.java:40,135` | `NoFireFeature` оставлял compile-warning `[this-escape]` на settings-container, в отличие от остальных feature-settings классов пакета | `./gradlew.bat :holo_features_part_1:compileJava --rerun-tasks` до фикса поднимал warning на `NoFireFeatureSettings`; именно этот settings-container был единственным non-final в модуле | Сделать `NoFireFeature` и `NoFireFeatureSettings` final, чтобы warning не оставался нормой модуля | FIXED |
| 37 | LOW | `holo_features_part_2` | `src/modules/holo_features_part_2/src/main/java/Holo/Project/features/part2/HotBarFeature.java:185-189` | В fallback-render surface остался комментарий-шрам от старой точечной диагностики | `render(...)` содержал закомментированный `HoloLogger.warn(...)`, хотя предупреждение о missing themed renderer уже централизовано в `HudManager` | Удалить stale commented-out warning и оставить один источник диагностики | FIXED |

### 1.1) Phantom import

| # | Severity | Модуль | Файл:Строка | Описание | Доказательство | Рекомендация | Статус |
|---|----------|--------|-------------|----------|---------------|-------------|--------|
| 5 | LOW | `holo_api` | `src/modules/holo_api/src/main/java/Holo/Project/api/feature/setting/FeatureSettings.java:32-34` | Неиспользуемый импорт `org.jetbrains.annotations.Nullable` | Проверка по simple-name occurrence показала одно вхождение (`import`) и `0` использований в теле файла | Удалить импорт | FIXED |

### 1.7) Ресурсы и конфигурация

| # | Severity | Модуль | Файл:Строка | Описание | Доказательство | Рекомендация | Статус |
|---|----------|--------|-------------|----------|---------------|-------------|--------|
| 12 | HIGH | `holo_core` | `src/modules/holo_core/src/main/resources/assets/holo_core/sounds/brick.ogg` | Dead resource: звук лежал в дереве, но нигде не публиковался и не использовался | Сопоставление `assets/holo_core/sounds/*.ogg` с `assets/holo_core/sounds.json` выявило orphan; `rg -n "brick" src/modules Docs -g "*.java" -g "*.json" -g "*.ini" -g "*.md"` дал `0 hits` | Удалить orphan resource | FIXED |
| 16 | HIGH | `holo_gui_theme_1` | `src/modules/holo_gui_theme_1/src/main/java/Holo/Project/theme/gui/t1/window/component/AlphaComponent.java:42`, `src/modules/holo_gui_theme_1/src/main/java/Holo/Project/theme/gui/t1/window/component/SaturationComponent.java:38`, `src/modules/holo_gui_theme_1/src/main/resources/fabric.mod.json:13-19` | GUI theme использовала shared color-picker textures из `holo_core`, но не объявляла `holo_core` как pillar-зависимость | Live code использовал `Identifier.of("holo_core", ...)`, а `fabric.mod.json` темы зависел только от `holo_api` и `holo_rendering`; это делало core-asset contract скрытым | Сохранить shared textures в `holo_core`, но сделать зависимость явной в Fabric metadata и не держать theme-дубликаты ресурсов | FIXED |
| 38 | HIGH | `holo_hud_theme_1` | `src/modules/holo_hud_theme_1/src/main/java/Holo/Project/themes/hud1/resources/HudTextures.java:4-22`, `src/modules/holo_hud_theme_1/src/main/resources/fabric.mod.json:13-19` | HUD theme использовала shared HUD/hotbar textures из `holo_core`, но не объявляла `holo_core` как pillar-зависимость | `HudTextures` использовал `NS = "holo_core"`, но `fabric.mod.json` темы зависел только от `holo_api` и `holo_rendering`; shared core-assets были реальны, а metadata-контракт молчал | Оставить shared HUD/hotbar textures в `holo_core`, явно зависеть от `holo_core` в metadata и удалить theme-дубликаты PNG | FIXED |

---

## D) Граф зависимостей (текстовый)

```text
holo_api <- holo_core
holo_rendering <- holo_core
holo_api <- holo_gui_theme_1
holo_core <- holo_gui_theme_1
holo_rendering <- holo_gui_theme_1
holo_api <- holo_gui_theme_2
holo_rendering <- holo_gui_theme_2
holo_api <- holo_gui_theme_3
holo_rendering <- holo_gui_theme_3
holo_api <- holo_hooks
holo_core <- holo_hooks
holo_rendering <- holo_hooks
holo_api <- holo_features_part_1
holo_rendering <- holo_features_part_1
holo_api <- holo_features_part_2
holo_rendering <- holo_features_part_2
holo_api <- holo_features_part_3
holo_rendering <- holo_features_part_3
holo_api <- holo_mainmenu
holo_core <- holo_mainmenu
holo_rendering <- holo_mainmenu
holo_api <- holo_dev_gui
holo_core <- holo_dev_gui
holo_rendering <- holo_dev_gui
holo_api <- holo_hud_theme_1
holo_core <- holo_hud_theme_1
holo_rendering <- holo_hud_theme_1
holo_api <- holo_hud_theme_2
holo_rendering <- holo_hud_theme_2
holo_api <- holo_hud_theme_3
holo_rendering <- holo_hud_theme_3
```

### Проверка модульности

- `holo_api`
  - `rg -n -P "^import Holo\\.Project\\.(?!api)" src/modules/holo_api/src/main/java` → `0 hits`
  - Вывод: модуль не импортирует runtime-реализации из `holo_core`, theme/feature пакетов.
- `holo_core`
  - `build.gradle.kts` и `fabric.mod.json` синхронно зависят от `holo_api` и `holo_rendering`
  - на текущем проходе нарушений вида `holo_core -> theme/feature` не зафиксировано
- `holo_gui_theme_1`
  - Java-import boundary остаётся чистым: direct imports `holo_core` отсутствуют
  - shared core-assets formalized: color-picker textures остаются в `holo_core`, а `fabric.mod.json` темы теперь явно зависит от `holo_core`
- `holo_hud_theme_1`
  - Java-import boundary остаётся чистым: direct imports `holo_core` отсутствуют
  - shared core-assets formalized: HUD/hotbar textures остаются в `holo_core`, а `fabric.mod.json` темы теперь явно зависит от `holo_core`

---

## E) Исправления (Diffs)

### FIXED #1 — anti-fallback в `AbstractSetting`

- Файл: `src/modules/holo_api/src/main/java/Holo/Project/api/feature/setting/impl/AbstractSetting.java:151-153`

```diff
- HoloLogger.debug("Setting '" + id + "' listener error", e);
+ HoloLogger.error("Setting '" + id + "' listener error", e);
```

- Обоснование безопасности: settings pipeline не меняется, меняется только наблюдаемость ошибки.

### FIXED #6 — `EventBusImpl`

- Файл: `src/modules/holo_core/src/main/java/Holo/Project/core/event/EventBusImpl.java:94-129`

```diff
- ((EventHandler<T>) entry.handler()).handle(event);
- HoloLogger.error("...", e.getMessage());
+ dispatch(entry, event);
+ HoloLogger.error("...", e);
```

- Обоснование безопасности: event isolation сохранён, unchecked-cast локализован, диагностика стала полной.

### FIXED #7 — `SettingSerializer.safeApply`

- Файл: `src/modules/holo_core/src/main/java/Holo/Project/core/config/SettingSerializer.java:283-290`

```diff
- debug-only signal on apply failure
+ HoloLogger.warn("Failed to apply persisted setting '{}'", settingId)
```

- Обоснование безопасности: bad persisted value по-прежнему не валит конфиг, но больше не деградирует молча.

### FIXED #8 — HUD fallback contract

- Файл: `src/modules/holo_core/src/main/java/Holo/Project/core/hud/HudManager.java:421-447,499-512,666-677`

```diff
- if (renderer == null) { warn(...); continue; }
+ if (renderer == null) { warn(... using vanilla fallback ...); element.render(...); continue; }
```

- Обоснование безопасности: возвращено поведение, уже обещанное API и темами; intentional hide state сохранён через `isRenderingDisabled(...)`.

### FIXED #9 — полнота core diagnostics

- Файлы: `ActivityServiceFileImpl`, `ClientConfigServiceImpl`, `FeatureStatePersistence`, `HoloConfig`, `FriendServiceFileImpl`, `HudManager`, `NicknameRoleServiceImpl`, `ThemeManager`

```diff
- HoloLogger.error("... {}", e.getMessage());
+ HoloLogger.error("...", e);
```

- Обоснование безопасности: runtime flow не меняется, stack trace снова доступен в discovery/render/persistence путях.

### FIXED #10 — `ServiceRegistryImpl`

- Файл: `src/modules/holo_core/src/main/java/Holo/Project/core/service/ServiceRegistryImpl.java:54-85`

```diff
- Object impl = supplier.get();
- return Optional.of((T) impl);
+ synchronized (this) { T impl = serviceType.cast(requireNonNull(supplier.get())); ... }
```

- Обоснование безопасности: lazy singleton semantics теперь соответствует заявленному thread-safe контракту без изменения публичного API.

### FIXED #12 — dead resource `brick.ogg`

- Файл: `src/modules/holo_core/src/main/resources/assets/holo_core/sounds/brick.ogg`

```diff
- assets/holo_core/sounds/brick.ogg
```

- Обоснование безопасности: ресурс не фигурировал ни в `sounds.json`, ни в коде, ни в документации.

### FIXED #13 — sticky fallback в `Animations`

- Файл: `src/modules/holo_gui_theme_1/src/main/java/Holo/Project/theme/gui/t1/util/Animations.java:28-61`

```diff
- factory = new FallbackAnimationFactory();
+ return FALLBACK_FACTORY;
```

- Обоснование безопасности: поведение до инициализации core сохраняется, но после регистрации `AnimationFactory` тема больше не застревает на degraded fallback.

### FIXED #14 — sticky fallback в `GuiSounds`

- Файл: `src/modules/holo_gui_theme_1/src/main/java/Holo/Project/theme/gui/t1/util/GuiSounds.java:120-125`

```diff
- service = NoopGuiSoundService.INSTANCE;
+ return NoopGuiSoundService.INSTANCE;
```

- Обоснование безопасности: отсутствие sound-service по-прежнему не ломает GUI, но поздняя регистрация реального сервиса снова становится достижимой без перезапуска клиента.

### FIXED #15 — visible logging в `ModuleCardComponent`

- Файл: `src/modules/holo_gui_theme_1/src/main/java/Holo/Project/theme/gui/t1/component/ModuleCardComponent.java:792-864`

```diff
- HoloLogger.debug("Failed to ... {}", ..., e.getMessage());
+ HoloLogger.error("Failed to ...", e);
```

- Обоснование безопасности: error isolation copy/paste pipeline сохранён, меняется только наблюдаемость реальных сбоев clipboard/config flow.

### FIXED #16 — resource ownership `holo_gui_theme_1`

- Файлы: `AlphaComponent.java`, `SaturationComponent.java`, `src/modules/holo_gui_theme_1/src/main/resources/fabric.mod.json`

```diff
- "holo_rendering": "*"
+ "holo_rendering": "*",
+ "holo_core": "*"
```

- Обоснование безопасности: визуальный asset остаётся тем же самым и остаётся shared в `holo_core`; меняется только честность metadata-контракта, а временные theme-копии удаляются как дубликаты.

### FIXED #17 — stale mixin leftovers в `holo_hooks`

- Файлы: `src/modules/holo_hooks/src/main/java/Holo/Project/hooks/mixin/MixinTitleScreen.java:61-72`, `src/modules/holo_hooks/src/main/java/Holo/Project/hooks/mixin/MixinSplashOverlay.java:46-57`

```diff
- private boolean holo$shouldRedirect() { ... }
- @Shadow private float progress;
- @Shadow private long reloadStartTime;
```

- Обоснование безопасности: helper/shadow surface нигде не использовались ни mixin-инъекциями, ни обычным кодом; удаление не меняет runtime-путь.

### FIXED #18 — silent bind polling в `HoloHooksEntrypoint`

- Файл: `src/modules/holo_hooks/src/main/java/Holo/Project/hooks/HoloHooksEntrypoint.java:165-182`

```diff
- if (core == null || !core.isInitialized()) return;
- if (featureManager == null) return;
+ if (core == null || !core.isInitialized()) { warn-once(...); return; }
+ if (featureManager == null) { warn-once(...); return; }
```

- Обоснование безопасности: hot-path не меняется, кроме one-shot сигнализации на реально abnormal runtime-состояниях.

### FIXED #19 — visible degradation в `MixinTitleScreen`

- Файл: `src/modules/holo_hooks/src/main/java/Holo/Project/hooks/mixin/MixinTitleScreen.java:27-58`

```diff
- HoloLogger.debug("[MixinTitleScreen] HoloCore not ready ...");
- HoloLogger.debug("[MixinTitleScreen] MainMenuService missing ...");
- HoloLogger.debug("[MixinTitleScreen] MainMenuService declined ...");
+ HoloLogger.warn("[MixinTitleScreen] HoloCore not ready ...");
+ HoloLogger.warn("[MixinTitleScreen] MainMenuService missing ...");
+ HoloLogger.warn("[MixinTitleScreen] MainMenuService declined ...");
```

- Обоснование безопасности: intentional disable-path оставлен без изменения; меняется только наблюдаемость bug-path'ов.

### FIXED #20 — visible degradation в connect/terrain mixins

- Файлы: `src/modules/holo_hooks/src/main/java/Holo/Project/hooks/mixin/MixinConnectScreen.java:40-55`, `src/modules/holo_hooks/src/main/java/Holo/Project/hooks/mixin/MixinDownloadingTerrainScreen.java:36-51`

```diff
- HoloLogger.debug("[MixinConnectScreen] HoloCore not ready ...");
- HoloLogger.debug("[MixinConnectScreen] MainMenuService missing ...");
+ HoloLogger.warn("[MixinConnectScreen] HoloCore not ready ...");
+ HoloLogger.warn("[MixinConnectScreen] MainMenuService missing ...");
```

- Обоснование безопасности: vanilla fallback behaviour сохранён; фикс касается только anti-fallback visibility на missing-core/missing-service ветках.

### FIXED #21 — silent splash fallback в `MixinSplashOverlay`

- Файл: `src/modules/holo_hooks/src/main/java/Holo/Project/hooks/mixin/MixinSplashOverlay.java:71-95`

```diff
- if (core == null || !core.isInitialized()) { return; }
- if (menuService == null || !menuService.isLoadingScreenEnabled()) { return; }
+ if (core == null || !core.isInitialized()) { warn-once(...); return; }
+ if (menuService == null) { warn-once(...); return; }
+ if (!menuService.isLoadingScreenEnabled()) { return; }
```

- Обоснование безопасности: UX-degradation на пользовательском disable-path не меняется; abnormal runtime-contract violations перестают быть silent.

### FIXED #22 — GL-state leak в `ShapeRenderer`

- Файл: `src/modules/holo_rendering/src/main/java/Holo/Project/api/util/ShapeRenderer.java:321-384`

```diff
- RenderSystem.enableDepthTest();
- ...
- RenderSystem.disableBlend();
+ RenderSystem.enableDepthTest();
+ try { ... } finally {
+     RenderSystem.disableDepthTest();
+     RenderSystem.disableBlend();
+ }
```

- Обоснование безопасности: все in-repo вызовы `ShapeRenderer` происходят из 2D GUI/HUD pipeline; фикс не меняет геометрию/шейдеры, а только убирает утечку глобального depth-state за пределы вызова.

### FIXED #23 — single-char gradient contract в `FontRenderer`

- Файл: `src/modules/holo_rendering/src/main/java/Holo/Project/api/system/font/FontRenderer.java:232-246`

```diff
- float t = (float) i / (textLength - 1);
+ int gradientDenominator = Math.max(1, textLength - 1);
+ float t = (float) i / gradientDenominator;
```

- Обоснование безопасности: поведение multi-character градиента не меняется; single-character строка перестаёт уходить в некорректную интерполяцию.

### FIXED #24 — write-only animation state в `MainMenuBackgroundRenderer`

- Файл: `src/modules/holo_mainmenu/src/main/java/Holo/Project/mainmenu/component/MainMenuBackgroundRenderer.java:31-55`

```diff
- private float time = 0;
- time += 0.05f;
```

- Обоснование безопасности: поле нигде не читалось и не влияло ни на координаты частиц, ни на фон, поэтому удаление не меняет визуальное поведение.

### FIXED #25 — dead logo-width contract в `holo_mainmenu`

- Файлы: `src/modules/holo_mainmenu/src/main/java/Holo/Project/mainmenu/component/MainMenuLogoRenderer.java:26-44`, `src/modules/holo_mainmenu/src/main/java/Holo/Project/mainmenu/screen/HoloMainMenuScreen.java:83-107`

```diff
- public MainMenuLogoRenderer(int centerX, int y, int maxWidth)
- layout.getLogoWidth()
+ public MainMenuLogoRenderer(int centerX, int y)
```

- Обоснование безопасности: `maxWidth` нигде не участвовал в расчётах текста/матриц; убран только неиспользуемый plumbing между layout, screen и renderer.

### FIXED #26 — мёртвый layout API в `MainMenuLayout`

- Файл: `src/modules/holo_mainmenu/src/main/java/Holo/Project/mainmenu/util/MainMenuLayout.java:11-54`

```diff
- getScreenWidth()
- getScreenHeight()
- getCenterY()
- getPanelWidth()
- getStatusPanelX()
- getStatusPanelY()
- getInfoPanelX()
- getInfoPanelY()
```

- Обоснование безопасности: все удалённые getters имели `0` usage по всему `src/modules`; публичный runtime-путь `HoloMainMenuScreen` использует только оставшиеся button/logo accessors.

### FIXED #27 — dead palette surface в `MainMenuColors`

- Файл: `src/modules/holo_mainmenu/src/main/java/Holo/Project/mainmenu/util/MainMenuColors.java:11-41`

```diff
- ACCENT_SECONDARY
- TEXT_DIM
- LOGO_GLOW
- PROGRESS_BAR_BACKGROUND
- PROGRESS_BAR_BORDER
- lerp(...)
```

- Обоснование безопасности: удалены только элементы, на которые поиск по workspace дал `0` ссылок; текущий main menu использует подмножество констант, оставшееся в файле.

### FIXED #28 — warning hygiene в `MainMenuLogoRenderer`

- Файл: `src/modules/holo_mainmenu/src/main/java/Holo/Project/mainmenu/component/MainMenuLogoRenderer.java:40-44`

```diff
- glowPhase -= Math.PI * 2;
+ glowPhase -= (float) (Math.PI * 2);
```

- Обоснование безопасности: значение фазы остаётся тем же, меняется только явность приведения и исчезает compile-warning.

### FIXED #29 — GUI-scale contract в `DevGuiThemeRenderer`

- Файл: `src/modules/holo_dev_gui/src/main/java/Holo/Project/devgui/screen/DevGuiThemeRenderer.java:38-44,109-116`

```diff
- int mouseX = (int) context.client().mouse.getX();
- int mouseY = (int) context.client().mouse.getY();
+ int mouseX = getScaledMouseX(client);
+ int mouseY = getScaledMouseY(client);
```

- Обоснование безопасности: mouse input уже приходит в scaled-space через `Screen` callbacks; фикс только выравнивает render-path с тем же контрактом и убирает desync hover/click при GUI scale != 1.

### FIXED #30 — stale service state в `DevMenuScreen.refreshData`

- Файл: `src/modules/holo_dev_gui/src/main/java/Holo/Project/devgui/screen/DevMenuScreen.java:148-179`

```diff
+ featureManagerService = null;
- HealthStatus.degraded("FeatureManagerService not accessible")
+ HoloLogger.error("DevMenuScreen: failed to collect features via FeatureManagerService", e);
+ HealthStatus.degraded("FeatureManagerService access failed; see log")
```

- Обоснование безопасности: успешный refresh продолжает собирать тот же feature list, а неуспешный больше не оставляет UI привязанным к устаревшему `FeatureManagerService`.

### FIXED #31 — visible degradation для theme info в `DevMenuScreen`

- Файл: `src/modules/holo_dev_gui/src/main/java/Holo/Project/devgui/screen/DevMenuScreen.java:324-340,575-604`

```diff
- HoloLogger.debug("Failed to resolve core services in DevMenuScreen: {}", e.getMessage());
- return null;
+ HoloLogger.error("DevMenuScreen: failed to resolve core services", e);
+ return "Themes: unavailable";
```

- Обоснование безопасности: status-bar по-прежнему остаётся необязательной диагностикой, но деградация больше не silent; нормальный путь с активными GUI/HUD themes не меняется.

### FIXED #33 — anti-fallback в `StyleSwitcherFeature`

- Файл: `src/modules/holo_features_part_1/src/main/java/Holo/Project/features/part1/StyleSwitcherFeature.java:66-99,121-182,317-320`

```diff
- if (themeManager == null) { return; }
+ if (themeManager == null) { logMissingThemeManager(); return; }
+ HoloLogger.warn("StyleSwitcherFeature: ThemeManagerService not available; style switching is disabled");
```

- Обоснование безопасности: при штатно зарегистрированном `ThemeManagerService` поведение не меняется; в abnormal branch feature больше не делает silent no-op и автоматически досинхронизируется, если сервис появился позже.

### FIXED #34 — late ThemeManager sync в `ThemeFeature`

- Файл: `src/modules/holo_features_part_1/src/main/java/Holo/Project/features/part1/ThemeFeature.java:142-168,205-207,414-443,661-664`

```diff
- private boolean overridesInitialized = false;
- if (overridesInitialized) { return; }
+ if (themeManager == null) { logMissingThemeManager(); } else { buildOverrides(); }
+ if (overrides.containsKey(key)) { continue; }
+ return HealthStatus.degraded("ThemeManagerService not available; override surface limited");
```

- Обоснование безопасности: existing override settings и palette semantics сохраняются, но feature больше не фиксирует settings surface в урезанном состоянии при позднем появлении `ThemeManagerService`.

### FIXED #35 — async probe diagnostics в `ThemeFeature`

- Файл: `src/modules/holo_features_part_1/src/main/java/Holo/Project/features/part1/ThemeFeature.java:176-190`

```diff
- HoloLogger.debug("ThemeFeature: async dark-mode probe failed: {}", e.getMessage());
+ if (!asyncDarkModeFailureLogged) {
+     HoloLogger.error("ThemeFeature: async dark-mode probe failed", e);
+ }
```

- Обоснование безопасности: system-theme mode по-прежнему удерживает последнее корректное значение, но причина сбоя больше не теряется в release-runtime и не заспамливает лог на каждом poll.

### FIXED #36 — warning hygiene в `NoFireFeature`

- Файл: `src/modules/holo_features_part_1/src/main/java/Holo/Project/features/part1/NoFireFeature.java:40,135`

```diff
- public class NoFireFeature implements Feature, NoFireSettings
- public static class NoFireFeatureSettings extends AbstractFeatureSettings
+ public final class NoFireFeature implements Feature, NoFireSettings
+ public static final class NoFireFeatureSettings extends AbstractFeatureSettings
```

- Обоснование безопасности: класс и settings-container нигде не расширяются; фикс убирает compile-warning без изменения runtime-contract или service registration path.

### FIXED #37 — refactoring scar в `HotBarFeature`

- Файл: `src/modules/holo_features_part_2/src/main/java/Holo/Project/features/part2/HotBarFeature.java:185-189`

```diff
- // HoloLogger.warn("HotBarFeature: no themed renderer...");
+ // Предупреждение о missing renderer централизованно пишет HudManager.
```

- Обоснование безопасности: runtime-path не меняется; убран только stale comment-scaffold, который дублировал уже централизованную диагностику `HudManager`.

### FIXED #38 — resource ownership в `holo_hud_theme_1`

- Файлы: `src/modules/holo_hud_theme_1/src/main/java/Holo/Project/themes/hud1/resources/HudTextures.java:4-22`, `src/modules/holo_hud_theme_1/src/main/resources/fabric.mod.json`

```diff
- "holo_rendering": "*"
+ "holo_rendering": "*",
+ "holo_core": "*"
```

- Обоснование безопасности: рендереры продолжают использовать shared PNG из `holo_core`; меняется только честность runtime metadata, а theme-дубликаты ресурсов удаляются как лишний слой, не меняя визуальный контракт темы.

### FIXED #39 — visible degradation в HUD renderers `holo_hud_theme_1`

- Файлы: `src/modules/holo_hud_theme_1/src/main/java/Holo/Project/themes/hud1/renderers/ConsumableHudRenderer.java:156-167`, `src/modules/holo_hud_theme_1/src/main/java/Holo/Project/themes/hud1/renderers/CoolDownsHudRenderer.java:206-238`, `src/modules/holo_hud_theme_1/src/main/java/Holo/Project/themes/hud1/renderers/HotBarHudRenderer.java:226-236`, `src/modules/holo_hud_theme_1/src/main/java/Holo/Project/themes/hud1/renderers/HotKeysHudRenderer.java:218-248`, `src/modules/holo_hud_theme_1/src/main/java/Holo/Project/themes/hud1/renderers/ModulesListHudRenderer.java:231-261`, `src/modules/holo_hud_theme_1/src/main/java/Holo/Project/themes/hud1/renderers/PotionsHudRenderer.java:259-265`, `src/modules/holo_hud_theme_1/src/main/java/Holo/Project/themes/hud1/renderers/WatermarkHudRenderer.java:420-430`

```diff
- return core.services().get(...).orElse(DEFAULT_SETTINGS);
- HoloLogger.debug("... {}", e.getMessage());
+ return core.services().get(...).orElseGet(() -> { HoloLogger.warn("..."); return DEFAULT_SETTINGS; });
+ HoloLogger.error("...", e);
```

- Обоснование безопасности: normal-path render semantics и fallback defaults не меняются; меняется только видимость abnormal runtime-contract failures, которые больше не уходят в silent/debug-only деградацию.

### Также закрыто быстрыми безопасными правками

- `AbstractFeatureSettings`: `register(...)` сделан `final`, unchecked cast заменён на `type.cast(...)`
- `FeatureSettings`: удалён phantom import
- `FeatureManager`: удалены write-only поля старой wiring-схемы, repeated-error status нормализован через `describeError(...)`
- `FriendServiceFileImpl`: удалён мёртвый локал `lower`
- `HoloCoreEntrypoint`: выправлен malformed Javadoc header
- `Feature`: контракт описаний поднят на базовый интерфейс, production feature-классы получили реальные `description()`
- `BindSettingImpl` / `TextSettingImpl`: reference DSL в `holo_api` снова покрывает live GUI surface
- `SettingWidgetFactory`: unsupported settings больше не теряются через `return null`, Dev GUI показывает read-only fallback widget
- `MixinInGameHud`: убрана stale suppression-ветка `renderOverlayMessage` при включённом `hot_bar`
- `HueComponent`: убраны локальные compile-warning на redundant casts

### Верификация

- `./gradlew.bat :holo_hooks:compileJava` → **BUILD SUCCESSFUL**
- `./gradlew.bat :holo_rendering:compileJava` → **BUILD SUCCESSFUL**
- `./gradlew.bat :holo_mainmenu:compileJava` → **BUILD SUCCESSFUL**
- `./gradlew.bat :holo_dev_gui:compileJava` → **BUILD SUCCESSFUL**
- `./gradlew.bat :holo_features_part_1:compileJava --rerun-tasks` → **BUILD SUCCESSFUL**
- `./gradlew.bat :holo_features_part_2:compileJava --rerun-tasks` → **BUILD SUCCESSFUL**
- `./gradlew.bat :holo_features_part_3:compileJava --rerun-tasks` → **BUILD SUCCESSFUL**
- `./gradlew.bat :holo_hud_theme_1:compileJava --rerun-tasks` → **BUILD SUCCESSFUL**
- `./gradlew.bat build` → **BUILD SUCCESSFUL**
- После `holo_api`, `holo_core`, `holo_gui_theme_1`, `holo_hooks`, `holo_rendering`, `holo_mainmenu`, `holo_dev_gui`, `holo_features_part_1`, `holo_features_part_2`, scaffold-only packs и `holo_hud_theme_1` pass root-build компилируется без ошибок.
- Последний `./gradlew.bat build` после полного sync всех модулей и audit-артефактов прошёл без compile errors.
- Автотестов в репозитории нет.
- Полноценный smoke-test GUI/HUD в рантайме на этом проходе не выполнялся.

---

## F) Итоговый статус

| Категория | Total | Fixed | Remaining | Blocked |
|-----------|-------|-------|-----------|---------|
| Dead code / dead contracts | 9 | 9 | 0 | 0 |
| Architecture / runtime contracts | 5 | 5 | 0 | 0 |
| Hacks / anti-fallback | 17 | 17 | 0 | 0 |
| Code quality / warning hygiene | 8 | 8 | 0 | 0 |
| Resources / config | 2 | 2 | 0 | 0 |

---

## G) Рекомендации для следующего чата

- Открытых confirmed in-repo findings после полного sterility pass не осталось.
- Scaffold-only модули `holo_features_part_3`, `holo_gui_theme_2/3`, `holo_hud_theme_2/3` оставить как **ALLOWED PLACEHOLDER** до появления реального production surface; текущий аудит подтвердил, что они не маскируются под завершённые реализации.
- Внешний warning-noise от стороннего `gson` jar не относится к исходникам workspace и не требует локального code-fix в этом репозитории.
