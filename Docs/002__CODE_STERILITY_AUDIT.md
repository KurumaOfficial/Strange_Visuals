# 002 CODE STERILITY AUDIT

> Дата: 2026-03-12
> Режим: re-open / in progress
> Статус: PARTIAL REFRESH VERIFIED
> Область текущего прохода: полная инвентаризация workspace + 100% чтение `holo_api` + cross-module проверка runtime surface и build wiring

---

## A) Резюме

- Проверено модулей по инвентаризации: **15**.
- Полностью прочитано на текущем проходе: **`holo_api` (106 Java + 5 resources + build.gradle.kts)** и все build/config/runtime surface файлы, влияющие на discovery/distribution.
- Build до правок: **`./gradlew.bat build` -> BUILD SUCCESSFUL**.
- Build после восстановления scaffold-модулей: **`./gradlew.bat build` -> BUILD SUCCESSFUL**.
- Актуальное продуктовое решение: scaffold-only модули `holo_features_part_3`, `holo_gui_theme_2/3`, `holo_hud_theme_2/3` **сохранены намеренно** и не считаются fix-target в этом проходе.
- Top-3 проблемы текущего refresh:
  1. **MEDIUM:** scaffold-only модули остаются в runtime/distribution surface и должны считаться осознанным product exception, а не «удалёнными».
  2. **MEDIUM:** публичный контракт `ClientConfigService` должен явно говорить, что основная система ещё не реализована, а текущая — запасная.
  3. **MEDIUM:** Dev GUI всё ещё не покрывает весь settings surface и пропускает unsupported widgets через `null` + WARN.

---

## B) Инвентаризация модулей

| Модуль | Java | Ресурсы | Java LOC | Краткое описание |
|--------|------|---------|----------|------------------|
| `holo_api` | 106 | 5 | 6842 | Публичные контракты, DTO и default settings-реализации |
| `holo_rendering` | 8 | 8 | 1367 | Рендер-утилиты, шрифты, scissors, shape/string helpers |
| `holo_core` | 25 | 259 | 5221 | Core wiring, сервисы, registry, theme/hud/gui managers |
| `holo_hooks` | 13 | 4 | 1298 | Mixins и игровые hooks |
| `holo_dev_gui` | 11 | 1 | 1498 | Dev GUI и диагностика |
| `holo_mainmenu` | 13 | 3 | 1205 | Main menu сервис и экран |
| `holo_features_part_1` | 5 | 1 | 1590 | Feature pack 1 |
| `holo_features_part_2` | 13 | 1 | 2700 | Feature pack 2 |
| `holo_features_part_3` | 1 | 1 | 21 | Placeholder feature pack |
| `holo_gui_theme_1` | 54 | 16 | 12154 | Основная production GUI theme |
| `holo_gui_theme_2` | 1 | 1 | 26 | Placeholder GUI theme pack |
| `holo_gui_theme_3` | 1 | 1 | 26 | Placeholder GUI theme pack |
| `holo_hud_theme_1` | 11 | 1 | 1960 | Основная production HUD theme |
| `holo_hud_theme_2` | 1 | 1 | 26 | Placeholder HUD theme pack |
| `holo_hud_theme_3` | 1 | 1 | 26 | Placeholder HUD theme pack |

---

## C) Findings

| # | Severity | Модуль | Файл:Строка | Описание | Доказательство | Рекомендация | Статус |
|---|----------|--------|-------------|----------|----------------|-------------|--------|
| 1 | MEDIUM | workspace/docs | `settings.gradle.kts`, `Docs/Fix/000__ARCH_AUDIT_PROGRESS.md`, `Docs/Recode_Progres/001__GUI_THEME_1_RECODE_PLAN.md` | Scaffold-only модули были ранее ошибочно задекларированы как «удалённые» | HEAD содержит `holo_features_part_3`, `holo_gui_theme_2/3`, `holo_hud_theme_2/3`; документы синхронизированы с этим решением | Держать docs согласованными с фактическим runtime surface | FIXED |
| 2 | MEDIUM | `holo_api` | `src/modules/holo_api/src/main/java/Holo/Project/api/config/ClientConfigService.java:4-12` | Javadoc должен явно описывать fallback/backup реализацию | По требованию пользователя основной config-system считается ещё не реализованным; текущая `holo_core`-реализация — запасная | Сохранить формулировку про backup implementation | FIXED |
| 3 | MEDIUM | `holo_dev_gui` | `src/modules/holo_dev_gui/src/main/java/Holo/Project/devgui/widget/SettingWidgetFactory.java:31-47`, `src/modules/holo_dev_gui/src/main/java/Holo/Project/devgui/widget/FeatureSettingsPanel.java:79-89` | Dev GUI пропускает неподдержанные типы настроек через `null` + WARN | `SettingWidgetFactory` поддерживает только Boolean/Value/Select; `FeatureSettingsPanel` логирует skip unsupported setting | Закрыть покрытие остальных setting-типов или зафиксировать как TECH_DEBT | FOUND |

---

## D) Граф зависимостей

```text
holo_api <- holo_rendering
holo_api <- holo_core
holo_rendering <- holo_core
holo_api <- holo_dev_gui
holo_rendering <- holo_dev_gui
holo_api <- holo_mainmenu
holo_core <- holo_mainmenu
holo_rendering <- holo_mainmenu
holo_api <- holo_features_part_1
holo_rendering <- holo_features_part_1
holo_api <- holo_features_part_2
holo_rendering <- holo_features_part_2
holo_api <- holo_features_part_3
holo_rendering <- holo_features_part_3
holo_api <- holo_gui_theme_1
holo_rendering <- holo_gui_theme_1
holo_api <- holo_gui_theme_2
holo_rendering <- holo_gui_theme_2
holo_api <- holo_gui_theme_3
holo_rendering <- holo_gui_theme_3
holo_api <- holo_hud_theme_1
holo_rendering <- holo_hud_theme_1
holo_api <- holo_hud_theme_2
holo_rendering <- holo_hud_theme_2
holo_api <- holo_hud_theme_3
holo_rendering <- holo_hud_theme_3
holo_api <- holo_hooks
holo_core <- holo_hooks
holo_rendering <- holo_hooks
```

---

## E) Исправления

- `settings.gradle.kts`
  - Scaffold-only модули восстановлены в multi-project по явному решению пользователя.
- `src/modules/holo_api/src/main/java/Holo/Project/api/config/ClientConfigService.java`
  - Возвращена формулировка, что основная система ещё не реализована, а текущая реализация — запасная.
- `Docs/Fix/000__ARCH_AUDIT_PROGRESS.md`
  - Re-open section синхронизирован с сохранением scaffold-модулей.
- `Docs/Recode_Progres/001__GUI_THEME_1_RECODE_PLAN.md`
  - Refresh 2026-03-12 обновлён под product decision.
- `Docs/002__CODE_STERILITY_AUDIT.md`
  - Отчёт переписан под актуальное состояние после восстановления scaffold-модулей.

---

## F) Итоговый статус

| Категория | Total | Fixed | Remaining | Blocked |
|-----------|-------|-------|-----------|---------|
| Scaffold / product-decision drift | 1 | 1 | 0 | 0 |
| Public API doc drift | 1 | 1 | 0 | 0 |
| Dev GUI TECH_DEBT | 1 | 0 | 1 | 0 |

---

## G) Что дальше

- Продолжить полный line-by-line sterility pass для `holo_core`, `holo_gui_theme_1`, `holo_hooks`, `holo_hud_theme_1`, `holo_features_part_1/2`.
- Все дальнейшие findings по scaffold-only модулям рассматривать только как `product exception`, пока не будет отдельного решения их убирать.
