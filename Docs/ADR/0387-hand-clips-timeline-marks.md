# ADR-0387 — Клипы рук: метки таймлайна (`hide_item`, `keep_arm_tuning`, `start_mesh_animation`), клипы питомцев, шлемов и тележек, бег боком

**Статус:** принято · 2026-12-02 · ветка `agent/hand-clips-3`. Продолжает [ADR-0326](0326-hand-clips-items-and-dual-hands.md) («Не сделано: `hide_item`, `keep_arm_tuning`, `start_mesh_animation`, звуки…»).

## Метки таймлайна

Каждый клип несёт `timeline` — записи «время → метки через `;`». Подсчёт по обоим файлам клипов (набор Pulse 2.0, 213 клипов): `anim_speed_X` — 159, `dual_handed` — 84,
`use_keyframes_v2` — 46, `keep_arm_tuning` — 15, `hide_offhand_if_empty` — 18, `start_mesh_animation` — 8, `start_if_offhand_item` — 7, `stop_if_offhand_item` — 8, `disable_arm_tuning` — 7, `hide_item` — 2,
`suppress_mesh_animation` — 2, `*_switch_item_*` — около 20, `change_to_hamster*` — около 15, `play_hamster_sound_*` — 12, прочие — единицы.

| Метка | Где в данных | Что сделано |
| --- | --- | --- |
| `keep_arm_tuning` | `new_punch_*` (пустая рука), `use_trident_throw`, `full_block_mining_*`, `interact`, `spatial_compat_animation` | **сделана**: пока метка действует (с первой записи, где она стоит, до конца клипа), клип не убирает позу руки ([ADR-0386](0386-hand-clips-item-and-arm-poses.md)); `ClipFile.Clip.keepsArmTuning(время)` |
| `hide_item` | `use_spear_pose_3_right/left` (вместе с `dual_handed`) | **сделана**: пока метка действует, предмет **другой** руки не рисуется. Смысл взят у Linken (`applyHideItemEffect`: прячет предмет противоположной руки от «исходной»); у Pulse 2.0 рядом есть отдельная `hide_opposite_hand_item`, и сверить, значит ли `hide_item` то же самое, нечем (нативный код). `HandClipPlayer.itemHidden(рука)` |
| `disable_arm_tuning` | езда на лошади, хождение по воде | не нужна: клип в любом случае убирает позу руки, это поведение по умолчанию (ADR-0386) |
| `start_mesh_animation`, `suppress_mesh_animation`, `lock_mesh_animation` | лук, арбалет, ножницы (8 клипов) | **не применима** ([ADR-0442](0442-hand-clips-two-handed-map-and-mesh-animations.md)): это запуск анимации сетки самого предмета (модель лука со скелетом, ножницы с кольцами) в моделях Bedrock эталона; у нас предметы — ванильные модели без костей. Метка разобрана как часть таймлайна и ничего не делает. Видимое следствие: лук и ножницы клипов двигаются рукой, а не сеткой |
| `*_switch_item_*`, `show/hide_offhand_if_empty`, `*_if_offhand_item` | лук (стрела во второй руке), осмотр, питомцы | `*_switch_item_*` и `*_offhand_if_empty` **сделаны 2026-12-04** ([ADR-0441](0441-hand-clips-item-marks-and-offhand-arm.md)); `*_if_offhand_item` (клипы питомцев и осушения) не сделаны |
| `change_to_hamster*`, `play_hamster_sound_*` | клипы `hamster_*` | не применимы (см. ниже) |

## Клипы питомцев, шлемов и тележек

- **Питомцы**: клипы `hamster_*` (13), `pet_inspect`, `inspect_baby_wolf_*`, `inspect_blob_mob_*`, `golden_dandelion_inspect*` и предметы таблицы `adorablehamsterpets:cheese`, `handanim:baby_carry_*` (30 записей):
  всё это сопровождает предметы и существ чужих модов (мод хомяков, «носимые детёныши» самого Pulse); в игре без этих модов нет ни предмета, ни существа, к которым клип привязан.
  Ванильное — `minecraft:golden_dandelion` (осмотр `golden_dandelion_inspect`, запись с размером 1,26): поза предмета из таблицы теперь применяется; клип осмотра по нему не подключён
  (в таблице он — тип `inspect`, то есть на клавишу осмотра; общая клавиша осмотра играет `new_inspect_*`).
- **Шлемы**: клипов шлемов в данных нет (`hand_in_daggers` и `hand_in_sword` — не шлемы).
- **Тележки**: клипов тележек в данных нет; есть записи таблицы `MINECART`, `BOAT`, `CHEST` с позой предмета в руке (применяется, [ADR-0386](0386-hand-clips-item-and-arm-poses.md)) и «прокси» (`chestProxy`, `paddleProxy`) —
  отдельные модели весла, сундука и вагонетки в руке в эталоне; их у нас нет, в руке вагонетка и лодка — ванильные предметы.
Итог: в эталоне нет ни одного клипа шлема или тележки, ванильных питомцев-клипов нет; остаток по ним закрыт как «нет в эталоне / чужие моды».

## Бег боком

В игре («Клипы рук», режим бега) условие «боком» не срабатывало никогда: оно требовало, чтобы боковой толчок был в 1,5 раза больше переднего, а бег возможен только при переднем толчке, и игра
нормализует диагональ (W+A даёт 0,71 и 0,71). Теперь бег «боком», если боковой толчок не меньше половины переднего (`HandTweaksFeature.sprintStrafes`, тест в `HandClipCuesTest`):
`handanim_moves_sprint_left/right` играют при беге по диагонали. Ходьба боком (клипы ходьбы, выключены по умолчанию) осталась с прежним условием: она может идти чисто боком.
