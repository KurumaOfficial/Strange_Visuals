# ADR-0276 — Список ресурспаков стиля 5

**Статус:** принято · 2026-12-02.

## Решение

Модель ванильного `PackSelectionScreen` читается через accesswidener (`kuruma_menu_screens.accesswidener`, `loom.accessWidenerPath` в сборке модуля); блоки «In use» и «Available», чипы вверх/вниз/убрать/добавить, «Open folder», приём файлов. Список пакетов данных мира остаётся ванильным.

## Проверка

Кадр `D-18-packs.png`. Чипы, перенос файлов и «Open folder» не проверены (в списке два пакета Strange Visuals — как отдал ванильный список).
