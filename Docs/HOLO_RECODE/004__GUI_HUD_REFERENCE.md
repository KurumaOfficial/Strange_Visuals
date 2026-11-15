# 004 — GUI/HUD: проверенные константы и правила

Источник истины — **исходники SOUP** (`_soup_ref/soup-visuals-beta-3.0.0-master`), а не документы Holo.
Holo-документы (`ORIGINAL_GUI_HUD_STYLE_ANALYSIS.md`, `001__GUI_THEME_1_RECODE_PLAN.md`,
`002__FEATURE_TRANSFER_REGISTRY.md`) использованы как карта и как список ловушек; каждое число ниже
сверено с кодом SOUP. Где Holo расходится с SOUP — это прямо помечено; полный список ошибок — в
[`REVIEW.md`](REVIEW.md).

## 1. Палитра и цветовая математика

### 1.1. DarkPalette (проверено)

| Роль | Значение | SOUP |
|---|---|---|
| `MAIN_GUI_COLOR` | `0xFF1A1A20` | `base/util/color/DarkPalette.java:6–8` |
| `GUI_RECT_COLOR` | `0xFF1E1E24` | `:11–13` |
| `GUI_RECT_COLOR_2` | `0xFF22222A` | `:16–18` |
| `RECT_COLOR` | `0xFF1C1C22` | `:21–23` |
| `RECT_DARKER_COLOR` | `0xFF181820` | `:26–28` |
| `TEXT_COLOR` | `0xFFD4D4D8` | `:31–33` |
| `DESCRIPTION_COLOR` | `0xFF878894` | `:36–38` |
| `OUTLINE_COLOR` | `0xFF3A3A42` | `:41–43` |
| `FRIEND_COLOR` | `0xFF4ADE80` | `:46–48` |

Это те же значения, что в `MASTER_PROMPT.md:3640–3646` для GUI. **Не** те, что в hex-колонке
`ORIGINAL_GUI_HUD_STYLE_ANALYSIS.md:689–701`: там 6 из 8 hex-значений сдвинуты на единицу
(`0xFF191A20` вместо `0xFF1A1A20` и т.д.). Десятичные значения в том документе верны; hex — нет.

### 1.2. Производные цвета (проверено по `ColorUtil`)

| Формула | Результат | Источник |
|---|---|---|
| `getRect(0.7F)` = `multAlpha(RECT_COLOR, 0.7f)` | `0xB21C1C22` | `ColorUtil.java:143–145, 465–467` |
| `getRectDarker(0.9F)` | `0xE5181820` | `ColorUtil.java:469–471` |
| `getGuiRectColor(0.5F)` | `0x801E1E24` | `:458–460` |
| `getOutline(0.5F, 1F)` | `0x803A3A42` | `:525–527` |
| `getOutline(0.75F, 0.5F)` | **`0xBF747484`** | `:525–527`, `:166–173` |

Важно: `multBright` **делит** каналы на `percent01` (`ColorUtil.java:166–173`). Поэтому
`getOutline(0.75F, 0.5F)` — это более светлый серый `0xBF747484`, а не тёмный `0x803B3B42`.
В `MASTER_PROMPT.md:2151–2155, 4482–4498` записаны `0xB21B1B22`, `0xFF3B3B42`, `0x803B3B42` —
это ошибки, унаследованные из hex-колонки Holo. Их нужно заменить на `0xB21C1C22`, `0xFF3A3A42`,
`0xBF747484` (эти значения уже исправлены в `MASTER_PROMPT.md`).

## 2. Каркас меню

| Параметр | Значение | SOUP |
|---|---|---|
| Размер | `322 × 233` | `MenuScreen.java:87–88` |
| Позиция | центр экрана, `x = width/2 - 161`, `y = height/2 - 116` | `:94–95` |
| Радиус панели | `4`, softness `1`, thickness `2` | `BackgroundComponent.java:22–26` |
| Fill | `MAIN_GUI_COLOR` | там же |
| Outline | `OUTLINE_COLOR` | там же |
| Вертикальный разделитель | `x+32, y+28, 1×207` | `:28–29` |
| Горизонтальный разделитель | `x+1, y+27, 321×1` | `:31–32` |
| Цвет разделителей | `getOutline(0.5F, 1)` = `0x803A3A42` | там же |
| Заголовок-«pill» | `x+60+61·searchProgress, y+5`, ширина `font14(title)+8`, высота `17` | `:40–48` |
| Pill: радиус/толщина | `3 / 2`, softness `1`, fill `getGuiRectColor(0.5)` | `:45–48` |
| Текст заголовка | `pillX+4, y+12`, font `14`, `DESCRIPTION_COLOR` | `:50–52` |

Порядок отрисовки в SOUP: background → user → search → categories → home → описание модуля,
затем `WindowManager` (`MenuScreen.java:68–75, 105–108`). Наш экран должен сохранять этот порядок,
иначе popup/описание перекрываются неверно.

## 3. Header-виджеты

### 3.1. Home

- позиция `x+8, y+5`, размер `17×17` (`HomeComponent.java:27–28`, `MenuScreen.java:103`);
- радиус `3`, thickness `2`, softness `1`, fill `0x801E1E24` (`:47–51`);
- иконка `7×7` по центру (`:53–55`);
- hover-scale `1.15` за `200 ms` (`:20, 37, 43`);
- цвет иконки: `overCol(DESCRIPTION, CLIENT, selectProgress)`; рамка:
  `overCol(OUTLINE, CLIENT, selectProgress)` (`:44–45`);
- клик — ровно `17×17`, переход в `HOME` (`:66–68`).

### 3.2. Search

- позиция `x+35, y+5`; высота `17`; ширина анимируется `17 → 78` через
  `lerp(delta*0.5, …)` (`MenuScreen.java:101`; `SearchComponent.java:36–38, 63–67`);
- радиус `3`, thickness `2`, softness `1`, fill `0x801E1E24` (`:86–87`);
- иконка `7×7`: в свёрнутом состоянии по центру, в развёрнутом — `x+width-7-5`; позиция
  интерполируется (`:89–101`);
- текст: `x+4, y+height/2-1`, font `12`, бюджет `78-7-12 = 59 px` (`:144, 210`);
- курсор: `0.5×7`, `x+4+caret`, `y+height/2-3.5`, мигание `500 ms` (`:148–155`);
- scissor текста: `x+1, y, width-15, height` (`:110`);
- hover-scale `1.15`, 200 ms; select — 200 ms (`:40–41, 76–82`);
- автодополнение — `0x77` alpha, font 12 italic (`:115–137`).

### 3.3. User

- компонент позиционируется в `x+257, y+36` (`MenuScreen.java:99`), но рисует бокс по
  `x+5, y-30` — фактически `menuX+262, menuY+6`, размер `54×16` (`UserComponent.java:40, 49`);
- радиус `4`, thickness `2`, softness `0.5`, fill `0x801E1E24`, outline `OUTLINE_COLOR`
  (`:49–50`);
- при активной `PERSONAL_INFO` поверх рисуется рамка `CLIENT_COLOR` и fill `GUI_RECT_COLOR_2`
  с alpha-анимацией `300 ms` (`:28–29, 52–57`);
- аватар `10×14` в `x+8, y-27` (`:59`);
- внешний статус-круг: `x+15, y-20.5`, `3.5×3.5`, round `1.75`, fill `GUI_RECT_COLOR`
  (`:61–62`);
- внутренний: `x+15.75, y-19.75`, `2×2`, round `1`, `0xFF26C68C` (`:64–65`);
- scissor `53×15` в `x+5.5, y-29.5` (`:68`);
- username: font `8` bold, `x+20, y-24`; роль: font `8`, градиент `darker→lighter(CLIENT)`,
  `x+20, y-19` (`:70–73`);
- hover-scale `1.15`, 200 ms (`:28, 44`).

## 4. Rail категорий

| Параметр | Значение | SOUP |
|---|---|---|
| Иконка | `x+11, y+49+i·25`, `11×11` | `CategoryContainerComponent.java:60–63, 71` |
| Шаг | `25` (`11 + 14`) | `:71` |
| Hit-зона | `23×23` — иконка + `6 px` padding с каждой стороны | `CategoryComponent.java:210–218` |
| Selection-квадрат | `17×17` в `iconX-3, iconY-3` | `CategoryContainerComponent.java:98–101` |
| Selection: радиус | `3`, thickness `2`, softness `1` | `:108–112` |
| Selection: fill | `getGuiRectColor(0.5)` = `0x801E1E24` | `:111` |
| Selection: outline | `overCol(OUTLINE, CLIENT, selectProgress)`, 300 ms | `:33, 103–106` |
| Selection: движение | `interpolateSmooth(4, …)`; при drag меню — мгновенно | `:89–96` |
| Hover | scale `1.15`, 200 ms, `Decelerate` | `CategoryComponent.java:44–45, 367–370` |
| Цвет иконки | `overCol(DESCRIPTION, CLIENT, selectProgress)` | `:373–377` |
| Звук | `CHANGE_CATEGORY`, vol `2.0`, pitch `1.3` | `:220` |

В текущем `gui-soup`: `RAIL_X=4`, `RAIL_Y=32`, `RAIL_STEP=24`, hit `24×20`. Это не альтернатива
SOUP, а ошибка: правильные значения — `11 / 49 / 25 / 23×23`, selection `17×17`.

## 5. Контент и карточки

### 5.1. Сетка

- scissor: `x+33, y+28, width-33, height-29` (`CategoryComponent.java:120–126, 139–145, 174–178`);
- колонки: `x = menuX + 42 + column·140`; ширина карточки `130`, gap X `10`
  (`:168–170, 187–189`);
- вертикальный gap `10` (`:171`);
- карточки выкладываются **снизу вверх**: цикл идёт от последнего элемента к первому, `offsets`
  уменьшаются, поэтому первый по списку элемент оказывается внизу (`:180–195`);
- первый (нижний) элемент имеет `y = menuY + 42`;
- базовая высота карточки: `28`, если `showEnable == false`, и `46`, если `true`
  (`ModuleComponent.java:411–415`);
- `column` считается при обходе с конца: `columnIndex++ % 2` (`CategoryComponent.java:403–410`);
- для `CLIENT`: `Theme → 0`, `Fake Player`/`Key Bind → 1`, остальные — по общему правилу
  (`:385–399`);
- scroll: `scroll += amount * 20`, clamp `[-maxScroll, 0]`; сглаживание
  `interpolateSmooth(2, …)` (`:201–203, 294`);
- `maxScroll` считается от `visibleHeight = menuHeight - 38 = 195`, **не** от `42`: верхняя
  граница первой карточки и высота scroll-области — разные числа (`:434–441`);
- скролл-область — весь контент, а не только карточки (`:285–296`).

### 5.2. Карточка

| Параметр | Значение | SOUP |
|---|---|---|
| Header | `width×18`, верхние углы `5`, нижние `0`, fill `GUI_RECT_COLOR_2` | `ModuleComponent.java:130–131` |
| Корпус | `round 5`, softness `1`, thickness `2.2`, fill `getRectDarker(0)` (прозрачный) | `:137–138` |
| Outline по умолчанию | `getOutline(0.56)` = `0x8F3A3A42` | `:133` |
| Outline включённой | `CLIENT_COLOR`, 300 ms | `:118, 134–135` |
| Hover-scale | `0.95 → 1.0`, 200 ms | `:62, 120` |
| Имя | font `14` bold, `x+9` (или `x+18` при collapse), `y+8`, `TEXT_COLOR` | `:145–146` |
| Стрелка | `10×10` в `x+4, y+4`, `DESCRIPTION_COLOR`, поворот `-90°…+90°`, 300 ms | `:140–143, 450–460` |
| Чекбокс | `8×8` в `x+width-16, y+27` | `:152–156` |
| Copy/paste cooldown | `150 ms` | `:60` |

Текущий `gui-soup`: высота `24`, gap `6`, верх `38`, колонка `index % 2`. Правильно: высота
`28/46`, gap `10`, верх `42`, колонка от обратного обхода. Это меняет и hit-test, и scroll.

## 6. Виджеты настроек

| Виджет | Проверенные константы | SOUP |
|---|---|---|
| Slider | ширина `45`, правый отступ `9`, track `1 px`, thumb `6×6` (внутри `4×4`, round `3/2`), hit `45×6`, значение `BigDecimal HALF_UP 2` | `ValueComponent.java:22, 54–56, 109–131, 138–139` |
| Checkbox | `8×8`, round `1.5`, thickness `2`, softness `0.5`; alpha `300 ms`, stencil `200 ms`; галочка `4×4` | `CheckComponent.java:24–46, 55–59` |
| Color preview | `7×7`, round `3.5`, в `x+width-15.5, y+height/2-3.5` | `ColorComponent.java:49–53` |
| ColorWindow | `150×165` | `:83–84` |
| Модуль-описание | font `16`, lineHeight `4`, padding `4`, maxWidth `300`, round `4`, thickness `2`, softness `1`; `bottomY = menuY+238` | `ModuleDescriptionComponent.java:35–71` |

`001__GUI_THEME_1_RECODE_PLAN.md:794` даёт только `WINDOW_ROUND=6, THICKNESS=2, SOFTNESS=1,
HEADER_HEIGHT=17` — размеров окна там нет. Размер `150×154` записан в `MASTER_PROMPT.md:1826,1956`
и расходится с SOUP (`150×165`). Менять только число нельзя: внутренняя раскладка ТЗ посчитана под
154 (swatches заканчиваются на `y+153`), поэтому нужна сверка всего picker'а с SOUP, а не
косметическая правка размера. Checkbox round `0` из Holo-анализа тоже неверен: SOUP — `1.5`.
Для нас истина — SOUP.

## 7. Анимации и звуки

Проверенные по SOUP длительности:

- hover/selection header и rail — `200 ms` `Decelerate` (`HomeComponent.java:20–21`,
  `SearchComponent.java:40–41`, `CategoryComponent.java:44–46`);
- user alpha — `300 ms` (`UserComponent.java:29`);
- selection rail — `300 ms` (`CategoryContainerComponent.java:33`);
- checkbox alpha/stencil — `300/200 ms` (`CheckComponent.java:24–30`);
- card hover — `200 ms`; outline — `300 ms`; collapse — `250 ms`; arrow — `300 ms`
  (`ModuleComponent.java:62–65`);
- открытие меню — `200 ms` linear (`MenuScreen.java:47`).

Звуки (SOUP `SoundManager`, значения заявлены в Holo-анализе, проверить при реализации):
`OPEN_GUI 1.0/1.0`, `CLOSE_GUI 1.0/1.0`, `CHANGE_CATEGORY 2.0/1.3`, `CLICK 1.0/1.0`,
`SLIDER_STEP 1.0/1.0`, окна `1.0/1.5`.

## 8. HUD: что проверено, а что нельзя брать на веру

### 8.1. Проверено

- Палитра и формулы — §1; HUD Theme 1 обязан использовать те же токены, а не собственные hex.
- Armor: `82×22`, 4 слота, item `16`, spacing `20`, padding `3`; при включённом HotBar —
  `screenW/2 + (RIGHT ? 100 : -187)`, `screenH-27`, панель `round 3, thickness 2, softness 1`,
  fill `0xB21C1C22`, outline `0xFF3A3A42` (`Armor.java:24–56`).
- При выключенном HotBar SOUP переключается на ванильный hotbar-спрайт: `screenH-19`,
  два scissor-окна по `41 px`, `drawArmorStacks(0,0)` (`Armor.java:43–55`). Holo-реестр эту
  ветку потерял; при переносе Armor её нельзя игнорировать.

### 8.2. Непроверенные числа Holo

Геометрия HUD-элементов в `002__FEATURE_TRANSFER_REGISTRY.md` (BossBars `156×3.5`, HotKeys `80×16`,
Inventory `123×63`, Watermark `92×16`, TargetHud `100×36/120×46` и т.д.) — это **Holo original**,
а не SOUP. Часть чисел совпадает с SOUP, часть нет. До реализации каждого элемента нужно открыть
его SOUP-класс и записать `file:line`; использовать реестр как готовую спецификацию нельзя.

Примеры расхождений:

- CrossHair: Holo-реестр перечисляет `crossSize/crossGap/blobRotation/ringRotation/...`
  (`002__FEATURE_TRANSFER_REGISTRY.md:459–491`), а SOUP `CrossHair.java:25–139` объявляет
  `style/width/height/blobsize/blobthickness/attacksizemultiplier/entitywidthmultiplier/.../ringsize/
  ringthickness/ringroundness/attackindent/indent/dynamicrange/dynamicspeed/dynamicbackspeed/
  invertcolor/targetcolor`. Это разные наборы настроек, а не переименования.
- TargetHud: в реестре две несовместимые схемы — 24 настройки (`:401–426`) и 23 (`:1424–1448`)
  при заявленных 25; расходятся даже дефолты `particleSpeed`/`particleLifetime`.
- F019 Watermark: `getOutline(0.75F, 0.5F)` в реестре записан как `0x803B3B42`
  (`:978`), фактически `0xBF747484`.

### 8.3. Правило для HUD Theme 1

1. Токены — из §1, один источник.
2. Для каждого элемента: сначала SOUP-класс и `file:line`, потом геометрия, потом реализация.
3. Golden-тест на производные цвета (`panelFill/header/separator`) — он ловит именно тот дрейф,
   который уже случился в Holo и попал в `MASTER_PROMPT`.
4. Позиции draggable сохраняются в конфиг; Holo S013 оставил их in-memory — это не норма.

## 9. Текущие расхождения `gui-soup` (на 2026-11-15)

| Область | Сейчас | Должно быть (SOUP) |
|---|---|---|
| Панель | radius `5`, outline `1.0` | radius `4`, thickness `2`, softness `1` |
| Разделители | только горизонтальный, `0x603A3A42` | оба, `0x803A3A42` |
| Заголовок | текст `Kuruma` без pill, font `16` | pill `x+60+61·p`, `17` высотой, font `14` |
| Home | отсутствует | `17×17` в `x+8,y+5`, иконка `7×7` |
| Search | иконка слева, текст `x+18`, бюджет `58` | иконка справа при раскрытии, текст `x+4`, бюджет `59` |
| User | отсутствует | `54×16` в `x+262,y+6`, аватар/статус/роль |
| Rail | `4/32/24/24×20` | `11/49/25/23×23`, selection `17×17` |
| Контент | верх `38`, карточка `24`, gap `6` | верх `42`, карточка `28/46`, gap `10` |
| Колонка | `index % 2` | обратный обход, `columnIndex % 2` |
| Scroll | положительный, без сглаживания | `[-maxScroll, 0]`, `interpolateSmooth(2)` |
| Accent | константа `0xFF3574F0` | `CLIENT_COLOR` из `StyleService` каждый кадр |
| Карточка | radius `4`, outline `1.0` | radius `5`, outline `2.2`, header `18` |

Это не «косметика»: ошибки меняют hit-test, порядок карточек и визуальный паритет. Исправлять
нужно вместе с layout-тестами, а не только глазами.

## 10. Что переносить из Holo-плана, а что нет

**Берём как требования:** порядок ввода (окна → dropdown → header → content), закрытие dropdown
по клику вне, пересчёт высоты карточки в `render`, alpha один раз в `(int)(a*255)`, per-corner
radius для dropdown, видимую деградацию вместо тихого fallback.

**Не берём:** `ShapeRenderer`/`ScissorStack`/`DrawContext`-код, `minecraft:`-шейдеры, строковые id
`"Theme 1"`, `DefaultHudStyle = holo_hud_theme_1` как догму, статусы `DONE`, hex-колонку палитры,
`CHECKBOX_ROUND=0`, ColorWindow `150×154`.

## 11. Критерий готовности Theme 1

1. Все числа §2–§6 совпадают с SOUP; layout-тест покрывает позиции, hit-test и scroll.
2. Нет захардкоженного accent: цвет берётся из `StyleService` и меняется динамически.
3. Header-виджеты (home/search/user/title) работают и визуально совпадают.
4. Карточки идут снизу вверх, колонки и высоты — как в SOUP.
5. Скриншот при GUI scale 2 и 3; сравнение с SOUP-эталоном, а не «на глаз».
6. `./gradlew build` зелёный; `nested modules verified`; live-проба открытия меню.
