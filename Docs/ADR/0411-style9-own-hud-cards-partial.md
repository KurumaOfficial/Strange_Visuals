# ADR-0411: собственные карточки HUD стиля 9 и режим цвета (частично)

Статус: влито 2026-12-04 координатором. Полная сборка после `git merge main` зелёная (все гейты: паритет — 4 строки residual с причинами, имена — режим «пульс» назван BREATHE). Тесты `Style9HudColor`, Graph/Indicator/PlayerModel, сверка допущений и кадры игры добавлены 2026-12-04 в [ADR-0435](0435-style9-hud-color-tests-and-reference-check.md)–[0438](0438-style9-hud-game-check.md); остаток этой записки закрыт ими. Ниже — записка агента на паузе; номера 0412–0414 не использованы.


Ветка `agent/mio-hud`, дерево `/home/claude/work/wt-mio-hud`, ADR 0411–0414 (не написаны), дисплей 155 (клиент не запускался).

## Сделано (компилируется, `verifyStyleParity` зелёный на последнем прогоне; полная сборка не запускалась)
- `api`: `Style9HudColor` (режимы NONE/PULSE/RAINBOW/RAW, чистая функция `at`, без аллокаций), `ClientTheme.style9HudColor()`; проброс в `ThemeHost`, обе обёртки `Style1HudProvider`.
- `ThemeFeature`: настройки группы `style9colors`: `style9colormode`, `style9secondcolor`, `style9fadeoffset`, `style9fadespeed`, `style9coloramount`, `style9mixcolors`, `style9color1..9`; lang en/ru добавлен.
- `hud-style1`: `Style9Text` (общий помощник), рендереры `Style9Watermark`, `Style9Potions`, `Style9TotemBar`, `Style9PlayerInfo`, `Style9Armor`, `Style9Inventory`, `Style9Notifications`, `Style9Direction`, `Style9Metrics`, `Style9Banner` (Welcomer и LagMeter); подключены в арме `STYLE9` у `Style1HudStyle`; Direction/Metrics/Banner вынесены из общей части в арму каждой раскладки.
- `style-parity.txt`: 4 строки residual для style9 (InventoryView.darkenHeader/icons, NotificationsView.icons, PotionsView.darkenHeader).

## Не сделано
- ADR 0411–0414 (рендереры по виду эталона; режим цвета; восстановленные настройки `recoveredText$N`; допущения: значения белым, названия цветом HUD, позиция брони, `Vanilla`-цвет эффектов не взят).
- Тесты: `Style9HudColor` (режимы, RAW-шаги, отсутствие аллокаций), `FeatureLangCoverageTest`, `HudDefaultPlacementTest` не прогонялись.
- Graph, Indicator, PlayerModel остались общими карточками (в ADR указать как остаток).
- Полная сборка `LC_ALL=C.UTF-8 flock /tmp/kv2-gradle.lock ./gradlew build --offline --console=plain`; один запуск клиента (дисплей 155, -Xmx2G, `free -m` >= 2,5 ГБ), кадры в `Docs/evidence/2026-12-02/mio-hud/`.
- Обновить `FEATURE_POOL/mio.md`, `TRANSFER_QUEUE.md`, `HANDOFF_2026-12-02.md` §5.2, `COPYRIGHT_RISKS.md` (не требуется: спорных ассетов не добавлено), `THIRD_PARTY_NOTICES` при необходимости.

## Следующий шаг
Собрать, прогнать тесты, поправить, написать ADR и документы, один запуск клиента, коммит без «WIP».
