# 001 — Тесты логики сборки не запускались

**Дата:** 2026-11-15 · **Модуль:** `buildSrc` · **Статус:** исправлено

## Симптом

`gradlew build` завершался успешно, хотя 20 тестов из `buildSrc/src/test` не выполнялись. Гейты
`verifyModule` и `verifyBundle` — это код, и ошибка в нём означала бы, что нарушения архитектуры
проходят незамеченными, а сборка остаётся зелёной.

## Причина

Начиная с Gradle 8 тесты `buildSrc` не запускаются в составе основной сборки: `buildSrc` собирается
до неё, и для подключения к classpath нужен только его `jar`.

## Исправление

Корневой плагин `kuruma.bundle` регистрирует задачу `buildLogicTest` типа `GradleBuild`: она
запускает `test` во вложенной сборке каталога `buildSrc`. От неё зависит `check`
(`BundlePlugin.kt`).

Отвергнутые варианты:

- `jar.dependsOn(test)` в `buildSrc` — цикл задач: компиляция тестов Kotlin сама зависит от `jar`.
- `gradle.includedBuild("buildSrc")` из корневого проекта — Gradle не считает `buildSrc`
  подключённой сборкой: «Included build 'buildSrc' not found».
- `GradleBuild` без имени — «build name 'buildSrc' … is a reserved name». Поэтому вложенной сборке
  задано собственное имя `build-logic`.

## Проверка

```text
gradlew clean build
> Task :buildSrc:build-logic:test
> Task :buildLogicTest
BUILD SUCCESSFUL
```

В `buildSrc/build/test-results/test` — три набора, 20 тестов, 0 ошибок.

## Как не повторить

Задача входит в `check`, поэтому `gradlew build` и `gradlew check` больше не могут пройти без
тестов логики сборки.
