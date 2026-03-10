# STERILITY AUDIT EXPLAINED

> Дата: 2026-03-09  
> Статус: COMPLETE  
> Формат: человеческое объяснение без audit-таблиц  
> Детальный доказательный отчёт: `002__CODE_STERILITY_AUDIT.md`

---

## 1. Что это за документ

Этот файл нужен для нормального чтения человеком.

`002__CODE_STERILITY_AUDIT.md` содержит полный формальный аудит: инвентаризацию, findings, severity, строки, доказательства и статусы.

Этот файл отвечает на другой вопрос:

- что именно было почищено;
- почему это считалось проблемой;
- как именно проблема была закрыта;
- что теперь считается завершённым;
- что осталось уже не как sterility-bug, а как отдельный технический риск или warning.

---

## 2. Короткий итог

Sterility-аудит по active workspace завершён.

Что это означает на практике:

- все модули проекта были дочитаны и переинвентаризированы;
- мёртвый код, ghost-surface и scaffold-only модули убраны из runtime/distribution;
- критичные расхождения между GUI, API, metadata и runtime закрыты;
- тихие fallback-пути либо удалены, либо сделаны явно наблюдаемыми;
- `gradlew.bat build` проходит успешно;
- в основном audit-доке больше нет открытых findings со статусом `FOUND`.

---

## 3. Главные проблемы, которые были закрыты

### 3.1 GUI больше не обходит runtime lifecycle

Одна из самых опасных проблем была в GUI Theme 1.

Раньше GUI мог менять `enabled` напрямую через `BooleanSetting`, минуя `FeatureManagerService`.

Почему это плохо:

- GUI показывал одно состояние;
- lifecycle feature мог остаться в другом состоянии;
- runtime-кэш и side effects включения/выключения могли не выполниться.

Что сделано:

- весь toggle-path переведён на `FeatureManagerService`;
- ручная мутация `enabled` из карточек/clipboard-пути убрана;
- при отсутствии сервиса добавлена видимая деградация вместо тихого поведения.

Итог:

- GUI и runtime теперь используют один canonical путь включения/выключения feature.

---

### 3.2 Конфиг-система больше не притворяется рабочей

Раньше `ClientConfigService` выглядел как реальный persistence-service, но часть операций была stub/fallback.

Почему это плохо:

- UI создавал ложное ощущение, что конфиги сохраняются честно;
- API обещал больше, чем реально делал runtime;
- это был классический contract drift.

Что сделано:

- `ClientConfigServiceImpl` переведён на реальный file-based JSON persistence;
- сохранение/загрузка enabled-state и settings синхронизированы с runtime;
- удалён мёртвый контракт `setActiveConfig()`;
- `autoSave()` больше не обновляет timestamp без реального сохранения.

Итог:

- GUI, API и core теперь говорят об одной и той же конфиг-системе.

---

### 3.3 Potions HUD больше не живёт в half-recode состоянии

Раньше `PotionsHudRenderer` частично жил на жёстких дефолтах и прямом чтении live-state игрока.

Отдельно оставался parity-gap: enter/exit анимации зелий не были доведены до честного feature-owned состояния.

Что сделано:

- введён `PotionsHudEntry` как immutable render DTO;
- введён `PotionsHudState` как сервисный snapshot-контракт;
- `PotionsFeature` теперь владеет animation state зелий;
- renderer больше не читает основной state напрямую, а рендерит уже подготовленный snapshot.

Итог:

- закрыт parity-gap;
- feature владеет логикой состояния;
- renderer только отображает.

Это правильный паттерн и для других HUD/GUI bridge-сценариев.

---

### 3.4 `holo_rendering` доведён до честного модуля

После split-а часть проекта уже реально зависела от `holo_rendering`, но metadata и ресурсы отставали.

Проблем было две.

Первая:

- consumer-модули компилировались против `holo_rendering`,
- но не объявляли его в `fabric.mod.json`.

Вторая:

- в `holo_rendering` лежали мёртвые font-atlas PNG/JSON;
- лежали legacy font binaries, которые runtime уже не использовал;
- Javadoc и metadata частично описывали старую схему split-а.

Что сделано:

- `fabric.mod.json` во всех active consumer-модулях синхронизирован с реальной зависимостью на `holo_rendering`;
- из production surface удалены недостижимые font-atlas и binary-дубликаты;
- комментарии и Javadoc в `holo_rendering` приведены к фактическому контракту.

Итог:

- module metadata соответствует реальному classpath;
- resource surface больше не засорён мёртвым наследием от старой реализации.

---

### 3.5 Убраны scaffold-only модули

Часть модулей существовала как placeholder surface без реальной пользы:

- `holo_features_part_3`
- `holo_gui_theme_2`
- `holo_gui_theme_3`
- `holo_hud_theme_2`
- `holo_hud_theme_3`

Почему это плохо:

- новый разработчик видел лишнюю поверхность;
- некоторые placeholder-темы могли публиковаться как рабочие;
- часть из них ломала runtime semantics уже одним фактом выбора.

Что сделано:

- модули убраны из `settings.gradle.kts`;
- убраны из source/runtime/distribution surface;
- в active workspace оставлены только реально живые production-модули.

Итог:

- проект стал меньше;
- архитектурная карта стала честнее;
- runtime surface перестал содержать декоративные пустышки.

---

### 3.6 Hooks и loading/mainmenu paths выровнены

До cleanup в loading/mainmenu части было несколько старых пересекающихся путей.

Что сделано:

- mixin-слой очищен до interception/gatekeeping роли;
- visual/presentation логика вынесена в renderer-классы;
- stale loading-screen ветки удалены;
- nullable/dead API contracts по main menu убраны;
- fallback-пути получили one-shot telemetry вместо тихих возвратов.

Итог:

- hooks снова делают то, что и должны делать;
- presentation-логика не размазана по mixin-классам;
- деградация стала наблюдаемой.

---

## 4. Что именно НЕ делалось

В рамках этого прохода не делались произвольные новые фичи.

Цель была не “написать что-то ещё”, а:

- удалить мёртвое;
- закрыть ложные контракты;
- убрать дублирование;
- довести существующий код до честного runtime состояния.

Если код был некрасивый, но реально живой, он не удалялся вслепую.
Он либо рефакторился безопасно, либо фиксировался как осознанный remaining risk.

---

## 5. Как это проверялось

После блоков правок проект пересобирался.

Финальный результат:

```text
gradlew.bat build -> BUILD SUCCESSFUL
```

Дополнительно проверялось:

- что в основном audit-доке нет `FOUND`;
- что active modules и metadata синхронизированы;
- что `BuildREADY/mods` содержит только актуальный набор JAR;
- что отчёты и прогресс-доки отражают фактическое состояние кода.

---

## 6. Что теперь считается завершённым

Завершённым считается именно блок code sterility.

Это значит:

- открытых CRITICAL/HIGH/MEDIUM findings в audit-доке больше нет;
- codebase очищен от основных layering artifacts;
- architecture drift между API, GUI, hooks, metadata и runtime закрыт;
- новые разработчики больше не должны натыкаться на старые placeholder-surface как на “рабочую часть проекта”.

---

## 7. Что осталось после аудита

Остались не findings sterility-аудита, а отдельные технические хвосты:

- compile warning `this-escape` в `AbstractFeatureSettings`;
- deprecated `Runtime.exec` в `ThemeFeature`;
- ownership shared shader-assets `round_rect`, которые пока поставляются через `holo_api`.

Это уже не состояние “грязного проекта”.
Это отдельные точечные технические вопросы.

---

## 8. Какие документы теперь читать

Если нужен быстрый вход:

1. Этот файл: `004__STERILITY_AUDIT_EXPLAINED.md`
2. Детальный формальный отчёт: `002__CODE_STERILITY_AUDIT.md`
3. Архитектурный прогресс: `Docs/Fix/000__ARCH_AUDIT_PROGRESS.md`

Если нужен ответ на вопрос “почему конкретная строка была признана проблемой”, смотреть нужно именно `002__CODE_STERILITY_AUDIT.md`.

---

## 9. Финальная формулировка

На конец этого прохода проект приведён в состояние, где:

- активная модульная поверхность честная;
- runtime-пути согласованы с GUI/API/metadata;
- мёртвый и placeholder-код убран из production surface;
- ключевые контракты больше не врут;
- проект можно читать как рабочую систему, а не как слой старых переписываний.
