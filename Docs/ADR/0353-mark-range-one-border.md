# ADR-0353 — Граница «20 блоков» для меток: одна точка в `api` (выполнение ADR-0347 §3)

**Статус:** принято · 2026-12-02 · ветка `agent/review-followup`. Выполняет [ADR-0347](0347-shared-small-helpers.md) §3, находка I-2 ревью.

## Что сделано

`api/client/MarkRange`: `BLOCKS = 20` (int), `SQUARED = 400.0` и `within(distanceSquared)` (`<= SQUARED`). Правило владельца — метки других игроков и вещей
не дальше 20 блоков, что бы ни разрешали настройка и стиль (ADR-0112) — теперь записано в одном месте, а `MarkRangeTest` (api) закрепляет число 20 и границу
`within` (400,0 внутри, следующее за ним число — снаружи): чтобы поднять границу, надо менять тест, то есть сделать это намеренно.

Девять мест из ревью читают её вместо своей константы или литерала: `Style5TargetEsp.MAX_DISTANCE_SQUARED`, `Style6TargetEsp.MAX_DISTANCE_SQUARED`,
`Style9Trail.RANGE`, `PearlTrail.RANGE`, `Style2Boxes.LIMITED_RANGE`, `TrajectoriesFeature.RANGE`, `ArrowNametagFeature.MAX_RANGE`,
`BreakHighlightFeature.MAX_RANGE`, `PlayerOutlinesFeature` (три сравнения: 20 × 20 и два литерала 400). Значения и сравнения те же (20, 400,0, `<=` и `>`, как были), поэтому
ничего из видимого не двигается; константы остались полями с прежними именами (пакетными, где были закрытыми), чтобы тесты и вызывающие не менялись.
`MarkRangeUsersTest` (features-visuals): каждая константа равна общей, а в исходниках этих классов нет собственной «двадцатки».

## Что нашлось сверх списка ревью (сделано вторым коммитом)

В ревью названо девять мест; поиск по `features-*` на `<= 400`, `20.0 * 20.0`, `20 * 20` и пределы вида `range … 20` нашёл ещё тринадцать с тем же правилом
(метка или эффект на другом игроке или предмете не дальше 20 блоков): `ItemRadiusFeature`, `Style4TargetEsp`, `SoulEffect`, `TargetRig`, `PlayerAura`,
`Style4Hitboxes`, `SpiritKillEffect`, `Style7TargetEsp`, `HitParticlesFeature` (два сравнения), `DroppedItemsFeature`, `TntTimerFeature` (и верх его настройки
дальности), `Style6WorldParticles` (снаряды), `HitboxesFeature` (умолчание и верх настройки дальности). Они читают `MarkRange` так же; `MarkRangeUsersTest` держит
в списке все двадцать два класса и проверяет, что в их исходниках нет своих `20 * 20`, `<= 400`, `> 400`, `RANGE = 20`, `"range", 20`.

Намеренно не тронуты (другое по смыслу): `BordersFeature.MAX_RANGE` (линии границ чанков, не метки других), `Waypoints.RANGE_SQUARED` (метки собственных точек игрока),
`Style4AmbientParticles` (400 как запас при выборе точек частиц), `Style2Fireflies` (двадцать точек следа). Если владелец считает какое-то из них меткой, замена — одна строка.

## Проверка

`./gradlew build` — зелёный; `verifyModule`, `verifyStyleParity` и остальные гейты отработали. Значения (20, 400,0), знаки сравнений и типы те же (`int` 20 в `double`
и `float` расширяется без потерь); настройки `range` с максимумом 20 получили то же максимальное значение.
