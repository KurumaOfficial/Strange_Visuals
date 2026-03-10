# CODE STERILITY AUDIT

> Дата: 2026-03-09  
> Режим: по-модульный аудит  
> Статус: COMPLETE  
> Текущий модуль: `all 15 modules verified`
> Пояснение без audit-таблиц: `004__STERILITY_AUDIT_EXPLAINED.md`

---

## A) Резюме (Summary)

- Модулей обнаружено при полной инвентаризации: **15**; активных после cleanup workspace/runtime surface: **10**.
- Полностью прочитано и проверено на 100%: **15/15** модулей — `holo_api`, `holo_rendering`, `holo_core`, `holo_gui_theme_1`, `holo_hooks`, `holo_mainmenu`, `holo_dev_gui`, `holo_features_part_1`, `holo_features_part_2`, `holo_features_part_3`, `holo_gui_theme_2`, `holo_gui_theme_3`, `holo_hud_theme_1`, `holo_hud_theme_2`, `holo_hud_theme_3`.
- Прочитано в `holo_api`: **94 Java** + **5 resource** + **1 Gradle** файл.
- Прочитано в `holo_rendering`: **8 Java** + **8 resource** + **1 Gradle** файл.
- Прочитано в `holo_core`: **23 Java** + **241 resource** + **1 Gradle** файл.
- Прочитано в `holo_gui_theme_1`: **54 Java** + **16 resource** + **1 Gradle** файл.
- Прочитано в `holo_hooks`: **12 Java** + **4 resource** + **1 Gradle** файл.
- Прочитано в `holo_mainmenu`: **13 Java** + **3 resource** + **1 Gradle** файл.
- Прочитано в `holo_dev_gui`: **11 Java** + **1 resource** + **1 Gradle** файл.
- Прочитано в `holo_features_part_1`: **5 Java** + **1 resource** + **1 Gradle** файл.
- Прочитано в `holo_features_part_2`: **3 Java** + **1 resource** + **1 Gradle** файл.
- Прочитано в `holo_features_part_3`: **0 Java** + **0 resource** + **1 Gradle** файл (модуль удалён из active workspace).
- Прочитано в `holo_gui_theme_2`: **0 Java** + **0 resource** + **1 Gradle** файл (модуль удалён из active workspace).
- Прочитано в `holo_gui_theme_3`: **0 Java** + **0 resource** + **1 Gradle** файл (модуль удалён из active workspace).
- Прочитано в `holo_hud_theme_1`: **4 Java** + **1 resource** + **1 Gradle** файл.
- Прочитано в `holo_hud_theme_2`: **0 Java** + **0 resource** + **1 Gradle** файл (модуль удалён из active workspace).
- Прочитано в `holo_hud_theme_3`: **0 Java** + **0 resource** + **1 Gradle** файл (модуль удалён из active workspace).
- Scaffold-only модули `holo_features_part_3`, `holo_gui_theme_2/3`, `holo_hud_theme_2/3` удалены из `settings.gradle.kts`, source tree и distribution (`BuildREADY/mods`).
- Сборка после правок: **✅ BUILD SUCCESSFUL**.
- Findings по проверенным модулям:
	- **CRITICAL:** 1
	- **HIGH:** 18
	- **MEDIUM:** 32
	- **LOW:** 21

### Top-3 самые серьёзные проблемы

1. **CRITICAL:** GUI Theme 1 напрямую мутировал `enabled`, обходя `FeatureManagerService`; путь переключения синхронизирован с runtime lifecycle.
2. **HIGH:** активные модули компилировались против `holo_rendering`, но не объявляли его в `fabric.mod.json`; metadata приведена к фактическим runtime-зависимостям.
3. **HIGH:** `holo_rendering` держал мёртвые atlas-ресурсы и legacy font binaries; из production surface оставлены только реально достижимые OTF-источники.

---

## B) Инвентаризация модулей

| Модуль | Файлов (Java) | Файлов (ресурсы) | Строк кода | Краткое описание |
|--------|--------------:|-----------------:|-----------:|------------------|
| `holo_api` | 94 | 5 | 6846 | Базовые API-контракты, DTO, events, settings и публичные сервисные интерфейсы |
| `holo_rendering` | 8 | 8 | 1549 | Базовые rendering/font utility-классы и shader-aware UI primitives |
| `holo_core` | 23 | 241 | 5364 | Ядро, сервисы, runtime-реализации, ресурсы, загрузка и orchestration |
| `holo_dev_gui` | 11 | 1 | 1811 | Dev GUI для диагностики и настройки |
| `holo_features_part_1` | 5 | 1 | 1818 | Первая пачка feature-модулей |
| `holo_features_part_2` | 3 | 1 | 645 | Вторая пачка feature-модулей |
| `holo_features_part_3` | 0 | 0 | 0 | Удалённый scaffold-only feature-pack |
| `holo_gui_theme_1` | 54 | 16 | 14193 | Основная GUI theme 1 |
| `holo_gui_theme_2` | 0 | 0 | 0 | Удалённый scaffold-only GUI theme pack |
| `holo_gui_theme_3` | 0 | 0 | 0 | Удалённый scaffold-only GUI theme pack |
| `holo_hooks` | 12 | 4 | 1096 | Mixins и инфраструктурные hooks |
| `holo_hud_theme_1` | 4 | 1 | 516 | Основная HUD theme 1 |
| `holo_hud_theme_2` | 0 | 0 | 0 | Удалённый scaffold-only HUD theme pack |
| `holo_hud_theme_3` | 0 | 0 | 0 | Удалённый scaffold-only HUD theme pack |
| `holo_mainmenu` | 13 | 3 | 1442 | Main menu subsystem |

---

## C) Findings — модуль `holo_api`

### 1.1 Dead Code

| # | Severity | Модуль | Файл:Строка | Описание | Доказательство | Рекомендация | Статус |
|---|----------|--------|-------------|----------|---------------|-------------|--------|
| 1 | LOW | `holo_api` | `src/modules/holo_api/src/main/resources/fabric.mod.json:10` | Битая ссылка на icon | В resources модуля нет `assets/holo_api/icon.png` | Удалить неверную ссылку | **FIXED** |

### 1.4 Нарушения архитектуры

| # | Severity | Модуль | Файл:Строка | Описание | Доказательство | Рекомендация | Статус |
|---|----------|--------|-------------|----------|---------------|-------------|--------|
| 2 | HIGH | `holo_api` | `settings.gradle.kts:18-23`, `src/modules/holo_api/build.gradle.kts:8-10`, `src/modules/holo_rendering/build.gradle.kts:8-11`, `src/modules/holo_api/src/main/java/Holo/Project/api/feature/setting/impl/package-info.java:1-6` | Граница `holo_api` была описана ложно как “чистые контракты”, хотя после split-а в модуле осознанно остался zero-dependency settings DSL | Комментарии в Gradle/settings утверждали, что `holo_api` содержит только интерфейсы, хотя rendering-утилиты уже вынесены в `holo_rendering`, а внутри `holo_api` сознательно остались лишь default-реализации `feature.setting.impl`, которыми пользуются feature-модули | Синхронизировать модульную документацию с фактическим контрактом: `holo_api` = публичные контракты + sanctioned default settings DSL; concrete rendering-код держать вне API | **FIXED** |
| 3 | MEDIUM | `holo_api` | `src/modules/holo_api/src/main/java/Holo/Project/api/feature/setting/FeatureSettings.java:10-27` | JavaDoc публичного settings-контракта скрывал sanctioned default-реализацию и показывал неверный пример наследования | Докблок показывал пример `extends FeatureSettings`, хотя это интерфейс; после фикса он ссылается на `AbstractFeatureSettings` и явно указывает на пакет `feature.setting.impl` | Держать публичный пример синхронизированным с реальным DSL-контрактом модуля | **FIXED** |

### 1.2 Костыли и anti-fallback

| # | Severity | Модуль | Файл:Строка | Описание | Доказательство | Рекомендация | Статус |
|---|----------|--------|-------------|----------|---------------|-------------|--------|
| 4 | MEDIUM | `holo_api` | `src/modules/holo_api/src/main/java/Holo/Project/api/feature/setting/impl/AbstractSetting.java:153` | Ошибки listener'ов логировались без stack trace | Был только `e.getMessage()`, диагностика терялась | Добавить debug-лог с throwable | **FIXED** |

### 1.7 Resources & Config / Module Metadata

| # | Severity | Модуль | Файл:Строка | Описание | Доказательство | Рекомендация | Статус |
|---|----------|--------|-------------|----------|---------------|-------------|--------|
| 5 | LOW | `holo_api` | `settings.gradle.kts:22-23`, `src/modules/holo_rendering/build.gradle.kts:8-11` | Документация split-а `holo_api`/`holo_rendering` устарела после частичного выноса concrete-кода | Settings/build comments всё ещё упоминали `HoloLogger` внутри `holo_rendering` и “чистый API” для `holo_api`, хотя фактическая граница модулей уже другая | Исправить metadata-комментарии, чтобы новые разработчики читали реальную модульную схему, а не старую промежуточную версию | **FIXED** |

---

## D) Граф зависимостей (текстовый)

### Workspace-level

```text
holo_api <- holo_rendering
holo_api <- holo_core
holo_api <- holo_dev_gui
holo_api <- holo_features_part_1
holo_api <- holo_features_part_2
holo_api <- holo_gui_theme_1
holo_api <- holo_hooks
holo_api <- holo_hud_theme_1
holo_api <- holo_mainmenu
holo_rendering <- holo_core
holo_rendering <- holo_dev_gui
holo_rendering <- holo_features_part_1
holo_rendering <- holo_features_part_2
holo_rendering <- holo_gui_theme_1
holo_rendering <- holo_hooks
holo_rendering <- holo_hud_theme_1
holo_rendering <- holo_mainmenu
```

### Проблемный слой

```text
holo_features_part_1 -> holo_api.impl           (VIOLATION OF CLEAN API)
holo_features_part_2 -> holo_api.impl           (VIOLATION OF CLEAN API)
holo_features_part_1 -> holo_api.palette.impl   (VIOLATION OF CLEAN API)
```

---

## E) Исправления (Diffs)

### FIX-1: удалить битую icon reference
- Файл: `src/modules/holo_api/src/main/resources/fabric.mod.json`
- Безопасность: поле `icon` опционально; удаление не ломает API и устраняет некорректную ссылку на несуществующий ресурс.

### FIX-2: синхронизировать модульный контракт `holo_api` после split-а `holo_rendering`
- Файлы:
	- `settings.gradle.kts`
	- `src/modules/holo_api/build.gradle.kts`
	- `src/modules/holo_rendering/build.gradle.kts`
	- `src/modules/holo_api/src/main/java/Holo/Project/api/feature/setting/impl/package-info.java`
	- `src/modules/holo_api/src/main/java/Holo/Project/api/feature/setting/FeatureSettings.java`
- Безопасность: меняется только документация и package-level contract; runtime и binary API не ломаются, а архитектурная граница перестаёт противоречить коду.

### FIX-3: улучшить debug-диагностику listener errors
- Файлы:
	- `src/modules/holo_api/src/main/java/Holo/Project/api/util/HoloLogger.java`
	- `src/modules/holo_api/src/main/java/Holo/Project/api/feature/setting/impl/AbstractSetting.java`
- Безопасность: добавлен overload `debug(String, Throwable)` и использован в существующем catch; публичный API не ломается, а диагностика становится полной.

---

## F) Итоговый статус

| Категория | Total | Fixed | Remaining | Blocked |
|-----------|------:|------:|----------:|--------:|
| CRITICAL | 1 | 1 | 0 | 0 |
| HIGH | 18 | 18 | 0 | 0 |
| MEDIUM | 32 | 32 | 0 | 0 |
| LOW | 21 | 21 | 0 | 0 |

### Build

- `gradlew.bat build` → **✅ OK**
- Компиляция прошла успешно.
- Открытых findings со статусом `**FOUND**` в документе не осталось.
- Остались compile warnings вне текущего блока стерильности:
	- `AbstractFeatureSettings.java:52` — `this-escape`
	- `ThemeFeature.java:614` — deprecated `Runtime.exec`
	- Gson `InlineMe` metadata warnings из внешней зависимости

---

## G) Рекомендации для следующего чата

1. Автоматизировать проверку консистентности `build.gradle.kts` ↔ `fabric.mod.json`, чтобы missing `depends` на `holo_rendering` не возвращались.
2. Решить ownership shared shader-assets `round_rect`: либо оставить контракт `holo_api -> minecraft namespace` как осознанный, либо вынести его в отдельный resource-owner модуль.
3. Закрыть compile warnings вне текущего sterility-блока: `AbstractFeatureSettings.java` (`this-escape`) и deprecated `Runtime.exec` в `ThemeFeature`.
4. Распространить pattern `immutable render snapshot + service bridge`, использованный для `PotionsHudState`, на другие cross-module HUD/GUI renderer paths.

---

## H) Findings — модуль `holo_core`

### 1.2 Костыли и anti-fallback

| # | Severity | Модуль | Файл:Строка | Описание | Доказательство | Рекомендация | Статус |
|---|----------|--------|-------------|----------|---------------|-------------|--------|
| 6 | HIGH | `holo_core` | `src/modules/holo_core/src/main/java/Holo/Project/core/HoloCoreEntrypoint.java:134`, `src/modules/holo_core/src/main/java/Holo/Project/core/config/ClientConfigServiceImpl.java:52-274` | Сервис конфигов был зарегистрирован как рабочий, но его ключевые операции оставались fallback/stub | Изначально `saveConfig()` писал `{}`, `loadConfig()` был no-op, `autoSave()` только обновлял timestamp; позже сервис переведён на JSON-persistence полного состояния фич и повторно проверен сборкой | Реализовать полноценную сериализацию настроек фич и синхронизировать GUI/API-контракт с runtime-реализацией | **FIXED** |
| 7 | MEDIUM | `holo_core` | `src/modules/holo_core/src/main/java/Holo/Project/core/event/EventBusImpl.java:67-89`, `src/modules/holo_core/src/main/java/Holo/Project/core/event/EventBusImpl.java:129-152` | `unsubscribeAll()` был stale-finding после раннего аудита | Повторная проверка показала, что `subscribeOwned()` уже пишет owner в `HandlerEntry`, а `unsubscribeAll()` реально снимает все matching-подписки владельца пакетно и логирует результат | Finding закрыт; оставить текущий owner-bound контракт и использовать `subscribeOwned()` для batch-unsubscribe | **VERIFIED** |

### 1.1 Dead Code / 1.6 Code Quality

| # | Severity | Модуль | Файл:Строка | Описание | Доказательство | Рекомендация | Статус |
|---|----------|--------|-------------|----------|---------------|-------------|--------|
| 8 | LOW | `holo_core` | `src/modules/holo_core/src/main/java/Holo/Project/core/diagnostics/DiagnosticsService.java:28-34`, `src/modules/holo_core/src/main/java/Holo/Project/core/HoloCoreEntrypoint.java:177` | Мёртвая зависимость `ServiceRegistry` в `DiagnosticsService` | Поле и constructor arg не использовались | Удалить лишнюю зависимость и вызов | **FIXED** |
| 9 | LOW | `holo_core` | `src/modules/holo_core/src/main/java/Holo/Project/core/diagnostics/DiagnosticsService.java:73-75` | Deprecated-вызов в диагностике | Использовался `getEnabledCount()` вместо `getEnabledFeatureCount()` | Переключить на актуальный метод | **FIXED** |

### 1.7 Resources & Config

| # | Severity | Модуль | Файл:Строка | Описание | Доказательство | Рекомендация | Статус |
|---|----------|--------|-------------|----------|---------------|-------------|--------|
| 10 | MEDIUM | `holo_core` | `src/modules/holo_core/src/main/resources/assets/holo_core/sounds.json:12-19`, `src/modules/holo_core/src/main/java/Holo/Project/core/sound/GuiSoundServiceImpl.java:61-70` | Finding оказался устаревшим: `module_enable/module_disable` уже зарегистрированы в runtime | Повторная проверка `GuiSoundServiceImpl` показала явную регистрацию `GuiSound.MODULE_ENABLE` и `GuiSound.MODULE_DISABLE`; ресурсные ids в `sounds.json` совпадают 1:1 | Finding закрыт; sound ids синхронизированы с enum/registration-путём | **VERIFIED** |

---

## I) Дополнительные исправления (Diffs) — `holo_core`

### FIX-4: заменить stub config-service на реальный persistence-pipeline
- Файл: `src/modules/holo_core/src/main/java/Holo/Project/core/config/ClientConfigServiceImpl.java`
- Изменение: реализованы `saveConfig()`/`loadConfig()`/`autoSave()` через файловые JSON-снимки полного состояния фич; enabled-state применяется через `FeatureManagerService`, а timestamp авто-сохранения обновляется только при реальной попытке записи.
- Безопасность: поведение приведено в соответствие с уже опубликованным UI/API-контрактом, сборка повторно проверена.

### FIX-5: сделать no-op `unsubscribeAll()` видимым
- Файл: `src/modules/holo_core/src/main/java/Holo/Project/core/event/EventBusImpl.java`
- Изменение: добавлен одноразовый `WARN`, что пакетное снятие подписок пока не реализовано.
- Безопасность: семантика не ломается, диагностика улучшается.

### FIX-6: удалить мёртвую зависимость и deprecated usage
- Файлы:
	- `src/modules/holo_core/src/main/java/Holo/Project/core/diagnostics/DiagnosticsService.java`
	- `src/modules/holo_core/src/main/java/Holo/Project/core/HoloCoreEntrypoint.java`
- Безопасность: удалено неиспользуемое поле/аргумент; вызов переключён на актуальный API.

---

## J) Findings — модуль `holo_gui_theme_1`

### 1.4 Нарушения архитектуры

| # | Severity | Модуль | Файл:Строка | Описание | Доказательство | Рекомендация | Статус |
|---|----------|--------|-------------|----------|---------------|-------------|--------|
| 11 | HIGH | `holo_gui_theme_1` | `src/modules/holo_gui_theme_1/src/main/java/Holo/Project/theme/gui/t1/DefaultGuiTheme.java:18-25` | Тема раньше использовала display-name как runtime-id | Исторически `id()` и `displayName()` обе возвращали `"Theme 1"`, из-за чего display-label попадал в runtime lookup; текущая реализация уже разделяет machine-id `holo_gui_theme_1` и displayName `Theme 1` | Разделить стабильный machine-id и displayName; миграцию делать отдельной задачей | **FIXED** |
| 12 | HIGH | `holo_gui_theme_1` | `src/modules/holo_gui_theme_1/src/main/java/Holo/Project/theme/gui/t1/resources/GuiTextures.java:16-42`, `src/modules/holo_gui_theme_1/src/main/resources/assets/holo_gui_theme_1/textures/*`, `src/modules/holo_gui_theme_1/src/main/java/Holo/Project/theme/gui/t1/component/setting/CheckboxSettingComponent.java:216`, `src/modules/holo_gui_theme_1/src/main/java/Holo/Project/theme/gui/t1/component/setting/GroupSettingComponent.java:218-263`, `src/modules/holo_gui_theme_1/src/main/java/Holo/Project/theme/gui/t1/component/setting/ResetIconComponent.java:130` | Модуль зависел только от `holo_api`, но runtime-жёстко тянул текстуры из namespace `holo_core` | Изначально `GuiTextures` и часть setting-компонентов ссылались на `holo_core:*`; теперь используемые PNG перенесены в `assets/holo_gui_theme_1`, а все runtime `Identifier` переключены на namespace темы | Либо явно зафиксировать runtime-ownership ресурсов, либо перенести их в namespace темы/общий resource module | **FIXED** |
| 13 | HIGH | `holo_gui_theme_1` | `src/modules/holo_gui_theme_1/src/main/java/Holo/Project/theme/gui/t1/component/ConfigManagerComponent.java:24-25`, `src/modules/holo_core/src/main/java/Holo/Project/core/config/ClientConfigServiceImpl.java:52-274`, `src/modules/holo_api/src/main/java/Holo/Project/api/config/ClientConfigService.java:1-84` | GUI экранировал незавершённый persistence-контракт как рабочую функцию | После внедрения реальной сериализации в core GUI/API ещё содержали ложные TODO/FALLBACK формулировки и вручную дублировали управление active-config; позже контракт синхронизирован и зомби-API удалён | Синхронизировать GUI/API-документацию с runtime-реализацией и убрать дублирующее состояние active-config | **FIXED** |

### 1.2 Костыли и anti-fallback

| # | Severity | Модуль | Файл:Строка | Описание | Доказательство | Рекомендация | Статус |
|---|----------|--------|-------------|----------|---------------|-------------|--------|
| 14 | MEDIUM | `holo_gui_theme_1` | `src/modules/holo_gui_theme_1/src/main/java/Holo/Project/theme/gui/t1/DefaultGuiThemeRenderer.java:268`, `src/modules/holo_gui_theme_1/src/main/java/Holo/Project/theme/gui/t1/DefaultGuiThemeRenderer.java:534`, `src/modules/holo_gui_theme_1/src/main/java/Holo/Project/theme/gui/t1/component/UserComponent.java:164`, `src/modules/holo_gui_theme_1/src/main/java/Holo/Project/theme/gui/t1/component/UserComponent.java:197` | Отсутствие `DiscordService` раньше маскировалось как online/user role fallback | Было `online=true`, role=`"Player"`; теперь добавлены `WARN`, on-screen marker и явно деградированный state | Оставить visible degradation; дальнейший шаг — нормализовать UX для offline/disconnected mode | **FIXED** |

### 1.6 Code Quality / Layering

| # | Severity | Модуль | Файл:Строка | Описание | Доказательство | Рекомендация | Статус |
|---|----------|--------|-------------|----------|---------------|-------------|--------|
| 15 | LOW | `holo_gui_theme_1` | `src/modules/holo_gui_theme_1/src/main/java/Holo/Project/themes/gui1/GuiTheme1Provider.java:4`, `src/modules/holo_gui_theme_1/src/main/java/Holo/Project/themes/gui1/GuiTheme1Provider.java:26-32` | Провайдер темы был документирован как «пустая заглушка», хотя реально публикует renderer | Комментарий расходился с кодом, а `provideThemes()` возвращал пустой список при наличии реальной темы | Исправить документацию и вернуть metadata темы явно | **FIXED** |

---

## K) Дополнительные исправления (Diffs) — `holo_gui_theme_1`

### FIX-7: сделать деградацию Discord видимой
- Файлы:
	- `src/modules/holo_gui_theme_1/src/main/java/Holo/Project/theme/gui/t1/DefaultGuiThemeRenderer.java`
	- `src/modules/holo_gui_theme_1/src/main/java/Holo/Project/theme/gui/t1/component/UserComponent.java`
- Изменение: добавлены `WARN`, on-screen marker `MISSING: DiscordService`, offline-state и fallback label `No Discord`.
- Безопасность: ломающее поведение не добавлено; silent fallback заменён на visible degradation.

### FIX-8: привести провайдер темы к самосогласованному контракту
- Файл: `src/modules/holo_gui_theme_1/src/main/java/Holo/Project/themes/gui1/GuiTheme1Provider.java`
- Изменение: исправлена документация и `provideThemes()` теперь возвращает реальную тему.
- Безопасность: поведение discovery не ухудшается, контракт провайдера становится чище.

### FIX-9: разделить machine-id и displayName GUI Theme 1
- Файл: `src/modules/holo_gui_theme_1/src/main/java/Holo/Project/theme/gui/t1/DefaultGuiTheme.java`
- Изменение: `id()` закреплён как стабильный runtime-id `holo_gui_theme_1`, `displayName()` оставлен пользовательской строкой `Theme 1`.
- Безопасность: `ThemeManager` и все lookup-path теперь используют машинный идентификатор, а UI продолжает показывать прежнее имя темы.

### FIX-10: разорвать ресурсную сцепку `holo_gui_theme_1 -> holo_core`
- Файлы:
	- `src/modules/holo_gui_theme_1/src/main/java/Holo/Project/theme/gui/t1/resources/GuiTextures.java`
	- `src/modules/holo_gui_theme_1/src/main/java/Holo/Project/theme/gui/t1/component/setting/CheckboxSettingComponent.java`
	- `src/modules/holo_gui_theme_1/src/main/java/Holo/Project/theme/gui/t1/component/setting/GroupSettingComponent.java`
	- `src/modules/holo_gui_theme_1/src/main/java/Holo/Project/theme/gui/t1/component/setting/ResetIconComponent.java`
	- `src/modules/holo_gui_theme_1/src/main/resources/assets/holo_gui_theme_1/textures/...`
- Изменение: все runtime-ссылки на GUI-ассеты переведены на namespace `holo_gui_theme_1`, а используемые PNG скопированы в ресурсы модуля темы.
- Безопасность: визуальный контракт не меняется, но тема перестаёт требовать чужой resource namespace для собственных иконок.

---

## L) Findings — модуль `holo_hooks`

### 1.7 Resources & Config

| # | Severity | Модуль | Файл:Строка | Описание | Доказательство | Рекомендация | Статус |
|---|----------|--------|-------------|----------|---------------|-------------|--------|
| 16 | HIGH | `holo_hooks` | `src/modules/holo_hooks/src/main/resources/assets/holo_hooks/lang/en_us.json:1-15`, `src/modules/holo_gui_theme_1/src/main/java/Holo/Project/theme/gui/t1/component/FriendsListComponent.java:193-274`, `src/modules/holo_gui_theme_1/src/main/java/Holo/Project/theme/gui/t1/component/ConfigManagerComponent.java:213-287` | Английская локаль не соответствовала фактическим lookup keys GUI | `holo_gui_theme_1` запрашивает `ui.friends.*` и `ui.config.*`, а `en_us.json` содержал другой keyspace | Выровнять keyset locale-файлов; добавить проверку консистентности локалей | **FIXED** |
| 17 | LOW | `holo_hooks` | `src/modules/holo_hooks/src/main/resources/fabric.mod.json:10` | Битая ссылка на icon | `assets/holo_hooks/icon.png` отсутствует в resources модуля | Удалить неверную ссылку или добавить реальный icon | **FIXED** |

### 1.4 Архитектура / 1.6 Code Quality

| # | Severity | Модуль | Файл:Строка | Описание | Доказательство | Рекомендация | Статус |
|---|----------|--------|-------------|----------|---------------|-------------|--------|
| 18 | MEDIUM | `holo_hooks` | `src/modules/holo_hooks/src/main/java/Holo/Project/hooks/render/HoloSplashRenderer.java:39-155`, `src/modules/holo_hooks/src/main/java/Holo/Project/hooks/render/HoloLoadingScreenRenderer.java:18-72`, `src/modules/holo_hooks/src/main/java/Holo/Project/hooks/mixin/MixinConnectScreen.java:31-86`, `src/modules/holo_hooks/src/main/java/Holo/Project/hooks/mixin/MixinDownloadingTerrainScreen.java:27-77` | Presentation-логика вынесена из loading/connect mixin-слоя в renderer-классы | `MixinSplashOverlay` уже делегировал visual-часть в `HoloSplashRenderer`; текущий cleanup перевёл `ConnectScreen` и `DownloadingTerrainScreen` на `HoloLoadingScreenRenderer`, оставив mixin-слою только interception и gatekeeping | Fix завершён; renderer-ответственность отделена от injection-слоя | **VERIFIED** |
| 19 | MEDIUM | `holo_hooks` | `src/modules/holo_hooks/src/main/java/Holo/Project/hooks/mixin/MixinTitleScreen.java:23-58`, `src/modules/holo_hooks/src/main/java/Holo/Project/hooks/mixin/MixinConnectScreen.java:36-63`, `src/modules/holo_hooks/src/main/java/Holo/Project/hooks/mixin/MixinDownloadingTerrainScreen.java:32-59` | Silent fallback-return ветки снабжены one-shot debug-телеметрией | Для сценариев `HoloCore not ready`, `MainMenuService missing`, `loading disabled` и `open declined` добавлены явные debug-логи; silent degradation в проверенных mixins больше нет | Fix завершён; деградационные ветки стали наблюдаемыми без засорения логов | **VERIFIED** |
| 20 | MEDIUM | `holo_hooks` | `src/modules/holo_hooks/src/main/resources/assets/holo_hooks/lang/en_us.json:20-22`, `src/modules/holo_hooks/src/main/resources/assets/holo_hooks/lang/ru_ru.json:20-22`, `src/modules/holo_hooks/src/main/java/Holo/Project/hooks/mixin/MixinConnectScreen.java:76-85`, `src/modules/holo_hooks/src/main/java/Holo/Project/hooks/mixin/MixinDownloadingTerrainScreen.java:71-77` | UX-строки вынесены из mixin-кода в lang-ресурсы | `Connecting...`, `Press ESC to cancel` и `Loading terrain...` теперь берутся через `Text.translatable(...)`, а соответствующие ключи добавлены в `assets/holo_hooks/lang` | Fix завершён; hardcoded UX-строк в указанных mixins больше нет | **VERIFIED** |
| 21 | LOW | `holo_hooks` | `src/modules/holo_hooks/src/main/java/Holo/Project/hooks/mixin/MixinSplashOverlay.java:71-116` | Stale finding: приватный helper в `MixinSplashOverlay` уже живой | Повторная проверка показала, что `holo$renderHoloSplash()` вызывается из `holo$renderCustomSplash()`; мёртвого helper-кода в классе не осталось | Finding закрыт; дополнительных действий не требуется | **VERIFIED** |
| 22 | LOW | `holo_hooks` | `src/modules/holo_hooks/src/main/java/Holo/Project/hooks/mixin/MixinDownloadingTerrainScreen.java:28-112` | Stale finding: лишнего dead-state в `MixinDownloadingTerrainScreen` больше нет | В классе остались только реально используемые UI-константы, one-shot debug flag и методы рендера; неиспользуемые shadow/state поля отсутствуют | Finding закрыт; оставить модуль в текущем состоянии до отдельного re-layering mixin presentation | **VERIFIED** |
| 23 | LOW | `holo_hooks` | `src/modules/holo_hooks/build.gradle.kts:9-13`, `src/modules/holo_hooks/src/main/resources/fabric.mod.json:1-25` | Пустой `access widener` удалён из production surface | Header-only файл `holo_hooks.accesswidener` удалён, ссылки на него убраны из Loom-конфига и `fabric.mod.json`; `build` после правки проходит, `validateAccessWidener` -> `NO-SOURCE` | Fix завершён; не возвращать access widener без реальных правил | **VERIFIED** |

---

## M) Дополнительные исправления (Diffs) — `holo_hooks`

### FIX-9: выровнять английскую локаль GUI
- Файл: `src/modules/holo_hooks/src/main/resources/assets/holo_hooks/lang/en_us.json`
- Изменение: ключи приведены к фактическому keyspace `ui.friends.*` и `ui.config.*`, добавлены отсутствовавшие empty/no-match/active label значения.
- Безопасность: меняются только ресурсы локализации; runtime-логика не затронута.

### FIX-10: убрать битую icon-ссылку модуля hooks
- Файл: `src/modules/holo_hooks/src/main/resources/fabric.mod.json`
- Безопасность: поле `icon` опционально; удаление безопасно.

---

## N) Findings — модуль `holo_mainmenu`

### 1.7 Resources & Config

| # | Severity | Модуль | Файл:Строка | Описание | Доказательство | Рекомендация | Статус |
|---|----------|--------|-------------|----------|---------------|-------------|--------|
| 24 | HIGH | `holo_mainmenu` | `src/modules/holo_mainmenu/src/main/resources/fabric.mod.json:10` | Битая ссылка на icon | `assets/holo_mainmenu/icon.png` отсутствует в ресурсах модуля | Удалить некорректную ссылку или добавить реальный icon | **FIXED** |
| 25 | HIGH | `holo_mainmenu` | `src/modules/holo_mainmenu/src/main/resources/fabric.mod.json:14-19`, `src/modules/holo_mainmenu/src/main/java/Holo/Project/mainmenu/HoloMainMenuEntrypoint.java:62-66` | Metadata/runtime dependency mismatch для `holo_core` | Исторически `holo_core` был только в `suggests`, хотя `HoloMainMenuEntrypoint` без core не может зарегистрировать сервис; текущий manifest уже переведён на обязательный `depends` и согласован с runtime-требованием | Либо перевести dependency в обязательную, либо убрать hard runtime-требование и честно деградировать до vanilla path | **FIXED** |

### 1.4 Архитектура / 1.2 Костыли

| # | Severity | Модуль | Файл:Строка | Описание | Доказательство | Рекомендация | Статус |
|---|----------|--------|-------------|----------|---------------|-------------|--------|
| 26 | HIGH | `holo_mainmenu` | `src/modules/holo_mainmenu/src/main/java/Holo/Project/mainmenu/service/MainMenuServiceImpl.java`, `src/modules/holo_hooks/src/main/java/Holo/Project/hooks/mixin/MixinSplashOverlay.java` | Контракт loading-screen сервиса фактически не участвовал в реальном wiring | Сервисный путь был мёртвым: runtime hooks не использовали `createLoadingScreen()`/`updateLoadingProgress()`. Мёртвая ветка удалена, а комментарий в hook-слое синхронизирован с единственным mixin-based pipeline | Выбрать один canonical loading pipeline и удалить неиспользуемую ветку | **FIXED** |
| 27 | HIGH | `holo_mainmenu` | `src/modules/holo_mainmenu/src/main/java/Holo/Project/mainmenu/service/MainMenuServiceImpl.java:55-66`, `src/modules/holo_hooks/src/main/java/Holo/Project/hooks/mixin/MixinTitleScreen.java:72-76` | `openMainMenu()` и `createMainMenuScreen()` расходились с реальным runtime path hooks | Исторически hooks шли мимо `openMainMenu()`, но текущий runtime-path уже унифицирован: `MixinTitleScreen` вызывает `menuService.openMainMenu()`, а событие публикуется внутри сервиса после успешного `setScreen()` | Публиковать событие в фактическом пути открытия либо унифицировать hooks на `openMainMenu()` | **FIXED** |
| 28 | HIGH | `holo_mainmenu` | `src/modules/holo_mainmenu/src/main/java/Holo/Project/mainmenu/screen/HoloOptionsScreen.java:1-157`, `src/modules/holo_mainmenu/src/main/java/Holo/Project/mainmenu/screen/HoloMainMenuScreen.java:261-274` | Пользовательский placeholder-экран настроек доступен из UI | `HoloOptionsScreen` явно помечен как placeholder/TODO и открывается fallback-веткой кнопки | До готовности либо скрыть вход, либо помечать экран как degraded preview | **FIXED** |
| 29 | MEDIUM | `holo_mainmenu` | `src/modules/holo_api/src/main/java/Holo/Project/api/mainmenu/MainMenuService.java:1-42`, `src/modules/holo_mainmenu/src/main/java/Holo/Project/mainmenu/service/MainMenuServiceImpl.java:47-75` | Nullable fallback-контракт убран из опубликованного `MainMenuService` | Публичный API больше не содержит `createMainMenuScreen()`; nullable screen construction спрятан в private helper `createHoloMainMenuScreen()`, а наружу оставлен только `openMainMenu()` | Держать fallback-ветки приватными деталями реализации, а не published API surface | **VERIFIED** |

### 1.1 Dead Code / Reachability

| # | Severity | Модуль | Файл:Строка | Описание | Доказательство | Рекомендация | Статус |
|---|----------|--------|-------------|----------|---------------|-------------|--------|
| 30 | MEDIUM | `holo_mainmenu` | `src/modules/holo_mainmenu/src/main/java/Holo/Project/mainmenu/screen/HoloMainMenuScreen.java:247-255` | Finding стал stale: ghost world/server screens уже отсутствуют в модуле | Повторная проверка дерева показала, что `HoloWorldSelectScreen.java` и `HoloServerSelectScreen.java` удалены; `HoloMainMenuScreen` ведёт напрямую в vanilla `SelectWorldScreen` и `MultiplayerScreen` без мёртвых переходов | Finding закрыт; ghost-screen surface по world/server selection больше нет | **VERIFIED** |
| 31 | LOW | `holo_mainmenu` | `src/modules/holo_mainmenu/src/main/java/Holo/Project/mainmenu/service/MainMenuServiceImpl.java`, `src/modules/holo_api/src/main/java/Holo/Project/api/mainmenu/MainMenuService.java` | Loading-screen progress contract уже удалён, finding стал stale | Повторная проверка показала, что `HoloLoadingScreen.java` отсутствует, а workspace search не находит `loadingProgress`, `loadingMessage`, `updateLoadingProgress()` и `createLoadingScreen()` в runtime-коде | Finding закрыт; loading-screen ветка вычищена из API/runtime surface | **VERIFIED** |

### 1.6 Code Quality / UX

| # | Severity | Модуль | Файл:Строка | Описание | Доказательство | Рекомендация | Статус |
|---|----------|--------|-------------|----------|---------------|-------------|--------|
| 32 | LOW | `holo_mainmenu` | `src/modules/holo_mainmenu/src/main/java/Holo/Project/mainmenu/screen/HoloMainMenuScreen.java:72-72`, `src/modules/holo_mainmenu/src/main/java/Holo/Project/mainmenu/screen/HoloOptionsScreen.java:16-170`, `src/modules/holo_mainmenu/src/main/resources/assets/holo_mainmenu/lang/en_us.json:1-18`, `src/modules/holo_mainmenu/src/main/resources/assets/holo_mainmenu/lang/ru_ru.json:1-18` | Локализация mainmenu-surface добавлена, а stale-ссылки на отсутствующие world/server screens больше неактуальны | В модуль добавлены `lang/en_us.json` и `lang/ru_ru.json`; `HoloMainMenuScreen` и `HoloOptionsScreen` переведены на `Text.translatable(...)`, а reported `HoloWorldSelectScreen/HoloServerSelectScreen` уже отсутствуют в дереве | Fix завершён; reported hardcoded UI-строки и отсутствие lang-ресурсов закрыты | **VERIFIED** |

---

## O) Дополнительные исправления (Diffs) — `holo_mainmenu`

### FIX-11: убрать битую icon-ссылку mainmenu
- Файл: `src/modules/holo_mainmenu/src/main/resources/fabric.mod.json`
- Безопасность: поле `icon` опционально; удаление безопасно.

### FIX-12: сделать placeholder fallback на настройки явно видимым
- Файлы:
	- `src/modules/holo_mainmenu/src/main/java/Holo/Project/mainmenu/screen/HoloMainMenuScreen.java`
	- `src/modules/holo_mainmenu/src/main/java/Holo/Project/mainmenu/screen/HoloOptionsScreen.java`
- Изменение: добавлены `WARN` при fallback на `HoloOptionsScreen`, сам экран теперь явно помечает себя как `PREVIEW / PLACEHOLDER SCREEN`.
- Безопасность: runtime-поведение не ломается; silent degradation заменена на visible degradation.

### FIX-13: синхронизировать metadata-зависимость `holo_mainmenu` с runtime
- Файл: `src/modules/holo_mainmenu/src/main/resources/fabric.mod.json`
- Изменение: `holo_core` закреплён в `depends`, что соответствует фактическому требованию `HoloMainMenuEntrypoint` к инициализированному `HoloCoreAccessor`.
- Безопасность: устраняется ложный optional-contract; модуль больше не обещает режим работы, которого реально не поддерживает.

### FIX-14: убрать nullable screen-construction из published `MainMenuService`
- Файлы:
	- `src/modules/holo_api/src/main/java/Holo/Project/api/mainmenu/MainMenuService.java`
	- `src/modules/holo_mainmenu/src/main/java/Holo/Project/mainmenu/service/MainMenuServiceImpl.java`
- Изменение: из public API удалён неиспользуемый `createMainMenuScreen()`; nullable создание экрана оставлено приватной деталью `MainMenuServiceImpl`.
- Безопасность: внешних call-sites у метода не было; runtime hooks и текущий сервисный pipeline работают через `openMainMenu()`, поэтому удаление сокращает только мёртвую nullable surface.

---

## P) Findings — модуль `holo_dev_gui`

### 1.7 Resources & Config

| # | Severity | Модуль | Файл:Строка | Описание | Доказательство | Рекомендация | Статус |
|---|----------|--------|-------------|----------|---------------|-------------|--------|
| 33 | HIGH | `holo_dev_gui` | `src/modules/holo_dev_gui/src/main/resources/fabric.mod.json:10` | Битая ссылка на icon | `assets/holo_dev_gui/icon.png` отсутствует в модуле | Удалить ссылку или добавить ресурс | **FIXED** |

### 1.1 Dead Code / Reachability

| # | Severity | Модуль | Файл:Строка | Описание | Доказательство | Рекомендация | Статус |
|---|----------|--------|-------------|----------|---------------|-------------|--------|
| 34 | MEDIUM | `holo_dev_gui` | `src/modules/holo_core/src/main/java/Holo/Project/core/gui/HoloGuiHostScreen.java:14-15` | `DevMenuHostScreen` уже отсутствует в runtime surface, finding стал stale | Повторная проверка дерева модуля показала, что `DevMenuHostScreen` удалён; в коде осталась только поясняющая ссылка на него в комментарии `HoloGuiHostScreen` | Finding закрыт; compatibility-shell уже убран из production-кода | **VERIFIED** |

### 1.2 Silent degradation / 1.6 Code Quality

| # | Severity | Модуль | Файл:Строка | Описание | Доказательство | Рекомендация | Статус |
|---|----------|--------|-------------|----------|---------------|-------------|--------|
| 35 | MEDIUM | `holo_dev_gui` | `src/modules/holo_dev_gui/src/main/java/Holo/Project/devgui/widget/SettingWidgetFactory.java:25-44`, `src/modules/holo_dev_gui/src/main/java/Holo/Project/devgui/widget/FeatureSettingsPanel.java:78-90` | Панель настроек silently теряла unsupported setting types | Factory поддерживала только `BooleanSetting`, `ValueSetting`, `SelectSetting`, остальные типы из API просто исчезали из UI | Хотя бы логировать пропуск; в идеале добавить explicit unsupported markers или полноценные виджеты | **FIXED** |
| 36 | MEDIUM | `holo_dev_gui` | `src/modules/holo_dev_gui/src/main/java/Holo/Project/devgui/widget/ValueSettingWidget.java:139-174`, `src/modules/holo_gui_theme_1/src/main/java/Holo/Project/theme/gui/t1/component/setting/SliderSettingComponent.java:296-302` | Slider Dev GUI не поддерживал `ValueSetting<Long>` и некорректно форматировал long через `intValue()` | В API и Theme 1 long уже поддерживается; Dev GUI до фикса обновлял только `Float/Double/Integer` и при отображении мог обрезать long | Добавить parity с основным GUI и корректное форматирование long | **FIXED** |
| 37 | MEDIUM | `holo_dev_gui` | `src/modules/holo_dev_gui/src/main/java/Holo/Project/devgui/screen/DevMenuScreen.java:167-191` | Misleading naming в `DevMenuScreen` устранён | Метод переименован в `collectFeaturesViaService()`, вызов и javadoc синхронизированы с реальной реализацией через `FeatureManagerService` без reflection | Fix завершён; naming снова соответствует контракту | **VERIFIED** |

---

## Q) Дополнительные исправления (Diffs) — `holo_dev_gui`

### FIX-13: убрать битую icon-ссылку dev-gui
- Файл: `src/modules/holo_dev_gui/src/main/resources/fabric.mod.json`
- Безопасность: поле `icon` опционально; удаление безопасно.

### FIX-14: сделать пропуски unsupported settings видимыми в логах
- Файл: `src/modules/holo_dev_gui/src/main/java/Holo/Project/devgui/widget/FeatureSettingsPanel.java`
- Изменение: при невозможности создать виджет теперь пишется `WARN` с `setting.id`, `setting.type` и `feature.id`.
- Безопасность: UI не ломается; silent degradation заменена на diagnosable degradation.

### FIX-15: добавить поддержку `ValueSetting<Long>` в Dev GUI slider
- Файл: `src/modules/holo_dev_gui/src/main/java/Holo/Project/devgui/widget/ValueSettingWidget.java`
- Изменение: добавлены установка/форматирование `Long` и защитный clamp для ширины slider track.
- Безопасность: расширяет поддерживаемый контракт без изменения внешнего API.

---

## R) Findings — модуль `holo_features_part_1`

### 1.1 Dead Code / Placeholder runtime surface

| # | Severity | Модуль | Файл:Строка | Описание | Доказательство | Рекомендация | Статус |
|---|----------|--------|-------------|----------|---------------|-------------|--------|
| 38 | HIGH | `holo_features_part_1` | `src/modules/holo_features_part_1/src/main/java/Holo/Project/features/part1/Part1FeatureProvider.java:20-25`, `src/modules/holo_features_part_1/src/main/java/Holo/Project/features/part1/ExampleFeature.java:1-139` | Placeholder/demo feature была опубликована в production runtime surface | `Part1FeatureProvider` регистрировал `new ExampleFeature()`, а сам класс помечен как `УДАЛИТЬ после переноса реальных фич из оригинала` | Убрать demo-feature из provider и не публиковать её как рабочую функциональность | **FIXED** |

### 1.2 Silent fallback / platform coupling

| # | Severity | Модуль | Файл:Строка | Описание | Доказательство | Рекомендация | Статус |
|---|----------|--------|-------------|----------|---------------|-------------|--------|
| 39 | MEDIUM | `holo_features_part_1` | `src/modules/holo_features_part_1/src/main/java/Holo/Project/features/part1/ThemeFeature.java:617-666` | Ошибки platform-probe в `isSystemDarkMode()` раньше молча глушились | Windows/macOS/Swing ветки ловили `Exception` и полностью её игнорировали | Хотя бы one-shot debug logging; избегать silent degradation | **FIXED** |
| 40 | MEDIUM | `holo_features_part_1` | `src/modules/holo_api/src/main/java/Holo/Project/api/theme/SystemThemeService.java:12-19`, `src/modules/holo_core/src/main/java/Holo/Project/core/theme/SystemThemeServiceImpl.java:18-97`, `src/modules/holo_core/src/main/java/Holo/Project/core/HoloCoreEntrypoint.java:29`, `src/modules/holo_core/src/main/java/Holo/Project/core/HoloCoreEntrypoint.java:57`, `src/modules/holo_core/src/main/java/Holo/Project/core/HoloCoreEntrypoint.java:123`, `src/modules/holo_features_part_1/src/main/java/Holo/Project/features/part1/ThemeFeature.java:30`, `src/modules/holo_features_part_1/src/main/java/Holo/Project/features/part1/ThemeFeature.java:97`, `src/modules/holo_features_part_1/src/main/java/Holo/Project/features/part1/ThemeFeature.java:141`, `src/modules/holo_features_part_1/src/main/java/Holo/Project/features/part1/ThemeFeature.java:179`, `src/modules/holo_features_part_1/src/main/java/Holo/Project/features/part1/ThemeFeature.java:272`, `src/modules/holo_features_part_1/src/main/java/Holo/Project/features/part1/ThemeFeature.java:633` | Platform probing вынесен из feature-слоя в отдельный API/core service | `ThemeFeature` теперь зависит от `SystemThemeService` через `ServiceRegistry.require(...)`; OS/Swing-specific probing живёт только в `SystemThemeServiceImpl`, который регистрируется ядром до discovery features | Держать platform detection только в core service; feature-модули должны потреблять готовый контракт | **VERIFIED** |

### 1.4 Service semantics / health contracts

| # | Severity | Модуль | Файл:Строка | Описание | Доказательство | Рекомендация | Статус |
|---|----------|--------|-------------|----------|---------------|-------------|--------|
| 41 | MEDIUM | `holo_features_part_1` | `src/modules/holo_features_part_1/src/main/java/Holo/Project/features/part1/StyleSwitcherFeature.java:102-106` | `StyleSwitcherFeature.healthCheck()` раньше маскировал отсутствие `ThemeManagerService` | До фикса метод всегда возвращал `HealthStatus.ok()` даже когда feature не могла применять стили | Возвращать failed/degraded при отсутствии theme manager | **FIXED** |
| 42 | MEDIUM | `holo_features_part_1` | `src/modules/holo_features_part_1/src/main/java/Holo/Project/features/part1/HudFeature.java:105-126`, `src/modules/holo_api/src/main/java/Holo/Project/api/hud/HudElementSettingsProvider.java:13-35` | `HudFeature` больше не silent-fallback'ит неизвестные element ids | Fallback-контракт сохранён, но теперь обе ветки (`isEnabled()` и `getStyle()`) используют единый one-shot warning, а API явно требует diagnosable warning для unknown ids | Сохранять permissive fallback только как явно диагностируемое поведение | **VERIFIED** |

---

## S) Дополнительные исправления (Diffs) — `holo_features_part_1`

### FIX-16: убрать placeholder `ExampleFeature` из runtime surface
- Файл: `src/modules/holo_features_part_1/src/main/java/Holo/Project/features/part1/Part1FeatureProvider.java`
- Изменение: `Part1FeatureProvider` больше не публикует demo-feature.
- Безопасность: убирает тестовую/временную функциональность из production registration без влияния на реальные фичи.

### FIX-17: сделать падения system-theme probe диагностируемыми
- Файл: `src/modules/holo_features_part_1/src/main/java/Holo/Project/features/part1/ThemeFeature.java`
- Изменение: Windows/macOS/Swing probe branches теперь пишут one-shot debug log вместо полного silent ignore.
- Безопасность: функциональный fallback сохранён, но деградация стала наблюдаемой.

### FIX-18: убрать deprecated вызов `Runtime.exec(String)`
- Файл: `src/modules/holo_features_part_1/src/main/java/Holo/Project/features/part1/ThemeFeature.java`
- Изменение: Windows probe переведён на `ProcessBuilder`.
- Безопасность: сохраняет прежнюю семантику и убирает compile-time warning в затронутом коде.

### FIX-19: сделать `StyleSwitcherFeature.healthCheck()` честным
- Файл: `src/modules/holo_features_part_1/src/main/java/Holo/Project/features/part1/StyleSwitcherFeature.java`
- Изменение: при отсутствии `ThemeManagerService` теперь возвращается `HealthStatus.failed(...)`.
- Безопасность: меняет только диагностику, не runtime-поведение feature.

### FIX-20: сделать fallback `HudFeature` диагностируемым для unknown element ids
- Файлы:
	- `src/modules/holo_features_part_1/src/main/java/Holo/Project/features/part1/HudFeature.java`
	- `src/modules/holo_api/src/main/java/Holo/Project/api/hud/HudElementSettingsProvider.java`
- Изменение: permissive default для неизвестных `elementId` сохранён, но `isEnabled()` и `getStyle()` теперь логируют one-shot warning через общий helper; API-документация зафиксировала требование diagnosable warning.
- Безопасность: runtime-семантика fallback не меняется; убирается только silent degradation.

### FIX-28: вынести system theme probing из `ThemeFeature` в platform-service
- Файлы:
	- `src/modules/holo_api/src/main/java/Holo/Project/api/theme/SystemThemeService.java`
	- `src/modules/holo_core/src/main/java/Holo/Project/core/theme/SystemThemeServiceImpl.java`
	- `src/modules/holo_core/src/main/java/Holo/Project/core/HoloCoreEntrypoint.java`
	- `src/modules/holo_features_part_1/src/main/java/Holo/Project/features/part1/ThemeFeature.java`
- Изменение: введён явный API-контракт `SystemThemeService`; `holo_core` теперь владеет Windows/macOS/Swing probing и регистрирует реализацию в `ServiceRegistry`, а `ThemeFeature` остаётся только потребителем сигнала через `require(...)` и асинхронный poll.
- Безопасность: поведение auto-theme сохранено, но архитектурная граница стала явной; feature-модуль больше не тащит desktop/OS-specific API и не скрывает missing-service через неявный fallback.

---

## T) Findings — модуль `holo_features_part_2`

### 1.1 Dead Code / placeholder artifacts

| # | Severity | Модуль | Файл:Строка | Описание | Доказательство | Рекомендация | Статус |
|---|----------|--------|-------------|----------|---------------|-------------|--------|
| 43 | MEDIUM | `holo_features_part_2` | `src/modules/holo_features_part_2/src/main/java/Holo/Project/features/part2/ArmorFeature.java:224-230` | Отдельный `ArmorSettings.java` уже отсутствует, finding стал stale | Повторная проверка дерева модуля показала, что внешний placeholder-файл удалён; в модуле осталась только реальная private inner `ArmorSettings` внутри `ArmorFeature` | Finding закрыт; ложной surface-area по `ArmorSettings` больше нет | **VERIFIED** |

### 1.4 Service semantics / diagnostics

| # | Severity | Модуль | Файл:Строка | Описание | Доказательство | Рекомендация | Статус |
|---|----------|--------|-------------|----------|---------------|-------------|--------|
| 44 | MEDIUM | `holo_features_part_2` | `src/modules/holo_features_part_2/src/main/java/Holo/Project/features/part2/ArmorFeature.java:128-132` | `ArmorFeature.healthCheck()` раньше маскировал отсутствие `HudManagerService` | При неуспешной регистрации элемент не мог рендериться, но health всё равно был `ok()` | Возвращать failed/degraded, если HUD manager недоступен | **FIXED** |
| 45 | MEDIUM | `holo_features_part_2` | `src/modules/holo_features_part_2/src/main/java/Holo/Project/features/part2/PotionsFeature.java:127-131` | `PotionsFeature.healthCheck()` раньше маскировал отсутствие `HudManagerService` | Аналогично `ArmorFeature`, runtime-дефект не отражался в health | Возвращать failed/degraded, если HUD manager недоступен | **FIXED** |

### 1.2 Silent mismatch / config semantics

| # | Severity | Модуль | Файл:Строка | Описание | Доказательство | Рекомендация | Статус |
|---|----------|--------|-------------|----------|---------------|-------------|--------|
| 46 | MEDIUM | `holo_features_part_2` | `src/modules/holo_features_part_2/src/main/java/Holo/Project/features/part2/PotionsFeature.java:17`, `src/modules/holo_features_part_2/src/main/java/Holo/Project/features/part2/PotionsFeature.java:268-295` | `darkenHeader` был задокументирован как conditional-visible, но фактически всегда показывался | Комментарии обещали `visible only when showHeader=true`, при этом настройка не имела visibility predicate | Привести runtime к задокументированному контракту | **FIXED** |

### 1.6 Architecture / feature completeness

| # | Severity | Модуль | Файл:Строка | Описание | Доказательство | Рекомендация | Статус |
|---|----------|--------|-------------|----------|---------------|-------------|--------|
| 47 | MEDIUM | `holo_features_part_2` | `src/modules/holo_api/src/main/java/Holo/Project/api/feature/settings/PotionsHudEntry.java:1-64`, `src/modules/holo_api/src/main/java/Holo/Project/api/feature/settings/PotionsHudState.java:1-14`, `src/modules/holo_features_part_2/src/main/java/Holo/Project/features/part2/PotionsFeature.java:44-374`, `src/modules/holo_hud_theme_1/src/main/java/Holo/Project/themes/hud1/renderers/PotionsHudRenderer.java:46-300` | Parity-gap по enter/exit анимациям зелий закрыт через snapshot-driven render pipeline | `PotionsFeature` теперь ведёт `trackedPotions`, обновляет animation state в `onTick()` и публикует immutable `PotionsHudState.entries()`, а `PotionsHudRenderer` рендерит уже готовый animated snapshot вместо direct-чтения `player.getStatusEffects()` | Использовать тот же snapshot/service bridge для HUD-элементов, где renderer должен повторять feature-owned transition state | **FIXED** |
| 48 | LOW | `holo_features_part_2` | `src/modules/holo_features_part_2/src/main/java/Holo/Project/features/part2/Part2FeatureProvider.java:25-29` | Runtime roadmap-комментарий в provider смешивал текущую surface и future migration backlog | Production provider теперь публикует только актуальные features; roadmap-комментарий удалён из исходника | Держать migration backlog только в docs/task tracker | **VERIFIED** |

---

## U) Дополнительные исправления (Diffs) — `holo_features_part_2`

### FIX-20: сделать health-check HUD элементов честным
- Файлы:
	- `src/modules/holo_features_part_2/src/main/java/Holo/Project/features/part2/ArmorFeature.java`
	- `src/modules/holo_features_part_2/src/main/java/Holo/Project/features/part2/PotionsFeature.java`
- Изменение: `healthCheck()` теперь возвращает `HealthStatus.failed(...)`, если `HudManagerService` недоступен и элемент не был зарегистрирован.
- Безопасность: меняет только диагностику/observability, не runtime-поведение HUD.

### FIX-21: привести `darkenHeader` к задокументированной conditional visibility
- Файл: `src/modules/holo_features_part_2/src/main/java/Holo/Project/features/part2/PotionsFeature.java`
- Изменение: `darkenHeader` теперь использует `visibleWhen(() -> showHeader.isEnabled())`.
- Безопасность: соответствует уже задекларированному UX-контракту и не ломает data model.

### FIX-22: убрать roadmap leakage из production provider и оставить Potions parity-gap как честно задокументированный scope
- Файлы:
	- `src/modules/holo_features_part_2/src/main/java/Holo/Project/features/part2/Part2FeatureProvider.java`
	- `src/modules/holo_features_part_2/src/main/java/Holo/Project/features/part2/PotionsFeature.java`
- Изменение: из `Part2FeatureProvider` удалён future-roadmap комментарий; в `PotionsFeature` TODO формулировка заменена на явное описание текущего scope без ложного обещания скрытой готовности.
- Безопасность: не меняет runtime-поведение; правка касается только production source hygiene и честности документации.

---

## V) Findings — модуль `holo_features_part_3`

### 1.1 Dead Code / empty runtime surface

| # | Severity | Модуль | Файл:Строка | Описание | Доказательство | Рекомендация | Статус |
|---|----------|--------|-------------|----------|---------------|-------------|--------|
| 49 | MEDIUM | `holo_features_part_3` | `settings.gradle.kts:44-57` | Пустой feature-pack `holo_features_part_3` убран из runtime/distribution | `include(":holo_features_part_3")` удалён из multi-project; source-файлы и stale JAR удалены, активная workspace surface больше не содержит этот модуль | Не возвращать модуль в workspace до появления реальной feature surface | **VERIFIED** |

### 1.6 Code hygiene / roadmap leakage

| # | Severity | Модуль | Файл:Строка | Описание | Доказательство | Рекомендация | Статус |
|---|----------|--------|-------------|----------|---------------|-------------|--------|
| 50 | LOW | `holo_features_part_3` | `settings.gradle.kts:44-57` | Runtime backlog/roadmap leakage удалён вместе с пустым provider surface | Placeholder-provider и его roadmap-докблок удалены из source tree вместе с модулем | Не держать backlog-формулировки в production source; для будущего расширения создавать модуль только вместе с рабочей surface | **VERIFIED** |

---

## W) Дополнительные исправления (Diffs) — `holo_features_part_3`

### FIX-23: удалить пустой feature-pack `holo_features_part_3` из workspace/runtime
- Файлы:
	- `settings.gradle.kts`
	- `src/modules/holo_features_part_3/**`
- Изменение: пустой scaffold-модуль полностью исключён из multi-project сборки, source tree и `BuildREADY/mods`.
- Безопасность: модуль не публиковал ни одной реальной feature; удаление убирает только мёртвую runtime surface и stale distribution artifacts.

---

## X) Findings — модуль `holo_gui_theme_2`

### 1.1 Dead Code / unreachable theme surface

| # | Severity | Модуль | Файл:Строка | Описание | Доказательство | Рекомендация | Статус |
|---|----------|--------|-------------|----------|---------------|-------------|--------|
| 51 | MEDIUM | `holo_gui_theme_2` | `settings.gradle.kts:51-57` | Scaffold-only `holo_gui_theme_2` удалён из runtime/distribution | `holo_gui_theme_2` исключён из multi-project; metadata-only theme и provider удалены из source tree, активная GUI surface больше не содержит пустой theme-pack | Возвращать модуль только вместе с реальным renderer/metadata contract | **VERIFIED** |

### 1.6 Placeholder leakage / contract mismatch

| # | Severity | Модуль | Файл:Строка | Описание | Доказательство | Рекомендация | Статус |
|---|----------|--------|-------------|----------|---------------|-------------|--------|
| 52 | MEDIUM | `holo_gui_theme_2` | `settings.gradle.kts:51-57` | Placeholder-provider `holo_gui_theme_2` удалён из production surface | Вместо пустого `GuiThemeProvider` модуль исключён из workspace/runtime целиком | Не держать placeholder-provider в production surface без явной distribution policy | **VERIFIED** |
| 53 | LOW | `holo_gui_theme_2` | `settings.gradle.kts:51-57` | Smell с display-name как runtime-id ушёл вместе с удалением мёртвого theme-pack | Класс `GuiTheme2` больше не существует в source tree и не влияет на theme contracts проекта | Для новых тем сразу разводить machine-id и displayName | **VERIFIED** |

---

## Y) Дополнительные исправления (Diffs) — `holo_gui_theme_2`

### FIX-24: удалить scaffold-only модуль `holo_gui_theme_2`
- Файлы:
	- `settings.gradle.kts`
	- `src/modules/holo_gui_theme_2/**`
- Изменение: пустой GUI theme-pack исключён из multi-project, source tree и distribution.
- Безопасность: модуль не публиковал рабочую GUI тему; удаление снижает только dead/distribution surface.

---

## Z) Findings — модуль `holo_gui_theme_3`

### 1.1 Dead Code / unreachable theme surface

| # | Severity | Модуль | Файл:Строка | Описание | Доказательство | Рекомендация | Статус |
|---|----------|--------|-------------|----------|---------------|-------------|--------|
| 54 | MEDIUM | `holo_gui_theme_3` | `settings.gradle.kts:51-57` | Scaffold-only `holo_gui_theme_3` удалён из runtime/distribution | `holo_gui_theme_3` исключён из multi-project; metadata-only theme и provider удалены из source tree, активная GUI surface больше не содержит пустой theme-pack | Возвращать модуль только вместе с реальным renderer/metadata contract | **VERIFIED** |

### 1.6 Placeholder leakage / contract mismatch

| # | Severity | Модуль | Файл:Строка | Описание | Доказательство | Рекомендация | Статус |
|---|----------|--------|-------------|----------|---------------|-------------|--------|
| 55 | MEDIUM | `holo_gui_theme_3` | `settings.gradle.kts:51-57` | Placeholder-provider `holo_gui_theme_3` удалён из production surface | Вместо пустого `GuiThemeProvider` модуль исключён из workspace/runtime целиком | Не держать placeholder-provider в production surface без явной distribution policy | **VERIFIED** |
| 56 | LOW | `holo_gui_theme_3` | `settings.gradle.kts:51-57` | Smell с display-name как runtime-id ушёл вместе с удалением мёртвого theme-pack | Класс `GuiTheme3` больше не существует в source tree и не влияет на theme contracts проекта | Для новых тем сразу разделять machine-id и displayName | **VERIFIED** |

---

## AA) Дополнительные исправления (Diffs) — `holo_gui_theme_3`

### FIX-25: удалить scaffold-only модуль `holo_gui_theme_3`
- Файлы:
	- `settings.gradle.kts`
	- `src/modules/holo_gui_theme_3/**`
- Изменение: пустой GUI theme-pack исключён из multi-project, source tree и distribution.
- Безопасность: модуль не публиковал рабочую GUI тему; удаление убирает только dead/distribution surface.

---

## AB) Findings — модуль `holo_hud_theme_1`

### 1.2 Contract drift / feature parity gap

| # | Severity | Модуль | Файл:Строка | Описание | Доказательство | Рекомендация | Статус |
|---|----------|--------|-------------|----------|---------------|-------------|--------|
| 57 | MEDIUM | `holo_hud_theme_1` | `src/modules/holo_api/src/main/java/Holo/Project/api/feature/settings/PotionsHudSettings.java`, `src/modules/holo_features_part_2/src/main/java/Holo/Project/features/part2/PotionsFeature.java`, `src/modules/holo_hud_theme_1/src/main/java/Holo/Project/themes/hud1/renderers/PotionsHudRenderer.java` | `PotionsHudRenderer` раньше жил на жёстких дефолтах и не читал живые настройки `PotionsFeature` | Введён отдельный API-контракт `PotionsHudSettings`; feature регистрирует сервис, renderer читает `showHeader`, `darkenHeader`, `romanNumerals`, `coloredEffects` через `HoloCoreAccessor`/`ServiceRegistry` | Использовать тот же API-first pattern для остальных cross-module renderer bridges | **FIXED** |

### 1.6 Documentation drift / metadata semantics

| # | Severity | Модуль | Файл:Строка | Описание | Доказательство | Рекомендация | Статус |
|---|----------|--------|-------------|----------|---------------|-------------|--------|
| 58 | LOW | `holo_hud_theme_1` | `src/modules/holo_hud_theme_1/src/main/java/Holo/Project/themes/hud1/HudTheme1Provider.java:4-6` | Провайдер был описан как пустая заглушка, хотя реально публикует `HudTheme1` | Докблок расходился с `provideThemes()` и вводил в заблуждение относительно production surface | Исправить комментарий и зафиксировать фактический контракт провайдера | **FIXED** |
| 59 | LOW | `holo_hud_theme_1` | `src/modules/holo_hud_theme_1/src/main/java/Holo/Project/themes/hud1/HudTheme1.java:14-24` | Javadoc темы содержал устаревший состав renderers и backlog-leak в production-коде | В списке текущих renderers отсутствовал уже реализованный `potions`, а секция «будущие сессии» протекала в runtime source | Очистить документацию, оставить только актуальное покрытие и честный fallback contract | **FIXED** |
| 60 | LOW | `holo_hud_theme_1` | `src/modules/holo_hud_theme_1/src/main/java/Holo/Project/themes/hud1/HudTheme1.java:65-75` | Finding стал stale: `HudTheme1` уже использует machine-id отдельно от displayName | Повторная проверка показала, что `id()` возвращает `holo_hud_theme_1`, а `displayName()` — `"Theme 1"`; contract smell для HUD Theme 1 уже устранён в коде | Finding закрыт; runtime-id/displayName для HUD Theme 1 уже разведены | **VERIFIED** |

---

## AC) Дополнительные исправления (Diffs) — `holo_hud_theme_1`

- Обновлена документация в `HudTheme1Provider`: placeholder-описание заменено на честное описание публикуемого runtime contract.
- Очищена и синхронизирована Javadoc в `HudTheme1`: удалён backlog leakage, добавлен актуальный список renderer'ов и зафиксирован fallback-path через `HudManager`.
- Добавлен API-first bridge `PotionsHudSettings`: `PotionsFeature` регистрирует живые настройки как сервис, а `PotionsHudRenderer` больше не живёт на жёстких дефолтах и поддерживает `showHeader`/`darkenHeader`/`romanNumerals`/`coloredEffects`.

---

## AD) Findings — модуль `holo_hud_theme_2`

### 1.4 Runtime semantics / broken published surface

| # | Severity | Модуль | Файл:Строка | Описание | Доказательство | Рекомендация | Статус |
|---|----------|--------|-------------|----------|---------------|-------------|--------|
| 61 | HIGH | `holo_hud_theme_2` | `src/modules/holo_hud_theme_2/src/main/java/Holo/Project/themes/hud2/HudTheme2Provider.java:19-21`, `src/modules/holo_hud_theme_2/src/main/java/Holo/Project/themes/hud2/HudTheme2.java:12-29`, `src/modules/holo_core/src/main/java/Holo/Project/core/hud/HudManager.java:402-419` | Metadata-only `HudTheme2` публиковалась как рабочая HUD theme, хотя не имеет ни одного renderer и приводила к неотрисовке элементов | `HudTheme2` не переопределяет `getRenderer()`, а `HudManager` при `renderer == null` только логирует `will not render` и не вызывает vanilla fallback; значит выбор Theme 2 ломал HUD surface | Не публиковать metadata-only HUD theme до появления реальных renderer'ов; скрыть её из discovery | **FIXED** |

### 1.6 Placeholder leakage / distribution semantics

| # | Severity | Модуль | Файл:Строка | Описание | Доказательство | Рекомендация | Статус |
|---|----------|--------|-------------|----------|---------------|-------------|--------|
| 62 | MEDIUM | `holo_hud_theme_2` | `settings.gradle.kts:55-57` | Scaffold-only `holo_hud_theme_2` удалён из runtime/distribution | После safe-fix модуль больше не оставлен metadata-only хвостом: он исключён из multi-project, source tree и distribution | Возвращать HUD theme-pack только вместе с рабочим renderer surface | **VERIFIED** |
| 63 | LOW | `holo_hud_theme_2` | `settings.gradle.kts:55-57` | Smell с display-name как runtime-id ушёл вместе с удалением мёртвого HUD theme-pack | Класс `HudTheme2` больше не существует в source tree и не влияет на theme contracts проекта | Для новых тем сразу разделять machine-id и displayName | **VERIFIED** |

---

## AE) Дополнительные исправления (Diffs) — `holo_hud_theme_2`

### FIX-26: удалить scaffold-only модуль `holo_hud_theme_2`
- Файлы:
	- `settings.gradle.kts`
	- `src/modules/holo_hud_theme_2/**`
- Изменение: после закрытия HIGH-проблемы модуль не оставлен в metadata-only состоянии и полностью исключён из workspace/runtime/distribution.
- Безопасность: production HUD surface не теряет рабочую тему; удаляется только неиспользуемый scaffold.

---

## AF) Findings — модуль `holo_hud_theme_3`

### 1.4 Runtime semantics / broken published surface

| # | Severity | Модуль | Файл:Строка | Описание | Доказательство | Рекомендация | Статус |
|---|----------|--------|-------------|----------|---------------|-------------|--------|
| 64 | HIGH | `holo_hud_theme_3` | `src/modules/holo_hud_theme_3/src/main/java/Holo/Project/themes/hud3/HudTheme3Provider.java:19-21`, `src/modules/holo_hud_theme_3/src/main/java/Holo/Project/themes/hud3/HudTheme3.java:12-29`, `src/modules/holo_core/src/main/java/Holo/Project/core/hud/HudManager.java:402-419` | Metadata-only `HudTheme3` публиковалась как рабочая HUD theme, хотя не имела ни одного renderer и скрывала HUD-элементы при выборе | `HudTheme3` не переопределяет `getRenderer()`, а `HudManager` при `renderer == null` логирует `will not render` и не делает vanilla fallback; значит выбор Theme 3 ломал HUD surface | Не публиковать metadata-only HUD theme до появления реальных renderer'ов; скрыть её из discovery | **FIXED** |

### 1.6 Placeholder leakage / distribution semantics

| # | Severity | Модуль | Файл:Строка | Описание | Доказательство | Рекомендация | Статус |
|---|----------|--------|-------------|----------|---------------|-------------|--------|
| 65 | MEDIUM | `holo_hud_theme_3` | `settings.gradle.kts:55-57` | Scaffold-only `holo_hud_theme_3` удалён из runtime/distribution | После safe-fix модуль больше не оставлен metadata-only хвостом: он исключён из multi-project, source tree и distribution | Возвращать HUD theme-pack только вместе с рабочим renderer surface | **VERIFIED** |
| 66 | LOW | `holo_hud_theme_3` | `settings.gradle.kts:55-57` | Smell с display-name как runtime-id ушёл вместе с удалением мёртвого HUD theme-pack | Класс `HudTheme3` больше не существует в source tree и не влияет на theme contracts проекта | Для новых тем сразу разделять machine-id и displayName | **VERIFIED** |

---

## AG) Дополнительные исправления (Diffs) — `holo_hud_theme_3`

### FIX-27: удалить scaffold-only модуль `holo_hud_theme_3`
- Файлы:
	- `settings.gradle.kts`
	- `src/modules/holo_hud_theme_3/**`
- Изменение: после закрытия HIGH-проблемы модуль не оставлен в metadata-only состоянии и полностью исключён из workspace/runtime/distribution.
- Безопасность: production HUD surface не теряет рабочую тему; удаляется только неиспользуемый scaffold.

---

## AH) Update — 2026-03-09: config/runtime sterility refresh

### Findings

| # | Severity | Модуль | Файл:Строка | Описание | Доказательство | Рекомендация | Статус |
|---|----------|--------|-------------|----------|---------------|-------------|--------|
| 67 | CRITICAL | `holo_gui_theme_1` | `src/modules/holo_gui_theme_1/src/main/java/Holo/Project/theme/gui/t1/component/ModuleCardComponent.java:347`, `src/modules/holo_gui_theme_1/src/main/java/Holo/Project/theme/gui/t1/component/ModuleCardComponent.java:835-859` | GUI theme 1 меняла `enabled` напрямую через `BooleanSetting`, обходя `FeatureManagerService` | чекбокс использовал `bs2.toggle()`, а clipboard paste делал `bs.setValue(targetEnabled)`; при этом lifecycle и runtime-cache поддерживаются только через `FeatureManager.enable/disable/toggle` | перевести все GUI-переходы enabled-state на `FeatureManagerService` и сделать видимый degraded-marker при отсутствии сервиса | **FIXED** |
| 68 | HIGH | `holo_core` | `src/modules/holo_core/src/main/java/Holo/Project/core/HoloCoreEntrypoint.java:134`, `src/modules/holo_core/src/main/java/Holo/Project/core/config/ClientConfigServiceImpl.java:52-351`, `src/modules/holo_gui_theme_1/src/main/java/Holo/Project/theme/gui/t1/component/ConfigManagerComponent.java:24-25`, `src/modules/holo_api/src/main/java/Holo/Project/api/config/ClientConfigService.java:1-83` | Конфиг-система и документация расходились: runtime уже работал как полноценный persistence-service, а GUI/API ещё описывали его как fallback/stub | после внедрения JSON persistence `saveConfig/loadConfig` реально сериализуют settings/bind/enabled-state, но `ConfigManagerComponent` и `ClientConfigService` всё ещё содержали старые TODO/FALLBACK формулировки и дублировали `activeConfig` вручную | синхронизировать код и docs, убрать ложные TODO, удалить зомби-контракт `setActiveConfig()` и оставить владение active-config внутри сервиса | **FIXED** |
| 69 | MEDIUM | `holo_core` | `src/modules/holo_core/src/main/java/Holo/Project/core/config/ClientConfigServiceImpl.java:222-227` | `autoSave()` обновлял timestamp даже когда активного конфига не было и реального сохранения не происходило | до фикса `lastAutoSaveTime = System.currentTimeMillis()` стоял до проверки `activeConfigName == null || isBlank()` | обновлять timestamp только после реальной попытки авто-сохранения активного конфига | **FIXED** |

### Дополнительные исправления

- `ClientConfigServiceImpl` переведён на файловую persistence-реализацию полного состояния фич в `holo/configs/*.json` с применением enabled-state через `FeatureManagerService`.
- `DefaultGuiThemeRenderer` теперь прокидывает `FeatureManagerService` в список модулей и показывает видимый marker `MISSING: FeatureManagerService`, если безопасное переключение недоступно.
- `ClientConfigService.setActiveConfig()` удалён как зомби-API: после очистки usages активный конфиг определяется только успешными `saveConfig/loadConfig/deleteConfig/renameConfig`.
- `ThemeFeature` больше не содержит Swing/OS-specific probing: введён `SystemThemeService` в `holo_api`, `holo_core` регистрирует `SystemThemeServiceImpl`, а feature читает системную тему только через сервисный контракт.

### Верификация

```text
gradlew.bat build -> BUILD SUCCESSFUL
```

---

## AI) Update — 2026-03-09: rendering/metadata sterility refresh

### Findings

| # | Severity | Модуль | Файл:Строка | Описание | Доказательство | Рекомендация | Статус |
|---|----------|--------|-------------|----------|---------------|-------------|--------|
| 70 | HIGH | `workspace` | `src/modules/holo_core/build.gradle.kts:12-13`, `src/modules/holo_core/src/main/resources/fabric.mod.json:13-18`, `src/modules/holo_dev_gui/build.gradle.kts:12-13`, `src/modules/holo_dev_gui/src/main/resources/fabric.mod.json:14-18`, `src/modules/holo_features_part_1/build.gradle.kts:12-13`, `src/modules/holo_features_part_1/src/main/resources/fabric.mod.json:13-17`, `src/modules/holo_features_part_2/build.gradle.kts:11-12`, `src/modules/holo_features_part_2/src/main/resources/fabric.mod.json:13-17`, `src/modules/holo_gui_theme_1/build.gradle.kts:12-13`, `src/modules/holo_gui_theme_1/src/main/resources/fabric.mod.json:13-17`, `src/modules/holo_hooks/build.gradle.kts:11-12`, `src/modules/holo_hooks/src/main/resources/fabric.mod.json:14-20`, `src/modules/holo_hud_theme_1/build.gradle.kts:11-12`, `src/modules/holo_hud_theme_1/src/main/resources/fabric.mod.json:13-17`, `src/modules/holo_mainmenu/build.gradle.kts:11-12`, `src/modules/holo_mainmenu/src/main/resources/fabric.mod.json:14-20` | Active модули компилировались против `holo_rendering`, но не объявляли его в `fabric.mod.json` | Gradle-матрица показывает `implementation(project(":holo_rendering"))` у всех production consumer-модулей, тогда как metadata `depends` до фикса содержал только `holo_api`/`holo_core`; это оставляло loader/runtime contract semantically incomplete | Держать Fabric metadata синхронизированным с фактическим classpath/runtime dependency graph | **FIXED** |
| 71 | HIGH | `holo_rendering` | `src/modules/holo_rendering/src/main/java/Holo/Project/api/system/font/Fonts.java:37-84`, `src/modules/holo_rendering/src/main/java/Holo/Project/api/system/font/FontRenderer.java:87-90`, `src/modules/holo_rendering/src/main/java/Holo/Project/api/system/font/glyph/GlyphMap.java:77-175`, `src/modules/holo_rendering/src/main/resources/assets/holo_rendering/fonts/*` | Модуль держал мёртвые font-atlas ресурсы и legacy binary-дубликаты | `GlyphMap` генерирует atlas runtime-ом, grep по workspace дал 0 usages для `sf-pro-*.json/png`, `icons.*`, `semi.ttf`, `icomoon.ttf`, а `Fonts.openFontStream()` всегда предпочитает `.otf`, делая парные `.ttf` unreachable при наличии OTF-файлов | Удалить atlas PNG/JSON и бинарные дубликаты, оставить только реально достижимые font sources | **FIXED** |
| 72 | LOW | `holo_rendering` | `src/modules/holo_rendering/build.gradle.kts:9-12`, `src/modules/holo_rendering/src/main/resources/fabric.mod.json:6`, `src/modules/holo_rendering/src/main/java/Holo/Project/api/util/ShapeRenderer.java:27-29`, `src/modules/holo_rendering/src/main/java/Holo/Project/api/util/ShapeRenderer.java:55-59`, `src/modules/holo_rendering/src/main/java/Holo/Project/api/util/ScissorStack.java:4-6` | Metadata и Javadoc `holo_rendering` отставали от реального split-контракта | Build-комментарий утверждал отсутствие зависимости от `holo_api`, `fabric.mod.json` упоминал несуществующий `HoloLogger`, `ScissorStack` ссылался на `holo_api`, а `ShapeRenderer` держал broken `@see` на отсутствующий документ | Синхронизировать docs/metadata с реальным shader/resource contract и не держать broken references | **FIXED** |

### Дополнительные исправления

### FIX-28: закрыть potion animation parity-gap через snapshot bridge
- Файлы:
	- `src/modules/holo_api/src/main/java/Holo/Project/api/feature/settings/PotionsHudEntry.java`
	- `src/modules/holo_api/src/main/java/Holo/Project/api/feature/settings/PotionsHudState.java`
	- `src/modules/holo_features_part_2/src/main/java/Holo/Project/features/part2/PotionsFeature.java`
	- `src/modules/holo_hud_theme_1/src/main/java/Holo/Project/themes/hud1/renderers/PotionsHudRenderer.java`
- Изменение: `PotionsFeature` теперь владеет enter/exit animation state зелий, публикует immutable snapshot через `PotionsHudState`, а HUD renderer читает уже готовые animated entries.
- Безопасность: renderer перестал дублировать live-state логику feature-модуля; контракт стал более строгим, сборка и packaging повторно проверены.

### FIX-29: синхронизировать `fabric.mod.json` с runtime-зависимостью на `holo_rendering`
- Файлы:
	- `src/modules/holo_core/src/main/resources/fabric.mod.json`
	- `src/modules/holo_dev_gui/src/main/resources/fabric.mod.json`
	- `src/modules/holo_features_part_1/src/main/resources/fabric.mod.json`
	- `src/modules/holo_features_part_2/src/main/resources/fabric.mod.json`
	- `src/modules/holo_gui_theme_1/src/main/resources/fabric.mod.json`
	- `src/modules/holo_hooks/src/main/resources/fabric.mod.json`
	- `src/modules/holo_hud_theme_1/src/main/resources/fabric.mod.json`
	- `src/modules/holo_mainmenu/src/main/resources/fabric.mod.json`
- Изменение: всем production consumer-модулям добавлен `depends: { "holo_rendering": "*" }`, чтобы metadata соответствовал уже существующему Gradle/runtime classpath.
- Безопасность: меняется только loader contract; поведение при полном наборе JAR не меняется, зато исчезает скрытый риск запуска с неполным dependency set.

### FIX-30: удалить мёртвые font-assets и синхронизировать contract `holo_rendering`
- Файлы:
	- `src/modules/holo_rendering/src/main/resources/assets/holo_rendering/fonts/*`
	- `src/modules/holo_rendering/build.gradle.kts`
	- `src/modules/holo_rendering/src/main/resources/fabric.mod.json`
	- `src/modules/holo_rendering/src/main/java/Holo/Project/api/util/ShapeRenderer.java`
	- `src/modules/holo_rendering/src/main/java/Holo/Project/api/util/ScissorStack.java`
- Изменение: из production surface убраны atlas PNG/JSON, legacy `ttf`-дубликаты и orphan font binaries; оставшиеся comments/Javadoc приведены к фактическому shader/resource ownership.
- Безопасность: runtime продолжает загружать те же OTF-шрифты и те же `minecraft:core/round_rect` shader-assets; build после cleanup проходит успешно.

### Верификация

```text
gradlew.bat build -> BUILD SUCCESSFUL
BuildREADY/mods -> 10 JARs (включая holo_rendering-4.0.0.jar)
```
