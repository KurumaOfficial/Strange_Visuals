# Спорное по авторским правам

Решение владельца 2026-12-02 12:48: «верни все звуки и все остальное, все спорное с авторскими правами оставляй просто указывай в нашем документе». Это и есть тот документ.

Правило для всех агентов и срезов: ассет, права на который спорны (чужой продукт, неустановленный автор, ассет, который эталон сам позаимствовал), **переносится как обычно** и записывается сюда одной строкой: что, откуда, чьи права могут быть, где лежит, где решение. Ничего не удалять и не заменять из-за прав без отдельного решения владельца. Происхождение по-прежнему фиксируется в `provenance.txt` и `THIRD_PARTY_NOTICES.md`; запрет названий модов и клиентов в коде (`verifyModNames`) действует как раньше — он про имена в коде, а не про права.

| Что | Откуда | Чьи права могут быть | Где лежит | Решение |
| --- | --- | --- | --- | --- |
| Звуки меню стиля 9: `hl2`, `css`, `cod`, `quake`, `stalker`, `steam`, `whatsapp`, `vk`, `icq`, `rise` (в эталоне `neverlose`), `kaban` | Mio (`_mio_ref`) | Valve (Half-Life 2, Counter-Strike: Source, Steam), Activision (Call of Duty), id Software (Quake), GSC Game World (S.T.A.L.K.E.R.), Meta (WhatsApp), VK, ICQ, авторы чит-клиента; `kaban` — автор не установлен | `modules/hooks/src/main/resources/assets/kuruma/sounds/style9/` | возвращены 2026-12-02 по решению владельца ([ADR-0396](ADR/0396-style9-menu-sounds.md)); удаление `fcf54f8f` отменено коммитом-откатом |
| Остальные 10 звуков меню стиля 9 (`hover`, `click`, `rclick`, `blip`, `blip2`, `pickup`, `pickup2`, `bodysplat`, `warning`, `toolbox`) | Mio | автор эталона или неустановленный; `bodysplat` и `toolbox` по имени могут быть звуками игр | там же | перенесены ([ADR-0396](ADR/0396-style9-menu-sounds.md)) |
| Шейдеры, взятые как есть (рук, неба, «Хэллоуин», Kill Effect, «Шахед», погода, размытие карточек HUD) | Pulse, Pulse 2.0 | владелец снимка и частично неустановленные авторы | `modules/render/src/main/resources/assets/kuruma/shaders/` | риск принят владельцем 28.11 ([ADR-0180](ADR/0180-style6-shader-sources.md), [ADR-0201](ADR/0201-style6-sky-halloween.md), [ADR-0374](ADR/0374-style6-shahed-volume-shaders.md), [ADR-0369](ADR/0369-shader-weather.md), [ADR-0382](ADR/0382-style6-hud-background-blur.md)) |
| Шейдеры FlowerLegit | FlowerLegit | неустановленный автор клиента | там же | риск принят владельцем ([ADR-0208](ADR/0208-flower-shader-sources.md)) |
| Шейдеры Strange 2.0 (15 фонов меню, небеса, контуры руки) | Strange 2.0 | Strange (all rights reserved) и авторы шейдеров с Shadertoy-подобных источников | там же | взяты по решению владельца ([§3 HANDOFF](HANDOFF_2026-12-02.md)) |
| Звуки удара, сцен Kill Effect, погоды, «Хэллоуина» | Pulse 1 и 2.0 | автор эталона или неустановленный | `modules/hooks/.../sounds/` | перенесены побайтно ([аудит](audit/2026-12-02-pulse-sounds.md)) |
| Звуки клипов рук (6 записей) | Linken | неустановленный | `modules/hooks/.../sounds/handclip/` | перенесены ([ADR-0389](ADR/0389-hand-clips-sounds-and-game-check.md)) |
| 414 эмодзи-картинок чата | Pulse 2.0 | набор эмодзи эталона; исходный набор (вид Apple/Twemoji/другой) не установлен | `assets/kuruma/textures/emoji/` | перенесены ([ADR-0329](ADR/0329-chat-emoji-display.md)) |
| 84 модели косметики, плащи-картинки, граффити, эмоции | Pulse, Linken | автор эталона; часть плащей — изображения неустановленного происхождения | `assets/kuruma/` (косметика) | перенесены; публикация изображений плащей — открытое решение владельца ([ADR-0236](ADR/0236-picture-capes.md)) |
| Звуки и картинки стартовых экранов, GIF-фоны | Pulse, Strange, Linken | авторы эталонов, часть — неустановленные | `modules/menu-screens/...` | перенесены |

Если найдено новое спорное — добавить строку сюда в том же коммите, что и ассет.
