# HUD: контракт и первый элемент

## Что в коде

| Слой | Что |
|---|---|
| `api` | `HudElement` (`id`, `render(GuiGraphics)`), `HudRenderer` (`add`, `remove`, `render`) |
| `core` | `HudRendererService` — массив на кадр, без аллокаций, сбой элемента не роняет HUD |
| `hooks` | `GuiMixin` — `@Inject` на `TAIL` `Gui.render(GuiGraphics, DeltaTracker)` |
| `features-client` | `WatermarkFeature` (`watermark`, включена по умолчанию) — рисует панель 200×24 в левом верхнем углу |

## Что проверено логом (факты)

```text
[kuruma/hud] HUD elements: 1
[kuruma/watermark] HUD panel drawn: true
Kuruma runtime ready: 6 features from 2 modules
```

- миксин применяется, ошибок Mixin нет;
- элемент регистрируется и вызывается в кадре;
- `KurumaRender.fill` внутри HUD-прохода возвращает `true`, исключений нет.

## Что ещё не подтверждено снимком

Пиксель на экране. Причина техническая: тестовый мир `New World` убивает игрока при загрузке, а
экран смерти — это `Screen`, на котором `Gui.render` не вызывается. Клик по «Respawn» не проходит:
`SetCursorPos` + `mouse_event` и `PostMessage` не срабатывают, вероятно из-за масштабирования
экрана (физические и логические координаты окна расходятся). `CopyFromScreen` для снимков не
годится вовсе — он снимает чужое окно; используется `PrintWindow`.

## Как закрыть

1. Живой кадр: в `devrun` создать плоский мир в творческом режиме (один раз, руками).
2. `PrintWindow`-снимок: панель 200×24 в левом верхнем углу.
3. Затем текст: `KurumaFonts` в dev грузит атласы через `ResourceManager` — у шейдеров та же
   причина отказала (`Fix/003`), поэтому шрифты проверяются отдельным шагом.
