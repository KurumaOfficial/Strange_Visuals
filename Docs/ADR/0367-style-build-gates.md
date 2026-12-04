# ADR-0367 — Проверки ограниченных сборок: `verifyStyleCatalog`, образец «только стиль 6» (`verifyStyleSample`), `verifyBundle` и `verifyStyleParity` для обоих видов

**Статус:** принято · 2026-12-02 · ветка `agent/build-styles`. Продолжает [ADR-0365](0365-style-restricted-build.md) и [ADR-0366](0366-style-policy-runtime.md).

## Что проверяется и чем

| Что | Где | Когда падает |
| --- | --- | --- |
| Структура `modules.json`: у модулей стилей есть `styles`, у остальных нет; id вида `style2`/`style2_new`; один id на одну поверхность — один модуль | `ModuleCatalog` (`ModuleCatalogTest`) | любая сборка |
| Список `styles` модуля = id, которые называет его код | `verifyStyleCatalog` (`StyleCatalogCheck`, `StyleCatalogCheckTest`) | стиль в коде без строки в `modules.json` (его выкинет сборка, которая его разрешает) и строка без стиля |
| Разбор свойств: списки, семейства, неизвестные id, порядок, хеш | `StyleSelectionTest` (по настоящему `modules.json`) | любая сборка (`buildLogicTest`) |
| Бандл: модули = ожидаемые; корневой `fabric.mod.json` и запись в `core` называют ту же выборку и тот же хеш; запись согласована со своим хешем | `BundleVerifier.checkStyles` (`BundleVerifierTest`) | `verifyBundle` — **полная сборка и урезанная** |
| Бандл: ни один вложенный jar не содержит пакетов (`dev/kuruma/gui/style3/…`) и ресурсов выброшенных модулей | `BundleVerifier.checkAbsent` | `verifyBundle`, `verifyStyleSample` |
| Реестры берут только разрешённое | `StyleFilterTest`, `StylePolicyTest`, `StyleSlotTest`, `GuiThemeRegistryImplTest`, `StartScreenHostTest`, `CompositionRootTest` (при всех провайдерах в classpath) | `:modules:core:test` |

## Образец «только стиль 6»

Каждый `check` собирает ещё один бандл (`build/generated/styleSample/bundle/Strange-0.1.0-style-sample.jar`) **из тех же jar модулей**, без второй компиляции: выбор зашит (`style6` для GUI, HUD и стартовых экранов),
`core` берётся из собранного jar с подменой `build_styles.json` (`styleSampleCoreJar`), остальные — те же. `verifyStyleSample` проверяет его так же, как основной бандл, и дополнительно:

- нет модулей `gui-style1…5, 7, 9`, `hud-style2`, `hud-style4` (в нём остаются `gui-style6`, `hud-style1`, `menu-screens` и общие);
- ни в одном вложенном jar нет ни одного класса из пакетов выброшенных модулей и ни одного файла из их `src/main/resources` (текстуры `textures/gui`, `textures/hud` и т. д.);
- запись в `core` — `gui=style6, hud=style6, start=style6`, хеш совпадает со своим и с корневым.

Что образец **не** делает: не запускает Minecraft и не вызывает реестры на jar (JUnit-модули не видят jar других модулей). Реестры проверены отдельно юнит-тестами по тому же правилу совпадения; запись для них читается из такого же ресурса. Игру на настоящей урезанной сборке запускали отдельно ([ADR-0368](0368-style-build-game-check.md)).

## `verifyStyleParity` в обоих видах сборки

Гейт паритета ([ADR-0026](0026-style-parity.md), [ADR-0145](0145-style-parity-per-layout.md)) читает **исходники** всех модулей стилей по `modules.json`, а не бандл, поэтому он не зависит от свойств сборки и проходит одинаково в полной и в урезанной сборке: на урезанной сборке
проверяются и раскладки, которых в jar не будет. Так задумано — паритет стилей это свойство кода, и ограниченная сборка не должна его ослаблять. Добавленные поля `styles` на разбор раскладок не влияют (раскладки HUD берутся из перечислений `Layout`, их id сверяет `verifyStyleCatalog` по литералам). `verifyModule`, `verifyModNames`, `verifyProvenance` читают тоже исходники.

## Как проверить руками урезанный вариант

```
LC_ALL=C.UTF-8 flock /tmp/kv2-gradle.lock ./gradlew bundleJar verifyBundle --offline -Pkuruma_styles=style6
unzip -l build/libs/Strange-0.1.0.jar | grep -c style      # только модули стиля 6 и общие
unzip -p build/libs/Strange-0.1.0.jar fabric.mod.json | grep -A2 kuruma:styles
```

`verifyBundle` на таком бандле — те же проверки, что и у образца, но на реальной выборке.

## Риски

- `verifyStyleCatalog` читает литералы вида `"styleN"` как id: ссылка на чужой стиль в строке модуля стиля (например, `"style2_new"` как напарник в `MenuStylePicker.pair`) считается именем «своего» только пока лежит в модуле самого этого стиля. Если новая раскладка называет id другого модуля — гейт скажет об этом сообщением; решение — вынести литерал в общий `render`/`api` или дописать id в `styles` (если модуль действительно его регистрирует).
- Образец использует выбор из кода (`style6`). Если стиля 6 когда-нибудь не станет, образец надо перевести на любой другой номер (`BundlePlugin.SAMPLE_STYLE`): `StyleSelection.fromProperties` скажет об этом ошибкой сборки.
