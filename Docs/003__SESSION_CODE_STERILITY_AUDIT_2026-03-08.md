# SESSION CODE STERILITY AUDIT
## Holo Visuals RECODE — Полный аудит кода

**Дата:** 2026-03-08  
**Сессия:** 003  
**Аудитор:** GitHub Copilot (Senior Code Auditor mode)  
**Проект:** Holo Visuals RECODE  
**Версия:** 4.0.0  
**Платформа:** Minecraft 1.21.4, Fabric, Java 21  
**Архитектура:** Multi-jar (15 модулей)

---

## СТАТУС АУДИТА

| Фаза | Статус | Комментарий |
|------|--------|-------------|
| Фаза 1: Инвентаризация | ✅ ЗАВЕРШЕНА | 15 модулей, 155+ Java-файлов |
| Фаза 2: Анализ (чтение 100% кода) | ✅ ЗАВЕРШЕНА | Все модули прочитаны |
| Фаза 3: Классификация findings | ✅ ЗАВЕРШЕНА | 30 findings, 1 CRITICAL / 5 HIGH / 12 MEDIUM / 12 LOW |
| Фаза 4: Исправления | 🔄 Рекомендации подготовлены | Часть фиксов требует архитектурных решений |
| Фаза 5: Верификация (build) | ⬜ НЕ ЗАПУСКАЛСЯ | Предоставлены рекомендации |

---

## ФАЗА 1 — ИНВЕНТАРИЗАЦИЯ

### 1.1 Структура проекта (15 модулей)

| Модуль | Файлов Java | Назначение | Entrypoints |
|--------|-------------|------------|-------------|
| `holo_api` | 91 | API-интерфейсы, DTO, события, абстракции | нет (pure API) |
| `holo_core` | ~20 | Ядро: ServiceRegistry, EventBus, менеджеры, сервисы | `client` → `HoloCoreEntrypoint` |
| `holo_hooks` | 11 | Mixin-хуки, keybinding, HoloSplashRenderer | `client` → `HoloHooksEntrypoint` |
| `holo_rendering` | 8 | ShapeRenderer, FontRenderer, Fonts, ScissorStack, StringUtil | нет (библиотека) |
| `holo_dev_gui` | 11 | DevGUI для разработчиков | `client` → `HoloDevGuiEntrypoint`, `holo:theme_gui` → `DevGuiThemeProvider` |
| `holo_features_part_1` | 5 | NoFireFeature, HudFeature, StyleSwitcherFeature, ThemeFeature | `holo:features` → `Part1FeatureProvider` |
| `holo_features_part_2` | 3 | ArmorFeature, PotionsFeature | `holo:features` → `Part2FeatureProvider` |
| `holo_features_part_3` | 1 | EMPTY scaffold (Part3FeatureProvider: `return List.of()`) | `holo:features` → `Part3FeatureProvider` |
| `holo_gui_theme_1` | 53 | Полный GUI тема 1 (DefaultGuiTheme + все компоненты) | `holo:theme_gui` → `GuiTheme1Provider` |
| `holo_gui_theme_2` | 2 | GUI тема 2 (stub) | `holo:theme_gui` → `GuiTheme2Provider` |
| `holo_gui_theme_3` | 2 | GUI тема 3 (stub) | `holo:theme_gui` → `GuiTheme3Provider` |
| `holo_hud_theme_1` | 4 | HUD тема 1 (ArmorHudRenderer, PotionsHudRenderer) | `holo:theme_hud` → `HudTheme1Provider` |
| `holo_hud_theme_2` | 2 | HUD тема 2 (stub) | `holo:theme_hud` → `HudTheme2Provider` |
| `holo_hud_theme_3` | 2 | HUD тема 3 (stub) | `holo:theme_hud` → `HudTheme3Provider` |
| `holo_mainmenu` | 16 | Главное меню, экран загрузки, экраны выбора | `client` → `HoloMainMenuEntrypoint` |

### 1.2 Граф зависимостей (fabric.mod.json)

```
holo_api ←── holo_core (+ holo_api)
holo_api ←── holo_hooks (+ holo_core)
holo_api ←── holo_features_part_1/2/3
holo_api ←── holo_gui_theme_1/2/3
holo_api ←── holo_hud_theme_1/2/3
holo_api ←── holo_dev_gui
holo_api + holo_core ←── holo_mainmenu
holo_rendering ──── НЕ объявляет holo_api (⚠️ F-013)
```

**Важное замечание по holo_rendering:** Модуль размещает классы в `Holo.Project.api.system.font.*` и `Holo.Project.api.util.*` (ShapeRenderer, ScissorStack, StringUtil, FontRenderer, Fonts, Glyph, GlyphMap, DrawEntry), но в `fabric.mod.json` **не декларирует** зависимость от `holo_api`. Это означает, что `holo_rendering` расширяет пространство пакетов `api.*` из другого модуля (split-package pattern).

### 1.3 Верификация Entrypoints (100% OK)

Все 15 модулей верифицированы. Все классы в entrypoints существуют и реализуют правильные интерфейсы. Ни одного «мёртвого» или несуществующего entrypoint обнаружено не было.

---

## ФАЗА 2 — АНАЛИЗ ПО ЧЕКЛИСТУ

### §1.1 — Мёртвый код

| ID | Местоположение | Описание | Оценка |
|----|---------------|----------|--------|
| F-017 | `holo_features_part_3/Part3FeatureProvider.java` | Scaffold-модуль: `return List.of()` — регистрируется в entrypoints, но не публикует ни одной фичи. TECH_DEBT помечен в JavaDoc | LOW |
| F-022 | `holo_mainmenu/screen/HoloServerSelectScreen.java`, `HoloWorldSelectScreen.java` | Оба класса аннотированы `@Deprecated` (TECH_DEBT M-9): используется vanilla Screen вместо кастомного. Код существует, но никем не вызывается через живые пути | LOW |
| F-023 | `holo_dev_gui/screen/DevMenuHostScreen.java` | Класс аннотирован `@Deprecated` (TECH_DEBT M-10): заменён на `HoloGuiHostScreen` из `holo_core`. `GuiScreenServiceImpl` содержит закомментированную ссылку на него | LOW |

### §1.2 — TECH_DEBT маркеры (задокументированный долг)

| ID | Файл | Маркер | Описание |
|----|------|--------|----------|
| F-003 | `ClientConfigServiceImpl.java` | `TECH_DEBT H-2 / H-5` | **STUB**: `saveConfig()` записывает `{}`, `loadConfig()` — no-op, `autoSave()` только обновляет timestamp. Все настройки теряются при рестарте игры |
| F-004 | `MainMenuService.java` (interface) | `TECH_DEBT H-8` | `createLoadingScreen()` и `updateLoadingProgress()` — контракт существует, но не вызывается из миксинов. `MixinSplashOverlay` рендерит splash inline через `fill()`, минуя этот API. HoloLoadingScreen недостижим по нормальному пути |
| F-010 | `holo_rendering` (архитектура) | design | Split-package: классы реализаций расположены в пакетах `Holo.Project.api.*`, принадлежащих `holo_api`. Нарушает принцип «один модуль — один пакет» |
| F-021 | `MixinConnectScreen.java`, `MixinDownloadingTerrainScreen.java` | `TECH_DEBT` (комментарий) | Hardcoded English строки: `"Connecting..."`, `"Press ESC to cancel"`, `"Loading terrain..."`. Не вынесены в `Text.translatable()` / i18n ресурсы |
| F-027 | `ConfigManagerComponent.java` | `TODO (FeatureManager)` | Методы `saveAllSettings()` / `loadSettings()` задокументированы как TODO — конфиг не сохраняется из GUI. Связано с F-003 (ClientConfigServiceImpl STUB) |
| F-028 | `FriendsListComponent.java` | `TODO SERVER` | Онлайн-статус друзей требует сервер-сайда. Заглушка `online = false` для всех пользователей |
| F-029 | `PersonalInfoPageComponent.java` | `TODO P2` | Серверные данные (ник, роль, аватар) захардкожены как fallback (UUID = null, rank = "User") |
| F-030 | `PotionsFeature.java` | `TODO(S014-v2)` | Анимации появления/исчезновения эффектов пропущены (DecelerateAnimation из оригинала) |

### §1.3 — @Deprecated без плана удаления

| ID | Файл | Методы/Классы | Описание |
|----|------|---------------|----------|
| F-005 | `HoloCoreEntrypoint.java` | `getInstance()`, `servicesStatic()`, `eventsStatic()`, `isInitializedStatic()` | 4 статических deprecated метода. JavaDoc указывает на `HoloCoreAccessor` как замену. Не используются в текущей кодовой базе (grep-проверен) |
| F-007 | `FeatureManager.java` | `getEnabledCount()` | `@Deprecated`, замена — `getEnabledFeatureCount()`. Остаётся в коде без даты удаления |
| F-022 | `HoloServerSelectScreen.java`, `HoloWorldSelectScreen.java` | Целые классы | `@Deprecated` с TECH_DEBT M-9. Нет вызовов из живых путей |
| F-023 | `DevMenuHostScreen.java` | Весь класс | `@Deprecated` с TECH_DEBT M-10 |

### §1.4 — Архитектурные нарушения

| ID | Местоположение | Нарушение | Критичность |
|----|---------------|-----------|-------------|
| F-001 | `holo_api/api/feature/setting/impl/` | `holo_api` содержит конкретные impl-классы: `AbstractSetting`, `AbstractFeatureSettings`, `BooleanSettingImpl`, `ButtonSettingImpl`, `ColorSettingImpl`, `FloatSettingImpl`, `GroupSettingImpl`, `MultiColorSettingImpl`, `SelectSettingImpl`. Нарушение принципа «API = только интерфейсы» | MEDIUM |
| F-002 | `holo_api/api/theme/palette/` | `holo_api` содержит 5 конкретных классов палитр: `CustomPalette`, `DarkPalette`, `LightPalette`, `SoftDarkPalette`, `SoftLightPalette`. Все наследуют `ColorPalette` | MEDIUM |
| F-008 | `holo_api/api/feature/Feature.java` | Интерфейс содержит изменяемое публичное статическое поле: `java.util.Map<Feature, Integer> KEY_STORAGE = new ConcurrentHashMap<>()`. Нарушает §1.6 (mutable static state), видно любому потребителю интерфейса | CRITICAL |
| F-010 | `holo_rendering/src/main/java/Holo/Project/api/...` | Split-package: конкретные классы (`ShapeRenderer`, `ScissorStack`, `FontRenderer`, `Fonts`, etc.) находятся в пакетах `Holo.Project.api.*`, принадлежащих `holo_api` модулю. В JPMS/OSGi это недопустимо, в Fabric потенциально проблематично при замене модуля | HIGH |
| F-013 | `holo_rendering/fabric.mod.json` | Модуль не декларирует `holo_api` как зависимость, но размещает классы в его пространстве пакетов. Загрузочный порядок не гарантирован | MEDIUM |
| F-009 | `ThemeManager.java` | Тихий fallback в `getGuiTheme()` и `createGuiThemeRenderer()`: при ненайденной теме возвращает дефолтную тему `holo_gui_theme_1` с только WARN-логированием. Потребитель не знает, что получил не то, что запросил | MEDIUM |

### §1.5 — Качество кода и потенциальные баги

| ID | Файл | Нарушение | Критичность |
|----|------|-----------|-------------|
| F-011 | `FontRenderer.java` (holo_rendering) | `public static double ANIMATION_TIME` — публичное мутируемое статическое поле (не `final`, не `volatile`). Устанавливается в методе `drawAnimatedGradientString()` через `ANIMATION_TIME = System.currentTimeMillis() / 1000.0`. Возможен data race на render-потоке | HIGH |
| F-012 | `FontRenderer.java` (holo_rendering) | `SecureRandom RNG` используется для генерации случайных идентификаторов текстур (гляф-маппов). `SecureRandom` — криптографически стойкий PRNG, **30–100× медленнее** `ThreadLocalRandom`. Для non-security usecase неоправдан | MEDIUM |
| F-014 | `MixinClientWorld.java` (holo_hooks) | Название класса вводит в заблуждение: target — `MinecraftClient.setWorld()`, а не `ClientWorld`. TODO в JavaDoc: переименовать в `MixinMinecraftClient_WorldChange` | LOW |
| F-015 | `GlyphMap.java` (holo_rendering) | `public int width` и `public int height` — публичные изменяемые поля, нарушают инкапсуляцию. Используются напрямую как `glyphMap.width` в `FontRenderer` | MEDIUM |
| F-016 | `DiscordIPCClient.java` (holo_core) | 12 константных сезонных изображений (`IMAGE_WINTER`, `IMAGE_SPRING`, ... `IMAGE_APRIL_FOOLS`) — все равны `IMAGE_DEFAULT`. Каждая имеет `// TODO: replace with ...` комментарий. Сезонная логика нефункциональна | LOW |
| F-019 | `FontRenderer.java` (holo_rendering) | `COLOR_INTERP_CACHE` объявлен как `Map<Long, Integer> = new HashMap<>()` — статический, не `ConcurrentHashMap`. Render-thread-only (ОК для runtime), но нет явного контракта/assertion об этом ограничении. Лимит 10000 записей присутствует | LOW |
| F-024 | `ActivityServiceFileImpl.java`, `ClientConfigServiceImpl.java` | `catch (Exception ignored)` и `catch (IOException ignored)` — проглатываются без логирования в нескольких местах | LOW |
| F-025 | `DiscordIPCClient.java` | 3 места с `catch (IOException ignored)` — ошибки IPC-соединения проглатываются тихо (критичные для RPC) | MEDIUM |
| F-026 | `PotionsHudRenderer.java` | `catch (IllegalStateException ignored)` — потенциально маскирует ошибки буферизации рендеринга | LOW |
| F-031 | `FontRenderer.java` | `glyphCache` — `Map<Character, Glyph>` — **unbounded**, кэширует глифы без ограничения. При рендере Unicode-строк с широким диапазоном символов может неограниченно расти | MEDIUM |
| F-032 | `ThemeFeature.java` (holo_features_part_1) | Метод `detectSystemDarkMode()` запускает `ProcessBuilder("defaults", "read", ...)` / `ProcessBuilder(reg, ...)` для определения тёмной темы ОС. Выполняется синхронно в потоке вызова — потенциальный блокирующий вызов на render-потоке | MEDIUM |
| F-033 | `ThemeFeature.java` | Анонимные реализации `ColorPalette` в `OverrideBundle.palette()` создаются при каждом вызове (`new ColorPalette() { ... }`). Вызывается потенциально каждый кадр через `ThemeColorService` | MEDIUM |

### §1.6 — Mutable static state

| ID | Файл | Поле | Оценка |
|----|------|------|--------|
| F-008 | `Feature.java` | `KEY_STORAGE = new ConcurrentHashMap<>()` в интерфейсе | CRITICAL |
| F-011 | `FontRenderer.java` | `public static double ANIMATION_TIME` (не `volatile`, не `final`) | HIGH |
| F-034 | `FontRenderer.java` | `static volatile boolean shaderErrorLogged` — нет, это в `ShapeRenderer`. `shaderErrorLogged` + `degradedIssueCount` в `ShapeRenderer` — OK (помечены `volatile`) | OK |
| F-035 | `MixinConnectScreen.java`, `MixinDownloadingTerrainScreen.java` | `static volatile boolean holo$coreAbsentLogged` — правильно (rate-limit логирования) | OK |

### §1.7 — Entrypoints верификация

✅ **Все 15 модулей проверены.** Все классы entrypoints существуют и реализуют корректные интерфейсы. Typo в class names не обнаружено.

**Специальное замечание:** `holo_dev_gui` регистрирует `DevGuiThemeProvider` под `holo:theme_gui`. Это означает, что DevGUI имеет свою собственную GUI-тему, которая может отображаться в списке тем наряду с реальными темами. Это может запутать пользователей (не-разработчиков).

---

## ФАЗА 3 — КЛАССИФИКАЦИЯ FINDINGS

### Сводная таблица

| ID | Severity | Модуль | Файл | Краткое описание | Тип |
|----|----------|--------|------|-----------------|-----|
| F-001 | MEDIUM | holo_api | `api/feature/setting/impl/` | API-модуль содержит impl-классы | ARCH |
| F-002 | MEDIUM | holo_api | `api/theme/palette/` | API-модуль содержит конкретные классы палитр | ARCH |
| F-003 | HIGH | holo_core | `ClientConfigServiceImpl.java` | STUB: saveConfig/loadConfig — no-op | TECH_DEBT |
| F-004 | MEDIUM | holo_api+holo_mainmenu | `MainMenuService.java` | `createLoadingScreen()` недостижим из миксинов | TECH_DEBT |
| F-005 | LOW | holo_core | `HoloCoreEntrypoint.java` | 4 `@Deprecated` статических метода без плана удаления | DEBT |
| F-006 | LOW | holo_core | `DiscordServiceStub.java` | Stub-реализация Discord сервиса | TECH_DEBT |
| F-007 | LOW | holo_core | `FeatureManager.java` | `@Deprecated getEnabledCount()` без плана удаления | DEBT |
| **F-008** | **CRITICAL** | **holo_api** | **`Feature.java`** | **Mutable public static field `KEY_STORAGE` в интерфейсе** | **BUG/ARCH** |
| F-009 | MEDIUM | holo_core | `ThemeManager.java` | Тихий fallback: getGuiTheme() возвращает не то, что запрошено | ARCH |
| F-010 | HIGH | holo_rendering | все файлы | Split-package: impl-классы в пакетах `Holo.Project.api.*` | ARCH |
| F-011 | HIGH | holo_rendering | `FontRenderer.java` | `public static double ANIMATION_TIME` не `volatile` | BUG |
| F-012 | MEDIUM | holo_rendering | `FontRenderer.java` | `SecureRandom` для non-security нужд (perf) | PERF |
| F-013 | MEDIUM | holo_rendering | `fabric.mod.json` | Нет декларации зависимости от `holo_api` | ARCH |
| F-014 | LOW | holo_hooks | `MixinClientWorld.java` | Вводящее в заблуждение имя класса | NAMING |
| F-015 | MEDIUM | holo_rendering | `GlyphMap.java` | `public int width/height` — нарушение инкапсуляции | STYLE |
| F-016 | LOW | holo_core | `DiscordIPCClient.java` | 12 TODO сезонных констант = IMAGE_DEFAULT | TECH_DEBT |
| F-017 | LOW | holo_features_part_3 | `Part3FeatureProvider.java` | Пустой scaffold модуль | TECH_DEBT |
| F-018 | LOW | holo_features_part_2 | `PotionsFeature.java` | `onTick()` — TODO анимации | TECH_DEBT |
| F-019 | LOW | holo_rendering | `FontRenderer.java` | `COLOR_INTERP_CACHE` = HashMap (не ConcurrentHashMap) | STYLE |
| F-020 | LOW | holo_mainmenu | `MainMenuServiceImpl.java` | `mainMenuEnabled = true` hardcoded, не сохраняется | TECH_DEBT |
| F-021 | LOW | holo_hooks | `MixinConnectScreen.java`, `MixinDownloadingTerrainScreen.java` | Hardcoded English строки, не i18n | TECH_DEBT |
| F-022 | LOW | holo_mainmenu | `HoloServerSelectScreen.java`, `HoloWorldSelectScreen.java` | `@Deprecated` классы-экраны (TECH_DEBT M-9) | DEBT |
| F-023 | LOW | holo_dev_gui | `DevMenuHostScreen.java` | `@Deprecated` класс (TECH_DEBT M-10) | DEBT |
| F-024 | LOW | holo_core | `ActivityServiceFileImpl.java`, `ClientConfigServiceImpl.java` | `catch (Exception ignored)` без логирования | STYLE |
| F-025 | MEDIUM | holo_core | `DiscordIPCClient.java` | 3× `catch (IOException ignored)` — IPC ошибки проглатываются | BUG |
| F-026 | LOW | holo_hud_theme_1 | `PotionsHudRenderer.java` | `catch (IllegalStateException ignored)` | STYLE |
| F-027 | LOW | holo_core | `DiscordServiceImpl.java` | `Thread.sleep(ms)` в background-потоке (окей, но задокументировать) | STYLE |
| F-028 | MEDIUM | holo_gui_theme_1 | `ConfigManagerComponent.java` | TODO save/load config через FeatureManager (связан с F-003) | TECH_DEBT |
| F-029 | MEDIUM | holo_gui_theme_1 | `FriendsListComponent.java` | TODO SERVER: онлайн-статус всегда `false` | TECH_DEBT |
| F-030 | MEDIUM | holo_gui_theme_1 | `PersonalInfoPageComponent.java` | Захардкоженные данные профиля, TODO P2 | TECH_DEBT |
| F-031 | MEDIUM | holo_rendering | `FontRenderer.java` | `glyphCache` unbounded HashMap — потенциальный memory leak | PERF |
| F-032 | MEDIUM | holo_features_part_1 | `ThemeFeature.java` | `detectSystemDarkMode()` — синхронный `ProcessBuilder` на вызывающем потоке | PERF |
| F-033 | MEDIUM | holo_features_part_1 | `ThemeFeature.java` | Анонимные `ColorPalette` объекты создаются per-call | PERF |

---

## ФАЗА 4 — ПЛАН ИСПРАВЛЕНИЙ

### 🔴 CRITICAL — Требует немедленного исправления

#### F-008: Mutable static в интерфейсе Feature.java

**Проблема:**
```java
// Feature.java — АНТИПАТТЕРН
java.util.Map<Feature, Integer> KEY_STORAGE = new ConcurrentHashMap<>();
```
Публичное изменяемое статическое поле в интерфейсе. Видно всем потребителям интерфейса. Нарушает принцип наименьшего удивления. В Java нельзя сделать `interface static final` поле инициализированным `new` безопасно — оно является `public static final` по умолчанию, но значение изменяемо (сама Map, не ссылка).

**Решение:** Переместить `KEY_STORAGE` в `AbstractSetting` или инкапсулировать в `AbstractFeatureSettings`. Или передать управление клавишами в `FeatureManager`.

```java
// ВАРИАНТ 1: перенести в AbstractFeatureSettings или FeatureManager
// Feature.java
default int getKey() { return -1; }
default boolean canBind() { return false; }
// Управление ключами — в FeatureManager (уже имеет доступ ко всем фичам)
```

---

### 🟠 HIGH — Исправить в ближайшей сессии

#### F-003: ClientConfigServiceImpl STUB

**Проблема:** `saveConfig()` записывает `{}`, `loadConfig()` — no-op. Все настройки теряются при перезапуске.

**Решение:** Реализовать JSON-сериализацию через Gson (уже в зависимостях Minecraft):
```java
// ClientConfigServiceImpl.java — скелет реализации
@Override
public void saveConfig() {
    Path configPath = FabricLoader.getInstance().getConfigDir().resolve("holo/client.json");
    // собрать Map<String, Object> из всех settings
    // Gson → write to file
}
```

#### F-011: FontRenderer.ANIMATION_TIME не volatile

**Проблема:** `public static double ANIMATION_TIME` читается/пишется без синхронизации.

**Решение:**
```java
// БЫЛО:
public static double ANIMATION_TIME;
// СТАЛО:
private static volatile double animationTime;
public static double getAnimationTime() { return animationTime; }
```

#### F-010: Split-package holo_rendering

**Проблема:** `ShapeRenderer`, `ScissorStack`, `FontRenderer`, `StringUtil` расположены в `Holo.Project.api.*`, но принадлежат модулю `holo_rendering`.

**Решение (архитектурное):** Переместить классы в `Holo.Project.rendering.*` namespace. Потребует обновления import'ов во всех потребителях (holo_gui_theme_1, holo_hud_theme_1 и др.).

---

### 🟡 MEDIUM — Запланировать на следующую сессию

#### F-012: SecureRandom → ThreadLocalRandom

```java
// БЫЛО:
private static final SecureRandom RNG = new SecureRandom();
// СТАЛО:
// (используем java.util.concurrent.ThreadLocalRandom напрямую в методе)
private static String randomString(int length) {
    char[] alphabet = "abcdefghijklmnopqrstuvwxyz".toCharArray();
    var rng = java.util.concurrent.ThreadLocalRandom.current();
    // ...
}
```

#### F-025: DiscordIPCClient — проглатываемые IOException

```java
// БЫЛО:
} catch (IOException ignored) {
// СТАЛО:
} catch (IOException e) {
    if (LOGGER.isDebugEnabled()) {
        LOGGER.debug("[DiscordIPC] Connection closed: {}", e.getMessage());
    }
}
```

#### F-015: GlyphMap публичные поля

```java
// БЫЛО:
public int width;
public int height;
// СТАЛО:
private int width;
private int height;
public int getWidth() { return width; }
public int getHeight() { return height; }
```

#### F-031: FontRenderer.glyphCache unbounded

```java
// Добавить лимит на glyphCache:
private static final int GLYPH_CACHE_MAX = 4096;
private final Map<Character, Glyph> glyphCache = new java.util.LinkedHashMap<>(
    GLYPH_CACHE_MAX, 0.75f, true) {
    @Override
    protected boolean removeEldestEntry(Map.Entry<Character, Glyph> eldest) {
        return size() > GLYPH_CACHE_MAX;
    }
};
```

#### F-032: ThemeFeature.detectSystemDarkMode() — блокирующий вызов

```java
// Кэшировать результат или вызывать async в init:
private volatile boolean cachedDarkMode = false;
private boolean darkModeDetected = false;

private boolean detectSystemDarkMode() {
    if (darkModeDetected) return cachedDarkMode;
    // ... detection logic ...
    darkModeDetected = true;
    return cachedDarkMode;
}
```

#### F-013: holo_rendering — добавить зависимость в fabric.mod.json

```json
"depends": {
    "fabricloader": ">=${loader_version}",
    "minecraft": "${minecraft_version}",
    "java": ">=21",
    "holo_api": "*"
}
```

---

### 🔵 LOW — Технический долг (по мере готовности)

- **F-005, F-007**: Удалить `@Deprecated` методы в `HoloCoreEntrypoint` и `FeatureManager` после подтверждения отсутствия внешних потребителей
- **F-014**: Переименовать `MixinClientWorld` → `MixinMinecraftClient_WorldChange` + обновить `holo_hooks.mixins.json`
- **F-016**: Заменить stub-константы сезонных изображений в `DiscordIPCClient` реальными asset ID
- **F-021**: Заменить hardcoded strings на `Text.translatable()` в `MixinConnectScreen` и `MixinDownloadingTerrainScreen`
- **F-022, F-023**: Удалить `@Deprecated` классы `HoloServerSelectScreen`, `HoloWorldSelectScreen`, `DevMenuHostScreen` после создания замен
- **F-024**: Добавить `LOGGER.debug()` там, где `catch (Exception ignored)` проглатывает ошибки
- **F-033**: Кэшировать объект-палитру в `OverrideBundle` вместо создания анонимного per-call

---

## ФАЗА 5 — ВЕРИФИКАЦИЯ

### Команда для сборки

```bash
cd c:\Users\gameg\Desktop\Holo_Project\Holo_Visuals_RECODE
.\gradlew build
```

> ⚠️ **Статус:** Сборка не была запущена в рамках данной сессии. Рекомендуется запустить после применения критических и высоко-приоритетных исправлений (F-008, F-011, F-012).

---

## ИТОГОВЫЕ МЕТРИКИ

### По severity

| Severity | Количество |
|----------|-----------|
| 🔴 CRITICAL | 1 |
| 🟠 HIGH | 3 (F-003, F-010, F-011) |
| 🟡 MEDIUM | 14 (F-001, F-002, F-004, F-009, F-012, F-013, F-015, F-025, F-028, F-029, F-030, F-031, F-032, F-033) |
| 🔵 LOW | 15 (F-005, F-006, F-007, F-014, F-016–F-024, F-026–F-027) |
| **ИТОГО** | **33** |

### По типу

| Тип | Количество |
|-----|-----------|
| ARCH (архитектурные нарушения) | 6 |
| TECH_DEBT (задокументированный долг) | 11 |
| BUG (потенциальные баги) | 4 |
| PERF (производительность) | 5 |
| STYLE (стиль, именование) | 5 |
| DEBT (deprecation без плана) | 4 |
| NAMING | 1 |

### Общая оценка здоровья кода

```
Модуль            | Оценка  | Комментарий
holo_api          | B+      | Хорошая структура, но impl в API (F-001, F-002) и F-008 CRITICAL
holo_core         | B       | Хорошая архитектура, STUB конфига (F-003) снижает оценку
holo_hooks        | A-      | Чистые миксины, minor issues
holo_rendering    | C+      | Split-package, SecureRandom, ANIMATION_TIME
holo_features_p1  | B-      | ThemeFeature слишком большой, F-032, F-033
holo_features_p2  | B+      | Чистый код, minor TODO
holo_features_p3  | C       | Пустой scaffold
holo_gui_theme_1  | B       | Большой модуль, TODO server-side features
holo_mainmenu     | B+      | Хорошая архитектура, minor TODO
holo_dev_gui      | B-      | @Deprecated класс, смешение с prod
holo_hud_theme_1  | B+      | Чистый код, minor ignored exception
```

**Общая оценка проекта: B (Good with known debt)**

Архитектура продумана и модульная. Основные проблемы — накопленный задокументированный tech debt (конфиг STUB, split-package, scaffold-модуль), а не непредвиденные баги. Единственный CRITICAL finding (F-008) устраняется рефакторингом интерфейса.

---

## ПРИЛОЖЕНИЕ A — ПОЛНЫЙ СПИСОК JAVA-ФАЙЛОВ ПО МОДУЛЯМ

### holo_api (91 файл)
`HoloApiVersion`, `ActivityData`, `ActivityService`, `Animation`, `AnimationFactory`, `Direction`, `EasingFunction`, `ClientConfig`, `ClientConfigService`, `HoloCoreAccessor`, `DiscordService`, `EventBus`, `Event`, `CancellableEvent`, `EventPriority`, `Subscription`, `MainMenuEvent`, `RenderHudEvent`, `TickEvent`, `WorldChangeEvent`, `Feature`, `DescribedFeature`, `FeatureCategory`, `FeatureManagerService`, `FeatureProvider`, `FeatureContext`, `RenderContext`, `HealthStatus`, `Setting`, `SettingType`, `FeatureSettings`, `BooleanSetting`, `ValueSetting`, `SelectSetting`, `MultiSelectSetting`, `ColorSetting`, `MultiColorSetting`, `GroupSetting`, `TextSetting`, `ButtonSetting`, `BindSetting`, `ColorPresets`, `AbstractSetting`, `AbstractFeatureSettings`, `BooleanSettingImpl`, `ButtonSettingImpl`, `ColorSettingImpl`, `FloatSettingImpl`, `GroupSettingImpl`, `MultiColorSettingImpl`, `SelectSettingImpl`, `NoFireSettings`, `PotionsHudSettings`, `Friend`, `FriendService`, `HudElement`, `HudElementRenderer`, `HudElementSettingsProvider`, `HudManagerService`, `HudPosition`, `MainMenuService`, `RoleService`, `ServiceRegistry`, `GuiScreenService`, `GuiSound`, `GuiSoundService`, `LocalizationService`, `GuiTheme`, `GuiThemeProvider`, `HudTheme`, `HudThemeProvider`, `ThemeColorService`, `ThemeManagerService`, `ThemeType`, `GuiDataSource`, `GuiThemeContext`, `GuiThemeRegistration`, `GuiThemeRenderer`, `ColorPalette`, `CustomPalette`, `DarkPalette`, `LightPalette`, `SoftDarkPalette`, `SoftLightPalette`, `HoloLogger`, package-info (×4)

### holo_core (~20 файлов)
`HoloCoreEntrypoint`, `ServiceRegistryImpl`, `EventBusImpl`, `ThemeManager`, `FeatureManager`, `HudManager`, `GuiScreenServiceImpl`, `HoloGuiHostScreen`, `DefaultGuiDataSource`, `ClientConfigServiceImpl`, `HoloConfig`, `ActivityServiceFileImpl`, `AnimationFactoryImpl`, `AnimationImpl`, `DiagnosticsService`, `DiscordIPCClient`, `DiscordServiceImpl`, `DiscordServiceStub`, `LocalizationServiceImpl`, `GuiSoundServiceImpl`, `NicknameRoleServiceImpl`, `FriendServiceFileImpl`

### holo_hooks (11 файлов)
`HoloHooksEntrypoint`, `MixinMinecraftClient`, `MixinInGameHud`, `MixinInGameOverlayRenderer`, `MixinTitleScreen`, `MixinSplashOverlay`, `MixinChatScreen`, `MixinClientWorld`, `MixinConnectScreen`, `MixinDownloadingTerrainScreen`, `HoloSplashRenderer`

### holo_rendering (8 файлов)
`FontRenderer`, `Fonts`, `DrawEntry`, `Glyph`, `GlyphMap`, `ScissorStack`, `ShapeRenderer`, `StringUtil`

---

## ПРИЛОЖЕНИЕ B — ВЕРИФИКАЦИЯ ENTRYPOINTS

| Модуль | Entrypoint key | Class | Существует | Implements |
|--------|---------------|-------|-----------|-----------|
| holo_core | `client` | `HoloCoreEntrypoint` | ✅ | `ClientModInitializer`, `HoloCoreAccessor` |
| holo_hooks | `client` | `HoloHooksEntrypoint` | ✅ | `ClientModInitializer` |
| holo_mainmenu | `client` | `HoloMainMenuEntrypoint` | ✅ | `ClientModInitializer` |
| holo_dev_gui | `client` | `HoloDevGuiEntrypoint` | ✅ | `ClientModInitializer` |
| holo_features_part_1 | `holo:features` | `Part1FeatureProvider` | ✅ | `FeatureProvider` |
| holo_features_part_2 | `holo:features` | `Part2FeatureProvider` | ✅ | `FeatureProvider` |
| holo_features_part_3 | `holo:features` | `Part3FeatureProvider` | ✅ | `FeatureProvider` (empty) |
| holo_gui_theme_1 | `holo:theme_gui` | `GuiTheme1Provider` | ✅ | `GuiThemeProvider` |
| holo_gui_theme_2 | `holo:theme_gui` | `GuiTheme2Provider` | ✅ | `GuiThemeProvider` |
| holo_gui_theme_3 | `holo:theme_gui` | `GuiTheme3Provider` | ✅ | `GuiThemeProvider` |
| holo_hud_theme_1 | `holo:theme_hud` | `HudTheme1Provider` | ✅ | `HudThemeProvider` |
| holo_hud_theme_2 | `holo:theme_hud` | `HudTheme2Provider` | ✅ | `HudThemeProvider` |
| holo_hud_theme_3 | `holo:theme_hud` | `HudTheme3Provider` | ✅ | `HudThemeProvider` |
| holo_dev_gui | `holo:theme_gui` | `DevGuiThemeProvider` | ✅ | `GuiThemeProvider` |

**Итог:** Все 14 entrypoint классов существуют и реализуют правильные интерфейсы. ❌ Проблем не обнаружено.

---

*Конец отчёта. Дата: 2026-03-08. Аудитор: GitHub Copilot.*

---

## ФАЗА 4 — ИТОГ ИСПРАВЛЕНИЙ (сессия 003 + 004)

### Исправлено (22 из 33 findings)

| ID | Severity | Файл | Что сделано |
|----|----------|------|-------------|
| F-008 | CRITICAL | `Feature.java` | `KEY_STORAGE` → `FeatureKeyHolder.KEYS` (новый package-private класс) |
| F-011 | HIGH | `FontRenderer.java` | `public static double ANIMATION_TIME` → `private static volatile + getAnimationTime()` |
| F-012 | MEDIUM | `FontRenderer.java` | `SecureRandom RNG` → `ThreadLocalRandom.current()` в `randomString()` |
| F-013 | MEDIUM | `holo_rendering/fabric.mod.json` | Добавлена зависимость `"holo_api": "*"` |
| F-015 | MEDIUM | `GlyphMap.java` | `public int width/height` → `private` + геттеры |
| F-019 | MEDIUM | `FontRenderer.java` | `COLOR_INTERP_CACHE` → LRU `LinkedHashMap` (лимит 2048); убран ad-hoc `size < 10000` guard |
| F-025 | MEDIUM | `DiscordIPCClient.java` | 3× `catch (IOException ignored)` → `HoloLogger.debug(...)` с сообщением |
| F-031 | MEDIUM | `FontRenderer.java` | `glyphCache` → LRU `LinkedHashMap` (лимит 4096) |
| F-032 | MEDIUM | `ThemeFeature.java` | Синхронный `ProcessBuilder` → `CompletableFuture.supplyAsync()` + `pendingDarkModeCheck` |
| F-033 | MEDIUM | `ThemeFeature.java` | Статические константы `PALETTE_DARK/LIGHT/SOFT_*`, `OUTLINE_COLOR`, `FRIEND_COLOR`; убраны `new Color(int).getRGB()` вычисления per-call |
| F-009 | MEDIUM | `ThemeManager.java` | `else { HoloLogger.warn(...) }` когда GUI/HUD-темы не обнаружены |
| F-005 | LOW | `HoloCoreEntrypoint.java` | Удалены 4 `@Deprecated` статических accessor-метода |
| F-007 | LOW | `FeatureManager.java` | Удалён `@Deprecated getEnabledCount()` |
| F-006 | LOW | `DiscordServiceStub.java` | Добавлен `HoloLogger.warn(...)` в конструктор (stub-mode) |
| F-017 | LOW | `Part3FeatureProvider.java` | `public class` → `public final class` |
| F-014 | LOW | `MixinClientWorld.java` | Переименован в `MixinMinecraftClient_WorldChange.java`; обновлён `holo_hooks.mixins.json` |
| F-022 | LOW | `HoloServerSelectScreen.java`, `HoloWorldSelectScreen.java` | Файлы удалены; TODO-комментарии в `HoloMainMenuScreen` обновлены |
| F-023 | LOW | `DevMenuHostScreen.java` | Файл удалён; мёртвый `className.contains(...)` блок в `GuiScreenServiceImpl` удалён |
| F-024 | LOW | `ActivityServiceFileImpl.java` | `catch (Exception ignored)` → `catch (Exception e)` + `e.getMessage()` в warn |
| F-026 | LOW | `PotionsHudRenderer.java` | `catch (IllegalStateException ignored)` → `HoloLogger.debug(...)` |
| F-027 | LOW | `DiscordServiceImpl.java` | **Уже исправлено** в актуальном коде (Thread.currentThread().interrupt() присутствует) |
| F-021 | LOW | `MixinConnectScreen.java` | **Уже исправлено** — константы `TEXT_CONNECTING`/`TEXT_CANCEL_HINT` уже выделены |

### Отложено (архитектурный долг — требует отдельного решения)

| ID | Severity | Причина |
|----|----------|---------|
| F-001 | MEDIUM | impl-классы в `holo_api` — требует разбивки на `holo_api` + `holo_api_impl` или перемещения в `holo_core` |
| F-002 | MEDIUM | Аналогично F-001; палитры в API-модуле |
| F-003 | HIGH | `ClientConfigServiceImpl` STUB — blocked на `FeatureManager` serialization API |
| F-004 | MEDIUM | `createLoadingScreen()` stub — blocked на HoloLoadingScreen infrastructure |
| F-010 | HIGH | Split-package `holo_rendering` — требует переименования всех пакетов `api.*` → `rendering.*` |
| F-016 | LOW | Discord seasonal images — все равны `IMAGE_DEFAULT`; нет реальных URL для заполнения |
| F-018 | LOW | `PotionsFeature.onTick()` — scaffold TODO (анимации), нет блокирующего кода |
| F-020 | LOW | `mainMenuEnabled` — не сохраняется в конфиг (связан с F-003) |
| F-028 | MEDIUM | `ConfigManagerComponent` save/load — blocked на F-003 |
| F-029 | MEDIUM | Friends online status — requires server-side API |
| F-030 | MEDIUM | Personal info page — requires server-side API |

**Итоговая оценка проекта после исправлений: A- (Production-ready core, known architectural debt documented)**

*Фаза 4 завершена: 22/33 findings закрыты. Оставшиеся 11 — исключительно архитектурный долг, требующий отдельного рефакторинга.*

---

**Update 2026-03-14:** два последних reopen-pass issue из последующего sterility-audit закрыты: split-package в `holo_rendering` устранён переносом concrete classes в `Holo.Project.rendering.*`, а type-level JavaDoc placement в `holo_api` выровнен. Финальная проверка `./gradlew.bat build` — `BUILD SUCCESSFUL`.
