# ADR-0383 — «Размытие фона»: настройка карточек, глобальный выключатель, паритет раскладок

**Статус:** принято · 2026-12-02 · ветка `agent/hud-blur`. К [ADR-0382](0382-style6-hud-background-blur.md).

## Настройки

- **Глобальная** — функция `elementblur` («Размытие элементов»), настройка `elements`, по умолчанию **включена**; встроенная (`alwaysEnabled`, без клавиши), живёт в `HudFeatureProvider`. Идентификатор `hudblur` занят настройкой Optimization, поэтому `elementblur`.
- **На карточке** — `style6blur` «Размытие фона», по умолчанию **включена** (как в эталоне: в справке стоит у всех восьми элементов). Видна в меню, только пока тема HUD — `style6` (`when(style6Active)`), тем же приёмом, что `style6scale` ([ADR-0251](0251-tnt-and-fall-cards.md)). Работает: своя && глобальная.
- Значение по умолчанию эталона в справке не видно (нативное). Принято «включено»: это то, что видит игрок Pulse 2.0 на карточках. Выключить можно целиком (`elementblur`) или у одной карточки.
- «Размытие в меню» и «Уровень ПК» эталона не переносились (ADR-0382).
- Живое переключение для проверки идёт по MCP: `kuruma_set_feature_setting` допускает `elementblur`/`elements` (`KurumaFeatureSettings`).

## Код

`api/hud`: `Style6Blurred` (интерфейс вида, по умолчанию `style6Blur()` = `false`), `Style6BlurMaster` (`elementBlur()`), `Style6BlurSetting` (настройка + опрос глобальной через `FeatureCatalog.find`; слои: features не рисуют, `hooks` не зависит от `core`). Виды HotKeys, Potions, Cooldowns, Target HUD, InfoCard (Fall Damage, TNT Timer), Keystrokes, Use Progress расширяют `Style6Blurred`; функции держат поле `Style6BlurSetting` и ставят его в `onInstalled`.

## Паритет раскладок (`verifyStyleParity`)

Размытие — часть вида карточек стиля 6 (HUD-тема `style6`), как масштаб и фон `Style6*` ([ADR-0251](0251-tnt-and-fall-cards.md)). Метод `style6Blur()` читают только отрисовщики стиля 6 (`Style6Card`, `Style6InfoCardRenderer`, `Style6UseProgressRenderer`, `Style6KeystrokesRenderer`, `TargetHudRenderer.style6()`); у остальных раскладок (`style1`…`style9` без `style6`) карточек этого вида нет, и размытый фон под ними не нужен — в эталоне это функция именно стиля 6.
Решение: **не переносить в другие раскладки**, настройка в меню появляется только при теме `style6`. Флаг лежит вне методов видов, которые читает проверка паритета, поэтому `style-parity.txt` не получает новых строк (у `Style6Blurred.style6Blur` в проверяемом наборе нет). `verifyStyleParity` в полной сборке зелёный без новых строк.
