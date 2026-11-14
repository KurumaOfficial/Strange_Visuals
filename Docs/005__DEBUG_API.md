# 005 — Debug API and MCP

> **Статус:** `ACTIVE`  
> **Доступно только в:** `kuruma-<version>-debug.jar`  
> **Модуль:** `kuruma-devtools`

Debug bundle поднимает локальный HTTP-сервер и MCP JSON-RPC endpoint. Он предназначен для
автоматического тестирования, скриншотов и управления клиентом без участия пользователя.

Release bundle не содержит `kuruma-devtools`, поэтому API, per-frame логи и MCP в нём отсутствуют.

---

## 1. Запуск

```powershell
.\gradlew.bat build
```

Артефакты:

```text
build/libs/kuruma-<version>.jar         # release
build/libs/kuruma-<version>-debug.jar   # debug + devtools
```

При старте debug-клиента в лог пишется:

```text
Kuruma debug API: http://127.0.0.1:8765 token=<token>
Kuruma frame log: .../config/kuruma/debug/frames.log
```

Токен также можно задать заранее:

```text
-Dkuruma.debug.api.token=my-token
-Dkuruma.debug.api.port=8765
-Dkuruma.debug.api=false
-Dkuruma.debug.frames=false
```

Сервер слушает только `127.0.0.1`. Все запросы, кроме `/health`, требуют заголовок
`X-Kuruma-Token` или query-параметр `?token=`.

---

## 2. HTTP API

### `GET /health`

Без токена. Возвращает вариант сборки и путь к frame-логу.

### `GET /state`
Возвращает `bindable` и `bind` для каждой фичи (module-level байнд, `-1` = не задан).

Снимок состояния: frame, fps, frame time, screen, GUI scale, тема, локальный игрок (`player`:
gamemode, onFire, fireTicks, fireImmune, health, x/y/z/yaw/pitch), состояние `FireOverlayService`
(`fireOverlay`: active, hidden, yOffset, alpha), `frustum` probe, список фич и значений настроек.

```powershell
Invoke-RestMethod http://127.0.0.1:8765/state `
  -Headers @{ 'X-Kuruma-Token' = '<token>' }
```

Поле `frustum` содержит счётчики `FrustumProbe`:

| Поле | Значение |
|---|---|
| `frames` | число `END_EXTRACTION` кадров |
| `null` | кадры с `frustum() == null` |
| `present` | кадры с непустым frustum |
| `frontBoxVisible` / `backBoxVisible` | 0.5-блоковые AABB в 4 блоках перед/за камерой признаны видимыми |
| `frontPointVisible` / `backPointVisible` | те же точки через `pointInFrustum` |
| `recreatedMismatch` | расхождения `WorldCullFrustum` (view + cullProjection) с vanilla `Frustum` |

В здоровом кадре `null=0`, `frontBoxVisible=frames`, `backBoxVisible=0`, `recreatedMismatch=0`.
`frustum_reset` обнуляет счётчики; probe живёт только в `kuruma-devtools` и отсутствует в release bundle.

### `POST /command`

Тело — JSON с полем `command`.

| Команда | Аргументы | Действие |
|---|---|---|
| `open_menu` | — | открыть меню Kuruma |
| `close_menu` | — | закрыть текущий screen |
| `menu_tab` | `tab` (`home`/`personal`/`features`/`search`, default `home`), `query` (optional for `search`) | переключить вкладку Theme 1 без координатных кликов; `search` открывает результаты с заданным запросом |
| `text` | `value` | отправить строку в `Screen.charTyped`; используется для детерминированного ввода в поиск/профили |
| `hide_gui` | `hidden` | скрыть/показать HUD через `options.hideGui` |
| `raw_pose` | `enabled` (optional, default `true`) | включить/выключить identity-pose raw vertex paths для A/B проверок визуала и frame time |
| `gui_bounds` | `enabled` (optional, default `true`) | включить/выключить кэш `ScreenRectangle` в GUI render states; при `false` границы и ширина текста пересчитываются на каждый `bounds()`, как до оптимизации |
| `ghost_raw` | `enabled` (optional, default `true`) | включить/выключить raw-вершины TargetRender Ghosts при identity pose; при `false` используется старый PoseStack/Matrix4f путь |
| `panel_batch` | `enabled` (optional, default `true`) | включить/выключить объединение панелей ModulesList в один multi-quad state; при `false` каждая строка отправляется отдельным состоянием |
| `text_batch` | `enabled` (optional, default `true`) | включить/выключить объединение строк ModulesList одного шрифта в один text state; при `false` каждая строка отправляется отдельно |
| `frustum_reset` | — | сбросить счётчики `FrustumProbe` (кадры, null, front/back, recreated mismatch) |
| `trail_cull` | `enabled` (optional, default `true`) | включить/выключить frustum culling сегментов Trails для A/B; `false` — старый путь без отсечения |
| `clear_chat` | — | очистить историю чата (для чистых capture) |
| `clear_toasts` | — | очистить стек toast-уведомлений (recipe/advancement) для чистых capture |
| `hit_result` | — | текущий `Minecraft.hitResult`: тип, позиция, блок или сущность |
| `clouds` | `mode` (`OFF`, `FAST`, `FANCY`; optional, default `OFF`) | Sets the client cloud render mode for deterministic world captures. |
| `vanilla_particles` | `mode` | `ALL`, `DECREASED` или `MINIMAL`; скрыть ванильные частицы для чистых capture |
| `set_setting` | `feature`, `setting`, `value` | изменить настройку; для `KEYBIND` значение — GLFW key code |
| `set_feature` | `feature`, `enabled` | включить/выключить фичу и сохранить состояние |
| `set_bind` | `feature`, `key` | задать module-level байнд (`key=-1` очищает); ключ или mouse button, сохраняется в конфиг |
| `select_slot` | `slot` | выбрать слот хотбара 0..8 без использования предмета |
| `server_command` | `value` | выполнить команду от локального игрока (vanilla или Fabric client command) |
| `tablist` | `visible` | принудительно показать/скрыть ванильный tab list (для capture) |
| `friend` | `action` (`add`/`remove`/`clear`/`list`), `name` (optional) | изменить persistent friend list; без `name` берётся имя локального игрока |
| `client_user` | `action` (`add`/`remove`/`clear`/`list`), `name` (optional) | изменить persistent client-user list; без `name` берётся имя локального игрока |
| `client_players` | — | список клиентских игроков (для harness) |
| `target` | `name` (optional), `distance` (optional), `remove` (optional) | создать client-side `RemotePlayer` с заданным именем для TargetHud capture; `remove=true` удаляет его |
| `target_use` | `progress` (optional, 0..1) | выдать debug-target golden apple, включить use и выставить прогресс, чтобы снять TargetHud item-use arc |
| `target_hit` | — | Симулирует удар по debug-target: `hurtTime=10` и `-1` HP, чтобы снять TargetHud particle golden без серверной сущности |
| `click` | `x`, `y`, `button` | клик в GUI-координатах |
| `key` | `key`, `action`, `modifiers` (optional) | GLFW key press; событие также проходит через `KeyInputService`; `modifiers` передаются в screen `KeyEvent` (Ctrl = 2, Shift = 1) |
| `use_item` | `slot` (optional) | использовать предмет в основной руке; при `slot` 0..8 сначала выбрать слот |
| `attack` | — | атаковать сущность под прицелом через `MultiPlayerGameMode.attack`; также запускает smoke `HitBubbles`/`HitParticles` |
| `jump` | — | прыгнуть с земли через `LocalPlayer.jumpFromGround` (для smoke JumpCircles) |
| `totem` | — | вызвать custom-эффект TotemParticles у локального игрока (для smoke) |
| `move` | `x`, `y`, `z` (optional) | задать `deltaMovement` игрока для smoke-движения (Trails) |
| `perspective` | `mode` (optional) | `FIRST_PERSON`, `THIRD_PERSON_BACK` или `THIRD_PERSON_FRONT`; по умолчанию `THIRD_PERSON_BACK` |
| `screenshot` | `path` (optional) | снять PNG с main render target |
| `logs` | `limit` (optional) | последние строки debug-лога |

Пример:

```powershell
$headers = @{
  'X-Kuruma-Token' = '<token>'
  'Content-Type'   = 'application/json'
}

Invoke-RestMethod http://127.0.0.1:8765/command -Method Post -Headers $headers `
  -Body '{"command":"set_setting","feature":"theme","setting":"thememode","value":"LIGHT"}'
```

`set_setting` поддерживает `BOOLEAN`, `INTEGER`, `FLOAT`, `DOUBLE`, `STRING`, `ENUM`, `COLOR` и
`MULTI_COLOR` (массив из 4 ARGB int).

### `GET /logs?limit=200`

Возвращает кольцевой буфер debug-логов.

### `POST /mcp`

JSON-RPC 2.0 endpoint для MCP-клиентов. Реализованы:

- `initialize`
- `tools/list`
- `tools/call`
- `ping`
- `notifications/initialized`

MCP tools:

| Tool | Аргументы |
|---|---|
| `kuruma_get_state` | — |
| `kuruma_open_menu` | — |
| `kuruma_close_menu` | — |
| `kuruma_set_setting` | `feature`, `setting`, `value` |
| `kuruma_set_feature` | `feature`, `enabled` |
| `kuruma_set_bind` | `feature`, `key` |
| `kuruma_select_slot` | `slot` |
| `kuruma_server_command` | `value` |
| `kuruma_click` | `x`, `y`, `button` |
| `kuruma_key` | `key`, `action` |
| `kuruma_screenshot` | `path` |
| `kuruma_get_logs` | `limit` |

Пример:

```powershell
$body = '{"jsonrpc":"2.0","id":1,"method":"tools/call","params":{"name":"kuruma_get_state","arguments":{}}}'
Invoke-RestMethod http://127.0.0.1:8765/mcp -Method Post -Headers $headers -Body $body
```

---

## 3. Per-frame log

Debug bundle пишет один лог-кадр на каждый отрендеренный кадр:

```text
frame=2747 fps=60.4 dt_ms=16.561 screen=net.minecraft.client.gui.screens.TitleScreen gui_scale=2 gui=427x240
```

Файл: `config/kuruma/debug/frames.log`. Запись сбрасывается на диск каждые 60 кадров.
Консольный INFO-лог throttled до одного сообщения в секунду, чтобы не забивать консоль.

---

## 4. Screenshots

`POST /command {"command":"screenshot"}` возвращает путь и `pending=true`. PNG появляется после
следующего кадра в `config/kuruma/debug/screenshots/`. Это позволяет AI-агенту проверять GUI без
участия пользователя.

---

## 5. Рекомендуемый цикл AI-тестирования

1. Запустить debug bundle.
2. Прочитать токен из лога.
3. `GET /state` — убедиться, что core инициализирован.
4. `open_menu`.
5. `GET /state` — проверить `screen=Theme1Screen`.
6. `menu_tab` (`home`/`personal`/`features`) — детерминированно открыть нужную вкладку Theme 1; координатные `click` нужны только для строк, полей и кнопок внутри вкладки.
7. `set_setting` / `click` — изменить состояние.
8. `screenshot` — получить PNG.
9. `GET /logs` — проверить ошибки и последние кадры.
10. Повторить.

---

## 6. Ограничения

- API доступен только на `127.0.0.1` и только в debug bundle.
- `screenshot` асинхронный: файл появляется после следующего кадра.
- MCP реализован как HTTP JSON-RPC, а не stdio-transport.
- Debug API не является частью публичного API и может меняться.
