# ADR-0003: Build variants and the performance budget

> **Статус:** `ACCEPTED`  
> **Дата:** 2026-11-07  
> **Контекст:** запрос владельца проекта; правило производительности и два артефакта сборки.

---

## 1. Правило

> **Мы должны физически упереться в возможности железа так, чтобы код выполнялся максимально
> оптимизированным и быстрым способом — без потери визуала и без каких-либо видимых визуальных
> упрощений.**

Это правило выше удобства разработки. Любая отладочная функциональность обязана быть вырезана из
release-артефакта, а не просто «выключена» флагом в hot path. Если отладочный код нельзя убрать без
потери визуала, он не попадает в release.

---

## 2. Два артефакта

`build` собирает оба bundle-JAR:

| Артефакт | Модули | Назначение |
|---|---:|---|
| `build/libs/kuruma-<version>.jar` | 6 | Release. Без `kuruma-devtools`, без debug API, без per-frame логов. |
| `build/libs/kuruma-<version>-debug.jar` | 7 | Debug. Включает `kuruma-devtools`, per-frame лог, HTTP/MCP API. |

Release bundle не содержит классов debug-модуля. Fabric Loader не загружает `kuruma-devtools`, поэтому
отладочные логи, HTTP-сервер и MCP-сервер не создают ни одного объекта и не выполняют ни одной
инструкции в release.

Debug bundle предназначен только для разработки и автоматизации. Он может быть медленнее: это
ожидаемо и допустимо.

---

## 3. Что считается debug-only

- per-frame лог кадров (`config/kuruma/debug/frames.log`);
- HTTP API `127.0.0.1:8765`;
- MCP JSON-RPC endpoint `/mcp`;
- debug screenshot endpoint;
- debug-команды изменения настроек и ввода;
- devtools render overlay.

Всё перечисленное живёт в `kuruma-devtools`. Модуль помечен `"debug": true` в `modules.json` и
попадает только в debug bundle.

---

## 4. Запрещено в release

- `System.out` / per-frame INFO-логи;
- сетевые debug-серверы;
- сбор state каждый кадр;
- debug-счётчики, аллокации под логирование, `String.format` в hot path;
- любые визуальные упрощения ради FPS: меньше сэмплов, ниже разрешение атласов, отключение AA,
  «дешёвые» заглушки вместо Soup-визуала.

---

## 5. Последствия

- Для проверки релиза используется `kuruma-<version>.jar`; для разработки и AI-автоматизации —
  `kuruma-<version>-debug.jar`.
- `verifyBundle` проверяет release, `verifyDebugBundle` проверяет debug.
- Debug API и MCP описаны в `Docs/005__DEBUG_API.md`.
- Любая новая debug-функция добавляется в `kuruma-devtools` и не протекает в release.
