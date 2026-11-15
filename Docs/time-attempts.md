## `time`: две попытки, обе проверены в игре

| Подход | Что сделано | Результат в живом клиенте |
|---|---|---|
| Без хука | `ClientLevel.setTimeFromServer(gameTime, 18000, false)` при включении | **не работает**: сервер присылает своё время и перезаписывает значение примерно за секунду (на снимке остался день) |
| `@ModifyVariable` по аргументам `setTimeFromServer` | правка `dayTime` и флага `tickDayTime` | **не применяется**: `Critical injection failure: Variable modifier ... (0/1) succeeded. Scanned 0 target(s)` — Mixin не находит цель, refmap не загружен |

Срез откачен целиком, чтобы в стволе не осталось нерабочего кода. Следующий подход: хук на
`ClientPacketListener.handleSetTime` (пакет разбирается один раз) либо `@Inject` с явным
дескриптором вместо `@ModifyVariable`.
