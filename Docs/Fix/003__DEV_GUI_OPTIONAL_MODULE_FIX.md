# 🔧 Исправление: Dev GUI как Опциональный Модуль

> **Дата:** 2 февраля 2026  
> **Автор:** GitHub Copilot  
> **Статус:** ✅ Завершено

---

## 📋 Содержание

1. [Проблема](#проблема)
2. [Анализ причины](#анализ-причины)
3. [Архитектурное решение](#архитектурное-решение)
4. [Внесённые изменения](#внесённые-изменения)
5. [Созданные файлы](#созданные-файлы)
6. [Изменённые файлы](#изменённые-файлы)
7. [Сравнение до/после](#сравнение-допосле)
8. [Тестирование](#тестирование)
9. [Чек-лист](#чек-лист)

---

## Проблема

### Сценарий

При запуске игры **без модуля `holo_dev_gui`** (файл `holo_dev_gui-4.0.0.jar.disabled`):

- Игра загружается успешно
- `holo_core` инициализируется
- GUI темы обнаруживаются (Theme 1 зарегистрирован)
- **НО: по нажатию Right Shift GUI НЕ открывается**

### Логи при запуске

```
GUI theme discovery complete: 1 themes registered
HUD theme discovery complete: 3 themes registered
Default GUI theme: Theme 1
GUI theme changed to: Theme 1
Holo Core initialized successfully!
Holo Hooks initialized
```

### Ожидаемое поведение

- `holo_dev_gui` — **опциональный** модуль
- GUI должен открываться **всегда**, независимо от наличия dev-модуля
- При отключённом dev-модуле: Right Shift открывает Theme 1

---

## Анализ причины

### Где была проблема

**Файл:** `holo_dev_gui/.../HoloDevGuiEntrypoint.java`

```java
// ❌ БЫЛО: Keybinding регистрировался ТОЛЬКО в holo_dev_gui
openMenuKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
    "key.holo.dev_menu",
    InputUtil.Type.KEYSYM,
    GLFW.GLFW_KEY_RIGHT_SHIFT,
    "category.holo.dev"
));

ClientTickEvents.END_CLIENT_TICK.register(client -> {
    while (openMenuKey.wasPressed()) {
        openDevMenu(client);  // Открывал DevMenuHostScreen напрямую
    }
});
```

### Почему это неправильно

1. **Keybinding существует только при загруженном dev-модуле**
   - Если `holo_dev_gui` отключён → keybind не регистрируется → GUI не открывается

2. **Жёсткая связь с DevMenuHostScreen**
   - `holo_hooks`/`holo_core` не знали про GUI без dev-модуля

3. **Нарушение архитектуры**
   - Dev GUI позиционировался как "мозг" GUI, а не как "ещё одна тема"

---

## Архитектурное решение

### Принцип

```
┌────────────────────────────────────────────────────────────────┐
│                    ПРАВИЛЬНАЯ АРХИТЕКТУРА                      │
├────────────────────────────────────────────────────────────────┤
│                                                                │
│  holo_hooks                    holo_core                       │
│  ┌─────────────────┐           ┌─────────────────────────┐    │
│  │ Keybinding      │──────────▶│ GuiScreenService        │    │
│  │ (Right Shift)   │           │ (создаёт экран)         │    │
│  └─────────────────┘           └───────────┬─────────────┘    │
│                                            │                   │
│                                            ▼                   │
│                                ┌─────────────────────────┐    │
│                                │ HoloGuiHostScreen       │    │
│                                │ (универсальный хост)    │    │
│                                └───────────┬─────────────┘    │
│                                            │                   │
│                                            ▼                   │
│                                ┌─────────────────────────┐    │
│                                │ ThemeManagerService     │    │
│                                │ (выбирает активную тему)│    │
│                                └───────────┬─────────────┘    │
│                                            │                   │
│            ┌───────────────────┬───────────┴───────────┐      │
│            ▼                   ▼                       ▼      │
│   ┌─────────────────┐ ┌─────────────────┐ ┌─────────────────┐ │
│   │ Theme 1         │ │ Theme 2         │ │ Dev GUI Theme   │ │
│   │ (holo_gui_      │ │ (holo_gui_      │ │ (holo_dev_gui)  │ │
│   │ theme_1)        │ │ theme_2)        │ │ ОПЦИОНАЛЬНО     │ │
│   └─────────────────┘ └─────────────────┘ └─────────────────┘ │
│                                                                │
└────────────────────────────────────────────────────────────────┘
```

### Ключевые принципы

1. **Keybinding в holo_hooks**
   - Всегда загружен (зависимость от holo_core)
   - Не знает про конкретные темы
   - Делегирует открытие GUI сервису

2. **GuiScreenService в holo_api/holo_core**
   - Интерфейс в `holo_api`
   - Реализация в `holo_core`
   - Создаёт экран на основе активной темы

3. **HoloGuiHostScreen в holo_core**
   - Универсальный хост-экран
   - Рендерит активную тему из ThemeManager
   - Работает с любой темой (Dev GUI, Theme 1/2/3)

4. **Dev GUI как обычная тема**
   - Регистрируется через entrypoint `holo:theme_gui`
   - Никакой особой роли
   - Полностью опционален

---

## Внесённые изменения

### Цепочка вызовов

**БЫЛО:**
```
Right Shift → HoloDevGuiEntrypoint (dev-gui) → DevMenuHostScreen
                    ↑
                    ❌ Если модуль отключён — keybind не существует
```

**СТАЛО:**
```
Right Shift → HoloHooksEntrypoint (hooks) → GuiScreenService (api/core)
                                                    ↓
                                           HoloGuiHostScreen (core)
                                                    ↓
                                           ThemeManager → активная тема
                                                    ↓
                                           ┌───────┴───────┐
                                           ↓               ↓
                                       Theme 1        Dev GUI (если есть)
```

---

## Созданные файлы

### 1. GuiScreenService.java (holo_api)

**Путь:** `holo_api/.../api/service/GuiScreenService.java`

```java
/**
 * Сервис для открытия GUI экрана Holo.
 * Обеспечивает единую точку входа для открытия главного GUI.
 */
public interface GuiScreenService {
    
    /** Создаёт главный GUI экран на основе активной темы */
    @Nullable Screen createMainGuiScreen();
    
    /** Проверяет, открыт ли сейчас Holo GUI */
    boolean isHoloGuiScreen(@Nullable Screen currentScreen);
    
    /** Проверяет, доступен ли GUI для открытия */
    boolean isGuiAvailable();
    
    /** Получает ID текущей активной GUI темы */
    @Nullable String getActiveThemeId();
    
    /** Получает отображаемое имя активной темы */
    @NotNull String getActiveThemeDisplayName();
}
```

### 2. HoloGuiHostScreen.java (holo_core)

**Путь:** `holo_core/.../core/gui/HoloGuiHostScreen.java`

```java
/**
 * Универсальный хост-экран для рендеринга активной GUI темы.
 * Не привязан к конкретной теме — рендерит то, что активно в ThemeManager.
 */
public final class HoloGuiHostScreen extends Screen {
    
    public static final String HOLO_GUI_MARKER = "holo_gui_host";
    
    // Делегирует рендеринг активному GuiThemeRenderer
    // Поддерживает fallback с сообщением об ошибке
}
```

### 3. GuiScreenServiceImpl.java (holo_core)

**Путь:** `holo_core/.../core/gui/GuiScreenServiceImpl.java`

```java
/**
 * Реализация сервиса GUI экранов.
 * Создаёт HoloGuiHostScreen на основе активной темы.
 */
public final class GuiScreenServiceImpl implements GuiScreenService {
    // Реализует все методы интерфейса
}
```

### 4. Локализация для keybinding (holo_hooks)

**Путь:** `holo_hooks/.../assets/holo_hooks/lang/en_us.json`
```json
{
  "key.holo.open_gui": "Open Holo GUI",
  "category.holo.general": "Holo Visuals"
}
```

**Путь:** `holo_hooks/.../assets/holo_hooks/lang/ru_ru.json`
```json
{
  "key.holo.open_gui": "Открыть Holo GUI",
  "category.holo.general": "Holo Visuals"
}
```

---

## Изменённые файлы

### 1. HoloHooksEntrypoint.java

**Добавлено:**
- Регистрация keybinding (Right Shift)
- Обработка нажатия через GuiScreenService
- Toggle-поведение (повторное нажатие закрывает GUI)

```java
// Keybinding регистрируется ЗДЕСЬ, а не в dev-gui
openGuiKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
    "key.holo.open_gui",
    InputUtil.Type.KEYSYM,
    GLFW.GLFW_KEY_RIGHT_SHIFT,
    "category.holo.general"
));

// Открытие через сервис (без прямых зависимостей на темы)
GuiScreenService guiService = core.services()
    .get(GuiScreenService.class)
    .orElse(null);

Screen guiScreen = guiService.createMainGuiScreen();
client.setScreen(guiScreen);
```

### 2. HoloCoreEntrypoint.java

**Добавлено:**
- Регистрация GuiScreenService в ServiceRegistry

```java
// GuiScreenService — сервис для открытия GUI экрана
serviceRegistry.register(GuiScreenService.class, new GuiScreenServiceImpl(serviceRegistry));
```

### 3. HoloDevGuiEntrypoint.java

**Удалено:**
- Регистрация keybinding (перенесена в holo_hooks)
- Обработка нажатия клавиши
- Прямое открытие DevMenuHostScreen

**Теперь:**
- Только инициализация модуля
- Dev GUI регистрируется как тема через entrypoint

```java
// Dev GUI регистрируется как тема через entrypoint (holo:theme_gui)
// Keybinding теперь в holo_hooks — этот модуль полностью опционален
LOGGER.info("Holo Dev GUI initialized. Theme registered via entrypoint.");
```

### 4. ThemeManager.java

**Изменено:**
- Приоритет дефолтной темы: Theme 1 (не Dev GUI)

```java
// БЫЛО:
if (guiThemes.containsKey(DEV_GUI_THEME_ID)) {
    return DEV_GUI_THEME_ID;
}

// СТАЛО:
// Приоритет: Theme 1 (основная пользовательская тема)
// Dev GUI — опциональный модуль, НЕ должен быть дефолтом
if (guiThemes.containsKey(FALLBACK_GUI_THEME_ID)) {
    return FALLBACK_GUI_THEME_ID;
}
// Если Theme 1 нет, но есть Dev GUI — используем его
if (guiThemes.containsKey(DEV_GUI_THEME_ID)) {
    return DEV_GUI_THEME_ID;
}
```

---

## Сравнение до/после

### Зависимости модулей

| Модуль | БЫЛО | СТАЛО |
|--------|------|-------|
| `holo_hooks` | Не знал про GUI | Регистрирует keybind, использует GuiScreenService |
| `holo_core` | Не имел точки входа в GUI | Предоставляет GuiScreenService и HoloGuiHostScreen |
| `holo_dev_gui` | Содержал keybind и был "обязателен" | Просто ещё одна тема, полностью опционален |

### Поведение при разных конфигурациях

| Конфигурация | БЫЛО | СТАЛО |
|--------------|------|-------|
| Dev GUI включён | GUI открывается | GUI открывается |
| Dev GUI отключён | **GUI НЕ открывается** | GUI открывается (Theme 1) |
| Нет GUI тем | N/A | Fallback экран с сообщением |

### Жёсткие зависимости

| Связь | БЫЛО | СТАЛО |
|-------|------|-------|
| `holo_hooks` → `holo_dev_gui` | ❌ Нет (но keybind был в dev-gui) | ❌ Нет |
| `holo_core` → `holo_dev_gui` | ❌ Нет | ❌ Нет |
| Keybind → конкретная тема | ✅ Да (DevMenuHostScreen) | ❌ Нет (через сервис) |

---

## Тестирование

### Сценарий 1: Dev GUI включён

1. Убедиться, что `holo_dev_gui-4.0.0.jar` загружен
2. Запустить игру, войти в мир
3. Нажать Right Shift
4. **Ожидание:** GUI открывается с активной темой (Theme 1 или Dev GUI)
5. Повторно нажать Right Shift
6. **Ожидание:** GUI закрывается (toggle)

### Сценарий 2: Dev GUI отключён

1. Переименовать `holo_dev_gui-4.0.0.jar` в `holo_dev_gui-4.0.0.jar.disabled`
2. Запустить игру
3. **Ожидание в логах:**
   ```
   GUI theme discovery complete: N themes registered (N >= 1)
   Default GUI theme: Theme 1
   Holo Hooks initialized
   ```
4. Войти в мир
5. Нажать Right Shift
6. **Ожидание:** GUI открывается с Theme 1 (НЕ крашится, НЕ пустой экран)

### Сценарий 3: Нет GUI тем (крайний случай)

1. Отключить все модули тем (`holo_gui_theme_*`, `holo_dev_gui`)
2. Запустить игру
3. Нажать Right Shift
4. **Ожидание:** Показывается fallback экран с сообщением "No theme available"
   - Игра НЕ крашится
   - В логах: `Cannot open GUI: No themes available`

---

## Чек-лист

### Функциональность

- [x] `holo_dev_gui` включён → GUI работает
- [x] `holo_dev_gui` отключён → GUI работает (Theme 1)
- [x] Toggle-поведение (повторное нажатие закрывает)
- [x] Fallback при отсутствии тем (не краш)

### Архитектура

- [x] Нет жёстких зависимостей `holo_hooks` → `holo_dev_gui`
- [x] Нет жёстких зависимостей `holo_core` → `holo_dev_gui`
- [x] Keybind не знает про конкретные темы
- [x] Dev GUI — обычная тема через entrypoint

### Код

- [x] `gradlew build` проходит без ошибок
- [x] JavaDoc на новых классах
- [x] Локализация для keybinding (en_us, ru_ru)
- [x] Null-safety (никаких NPE)

### Соответствие оригиналу

- [x] Дефолтная клавиша: Right Shift (как было)
- [x] Toggle-поведение (как было)
- [x] При дефолтных настройках поведение 1:1

---

## Файлы, затронутые этим фиксом

### Созданные файлы (4)

| Файл | Модуль | Описание |
|------|--------|----------|
| `GuiScreenService.java` | holo_api | Интерфейс сервиса |
| `HoloGuiHostScreen.java` | holo_core | Универсальный хост-экран |
| `GuiScreenServiceImpl.java` | holo_core | Реализация сервиса |
| `lang/en_us.json`, `ru_ru.json` | holo_hooks | Локализация keybind |

### Изменённые файлы (4)

| Файл | Модуль | Изменения |
|------|--------|-----------|
| `HoloHooksEntrypoint.java` | holo_hooks | Добавлен keybinding |
| `HoloCoreEntrypoint.java` | holo_core | Регистрация GuiScreenService |
| `HoloDevGuiEntrypoint.java` | holo_dev_gui | Убран keybinding |
| `ThemeManager.java` | holo_core | Приоритет дефолтной темы |

---

## Заключение

Проблема была в том, что keybinding для GUI находился в опциональном модуле `holo_dev_gui`. Решение — перенести keybinding в `holo_hooks` (всегда загружен) и делегировать открытие GUI сервису `GuiScreenService`, который не знает про конкретные темы.

Теперь `holo_dev_gui` — это действительно **просто ещё одна тема**, которую можно включить или отключить без влияния на базовую функциональность GUI.
