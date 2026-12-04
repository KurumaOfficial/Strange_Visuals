# Игровая проверка среза `style7-rest-3` (2026-12-04)

Клиент ветки `agent/style7-rest-3` после `git merge main`: Xvfb :188, 960×540, программный GL (2–6 к/с), мир «New World», ввод XTest, сценарий — датапак с одной функцией. Подробности и ограничения: [ADR-0434](../../../ADR/0434-style7-rest-3-game-check.md).
Профиль: стиль GUI и HUD 7, `hitboxes` STYLE7 (пунктир, заливка, эффект урона), `hitcolor` STYLE7 («Плавность»), `hitbubbles` и `jumpcircles` STYLE7, `ghost` «Боксы» с пунктиром, `handtweaks` STYLE7_3, `scoreboard` размер 1,6, `theme` Menu3D.

| Кадр | Что видно |
| --- | --- |
| [s7r3_01_hitbox_hunger_icons](s7r3_01_hitbox_hunger_icons.jpg) | рамка CustomHitBox у свиньи (пунктир и лёгкая заливка), эффект «Голод» и зелёные значки насыщения над едой |
| [s7r3_02_hit_bubble](s7r3_02_hit_bubble.jpg) | сразу после удара: светящийся портал-квадрат HitBubbles |
| [s7r3_03_hit_colour_flash](s7r3_03_hit_colour_flash.jpg) | вспышка HitColor: тело свиньи красное, пузырь ещё виден |
| [s7r3_04_bubble_lingering](s7r3_04_bubble_lingering.jpg) | пузырь держится и уменьшается через несколько секунд |
| [s7r3_05_blink_dashes_third_person](s7r3_05_blink_dashes_third_person.jpg) | вид от третьего лица: за игроком зелёный призрак с пунктирными рёбрами |
| [s7r3_06_menu_open](s7r3_06_menu_open.jpg), [s7r3_07_menu_left_in_world](s7r3_07_menu_left_in_world.jpg) | Menu3D: меню стиля 7 открыто, после закрытия остаётся в мире и гаснет |

Не снято: кружок JumpCircle, панель ScoreBoard (вне кадра), подъём пузырей воздуха, взмахи `STYLE7_1..5` (только `STYLE7_3`), звук HitSounds (нет OpenAL).
