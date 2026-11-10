# 001 — Архитектура Kuruma

> **Статус:** `FROZEN`  
> **Основа:** `000__PROJECT_CONSTITUTION.md`  
> **Целевая платформа:** Minecraft `1.21.11`, Fabric, Java 21

---

## 1. Цель архитектуры

Сделать проект, который одновременно:

1. **Модульный** — каждый модуль можно собрать, включить, выключить и заменить.
2. **Один файл для игрока** — релиз ставится как один JAR.
3. **Безопасный** — нет циклических зависимостей, reflection, скрытых связей и дублирования.
4. **Расширяемый** — новая фича/тема добавляется без правок ядра.
5. **Проверяемый** — зависимости и bundle валидируются автоматически.

---

## 2. Слои

```text
kuruma-api          контракты, события, настройки, Feature, DTO
    ↑
kuruma-render       RenderPipeline, SDF, MSDF, blur, 3D, particles
    ↑
kuruma-core         FeatureManager, ServiceRegistry, config, themes
    ↑
kuruma-hooks        миксины и Fabric events
    ↑
kuruma-features-*   фичи
kuruma-themes-*     GUI/HUD-темы
kuruma-mainmenu     главное меню
kuruma-devtools     dev GUI и диагностика
```

Зависимости идут **только вверх**. Стрелка `A ↑ B` означает «B зависит от A».

---

## 3. Правила зависимостей

### 3.1. Разрешено

| Модуль | Может зависеть от |
|---|---|
| `kuruma-api` | Minecraft, Fabric Loader, Java |
| `kuruma-render` | `kuruma-api` |
| `kuruma-core` | `kuruma-api`, `kuruma-render` |
| `kuruma-hooks` | `kuruma-api`, `kuruma-core`, `kuruma-render` |
| `kuruma-features-*` | `kuruma-api`, `kuruma-render` |
| `kuruma-themes-*` | `kuruma-api`, `kuruma-render` |
| `kuruma-mainmenu` | `kuruma-api`, `kuruma-core`, `kuruma-render` |
| `kuruma-devtools` | `kuruma-api`, `kuruma-core`, `kuruma-render` |

### 3.2. Запрещено

- `api` → `core` / `render` / `features` / `themes`.
- `render` → `core` / `features` / `themes`.
- `features` → `core` (только через API-сервисы).
- `features` → `features`.
- `themes` → `themes`.
- Любой цикл.
- Любой `import` внутреннего класса чужого модуля.
- `Class.forName`, `getDeclaredMethod`, `.invoke()` для доступа к чужому модулю.
- Общие пакеты (`Holo.Project.api.*` в нескольких JAR).

### 3.3. Связь между модулями

Только через:

1. Fabric entrypoints (`kuruma:features`, `kuruma:theme_gui`, `kuruma:theme_hud`).
2. `ServiceRegistry` из `kuruma-api`.
3. `EventBus` из `kuruma-api`.
4. Публичные интерфейсы `kuruma-api`.

Никаких прямых вызовов чужих реализаций.

---

## 4. Состав модулей

| JAR | Обязательный | Назначение |
|---|---|---|
| `kuruma-api` | Да | Контракты, события, настройки, Feature, DTO |
| `kuruma-render` | Да | Вся графика: pipelines, SDF, MSDF, blur, 3D, particles |
| `kuruma-core` | Да | FeatureManager, ServiceRegistry, config, themes |
| `kuruma-hooks` | Да | Миксины, Fabric events |
| `kuruma-features-client` | Нет | Language, Theme, StyleSwitcher, KeyBind, FakePlayer |
| `kuruma-features-hud` | Нет | HUD draggable/static |
| `kuruma-features-world` | Нет | Fog, Bright, Light, Time, Gps |
| `kuruma-features-visuals` | Нет | BlockHighLight, ChinaHat, Hitboxes, Trails, TargetRender, JumpCircles, HandsShader |
| `kuruma-features-particles` | Нет | Ambient, HitBubbles, HitParticles, TotemParticles |
| `kuruma-features-other` | Нет | AspectRatio, EndCrystal, HandTweaks, HitSounds, KillEffect, NameProtect, Trinket, Balancer |
| `kuruma-themes-gui` | Нет | GUI Theme 1/2/3 |
| `kuruma-themes-hud` | Нет | HUD Theme 1/2 |
| `kuruma-mainmenu` | Нет | Главное меню |
| `kuruma-devtools` | Нет | Dev GUI, диагностика |

Разбиение `features-*` — стартовое. Дробить можно, если модуль остаётся независимым.

---

## 5. Контракт модуля

Каждый модуль — полноценный Fabric-мод.

### 5.1. `fabric.mod.json`

Обязательные поля:

```json
{
  "schemaVersion": 1,
  "id": "kuruma_<module>",
  "version": "${version}",
  "name": "Kuruma <Module>",
  "environment": "client",
  "license": "<SPDX>",
  "depends": {
    "fabricloader": ">=0.20.1",
    "minecraft": "~1.21.11",
    "java": ">=21",
    "kuruma_api": "*",
    "kuruma_render": "*"
  }
}
```

Правила:

- `id` уникален и совпадает с namespace ресурсов.
- `depends` отражает реальные зависимости, без «на всякий случай».
- `environment` — всегда `client`.
- Entrypoints указывают только на существующие классы.
- Ресурсы — только в `assets/<modid>/...`.

### 5.2. Entrypoints

| Ключ | Интерфейс | Назначение |
|---|---|---|
| `kuruma:features` | `FeatureProvider` | Регистрация фич |
| `kuruma:theme_gui` | `GuiThemeProvider` | Регистрация GUI-тем |
| `kuruma:theme_hud` | `HudThemeProvider` | Регистрация HUD-тем |
| `client` | `ClientModInitializer` | Инициализация модуля |

### 5.3. Внутренняя структура

```text
kuruma_<module>/
├── api/            публичные контракты (только если модуль — api)
├── internal/       реализации, не экспортируются
├── mixin/          только в kuruma-hooks
└── resources/
    └── assets/<modid>/
```

Правило: `internal` не импортируется из других модулей. Всё, что нужно снаружи, живёт в `kuruma-api`.

---

## 6. Lifecycle

Порядок инициализации:

```text
1. kuruma-api
2. kuruma-render
3. kuruma-core
   ├─ ServiceRegistry
   ├─ EventBus
   ├─ ThemeManager
   └─ FeatureManager
4. kuruma-hooks
5. themes (все)
6. features (все)
7. mainmenu / devtools
```

Правила:

- Темы регистрируются **до** фич: `StyleSwitcherFeature` применяет тему в `onRegister`.
- `FeatureManager.registerFeature()` вызывает `onRegister()`.
- `FeatureManager.enable()` вызывает `onEnable()`.
- Если фича включена по умолчанию, `onEnable()` обязан быть вызван при старте.
- `disable()` не возвращает `true`, если cleanup упал.
- `toggle()` возвращает фактическое состояние после операции.
- Ошибка фичи не роняет клиент: статус `FAILED`, лог, безопасное отключение.
- После 3 ошибок подряд фича автоматически отключается с видимым статусом.

---

## 7. Конфигурация

### 7.1. Путь

Только `FabricLoader.getInstance().getConfigDir().resolve("kuruma")`.

Запрещено:

- `System.getProperty("user.dir")`;
- `new File("holo/...")`;
- несколько независимых конфиг-систем;
- запись в CWD.

### 7.2. Формат

- JSON, версионированный (`schemaVersion`).
- Один корневой файл: `config/kuruma/client.json`.
- Позиции HUD — в том же файле, секция `hudPositions`.
- Настройки фич — по стабильным ID, не по display name.
- Module-level байнды — в `features.<id>.bind`; `-1` = не задан.
- Неизвестные ключи сохраняются или игнорируются с WARN, но не ломают загрузку.

### 7.3. Запись

- Атомарная: `temp file` → `fsync` → `move`.
- Только вне render thread.
- Debounce 1 с, автосейв не чаще 4 с.
- При ошибке — WARN/ERROR, но не потеря старого файла.

---

## 8. Миксины

- Все миксины — только в `kuruma-hooks`.
- Каждый миксин — узкий, с одной целью.
- `required: true`, `defaultRequire: 1`.
- Refmap генерирует Loom; ручной remap запрещён.
- Цели миксинов проверяются game-тестом.
- Если есть Fabric API event — использовать event, не миксин.
- Никаких `@Overwrite`, если можно `@Inject`/`@ModifyVariable`/`@WrapOperation`.
- Каждый миксин документирует: цель, зачем, что ломается при обновлении.

---

## 9. Упаковка

### 9.1. Dev-режим

В `mods/` лежат отдельные JAR всех модулей. Это позволяет менять один модуль без пересборки bundle.

### 9.2. Release-режим

Один файл:

```text
kuruma-<version>.jar
├── fabric.mod.json
└── META-INF/jars/
    ├── kuruma-api-<version>.jar
    ├── kuruma-render-<version>.jar
    ├── kuruma-core-<version>.jar
    ├── kuruma-hooks-<version>.jar
    ├── kuruma-features-hud-<version>.jar
    ├── kuruma-themes-gui-<version>.jar
    └── ...
```

Требования:

- Fabric Jar-in-Jar, не shading.
- Root-мод — только контейнер, без игровой логики.
- Каждый вложенный JAR — полноценный мод.
- `"jars": [...]` в root `fabric.mod.json`.
- Все обязательные зависимости разрешаются внутри bundle.
- Опциональные модули не ломают запуск при удалении.

### 9.3. Сборка bundle

```text
1. build всех модулей → remapJar
2. validate:
   - уникальные mod id
   - нет duplicate classes
   - нет duplicate resources
   - depends разрешаются
   - mixin configs валидны
3. copy в META-INF/jars
4. generate root fabric.mod.json
5. jar → kuruma-<version>.jar
6. smoke test на чистом клиенте
```

Сборка падает, если валидация не прошла.

### 9.4. Добавление/удаление модуля

- Список модулей — `modules.json`.
- `-Pmodules=...` или правка `modules.json`.
- `bundleJar` включает только выбранные.
- Удаление опционального модуля не требует правок core/features.
- Runtime hot-swap не поддерживается Fabric; пересборка bundle или dev-набор.

---

## 10. Тестирование

| Тип | Что проверяет |
|---|---|
| Unit | настройки, сериализация, математика, easing, parity-константы |
| Game test | запуск клиента, применение миксинов, открытие GUI, HUD, world join/leave |
| Bundle smoke | один JAR, чистый клиент, все модули загружены |
| Visual regression | golden screenshots + diff |
| Performance | frame time, draw calls, VRAM, аллокации |

CI:

- Windows + Linux.
- Java 21.
- `build`, `test`, `runClient` smoke, `bundleJar`, golden diff.
- Кэш Gradle.
- Артефакты: bundle + отчёт.

---

## 11. Уроки аудита RECODE

Эти правила взяты из реальных ошибок RECODE и обязательны для Kuruma.

1. **Keybind — в `kuruma-hooks`, не в опциональном модуле.** Иначе при удалении модуля GUI перестаёт открываться.
2. **Темы регистрируются до фич.** `StyleSwitcher` применяет тему в `onRegister`.
3. **ID темы — стабильный machine-id.** Display name (`Theme 1`) не используется как runtime-ID.
4. **Общие ассеты — в `kuruma-core`, не в `api`.** API не содержит ресурсов.
5. **Один конфиг-сервис.** Никаких `user.dir/holo`, `holo/configs`, `config/kuruma` одновременно.
6. **Опциональный модуль не обязателен для core.** Удаление модуля не должно ломать запуск.
7. **Никакого reflection для доступа к чужому модулю.** Только `ServiceRegistry`/entrypoints.
8. **Не использовать display-name как ключ конфига.** Только стабильные ID.
9. **Не тащить scaffold-модули в runtime.** Пустой модуль либо явно `[WIP]` и исключён из релиза, либо отсутствует.
10. **Проверять работу без каждого опционального модуля.** Это отдельный smoke-тест.

---

## 12. Чек-лист архитектурного ревью

- [ ] Нет циклов в зависимостях.
- [ ] Нет cross-module imports вне API.
- [ ] Нет reflection.
- [ ] Нет общих пакетов между JAR.
- [ ] `fabric.mod.json` совпадает с `build.gradle.kts`.
- [ ] Entrypoints существуют.
- [ ] Optional-модуль не обязателен для core.
- [ ] Bundle валидируется.
- [ ] Config пишется атомарно.
- [ ] Render thread не блокируется I/O.
- [ ] Все публичные API задокументированы.
- [ ] Есть ADR на любое отклонение.
