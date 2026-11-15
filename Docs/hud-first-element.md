# HUD: контракт, первый элемент и уровень доказательства

## Что в коде

| Слой | Что |
|---|---|
| `api` | `HudElement` (`id`, `render(GuiGraphics)`), `HudRenderer` (`add`, `remove`, `render`) |
| `core` | `HudRendererService` — массив на кадр, ноль аллокаций, сбой элемента не роняет HUD |
| `hooks` | `GuiMixin` — `@Inject` на `TAIL` `Gui.render(GuiGraphics, DeltaTracker)` |
| `features-client` | `WatermarkFeature` (`watermark`, включена по умолчанию): панель + текст «Kuruma» в левом верхнем углу |

## Доказано логом

```text
[kuruma/hud] HUD elements: 1
[kuruma/watermark] Watermark drawn: panel=true, text=true, width=36, textWidth=28
Kuruma runtime ready: 6 features from 2 modules
```

Что это значит по пунктам:

- миксин применяется, ошибок Mixin нет;
- элемент зарегистрирован и вызывается в кадре;
- `KurumaRender.fill` вернул `true` — панель ушла в render state;
- `KurumaRender.text` вернул `true` — текст ушёл в render state;
- ширина строки «Kuruma» на 14 px равна **28** — атлас загрузился и метрики читаются (в dev шрифт
  берётся классовым лоадером, поэтому та же проблема, что у шейдеров в `Fix/003`, его не касается);
- исключений нет: `HudRendererService` логирует сбой элемента, таких записей нет.

## Чего доказать не удалось и почему

Пиксель на снимке. Это ограничение среды, а не кода:

- тестовое сохранение содержит мёртвого игрока, `quickPlay` открывает экран смерти, а на `Screen`
  `Gui.render` не вызывается;
- удалить сохранение и создать новый мир нельзя: клики мышью до GL-окна не доходят
  (`SetCursorPos` + `mouse_event`, `PostMessage`, перехват фокуса через `AttachThreadInput` — все три
  способа проверены, заголовочный экран не реагирует);
- `CopyFromScreen` для снимков не годится (снимает чужое окно), поэтому используется `PrintWindow`.

## Как закрыть

Одно действие руками: создать в `devrun` новый плоский мир в творческом режиме. После этого
`PrintWindow`-снимок даст пиксель, и пункт «панель и текст видны» перейдёт из логового
доказательства в визуальное.
