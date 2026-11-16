# Сторонние ассеты

Мод не содержит кода сторонних проектов. Ниже — всё, что перенесено или получено извне, с
основанием и лицензией. Решение владельца о переносе ассетов SOUP — 2026-11-15
(`000__PROJECT_RULES.md` §2).

## Шрифты

| Что | Источник | Лицензия | Основание |
|---|---|---|---|
| `modules/render/src/main/resources/assets/kuruma/fonts/inter.ttf`, `inter_bold.ttf` | SOUP `assets/minecraft/fonts/inter.ttf`, `inter_bold.ttf`; гарнитура **Inter** (Rasmus Andersson) | SIL Open Font License 1.1 | Перенесены 2026-11-16 вместе с переписанным `render` (ADR-0009). Атласы глифов строятся из них при запуске; файлов атласов в репозитории больше нет |
| `modules/render/src/main/resources/assets/kuruma/fonts/inter_medium.ttf` | Strange Legacy `assets/strange/fonts/medium.ttf`; гарнитура **Inter Medium** (The Inter Project Authors) | SIL Open Font License 1.1 | Стиль меню Strange Legacy (ADR-0022), 2026-11-16 |
| `modules/render/src/main/resources/assets/kuruma/fonts/rubik_medium.ttf` | Strange Visuals 1.6.0 `assets/strange/fonts/rubik-medium.ttf`; гарнитура **Rubik Medium** (The Rubik Project Authors) | SIL Open Font License 1.1 | Стиль HUD Strange Legacy (ADR-0023), 2026-11-16 |
| `modules/render/src/main/resources/assets/kuruma/fonts/*.kern` | Таблицы парного кернинга, выведенные HarfBuzz (`tools/fonts/make_kerning.py`) из файлов шрифтов выше | производные шрифтов, SIL OFL 1.1 | ADR-0023, 2026-11-16 |
| Иконки HUD `modules/hud-strange-legacy/src/main/resources/assets/kuruma/textures/hud/strange_legacy/**` (12 файлов) | Strange Visuals 1.6.0 `assets/strange/icons/gui/*.png` | Ассеты Strange Visuals (All rights reserved); перенос по решению владельца, как с SOUP | Стиль HUD Strange Legacy (ADR-0023), 2026-11-16 |
| `modules/features-visuals/src/main/resources/assets/kuruma/textures/shulker_preview/background.png` | Strange Visuals 1.6.0 `assets/strange/icons/gui/shulker_box_tooltip.png` (переведена в RGBA) | Ассеты Strange Visuals (All rights reserved); перенос по решению владельца | Просмотр шалкеров (ADR-0024), 2026-11-16 |
| `modules/features-visuals/src/main/resources/assets/kuruma/textures/cubes/dashbloom.png`, `dashbloomsample.png` | Strange Visuals 1.6.0 `assets/strange/textures/world/` (переведены в RGBA) | Ассеты Strange Visuals (All rights reserved); перенос по решению владельца | Кубики (ADR-0024), 2026-11-16 |
| Звуки `modules/core/src/main/resources/assets/kuruma/wav/*.wav` (9 файлов: `hit1`–`hit5`, `on`, `off`, `function_on`, `function_off`) | Strange Visuals 1.6.0 `assets/strange/sounds/wav/` (побайтно) | Ассеты Strange Visuals (All rights reserved); перенос по решению владельца | Хит Саунд и Module Sounds (ADR-0025), 2026-11-16 |
| `modules/features-visuals/src/main/resources/assets/kuruma/textures/jumpcircles/strange.png`, `hitbubbles/strange_bubble1.png`, `hitbubbles/strange_bubble2.png`, `strange_particles/*.png` (9 файлов) | Strange Visuals 1.6.0 `assets/strange/textures/world/` (`jump`, `bubble1`, `bubble2`, `heart`, `star`, `snowflake`, `firefly`, `dollar`, `triangle`, `sakura`, `genshin`, `rhombus`; переведены в RGBA без изменения пикселей) | Ассеты Strange Visuals (All rights reserved); перенос по решению владельца | JumpCircle, Хит бабл, частицы Strange (ADR-0025), 2026-11-16 |
| Знак, иконки категорий и контролов, превью тем `modules/gui-strange-legacy/src/main/resources/assets/kuruma/textures/gui/strange_legacy/**` (17 файлов) | Strange Legacy GUI `assets/strange/icons/gui/*.png`, `assets/strange/textures/theme/*.png` | Ассеты Strange Visuals (All rights reserved); перенос по решению владельца, как с SOUP | Стиль меню Strange Legacy (ADR-0022), 2026-11-16 |
| `modules/hud-soup/src/main/resources/assets/kuruma/textures/hud/{frame,ping,ram,cpu,server,user}.png` | SOUP `assets/minecraft/textures/*.png` | Ассеты SOUP Visuals 3.0.0-beta; решение владельца о переносе ассетов, 2026-11-15 | Иконки частей водяного знака, перенесены 2026-11-16 |
| Иконки категорий `assets/kuruma/textures/gui/icons/{visuals,world,particles,client,other,hud,mctiers}.png` (7 файлов) | `_soup_ref/.../assets/minecraft/textures/modules/*.png` | Ассеты SOUP Visuals 3.0.0-beta; решение владельца о переносе ассетов, 2026-11-15 | Иконки первого стиля GUI (Theme 1, `ADR/0008`), перенесены в сессии 2026-11-15 |
| Иконка поиска `assets/kuruma/textures/gui/icons/search.png` | `_soup_ref/.../assets/minecraft/textures/search.png` | Ассеты SOUP Visuals 3.0.0-beta; решение владельца о переносе ассетов, 2026-11-15 | Поиск первого стиля GUI (Theme 1), перенесена в сессии 2026-11-15 |
| Стрелка, галочка, значок сброса и шестерёнка групп `assets/kuruma/textures/gui/{arrow,check,reset,settings}.png` (4 файла) | `_soup_ref/.../assets/minecraft/textures/{modules/arrow,check,reset,settings}.png` | Ассеты SOUP Visuals 3.0.0-beta; решение владельца о переносе ассетов, 2026-11-15 | Карточки функций и строки настроек стиля `soup` (B-16), перенесены в сессии 2026-11-16 |
| Значки «Домой», «Изменить», «Удалить» `modules/gui-soup/src/main/resources/assets/kuruma/textures/gui/{home,edit,trash}.png` | `_soup_ref/.../assets/minecraft/textures/{home,edit,trash}.png` | Ассеты SOUP Visuals 3.0.0-beta; решение владельца о переносе ассетов, 2026-11-15 | Домашняя страница меню, сессия 2026-11-16 |
| Полосы оттенка и прозрачности палитры `assets/kuruma/textures/gui/{hue,alpha}.png` | `_soup_ref/.../assets/minecraft/textures/color_picker/{hue,alpha}.png` | Ассеты SOUP Visuals 3.0.0-beta; решение владельца о переносе ассетов, 2026-11-15 | Палитра стиля `soup`, перенесены в сессии 2026-11-16 |
| Иконка зелий `assets/kuruma/textures/hud/potion.png` | `_soup_ref/.../textures/potion.png` | Ассеты SOUP Visuals 3.0.0-beta; решение владельца о переносе ассетов, 2026-11-15 | Элемент HUD Potions, сессия 2026-11-16 |
| `assets/kuruma/textures/hud/bell.png` | `_soup_ref/.../textures/bell.png` | Ассеты SOUP Visuals 3.0.0-beta; решение владельца о переносе ассетов, 2026-11-15 | Элементы HUD, сессия 2026-11-16 |
| `assets/kuruma/textures/hud/keys.png` | `_soup_ref/.../textures/keys.png` | Ассеты SOUP Visuals 3.0.0-beta; решение владельца о переносе ассетов, 2026-11-15 | Элементы HUD, сессия 2026-11-16 |
| `assets/kuruma/textures/hud/clock.png` | `_soup_ref/.../textures/clock.png` | Ассеты SOUP Visuals 3.0.0-beta; решение владельца о переносе ассетов, 2026-11-15 | Элементы HUD, сессия 2026-11-16 |
| `assets/kuruma/textures/hud/inv.png` | `_soup_ref/.../textures/inv.png` | Ассеты SOUP Visuals 3.0.0-beta; решение владельца о переносе ассетов, 2026-11-15 | Элементы HUD, сессия 2026-11-16 |
| Значки полос `assets/kuruma/textures/hud/hotbar/{hp,armor,food,air}.png` | `_soup_ref/.../textures/hotbar/*.png` | Ассеты SOUP Visuals 3.0.0-beta; решение владельца о переносе ассетов, 2026-11-15 | HotBar, сессия 2026-11-16 |
| Значки показаний \`assets/kuruma/textures/hud/{bps,tps,xyz}.png\` | \`_soup_ref/.../textures/{bps,tps,xyz}.png\` | Ассеты SOUP Visuals 3.0.0-beta; решение владельца о переносе ассетов, 2026-11-15 | PlayerInfo, сессия 2026-11-16 |
| Общие текстуры частиц (модуль render, ими пользуются TargetHud, TargetRender, Trails и частицы) `modules/render/src/main/resources/assets/kuruma/textures/particles/**` (star, heart, firefly, blink, coron, dollar, flame, geometric, snowflake, soupapi_3, virus, bloom_small, soupapi_old, sword, glyph/*, glyph_alt/*) | `_soup_ref/.../textures/particles/**`, `.../textures/vanilla/{soupapi_old,sword}.png` | Ассеты SOUP Visuals 3.0.0-beta; решение владельца о переносе ассетов, 2026-11-15 | TargetHud, сессия 2026-11-16 |
| Логотип для светлой темы `assets/kuruma/textures/particles/soupapi_2.png`, значок роли `assets/kuruma/textures/hud/role/user.png` | `_soup_ref/.../textures/particles/soupapi_2.png`, `.../textures/role/user.png` | Ассеты SOUP Visuals 3.0.0-beta; решение владельца о переносе ассетов, 2026-11-15 | Watermark, сессия 2026-11-16 |
| Звуки `modules/hooks/src/main/resources/assets/kuruma/sounds/**.ogg` (меню, удары, kill_sounds) и `sounds.json` (переписан под пространство `kuruma`) | `_soup_ref/.../assets/minecraft/sounds/**`, `sounds.json` | Ассеты SOUP Visuals 3.0.0-beta; решение владельца о переносе ассетов, 2026-11-15 | HitSounds и звуки меню, сессия 2026-11-16 |
| Кольца JumpCircles `modules/features-visuals/src/main/resources/assets/kuruma/textures/circles/{circle,circle_bold,portal,soup}.png` | `_soup_ref/.../textures/circles/*.png` | Ассеты SOUP Visuals 3.0.0-beta; решение владельца о переносе ассетов, 2026-11-15 | JumpCircles, сессия 2026-11-16 |
| Метки и свечение TargetRender `modules/features-visuals/src/main/resources/assets/kuruma/textures/targetrender/legacy/*.png`, `modules/render/src/main/resources/assets/kuruma/textures/particles/{bloom,bloom_soft}.png` | `_soup_ref/.../textures/legacy/*.png`, `.../textures/particles/bloom/{bloom,bloom_soft}.png` | Ассеты SOUP Visuals 3.0.0-beta; решение владельца о переносе ассетов, 2026-11-15 | TargetRender, сессия 2026-11-16 |
| Текстура кристалла EndCrystal `modules/features-visuals/src/main/resources/assets/kuruma/textures/endcrystal/alt_crystal.png` | `_soup_ref/.../textures/entity/alt_crystal.png` | Ассеты SOUP Visuals 3.0.0-beta; решение владельца о переносе ассетов, 2026-11-15 | EndCrystal, сессия 2026-11-16 |
| Иконки Trinket `modules/features-visuals/src/main/resources/assets/kuruma/textures/trinket/{atom,ball,banana,cat,donut,flame,flower,gem,ghost,mctiers}.png` | `_soup_ref/.../textures/trinket/*.png` | Ассеты SOUP Visuals 3.0.0-beta; решение владельца о переносе ассетов, 2026-11-15 | Trinket, сессия 2026-11-16 |
| Стрелки и метка GPS `modules/hud-soup/src/main/resources/assets/kuruma/textures/hud/gps/{arrow_fill,arrow_outline,loc}.png` | `_soup_ref/.../textures/arrows/*.png`, `.../textures/loc.png` | Ассеты SOUP Visuals 3.0.0-beta; решение владельца о переносе ассетов, 2026-11-15 | Gps, сессия 2026-11-16 |
| Тексты интерфейса: названия и описания функций, настроек, групп, вариантов, категорий (`assets/kuruma/lang/<модуль>/{en_us,ru_ru}.json`) | `_soup_ref/.../lang/{en_us,ru_ru}.ini` | Ассеты SOUP Visuals 3.0.0-beta; решение владельца о переносе ассетов, 2026-11-15 | Перенесены строки для функций, которые есть в Kuruma; ключи — свои (`feature.*`, `setting.*`) |
| 33 цвета готовых образцов палитры (`ColorPicker.SWATCHES`) | `_soup_ref/.../ColorSetting.java`, `DEFAULT_PRESETS` | Значения цветов SOUP; решение владельца о переносе ассетов | Данные, не код: перечень цветов |

Требование OFL: при распространении шрифта сохраняется уведомление об авторстве гарнитуры. Полный текст лицензии — <https://openfontlicense.org>.

## Чего здесь нет

- Остальных текстур, звуков и шейдеров SOUP: иконки категорий перенесены (строка выше); следующие
  файлы получат строку в первой таблице с путём в SOUP и ссылкой на решение владельца.
- Кода SOUP, Holo RECODE и `limbo`: он не переносится по правилам проекта.

## Исправление записи 2026-11-16

Прежняя строка этого файла называла атласы `inter*_*.{png,json}` растеризацией, полученной в
проекте 2026-11-14. Это неверно: 44 файла атласов побайтно совпадали с атласами ветки `limbo`
(`Fix/007`). Они удалены вместе со старым модулем `render`.
