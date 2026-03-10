# План: регистрация шейдеров без Fabric API (1.21.4)

> **Статус: ✅ ВЫПОЛНЕНО (4 февраля 2026 г.)**
> 
> Все шаги выполнены. Шейдеры перенесены в namespace `minecraft`, ключи синхронизированы, fallback заменён на degraded индикатор.

> Контекст: в 1.21.4 нет `CoreShaderRegistrationCallback`, поэтому шейдеры из `assets/<modid>/shaders/core/*` не подхватываются автоматически. Оригинал решает это иначе — кладёт шейдеры в `assets/minecraft/shaders/core/*` и использует ключи `minecraft:core/*`, поэтому ваниль подхватывает их без регистрации.

## ❗ Короткий ответ: «просто папку переименовать» — недостаточно
Нужно **перенести шейдеры и синхронизировать ключи**, иначе `RenderSystem.setShader(...)` продолжит возвращать `null`.

## ✅ Что делает оригинал (факт)
- Шейдеры лежат в `assets/minecraft/shaders/core/`.
- Ключи шейдеров указываются как `Identifier.of("minecraft", "core/<name>")`.

Пример (оригинал):
- `assets/minecraft/shaders/core/round.json`
- В коде: `new ShaderProgramKey(Identifier.of("minecraft", "core/round"), ...)`

## ✅ Что нужно сделать в RECODE (минимальный безопасный план)

### Шаг 1. Перенести шейдеры в namespace minecraft
Переместить ресурсы:
- Было: `holo_api/resources/assets/holo_api/shaders/core/*`
- Стало: `holo_api/resources/assets/minecraft/shaders/core/*`
- Включая `round_rect.fsh`, `round_rect.vsh`, `round_rect.json` и `include/common.glsl`.

**Важно:**
- `round_rect.json` должен ссылаться на `minecraft:core/round_rect` (vertex/fragment).
- `#include` пути в GLSL должны совпадать с реальным расположением.

### Шаг 2. Переименовать ключ в коде
В `Holo.Project.api.util.ShapeRenderer` заменить:
- `Identifier.of("holo_api", "core/round_rect")`
на
- `Identifier.of("minecraft", "core/round_rect")`

### Шаг 3. Проверить совпадение названий
Имена файлов должны совпадать с ключом:
- Ключ: `minecraft:core/round_rect`
- Файлы: `assets/minecraft/shaders/core/round_rect.json`, `round_rect.vsh`, `round_rect.fsh`

### Шаг 4. Включить Fail-fast / Degraded-индикатор (по политике)
После переноса **fallback надо заменить** на:
- **Dev/Test**: лог + маркер «MISSING: shader minecraft:core/round_rect»
- **Release**: лог + «Holo: DEGRADED (1 issues)»

Это убирает «тихий» fallback и делает проблему видимой.

## ✅ Почему это работает
Minecraft автоматически грузит шейдеры из `assets/minecraft/shaders/core` без регистрации. Это единственный стабильный путь без Fabric API в 1.21.4.

## ❗ Риски и ограничения
- Такой подход **перехватывает** namespace `minecraft`, поэтому нужно убедиться, что имена уникальны и не конфликтуют с ванилью.
- Если другой мод кладёт шейдер с тем же именем — конфликт.

## ✅ Итог
**Нет, это не просто «переименовать папку».** Нужно:
1) перенести все файлы в `assets/minecraft`,
2) синхронизировать ключ `Identifier`,
3) проверить json/glsl пути,
4) заменить «тихий» fallback на видимую деградацию.

---

## ✅ TODO ВЫПОЛНЕНО (4 февраля 2026 г.)

- [x] Перенести шейдеры в `assets/minecraft/shaders/core`. ✅
- [x] Изменить ключи в `ShapeRenderer` на `minecraft:core/round_rect`. ✅
- [x] Обновить `round_rect.json` ссылки на `minecraft:core/round_rect`. ✅
- [x] Обновить `round_rect.vsh` — `#moj_import <minecraft:common.glsl>`. ✅
- [x] Перенести `common.glsl` в `assets/minecraft/shaders/include/`. ✅
- [x] Включить fail-fast + degraded индикатор. ✅
- [x] Удалить старые шейдеры из `assets/holo_api/shaders/`. ✅
- [ ] Обновить 001__GUI_THEME_1_RECODE_PLAN.md.

---

## 📋 ЧТО БЫЛО СДЕЛАНО

### 1. Созданы шейдеры в namespace minecraft

Новые файлы:
```
holo_api/src/main/resources/assets/minecraft/shaders/
├── core/
│   ├── round_rect.json   # vertex/fragment: minecraft:core/round_rect
│   ├── round_rect.fsh    # фрагментный шейдер (1:1 с оригиналом)
│   └── round_rect.vsh    # #moj_import <minecraft:common.glsl>
└── include/
    └── common.glsl       # rdist, ralpha, rvertexcoord
```

### 2. Обновлён ShapeRenderer.java

```java
// Было:
private static final Identifier ROUND_RECT_SHADER = Identifier.of("holo_api", "core/round_rect");

// Стало:
private static final Identifier ROUND_RECT_SHADER = Identifier.of("minecraft", "core/round_rect");
```

### 3. Добавлен Fail-fast / Degraded индикатор

```java
// Rate-limited логирование (один раз)
if (!shaderErrorLogged) {
    shaderErrorLogged = true;
    degradedIssueCount++;
    LOGGER.error("[Holo DEGRADED] Shader not loaded: {} ...", ROUND_RECT_SHADER);
}

// Визуальный индикатор (ярко-розовый прямоугольник)
drawQuad(mat4, buffer, x, y, width, height, DEGRADED_INDICATOR_COLOR); // 0xFFFF00FF
```

### 4. Добавлен публичный API для degraded режима

```java
public static int getDegradedIssueCount();  // количество проблем
public static boolean isDegraded();          // есть ли проблемы
```

### 5. Удалены старые шейдеры

Удалены файлы из `assets/holo_api/shaders/`:
- `core/round_rect.json`
- `core/round_rect.fsh`
- `core/round_rect.vsh`
- `include/common.glsl`

### 6. Билд

```
BUILD SUCCESSFUL
═══════════════════════════════════════════════════════════════
 ✅ JAR файлы собраны в: BuildREADY/mods
═══════════════════════════════════════════════════════════════
```

---

## ⚠️ РИСКИ И ЗАМЕТКИ

1. **Namespace minecraft** — мы используем namespace `minecraft` для шейдеров. Если другой мод создаст `round_rect.json` с тем же путём — будет конфликт. Имя `round_rect` достаточно уникальное, но стоит это учитывать.

2. **Тестирование в игре** — необходимо запустить игру и проверить:
   - Шейдер загружается (нет розовых прямоугольников)
   - Скругление работает корректно
   - Outline и gradient работают

3. **Совместимость** — этот подход работает в 1.21.4. При обновлении версии Minecraft нужно проверить, не изменился ли механизм загрузки шейдеров.
