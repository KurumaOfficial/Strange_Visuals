# ADR-0228 — HUD стиля 9: раскладка `style9` поверх общих карточек

> **Дополнение 2026-12-02:** список модулей раскладки в цвете текста HUD; остаток собственных карточек — [ADR-0398](0398-style9-hud-text-and-remainder.md).

**Статус:** принято · 2026-11-28.

## Контекст

HUD референса (`HUDModule`, `WatermarkModule`, `ModuleListModule`, `NotificationsModule` и
элементы Armor, Chat, Effects, Inventory, Position, Totems) — отдельные нарисованные его цветом
элементы; часть его элементов (Direction, Graph, Indicator, LagOMeter, Metrics, PlayerModel,
Welcomer, Music) в Strange Visuals пока нет ([карточка Mio](../FEATURE_POOL/mio.md)). Исходники
восстановлены частично, настройки скрыты (`recoveredText$N`), поэтому раскладка элементов по
экрану по ним не восстанавливается честно.

## Решение

Раскладка `style9` в `hud-style1` (`Style1HudStyle.Layout.STYLE9`, `style.hud.style9.name` —
«Mio»): все элементы общего пула — те же общие карточки, что у раскладки `style1`, в оформлении
`DesignPreset.STYLE9` (квадратные плоские поверхности сиреневого, ADR-0227). Раскладка ставит
рендерер на каждый тип элемента `HudElements`. Карточки общие с `style1`, поэтому и остатки те же:
13 строк `hud-style1:style9 …` в `style-parity.txt` с теми же причинами, что у `style1` (прогресс
перезарядки и времени зелий, категории, счёт таблицы и т. п. — карточки показывают их иначе или
их читает ядро).

Сознательно не сделано: собственные карточки по виду элементов референса — его размеры и
позиции не восстанавливаются из частично нечитаемого кода; HUD-элементы Direction, Graph,
Indicator, LagOMeter, Metrics, PlayerModel, Welcomer и Music — в остатке (карточка Mio).
