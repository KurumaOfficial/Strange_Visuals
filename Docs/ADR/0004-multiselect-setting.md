# ADR 0004 — MultiSelect setting type

> **Статус:** `ACCEPTED` — implementation decision, 2026-11-07.<br>
> **Связано:** `000__PROJECT_CONSTITUTION.md`, `001__ARCHITECTURE.md`,
> `PARITY_MATRIX.md` (`INFRA-11`, `F019`).

---

## 1. Контекст

Soup HUD modules use `MultiSelectSetting` for component lists: Watermark has `clientinfo`
(`Icon`, `Client Name`, `Role`, `User`) and `systeminfo` (`FPS`, `Server IP`, `Ping`, `Memory`,
`CPU`). Kuruma's settings DSL only had boolean, numeric, string, enum, color and multi-color
types. Encoding these settings as booleans would change the setting type and break the parity
contract in `002__VISUAL_PARITY.md`.

## 2. Решение

Add a first-class `SettingType.MULTI_SELECT` with:

- `MultiSelect<E extends Enum<E>>` — immutable ordered selected subset plus the full option list;
- `MultiSelectSetting<E>` — validation that every selected value belongs to the declared option
  subset;
- JSON persistence as a string array of enum names;
- Theme 1 GUI row with a checkbox dropdown;
- debug API `set_setting` support;
- no schema bump: the field is additive and old configs load without it, new configs remain
  readable by the previous schema version (unknown setting keys are preserved).

## 3. Альтернативы

| Вариант | Плюсы | Минусы | Решение |
|---|---|---|---|
| N boolean settings per component | Нет API changes | Меняет тип Soup-настройки, ломает `Settings`/GUI parity, дублирует UI | Отклонено |
| Bitmask integer | Компактно | Непрозрачный конфиг, нет typed options, меняет тип | Отклонено |
| Comma-separated string | Без API changes | Нет валидации, нет options metadata, хрупкий парсинг | Отклонено |
| `MULTI_SELECT` enum set | Типобезопасно, стабильный JSON, GUI может показать options | Новый тип в API/конфиге/GUI | Принято |

## 4. Влияние

- **Визуал:** только новые настройки `F019`; дефолтный кадр не меняется (`clientinfo=[]`,
  `systeminfo=[FPS]`).
- **Производительность:** render path не использует multi-select напрямую; Watermark проверяет
  `contains` по `EnumSet` без аллокаций. GUI строит option metadata один раз при создании строки.
- **Лицензии:** новых внешних зависимостей нет.
- **Совместимость:** `schemaVersion` остаётся `1`; старые файлы без полей получают дефолты,
  неизвестные ключи сохраняются. Изменение `FROZEN`-документов не требуется.

## 5. Подпись

- [x] Реализовано в `kuruma-api`, `kuruma-core`, `kuruma-themes-gui`, `kuruma-devtools`.
- [ ] Владелец подтверждает тип настройки в рамках приёмки `F019`.
