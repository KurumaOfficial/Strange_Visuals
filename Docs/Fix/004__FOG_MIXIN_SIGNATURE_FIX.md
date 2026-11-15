# 004 — Сигнатура хука тумана

**Дата:** 2026-11-15 · **Модуль:** `hooks` · **Статус:** исправлено

## Симптом

В живом клиенте миксин не применялся:

```text
Mixin apply for mod kuruma_hooks failed ... FogRendererMixin ...
InvalidInjectionException: @Redirect handler method ... has an invalid signature.
Found unexpected argument type java.nio.ByteBuffer at index 0, expected FogRenderer
```

## Причина

`@Redirect` на приватный метод `FogRenderer.updateBuffer` ждёт первым параметром сам целевой
объект: `(FogRenderer, ByteBuffer, int, Vector4f, FFFFFF)`. Обработчик был объявлен без него.

## Исправление

Хук переписан на `@ModifyArgs`: он не подменяет вызов, а правит аргументы уже существующего вызова
`updateBuffer`. Это точнее по смыслу (нужен только цвет), не требует `@Shadow` приватного метода и
не добавляет ни одной аллокации — полученный `Vector4f` мутируется на месте.

При выключенном тонировании обработчик выходит сразу, и вызов остаётся тем же, что у ванильного
клиента.

## Проверка

```text
Kuruma runtime ready: 3 features from 2 modules
Kuruma render pipelines warmed up: (12)
```

Ошибок применения миксинов в логе нет. Конфиг содержит `fog` с `customfogcolor: false` и
`fogcolor: -7690552` (это `0xFF8AA6C8`).

## Как не повторить

Ошибки применения миксинов видны только в игре: строка `Mixin apply ... failed` в логе обязательна
к проверке на каждом гейте, где тронут `hooks`.
