# Holo Visuals RECODE

> **Fabric мод для Minecraft 1.21.4** — визуальные улучшения (HUD, GUI стили, эффекты)  
> **Java 21** | **Целевая аудитория: миллионы пользователей**

---

## 🚨 ГЛАВНОЕ ПРАВИЛО

**РЕКОД = 1:1 КАК ОРИГИНАЛ ИЛИ ЛУЧШЕ**

- ✅ Все настройки из оригинала присутствуют
- ✅ Дефолтные значения совпадают с оригиналом
- ✅ При дефолтных настройках — pixel-perfect визуал
- ✅ Качество кода лучше оригинала
- ✅ Дополнительные настройки разрешены (не ломают 1:1 поведение)

---

## 📁 Архитектура модулей

```
src/modules/
├── holo_api/              # Контракты, интерфейсы, DTO (0 зависимостей)
├── holo_rendering/        # Render-утилиты (ShapeRenderer, FontRenderer, Fonts, ScissorStack)
├── holo_core/             # Точка входа, FeatureManager, ServiceRegistry
├── holo_hooks/            # Mixins (единственное место для инъекций)
├── holo_dev_gui/          # Простой UI для разработчиков
├── holo_mainmenu/         # Красивое главное меню     [в разработке]
├── holo_features_part_1/  # Набор фич (часть 1)
├── holo_features_part_2/  # Набор фич (часть 2)
├── holo_features_part_3/  # Набор фич (часть 3)       [в разработке]
├── holo_gui_theme_1/      # Дефолтная тема GUI
├── holo_gui_theme_2/      # Тема GUI 2                [в разработке]
├── holo_gui_theme_3/      # Тема GUI 3                [в разработке]
├── holo_hud_theme_1/      # Дефолтная тема HUD
├── holo_hud_theme_2/      # Тема HUD 2                [в разработке]
└── holo_hud_theme_3/      # Тема HUD 3                [в разработке]
```

### Таблица модулей

| Папка | modid | Статус | Назначение | Зависит от |
|-------|-------|--------|------------|------------|
| `holo_api` | `holo_api` | ✅ active | Контракты, интерфейсы, DTO, события | — |
| `holo_rendering` | `holo_rendering` | ✅ active | Render-утилиты: ShapeRenderer, FontRenderer, Fonts, ScissorStack, StringUtil | — |
| `holo_core` | `holo_core` | ✅ active | Точка входа, FeatureManager, ServiceRegistry, Diagnostics | `holo_api` |
| `holo_hooks` | `holo_hooks` | ✅ active | Mixins, хуки в игру | `holo_core`, `holo_api`, `holo_rendering` |
| `holo_dev_gui` | `holo_dev_gui` | ✅ active | Простой UI для разработчиков | `holo_api`, `holo_rendering` |
| `holo_mainmenu` | `holo_mainmenu` | ✅ active | Красивое главное меню | `holo_api`, `holo_rendering`, `holo_core` |
| `holo_features_part_1` | `holo_features_part_1` | ✅ active | Набор фич (часть 1) | `holo_api`, `holo_rendering` |
| `holo_features_part_2` | `holo_features_part_2` | ✅ active | Набор фич (часть 2) | `holo_api`, `holo_rendering` |
| `holo_features_part_3` | `holo_features_part_3` | 🔧 wip | Набор фич (часть 3) | `holo_api`, `holo_rendering` |
| `holo_gui_theme_1` | `holo_gui_theme_1` | ✅ active | Тема GUI (дефолтная) | `holo_api`, `holo_rendering` |
| `holo_gui_theme_2` | `holo_gui_theme_2` | 🔧 wip | Тема GUI 2 | `holo_api`, `holo_rendering` |
| `holo_gui_theme_3` | `holo_gui_theme_3` | 🔧 wip | Тема GUI 3 | `holo_api`, `holo_rendering` |
| `holo_hud_theme_1` | `holo_hud_theme_1` | ✅ active | Тема HUD (дефолтная) | `holo_api`, `holo_rendering` |
| `holo_hud_theme_2` | `holo_hud_theme_2` | 🔧 wip | Тема HUD 2 | `holo_api`, `holo_rendering` |
| `holo_hud_theme_3` | `holo_hud_theme_3` | 🔧 wip | Тема HUD 3 | `holo_api`, `holo_rendering` |

---

## 🔗 Правила зависимостей

```
╔═════════════════════════════════════════════════════════════════════════════╗
║  ◈  HOLO VISUALS RECODE  ──  MODULE DEPENDENCY MAP  ──  v4.0.0             ║
╠═════════════════════════════════════════════════════════════════════════════╣
║                                                                             ║
║  ┌─── L0 · CONTRACTS ──────────────────────────────────────────────────┐    ║
║  │                   ┌─────────────────────────┐                       │    ║
║  │                   │        holo_api         │  dto · events ·       │    ║
║  │                   │                         │  settings · services  │    ║
║  │                   └────────────┬────────────┘                       │    ║
║  └────────────────────────────────┼────────────────────────────────────┘    ║
║                                   │                                         ║
║  ┌─── L1 · RENDERING ─────────────┼────────────────────────────────────┐    ║
║  │                   ┌────────────▼────────────┐                       │    ║
║  │                   │     holo_rendering      │  shapes · fonts ·     │    ║
║  │                   │                         │  scissors · shaders   │    ║
║  │                   └────────────┬────────────┘                       │    ║
║  └────────────────────────────────┼────────────────────────────────────┘    ║
║                                   │                                         ║
║  ┌─── L2 · CORE RUNTIME ──────────┼────────────────────────────────────┐    ║
║  │                   ┌────────────▼────────────┐                       │    ║
║  │                   │        holo_core        │  featuremgr ·         │    ║
║  │                   │                         │  servicereg · config  │    ║
║  │                   └────────────┬────────────┘                       │    ║
║  └────────────────────────────────┼────────────────────────────────────┘    ║
║                                   │                                         ║
║  ┌─── L3 · INJECTION ─────────────┼────────────────────────────────────┐    ║
║  │                   ┌────────────▼────────────┐                        │  ║
║  │                   │       holo_hooks        │  ★ mixins only ★       │  ║
║  │                   │                         │  no direct logic       │  ║
║  │                   └─────────────────────────┘                        │  ║
║  └────────────────────────────────────────────────────────────────────┘  ║
║                                                                             ║
║  ┌─── CONSUMERS  (все зависят от holo_api + holo_rendering) ───────────┐  ║
║  │                                                                       │  ║
║  │   ┌──────────────────┐      ┌───────────────────┐                    │  ║
║  │   │   holo_dev_gui   │      │   holo_mainmenu   │                    │  ║
║  │   └──────────────────┘      └───────────────────┘                    │  ║
║  │                                                                       │  ║
║  │   ┌── FEATURES ──────────────────────────────────────────────────┐   │  ║
║  │   │  holo_features_part_1  ▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓  [✅ active]       │   │  ║
║  │   │  holo_features_part_2  ▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓  [✅ active]       │   │  ║
║  │   │  holo_features_part_3  ░░░░░░░░░░░░░░░░░  [🔧 wip]          │   │  ║
║  │   └──────────────────────────────────────────────────────────────┘   │  ║
║  │                                                                       │  ║
║  │   ┌── GUI THEMES ───────────────────┐  ┌── HUD THEMES ─────────────┐ │  ║
║  │   │  holo_gui_theme_1  ▓  [✅]     │  │  holo_hud_theme_1  ▓ [✅] │ │  ║
║  │   │  holo_gui_theme_2  ░  [🔧]     │  │  holo_hud_theme_2  ░ [🔧] │ │  ║
║  │   │  holo_gui_theme_3  ░  [🔧]     │  │  holo_hud_theme_3  ░ [🔧] │ │  ║
║  │   └─────────────────────────────────┘  └───────────────────────────┘ │  ║
║  │                                                                       │  ║
║  │   ▓ задеплоено и активно     ░ в разработке / scaffold               │  ║
║  └───────────────────────────────────────────────────────────────────── ┘  ║
║                                                                             ║
╚═════════════════════════════════════════════════════════════════════════════╝
```

**ЗАПРЕЩЕНО:**
- ❌ Прямые зависимости между features/themes/dev_gui/mainmenu
- ❌ Mixins вне `holo_hooks`
- ❌ Касты на реализации других модулей
- ❌ Публикация WIP-модуля как рабочего (через entrypoint) без реальной surface

---

## 🔌 Entrypoints (ключи)

| Ключ | Назначение | Интерфейс |
|------|------------|-----------|
| `holo:module` | Общий модуль | `HoloModuleEntrypoint` |
| `holo:features` | Провайдер фич | `FeatureProvider` |
| `holo:theme_gui` | Провайдер GUI темы | `GuiThemeProvider` |
| `holo:theme_hud` | Провайдер HUD темы | `HudThemeProvider` |
| `holo:dev_ui` | Dev GUI entrypoint | `DevUiEntrypoint` |
| `holo:mainmenu_ui` | Main menu entrypoint | `MainMenuEntrypoint` |

---

## 🧩 Система Features

### Принцип: Disabled = 0 работы

```java
// FeatureManager вызывает tick/render ТОЛЬКО для enabled фич
for (Feature feature : enabledFeatures) {
    feature.onTick(context);
}
```

### Интерфейс Feature

```java
public interface Feature {
    String id();                    // Уникальный ключ
    String displayName();           // Для GUI
    FeatureSettings settings();     // Включая toggle enabled
    
    void onRegister(FeatureContext ctx);   // Регистрация (легкий)
    void onEnable(FeatureContext ctx);     // Ленивый init
    void onDisable(FeatureContext ctx);    // Полный cleanup
    void onTick(FeatureContext ctx);       // Только если enabled
    void onRender(RenderContext ctx);      // Только если enabled
    
    HealthStatus healthCheck();     // OK/DEGRADED/FAILED
}
```

### Требования к Feature

1. **enabled toggle** — обязателен
2. **Все оригинальные настройки** — типы/дефолты/опции 1:1
3. **Disabled состояние:**
   - Не получает onTick/onRender
   - Не аллоцирует
   - Не держит ресурсы
   - Не оставляет объектов/сущностей

---

## 🧪 TestMode / Diagnostics

При `TestMode=true` отображается:

- Список модулей (moduleId, version, status)
- Список фич (featureId, enabled, status)
- Причины ошибок (если FAILED/DEGRADED)

```java
// Пример вывода Diagnostics
[holo_core] v4.0.0 — OK
[holo_features_part_1] v4.0.0 — OK
  ├─ FakePlayer: enabled=true, status=OK
  ├─ TargetHUD: enabled=false, status=OK
  └─ HitParticles: enabled=true, status=DEGRADED (texture not found)
```

---

## 🚀 Быстрый старт

### Требования

- Java 21+
- Minecraft 1.21.4
- Fabric Loader 0.18+

### Сборка

```bash
# Сборка всех модулей
./gradlew build

# Запуск клиента
./gradlew runClient

# Только определённый модуль
./gradlew :holo_core:build
```

### Структура Gradle

```
settings.gradle.kts          # Подключение всех модулей
build.gradle.kts             # Общая конфигурация
src/modules/
  holo_api/
    build.gradle.kts         # API модуль
    src/main/java/...
  holo_core/
    build.gradle.kts         # Core модуль (depends: api)
    src/main/java/...
  ...
```

---

## 📝 Добавление новой Feature

1. Создать класс в `holo_features_part_*`:

```java
public class MyFeature implements Feature {
    private final MyFeatureSettings settings = new MyFeatureSettings();
    
    @Override
    public String id() { return "my_feature"; }
    
    @Override
    public String displayName() { return "My Feature"; }
    
    @Override
    public FeatureSettings settings() { return settings; }
    
    @Override
    public void onEnable(FeatureContext ctx) {
        // Ленивый init
    }
    
    @Override
    public void onDisable(FeatureContext ctx) {
        // Полный cleanup
    }
    
    @Override
    public void onRender(RenderContext ctx) {
        // Рендеринг (только если enabled)
    }
}
```

2. Зарегистрировать в `FeatureProvider`:

```java
public class Part1FeatureProvider implements FeatureProvider {
    @Override
    public List<Feature> provideFeatures() {
        return List.of(
            new MyFeature(),
            new AnotherFeature()
        );
    }
}
```

3. Добавить entrypoint в `fabric.mod.json`:

```json
{
  "entrypoints": {
    "holo:features": ["com.example.Part1FeatureProvider"]
  }
}
```

---

## 🎨 Добавление новой темы GUI/HUD

1. Реализовать `GuiThemeProvider` или `HudThemeProvider`
2. Зарегистрировать через entrypoint `holo:theme_gui` или `holo:theme_hud`

```java
public class MyGuiTheme implements GuiThemeProvider {
    @Override
    public String themeId() { return "my_theme"; }
    
    @Override
    public String displayName() { return "My Theme"; }
    
    @Override
    public GuiRenderer createRenderer() {
        return new MyGuiRenderer();
    }
}
```

---

## ⚙️ Производительность

### Запрещено в render loop:
- ❌ Создание объектов (new)
- ❌ String.format(), конкатенация строк
- ❌ Stream API
- ❌ Лямбды
- ❌ I/O операции

### Обязательно:
- ✅ Object pooling для горячих путей
- ✅ Кэширование по тику/кадру/изменению настроек
- ✅ Ленивая инициализация тяжёлых ресурсов
- ✅ Disabled фича = не выполняется

---

## 📋 Чеклист перед коммитом

- [ ] Все настройки оригинала присутствуют
- [ ] Дефолтные значения совпадают с оригиналом
- [ ] При дефолтных настройках визуал 1:1 (pixel-perfect)
- [ ] Дополнительные настройки не ломают 1:1 поведение
- [ ] Код чище чем в оригинале
- [ ] НЕТ аллокаций в render loop
- [ ] Fail-fast в начале методов
- [ ] Build проходит без ошибок
- [ ] TestMode показывает, что всё работает

---

## 📚 Документация кода

### JavaDoc обязателен для public/protected API

```java
/**
 * Менеджер фич — центральная точка управления всеми Feature.
 *
 * <p>Отвечает за:</p>
 * <ul>
 *   <li>Регистрацию фич через entrypoints</li>
 *   <li>Включение/выключение фич</li>
 *   <li>Вызов tick/render только для enabled</li>
 *   <li>Health check и диагностику</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
public final class FeatureManager { ... }
```

### Пакеты

- `Holo.Project.api.*` — только в holo_api
- `Holo.Project.api.util.*`, `Holo.Project.api.system.font.*` — только в holo_rendering
- `Holo.Project.core.*` — только в holo_core
- `Holo.Project.hooks.*` — только в holo_hooks
- `Holo.Project.devgui.*` — только в holo_dev_gui
- `Holo.Project.features.part1.*` / `.part2.*`
- `Holo.Project.theme.gui.t1.*`
- `Holo.Project.theme.hud.t1.*`

---

## ⚠️ Важно

- **JAR имена могут быть любыми** — логика зависит от `modid` и entrypoints
- **Модули НЕ ищут друг друга по имени файла**
- **Все обнаружения через FabricLoader entrypoints и ServiceRegistry**

---

## 📊 Версионирование

| Компонент | Версия |
|-----------|--------|
| API Version | 4.0.0 |
| Minecraft | 1.21.4 |
| Fabric Loader | 0.18+ |
| Java | 21 |

---

**Author:** Kuruma  
**License:** Proprietary
