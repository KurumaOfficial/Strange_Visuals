# Strange 2.0 (стиль 8) — игровые кадры, 28 ноября 2026

Клиент из ветки `agent/strange2-port` (коммиты носимого света и Ambience), Xvfb 1920×1080,
программная отрисовка, мир «New World» из `devrun/run`. В конфиге включены `screenfilters`
с группой `ambience` (образ Cinematic, остальное по умолчанию) и `lightwear`: Halo, Seraph, Runes.

| Кадр | Что проверено |
| --- | --- |
| `look-cinematic-first-person.png` | Мир с образом Cinematic до рук: кадр строится, ошибок шейдеров и пурпурных примитивов нет. Совпадение формул доказано отдельно (`tools/verify/ambience_port_check.py`, ADR-0192). |
| `lightwear-and-look-front.png`, `lightwear-front-crop.png` | Вид спереди (F5): поля Halo над головой, крылья Seraph по бокам, пластины Runes. |
| `lightwear-and-look-back.png`, `lightwear-back-crop.png` | Вид сзади сверху: свисающие поля Halo, перья Seraph, пластины Runes вокруг игрока. |

Кадров Strange для сравнения нет (клиент Strange не запускался). Совпадение геометрии со Strange
доказано выводом вершин (ADR-0191), не этими кадрами. Не проверены в игре: остальные шесть форм,
кукла меню ESC, туман и пресеты времени стиля 8 (покрыты тестами).
