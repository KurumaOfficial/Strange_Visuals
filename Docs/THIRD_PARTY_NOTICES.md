# Сторонние ассеты

Мод не должен содержать кода сторонних проектов; известные остатки, ещё не переписанные, перечислены
в `provenance.txt` (строки `debt`) и в «Исправлении записи 2026-11-24» ниже. Ниже — всё, что перенесено или получено извне, с
основанием и лицензией. Решение владельца о переносе ассетов SOUP — 2026-11-15
(`000__PROJECT_RULES.md` §2).

Пути ассетов в модулях называют стиль номером (ADR-0085): `textures/gui/style2/` — ассеты стиля 2
(Strange Legacy), `fonts/style7/` — стиля 7 (Rain) и т. д.; номера — `STYLE_PORTS.md`. Пути в
источниках (`_soup_ref/…`, `assets/strange/…`) записаны как есть. Байты ассетов при переименовании
не менялись.

## Шрифты

| Что | Источник | Лицензия | Основание |
|---|---|---|---|
| `modules/render/src/main/resources/assets/kuruma/fonts/inter.ttf`, `inter_bold.ttf` | SOUP `assets/minecraft/fonts/inter.ttf`, `inter_bold.ttf`; гарнитура **Inter** (Rasmus Andersson) | SIL Open Font License 1.1 | Перенесены 2026-11-16 вместе с переписанным `render` (ADR-0009). Атласы глифов строятся из них при запуске; файлов атласов в репозитории больше нет |
| `modules/render/src/main/resources/assets/kuruma/fonts/inter_medium.ttf` | Strange Legacy `assets/strange/fonts/medium.ttf`; гарнитура **Inter Medium** (The Inter Project Authors) | SIL Open Font License 1.1 | Стиль меню Strange Legacy (ADR-0022), 2026-11-16 |
| `modules/render/src/main/resources/assets/kuruma/fonts/style9_sans.ttf` | Гарнитура **Liberation Sans Regular 2.1.5** (Red Hat, Inc.; цифровые данные © 2010 Google Corporation), файл пакета Debian `fonts-liberation2` без изменений (SHA-256 `4659bc0c…daca7b144`); метрически совместима с Arial — гарнитурой Mio по умолчанию, которую поставлять нельзя | SIL Open Font License 1.1 (`modules/render/src/main/resources/META-INF/licenses/style9-sans-ofl.txt`) | Шрифт меню и HUD стиля 9, ADR-0227, 2026-11-28 |
| `modules/render/src/main/resources/assets/kuruma/fonts/rubik_medium.ttf` | Strange Visuals 1.6.0 `assets/strange/fonts/rubik-medium.ttf`; гарнитура **Rubik Medium** (The Rubik Project Authors) | SIL Open Font License 1.1 | Стиль HUD Strange Legacy (ADR-0023), 2026-11-16 |
| `tools/fonts/unbounded_medium.ttf` (исходник атласа, в сборку не входит; лицензия рядом — `tools/fonts/UNBOUNDED_OFL.txt`) | Репозиторий проекта Unbounded (`googlefonts/unbounded`, `fonts/ttf/Unbounded-Medium.ttf`, версия 1.701); гарнитура **Unbounded Medium** (The Unbounded Project Authors) | SIL Open Font License 1.1 | Стиль меню System (ADR-0027), 2026-11-21 |
| `modules/render/src/main/resources/assets/kuruma/fonts/unbounded_medium_sdf.{png,json}` | Поле расстояний, построенное `tools/fonts/system_sdf_atlas.py` из Unbounded Medium 1.701 (производное от шрифта) | SIL Open Font License 1.1 | Текст стиля System (ADR-0027), 2026-11-21 |
| `modules/render/src/main/resources/assets/kuruma/fonts/unbounded_medium_msdf_ascii.png` | System DLC `assets/ddnt/fonts/unbounded-medium-atlas.png` (побайтно): атлас MSDF гарнитуры Unbounded Medium (производное от шрифта); его метрики — в `unbounded_medium_sdf.json` | SIL Open Font License 1.1 (как производное от шрифта); перенос как ассета эталона по решению владельца | Текст ASCII стиля System — как у эталона (ADR-0027), 2026-11-21 |
| `modules/render/src/main/resources/assets/kuruma/fonts/*.kern` | Таблицы парного кернинга, выведенные HarfBuzz (`tools/fonts/make_kerning.py`) из файлов шрифтов выше | производные шрифтов, SIL OFL 1.1 | ADR-0023, 2026-11-16 |
| Иконки HUD `modules/hud-style2/src/main/resources/assets/kuruma/textures/hud/style2/**` (12 файлов) | Strange Visuals 1.6.0 `assets/strange/icons/gui/*.png` | Ассеты Strange Visuals (All rights reserved); перенос по решению владельца, как с SOUP | Стиль HUD Strange Legacy (ADR-0023), 2026-11-16 |
| `modules/gui-style2/src/main/resources/assets/kuruma/textures/gui/style2/shulker_background.png` | Strange Visuals 1.6.0 `assets/strange/icons/gui/shulker_box_tooltip.png` (переведена в RGBA) | Ассеты Strange Visuals (All rights reserved); перенос по решению владельца | Просмотр шалкеров (ADR-0024), 2026-11-16; с 2026-11-21 ассет стиля Strange (рисует его только `StrangeLegacyOverlays`) |
| `modules/features-visuals/src/main/resources/assets/kuruma/textures/cubes/dashbloom.png`, `dashbloomsample.png` | Strange Visuals 1.6.0 `assets/strange/textures/world/` (переведены в RGBA) | Ассеты Strange Visuals (All rights reserved); перенос по решению владельца | Кубики (ADR-0024), 2026-11-16 |
| `modules/features-visuals/src/main/resources/assets/kuruma/textures/targetrender/style2/{targetn,glow}.png` | Strange Visuals 1.6.0 `assets/strange/textures/world/` (побайтно) | Ассеты Strange Visuals (All rights reserved); перенос по решению владельца | Таргет рендер, вариант Strange (ADR-0025), 2026-11-16 |
| `modules/features-visuals/src/main/resources/assets/kuruma/textures/trails/style2/**` (135 файлов: `dashcubic1`–`21`, `group1`–`group5`) | Strange Visuals 1.6.0 `assets/strange/textures/world/dash_cubes/` (переведены из RGB в RGBA, цвет побайтно тот же) | Ассеты Strange Visuals (All rights reserved); перенос по решению владельца | Шлейф, вариант Strange (ADR-0025), 2026-11-16 |
| Звуки `modules/core/src/main/resources/assets/kuruma/wav/*.wav` (9 файлов: `hit1`–`hit5`, `on`, `off`, `function_on`, `function_off`) | Strange Visuals 1.6.0 `assets/strange/sounds/wav/` (побайтно) | Ассеты Strange Visuals (All rights reserved); перенос по решению владельца | Хит Саунд и Module Sounds (ADR-0025), 2026-11-16 |
| Звуки `modules/core/src/main/resources/assets/kuruma/wav/friend_add.wav`, `friend_remove.wav` | Strange Visuals 1.6.0 `assets/strange/sounds/wav/add.wav`, `remove.wav` (побайтно) | Ассеты Strange Visuals (All rights reserved); перенос по решению владельца | Добавить друга (ADR-0025), 2026-11-16 |
| Метка GPS `modules/hud-style2/src/main/resources/assets/kuruma/textures/hud/style2/gps/marker.png` | Strange Visuals 1.6.0 `assets/strange/textures/world/gps_marker.png` (побайтно) | Ассеты Strange Visuals (All rights reserved); перенос по решению владельца | GPS Strange и метка GPS стиля Strange Legacy (ADR-0025, ADR-0026), 2026-11-17 |
| Значок `modules/gui-style2/src/main/resources/assets/kuruma/textures/gui/style2/settings.png` | Strange Visuals 1.6.0 `assets/strange/icons/gui/settings.png` (побайтно) | Ассеты Strange Visuals (All rights reserved); перенос по решению владельца | кнопка настройки и страница «Свои профили» меню Strange Legacy (ADR-0025, ADR-0026), 2026-11-20 |
| `modules/features-visuals/src/main/resources/assets/kuruma/textures/jumpcircles/style2.png`, `hitbubbles/style2_bubble1.png`, `hitbubbles/style2_bubble2.png`, `style2_particles/*.png` (9 файлов) | Strange Visuals 1.6.0 `assets/strange/textures/world/` (`jump`, `bubble1`, `bubble2`, `heart`, `star`, `snowflake`, `firefly`, `dollar`, `triangle`, `sakura`, `genshin`, `rhombus`; переведены в RGBA без изменения пикселей) | Ассеты Strange Visuals (All rights reserved); перенос по решению владельца | JumpCircle, Хит бабл, частицы Strange (ADR-0025), 2026-11-16 |
| Знак, иконки категорий и контролов, превью тем `modules/gui-style2/src/main/resources/assets/kuruma/textures/gui/style2/**` (17 файлов) | Strange Legacy GUI `assets/strange/icons/gui/*.png`, `assets/strange/textures/theme/*.png` | Ассеты Strange Visuals (All rights reserved); перенос по решению владельца, как с SOUP | Стиль меню Strange Legacy (ADR-0022), 2026-11-16 |
| `modules/hud-style1/src/main/resources/assets/kuruma/textures/hud/{frame,ping,ram,cpu,server,user}.png` | SOUP `assets/minecraft/textures/*.png` | Ассеты SOUP Visuals 3.0.0-beta; решение владельца о переносе ассетов, 2026-11-15 | Иконки частей водяного знака, перенесены 2026-11-16 |
| Иконки категорий `assets/kuruma/textures/gui/icons/{visuals,world,particles,client,other,hud,mctiers}.png` (7 файлов) | `_soup_ref/.../assets/minecraft/textures/modules/*.png` | Ассеты SOUP Visuals 3.0.0-beta; решение владельца о переносе ассетов, 2026-11-15 | Иконки первого стиля GUI (Theme 1, `ADR/0008`), перенесены в сессии 2026-11-15 |
| Иконка поиска `assets/kuruma/textures/gui/icons/search.png` | `_soup_ref/.../assets/minecraft/textures/search.png` | Ассеты SOUP Visuals 3.0.0-beta; решение владельца о переносе ассетов, 2026-11-15 | Поиск первого стиля GUI (Theme 1), перенесена в сессии 2026-11-15 |
| Стрелка, галочка, значок сброса и шестерёнка групп `assets/kuruma/textures/gui/{arrow,check,reset,settings}.png` (4 файла) | `_soup_ref/.../assets/minecraft/textures/{modules/arrow,check,reset,settings}.png` | Ассеты SOUP Visuals 3.0.0-beta; решение владельца о переносе ассетов, 2026-11-15 | Карточки функций и строки настроек стиля `soup` (B-16), перенесены в сессии 2026-11-16 |
| Значки «Домой», «Изменить», «Удалить» `modules/gui-style1/src/main/resources/assets/kuruma/textures/gui/{home,edit,trash}.png` | `_soup_ref/.../assets/minecraft/textures/{home,edit,trash}.png` | Ассеты SOUP Visuals 3.0.0-beta; решение владельца о переносе ассетов, 2026-11-15 | Домашняя страница меню, сессия 2026-11-16 |
| Полосы оттенка и прозрачности палитры `assets/kuruma/textures/gui/{hue,alpha}.png` | `_soup_ref/.../assets/minecraft/textures/color_picker/{hue,alpha}.png` | Ассеты SOUP Visuals 3.0.0-beta; решение владельца о переносе ассетов, 2026-11-15 | Палитра стиля `soup`, перенесены в сессии 2026-11-16 |
| Иконка зелий `assets/kuruma/textures/hud/potion.png` | `_soup_ref/.../textures/potion.png` | Ассеты SOUP Visuals 3.0.0-beta; решение владельца о переносе ассетов, 2026-11-15 | Элемент HUD Potions, сессия 2026-11-16 |
| `assets/kuruma/textures/hud/bell.png` | `_soup_ref/.../textures/bell.png` | Ассеты SOUP Visuals 3.0.0-beta; решение владельца о переносе ассетов, 2026-11-15 | Элементы HUD, сессия 2026-11-16 |
| `assets/kuruma/textures/hud/keys.png` | `_soup_ref/.../textures/keys.png` | Ассеты SOUP Visuals 3.0.0-beta; решение владельца о переносе ассетов, 2026-11-15 | Элементы HUD, сессия 2026-11-16 |
| `assets/kuruma/textures/hud/clock.png` | `_soup_ref/.../textures/clock.png` | Ассеты SOUP Visuals 3.0.0-beta; решение владельца о переносе ассетов, 2026-11-15 | Элементы HUD, сессия 2026-11-16 |
| `assets/kuruma/textures/hud/inv.png` | `_soup_ref/.../textures/inv.png` | Ассеты SOUP Visuals 3.0.0-beta; решение владельца о переносе ассетов, 2026-11-15 | Элементы HUD, сессия 2026-11-16 |
| Значки полос `assets/kuruma/textures/hud/hotbar/{hp,armor,food,air}.png` | `_soup_ref/.../textures/hotbar/*.png` | Ассеты SOUP Visuals 3.0.0-beta; решение владельца о переносе ассетов, 2026-11-15 | HotBar, сессия 2026-11-16 |
| Значки показаний \`assets/kuruma/textures/hud/{bps,tps,xyz}.png\` | \`_soup_ref/.../textures/{bps,tps,xyz}.png\` | Ассеты SOUP Visuals 3.0.0-beta; решение владельца о переносе ассетов, 2026-11-15 | PlayerInfo, сессия 2026-11-16 |
| Общие текстуры частиц (модуль render, ими пользуются TargetHud, TargetRender, Trails и частицы) `modules/render/src/main/resources/assets/kuruma/textures/particles/**` (star, heart, firefly, blink, coron, dollar, flame, geometric, snowflake, soupapi_3, virus, bloom_small, soupapi_old, sword, glyph/*, glyph_alt/*) | `_soup_ref/.../textures/particles/**`, `.../textures/vanilla/{soupapi_old,sword}.png` | Ассеты SOUP Visuals 3.0.0-beta; решение владельца о переносе ассетов, 2026-11-15 | TargetHud, сессия 2026-11-16 |
| Логотип для светлой темы `assets/kuruma/textures/particles/style1_2.png`, значок роли `assets/kuruma/textures/hud/role/user.png` | `_soup_ref/.../textures/particles/soupapi_2.png`, `.../textures/role/user.png` | Ассеты SOUP Visuals 3.0.0-beta; решение владельца о переносе ассетов, 2026-11-15 | Watermark, сессия 2026-11-16 |
| Звуки `modules/hooks/src/main/resources/assets/kuruma/sounds/**.ogg` (меню, удары, kill_sounds) и `sounds.json` (переписан под пространство `kuruma`) | `_soup_ref/.../assets/minecraft/sounds/**`, `sounds.json` | Ассеты SOUP Visuals 3.0.0-beta; решение владельца о переносе ассетов, 2026-11-15 | HitSounds и звуки меню, сессия 2026-11-16 |
| Кольца JumpCircles `modules/features-visuals/src/main/resources/assets/kuruma/textures/circles/{circle,circle_bold,portal,style1}.png` | `_soup_ref/.../textures/circles/*.png` | Ассеты SOUP Visuals 3.0.0-beta; решение владельца о переносе ассетов, 2026-11-15 | JumpCircles, сессия 2026-11-16 |
| Метки и свечение TargetRender `modules/features-visuals/src/main/resources/assets/kuruma/textures/targetrender/legacy/*.png`, `modules/render/src/main/resources/assets/kuruma/textures/particles/{bloom,bloom_soft}.png` | `_soup_ref/.../textures/legacy/*.png`, `.../textures/particles/bloom/{bloom,bloom_soft}.png` | Ассеты SOUP Visuals 3.0.0-beta; решение владельца о переносе ассетов, 2026-11-15 | TargetRender, сессия 2026-11-16 |
| Текстура кристалла EndCrystal `modules/features-visuals/src/main/resources/assets/kuruma/textures/endcrystal/alt_crystal.png` | `_soup_ref/.../textures/entity/alt_crystal.png` | Ассеты SOUP Visuals 3.0.0-beta; решение владельца о переносе ассетов, 2026-11-15 | EndCrystal, сессия 2026-11-16 |
| Иконки Trinket `modules/features-visuals/src/main/resources/assets/kuruma/textures/trinket/{atom,ball,banana,cat,donut,flame,flower,gem,ghost,mctiers}.png` | `_soup_ref/.../textures/trinket/*.png` | Ассеты SOUP Visuals 3.0.0-beta; решение владельца о переносе ассетов, 2026-11-15 | Trinket, сессия 2026-11-16 |
| Стрелки и метка GPS `modules/hud-style1/src/main/resources/assets/kuruma/textures/hud/gps/{arrow_fill,arrow_outline,loc}.png` | `_soup_ref/.../textures/arrows/*.png`, `.../textures/loc.png` | Ассеты SOUP Visuals 3.0.0-beta; решение владельца о переносе ассетов, 2026-11-15 | Gps, сессия 2026-11-16 |
| Иконки меню `modules/gui-style2/src/main/resources/assets/kuruma/textures/gui/style2/{person,menu,plus,close}.png` | Strange Visuals 1.6.0 `assets/strange/icons/gui/*.png` | Ассеты Strange Visuals (All rights reserved); перенос по решению владельца | Друзья и конфиги в меню Strange Legacy (ADR-0026), 2026-11-16 |
| Значок `modules/gui-style2/src/main/resources/assets/kuruma/textures/gui/style2/arrow2.png` | Strange Visuals 1.6.0 `assets/strange/icons/gui/arrow2.png` (побайтно) | Ассеты Strange Visuals (All rights reserved); перенос по решению владельца | Стрелка «назад» раскладки «Новый» меню Strange Legacy (ADR-0231), 2026-11-28 |
| Не сторонние: иконки HUD Strange Legacy `.../textures/hud/strange_legacy/{bell,clock,cpu,fps,ping,ram,server,role,coord}.png`, `.../gps/{arrow_fill,arrow_outline}.png` | Нарисованы скриптом `tools/icons/strange_hud_icons.py` | Свои | Единый стиль иконок Strange Legacy (ADR-0026); `coord.png` эталона заменён своей — эталонная была блёклой 16-пиксельной картинкой не в стиле набора |
| Значки меню System `modules/gui-style4/src/main/resources/assets/kuruma/textures/gui/style4/icons/*.png` (кроме `left.png`, `right.png`) | Нарисованы скриптом `tools/icons/system_icons.py` из SVG набора **Lucide** (`lucide-static` 1.77.0, Lucide Icons and Contributors) | ISC License | Стиль меню System (ADR-0027), 2026-11-21 |
| Не сторонние: треугольники ползунка System `.../textures/gui/system/icons/{left,right}.png` | Нарисованы скриптом `tools/icons/system_icons.py` по размеру чернил глифов эталона | Свои | Стиль меню System (ADR-0027) |
| Значки HUD System `modules/hud-style4/src/main/resources/assets/kuruma/textures/hud/style4/icons/*.png` | Нарисованы скриптом `tools/icons/system_icons.py ... hud` из SVG набора **Lucide** (`lucide-static` 1.77.0, Lucide Icons and Contributors) | ISC License | Стиль HUD System (ADR-0028), 2026-11-21 |
| Тексты интерфейса: названия и описания функций, настроек, групп, вариантов, категорий (`assets/kuruma/lang/<модуль>/{en_us,ru_ru}.json`) | `_soup_ref/.../lang/{en_us,ru_ru}.ini` | Ассеты SOUP Visuals 3.0.0-beta; решение владельца о переносе ассетов, 2026-11-15 | Перенесены строки для функций, которые есть в Kuruma; ключи — свои (`feature.*`, `setting.*`) |
| 33 цвета готовых образцов палитры (`ColorPicker.SWATCHES`) | `_soup_ref/.../ColorSetting.java`, `DEFAULT_PRESETS` | Значения цветов SOUP; решение владельца о переносе ассетов | Данные, не код: перечень цветов |

Требование OFL: при распространении шрифта сохраняется уведомление об авторстве гарнитуры. Полный текст лицензии — <https://openfontlicense.org>.

Лицензия Lucide (ISC) требует сохранять уведомление в копиях; её текст:

```
ISC License

Copyright (c) 2026 Lucide Icons and Contributors

Permission to use, copy, modify, and/or distribute this software for any
purpose with or without fee is hereby granted, provided that the above
copyright notice and this permission notice appear in all copies.

THE SOFTWARE IS PROVIDED "AS IS" AND THE AUTHOR DISCLAIMS ALL WARRANTIES
WITH REGARD TO THIS SOFTWARE INCLUDING ALL IMPLIED WARRANTIES OF
MERCHANTABILITY AND FITNESS. IN NO EVENT SHALL THE AUTHOR BE LIABLE FOR
ANY SPECIAL, DIRECT, INDIRECT, OR CONSEQUENTIAL DAMAGES OR ANY DAMAGES
WHATSOEVER RESULTING FROM LOSS OF USE, DATA OR PROFITS, WHETHER IN AN
ACTION OF CONTRACT, NEGLIGENCE OR OTHER TORTIOUS ACTION, ARISING OUT OF
OR IN CONNECTION WITH THE USE OR PERFORMANCE OF THIS SOFTWARE.

---

The following Lucide icons are derived from the Feather project:

airplay, alert-circle, alert-octagon, alert-triangle, aperture, arrow-down-circle, arrow-down-left, arrow-down-right, arrow-down, arrow-left-circle, arrow-left, arrow-right-circle, arrow-right, arrow-up-circle, arrow-up-left, arrow-up-right, arrow-up, at-sign, calendar, cast, check, chevron-down, chevron-left, chevron-right, chevron-up, chevrons-down, chevrons-left, chevrons-right, chevrons-up, circle, clipboard, clock, code, columns, command, compass, corner-down-left, corner-down-right, corner-left-down, corner-left-up, corner-right-down, corner-right-up, corner-up-left, corner-up-right, crosshair, database, divide-circle, divide-square, dollar-sign, download, external-link, feather, frown, hash, headphones, help-circle, info, italic, key, layout, life-buoy, link-2, link, loader, lock, log-in, log-out, maximize, meh, minimize, minimize-2, minus-circle, minus-square, minus, monitor, moon, more-horizontal, more-vertical, move, music, navigation-2, navigation, octagon, pause-circle, percent, plus-circle, plus-square, plus, power, radio, rss, search, server, share, shopping-bag, sidebar, smartphone, smile, square, table-2, tablet, target, terminal, trash-2, trash, triangle, tv, type, upload, x-circle, x-octagon, x-square, x, zoom-in, zoom-out

The MIT License (MIT) (for the icons listed above)

Copyright (c) 2013-present Cole Bemis

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.
```

## Strange Legacy

| Что | Источник | Права | Основание |
|---|---|---|---|
| `modules/menu-screens/src/main/resources/assets/kuruma/textures/start/style2/panorama/panorama_0…5.png` | Strange Visuals 1.6.0, `assets/back.png` (1920×1080): шесть граней 1024² получены нарезкой и размытием скриптом `tools/start/style2_panorama.py` по формуле эталона | Ассеты Strange Visuals (All rights reserved); перенос по решению владельца | Фон-панорама стартовых экранов стиля 2 (ADR-0232), 2026-11-28 |

## Знак Strange 2.0

| Что | Источник | Права | Основание |
|---|---|---|---|
| `assets/kuruma/textures/branding/client_mark.png` | `origin/codex/references`, снимок `0f4becbc`, `_strange_ref/2.0/StrangeVisuals-1.21.11/source/src/main/resources/assets/strangevisuals/textures/gui/logo.png` | MIT, © 2026 StrangeVisuals Team & Contributors. Копия лицензии есть в `META-INF/licenses/client-mark.txt` модуля `render` | Владелец попросил использовать этот знак во всех стилях. ADR-0073 |

## Шейдеры Strange 2.0 (небо, обводка и след рук)

Решение владельца 2026-11-28 ([ADR-0216](ADR/0216-style8-sky-and-hands-held-back.md)): «взять шейдеры
как есть, если они достаточно оптимизированы и хорошо написаны». Ревизия качества — в
[ADR-0219](ADR/0219-style8-shader-review.md): шейдеры берутся текстом эталона. Снимок Strange 2.0 в ветке
референсов (`5f039690`, `_strange_ref/2.0/StrangeVisuals-1.21.11`) содержит `LICENSE` — **MIT, © 2026
StrangeVisuals Team & Contributors** (проверено по файлу в корне снимка и в `source/`; он побайтно
совпадает с копией `META-INF/licenses/style8-shaders.txt` модуля `render`, которую требует MIT при
распространении). Строки `allow` в `provenance.txt` ссылаются на это решение.

| Что | Источник | Права | Основание |
|---|---|---|---|
| `modules/render/src/main/resources/assets/kuruma/shaders/core/style8_sky.fsh` | `_strange_ref/2.0/…/assets/strangevisuals/shaders/core/shader_sky.fsh` — текст эталона; правки: вход (направление пикселя считается в шейдере по осям камеры и проекции, а не берётся из вершинного этапа куба) и один ранний возврат ниже горизонта (цвет пола без расчёта неба; ADR-0219, замер) | MIT, © 2026 StrangeVisuals Team & Contributors | Небо Strange 2.0: 11 небес (ADR-0216). `tools/verify/style8_sky_port_check.py`: 88 случаев, все байты 8-битной цели совпали |
| `…/shaders/core/style8_hand_outline.fsh`, `style8_hand_trail.fsh` | `…/shaders/core/hand_outline.fsh`, `hand_trail.fsh` — **побайтно**; вершинный шейдер `style8_screen.vsh` свой (выдаёт `uv`) | MIT, © 2026 StrangeVisuals Team & Contributors | Контур и след рук Better Hands (ADR-0216, ADR-0218). `tools/verify/style8_hands_port_check.py`: 120 случаев, все пиксели совпали |
| `…/shaders/core/style8_menu_background.fsh` | `…/shaders/core/menu_background.fsh` — текст эталона; изменены только имена четырёх функций `renderPulse…` → `renderAlt…` и их комментарии (название чужого мода, `verifyModNames`; на вывод не влияет); вершинный шейдер `style8_screen.vsh` свой | MIT, © 2026 StrangeVisuals Team & Contributors | Фон главного меню стиля 8, пресеты, по умолчанию Cosmos (ADR-0220) |
| `…/shaders/core/style8_wet.fsh` | `…/shaders/core/rain.fsh` — **побайтно**; вершинный шейдер `style8_screen.vsh` свой | MIT, © 2026 StrangeVisuals Team & Contributors | Мокрая земля в дождь стиля 8: лужи, круги, отражения (ADR-0290). Капли — Java Kuruma: из эталона взяты только поведение и формулы (`RainFall`: число, диск, скорости, вид), код свой, текст не копировался |

## Частицы System

| Что | Источник | Права | Основание |
|---|---|---|---|
| `modules/render/src/main/resources/assets/kuruma/textures/particles/style4/glow_star.png` | Архив владельца System DLC, `ddnt/src/main/resources/assets/minecraft/textures/glow_star.png`, побайтно | Владелец подтвердил наличие прав и отдельно разрешил включение в Kuruma | Частицы удара System (ADR-0038), 2026-11-21 |
| `modules/render/src/main/resources/assets/kuruma/textures/particles/style4/glow_line.png` | Архив владельца System DLC, `ddnt/src/main/resources/assets/minecraft/textures/glow_line.png`, побайтно | Владелец подтвердил наличие прав и отдельно разрешил включение в Kuruma | Свечение волн прыжка System (ADR-0039), 2026-11-21 |

## Pulse Visuals

Права на исходники и ассеты в снимке не указаны; по правилу проекта берутся поведение и
ассеты с записью здесь, код не переносится.

| Что | Источник | Права | Основание |
|---|---|---|---|
| `modules/render/src/main/resources/assets/kuruma/fonts/style6_icons.ttf` | Ветка референсов, `_pulse_ref/PulseVisuals-1.21.11/src/main/resources/assets/pulse/font/pulse_icons.ttf`, побайтно | Не указаны (шрифт значков Pulse) | Значки раскладки и дизайна Pulse, ADR-0081. Набор значков локальных меток во всех раскладках, ADR-0163 |
| `modules/render/src/main/resources/assets/kuruma/fonts/style6_gui_icons.ttf` | Ветка референсов, `_pulse2_ref/assets/pulse/font/pulse-gui-icons.ttf` (Pulse 2.0 «Aethereal»), побайтно | Не указаны (шрифт значков Pulse) | Набор значков интерфейса 2.0 (184 глифа U+E000–E0B7) для дока стиля 6: страницы, поиск, клавиша, корзина; ADR-0199 |
| `modules/render/src/main/resources/assets/kuruma/textures/style6/backdrop.png` | Там же, `assets/pulse/textures/shadow.png`, побайтно | Не указаны | Затемнение за меню Pulse, ADR-0081 |
| `modules/render/src/main/resources/assets/kuruma/textures/style6/arrow.png` | Там же, `assets/pulse/textures/clickgui/arrow.png`: альфа-канал без изменений, цвет заменён белым, чтобы стрелку красил дизайн | Не указаны | Стрелка окон настроек, ADR-0081. Указатель карточки метки в дизайне Pulse, ADR-0163 |

| `modules/render/src/main/resources/assets/kuruma/fonts/sf_pro_display_regular.ttf` | Там же, `assets/pulse/font/SFPRODISPLAYREGULAR.ttf`, побайтно | © Apple Inc., лицензия Apple запрещает встраивание в программы | Владелец 2026-11-23 разрешил брать все шрифты и ассеты эталонов, риск принят им. Текст Pulse (ADR-0081) |
| `modules/render/src/main/resources/assets/kuruma/fonts/sf_pro_display_medium.ttf` | Там же, `assets/pulse/font/SFProDisplay-Medium-test.ttf`, побайтно (этот файл Pulse берёт для полужирного текста) | © Apple Inc., та же лицензия | То же решение владельца |
| `modules/features-visuals/src/main/resources/assets/kuruma/textures/hitbubbles/style6_bubble1.png` | Там же, `assets/pulse/textures/bubble_1.png`, побайтно | Не указаны | Пузырь удара Pulse, вариант «Пузырь 1», ADR-0100 |
| `modules/features-visuals/src/main/resources/assets/kuruma/textures/hitbubbles/style6_bubble2.png` | Там же, `assets/pulse/textures/bubble_2.png`, побайтно | Не указаны | Пузырь удара Pulse, вариант «Пузырь 2», ADR-0100 |
| `modules/features-visuals/src/main/resources/assets/kuruma/textures/style6_particles/star.png`, `circle.png`, `twirl.png`, `flare.png` | Там же, `assets/pulse/textures/particle/{star,circle,twirl,flare}.png`, побайтно | Не указаны | Частицы Pulse (удар, тотем, прыжок), ADR-0100 |
| `modules/features-visuals/src/main/resources/assets/kuruma/textures/style6_particles/bat.png`, `candy.png`, `ghost.png`, `pumpkin.png` | Ветка референсов, `_pulse2_ref/assets/pulse/textures/particle/halloween_{bat,candy,ghost,pumpkin}.png` (Pulse 2.0), побайтно; `.mcmeta` (размытие, края) не нужен — `WorldTexture` и так берёт линейную выборку с обрезкой краёв | Не указаны | Частицы Хэллоуина в общем выборе текстуры частиц стиля 6, ADR-0202 |
| `modules/features-visuals/src/main/resources/assets/kuruma/textures/jumpcircles/style6_jump.png` | Там же, `assets/pulse/textures/jump.png`, побайтно | Не указаны | Круг прыжка Pulse, ADR-0100 |
| `modules/menu-screens/src/main/resources/assets/kuruma/textures/start/style6/backgrounds/cherry.gif` | Там же, `assets/pulse/backgrounds/cherry.gif`, побайтно | Не указаны | Движущийся фон «Cherry» стартовых экранов стиля 6, ADR-0171, ADR-0172 |
| `modules/menu-screens/src/main/resources/assets/kuruma/textures/start/style6/backgrounds/calma.gif` | Там же, `assets/pulse/backgrounds/calma.gif`, побайтно | Не указаны | Движущийся фон «Calma» стартовых экранов стиля 6, ADR-0171, ADR-0172 |
| `modules/menu-screens/src/main/resources/assets/kuruma/textures/start/style6/backgrounds/blueberry.gif` | Там же, `assets/pulse/backgrounds/blueberry.gif`, побайтно | Не указаны | Движущийся фон «Blueberry» стартовых экранов стиля 6, ADR-0171, ADR-0172 |
| `modules/menu-screens/src/main/resources/assets/kuruma/textures/start/style6/backgrounds/christmas.gif` | Там же, `assets/pulse/backgrounds/christmas.gif`, побайтно | Не указаны | Движущийся фон «Christmas» стартовых экранов стиля 6, ADR-0171, ADR-0172 |
| `modules/menu-screens/src/main/resources/assets/kuruma/textures/start/style6/backgrounds/fire.gif` | Там же, `assets/pulse/backgrounds/fire.gif`, побайтно | Не указаны | Движущийся фон «Fire» стартовых экранов стиля 6, ADR-0171, ADR-0172 |
| `modules/menu-screens/src/main/resources/assets/kuruma/textures/start/style6/backgrounds/summer.gif` | Там же, `assets/pulse/backgrounds/summer.gif`, побайтно | Не указаны | Движущийся фон «Summer» стартовых экранов стиля 6, ADR-0171, ADR-0172 |
| `modules/menu-screens/src/main/resources/assets/kuruma/textures/start/style6/previews/{cherry,calma,blueberry,christmas,fire,summer}.png` | Там же, `assets/pulse/textures/themes/{cherry,calma,blueberry,christmas,fire,summer}.png`, побайтно | Не указаны | Превью фонов в выборе темы главного меню стиля 6, ADR-0172 |
| `modules/features-visuals/src/main/resources/assets/kuruma/models/cosmetics/*.geo.json` (84), `*.animation.json` (47), `catalog.json`; `modules/features-visuals/src/main/resources/assets/kuruma/textures/cosmetics/models/*.png` (84) | Ветка референсов, `_pulse_ref/PulseVisuals-1.21.11/src/main/resources/assets/pulse/cache/bundle.json`, все 84 предмета с моделью (`model_json`); 21 из них — набор `_pulse_ref/PulseVisuals_Halloween` (16 `model.json` совпадают побайтно, у пяти крыльев взята объёмная версия бандла; все 21 `preview.png` снимка побайтно равны этим текстурам). Геометрия и анимации — без изменений, кроме идентификатора геометрии и служебного ключа формата; PNG — base64 `texture`, побайтно; каталог собран из полей `pos`, `category`, `x y z`, `yaw pitch roll`, `scale`, `textureAnimation`. Скрипт `tools/cosmetics/extract_models.py` | Не указаны; в бандле авторы моделей: LuckyVIP, polygony, osmiq, AG Creations, Pets Pack | Решение владельца 2026-11-28 перенести косметику Pulse и Halloween; ассеты эталонов разрешены (2026-11-23). ADR-0174 |
| `modules/features-visuals/src/main/resources/assets/kuruma/textures/cosmetics/capes/*.png` (19), `catalog.json` | Ветка референсов, `_pulse_ref/PulseVisuals-1.21.11/src/main/resources/assets/pulse/cache/bundle.json`, все предметы `type = cape` (`image_base64`, побайтно; кадры — из `cape_animation`). Скрипт `tools/cosmetics/extract_capes.py` | Не указаны; девять плащей — фотографии людей, три — эмблемы источника с QR-кодом | Решение владельца 2026-11-28 перенести косметику Pulse; ассеты эталонов разрешены (2026-11-23). ADR-0236 |

### Шейдеры руки, неба и прыжка Pulse

Решение владельца 2026-11-28 ([ADR-0180](ADR/0180-style6-shader-sources.md)): шейдеры берутся
как есть, изменены только комментарии; вывод совпадает с эталоном побитно
(`tools/verify/style6_shader_port_check.py`; для файлов из Pulse 2.0 —
`tools/verify/style6_v2_shader_port_check.py`, ADR-0201, ADR-0203). Риск по правам принят владельцем.

| Что | Источник | Права | Основание |
|---|---|---|---|
| `modules/render/src/main/resources/assets/kuruma/shaders/core/style6_hand_silhouette.vsh` | Ветка референсов, `_pulse_ref/PulseVisuals-1.21.11/src/main/resources/assets/pulse/shaders/core/hand_silhouette.vsh`, код без изменений, правлены комментарии | Не указаны (снимок Pulse) | Решение владельца 2026-11-28. Вершинный шейдер узора руки, ADR-0178 |
| `modules/render/src/main/resources/assets/kuruma/shaders/core/style6_hand_nebula.fsh` | Ветка референсов, `_pulse_ref/PulseVisuals-1.21.11/src/main/resources/assets/pulse/shaders/core/hand_silhouette_nebula.fsh`, код без изменений, правлены комментарии | Не указаны; первоисточник не установлен | Решение владельца 2026-11-28. Узор «Небула», ADR-0178 |
| `modules/render/src/main/resources/assets/kuruma/shaders/core/style6_hand_stars.fsh` | Ветка референсов, `_pulse_ref/PulseVisuals-1.21.11/src/main/resources/assets/pulse/shaders/core/hand_silhouette_starfield.fsh`, код без изменений, правлены комментарии | Не указаны. Объёмный цикл — Star Nest (Pablo Roman Andrioli, Shadertoy `XlfGRj`, MIT); функция `field`, поперечное движение и облака — неназванная производная, автор и лицензия не установлены | Решение владельца 2026-11-28. Узор «Звёзды», ADR-0178 |
| `modules/render/src/main/resources/assets/kuruma/shaders/core/style6_hand_web.fsh` | Ветка референсов, `_pulse_ref/PulseVisuals-1.21.11/src/main/resources/assets/pulse/shaders/core/hand_silhouette_cobweb.fsh`, код без изменений, правлены комментарии | Не указаны; первоисточник не установлен | Решение владельца 2026-11-28. Узор «Паутина», ADR-0178 |
| `modules/render/src/main/resources/assets/kuruma/shaders/core/style6_hand_plasma.fsh` | Ветка референсов, `_pulse_ref/PulseVisuals-1.21.11/src/main/resources/assets/pulse/shaders/core/hand_silhouette_plasma.fsh`, код без изменений, правлены комментарии | Не указаны; первоисточник не установлен | Решение владельца 2026-11-28. Узор «Плазма», ADR-0178 |
| `modules/render/src/main/resources/assets/kuruma/shaders/core/style6_hand_solid.fsh` | Ветка референсов, `_pulse_ref/PulseVisuals-1.21.11/src/main/resources/assets/pulse/shaders/core/hand_silhouette_solid.fsh`, код без изменений, правлены комментарии | Не указаны (снимок Pulse) | Решение владельца 2026-11-28. След руки, ADR-0178 |
| `modules/render/src/main/resources/assets/kuruma/shaders/core/style6_hand_mask.fsh` | Ветка референсов, `_pulse_ref/PulseVisuals-1.21.11/src/main/resources/assets/pulse/shaders/core/hand_silhouette_mask.fsh`, код без изменений, правлены комментарии | Не указаны (снимок Pulse) | Решение владельца 2026-11-28. Маска обводки руки, ADR-0178 |
| `modules/render/src/main/resources/assets/kuruma/shaders/core/style6_hand_outline.fsh` | Ветка референсов, `_pulse_ref/PulseVisuals-1.21.11/src/main/resources/assets/pulse/shaders/post/hand_outline.fsh`, код без изменений, правлены комментарии | Не указаны (снимок Pulse) | Решение владельца 2026-11-28. Обводка руки, ADR-0178 |
| `modules/render/src/main/resources/assets/kuruma/shaders/core/style6_sky.fsh` | Ветка референсов, `_pulse_ref/PulseVisuals-1.21.11/src/main/resources/assets/pulse/shaders/post/skybox.fsh`, код без изменений, правлены комментарии; режим 7 «Хэллоуин» и его ветка в `main` — из `_pulse2_ref/assets/pulse/shaders/post/skybox.fsh` (Pulse 2.0), код без изменений | Не указаны. Режим BlackHole — по комментарию файла перенос `BlackHole_AccretionDisc_Stars` из шейдерпака iterationT 3.2.0, лицензия iterationT не установлена; режимы 0–5 — первоисточник не установлен | Решение владельца 2026-11-28. Шейдер неба, восемь режимов, ADR-0179, ADR-0201 |
| `modules/render/src/main/resources/assets/kuruma/shaders/core/style6_sky_bright.fsh` | Ветка референсов, `_pulse_ref/PulseVisuals-1.21.11/src/main/resources/assets/pulse/shaders/post/bh_bloom_bright.fsh`, код без изменений, правлены комментарии | Не указаны (снимок Pulse) | Решение владельца 2026-11-28. Свечение BlackHole, ADR-0179 |
| `modules/render/src/main/resources/assets/kuruma/shaders/core/style6_sky_down.fsh` | Ветка референсов, `_pulse_ref/PulseVisuals-1.21.11/src/main/resources/assets/pulse/shaders/post/bh_bloom_downsample.fsh`, код без изменений, правлены комментарии | Не указаны (снимок Pulse) | Решение владельца 2026-11-28. Свечение BlackHole, ADR-0179 |
| `modules/render/src/main/resources/assets/kuruma/shaders/core/style6_sky_up.fsh` | Ветка референсов, `_pulse_ref/PulseVisuals-1.21.11/src/main/resources/assets/pulse/shaders/post/bh_bloom_upsample.fsh`, код без изменений, правлены комментарии | Не указаны (снимок Pulse) | Решение владельца 2026-11-28. Свечение BlackHole, ADR-0179 |
| `modules/render/src/main/resources/assets/kuruma/shaders/core/style6_sky_composite.fsh` | Ветка референсов, `_pulse_ref/PulseVisuals-1.21.11/src/main/resources/assets/pulse/shaders/post/bh_bloom_composite.fsh`, код без изменений, правлены комментарии | Не указаны (снимок Pulse) | Решение владельца 2026-11-28. Свечение BlackHole, ADR-0179 |
| `modules/core/src/main/resources/assets/kuruma/wav/{bones,pumpkin}.wav` | Ветка референсов, `_pulse2_ref/assets/pulse/sounds/{hit_bones,hit_pumpkin}.wav`, побайтно (без перекодирования) | Не указаны (снимок Pulse 2.0) | Правило владельца: ассеты референсов брать разрешено (бриф 2026-11-24). Звуки «Кости» и «Тыква» в выборе звука удара, ADR-0205 |
| `modules/render/src/main/resources/assets/kuruma/shaders/core/style6_jump_frost.fsh` | Ветка референсов, `_pulse2_ref/assets/pulse/shaders/core/jump_frost.fsh` (Pulse 2.0 для 26.3): код без изменений; убраны `#extension` и `layout(location)` формата 26.3, заменена шапка-комментарий | Не указаны (снимок Pulse 2.0, лицензии в `fabric.mod.json` нет) | Решение владельца 2026-11-28 (перенос шейдеров Pulse с записью здесь). Иней прыжка, ADR-0203. Вершинный шейдер `style6_jump_frost.vsh` свой (передача позиции и координаты квада) |
| `modules/features-visuals/src/main/resources/assets/kuruma/emotes/rig/default.bobj`, `slim.bobj` | Там же, `assets/pulse/emotes/bobj/{default,slim}.bobj`, побайтно | Не указаны | Риги игрока для эмоций, ADR-0183 |
| `modules/features-visuals/src/main/resources/assets/kuruma/emotes/clips/*.bobj` (14), `emotes/props/*.bobj` (2), `emotes/index.json` | Там же, `assets/pulse/cache/emote_bundle.json`: поля `bobj`, `props[].obj` побайтно; индекс собран из `action`, `duration`, `looping` | Не указаны | Эмоции Pulse; извлекает `tools/emotes/extract_assets.py`, ADR-0183 |
| `modules/features-visuals/src/main/resources/assets/kuruma/textures/emote/icon/*.png` (14), `textures/emote/prop/*.png` (2) | Там же, поля `icon_base64` и `props[].texture`, побайтно (декодирование base64) | Не указаны | Значки колеса и текстуры реквизита, ADR-0183 |
| `modules/features-visuals/src/main/resources/assets/kuruma/sounds/emote/{mog,nowkie}.ogg` | Там же, поле `audio_base64` (MP3), перекодировано ffmpeg в Ogg Vorbis `-q:a 8` | Не указаны | Музыка двух эмоций, ADR-0183 |
| `modules/features-visuals/src/main/resources/assets/kuruma/textures/graffiti/*/*.png` (21 граффити, 99 кадров), `graffiti/index.json` | Там же, `assets/pulse/cache/graffiti_bundle.json`, поле `image_base64` (PNG и WebP): кадры декодированы, обрезаны по альфе > 8 и уменьшены до 256 по длинной стороне, как это делает Pulse при загрузке | Не указаны | Граффити, ADR-0184 |

### Pulse 2.0 «Aethereal» (Minecraft 26.3)

Снимок `_pulse2_ref` ветки референсов (`8ed9a814`): мод из архива владельца, классы декомпилированы,
ассеты как в jar; лицензия в `fabric.mod.json` не указана. Берутся поведение, формулы и ассеты по
правилу владельца об ассетах референсов (2026-11-23, подтверждено 2026-11-28), код классов не берётся.

| Что | Источник | Права | Основание |
|---|---|---|---|
| `modules/render/src/main/resources/assets/kuruma/shaders/core/style6_progress_ring.fsh` | Ветка референсов, `_pulse2_ref/assets/pulse/shaders/fragment/progress_ring.fsh`: код без изменений, кроме входов: униформы перенесены в атрибуты вершины, пиксели считаются из производной позиции; комментарии переведены. Вывод совпадает с эталоном до 1,25·10⁻⁶ на канал (`tools/verify/style6_ring_port_check.py`, ADR-0196) | Не указаны (снимок Pulse 2.0) | Правило владельца об ассетах референсов. Кольцо «Прогресса использования» стиля 6, ADR-0196 |
| `modules/render/src/main/resources/assets/kuruma/shaders/core/style6_kill_singularity.vsh` | Ветка референсов, `_pulse2_ref/assets/pulse/shaders/core/kill_singularity.vsh` (Pulse 2.0 для 26.3): код без изменений; убраны `#extension` и `layout(location)` формата 26.3, `#include` двух ванильных блоков заменён их текстом, заменён комментарий-шапка. Вывод совпадает с эталоном побитно (`tools/verify/style6_kill_shader_port_check.py`) | Не указаны (снимок Pulse 2.0, лицензии в `fabric.mod.json` нет) | Решение владельца 2026-11-28 (перенос шейдеров Pulse с записью здесь). Kill Effect «Сингулярность», ADR-0240 |
| `modules/render/src/main/resources/assets/kuruma/shaders/core/style6_kill_singularity.fsh` | Ветка референсов, `_pulse2_ref/assets/pulse/shaders/core/kill_singularity.fsh` (Pulse 2.0 для 26.3): код без изменений; убраны `#extension` и `layout(location)` формата 26.3, `#include` двух ванильных блоков заменён их текстом, заменён комментарий-шапка. Вывод совпадает с эталоном побитно (`tools/verify/style6_kill_shader_port_check.py`) | Не указаны (снимок Pulse 2.0, лицензии в `fabric.mod.json` нет) | Решение владельца 2026-11-28 (перенос шейдеров Pulse с записью здесь). Kill Effect «Сингулярность», ADR-0240 |
| `modules/render/src/main/resources/assets/kuruma/shaders/core/style6_kill_freeze.vsh` | Ветка референсов, `_pulse2_ref/assets/pulse/shaders/core/kill_freeze.vsh` (Pulse 2.0 для 26.3): код без изменений; убраны `#extension` и `layout(location)` формата 26.3, `#include` двух ванильных блоков заменён их текстом, заменён комментарий-шапка. Вывод совпадает с эталоном побитно (`tools/verify/style6_kill_shader_port_check.py`) | Не указаны (снимок Pulse 2.0, лицензии в `fabric.mod.json` нет) | Решение владельца 2026-11-28 (перенос шейдеров Pulse с записью здесь). Kill Effect «Заморозка», ADR-0240 |
| `modules/render/src/main/resources/assets/kuruma/shaders/core/style6_kill_freeze.fsh` | Ветка референсов, `_pulse2_ref/assets/pulse/shaders/core/kill_freeze.fsh` (Pulse 2.0 для 26.3): код без изменений; убраны `#extension` и `layout(location)` формата 26.3, `#include` двух ванильных блоков заменён их текстом, заменён комментарий-шапка. Вывод совпадает с эталоном побитно (`tools/verify/style6_kill_shader_port_check.py`) | Не указаны (снимок Pulse 2.0, лицензии в `fabric.mod.json` нет) | Решение владельца 2026-11-28 (перенос шейдеров Pulse с записью здесь). Kill Effect «Заморозка», ADR-0240 |
| `modules/render/src/main/resources/assets/kuruma/shaders/core/style6_kill_burn.vsh` | Ветка референсов, `_pulse2_ref/assets/pulse/shaders/core/kill_burn.vsh` (Pulse 2.0 для 26.3): код без изменений; убраны `#extension` и `layout(location)` формата 26.3, `#include` двух ванильных блоков заменён их текстом, заменён комментарий-шапка. Вывод совпадает с эталоном побитно (`tools/verify/style6_kill_shader_port_check.py`) | Не указаны (снимок Pulse 2.0, лицензии в `fabric.mod.json` нет) | Решение владельца 2026-11-28 (перенос шейдеров Pulse с записью здесь). Kill Effect «Сгорание», ADR-0240 |
| `modules/render/src/main/resources/assets/kuruma/shaders/core/style6_kill_burn.fsh` | Ветка референсов, `_pulse2_ref/assets/pulse/shaders/core/kill_burn.fsh` (Pulse 2.0 для 26.3): код без изменений; убраны `#extension` и `layout(location)` формата 26.3, `#include` двух ванильных блоков заменён их текстом, заменён комментарий-шапка. Вывод совпадает с эталоном побитно (`tools/verify/style6_kill_shader_port_check.py`) | Не указаны (снимок Pulse 2.0, лицензии в `fabric.mod.json` нет) | Решение владельца 2026-11-28 (перенос шейдеров Pulse с записью здесь). Kill Effect «Сгорание», ADR-0240 |
| `modules/render/src/main/resources/assets/kuruma/shaders/core/style6_jump_lotus.vsh` | Ветка референсов, `_pulse2_ref/assets/pulse/shaders/core/jump_lotus.vsh` (Pulse 2.0 для 26.3): код без изменений; убраны `#extension` и `layout(location)` формата 26.3, `#include` двух ванильных блоков заменён их текстом, заменён комментарий-шапка. Вывод совпадает с эталоном побитно (`tools/verify/style6_kill_shader_port_check.py`) | Не указаны (снимок Pulse 2.0, лицензии в `fabric.mod.json` нет) | Решение владельца 2026-11-28 (перенос шейдеров Pulse с записью здесь). Прыжок «Лотос», ADR-0243 |
| `modules/render/src/main/resources/assets/kuruma/shaders/core/style6_trail_echo.vsh` | Ветка референсов, `_pulse2_ref/assets/pulse/shaders/core/trail_echo.vsh` (Pulse 2.0 для 26.3): код без изменений; убраны `#extension` и `layout(location)` формата 26.3, `#include` двух ванильных блоков заменён их текстом, заменён комментарий-шапка. Вывод совпадает с эталоном побитно (`tools/verify/style6_kill_shader_port_check.py`) | Не указаны (снимок Pulse 2.0, лицензии в `fabric.mod.json` нет) | Решение владельца 2026-11-28 (перенос шейдеров Pulse с записью здесь). След «Эхо», ADR-0242 |
| `modules/render/src/main/resources/assets/kuruma/shaders/core/style6_jump_lotus.fsh` | Ветка референсов, `_pulse2_ref/assets/pulse/shaders/core/jump_lotus.fsh` (Pulse 2.0 для 26.3): код без изменений; убраны `#extension` и `layout(location)` формата 26.3, `#include` двух ванильных блоков заменён их текстом, заменён комментарий-шапка. Вывод совпадает с эталоном побитно (`tools/verify/style6_kill_shader_port_check.py`) | Не указаны (снимок Pulse 2.0, лицензии в `fabric.mod.json` нет) | Решение владельца 2026-11-28 (перенос шейдеров Pulse с записью здесь). Прыжок «Лотос», ADR-0243 |
| `modules/render/src/main/resources/assets/kuruma/shaders/core/style6_trail_echo.fsh` | Ветка референсов, `_pulse2_ref/assets/pulse/shaders/core/trail_echo.fsh` (Pulse 2.0 для 26.3): код без изменений; убраны `#extension` и `layout(location)` формата 26.3, `#include` двух ванильных блоков заменён их текстом, заменён комментарий-шапка. Вывод совпадает с эталоном побитно (`tools/verify/style6_kill_shader_port_check.py`) | Не указаны (снимок Pulse 2.0, лицензии в `fabric.mod.json` нет) | Решение владельца 2026-11-28 (перенос шейдеров Pulse с записью здесь). След «Эхо», ADR-0242 |
| `modules/render/src/main/resources/assets/kuruma/shaders/core/style6_enchant_glint.fsh` | Ветка референсов, `_pulse2_ref/assets/pulse/shaders/core/enchant_glint.fsh` (Pulse 2.0 для 26.3): код без изменений; убраны `#extension` и `layout(location)` формата 26.3, `#include` двух ванильных блоков заменён их текстом, блок юниформов назван `GlintBlock`, шапка-комментарий заменена. Вывод совпадает с эталоном побитно (`tools/verify/style6_kill_shader_port_check.py`, 36 случаев: три узора, три режима цвета, масштабы, размеры текстуры, туман) | Не указаны (снимок Pulse 2.0, лицензии в `fabric.mod.json` нет) | Решение владельца 2026-11-28 (перенос шейдеров Pulse с записью здесь). Блеск зачарований «Custom Enchant» в функции Glint, ADR-0263 |
| `modules/render/src/main/resources/assets/kuruma/shaders/core/style6_enchant_glint.vsh` | Ветка референсов, `_pulse2_ref/assets/pulse/shaders/core/enchant_glint.vsh` (Pulse 2.0 для 26.3): код без изменений; убраны `#extension` и `layout(location)` формата 26.3, `#include` двух ванильных блоков заменён их текстом, блок юниформов назван `GlintBlock`, шапка-комментарий заменена. Вывод совпадает с эталоном побитно (`tools/verify/style6_kill_shader_port_check.py`, 36 случаев: три узора, три режима цвета, масштабы, размеры текстуры, туман) | Не указаны (снимок Pulse 2.0, лицензии в `fabric.mod.json` нет) | Решение владельца 2026-11-28 (перенос шейдеров Pulse с записью здесь). Блеск зачарований «Custom Enchant» в функции Glint, ADR-0263 |
| `modules/render/src/main/resources/assets/kuruma/shaders/core/style6_totem_phoenix.vsh` | Ветка референсов, `_pulse2_ref/assets/pulse/shaders/core/totem_phoenix.vsh` (Pulse 2.0 для 26.3): код без изменений; убраны `#extension` и `layout(location)` формата 26.3, `#include` двух ванильных блоков заменён их текстом, шапка-комментарий заменена. Вывод совпадает с эталоном побитно (`tools/verify/style6_kill_shader_port_check.py`, по 42 случая на шейдер) | Не указаны (снимок Pulse 2.0, лицензии в `fabric.mod.json` нет) | Решение владельца 2026-11-28 (перенос шейдеров Pulse с записью здесь). Totem Effect «Феникс» в функции Totem Particles, ADR-0264 |
| `modules/render/src/main/resources/assets/kuruma/shaders/core/style6_totem_phoenix.fsh` | Ветка референсов, `_pulse2_ref/assets/pulse/shaders/core/totem_phoenix.fsh` (Pulse 2.0 для 26.3): код без изменений; убраны `#extension` и `layout(location)` формата 26.3, `#include` двух ванильных блоков заменён их текстом, шапка-комментарий заменена. Вывод совпадает с эталоном побитно (`tools/verify/style6_kill_shader_port_check.py`, по 42 случая на шейдер) | Не указаны (снимок Pulse 2.0, лицензии в `fabric.mod.json` нет) | Решение владельца 2026-11-28 (перенос шейдеров Pulse с записью здесь). Totem Effect «Феникс» в функции Totem Particles, ADR-0264 |
| `modules/render/src/main/resources/assets/kuruma/shaders/core/style6_totem_soul.vsh` | Ветка референсов, `_pulse2_ref/assets/pulse/shaders/core/totem_soul.vsh` (Pulse 2.0 для 26.3): код без изменений; убраны `#extension` и `layout(location)` формата 26.3, `#include` двух ванильных блоков заменён их текстом, шапка-комментарий заменена. Вывод совпадает с эталоном побитно (`tools/verify/style6_kill_shader_port_check.py`, по 42 случая на шейдер) | Не указаны (снимок Pulse 2.0, лицензии в `fabric.mod.json` нет) | Решение владельца 2026-11-28 (перенос шейдеров Pulse с записью здесь). Totem Effect «Душа» в функции Totem Particles, ADR-0264 |
| `modules/render/src/main/resources/assets/kuruma/shaders/core/style6_totem_soul.fsh` | Ветка референсов, `_pulse2_ref/assets/pulse/shaders/core/totem_soul.fsh` (Pulse 2.0 для 26.3): код без изменений; убраны `#extension` и `layout(location)` формата 26.3, `#include` двух ванильных блоков заменён их текстом, шапка-комментарий заменена. Вывод совпадает с эталоном побитно (`tools/verify/style6_kill_shader_port_check.py`, по 42 случая на шейдер) | Не указаны (снимок Pulse 2.0, лицензии в `fabric.mod.json` нет) | Решение владельца 2026-11-28 (перенос шейдеров Pulse с записью здесь). Totem Effect «Душа» в функции Totem Particles, ADR-0264 |
| `modules/render/src/main/resources/assets/kuruma/shaders/core/style6_totem_chains.vsh` | Ветка референсов, `_pulse2_ref/assets/pulse/shaders/core/totem_chains.vsh` (Pulse 2.0 для 26.3): код без изменений; убраны `#extension` и `layout(location)` формата 26.3, `#include` двух ванильных блоков заменён их текстом, шапка-комментарий заменена. Вывод совпадает с эталоном побитно (`tools/verify/style6_kill_shader_port_check.py`, по 42 случая на шейдер) | Не указаны (снимок Pulse 2.0, лицензии в `fabric.mod.json` нет) | Решение владельца 2026-11-28 (перенос шейдеров Pulse с записью здесь). Totem Effect «Оковы» в функции Totem Particles, ADR-0265 |
| `modules/render/src/main/resources/assets/kuruma/shaders/core/style6_totem_chains.fsh` | Ветка референсов, `_pulse2_ref/assets/pulse/shaders/core/totem_chains.fsh` (Pulse 2.0 для 26.3): код без изменений; убраны `#extension` и `layout(location)` формата 26.3, `#include` двух ванильных блоков заменён их текстом, шапка-комментарий заменена. Вывод совпадает с эталоном побитно (`tools/verify/style6_kill_shader_port_check.py`, по 42 случая на шейдер) | Не указаны (снимок Pulse 2.0, лицензии в `fabric.mod.json` нет) | Решение владельца 2026-11-28 (перенос шейдеров Pulse с записью здесь). Totem Effect «Оковы» в функции Totem Particles, ADR-0265 |
| `modules/render/src/main/resources/assets/kuruma/shaders/core/style6_totem_glitch.vsh` | Ветка референсов, `_pulse2_ref/assets/pulse/shaders/core/totem_glitch.vsh` (Pulse 2.0 для 26.3): код без изменений; убраны `#extension` и `layout(location)` формата 26.3, `#include` двух ванильных блоков заменён их текстом, шапка-комментарий заменена. Вывод совпадает с эталоном побитно (`tools/verify/style6_kill_shader_port_check.py`, по 42 случая на шейдер) | Не указаны (снимок Pulse 2.0, лицензии в `fabric.mod.json` нет) | Решение владельца 2026-11-28 (перенос шейдеров Pulse с записью здесь). Totem Effect «Сбой» в функции Totem Particles, ADR-0265 |
| `modules/render/src/main/resources/assets/kuruma/shaders/core/style6_totem_glitch.fsh` | Ветка референсов, `_pulse2_ref/assets/pulse/shaders/core/totem_glitch.fsh` (Pulse 2.0 для 26.3): код без изменений; убраны `#extension` и `layout(location)` формата 26.3, `#include` двух ванильных блоков заменён их текстом, шапка-комментарий заменена. Вывод совпадает с эталоном побитно (`tools/verify/style6_kill_shader_port_check.py`, по 42 случая на шейдер) | Не указаны (снимок Pulse 2.0, лицензии в `fabric.mod.json` нет) | Решение владельца 2026-11-28 (перенос шейдеров Pulse с записью здесь). Totem Effect «Сбой» в функции Totem Particles, ADR-0265 |
| `modules/render/src/main/resources/assets/kuruma/shaders/core/style6_totem_joker.vsh` | Ветка референсов, `_pulse2_ref/assets/pulse/shaders/core/totem_joker.vsh` (Pulse 2.0 для 26.3): код без изменений; убраны `#extension` и `layout(location)` формата 26.3, `#include` двух ванильных блоков заменён их текстом, шапка-комментарий заменена. Вывод совпадает с эталоном побитно (`tools/verify/style6_kill_shader_port_check.py`, по 42 случая на шейдер) | Не указаны (снимок Pulse 2.0, лицензии в `fabric.mod.json` нет) | Решение владельца 2026-11-28 (перенос шейдеров Pulse с записью здесь). Totem Effect «Джокер» в функции Totem Particles, ADR-0266 |
| `modules/render/src/main/resources/assets/kuruma/shaders/core/style6_totem_joker.fsh` | Ветка референсов, `_pulse2_ref/assets/pulse/shaders/core/totem_joker.fsh` (Pulse 2.0 для 26.3): код без изменений; убраны `#extension` и `layout(location)` формата 26.3, `#include` двух ванильных блоков заменён их текстом, шапка-комментарий заменена. Вывод совпадает с эталоном побитно (`tools/verify/style6_kill_shader_port_check.py`, по 42 случая на шейдер) | Не указаны (снимок Pulse 2.0, лицензии в `fabric.mod.json` нет) | Решение владельца 2026-11-28 (перенос шейдеров Pulse с записью здесь). Totem Effect «Джокер» в функции Totem Particles, ADR-0266 |
| `modules/render/src/main/resources/assets/kuruma/shaders/core/style6_target_scanner.vsh` | Ветка референсов, `_pulse2_ref/assets/pulse/shaders/core/target_scanner.vsh` (Pulse 2.0 для 26.3): код за вычетом правок — убраны `#extension`, `layout(location)`, `#include` двух блоков заменён текстом; добавлены матрица мира в блок `ScannerParams` и умножение на неё, выход `skinUv` | Не указаны (снимок Pulse 2.0, лицензии в `fabric.mod.json` нет) | Решение владельца 2026-11-28 (перенос шейдеров Pulse с записью здесь). Сканер Target ESP, ADR-0244 |
| `modules/render/src/main/resources/assets/kuruma/shaders/core/style6_target_scanner.fsh` | Ветка референсов, `_pulse2_ref/assets/pulse/shaders/core/target_scanner.fsh`: расчёт полосы без изменений; ванильная маска обводки заменена альфой скина по `skinUv` (`Sampler0`), убраны `#extension`, `layout(location)`. Побитной сверки нет (вход другой) | Не указаны (снимок Pulse 2.0) | То же, ADR-0244 |
| `modules/render/src/main/resources/assets/kuruma/shaders/core/style6_checker.fsh` | Ветка референсов, `_pulse2_ref/assets/pulse/shaders/fragment/checkerboard.fsh`: формулы без изменений; входы приходят в атрибутах вершины, клетки считаются от производной позиции, а не от координат кадра; комментарии переведены | Не указаны (снимок Pulse 2.0) | Правило владельца об ассетах референсов. Шахматка под дорожкой альфы в выборе цвета стиля 6, ADR-0255 |
| `modules/render/src/main/resources/assets/kuruma/shaders/core/style6_shine.fsh` | Ветка референсов, `_pulse2_ref/assets/pulse/shaders/fragment/card_shine.fsh`: формулы без изменений; входы приходят в атрибутах вершины, ось, длина линии и центр полосы выводятся из прямоугольника; комментарии переведены | Не указаны (снимок Pulse 2.0) | Правило владельца об ассетах референсов. Бегущий блик карточек стиля 6, ADR-0255 |
| `modules/render/src/main/resources/assets/kuruma/shaders/core/style6_kill_prison.vsh` | Ветка референсов, `_pulse2_ref/assets/pulse/shaders/core/kill_prison.vsh` (Pulse 2.0 для 26.3): код без изменений; убраны `#extension` и `layout(location)` формата 26.3, `#include` двух ванильных блоков заменён их текстом, шапка-комментарий заменена. Вывод совпадает с эталоном побитно (`tools/verify/style6_kill_shader_port_check.py`: 24 случая на сетку модели и 16 на землю, с определением `GROUND_FORMAT`) | Не указаны (снимок Pulse 2.0, лицензии в `fabric.mod.json` нет) | Решение владельца 2026-11-28 (перенос шейдеров Pulse с записью здесь). Kill Effect «Тюремное царство», ADR-0270 |
| `modules/render/src/main/resources/assets/kuruma/shaders/core/style6_kill_prison.fsh` | Ветка референсов, `_pulse2_ref/assets/pulse/shaders/core/kill_prison.fsh` (Pulse 2.0 для 26.3): код без изменений; убраны `#extension` и `layout(location)` формата 26.3, `#include` двух ванильных блоков заменён их текстом, шапка-комментарий заменена. Вывод совпадает с эталоном побитно (`tools/verify/style6_kill_shader_port_check.py`: 24 случая на сетку модели и 16 на землю, с определением `GROUND_FORMAT`) | Не указаны (снимок Pulse 2.0, лицензии в `fabric.mod.json` нет) | Решение владельца 2026-11-28 (перенос шейдеров Pulse с записью здесь). Kill Effect «Тюремное царство», ADR-0270 |
| `modules/render/src/main/resources/assets/kuruma/shaders/core/style6_kill_shahed.vsh` | Ветка референсов, `_pulse2_ref/assets/pulse/shaders/core/kill_shahed.vsh` (Pulse 2.0 для 26.3): код без изменений; убраны `#extension` и `layout(location)` формата 26.3, `#include` двух ванильных блоков заменён их текстом, шапка-комментарий заменена. Вывод совпадает с эталоном побитно (`tools/verify/style6_kill_shader_port_check.py`: 40 случаев на сетку дрона и 24 на землю) | Не указаны (снимок Pulse 2.0, лицензии в `fabric.mod.json` нет) | Решение владельца 2026-11-28 (перенос шейдеров Pulse с записью здесь). Kill Effect «Шахед», ADR-0271 |
| `modules/render/src/main/resources/assets/kuruma/shaders/core/style6_kill_shahed.fsh` | Ветка референсов, `_pulse2_ref/assets/pulse/shaders/core/kill_shahed.fsh` (Pulse 2.0 для 26.3): код без изменений; убраны `#extension` и `layout(location)` формата 26.3, `#include` двух ванильных блоков заменён их текстом, шапка-комментарий заменена. Вывод совпадает с эталоном побитно (`tools/verify/style6_kill_shader_port_check.py`: 40 случаев на сетку дрона и 24 на землю) | Не указаны (снимок Pulse 2.0, лицензии в `fabric.mod.json` нет) | Решение владельца 2026-11-28 (перенос шейдеров Pulse с записью здесь). Kill Effect «Шахед», ADR-0271 |
| `modules/render/src/main/resources/assets/kuruma/textures/style6/mouse/{body,m1..m7}.png` и `*_outline.png` (16 файлов) | Ветка референсов, `_pulse2_ref/assets/pulse/textures/keybind/mouse/`, побайтно | Не указаны (снимок Pulse 2.0) | Правило владельца об ассетах референсов. Мышь менеджера клавиш стиля 6, ADR-0254 |

## Rain Visuals

В `fabric.mod.json` снимка Rain указана лицензия CC0-1.0; по правилу проекта берутся поведение и
ассеты с записью здесь, код не переносится.

| Что | Источник | Права | Основание |
|---|---|---|---|
| `modules/render/src/main/resources/assets/kuruma/fonts/style7/google_sans_regular.{json,png}` | Ветка референсов, `_rain_ref/RainVisuals/resurse/assets/rain/fonts/google_sans/google_sans_regular.{json,png}`, побайтно (атлас MTSDF msdf-atlas-gen) | Атлас — Rain (CC0-1.0); начертание Google Sans — © Google LLC, отдельной лицензии на встраивание в снимке нет | Владелец 2026-11-23 разрешил брать все шрифты и ассеты эталонов, риск принят им. Текст раскладки и дизайна Rain, ADR-0083 |
| `modules/render/src/main/resources/assets/kuruma/fonts/style7/google_sans_medium.{json,png}` | Там же, `google_sans_medium.{json,png}`, побайтно | То же | То же решение владельца |
| `modules/render/src/main/resources/assets/kuruma/fonts/style7/google_sans_semi.{json,png}` | Там же, `google_sans_semi.{json,png}`, побайтно | То же | То же решение владельца |
| `modules/render/src/main/resources/assets/kuruma/fonts/style7/icon.{json,png}`, `icon2.{json,png}` | Там же, `fonts/icons/icon.{json,png}`, `icon2.{json,png}`, побайтно | Rain (CC0-1.0) | Значки раскладки Rain, ADR-0083. Глифы `g` и `s` панели метки в дизайне Rain, ADR-0163 |
| `modules/render/src/main/resources/assets/kuruma/textures/style7/hue.png` | Там же, `textures/gui/hue.png`, побайтно | Rain (CC0-1.0) | Шкала оттенка выбора цвета Rain, ADR-0083 |
| `modules/features-visuals/src/main/resources/assets/kuruma/textures/footprints/print.png` | Там же, `textures/world/traces/trail.png`, побайтно | Rain (CC0-1.0) | След функции «Следы», ADR-0086 |
| `modules/features-visuals/src/main/resources/assets/kuruma/textures/bodyglow/glow.png` | Там же, `textures/world/particles/glow.png`, побайтно (тот же файл, что `targetrender/style2/glow.png`) | Rain (CC0-1.0) | Свечение режима «Аура» `playeroutlines`, ADR-0086; отдельная копия, чтобы функция не зависела от путей ассетов другого стиля |
| `modules/features-visuals/src/main/resources/assets/kuruma/textures/targetrender/style7/{marker,diamond,modern,ghosts}.png` | Там же, `textures/world/target_esp/{marker,diamond,modern,ghosts}.png`, побайтно | Rain (CC0-1.0) | Метки варианта Rain функции `targetrender` (кругляшок, квадрат, современный, призраки), ADR-0088 |
| `modules/render/src/main/resources/assets/kuruma/shaders/core/style7_sky.vsh`, `style7_sky_{sky,cinematic,nightfall,themed}.fsh` | Там же, `shaders/core/sky/sky.vsh` побайтно и `{sky,cinematic,nightfall,themed}.fsh`: строки 5–17 (отдельные `uniform`) заменены одним блоком std140 `Style7Sky` с теми же именами и комментарием, остальное без изменений | Rain (CC0-1.0) | Небо варианта Rain функции `skycolor`, ADR-0211; совпадение с эталоном — `tools/verify/style7_sky_port_check.py` |
| `modules/features-visuals/src/main/resources/assets/kuruma/textures/particles/style7/{dollar,glow,heart,lightning,point,snowflake,star,starnew}.png` | Там же, `textures/world/particles/*.png`, побайтно (`glow.png` совпадает с `bodyglow/glow.png`) | Rain (CC0-1.0) | Картинки частиц удара, воздуха и следа «Новый» варианта Rain, ADR-0212 |
| `modules/menu-screens/src/main/resources/assets/kuruma/textures/start/style7/backgrounds/01…11.png` | Там же, `textures/gui/mainmenu/background_01…11.png`, побайтно | Rain (CC0-1.0) | Фоны главного меню стиля 7, ADR-0213 |
| Ветки стекла, тени и градиента вниз в `modules/render/src/main/resources/assets/kuruma/shaders/core/style7_rect.fsh` | Там же, `shaders/core/rect/rectangle.fsh`: `radialGradientColor`, `gaussianIntegral`, `roundedRectShadow` и ветка тени `main` | Rain (CC0-1.0) | Кнопки главного меню стиля 7, ADR-0213; совпадение — `tools/verify/style7_port_check.py` |

## Linken Visuals

В `fabric.mod.json` снимка Linken 2.0 указано «All Rights Reserved»; по решению владельца
берутся поведение, формулы и ассеты с записью здесь, код не переносится (гейт `verifyProvenance`).

| Что | Источник | Права | Основание |
|---|---|---|---|
| `modules/render/src/main/resources/assets/kuruma/textures/hud/island/{connected,offline}.png` | Ветка референсов, `_linken_ref/linkenvisuals-2.0/src/main/resources/assets/linkenvisuals/fonts/iconsnew.{json,png}`, глифы «O» и «I», выведены из MTSDF-атласа в PNG 128 px скриптом `tools/icons/island_icons.py` | Linken, все права защищены | Владелец разрешил брать ассеты эталонов, риск принят им. Значки соединения динамического острова, ADR-0186 |
| `modules/render/src/main/resources/assets/kuruma/textures/hud/killstreak/sword.png` | Там же, `assets/linkenvisuals/textures/gui/modules/sword.png`, побайтно | Linken, все права защищены | То же решение. Меч карточки серии убийств, ADR-0187 |
| `modules/menu-screens/src/main/resources/assets/kuruma/textures/start/style5/background.png` | Там же, `assets/linkenvisuals/mainmenu/bg-tower.png`, побайтно | Linken, все права защищены | То же решение. Фон главного меню стиля 5, ADR-0188 |
| `modules/menu-screens/src/main/resources/assets/kuruma/textures/start/style5/icons/{players,person,gear,power}.png` | Там же, `fonts/icons2.{json,png}`, глифы «C», «A», «B», «D», выведены из MTSDF-атласа скриптом `tools/icons/island_icons.py` | Linken, все права защищены | То же решение. Значки кнопок стартовых экранов стиля 5, ADR-0188 |
| `modules/hooks/src/main/resources/assets/kuruma/sounds/killstreak/{double_kill,triple_kill,mega_kill,monster_kill,rampage}.ogg` | Там же, `assets/linkenvisuals/sounds/dota_{double_kill,triple_kill,mega_kill,monster_kill,rampage}.ogg`, побайтно | Голосовые реплики игры Dota 2 (© Valve Corporation) в составе Linken; отдельной лицензии в снимке нет | То же решение владельца, риск принят им. Озвучка уровней серии убийств, ADR-0187 |
| `modules/features-visuals/src/main/resources/assets/kuruma/textures/style5/marker.png` | Там же, `assets/linkenvisuals/client/xuynya/marker.png`, побайтно | Linken, все права защищены | То же решение. Картинка режима «Оригинал» Target ESP стиля 5, ADR-0221 |
| `modules/features-visuals/src/main/resources/assets/kuruma/textures/style5/glow.png` | Там же, `assets/linkenvisuals/client/xuynya/ghost_bloom.png`, побайтно | Linken, все права защищены | То же решение. Светящиеся точки Target ESP и эффектов убийства стиля 5, ADR-0221, ADR-0222 |
| `modules/features-visuals/src/main/resources/assets/kuruma/models/cosmetics/{hat_crown,hat_cap,hat_straw,hat_top_hat,hat_bunny_ears,hat_gas_mask,hat_headlamp,hat_headphones,hat_satellite_dish,hat_ski_goggles,back_backpack,back_armored_vest,back_quiver,back_safety_vest,back_shark_fin,back_tactical_belt,shield_edgy,shield_knight,shield_round,shield_tactical}.geo.json` и `.../textures/cosmetics/models/<те же имена>.png` | Там же, `assets/linkenvisuals/cosmetics/models/{hat_crown,hat_cap,hat_straw_hat,hat_top_hat,head_*,body_*,shield_*}.json` (поле `geometry`) и `assets/linkenvisuals/textures/cosmetics/models/*.png`, скрипт `tools/cosmetics/extract_extra_models.py` | Linken, все права защищены; модели в снимке помечены как перенесённые из каталога стороннего мода косметики по разрешению владельца снимка (`THIRD_PARTY_ASSETS.md` снимка) | То же решение владельца, риск принят им. Вторая партия моделей общей косметики, ADR-0224 |
| `modules/features-visuals/src/main/resources/assets/kuruma/models/cosmetics/hat_caramel_drink.geo.json`, `.../textures/cosmetics/models/hat_caramel_drink.png` | Там же, `cosmetics/models/hat_caramel_frappuccino.json`, `textures/cosmetics/models/hat_caramel_frappuccino.png`; исходная модель — Blockbench Workshop, автор wasabi | CC0 1.0 (по записи в `THIRD_PARTY_ASSETS.md` снимка) | Шапка «Карамельный напиток», ADR-0224 |
| `modules/features-visuals/src/main/resources/assets/kuruma/animations/arm_wave.animation.json` | Ветка референсов, `_linken_ref/linkenvisuals-2.0/src/main/resources/assets/punchy/animations/player_3_p.animation.json`, побайтно (клип `say_hi`) | Linken, все права защищены | Владелец разрешил брать ассеты эталонов, риск принят им. Клип взмаха левой руки режима «Приветствие рукой» функции «Анимации», ADR-0279 |
| `modules/menu-screens/src/main/resources/assets/kuruma/textures/start/style5/welcome.json` | Там же, `assets/linkenvisuals/mainmenu/welcome.json`, побайтно (7778 байт, SHA-256 `a60bfde0…758ec60df`; экспорт анимации приветствия, один путь с обрезкой) | Linken, все права защищены | То же решение. Рукописная надпись приветствия главного меню стиля 5, воспроизведена своим проигрывателем, ADR-0280 |

## Mio

Mio — чит-клиент; снимок восстановлен декомпиляцией, права не указаны. По решению владельца
берутся только визуальные функции, разрешённые на серверах, — поведение и ассеты с записью
здесь; код не переносится, не собирается и не запускается.

| Что | Источник | Права | Основание |
|---|---|---|---|
| `modules/features-visuals/src/main/resources/assets/kuruma/textures/glint/shine.png` | Ветка референсов, `_mio_ref/mio-sources/src/main/resources/assets/mio/textures/shine.png`, побайтно (SHA-256 `2af6ca63…85edaa`) | Не указаны | Владелец разрешил брать ассеты эталонов, риск принят им. Текстура блеска `glint`, ADR-0092 |
| Цвета, размеры строк и поведение Click GUI (`UIModule`: `#C794F4` с альфами 130/30/115/90/15, затемнение (32, 13, 48) при 100, текст (225, 225, 225); строка модуля 4 + текст, градиент слева направо, цвет включённого въезжает слева, «+»/«−»), тень текста 0,7 | `_mio_ref/mio-sources/src/main/java/me/mioclient/UIModule.java` и классы оформления в том же снимке, только чтение | Не указаны | Только поведение, формулы и числа; код не переносится. Стиль 9, ADR-0226/0227, 2026-11-28 |
| Поведение Trails, Trajectories и Borders: след линией с оттенком по возрасту точки, удержание и затухание; диск радиуса 0,25 с альфой 60 и кольцом на грани падения; границы чанков по `ChunkPos` | `_mio_ref/mio-sources/src/main/java/me/mioclient/{TrailsModule,TrajectoriesModule,BordersModule}.java`, только чтение | Не указаны | Только поведение и числа; ассеты не берутся, код не переносится. Стиль 9, ADR-0260–0262, 2026-12-02 |
| Поведение Particles, BreakHighlight, KillEffects и Ambience: подстройка цвета, размера и скорости ванильных частиц по видам; рамка ломаемого блока, растущая с прогрессом; пепел (обычный и белый) на месте гибели; глубина резкости | `_mio_ref/mio-sources/src/main/java/me/mioclient/{ParticlesModule,BreakHighlightModule,KillEffectsModule,AmbienceModule}.java`, только чтение | Не указаны | Только поведение; числа и значения по умолчанию свои, ассеты не берутся, код не переносится. ADR-0311–0314, 2026-12-02 |

## FlowerLegit («EasyEnd Flower Client»)

Чит-клиент, код в нативной DLL; лицензия в снимке **не указана**. Решение владельца 2026-11-28 —
переносить шейдеры с указанием лицензии ([ADR-0208](ADR/0208-flower-shader-sources.md)). Программа
восстановлена из строк DLL: возвращены только закрывающие скобки верхнего уровня, обычные uniform
собраны в один блок std140, переписан один комментарий, код тела не менялся; вывод совпадает с восстановленным эталоном побитно
(`tools/verify/atmosphere_port_check.py`). Риск по правам принят владельцем.

| Что | Источник | Права | Основание |
|---|---|---|---|
| `modules/render/src/main/resources/assets/kuruma/shaders/core/atmosphere.vsh` | Ветка референсов, `_flower_ref/client-offline.dll.strings.txt`, строки 29191–29196 (вершинный шейдер `skyfx`) | Не указана | Решение владельца 2026-11-28. Экранный треугольник атмосферы, ADR-0207 |
| `modules/render/src/main/resources/assets/kuruma/shaders/core/atmosphere.fsh` | Там же, строки 29197–29602 (фрагментный шейдер `skyfx`) | Не указана. `hash12`/`hash13`/`hash31` — по виду «Hash without Sine» Dave Hoskins (MIT, Shadertoy `4djSRW`); остальное — первоисточник не установлен | Решение владельца 2026-11-28. Небо 10 стилей, мокрый мир, объёмный туман, ADR-0207 |
| `modules/render/src/main/resources/assets/kuruma/shaders/core/player_glow.vsh` | Ветка референсов, `_flower_ref/client-offline.dll.strings.txt`, строки 29191–29196 (тот же экранный треугольник `skyfx`) | Не указана | Решение владельца 2026-11-28. Треугольник свечения игроков, ADR-0210 |
| `modules/render/src/main/resources/assets/kuruma/shaders/core/player_glow.fsh` | Там же, строки 29603–29613 (программа `glow`, восстановлена `tools/verify/strings_glsl.py`) | Не указана | Решение владельца 2026-11-28. Свечение по мипам маски; возвращена `}`, два uniform собраны в блок `PlayerGlow`, добавлен комментарий; тело не менялось. Вывод сверен с эталоном побитно (`tools/verify/player_glow_port_check.py`), ADR-0210 |

## Чего здесь нет

- Остальных текстур, звуков и шейдеров SOUP: иконки категорий перенесены (строка выше); следующие
  файлы получат строку в первой таблице с путём в SOUP и ссылкой на решение владельца.
- Кода SOUP, Holo RECODE и `limbo`: он не переносится по правилам проекта.
- Кода и прочих ассетов System DLC by DENTO, кроме перечисленного ниже в «Исправлении записи
  2026-11-24»: из ассетов взяты атлас шрифта, текстуры звезды и светящейся линии по отдельным
  разрешениям выше. Атлас значков в сборку не входит. Шейдеры эталона читаются инструментами
  проверки `tools/verify/`.

## Исправление записи 2026-11-16

Прежняя строка этого файла называла атласы `inter*_*.{png,json}` растеризацией, полученной в
проекте 2026-11-14. Это неверно: 44 файла атласов побайтно совпадали с атласами ветки `limbo`
(`Fix/007`). Они удалены вместе со старым модулем `render`.

## Исправление записи 2026-11-24

Прежняя строка «Чего здесь нет» утверждала, что стиль System перенесён «по виду и формулам своим
кодом». Для двух шейдеров это было неверно: `modules/render/.../shaders/core/system_glass.fsh` (с
2026-11-21, коммит `b149fffc`) и `system_face.fsh` были текстом шейдеров DENTO `liquidglass.fsh` и
`texture.fsh` с теми же функциями, именами и порядком строк (58 из 113 и 17 из 27 строк дословно,
находка F-01 аудита `audit/2026-11-24-arch-styles.md`). Оба шейдера переписаны с нуля по описанию
формул в ветке `agent/provenance` (ADR-0110); вывод совпадает с прежним во всех байтах
(`tools/verify/shader_rewrite_check.py`).

Так же был близок к DENTO и `system_rect.fsh` (функции `rectangle.fsh` и `corner_bracket.fsh`
с их именами); он переписан тем же способом и с тем же доказательством.

Гейт `verifyProvenance` теперь сравнивает код модулей с референсами (ADR-0111). Он нашёл ещё
копии, не переписанные на эту дату, — они записаны долгом в `provenance.txt`:
шейдер `cosmos.fsh` (Strange Legacy `cosmos_composite.fsh`); Java-классы, перенесённые из Strange Legacy слишком близко к
тексту (`StrangeFireflies`, `StrangeTrails`, `CursorParticlesFeature`, `StrangeKillEffect`,
`GhostFeature`, `GpsRoute`, оба `GpsRenderer`, `WavPlayer`, `StrangeBlockOutline`,
`SmoothCameraFeature`, часть `HandTweaksFeature`), и `HandTweaksFeature`, сохранивший структуру
класса ветки `limbo`.

Шейдеры размытия Rain (`rain_kawase_up/down.fsh`) и часть `rain_rect.fsh` близки к шейдерам Rain
Visuals (`kawase/upscale.fsh`, `downscale.fsh`, `include/math_utils.glsl`); лицензия Rain — CC0-1.0,
она перенос разрешает. `glass_up.fsh` и `glass_down.fsh` — опубликованный двойной фильтр Kawase
(M. Bjørge, «Bandwidth-Efficient Rendering», ARM, SIGGRAPH 2015), который так же приводит и Strange.

## Долг происхождения закрыт (ADR-0130–0134), 2026-11-24

Копии, записанные выше долгом, переписаны своим кодом по записи поведения в ADR-0130–0134; вывод
совпадает с прежним побайтно (офскрин-сравнение шейдера, тесты-оракулы классов). Из Strange
Legacy остались только поведение, формулы и ассеты; из ветки `limbo` — ничего.

| Файл | Был близок к | ADR | Доказательство |
|---|---|---|---|
| `modules/render/.../shaders/core/cosmos.fsh` | Strange Legacy `cosmos_composite.fsh` (1178 посл., 65 строк) | ADR-0130 | `tools/verify/cosmos_rewrite_check.py`: ALL IDENTICAL; теперь 0 посл., 10 строк |
