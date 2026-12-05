# ADR-0460 — Имя продукта в игре из свойства сборки

**Статус:** принято · 2026-12-05 · ветка `agent/pc-release`. Решение владельца 2026-12-05: в игре тоже должно быть видно «Strange Visuals», а не «Kuruma» (остаток [ADR-0459](0459-product-name-strange-visuals.md), HANDOFF_2026-12-04_FINAL §4 п. 13).

## Решение

Слово «Strange» в Java запрещено (`verifyModNames`), поэтому имя не пишется в код, а приходит из сборки:

- `FabricModulePlugin` подставляет в шаблоны `fabric.mod.json` ещё один токен — `product_name` (значение свойства Gradle `product_name`, [ADR-0459](0459-product-name-strange-visuals.md)).
- `modules/core/.../fabric.mod.json` получает `"custom": { "kuruma:product": "${product_name}" }`. Ядро есть и в бандле, и в разработческом запуске `:devrun:runClient`, поэтому имя видно в обоих (корневой `fabric.mod.json` есть только в бандле).
- `ModuleSource.productName()` — по умолчанию `ClientBranding.DEFAULT_NAME` («Kuruma», для тестов и сборки без значения); `FabricModuleSource` читает `kuruma:product` из метаданных `kuruma_core`.
- `ClientBrandingConfig(directory, productName, translate)` — встроенный вариант `kuruma` в «Тема → Название клиента» показывает имя продукта. Id варианта не менялся (`kuruma`), сохранённые конфиги работают; водяные знаки и меню, которые берут `ClientBranding.name()`, показывают «Strange Visuals».
- `ClientResourcePacks` — заголовок встроенных пакетов ресурсов и их описания («… client sounds», «… client fonts») берут то же значение из метаданных ядра.
- Плащ `kurumacape`: «Kuruma Cape» / «Плащ Kuruma» → «Signature Cape» / «Фирменный плащ» (в lang слово «Strange» тоже запрещено, а подстановки в имени функции нет). Ключ и id функции не менялись.

Не менялось: id мода, ключи, пакеты, имена классов; название MCP-сервера (`Kuruma Minecraft`, инструмент разработчика, игрок его не видит); тексты исключений и журнала; текстуры (если на картинке есть надпись — это отдельная правка ассета).

## Проверка

- `ClientBrandingConfigTest` — конструктор получает имя продукта («Product Name»), встроенный вариант и вариант после удаления пользовательского показывают его.
- Полная сборка на Windows (JDK 21, UTF-8) — зелёная, все гейты.
- В игре: см. HANDOFF (запуск `:devrun:runClient` на ПК владельца).

## Последствия

- Смена `-Pproduct_name="…"` теперь меняет и имя в игре.
- Если `product_name` пуст или ядро собрано без токена, в игре будет «Kuruma» (как раньше), мод не падает.

## Игровая проверка 2026-12-05

Подтверждено на ПК владельца (RTX 5070): «Strange Visuals» на стартовом экране стиля 8, в шапке меню стилей 1 и 5 и в именах трёх встроенных пакетов ресурсов — [ADR-0464](0464-qa-9-game-check-on-owner-pc.md), [аудит](../audit/2026-12-05-qa-9.md).
