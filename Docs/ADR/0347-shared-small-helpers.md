# ADR-0347 — Общие мелкие помощники: ступенька, обрезка текста многоточием, граница в 20 блоков

**Статус:** §1 выполнен ([ADR-0354](0354-review-small-items-smoothstep-and-threads.md), кроме `GlowMesh` и однопараметрических кривых), §3 выполнен ([ADR-0353](0353-mark-range-one-border.md)), §2 и §4 — предложение · 2026-12-02 · ветка `agent/code-review`.

Ревью нашло одни и те же мелкие вещи, написанные много раз разными руками. Копии расходятся в деталях, и часть расхождений —
ошибки.

## 1. Ступенька `3t² − 2t³` (выполнено частично)

Больше двадцати копий в `features-visuals`, `features-client`, `render`, `menu-screens` под именами `smooth`, `smoothstep`,
`smoothStep`, `ease`, `smootherStep`. В срезе четыре копии с **одинаковой арифметикой** (сцены «Тюрьма» и «Шахед», осколки,
свет на теле) сведены в `api/anim/Smoothstep.smooth(from, to, x)`; побитовое совпадение показано хешем (коммит
«One smoothstep…»). Не тронуты:

- `KillFormEffect.smooth` — ветка `qa-3` правит этот файл; после её слияния заменить копию тем же импортом.
- `GlowMesh.smoothstep` пишет `(3 − 2s)·s·s`, то есть иной порядок умножений: результат может отличаться в последнем бите,
  заменять только с проверкой кадров («качество без потерь»).
- Однопараметрические (`PunchyMovement.smooth`, `HandLandingMotion.smooth`, `Style6TargetEsp.smooth`, `Style7Burst.smooth`
  …) и «квинтические» (`smootherStep`) — другие кривые, не копии; их общее место — `api/anim`, но с отдельными именами.

## 2. Обрезка текста многоточием (не выполнено; ошибка в пяти копиях исправлена)

Не менее девяти реализаций `fit` (и ещё `Row.cut`, который режет по числу символов, а не по ширине): `Style5ListScreen.fit`, `Style8ServerGrid.fit`, `Style6NotificationsRenderer.fit`,
`Style9Item.fit`, `ItemThemesWindow.fit`, `DockRows.fit` (две перегрузки), `KeysKit.fit`, `ItemThemesPage.fit`, `ItemsPage.fit` (стиль 4),
`Style7MenuScreen.fit`. Различия: «...» против «…», линейный поиск против шага по символам, `end > 1` против
`end > 0`, `stripTrailing` есть не везде, **шаг по `char`, а не по символу**. Последнее — ошибка: имя сервера с эмодзи
обрезалось посреди суррогатной пары (сломанный значок); исправлено в `Style5ListScreen` и `Style8ServerGrid` (коммит
«Server lists: the ellipsis never cuts an emoji in half»); та же ошибка в `ItemThemesWindow.fit`, `ItemThemesPage.fit` и `ItemsPage.fit` (стиль 4) исправлена коммитом «Item lists: the ellipsis never cuts an emoji in half there either». `Style7MenuScreen`, `DockRows`, `KeysKit`, `Style9Item`, `Style6NotificationsRenderer` шагают по символам и ошибки не имеют.
**Предложение:** `render/TextFit.fit(String text, float room, ToDoubleFunction<String> measure)` с шагом по символам,
«…» или «...» параметром, чистая функция с тестом (`Style8ServerGridTest` уже содержит нужные случаи); заменить копии по
одной, каждый раз сравнивая вывод на корпусе строк (имена серверов, модулей, предметов).

## 3. Граница «20 блоков» для меток (не выполнено)

Правило владельца (меток не дальше 20 блоков, ADR-0112) записано отдельной константой или литералом в девяти местах:
`Style5TargetEsp.MAX_DISTANCE_SQUARED`, `Style6TargetEsp.MAX_DISTANCE_SQUARED`, `Style9Trail.RANGE`, `PearlTrail.RANGE`,
`Style2Boxes.LIMITED_RANGE`, `TrajectoriesFeature.RANGE`, `ArrowNametagFeature.MAX_RANGE`, `BreakHighlightFeature.MAX_RANGE`
и литерал `20 * 20` в `PlayerOutlinesFeature` (строка 76); хитбоксы (`HitboxesFeature`, `Style4Hitboxes`) в обзор не вошли. Правка границы (или её проверка) требует найти все девять. **Предложение:**
`api/client/MarkRange.BLOCKS = 20.0` (и `SQUARED`), все девять читают её; `MarkRangeTest` проверяет по списку классов, что
каждая константа равна общей. Правило владельца — защита от читерских функций, поэтому одна точка и тест важнее экономии строк.
В срезе ревью не делалось: правка касается функций из разных модулей, и каждую метку после неё надо видеть в
игре на границе 20 блоков; это отдельный срез с кадрами.

## 4. `Optional` и поиск сервиса на кадр

`KurumaRuntime.services().get(X.class).map(...)` в покадровых местах (`Style8Backdrop.accent`, и подобные) создаёт `Optional`
на кадр, что запрещено §8. **Предложение:** хранить ссылку на `ClientTheme` в стиле при создании (сервис «может появиться
позже» — тогда ленивое поле), а не искать на каждом кадре. Часть hot-path правок ведёт `perf-2` (ADR-0323).
