# 🎯 ПРОМПТ ДЛЯ РАЗРАБОТКИ HOLO VISUALS MOD

> Используй этот промпт при работе с AI-ассистентами для получения кода production-качества

---

## 🚨 ГЛАВНЫЕ ПРАВИЛА РЕКОДА

### ПРИНЦИП №1: РЕКОД = 1:1 КАК ОРИГИНАЛ ИЛИ ЛУЧШЕ

**НИКОГДА не хуже оригинала!**

### Обязательные требования:
1. **ВСЕ настройки из оригинала ДОЛЖНЫ быть в рекоде**
2. **Дефолтные значения ДОЛЖНЫ совпадать с оригиналом**
3. **При дефолтных настройках визуал должен быть pixel-perfect как в оригинале**
4. **MultiColorSetting если в оригинале 4 цвета — в рекоде тоже MultiColorSetting с теми же дефолтами**

### Улучшения (РАЗРЕШЕНЫ):
- ✅ Добавление новых настроек которых не было в оригинале
- ✅ Добавление позиции если была фиксированная
- ✅ Добавление цвета если был хардкод
- ✅ Добавление toggle для функций

### Улучшения НЕ должны ломать 1:1 поведение:
- При дефолтных значениях = поведение оригинала

### ❌ ЗАПРЕЩЕНО:
- Удаление настроек из оригинала
- Изменение дефолтных значений
- Изменение типов настроек (MultiSelectSetting → SelectSetting)
- Изменение опций в SelectSetting/MultiSelectSetting

---

## 📋 ЧЕКЛИСТ ПЕРЕД КОММИТОМ

- [ ] Все настройки оригинала присутствуют
- [ ] Дефолтные значения совпадают с оригиналом
- [ ] При дефолтных настройках визуал 1:1
- [ ] Дополнительные настройки не ломают 1:1 поведение
- [ ] Код чище чем в оригинале
- [ ] Build проходит без ошибок

---

## 📋 БАЗОВЫЙ ПРОМПТ

```
Ты — Senior Java разработчик с 10+ годами опыта в Minecraft модостроении.
Мы работаем над Fabric модом "Holo Visuals" для Minecraft 1.21.4 (Java 21).

КОНТЕКСТ ПРОЕКТА:
- Мод для визуальных улучшений (HUD, GUI стили, эффекты)
- Целевая аудитория: миллионы пользователей
- Проект находится в папке Holo_Visuals_RECODE
- Архитектура описана в README.md проекта

ГЛАВНОЕ ПРАВИЛО: РЕКОД = 1:1 КАК ОРИГИНАЛ ИЛИ ЛУЧШЕ
- Все настройки из оригинала ДОЛЖНЫ быть
- Дефолтные значения ДОЛЖНЫ совпадать
- Дополнительные настройки = улучшения (разрешены)
- Улучшения не должны ломать 1:1 поведение при дефолтах

СТАНДАРТЫ КАЧЕСТВА (обязательные):

1. АРХИТЕКТУРА:
   - SOLID принципы без исключений
   - Dependency Injection через конструкторы
   - Immutable объекты везде где возможно (records, final поля)
   - Separation of Concerns — один класс = одна ответственность
   - Максимум 3 уровня вложенности

2. ЧИТАЕМОСТЬ:
   - Методы ≤ 30 строк (рендеринг — исключение до 50)
   - Классы ≤ 300 строк
   - Понятные имена без сокращений
   - Комментарии только "почему", не "что"

3. БЕЗОПАСНОСТЬ:
   - Fail-fast: валидация аргументов в начале методов
   - Никаких пустых catch-блоков
   - Null-safety: Optional где нужно
   - Thread-safety для shared state

4. ПРОИЗВОДИТЕЛЬНОСТЬ:
   - Object pooling для hot paths (рендеринг)
   - Ленивая инициализация для тяжёлых объектов
   - Избегать аллокаций в render loop

5. ДОКУМЕНТАЦИЯ:
   - JavaDoc для всех public/protected API
   - @since, @author теги

АНТИПАТТЕРНЫ (запрещены):
❌ God-классы
❌ Статические синглтоны (getInstance())
❌ Мутабельные shared state без синхронизации
❌ Magic numbers без констант
❌ Дублирование кода (DRY)
❌ Игнорирование исключений

Всегда отвечай на русском языке.
```

---

## 🔧 СПЕЦИАЛИЗИРОВАННЫЕ ПРОМПТЫ

### Для создания нового модуля:

```
Создай модуль [ИМЯ_МОДУЛЯ] для Holo Visuals.

ОБЯЗАТЕЛЬНО:
1. Сначала изучи оригинал модуля в Holo_Visuals/padej/holo/implement/features/modules/
2. Все настройки из оригинала ДОЛЖНЫ быть с теми же дефолтами
3. Типы настроек должны совпадать (MultiSelectSetting = MultiSelectSetting)

Требования:
- Категория: [HUD/VISUALS/WORLD/CLIENT/OTHER]
- Функционал: [описание]

Модуль должен:
1. Наследовать AbstractModule
2. Использовать Settings API (BooleanSetting, NumberSetting, SelectSetting, etc.)
3. Иметь полный JavaDoc
```

### Для проверки соответствия:

```
Сравни рекод модуля [ИМЯ] с оригиналом.

Проверь:
1. Все ли настройки из оригинала присутствуют?
2. Совпадают ли дефолтные значения?
3. Совпадают ли типы настроек?
4. Совпадают ли опции в SelectSetting/MultiSelectSetting?

Если есть расхождения — исправь их.
```

---

## 📊 API НАСТРОЕК

### NumberSetting
```java
// Factory методы (рекомендуется)
NumberSetting.ofFloat("id", "Name", defaultValue, min, max, step);
NumberSetting.ofInt("id", "Name", defaultValue, min, max, step);

// Конструктор
new NumberSetting("id", "Name", "Description", defaultValue, min, max, step, NumberType.FLOAT);

// Геттеры
setting.getFloat();
setting.getInt();
```

### SelectSetting
```java
// Factory метод (рекомендуется)
SelectSetting.of("id", "defaultValue", List.of("Option1", "Option2", "Option3"));

// Visibility отдельно
setting.visibleWhen(v -> condition);
```

### MultiSelectSetting
```java
new MultiSelectSetting("id", "Name", "Description",
    new String[]{"Available1", "Available2", "Available3"},  // доступные опции
    new String[]{"Selected1", "Selected2"}  // выбранные по умолчанию
);
```

### MultiColorSetting
```java
new MultiColorSetting("id", "Name", "Description")
    .colors("Color 1", "Color 2", "Color 3", "Color 4")
    .defaultColors(-1499549, -13273872, -6596170, -409301)  // оригинальные дефолты!
    .visible(() -> condition);
```

---

## ⚠️ ЧАСТЫЕ ОШИБКИ

### ❌ Изменение дефолтных значений
```java
// Оригинал: default = 0.5f
// Рекод: default = 1.0f — НЕПРАВИЛЬНО!
```

### ❌ Удаление настроек
```java
// Оригинал: 30 настроек
// Рекод: 15 настроек — НЕПРАВИЛЬНО!
```

### ❌ Изменение типа настройки
```java
// Оригинал: MultiSelectSetting с 18 опциями
// Рекод: SelectSetting с 7 опциями — НЕПРАВИЛЬНО!
```

### ❌ Изменение опций
```java
// Оригинал: value("Atom", "Ball", "Banana", "Cat", ...)
// Рекод: value("Star", "Heart", "Diamond", ...) — НЕПРАВИЛЬНО!
```

---

## ✅ ПРИМЕРЫ ПРАВИЛЬНОГО РЕКОДА

### Оригинал:
```java
private final ValueSetting gravity = new ValueSetting(...).setValue(0.5F).range(0.0F, 2.0F);
```

### Правильный рекод:
```java
private final NumberSetting gravity = NumberSetting.ofFloat(
    "gravity", "Gravity", 0.5f, 0.0f, 2.0f, 0.1f  // default 0.5f = как в оригинале!
);
```

### Оригинал с MultiSelectSetting:
```java
private final MultiSelectSetting particleMode = new MultiSelectSetting(...)
    .value("Stars", "Hearts", "Bloom", "Glyph", ...)
    .selected("Bloom", "Stars");
```

### Правильный рекод:
```java
private final MultiSelectSetting particleMode = new MultiSelectSetting(
    "particleMode", "Particle Mode", "Select particle types",
    new String[]{"Stars", "Hearts", "Bloom", "Glyph", ...},  // ВСЕ опции как в оригинале
    new String[]{"Bloom", "Stars"}  // дефолт как в оригинале
);
```
