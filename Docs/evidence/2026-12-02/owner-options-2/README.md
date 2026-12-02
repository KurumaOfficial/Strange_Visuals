# Кадры решений владельца 2026-12-02 10:01 (агент `owner-options-2`)

Клиент 1.21.11 из ветки `agent/owner-options-2`, 1920×1080 (масштаб интерфейса 2), программный GL, мир «New World», дисплей 147. Один запуск: сборка с ограниченным набором стилей (`-Pkuruma_gui_styles=style3,style6 -Pkuruma_hud_styles=style6`), `-PquickPlay="New World" -Pprofile`. Сценарий и выводы — [ADR-0380](../../../ADR/0380-owner-options-2-game-check.md), цена — [ADR-0381](../../../ADR/0381-deferred-world-cost.md).

| Файл | Что показывает |
| --- | --- |
| [world-A-off.jpg](world-A-off.jpg), [crop-A-off.jpg](crop-A-off.jpg) | Fog Blur выключен (F6): мир и стены чанков резкие |
| [world-B-sharp.jpg](world-B-sharp.jpg), [crop-B-sharp.jpg](crop-B-sharp.jpg) | Fog Blur включён, расстояние 0, «Размывать рисунки мода в мире» **выкл.** (по умолчанию): мир размыт, стены чанков резкие |
| [world-C-blur.jpg](world-C-blur.jpg), [crop-C-blur.jpg](crop-C-blur.jpg) | то же, настройка **вкл.**: стены размыты вместе с миром, как раньше |
| [run1-design-log.txt](run1-design-log.txt) | журнал: сборка предлагает только стили 3 и 6; «Дизайн» меню — `[NATIVE, STYLE6]`, HUD — `[NATIVE, STYLE6]`; устаревшие `STYLE4`/`STYLE7` из конфига заменены на `NATIVE` |
| [run1-profile.txt](run1-profile.txt) | разделы `world/*` счётчиков `Timings` по окнам по 10 с: `late-blur`, `late-after_blur`, `flush`, слушатели |

Между кадрами шло игровое время: цвет неба в кадре B другой — сравнивать надо линии. Кадра строки «Дизайн» в меню нет: два дополнительных запуска убиты по нехватке памяти на машине (ADR-0380).
