# PARITY_CONSTANTS — реестр визуальных констант

> **Статус:** `ACTIVE`  
> **Назначение:** фиксировать каждую не-цветовую константу, перенесённую из Soup для 1:1.  
> **Правило:** без записи здесь константа считается нарушением R2/R3.

---

## 1. Политика

Разрешено переносить только:

- цвета;
- геометрию, без которой 1:1 физически невозможен;
- тайминги и easing;
- публичные имена и дефолты настроек.

Каждая константа должна иметь:

- источник в Soup (файл/класс/скриншот);
- причину, почему без неё нельзя 1:1;
- статус проверки.

Статусы:

- `VERIFIED` — подтверждено в Soup и golden screenshot.
- `CANDIDATE` — взято из аудита, требует проверки.
- `REJECTED` — не используется.

---

## 2. GUI Theme 1

| ID | Константа | Значение | Источник | Использование | Почему нужна | Статус |
|---|---|---|---|---|---|---|
| GUI-001 | `MENU_WIDTH` | 322 | AUDIT-RECODE | GUI Theme 1 | Ширина окна | `CANDIDATE` |
| GUI-002 | `MENU_HEIGHT` | 233 | AUDIT-RECODE | GUI Theme 1 | Высота окна | `CANDIDATE` |
| GUI-003 | `HEADER_HEIGHT` | 25 | AUDIT-RECODE | GUI Theme 1 | Drag-зона | `CANDIDATE` |
| GUI-004 | `OPEN_ANIMATION_MS` | 200 | AUDIT-RECODE | GUI Theme 1 | Анимация открытия | `CANDIDATE` |
| GUI-005 | `SLIDER_WIDTH` | 45 | AUDIT-RECODE | Slider | Ширина трека | `CANDIDATE` |
| GUI-006 | `SLIDER_THUMB` | 6 | AUDIT-RECODE | Slider | Размер бегунка | `CANDIDATE` |
| GUI-007 | `CHECKBOX_SIZE` | 8 | AUDIT-RECODE | Checkbox | Размер чекбокса | `CANDIDATE` |
| GUI-008 | `COLOR_PREVIEW` | 7 | AUDIT-RECODE | Color | Превью цвета | `CANDIDATE` |
| GUI-009 | `COLOR_WINDOW_W` | 150 | AUDIT-RECODE | ColorWindow | Ширина окна | `CANDIDATE` |
| GUI-010 | `COLOR_WINDOW_H` | 165 | AUDIT-RECODE | ColorWindow | Высота окна | `CANDIDATE` |
| GUI-011 | `GROUP_WINDOW_W` | 137 | AUDIT-RECODE | GroupWindow | Ширина окна | `CANDIDATE` |
| GUI-012 | `GROUP_WINDOW_MAX_H` | 200 | AUDIT-RECODE | GroupWindow | Макс. высота | `CANDIDATE` |
| GUI-013 | `FONT_ATLAS_SCALE` | 2 | NEW | Text | Плотность pre-baked атласа | `CANDIDATE` |

`GUI-001..010` are implemented in `Theme1Screen`/`SettingRow`/`ColorPickerWindow`; they remain
`CANDIDATE` until the golden diff against Soup is available. The color window uses the Soup
`150x165` size but a temporary RGBA channel editor instead of the Soup HSV square. `GUI-011..012`
are pending the group window.

---

## 3. HUD

| ID | Константа | Значение | Источник | Использование | Почему нужна | Статус |
|---|---|---|---|---|---|---|
| HUD-001 | `HOTBAR_SLOT_STEP` | 20 | AUDIT-RECODE | HotBar | Шаг слотов | `CANDIDATE` |
| HUD-002 | `HOTBAR_WIDTH` | 182 | AUDIT-RECODE | HotBar | Ширина хотбара | `CANDIDATE` |
| HUD-003 | `ARMOR_ELEMENT_WIDTH` | 82 | AUDIT-RECODE | Armor | Ширина элемента | `CANDIDATE` |
| HUD-004 | `ARMOR_ELEMENT_HEIGHT` | 22 | AUDIT-RECODE | Armor | Высота элемента | `CANDIDATE` |
| HUD-005 | `WATERMARK_FONT` | 15 | AUDIT-RECODE | Watermark | Размер шрифта | `CANDIDATE` |
| HUD-006 | `MODULESLIST_FONT` | 15 | AUDIT-RECODE | ModulesList | Размер шрифта | `CANDIDATE` |
| HUD-007 | `NOTIFICATIONS_MAX` | 12 | AUDIT-RECODE | Notifications | Лимит | `CANDIDATE` |
| HUD-008 | `TARGETHUD_DEFAULT_W` | 100 | AUDIT-RECODE | TargetHud | Ширина | `CANDIDATE` |
| HUD-009 | `TARGETHUD_DEFAULT_H` | 36 | AUDIT-RECODE | TargetHud | Высота | `CANDIDATE` |
| HUD-010 | `TARGETHUD_ROUND_W` | 120 | AUDIT-RECODE | TargetHud | Ширина Round | `CANDIDATE` |
| HUD-011 | `TARGETHUD_ROUND_H` | 46 | AUDIT-RECODE | TargetHud | Высота Round | `CANDIDATE` |

---

## 4. Анимации

| ID | Константа | Значение | Источник | Использование | Почему нужна | Статус |
|---|---|---|---|---|---|---|
| ANIM-001 | `HOVER_MS` | 200 | AUDIT-RECODE | GUI hover | Тайминг | `CANDIDATE` |
| ANIM-002 | `SELECTION_MS` | 300 | AUDIT-RECODE | GUI selection | Тайминг | `CANDIDATE` |
| ANIM-003 | `CHECKBOX_ALPHA_MS` | 300 | AUDIT-RECODE | Checkbox | Тайминг | `CANDIDATE` |
| ANIM-004 | `CHECKBOX_STENCIL_MS` | 200 | AUDIT-RECODE | Checkbox | Тайминг | `CANDIDATE` |
| ANIM-005 | `SETTING_VISIBILITY_MS` | 350 | AUDIT-RECODE | Settings | Тайминг | `CANDIDATE` |
| ANIM-006 | `WINDOW_SCALE_MS` | 200 | AUDIT-RECODE | Windows | Тайминг | `CANDIDATE` |
| ANIM-007 | `NOTIFICATION_MS` | 300 | AUDIT-RECODE | Notifications | Тайминг | `CANDIDATE` |
| ANIM-008 | `PLAYERINFO_CHAT_HIDE_MS` | 250 | AUDIT-RECODE | PlayerInfo | Тайминг | `CANDIDATE` |

---

## 5. Цвета

Цвета ведутся отдельно в палитрах (`dev.kuruma.api.theme.ThemePalettes`: `DARK`, `LIGHT`, `SOFT_DARK`, `SOFT_LIGHT`, `custom(...)`) и не требуют записи в этот реестр, если они уже зафиксированы в `002__VISUAL_PARITY.md`/палитре. Значения перенесены из Soup `DarkPalette`, `LightPalette`, `SoftDarkPalette`, `SoftLightPalette` и `CustomPalette`. Любой цвет, взятый напрямую из Soup, фиксируется в палитре с комментарием-источником.

---

## 6. Правило обновления

1. Взять константу из Soup.
2. Подтвердить golden screenshot.
3. Записать в таблицу.
4. Добавить тест, который ломается при изменении.
5. Поставить `VERIFIED`.

Кандидаты из аудита RECODE **не являются** подтверждёнными значениями Soup. Их нельзя считать финальными до проверки в 1.21.4-эталоне.
