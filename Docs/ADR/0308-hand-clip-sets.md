# ADR-0308 — Наборы клипов рук: Pulse 2.0 и Punchy (Linken)

**Статус:** принято · 2026-12-02. Уточняет [ADR-0298](0298-punchy-hi-axes-other-clips.md).

## Ложатся ли клипы Punchy на механизм первого лица

Да. Сверка двух файлов `player.animation.json` (`tools` одноразовой проверкой по JSON):

| | Pulse 2.0 | Punchy (Linken) |
|---|---|---|
| Клипов | 213 | 193 |
| Кости | `right_arm` (209), `left_arm` (192), `itemgrip_right` (138), `itemgrip_left` (116), `camera` (1) | те же, без `camera` в клипах |
| Только в Pulse | 20: `newhorse_*`, `disable_handanim_moves_*`, `handanim_moves_*`, `pet_inspect`, `use_bow_shoot_*`, `inspect_blob_mob_*`, `spatial_compat_animation` | — |
| Отличаются телом | `attack_test`, `hamster_throw_charge_head`, `hamster_throw_charge_left_shoulder`, `hamster_throw_charge_right_shoulder` | то же |
| Остальные 189 | совпадают по содержимому | совпадают |

Клипы Punchy — это тот же перволичный риг (плечо, хват), а не клипы третьего лица: `player_3_p.animation.json`
(единственный клип `say_hi`, ADR-0279) — отдельный файл с другой костью. Вывод ADR-0298 («без модели не применимы»)
снят: модель — ванильная рука игрока в режиме [ADR-0307](0307-hand-clips-view-model.md).

## Решение

Оба файла поставляются, как есть, байт в байт, и выбираются настройкой `handclipset` («Набор клипов»):
`SET1` — Pulse 2.0 (по умолчанию: надмножество), `SET2` — Punchy из Linken. Различие в четырёх клипах не касается
действий, которые играет режим (удар, добыча, еда, лук, щит, подъём). Названия модов — только в значениях lang.

- `modules/features-client/src/main/resources/assets/kuruma/handclips/set1.animation.json` — `_pulse2_ref/assets/minecraft/handanim/animations/player.animation.json`
  (1 936 202 байта, SHA-256 `54826719…f75e`).
- `modules/features-client/src/main/resources/assets/kuruma/handclips/set2.animation.json` — `_linken_ref/linkenvisuals-2.0/src/main/resources/resourcepacks/punchy/assets/minecraft/punchy/animations/player.animation.json`
  (1 822 410 байта, SHA-256 `1079f8d9…0702`).

Записи — в `THIRD_PARTY_NOTICES.md`. Правила Linken: `LICENSE.txt` каталога эталона — «все права защищены», ассеты
берутся по решению владельца (бриф 2026-11-24, правило 10); `THIRD_PARTY_ASSETS.md` эталона про клипы не говорит.
Pulse 2.0: лицензии нет (`fabric.mod.json`). Модели поверх клипов (`geo/player.geo.json`) не берутся: числа рига
записаны в `HandClipRig` и сверены с файлом.

## Проверка

`HandClipSetTest`: 213 и 193 клипа; в обоих есть каждое имя, которое выбирают таблицы действий.
