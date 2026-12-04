# ADR-0459 — Название продукта «Strange Visuals»: документы и имя сборки

**Статус:** принято · 2026-12-04 · ветка `agent/branding`. Выполняет решение владельца 2026-12-02 13:50 ([HANDOFF_2026-12-02](../HANDOFF_2026-12-02.md) §3): «везде в документах должно фигурировать название Strange Visuals, и сборка изначально по умолчанию должна проходить с названием Strange, в коде остаётся Kuruma».

## Что не меняется

Код: id мода `kuruma`, пакеты `dev.kuruma`, ключи конфига и lang, имена классов, ресурсы `assets/kuruma`, имена модулей в `modules.json`, имена вложенных jar (`kuruma-<модуль>-<версия>.jar`), свойства сборки `kuruma_*`, путь `/home/claude/work/kv2`. Строки, которые игра рисует сама (имя клиента в настройке «Название клиента» — варианты `Kuruma` и `Strange`, пакет ресурсов «Kuruma», название MCP-сервера, «Kuruma Cape» в lang), остались как были: владелец сказал «в коде остаётся Kuruma».

## Документы

Во всех `*.md` (`Docs/**`, `README.md`, `MASTER_PROMPT.md`, `modules/_planned/*/README.md`) название продукта «Kuruma Visuals» и «Kuruma» как имя продукта заменено на «Strange Visuals» скриптом: заменялся только обычный текст вне обратных кавычек, вне ссылок и вне блоков кода (идентификаторы, пути, ключи, свойства и примеры журнала не тронуты). Заменено 534 вхождения в 178 файлах (8 раз «Kuruma Visuals», 526 раз «Kuruma», заголовок `MASTER_PROMPT.md`). Затем diff просмотрен: таблицы сверки («Эталон Strange 2.0 | Код Strange Visuals»), «Strange 2.0/Legacy с Strange Visuals» и места, где рядом стоит эталон Strange, уточнены словом «эталон».

Оставлено намеренно:

- `Docs/Progress/*` — история; в начало каждого из пяти файлов добавлено примечание со ссылкой на этот ADR.
- Строки, которые код рисует в игре (в кавычках «Kuruma», «Kuruma Visuals», «Kuruma menu», «Kuruma | 2 FPS»; описание варианта `Kuruma` в «Названии клиента»): [ADR-0015](0015-client-sounds-and-attacks.md), [0022](0022-strange-legacy-gui-style.md), [0023](0023-strange-legacy-hud-style.md), [0028](0028-system-hud-style.md), [0083](0083-rain-layout.md), [0439](0439-qa-7-game-check.md), [0447](0447-style5-ui-game-check.md), `evidence/2026-11-28/start-screens/README.md`, `README.md`, `MASTER_HANDOFF_PROMPT.md`. Если владелец захочет менять и их, это правка кода (`ClientBranding.DEFAULT_NAME` и lang), не документов.
- Блоки кода и журналов (`displayName.set("Kuruma HUD Neon")`, `Kuruma runtime ready …`), `cd Kuruma-Visuals`, ссылка на GitHub `KurumaOfficial/Strange-Visuals` (это эталон), `Docs/**/*.csv` (данные).
- `Docs/evidence/2026-11-26/rain-local-pages/README.md`: «Проверялся собранный `kuruma-0.1.0.jar`» — факт той проверки.

Правило чтения: «Strange», «Strange Legacy», «Strange Beta», «Strange 2.0» **без** слова «Visuals» в документах — эталоны (чужие моды). Правило записано в `README.md`, `Docs/README.md` и начале ADR-0100.

Имя корневого jar в документах: `Strange-<версия>.jar` (`README.md`, `001__ARCHITECTURE.md`, ADR-0365, 0367, `HANDOFF_2026-11-26.md`, `MASTER_HANDOFF_PROMPT.md`); имена вложенных jar остались `kuruma-*`.

## Сборка

Два свойства Gradle (`buildSrc/.../ProductName.kt`):

| Свойство | По умолчанию | Что меняет |
| --- | --- | --- |
| `product_name` | `Strange Visuals` (`gradle.properties`) | `name` в корневом `fabric.mod.json` бандла и в описании; имя каждого модуля: ведущее «Kuruma» в `displayName` из `build.gradle.kts` модуля заменяется на него («Strange Visuals Core», «Strange Visuals GUI: Style 7», «Strange Visuals HUD: Styles 1, 5, 6, 7») |
| `product_jar` | первое слово `product_name` (`Strange`) | основа имени файла бандла: `Strange-0.1.0.jar`, `Strange-0.1.0-debug.jar`, `Strange-0.1.0-style-sample.jar` |

Сборка по умолчанию: `build/libs/Strange-0.1.0.jar`; в списке модов бандл — «Strange Visuals». Отображаемое имя — «Strange Visuals», а файл — «Strange», как просил владелец. Как поменять: `./gradlew build -Pproduct_name="Другое имя"` меняет оба (имя файла берётся по первому слову); `-Pproduct_jar=…` задаёт имя файла отдельно; постоянно — строка `product_name=` в `gradle.properties`. Имя из кода: `-Pproduct_name="Kuruma Visuals" -Pproduct_jar=kuruma` даёт `kuruma-0.1.0.jar` с именем «Kuruma Visuals»; `-Pproduct_name=Kuruma` даёт `Kuruma-0.1.0.jar` и модули «Kuruma Core», «Kuruma GUI: Style 7» — как было до этого ADR (корневое имя при этом «Kuruma», раньше было «Kuruma Visuals»). Свойство `product_name` обязательно: без него сборка падает с понятным сообщением (слова «Strange» нет в Kotlin-коде сборки).

Шаблоны модульных `fabric.mod.json` не менялись: они берут `${module_name}`, значение которого теперь строится из `product_name`. Вложенные jar по-прежнему называются `kuruma-<модуль>-<версия>.jar`, id модулей не менялись, поэтому конфиги, `depends` и `verifyBundle` работают без правок.

## `verifyModNames`

Слово «Strange» — название эталона, в коде запрещено. Сделано так:

- В проверку добавлены `gradle.properties` и корневой `build.gradle.kts` (раньше не проверялись).
- В `mod-names.txt` одна строка `allow Strange gradle.properties …` с причиной «название продукта, решение владельца 2026-12-02 13:50»; других слов в `gradle.properties` нет, комментарии там обходятся без «Strange». Для `.java`, `.kt`, lang-ключей и остальных файлов запрет прежний, `allow` для `.java` не добавлялись. Если значение `product_name` сменят, строка `allow` станет лишней и сборка упадёт («stale allow») — её нужно убрать.
- Kotlin-код сборки (`buildSrc`) слова не содержит: имя берётся только из свойства, значения по умолчанию в коде нет.

## Проверка

Полная сборка `LC_ALL=C.UTF-8 flock /tmp/kv2-gradle.lock ./gradlew build --offline` — `BUILD SUCCESSFUL`, все гейты и тесты (в том числе новый `ProductNameTest` в `buildSrc`), «Strange-0.1.0.jar: 20 nested modules verified», «Strange-0.1.0-style-sample.jar: 11 nested modules verified». `ls build/libs` → `Strange-0.1.0.jar`; `unzip -p build/libs/Strange-0.1.0.jar fabric.mod.json` → `"id": "kuruma"`, `"name": "Strange Visuals"`; вложенные: «Strange Visuals Core», «Strange Visuals GUI: Style 7». Сборка с `-Pproduct_name="Kuruma Visuals" -Pproduct_jar=kuruma` даёт `kuruma-0.1.0.jar` с именем «Kuruma Visuals» (id тот же). Проверка ссылок markdown ([HANDOFF_2026-12-02](../HANDOFF_2026-12-02.md) §9) — новых битых ссылок нет. Игровой клиент не запускался (по заданию): имя в списке модов видно только в Fabric/Mod Menu, кадров нет.

## Остаток и риски

- Игровые строки «Kuruma» (см. выше): если нужно, чтобы игрок видел «Strange Visuals» и в водяном знаке по умолчанию, это решение владельца и правка кода с `verifyModNames` (слово «Strange» в коде запрещено, нужен другой путь, например значение из свойства сборки).
- Имена в `modules/_planned/*/README.md` заменены, но в сборку не входят.
