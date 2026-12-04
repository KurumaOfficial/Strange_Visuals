# ADR-0438 — HUD стиля 9: проверка в игре

**Статус:** запись создана вместе с кодом; результат запуска клиента дописывается ниже (если раздела «Результат» нет — запуск ещё не проведён). Дополняет [ADR-0411](0411-style9-own-hud-cards-partial.md), [0435](0435-style9-hud-color-tests-and-reference-check.md)–[0437](0437-style9-graph-indicator-playermodel.md).

## План одного запуска

Клиент (`:devrun:runClient`, `-Xmx2G`, программный GL, 1920×1080, свой дисплей) с готовым `client.json`: раскладка HUD и меню `style9`, включены Watermark, Potions, Armor, PlayerInfo, Inventory, Notifications, ModulesList, Graph, Indicator, PlayerModel, Direction, Metrics, Welcomer, TotemBar. В мир «New World» через `-PquickPlay`; командами чата выдаются эффекты (сопротивление, сила, скорость) и броня. Кадры — по режимам цвета «один», «пульс», «радуга», «свои цвета» (три цвета, смешение) — в `Docs/evidence/2026-12-04/mio-rest-2/`.
