# Holo Visuals RECODE

Короткий входной документ для репозитория. Здесь только то, что нужно, чтобы быстро понять структуру проекта и открыть правильную документацию.

## Что это

`Holo Visuals RECODE` — Fabric-мод для Minecraft `1.21.4` на `Java 21`.
Проект собран как multi-module workspace: API, rendering, core runtime, hooks, feature packs, GUI/HUD themes.

Главный принцип проекта:

- поведение и дефолты должны быть `1:1` с оригиналом там, где это заявлено;
- архитектура и качество кода должны быть чище оригинала;
- новые модули не должны ломать модульность и скрывать зависимости.

## Карта модулей

| Модуль | Назначение | Статус |
|---|---|---|
| `holo_api` | Публичные контракты, DTO, settings DSL, entrypoint interfaces | active |
| `holo_rendering` | Render-утилиты и низкоуровневый drawing layer | active |
| `holo_core` | Runtime-ядро: services, feature manager, diagnostics, config wiring | active |
| `holo_hooks` | Все mixin-инъекции в Minecraft | active |
| `holo_dev_gui` | Диагностический dev GUI | active |
| `holo_mainmenu` | Main menu surface | active |
| `holo_features_part_1` | Feature pack 1 | active |
| `holo_features_part_2` | Feature pack 2 | active |
| `holo_features_part_3` | Feature pack 3 | WIP placeholder |
| `holo_gui_theme_1` | Основная GUI theme | active |
| `holo_gui_theme_2` | GUI theme 2 | WIP placeholder |
| `holo_gui_theme_3` | GUI theme 3 | WIP placeholder |
| `holo_hud_theme_1` | Основная HUD theme | active |
| `holo_hud_theme_2` | HUD theme 2 | WIP placeholder |
| `holo_hud_theme_3` | HUD theme 3 | WIP placeholder |

## Правила зависимостей

- `holo_api` не зависит от runtime-модулей.
- `holo_rendering` — отдельный низкий слой, не место для feature-логики.
- `holo_core` — базовый runtime-столп, но не независимый: он опирается на `holo_api` и `holo_rendering`.
- `holo_hooks` — единственное место для mixins и прямых инъекций в игру.
- feature/theme/dev GUI/main menu не должны иметь прямых зависимостей друг на друга.
- взаимодействие между модулями идёт через `holo_api` contracts и зарегистрированные services/providers.

Есть 2 уровня:

- **4 базовых столпа:** `holo_api`, `holo_rendering`, `holo_core`, `holo_hooks`
- **заменяемые модульные consumer-модули:** features, themes, dev GUI, main menu

Важно: `столп` здесь означает не "модуль без зависимостей", а "обязательная часть базовой платформы".  
То есть `holo_core` остаётся столпом, хотя и зависит от нижних слоёв.

Визуальная карта зависимостей:

```text
╔═════════════════════════════════════════════════════════════════════════════╗
║  ◈  HOLO VISUALS RECODE  ──  MODULE DEPENDENCY MAP  ──  v4.0.0              ║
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
║  │                   ┌────────────▼────────────┐                       │    ║
║  │                   │       holo_hooks        │  ★ mixins only ★     │    ║
║  │                   │                         │  no direct logic      │    ║
║  │                   └─────────────────────────┘                       │    ║
║  └────────────────────────────────────────────────────────────────────┘     ║
║                                                                             ║
║  ┌─── CONSUMERS  (минимум: holo_api + holo_rendering; при runtime       │    ║
║  │                 необходимости также holo_core) ─────────────────────┐    ║
║  │                                                                     │    ║
║  │   ┌──────────────────┐      ┌───────────────────┐                   │    ║
║  │   │   holo_dev_gui   │      │   holo_mainmenu   │                   │    ║
║  │   └──────────────────┘      └───────────────────┘                   │    ║
║  │                                                                     │    ║
║  │   ┌── FEATURES ──────────────────────────────────────────────────┐  │    ║
║  │   │  holo_features_part_1  ▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓  [✅ active]        │  │    ║
║  │   │  holo_features_part_2  ▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓  [✅ active]        │  │    ║
║  │   │  holo_features_part_3  ░░░░░░░░░░░░░░░░░  [🔧 wip]           │  │    ║
║  │   └──────────────────────────────────────────────────────────────┘   │   ║
║  │                                                                      │   ║
║  │   ┌── GUI THEMES ───────────────────┐  ┌── HUD THEMES ─────────────┐ │   ║
║  │   │  holo_gui_theme_1  ▓  [✅]     │  │  holo_hud_theme_1  ▓ [✅] │ │   ║
║  │   │  holo_gui_theme_2  ░  [🔧]     │  │  holo_hud_theme_2  ░ [🔧] │ │   ║
║  │   │  holo_gui_theme_3  ░  [🔧]     │  │  holo_hud_theme_3  ░ [🔧] │ │   ║
║  │   └─────────────────────────────────┘  └───────────────────────────┘ │   ║
║  │                                                                      │   ║
║  │   ▓ задеплоено и активно     ░ в разработке / scaffold               │   ║
║  └───────────────────────────────────────────────────────────────────── ┘   ║
║                                                                             ║
╚═════════════════════════════════════════════════════════════════════════════╝
```

## Что считать нормой

- `WIP/scaffold` модули допустимы, если они честно помечены как placeholder и не маскируются под готовый production surface.
- Silent fallback, скрытые зависимости между модулями, dead code и interface-only contract без реального потребителя считаются проблемой.
- Общие runtime-контракты живут в `holo_api`, а не в feature/theme пакетах.

## Быстрые команды

```bash
./gradlew build
./gradlew runClient
./gradlew :holo_core:build
```

На Windows:

```powershell
.\gradlew.bat build
.\gradlew.bat runClient
```

## Какие документы открывать

- [000__STERILITY_AUDIT_BRIEF.md](/c:/Users/gameg/Desktop/Holo_Project/Holo_Visuals_RECODE/Docs/000__STERILITY_AUDIT_BRIEF.md) — короткий итог аудита: что было сломано и что исправлено.
- [002__CODE_STERILITY_AUDIT.md](/c:/Users/gameg/Desktop/Holo_Project/Holo_Visuals_RECODE/Docs/002__CODE_STERILITY_AUDIT.md) — полный аудит кода по модулям и findings.
- [000__ARCH_AUDIT_PROGRESS.md](/c:/Users/gameg/Desktop/Holo_Project/Holo_Visuals_RECODE/Docs/Fix/000__ARCH_AUDIT_PROGRESS.md) — архитектурные фиксы и прогресс.
- [001__GUI_THEME_1_RECODE_PLAN.md](/c:/Users/gameg/Desktop/Holo_Project/Holo_Visuals_RECODE/Docs/Recode_Progres/001__GUI_THEME_1_RECODE_PLAN.md) — основной прогресс по GUI Theme 1.
- [002__FEATURE_TRANSFER_REGISTRY.md](/c:/Users/gameg/Desktop/Holo_Project/Holo_Visuals_RECODE/Docs/Recode_Progres/002__FEATURE_TRANSFER_REGISTRY.md) — статус переноса feature parity.
- [FILE_CHECKLIST.md](/c:/Users/gameg/Desktop/Holo_Project/Holo_Visuals_RECODE/Docs/FILE_CHECKLIST.md) — инвентаризация файлов.
