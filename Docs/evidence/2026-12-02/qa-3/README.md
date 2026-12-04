# Игровой проход qa-3, 2026-12-02 (агент `qa-3`)

Клиент Fabric 1.21.11 из ветки `agent/qa-3`, экран 1920×1080 (кадры сжаты до 1600 по ширине, JPEG), программный GL (1–3 кадра/с), мир «New World», дисплей 149.
Пять запусков по ≤300 с. Сложность мира — Normal (в Peaceful `/summon` монстров не работает); цели — хаски без ИИ (`NoAI`), убитые ударом игрока (см. ниже).
В журналах запусков нет исключений Strange Visuals, ошибок шейдеров и миксинов (из ошибок — окружение: звук, Realms). Для кадров Kill Effect и вида залпа
использовался временный перехват в коде (подстановка значений настроек из файла и строка диагностики) — в коммит он не вошёл.

## Kill Effect

| Кадр | Что показывает |
| --- | --- |
| [kill-kill-command-no-form](kill-kill-command-no-form.jpg) | `/kill` по хаску: формы эффекта нет, только ванильные белые клубы смерти. Эффекты варианта «Pulse» стартуют, когда видна смерть цели, по которой бил игрок; команда этого не делает |
| [Сгорание 1](kill-burn-1-hit.jpg), [2](kill-burn-2-flames.jpg), [3](kill-burn-3-ash.jpg), [4](kill-burn-4-ash-fading.jpg) | удар → оранжевые языки пламени и обугленное тело с тлеющими прожилками → раскалённые кубики, остывающие в пепел. Цвет — `burncolor` FF7A1E, в блок уходит (1,0; 0,478; 0,118) |
| [Заморозка 1](kill-freeze-1.jpg), [2](kill-freeze-2-shards.jpg), [3](kill-freeze-3-melt.jpg) | голубой лёд поднимается по телу, глыбы откалываются, падают и тают (`freezecolor` A0DCFF) |
| [Сингулярность 1](kill-singularity-1.jpg), [2](kill-singularity-2.jpg) | чёрный горизонт, диск и кольцо (`singularitycolor` FFA64D), тело затягивается; кадры сняты после исправления блока параметров (ADR-0338) |
| [Вид залпа «Искра»](kill-volley-sparkle.jpg) | четырёхконечные звёзды залпа (ADR-0331) |
| [Вид залпа «Блик объектива»](kill-volley-lens-flare-1.jpg), [2](kill-volley-lens-flare-2.jpg) | мягкие диски с лучами |
| [«Пепел и молния» стиля 9](kill-style9-ash-and-lightning.jpg) | столб молнии на месте цели и серые частицы пепла (ADR-0313) |

## Меню и стили

| Кадр | Что показывает | Результат |
| --- | --- | --- |
| [style7-home-ambient-sparkle](style7-home-ambient-sparkle.jpg) | стиль 7, главная; на заднем плане частицы мира «Искра» (розовые четырёхконечные звёзды, `ambientparticles`, вариант «Pulse») | OK |
| [style7-activity](style7-activity.jpg) | «Активность»: сетка, «3 min Today / Last 7 days / 1 d Streak / 3 min Total» | OK |
| [style7-configs](style7-configs.jpg) | «Конфиги» (страница 3 рейки) | OK |
| [style7-friends](style7-friends.jpg) | «Друзья»: «No friends yet», поле имени и «Add» | OK |
| [style7-themes](style7-themes.jpg) | «Темы»: список «Menu style» | OK |
| [hud-editor-style7-before](hud-editor-style7-before.jpg) / [after](hud-editor-style7-after.jpg) | редактор HUD стиля 7: подсказка «Alt: no snapping…» лежала на панелях верхнего ряда (бинды, броня); после ADR-0337 стоит под рядом | дефект исправлен |
| [style1-menu-style-dropdown](style1-menu-style-dropdown.jpg) | стиль 1, выпадающий «Menu style»: Mio, Linken, Linken Panel, System, Soup (текущий), Rain, Strange Beta, Strange Legacy, Strange Legacy New, Pulse | OK |
| [emoji-palette-ctrl-period](emoji-palette-ctrl-period.jpg) | Ctrl+. в чате: палитра «Emoji», «Click to insert, Shift keeps…» | OK |
| [emoji-chat-line](emoji-chat-line.jpg) | в строке `:heart:` стал картинкой; `:fire:` остался текстом, потому что скрипт ввода дописал букву перед двоеточием (граница кода по ADR-0329 соблюдена) | OK |

## Стартовые экраны и списки серверов

Локальная заглушка ответа на опрос (`/tmp`, не в репозитории): `127.0.0.1:25601` отвечает сразу («Test Lobby», 3/20), `:25602` отвечает через 9 с и объявляет версию 1.8.9
(«Old Survival»), `:25603` закрыт («Offline Realm»); плюс рассылка локальной игры («Cave Co-op (LAN)»).

| Кадр | Что показывает |
| --- | --- |
| [title-style5](title-style5.jpg) | заголовок стартового экрана 5: «kuruma.», часы, «Welcome back», кнопки «Multiplayer / Singleplayer / Options / Quit» |
| [list-style5-1](list-style5-1.jpg), [2](list-style5-2.jpg) | список серверов стиля 5: у «Test Lobby» и «Offline Realm» уже статусы, у «Old Survival» ещё «Pinging…» |
| [list-style5-4](list-style5-4.jpg) | все три опрошены: «3/20 5 ms», «1.8.9» (красным, несовместимая версия), «Can't connect» — **статусы сменяют «Опрос…» (ADR-0285 подтверждён)** |
| [title-style8](title-style8.jpg) | заголовок стартового экрана 8: марка, «Free to use, Yours to shape.», четыре строки |
| [list-style8-1](list-style8-1.jpg), [2](list-style8-2.jpg), [4](list-style8-4.jpg) | список стиля 8, четыре карточки: «Test Lobby» с задержкой 7 мс, «Old Survival» сначала «Pinging…», потом «Legacy survival (old version)» и «1.8.9», «Offline Realm» без связи, «Cave Co-op (LAN)» |
