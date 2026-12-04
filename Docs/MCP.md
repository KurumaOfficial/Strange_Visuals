# Локальный MCP для Minecraft

Strange Visuals открывает MCP-подключение к работающему клиенту Minecraft 1.21.11. Через него можно прочитать
настройки видео и FPS, изменить настройку Minecraft и сохранить её в `options.txt`. Для выбранных
функций Strange Visuals можно проверить включённость и изменить параметры в конфигурации мода.

## Запуск и подключение

Установите `KURUMA_MCP_TOKEN` в окружении процесса Minecraft. Без этой переменной сервер выключен.
Токен должен содержать от 32 до 128 символов `A–Z`, `a–z`, `0–9`, `_` или `-`. Для запуска из репозитория
в PowerShell 7 сгенерируйте токен и передайте его через окружение:

```powershell
$env:KURUMA_MCP_TOKEN = [Convert]::ToHexString([Security.Cryptography.RandomNumberGenerator]::GetBytes(32))
.\gradlew.bat :devrun:runClient
```

Передайте то же значение доверенному MCP-клиенту. В графическом лаунчере запускайте сам лаунчер из
окружения с этой переменной. При занятом порте задайте `KURUMA_MCP_PORT` в диапазоне 1024–65535 перед
запуском Minecraft и укажите тот же порт в MCP-клиенте.

| Параметр | Значение |
|---|---|
| URL | `http://127.0.0.1:32187/mcp` |
| Транспорт | Streamable HTTP |
| Авторизация | `Authorization: Bearer <KURUMA_MCP_TOKEN>` |
| Версии MCP | `2026-07-28`, `2025-11-25`, `2025-06-18`, `2025-03-26` |

Сервер слушает только IPv4 loopback. Права одного токена позволяют как читать, так и менять доступные
настройки. Чтобы отозвать этот доступ, перезапустите Minecraft с новым токеном либо без переменной.
На сервере используется один HTTP-адрес и JSON-ответы. Статическая авторизация подходит клиентам,
которые умеют отправлять Bearer-токен. [Спецификация Streamable HTTP 2026-07-28](https://modelcontextprotocol.io/specification/2026-07-28/basic/transports/streamable-http) ·
[Спецификация Streamable HTTP 2025-11-25](https://modelcontextprotocol.io/specification/2025-11-25/basic/transports).

Java-среда должна содержать модуль `jdk.httpserver`. Если журнал запуска на Windows показывает
`Unable to establish loopback connection` или ошибку сокета в `sun.nio.ch.UnixDomainSockets`, задайте
параметр JVM `-Djdk.net.unixdomain.tmpdir=<путь>` с коротким существующим каталогом для временных файлов.

## Инструменты

| Инструмент | Результат |
|---|---|
| `minecraft_get_video_settings` | Текущее значение, тип и допустимый диапазон, шаг или список значений каждой настройки |
| `minecraft_get_performance` | Последнее значение FPS, текущий лимит кадров и причина ограничения, признак открытого мира и эффективная дальность прорисовки с учётом ограничения сервера |
| `minecraft_set_video_setting` | Принимает `setting` и `value`, возвращает предыдущее и новое значения, признаки изменения и сохранения |
| `kuruma_get_feature_settings` | Состояние включения доступных функций Strange Visuals, текущие и исходные значения параметров, их типы и доступность записи |
| `kuruma_set_feature_setting` | Принимает `feature`, `setting` и `value`, возвращает предыдущее и фактическое значения и состояние сохранения |

Доступны дальность прорисовки и симуляции, лимит FPS, режим ограничения FPS при бездействии, VSync,
облака и их дальность, частицы, тени и дальность сущностей, ambient occlusion, прозрачность листвы,
улучшенная прозрачность, виньетка, смешивание биомов, радиус осадков и приоритет обновления чанков.
Для возврата к старому значению повторите вызов изменения с `previous_value`. При включённой
«Оптимизации» чтение показывает текущие значения с учётом временных переопределений, а сохранение
видеонастроек доступно после выключения этого модуля. Так временные значения остаются отдельно от
сохранённых. FPS в меню и в мире измеряется в разных условиях. MCP возвращает текущее показание Minecraft.

`inactivity_fps_limit` принимает `minimized` или `afk`. Оба режима снижают лимит при сворачивании
окна. Режим `afk` также снижает его после бездействия. В `minecraft_get_performance` поле
`effective_fps_limit` сообщает текущий лимит программного ограничителя Minecraft. Значение `260`
означает «Без ограничений». Поле `fps_throttle_reason` возвращает `none`, `window_iconified`,
`short_afk`, `long_afk` или `out_of_level_menu`. Фактический FPS доступен отдельно в поле `fps`.

В релизном Minecraft 1.21.11 переключение `afk` → `minimized`
изменило одну строку `options.txt`. Возврат к `afk` восстановил файл
побайтно. В тестовом мире с ограничением 30 FPS
`minecraft_get_performance` вернул лимит 30 и причину `none`.

Для `max_fps`, `inactivity_fps_limit`, `vsync` и `vignette` ответ `persisted: true` подтверждает
атомарную замену выбранной записи или наличие нужного значения в файле. Прочие строки и окончания
строк сохраняются. Для `vignette` в непустом файле нужна версия `4651` или новее. При более старой
или отсутствующей версии сначала сохраните настройки видео в Minecraft. Иначе при загрузке игра
пересчитает `vignette` из старого графического режима. При отказе атомарной замены MCP пытается
вернуть прежнее значение в клиенте. Этот путь работает с обычным файлом `options.txt` размером до 8 МиБ.

Для остальных видеонастроек Minecraft сохраняет файл целиком. Здесь `persisted: true` подтверждает,
что последнее вхождение точного ключа после ванильной записи содержит выбранное значение.
Повреждённое значение в этой строке не подтверждает сохранение. При сбое после этой строки часть
остальных настроек может быть потеряна. Если изменённое значение не удалось подтвердить, MCP пытается
восстановить прежнее значение в клиенте и повторно сохранить файл.

Для Strange Visuals открыты отдельные логические, дробные и перечисляемые настройки `aspectratio`,
`optimization` и `screenfilters`. `kuruma_get_feature_settings` показывает установленные функции и
точные идентификаторы параметров. Запись доступна для видимых настроек и конфигурации с разрешёнными
изменениями. Числа должны попадать в диапазон параметра. Если у него задан шаг, используется то же
округление, что в GUI. Включённость функций доступна для чтения.

Например, аргументы `{"feature":"aspectratio","setting":"usepreset","value":true}` выбирают режим
пресета. После изменения ответ содержит `persistence: "scheduled"`, а `client.json` и активный профиль
сохраняются через обычный цикл конфигурации Strange Visuals. Состояние `scheduled` означает постановку изменения
на сохранение. При повторном вызове с тем же итоговым значением ответ содержит `"unchanged"`.

## Проверка из PowerShell

Запустите Minecraft с токеном и выполните команды из другой вкладки PowerShell с тем же значением
`KURUMA_MCP_TOKEN`. Для старой версии протокола достаточно `initialize`, затем
`notifications/initialized` и вызова инструмента:

```powershell
$mcpUrl = 'http://127.0.0.1:32187/mcp'
$mcpHeaders = @{
    Authorization = "Bearer $env:KURUMA_MCP_TOKEN"
    Accept = 'application/json, text/event-stream'
}

function Invoke-KurumaMcp ($Message) {
    Invoke-RestMethod -Uri $mcpUrl -Method Post -Headers $mcpHeaders `
        -ContentType 'application/json' -Body ($Message | ConvertTo-Json -Depth 8 -Compress)
}

$mcpInit = Invoke-KurumaMcp @{
    jsonrpc = '2.0'; id = 1; method = 'initialize'
    params = @{
        protocolVersion = '2025-11-25'; capabilities = @{}
        clientInfo = @{ name = 'powershell'; version = '1' }
    }
}
$mcpHeaders['MCP-Protocol-Version'] = $mcpInit.result.protocolVersion
Invoke-KurumaMcp @{ jsonrpc = '2.0'; method = 'notifications/initialized' } | Out-Null
$mcpVideo = Invoke-KurumaMcp @{
    jsonrpc = '2.0'; id = 2; method = 'tools/call'
    params = @{ name = 'minecraft_get_video_settings' }
}
$mcpVideo.result.structuredContent.settings.max_fps
```

Изменить ограничение можно инструментом `minecraft_set_video_setting` с аргументами
`{"setting":"max_fps","value":120}`. Значение `260` в этом поле означает «Без ограничений».
Аргументы `{"setting":"inactivity_fps_limit","value":"minimized"}` выбирают снижение лимита при
сворачивании окна.
