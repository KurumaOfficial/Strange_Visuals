# Аудит оформления Pulse — инвентаризация до крошки (2026-11-24)

Агент «pulse-style», ветка `agent/pulse-style`. Источник:
`refs/_pulse_ref/PulseVisuals-1.21.11/` (код Yarn, имена обфусцированы: классы читаемые,
поля и методы — одной буквой) и `refs/_pulse_ref/PulseVisuals_Halloween/`. Сторона Strange Visuals —
`main` на 7b089577. Карточка источника — [FEATURE_POOL/pulse.md](../FEATURE_POOL/pulse.md),
решения — [ADR-0081](../ADR/0081-pulse-dock-layout.md) (меню и дизайн) и
[ADR-0082](../ADR/0082-pulse-hud-layout.md) (HUD).

## 1. Метод и обозначения

Сопоставление по коду: для каждого класса оформления Pulse выписаны константы размеров,
цвета (`ClickGuiColors` и локальные `Color`), длительности и кривые анимаций (`Easings`),
затем найден код Strange Visuals, который рисует то же самое. Кривые Pulse: `Easings.g/h/i` —
in/out/in-out quad, `j/k/l` — cubic, `m/n/o` — quart, `C` — out-expo, `F` — out-back; у
Strange Visuals те же формулы в `render/menu/DockAnim` (сверено по коду).

Статусы:

- **есть** — перенесено полностью, расхождений в коде не найдено (попиксельная сверка — только
  там, где она указана);
- **частично** — перенесено, но найдено конкретное отличие (оно названо);
- **нет** — в Strange Visuals нет;
- **вне объёма** — не переносится по правилам владельца (автоматизация, чужие серверы,
  скрытая информация) или это не оформление;
- **зона функций** — визуал мировой функции; её ведут агенты «pulse-features» (доводка) и
  «port-pulse-mio» (новые), здесь только перечислено.

Колонка «Где у Strange Visuals» даёт путь от `modules/`. `gui-pulse`, `hud-soup` и `_planned/*`
сейчас переименовывает агент rename (Pulse → стиль 6), пути там поменяются.

## 2. Общие свойства рендера Pulse (касаются всего GUI и HUD)

| № | Свойство Pulse | Где в Pulse | Strange Visuals | Статус |
|---|---|---|---|---|
| R1 | Весь GUI и HUD рисуется в собственной единице: 2 пикселя кадра на единицу, **независимо от масштаба GUI Minecraft** (`ScaleUtils.a(2.0)`, `Renderer2D.b(2,2)`); экран меню — `ширина/4 − 205,5`, то есть центр | `ClickGuiScreen.a(...)`, `PulseHudRenderer.a(...)`, `utils/render/ScaleUtils` | Меню: `DockMenuScreen.place()` — масштаб `min(1, вмещается)` в единицах GUI, то есть 1 единица = масштаб GUI пикселей; HUD — в единицах GUI | **частично**: совпадает только при масштабе GUI 2. При 3 и 4 у Strange Visuals всё в 1,5 и 2 раза крупнее; в маленьком окне Strange Visuals уменьшает меню, Pulse — нет. Нужно решение (ADR «Отступления» или перенос режима) |
| R2 | Текст «двумя цветами» (`FontRenderer.a(s, x, y, c1, c2, ms)`) на деле рисуется **одним средним цветом**: каналы `(c1 + c2) >>> 1` | `utils/render/font/FontRenderer` | `PulseCard.frame` рисует значок заголовка цветом `c1` = (115, 83, 255); ADR-0082 называет это «градиентом сверху вниз» | **частично**: верный цвет значков заголовков Hot Keys, Potions, Cooldowns — (92, 64, 214), а запись «Отступления» в ADR-0082 неверна (§9.1) |
| R3 | Позиция текста округляется до 0,5 единицы (= целый пиксель кадра) по X и Y | `FontRenderer.a(MatrixStack, …)` | `Draw.text` прищёлкивает к пикселю только базовую линию по Y; X не округляется (кроме мест с `Math.round`) | **частично**: дробный X даёт размытую выборку атласа на части строк |
| R4 | Размер шрифта задаётся в пикселях кадра: `Fonts.a[14]` = 7 единиц; полужирный `Fonts.b`, значки `Fonts.d` | `utils/render/Fonts` | `TEXT = 7`, `TITLE = 8` и т. д. — половина индекса | **есть** |
| R5 | Курсор-«рука» (`GLFW_HAND_CURSOR`) над каждым интерактивным элементом: 42 класса вызывают `MouseUtil.g()`, в конце кадра курсор ставится рукой или стрелкой | `utils/input/MouseUtil.g/i/l` | Курсор не меняется нигде (`requestCursor` не используется) | **есть** с ADR-0105 (`DockMenuScreen`, `DockRow.points`) |
| R6 | Гашение меню целиком через промежуточный слой `AlphaFramebuffer` + `blit.fsh` | `utils/render/AlphaFramebuffer` | Прозрачность каждого цвета (`FadingPaint`) | **частично**, записано в отступлениях ADR-0081 |
| R7 | Звуков интерфейса в ClickGUI, HUD, меню у Pulse **нет** (ни одного `playSound` в `ui/*`, `hud/*`; `.wav` Pulse — только звуки ударов CustomSounds) | — | `DockMenuScreen.interfaceSound(...)` — общие звуки профиля интерфейса Strange Visuals | **есть** (у Pulse пусто; общий профиль звуков Strange Visuals — не отличие стиля) |
| R8 | Кривые и длительности: наведение 0,15 с out-quad, выбор 0,2 с, док 0,3 с, смена страницы 0,35 с out-quart, гашение меню 0,2 с | все элементы | `DockAnim` — те же формулы и числа | **есть** |

## 3. ClickGUI: экран и общие элементы

| Элемент Pulse | Что рисует, числа | Где у Strange Visuals | Статус |
|---|---|---|---|
| `ClickGuiScreen` | панель 411×243,5, радиус 9,5; затемнение `shadow.png` на весь экран; пять страниц со сдвигом 0,35 с out-quart на ½ экрана + 255,5; ←/→ листают | `render/menu/DockMenuScreen` | **частично**: страниц Pulse «Метки» и «События» нет, на их месте темы и редактор HUD (отступление ADR-0081, B-PULSE-PAGES); масштаб — R1 |
| `GuiOverlay` | открытие/закрытие 0,2 с | `DockMenuScreen.fade` (out-expo 0,2) | **есть** (способ гашения — R6) |
| `BackgroundElement` | кромка белым 10/255 на 0,5 снаружи; заливка (17,17,23)→(13,13,17); свет акцента радиус 90, 25/255, обрезан панелью | `DockMenuScreen.drawPanel` | **есть** |
| `HeaderElement` | `pulse_water.png` 115×25 на 12 над панелью | `DockMenuScreen.drawHeader` — знак и имя клиента | **частично** сознательно (отступление ADR-0081) |
| `TabsElement` | вкладки в (19,19) с «/», линия на 35,5 белым 25/255; наведение 0,15, выбор 0,2 | `DockMenuScreen.drawTabs` | **есть** |
| `SearchElement` | поле 117,5×15, радиус 8,5, подъём заливки +3 при наведении, значок поиска, мигающая каретка 0,5 с in-out-quad 1↔0,3; **каретка в любом месте строки, выделение (Shift+стрелки, Home/End, Ctrl+стрелки по словам), Ctrl+A/C/V/X, Delete, подсветка выделения (115,83,255,100) радиус 2 от y+4 высотой h−8**; курсор-рука | `DockMenuScreen.drawSearch` + `render/menu/Field` | **есть** с ADR-0105 (`render/menu/TextEdit`) |
| `ClientColorElement` | кнопка-пипетка (константа 16, но `ModulesMenu` передаёт 15), значок U+E926 размером 8, +40 при наведении | `DockMenuScreen.drawColourButton` (15) | **есть**; назначение изменено (открывает темы — отступление ADR-0081) |
| `CategoriesElement` (док) | толщина 34, кнопки 22 через 28 от 6, радиус 6; в 12 от панели; удержание 150 мс → перенос; цели 25/50 белым; ориентация 0,3 с; свет выбранной кнопки (0,0,0,125)·0,7 радиус 10,7 | `DockMenuScreen.drawDock/drawDockButton` | **есть** |
| `ToggleListElement` + `ModuleEntryRenderer` | карточки 26 с шагом 34, две колонки через 6,5, от 48; имя полужирным 7 на 11 от края; переключатель 18×10 на 11 от правого края; значок клавиатуры 12 при наведении; подъём кромки +10, заливки +5 | `DockMenuScreen.drawCard`, `DockRows.toggleSwitch` | **есть** |
| `ScrollElement` | полоса 2, минимум 15, 10/25 — зона наведения; 0,15 с | `DockMenuScreen.scrollbar` | **есть** |
| `BottomFadeElement` | затухание снизу 50 высотой, радиус 25, в цвет (13,13,17) | `DockMenuScreen.drawFeatures` | **есть** |
| `SettingsPanelElement`, `SettingsPanelManager`, `ModuleSettingsPanel` | окно 150 шириной, 30…100 высотой, радиус 9,5, стрелка `arrow_v` 6,5×10,5, несколько окон, стрелка вверх/вниз, закрытие соседних | `DockMenuScreen.Popover` | **есть** (окно рядом с доком сбоку — отступление ADR-0081) |
| `OverlayElement` | общий слой всплывающих окон, затемнение 80/150, 0,15 с | `DockMenuScreen` (оверлей поверх) | **есть** |
| `ColorPickerElement` | 84,5 шириной, поле 63,5×41,5, шкала 4, отступ 10,5 | `DockRows.Swatch` | **есть** |
| `InputFieldElement` (общее поле ввода) | см. `SearchElement`, плюс режимы ввода (текст, число, ключ `XXXX-XXXX`, ник с дополнением серым (80,80,110)), placeholder (49,49,69), центрирование | `render/menu/TextEdit` (поиск и текстовые строки дока) | **есть** с ADR-0105; режимы «число», «ключ», дополнение ника — у Strange Visuals нет таких полей в доке |
| Курсор-рука | R5 | `DockMenuScreen` | **есть** с ADR-0105 |

## 4. Виджеты настроек (`common/settings/*`)

| Виджет Pulse | Числа Pulse | Strange Visuals (`render/menu/DockRows`) | Статус |
|---|---|---|---|
| `SettingsContainer` | строки ложатся друг на друга на 2; отступы 3/5/10 | `DockRows` / `Popover` | **есть** |
| `BooleanSettingElement` | 20 высотой, переключатель 18×10 | `Toggle` | **есть** |
| `NumberSettingElement` | 28, значок значения, анимации 0,1/0,15/0,2/0,3/0,4 | `Slider` | **есть** (без попиксельной сверки) |
| `ModeSettingElement` | 25, кнопка 17, выпадающий список 0,11 с, много значений — отметками | `Choice` | **есть** |
| `KeySettingElement` | 20, мигание ожидания 0,5 in-out-quad | `Bind` | **есть** |
| `InputSettingElement` | 20, поле 40…100 шириной, 14 высотой; редактирование как у `InputFieldElement` | `Text` | **есть** с ADR-0105 (ширина 40…100 за 0,15 с, кромка к акценту за 0,2 с, выделение, каретка 1×8) |
| `ColorSettingElement` | 20, образец 14 | `Swatch` | **есть** |
| `SeparatorSettingElement` | строка 18: подпись по центру размером 8 цветом (49,49,69) с альфой 1/1,5, слева и справа линии 1 высотой цветом (20,20,28) с полями 8 и зазором 6 до текста | `DockRows.Separator` | **есть** с ADR-0105 (скрыт, пока в группе нет видимых настроек — отступление) |
| `FolderSettingElement` | выбор файла из папки (свои звуки), 25 высотой | — (нет типа настройки «файл») | **нет**; нужен тип настройки в `api` — зона функций (`hitsounds`) |
| `CommandListSettingElement` | список команд (автокоманды) | — | **вне объёма** (автоматизация чата/сервера) |
| `RegionListSettingElement` | список регионов (хелперы серверов) | — | **вне объёма** |
| `ItemColorSettingElement` | цвет предмета: предмет 14 + образец | `ItemThemesSetting` → кнопка, страница тем предметов | **частично**: у Pulse строка-образец прямо в окне, у Strange Visuals — переход на страницу (общая страница для всех раскладок) |
| `ItemIconRenderQueue` | отложенная отрисовка предметов поверх слоя | `Draw`/`GuiFrame` | **есть** по смыслу |

## 5. Страницы ClickGUI

### 5.1 Модули (`menu/modules/ModulesMenu`)

Поиск 117,5×15 в (19,19), кнопка цвета 15/16, двойной щелчок за 300 мс — **есть**, кроме
редактирования поля (§3).

### 5.2 Метки (`menu/markers/*`) и события (`menu/events/*`)

**Нет** (B-PULSE-PAGES). Метки — точки на карте (значки `calendar`, `death`, `diamond`, `fast`,
`home`, `locked`, `mountain`, `repair`, `shield`), редактор с вводом координат 22, выбор значка
43,25×22. Делать вместе с функцией меток (WayPoint, зона port-pulse-mio); события — данные чужих
серверов, **вне объёма**.

### 5.3 Друзья (`menu/friends/*`)

| Элемент | Числа | Strange Visuals | Статус |
|---|---|---|---|
| `FriendsMenu` | вкладки (друзья, облачные, группы, настройки) от 19, список от 48 | `render/menu/FriendsPage` — общая страница всех раскладок | **частично**: вид Pulse не перенесён |
| `FriendsListPanel` | поле «Добавить…» с дополнением ника, строки 182,5×37 радиус 9,5, голова 24 | общий список | **нет** вида Pulse |
| `FriendItemElement` | голова 24, имя, кнопки, 1000 мс | — | **нет** |
| `GroupsPanel` | группы друзей, 8/9,5 | — | **нет** (групп у Strange Visuals нет — зона функций) |
| `FriendsSettingsPanel` | настройки друзей | — | **нет** |
| `FriendProfileOverlay` | профиль 149×67 с фоном `friends_overlay_bg.png`, голова 40 | — | **нет** |
| `CloudFriend*` | облачные друзья Pulse | — | **вне объёма** (сервер Pulse) |

### 5.4 Конфиги (`menu/configs/*`)

| Элемент | Числа | Strange Visuals | Статус |
|---|---|---|---|
| `ConfigsMenu` | поиск 117,5×15, кнопки сохранения (значок шрифтом) | `render/menu/ProfilesPage` — общая страница | **частично**: вид Pulse не перенесён |
| `ConfigItemElement` | строка 36,5, радиус 9,5, имя 11, дата 9, кнопки 19,5; переименование с полем ввода; 400 мс | — | **нет** вида |
| `ConfigContextMenu` | контекстное меню 79 шириной, строки 12, 0,25 с out-back | — | **нет** |
| `ConfigActivationModal`, `ConfigKeyCreationModal`, `ConfigKeyResultModal` | модальные окна 178,5×94/155, out-back 0,25 | — | **вне объёма** (ключи облачных конфигов сервера Pulse); вид модального окна пригодится для подтверждения удаления |

## 6. Экран биндов (`keybind/*`, `KeybindManagerScreen`)

Отдельный экран менеджера биндов: шапка и подвал с «ушами» `vec_rad.png`, клавиатура 434×152
(клавиши 16, шаг 8, радиус 4, `KeyboardKey` 0,15 с), мышь 128×152 из спрайтов `m1…m8`,
список всех биндов `AllBindsElement` 128×152, приветствие `WelcomeElement` 220×268, окна
`KeyOverlay`, `QuickBindOverlay` (0,8 с in-out), `AddActionOverlay`, `ResetOverlay` (128 шириной,
стрелка `kb_arrow.png`), поиск `KbTextInput`, гашение `KbGuiOverlay` 0,2 с out-quart, цвета
`KbColors`.

Strange Visuals: окно клавиши одной функции (`DockMenuScreen` key popover) — **есть**; экрана клавиатуры —
**нет**. Ассеты для него: `keybind/m1…m8.png`, `kb_arrow.png`, `vec_rad.png` (§14). Экран меняет
только назначение клавиш функций (`KeyBindSetting`), действия-макросы `AddActionOverlay`
(команды чата) — **вне объёма**.

## 7. Менеджер инвентаря (`invmanager/*`)

**Вне объёма**: автоматизация инвентаря (правило владельца 2).

## 8. Главное меню, пауза, выход, темы (`ui/menu/*`)

| Элемент | Числа | Strange Visuals | Статус |
|---|---|---|---|
| `PulseMainMenuScreen` | кнопки 256×24 через 6, 32/24 значки, анимации 0,2/0,35/0,4; фон — тема | — (модулей вида `menu-style` нет) | **нет** |
| `Theme`, `MenuTextures`, `ThemeOverlay` | шесть тем: blueberry, calma, cherry, christmas, fire, summer — GIF-фон + превью; окно выбора 251×158 | — | **нет** (нужен декодер GIF — `GifTexture`) |
| `PulseGameMenuScreen` | меню паузы 306×150, кнопки 24, 32 | ESC Strange Visuals + `PauseCosmeticsWidget` | **нет** вида Pulse |
| `PulseConfirmExitScreen` | 150×24 кнопки | — | **нет** |
| `PartyEscPanels`, `PauseMenuMods` | панели группы в ESC | — | **вне объёма** (сервер Pulse) |
| `AltOverlay` | менеджер аккаунтов | — | **вне объёма** (аккаунты) |
| `LoadingSpinner` | спиннер `loading_64.png` | — | **нет** (нужен вместе с косметикой) |

Главное меню — новый модуль `menu-style`: это меняет состав модулей, по `AGENT_PROMPT` §6
нужно решение владельца/координатора. Не начато.

## 9. HUD

### 9.1 Карточки (`hud/components/*`)

| Компонент | Числа Pulse | Strange Visuals | Статус |
|---|---|---|---|
| `HotKeysComponent` | радиус 8, поля 8,5, шапка 24, значок U+E910 размером 11, имя 8 полужирным, линия 1 (20,20,28), строки 12 шагом 14 от 5, значок значения 13 радиус 6, ширина ≥ 82; 0,2 с out-quad | `hud-soup/PulseHotKeysRenderer`, `PulseCard` | **частично**: цвет значка шапки (R2) — должен быть (92,64,214), сейчас (115,83,255); масштаб элемента «Масштаб» (у Pulse своя настройка на каждый элемент) |
| `PotionsComponent` | как выше, значок U+E91D, ширина ≥ 112, значок эффекта 8, имя через 2,5, разделитель вредных | `PulsePotionsRenderer` | **частично**: R2; настройка «Показывать донат-зелья» — данные чужого сервера, вне объёма |
| `CooldownsComponent` | значок U+E906, ширина ≥ 100 (`K = 100`, `Math.max(100·масштаб, содержимое)`), предмет 10, полоса | `PulseCooldownsRenderer` | **частично**: R2; минимальная ширина у Strange Visuals 112 (ADR-0082 взял её у эффектов), у Pulse — 100 |
| `WatermarkComponent` + острова | пилюля радиусом 12 с полосой вокруг, текст 7; морфинг размера 0,3 с out-cubic; очередь островов | `PulseWatermarkRenderer` | **частично**: только остров по умолчанию (см. 9.2) |
| `WatermarkSettingsPanel` | окно настроек водяного знака 150×30…120 в редакторе | — | **нет** (см. 9.3) |
| `TargetHudComponent` | 130×42, радиус 8, голова 22 радиус 4, полоса здоровья (115,83,255)→(70,46,174) с подложкой (17,17,23,153)/(16,16,21,153), «HP / 20,0», свечение (76,46,212,52), красная вспышка удара (255,0,0,≤155) | `hud-soup/TargetHudRenderer` — общая карточка | **нет** вида Pulse |
| `InventoryComponent` | слоты 16 через 2, общий фон и фон слотов (настройки) | `InventoryRenderer` — общий | **нет** вида Pulse |
| `BossBarComponent` | радиус 8, свои полосы | `BossBarsRenderer` — общий | **нет** вида Pulse |
| `ScoreboardComponent` | радиус 8 | `ScoreboardRenderer` — общий | **нет** вида Pulse |
| `ArmorHudModule` | режим прочности | `ArmorRenderer` — общий | **нет** вида Pulse |

### 9.2 Острова (`hud/island/*`)

Остров — пилюля водяного знака, которая на время превращается в другое содержимое: размер
меняется за 0,3 с out-cubic, содержимое проявляется за 0,2 с и гаснет за 0,15 с; базовый класс
`Island` — поля 8×4, радиус 12, жизнь 1000 мс, вход out-cubic 0,2, выход in-cubic 0,2.

| Остров | Что показывает | Strange Visuals | Статус |
|---|---|---|---|
| `DefaultIsland` | знак, имя, части через «/» (30/5/5) | `PulseWatermarkRenderer` | **есть** (знак клиента вместо знака Pulse — отступление) |
| `ModuleToggleIsland` | включение/выключение функции: имя, переключатель 13×10 радиус 6,5, 9,5 | уведомления — отдельный элемент `NOTIFICATIONS` общим видом | **нет** вида Pulse |
| `NotificationIsland` | уведомления (тип, значок 16, текст), 3000 мс, слияние одинаковых | `NotificationsRenderer` — общий | **нет** вида Pulse |
| `MusicIsland` | трек: обложка (скруглённая текстура), имя, исполнитель, прогресс, кнопки ⏮ ⏯ ⏭, 103/147,5/65 | — (медиа нет, B-STYLES «Медиа») | **нет**, ждёт общего источника медиа |
| `EventStatusIsland` | события сервера | — | **вне объёма** |

### 9.3 Редактор HUD

| Элемент | Числа | Strange Visuals | Статус |
|---|---|---|---|
| `DraggableManager`, `DraggableComponent` | перетаскивание, рамка 5, 0,15/0,2 с | `core/hud/HudHost` (общий), `SoupHudStyle.drawGuide` | **частично**: редактор общий для всех стилей; вид рамки Pulse не перенесён |
| `snap/SnapEngine`, `SnapLine` | прилипание 6 к краям и центрам, линии | `HudHost.SNAP = 3` (общий) | **частично**: порог 3 против 6 — в `core`, не стиль |
| `ComponentSettingsPanel` | правый щелчок по элементу в редакторе → окно 140×38…108 его настроек, стрелка, out-back 0,25 | — | **нет** |

### 9.4 Модули HUD без компонента

| Модуль | Вид | Strange Visuals | Статус |
|---|---|---|---|
| `LowHpModule` | сердце 14 и подсветка краёв экрана, сердцебиение | — | **нет**, новая функция (port-pulse-mio) |
| `HitCounterModule` | счётчик серии ударов 22/34 | — | **нет**, новая функция |
| `TNTTimerModule` | таймер над ТНТ, 8/24 | `features-visuals/TntTimerFeature` | **есть** (ограничения видимости Strange Visuals) |
| `TotemBarModule` | ряд тотемов 9×9 над хотбаром, `totem.png`/`totem_empty.png` | — | **нет**, новая функция |
| `SaturationHudModule` | насыщение | `SaturationRenderer` (общий) | вид Pulse не задан отдельным компонентом — **есть** |
| `EffectNotifyModule` | уведомление о конце эффекта через `NotificationIsland` | `potiontracker`/`notifications` | вид — см. 9.2 |
| `ClientColorModule` | цвет клиента: режим, один/два цвета, циклы 4000/6000 мс | `theme` (Strange Visuals) | **частично** — зона функций |

## 10. Косметика, эмоции, граффити, фразы

| Что | Pulse | Strange Visuals | Статус |
|---|---|---|---|
| Косметика GeckoLib/Bedrock | `features/cosmetic/*`: разбор geometry Bedrock (`GeoModelParser`), анимации, текстуры base64, плащи с кадрами; кэш `cache/bundle.json` (151 предмет) | `api/client/Cosmetics` (категории и предметы), `KurumaCapeFeature`, `ChinaHat` | **нет** движка моделей Bedrock |
| Набор Halloween | 21 модель: крылья 5, питомцы 10, рюкзаки 3, шапки 3 (`model.json`: geometry 1.12, анимация 1.8, текстура, смещения, превью) + превью граффити | — | **нет**, ждёт движка моделей; ассеты разрешены с записью в NOTICES |
| Эмоции BOBJ | `features/emote/*`, скелеты `emotes/bobj/*.bobj`, музыка, колесо `emote_wheel.fsh` | `playeranimations` | **нет** (только локально, своему игроку) |
| Граффити | `features/graffiti/*`, WebP-декали | — | **нет** (новая функция) |
| Фразы | колесо фраз, значок `icon.png` | — | **вне объёма** как отправка в чат; колесо — тот же вид, что у эмоций |
| Значок пользователей Pulse над ником/в табе | `logo.png`, `logo_free.png`, `speaker.png` | — | **вне объёма** (метка пользователей чужого клиента) |

## 11. Рендер-инфраструктура GUI

| Pulse | Strange Visuals | Статус |
|---|---|---|
| `Renderer2D` + `GlBackend` + `shape.frag/vert`: прямоугольник с радиусом и четырьмя цветами углов, контур, круг-свечение, текстура | `render/Draw`, шейдер фигур, `ShapeElement` | **есть** по смыслу; горизонтальный градиент четырьмя углами используется Pulse только в выборе цвета |
| `FontRenderer`, `GlyphMap`: атлас из TTF, X и Y кратно 0,5 | `GlyphAtlas`, `Draw.text` | **частично** (R2, R3) |
| `ScissorStack` | `Draw`/`GuiFrame` scissor | **есть** |
| `LayerManager` | слои оверлеев | `DockMenuScreen` порядок отрисовки | **есть** |
| `AlphaFramebuffer`, `OverlayFramebuffer` | гашение слоем | R6 |
| `gif/GifTexture` | GIF-фоны тем | — | **нет** (§8) |
| `particle/AeStar`, `AeParticleSystem` | звёзды-частицы (`particle_flare_001.png`) | — | зона функций (частицы мира) |

## 12. Мировые шейдеры и текстуры (зона функций)

Перечислены для полноты, оформление интерфейса их не касается: BlockOverlay (`block_cobweb`,
`block_nebula`, `block_plasma`, `block_starfield`, `block_overlay.vsh`), руки
(`hand_silhouette*`, `hand_shader`, `hand_trail*`, `post/hand_outline`), KillEffect
(`kill_impact`, `kill_lightning`, `kill_shockwave`, `kill_inferno`, `kill_spirit`, `kill_vortex`,
`post/bh_bloom_*`), Trails (`glow_line`), HitBubble/частицы (`bubble.fsh`, `bubble_1/2.png`,
`particle/*`), JumpCircles (`jump.png`, `post/jump_shockwave`), TargetESP (`target.png`,
`post/jfa_*`), пинг игрока (`player_ping_ring`, `pointer.png`), небо (`skybox`), MotionBlur
(`post/motion_blur`), цветокоррекция (`post/world_color_grading`), HitRange (`hit_range_*`,
решение владельца).

## 13. Сделано этим агентом в общих модулях (без правки `gui-*`/`hud-*`) — ADR-0105

1. Курсор-рука над интерактивными элементами раскладки дока (R5) — `render/menu`.
2. Полное редактирование полей ввода по `InputFieldElement` — каретка, выделение, буфер обмена,
   Delete/Home/End, переходы по словам, подсветка выделения (115,83,255,100) — общий
   примитив в `render/menu` и подключение в поиск и текстовые строки дока.
3. Разделитель для групп без переключателя по `SeparatorSettingElement` — `render/menu/DockRows`.
4. Ассеты экрана биндов и прочие — не перенесены: по закону «тип появляется вместе с первым
   потребителем» они придут вместе с экраном клавиатуры и другими работами §16.

## 14. Что ждёт переименования (правки внутри стилей)

- `hud-soup/PulseCard` (стиль 6): цвет значка шапки = среднее (92, 64, 214) вместо
  (115, 83, 255) (R2); исправить запись «Отступления» в ADR-0082.
- `hud-soup/PulseCooldownsRenderer`: минимальная ширина 100 вместо 112 (`CooldownsComponent.K`).
- Новые рендереры раскладки 6: TargetHud, Inventory, BossBar, Scoreboard, Armor, уведомления
  островом (`NotificationIsland`, `ModuleToggleIsland`), вид рамки редактора.
- R1 (масштаб 2 пикселя на единицу) — решение координатора/владельца: режим «как у Pulse» или
  запись в «Отступлениях».

## 15. Ассеты Pulse — каждый файл

Размер — в пикселях для картинок, иначе объём. «Ключ без отрисовки» — файл зарегистрирован в
`TextureRegistry`, но ни один вызов его не рисует (проверено поиском по всем `*.java`):
переносить нечего. «Не загружается» — файл не упомянут в коде вовсе.

| Файл (`assets/pulse/…`, корень — `resources/…`) | Размер | Использование в Pulse и статус в Strange Visuals |
|---|---|---|
| `resources/fabric.mod.json` | 2.4 КБ | Метаданные Pulse. Не переносится |
| `resources/pulse.client.mixins.json` | 3.6 КБ | Миксины Pulse. Не переносится (код) |
| `resources/pulse.mixins.json` | 0.2 КБ | То же |
| `icon.png` | 16x16 | Значок мода (`fabric.mod.json`) и ключ `icon` в `TextureRegistry` без отрисовки. Не нужен: у Strange Visuals свой значок |
| `backgrounds/blueberry.gif` | 220x124 gif | Фоны тем главного меню Pulse (`ui/menu/Theme`, анимированные GIF через `GifTexture`). **Нет**: главного меню Pulse в Strange Visuals нет (§8) |
| `backgrounds/calma.gif` | 498x281 gif | Фоны тем главного меню Pulse (`ui/menu/Theme`, анимированные GIF через `GifTexture`). **Нет**: главного меню Pulse в Strange Visuals нет (§8) |
| `backgrounds/cherry.gif` | 498x281 gif | Фоны тем главного меню Pulse (`ui/menu/Theme`, анимированные GIF через `GifTexture`). **Нет**: главного меню Pulse в Strange Visuals нет (§8) |
| `backgrounds/christmas.gif` | 640x362 gif | Фоны тем главного меню Pulse (`ui/menu/Theme`, анимированные GIF через `GifTexture`). **Нет**: главного меню Pulse в Strange Visuals нет (§8) |
| `backgrounds/fire.gif` | 220x122 gif | Фоны тем главного меню Pulse (`ui/menu/Theme`, анимированные GIF через `GifTexture`). **Нет**: главного меню Pulse в Strange Visuals нет (§8) |
| `backgrounds/summer.gif` | 500x374 gif | Фоны тем главного меню Pulse (`ui/menu/Theme`, анимированные GIF через `GifTexture`). **Нет**: главного меню Pulse в Strange Visuals нет (§8) |
| `cache/bundle.json` | 7.0 МБ | Локальный кэш облачной косметики Pulse: 151 предмет (крылья, питомцы, шапки, рюкзаки, плащи) с моделями Bedrock/GeckoLib, анимациями и текстурами base64. **Нет** (§10) |
| `cache/emote_bundle.json` | 2.3 МБ | Кэш эмоций (BOBJ-анимации, значки, музыка). **Нет** (§10) |
| `cache/graffiti_bundle.json` | 10.3 МБ | Кэш граффити (WebP-декали). **Нет** (§10) |
| `cache/phrase_bundle.json` | 918.0 КБ | Кэш колеса фраз (значки фраз). **Нет** (§10) |
| `emotes/bobj/default.bobj` | 430.5 КБ | Скелет модели игрока Steve для эмоций BOBJ. **Нет** (§10) |
| `emotes/bobj/slim.bobj` | 409.3 КБ | Скелет модели Alex для эмоций BOBJ. **Нет** (§10) |
| `font/500.ttf` | 126.1 КБ | Кодом Pulse не загружается (мёртвый ассет). Не переносится |
| `font/SF-Pro-Display-Medium.ttf` | 3.4 МБ | Кодом Pulse не загружается. Не переносится |
| `font/SFPRODISPLAYMEDIUM.OTF` | 327.6 КБ | Кодом Pulse не загружается. Не переносится |
| `font/SFPRODISPLAYMEDIUM.ttf` | 423.1 КБ | Кодом Pulse не загружается. Не переносится |
| `font/SFPRODISPLAYREGULAR.OTF` | 291.9 КБ | Кодом Pulse не загружается. Не переносится |
| `font/SFPRODISPLAYREGULAR.ttf` | 403.9 КБ | `Fonts.a` — обычный текст всего GUI/HUD. **Перенесено** (`FontFamily.SF_PRO_REGULAR`); в Strange Visuals побайтно: `render/src/main/resources/assets/kuruma/fonts/sf_pro_display_regular.ttf` |
| `font/SFProDisplay-Medium-test.ttf` | 4.3 МБ | `Fonts.b` — полужирный текст. **Перенесено** (`FontFamily.SF_PRO_MEDIUM`); в Strange Visuals побайтно: `render/src/main/resources/assets/kuruma/fonts/sf_pro_display_medium.ttf` |
| `font/brands.ttf` | 205.0 КБ | Кодом Pulse не загружается. Не переносится |
| `font/icons.ttf` | 1.1 МБ | `Fonts.c` загружается, но ни одного вызова отрисовки нет (мёртвый). Не переносится |
| `font/pulse_icons.ttf` | 19.8 КБ | `Fonts.d` — все значки GUI/HUD. **Перенесено** (`FontFamily.PULSE_ICONS`, U+E900–E940); в Strange Visuals побайтно: `render/src/main/resources/assets/kuruma/fonts/pulse_icons.ttf` |
| `font/pulseicon.ttf` | 1.3 КБ | Кодом Pulse не загружается. Не переносится |
| `lang/en_us.json` | 0.1 КБ | Три строки ссылок (Telegram, магазин, поддержка) для меню. Не переносится: ссылки чужого проекта |
| `lang/ru_ru.json` | 0.1 КБ | То же. Не переносится |
| `shaders/bloom.frag` | 0.8 КБ | Шейдер GL-бэкенда Pulse (`GlBackend`, свечение). Своё: режим `MODE_GLOW` шейдера фигур Strange Visuals (ADR-0081). есть аналог Strange Visuals (свой код, попиксельно не сверен) |
| `shaders/blur.frag` | 0.7 КБ | Размытие GL-бэкенда. Своё: `Draw.blurred`/`RainBlur`. есть аналог Strange Visuals (свой код, попиксельно не сверен); у Pulse размытие в ClickGUI не включено — меню рисует только `shadow.png` |
| `shaders/shape.frag` | 14.0 КБ | Основной шейдер фигур `GlBackend`. есть аналог Strange Visuals (свой код, попиксельно не сверен) (шейдер фигур Strange Visuals) |
| `shaders/shape.vert` | 2.0 КБ | То же |
| `shaders/shape_compat.vert` | 1.8 КБ | То же (совместимость) |
| `shaders/core/block_cobweb.fsh` | 1.6 КБ | Мировые наложения BlockOverlay/JumpCircles (космос, паутина, плазма, звёзды) — зона функций (§12) |
| `shaders/core/block_nebula.fsh` | 2.3 КБ | Мировые наложения BlockOverlay/JumpCircles (космос, паутина, плазма, звёзды) — зона функций (§12) |
| `shaders/core/block_overlay.vsh` | 0.4 КБ | Мировые наложения BlockOverlay/JumpCircles (космос, паутина, плазма, звёзды) — зона функций (§12) |
| `shaders/core/block_plasma.fsh` | 2.2 КБ | Мировые наложения BlockOverlay/JumpCircles (космос, паутина, плазма, звёзды) — зона функций (§12) |
| `shaders/core/block_starfield.fsh` | 3.7 КБ | Мировые наложения BlockOverlay/JumpCircles (космос, паутина, плазма, звёзды) — зона функций (§12) |
| `shaders/core/bubble.fsh` | 0.2 КБ | Мировые billboard-частицы HitBubble/Particles/Jump — зона функций (§12) |
| `shaders/core/glow_line.fsh` | 0.8 КБ | Следы Trails — зона функций (§12) |
| `shaders/core/glow_line.vsh` | 1.4 КБ | Следы Trails — зона функций (§12) |
| `shaders/core/hand_silhouette.vsh` | 1.1 КБ | Силуэт руки CustomHand — зона функций (§12) |
| `shaders/core/hand_silhouette_cobweb.fsh` | 2.0 КБ | Силуэт руки CustomHand — зона функций (§12) |
| `shaders/core/hand_silhouette_mask.fsh` | 0.5 КБ | Силуэт руки CustomHand — зона функций (§12) |
| `shaders/core/hand_silhouette_nebula.fsh` | 2.6 КБ | Силуэт руки CustomHand — зона функций (§12) |
| `shaders/core/hand_silhouette_plasma.fsh` | 0.9 КБ | Силуэт руки CustomHand — зона функций (§12) |
| `shaders/core/hand_silhouette_solid.fsh` | 0.7 КБ | Силуэт руки CustomHand — зона функций (§12) |
| `shaders/core/hand_silhouette_starfield.fsh` | 3.8 КБ | Силуэт руки CustomHand — зона функций (§12) |
| `shaders/core/hit_range_fill.fsh` | 1.1 КБ | HitRange — решение владельца (боевая подсказка), §12 |
| `shaders/core/hit_range_outline.fsh` | 1.2 КБ | HitRange — решение владельца (боевая подсказка), §12 |
| `shaders/core/kill_impact.fsh` | 1.8 КБ | KillEffect — зона функций (§12) |
| `shaders/core/kill_lightning.fsh` | 2.1 КБ | KillEffect — зона функций (§12) |
| `shaders/core/kill_shockwave.fsh` | 1.9 КБ | KillEffect — зона функций (§12) |
| `shaders/core/player_ping_ring.fsh` | 1.4 КБ | Пинг игрока (метка в мире) — зона функций (§12) |
| `shaders/core/skybox.fsh` | 40.0 КБ | Небо Atmosphere/WorldCustomizer — зона функций (§12) |
| `shaders/core/skybox.vsh` | 0.3 КБ | Небо Atmosphere/WorldCustomizer — зона функций (§12) |
| `shaders/fragment/blit.fsh` | 0.1 КБ | Копирование слоя `AlphaFramebuffer`. Своё не нужно: Strange Visuals гасит цвета (отступление ADR-0081) |
| `shaders/fragment/block_cobweb.fsh` | 1.6 КБ | То же, что `core/block_*` для старого бэкенда — зона функций |
| `shaders/fragment/block_nebula.fsh` | 2.0 КБ | То же, что `core/block_*` для старого бэкенда — зона функций |
| `shaders/fragment/block_plasma.fsh` | 2.2 КБ | То же, что `core/block_*` для старого бэкенда — зона функций |
| `shaders/fragment/block_starfield.fsh` | 3.8 КБ | То же, что `core/block_*` для старого бэкенда — зона функций |
| `shaders/fragment/color_picker.fsh` | 0.8 КБ | Поле насыщенности/яркости выбора цвета. Своё: `DockRows.Swatch` рисует градиентами. есть аналог Strange Visuals (свой код, попиксельно не сверен) |
| `shaders/fragment/drop_shadow.fsh` | 0.6 КБ | Тень прямоугольника (`Renderer2D`). Своё: `Draw.shadow`/`outerShadow`. есть аналог Strange Visuals (свой код, попиксельно не сверен) |
| `shaders/fragment/emote_wheel.fsh` | 3.6 КБ | Колесо эмоций и фраз. **Нет** (§10) |
| `shaders/fragment/gradient.fsh` | 1.2 КБ | Градиент с четырьмя углами. Своё: `Draw.gradientRect`. есть аналог Strange Visuals (свой код, попиксельно не сверен) |
| `shaders/fragment/hand_shader.fsh` | 12.8 КБ | CustomHand — зона функций (§12) |
| `shaders/fragment/hand_trail.fsh` | 2.4 КБ | CustomHand — зона функций (§12) |
| `shaders/fragment/hand_trail_accumulate.fsh` | 0.8 КБ | CustomHand — зона функций (§12) |
| `shaders/fragment/hue_bar.fsh` | 0.8 КБ | Радужная шкала выбора цвета. есть аналог Strange Visuals (свой код, попиксельно не сверен) (`DockRows.Swatch`) |
| `shaders/fragment/kill_impact.fsh` | 1.6 КБ | KillEffect (в т.ч. inferno, spirit, vortex) — зона функций (§12) |
| `shaders/fragment/kill_inferno.fsh` | 2.4 КБ | KillEffect (в т.ч. inferno, spirit, vortex) — зона функций (§12) |
| `shaders/fragment/kill_lightning.fsh` | 1.8 КБ | KillEffect (в т.ч. inferno, spirit, vortex) — зона функций (§12) |
| `shaders/fragment/kill_shockwave.fsh` | 1.7 КБ | KillEffect (в т.ч. inferno, spirit, vortex) — зона функций (§12) |
| `shaders/fragment/kill_spirit.fsh` | 2.7 КБ | KillEffect (в т.ч. inferno, spirit, vortex) — зона функций (§12) |
| `shaders/fragment/kill_vortex.fsh` | 2.0 КБ | KillEffect (в т.ч. inferno, spirit, vortex) — зона функций (§12) |
| `shaders/fragment/player_ping_ring.fsh` | 1.4 КБ | Пинг — зона функций |
| `shaders/fragment/rect_glow.fsh` | 0.9 КБ | Свечение прямоугольника. есть аналог Strange Visuals (свой код, попиксельно не сверен) (`MODE_GLOW`, `Draw.glow`) |
| `shaders/fragment/round_rect.fsh` | 0.5 КБ | Скруглённый прямоугольник SDF. есть аналог Strange Visuals (свой код, попиксельно не сверен) (шейдер фигур) |
| `shaders/fragment/round_rect_outline.fsh` | 0.7 КБ | Контур. есть аналог Strange Visuals (свой код, попиксельно не сверен) (`Draw.outline`) |
| `shaders/fragment/round_texture.fsh` | 0.7 КБ | Текстура со скруглением (головы, обложки). Своё: `Draw.face`/скруглённые спрайты — **частично** (скруглённой произвольной текстуры для обложки трека нет, §9.2) |
| `shaders/post/bh_bloom_blur_h.fsh` | 0.7 КБ | Свечение «чёрной дыры» KillEffect — зона функций |
| `shaders/post/bh_bloom_blur_v.fsh` | 0.6 КБ | Свечение «чёрной дыры» KillEffect — зона функций |
| `shaders/post/bh_bloom_bright.fsh` | 0.9 КБ | Свечение «чёрной дыры» KillEffect — зона функций |
| `shaders/post/bh_bloom_composite.fsh` | 1.4 КБ | Свечение «чёрной дыры» KillEffect — зона функций |
| `shaders/post/bh_bloom_downsample.fsh` | 0.7 КБ | Свечение «чёрной дыры» KillEffect — зона функций |
| `shaders/post/bh_bloom_upsample.fsh` | 1.4 КБ | Свечение «чёрной дыры» KillEffect — зона функций |
| `shaders/post/blit.fsh` | 0.1 КБ | Служебный — зона функций |
| `shaders/post/hand_outline.fsh` | 2.6 КБ | Контур руки — зона функций |
| `shaders/post/jfa_init.fsh` | 0.6 КБ | Кольца TargetESP (jump flood) — зона функций |
| `shaders/post/jfa_rings.fsh` | 2.3 КБ | Кольца TargetESP (jump flood) — зона функций |
| `shaders/post/jfa_step.fsh` | 1.2 КБ | Кольца TargetESP (jump flood) — зона функций |
| `shaders/post/jump_shockwave.fsh` | 3.3 КБ | Ударная волна прыжка — зона функций |
| `shaders/post/motion_blur.fsh` | 2.0 КБ | MotionBlur — зона функций (в Strange Visuals есть `ScreenMotionBlur`) |
| `shaders/post/skybox.fsh` | 30.6 КБ | Небо — зона функций |
| `shaders/post/world_color_grading.fsh` | 0.7 КБ | Цветокоррекция мира — зона функций (`WorldTint`) |
| `shaders/vertex/passthrough.vsh` | 0.2 КБ | Служебный |
| `sounds/bell.wav` | 149.8 КБ | Звук удара CustomSounds «Bell». Зона функции `hitsounds` (у Strange Visuals свой `bell.ogg` из SOUP — другой файл). Не перенесено |
| `sounds/bonk.wav` | 77.3 КБ | CustomSounds «Bonk». Зона `hitsounds`. Не перенесено |
| `sounds/bubble.wav` | 44.3 КБ | CustomSounds «Bubble». Зона `hitsounds`. Не перенесено |
| `sounds/hit1.wav` | 121.6 КБ | CustomSounds «Hit1». Зона `hitsounds`. Не перенесено |
| `sounds/hit2.wav` | 58.6 КБ | CustomSounds «Hit2». Зона `hitsounds`. Не перенесено |
| `sounds/hit3.wav` | 90.1 КБ | CustomSounds «Hit3». Зона `hitsounds`. Не перенесено |
| `sounds/moan1.wav` | 111.9 КБ | CustomSounds «Moan» (случайный из четырёх). Зона `hitsounds`. Не перенесено |
| `sounds/moan2.wav` | 93.8 КБ | CustomSounds «Moan» (случайный из четырёх). Зона `hitsounds`. Не перенесено |
| `sounds/moan3.wav` | 145.2 КБ | CustomSounds «Moan» (случайный из четырёх). Зона `hitsounds`. Не перенесено |
| `sounds/moan4.wav` | 111.9 КБ | CustomSounds «Moan» (случайный из четырёх). Зона `hitsounds`. Не перенесено |
| `sounds/pop.wav` | 74.8 КБ | CustomSounds «Pop». Зона `hitsounds`. Не перенесено |
| `sounds/uwu.wav` | 105.3 КБ | CustomSounds «UwU». Зона `hitsounds`. Не перенесено |
| `textures/arrow.png` | 18x24 | Ключ `arrow` в `TextureRegistry`, отрисовки нет. Не переносится |
| `textures/bloom.png` | 1000x1000 | Мировые billboard-свечения `RenderUtils` — зона функций. Тот же файл побайтно уже лежит в Strange Visuals как ассет эталона Strange (совпадение источника) |
| `textures/bubble_1.png` | 1024x1024 | HitBubble — зона функций |
| `textures/bubble_2.png` | 1024x1024 | HitBubble — зона функций |
| `textures/glow.png` | 180x180 | BodyGlow и частицы — зона функций |
| `textures/icon.png` | 23x28 | Ключ `icon` — значок фраз (`PhraseManager`). **Нет** (§10) |
| `textures/jump.png` | 1080x1080 | JumpCircles — зона функций |
| `textures/light.png` | 14x16 | Ключ `lightning`, отрисовки в GUI нет; в мире — косметика. Зона §10 |
| `textures/loading.png` | 256x256 | Спиннер загрузки косметики (`LoadingSpinner`, 256). **Нет** (§10) |
| `textures/loading_32.png` | 32x32 | Не загружается. Не переносится |
| `textures/loading_64.png` | 64x64 | Спиннер загрузки (`LoadingSpinner`). **Нет** (§10) |
| `textures/logo.png` | 16x16 | Значок пользователя Pulse над ником и в табе (`EntityRendererMixin`, `PlayerListHudMixin`). Вне объёма: метка пользователей чужого клиента (B-HUD-1 — роли) |
| `textures/logo_free.png` | 16x16 | То же для бесплатной версии. Вне объёма |
| `textures/pointer.png` | 240x240 | Указатель пинга игрока — зона функций |
| `textures/pulse.png` | 11x16 | Ключ `pulse_icon` без отрисовки. Не переносится |
| `textures/pulse_logo.png` | 225x87 | Только Discord RPC. Вне объёма (B-DISCORD) |
| `textures/shadow.png` | 1920x1081 | Затемнение за ClickGUI и экраном биндов. **Перенесено** побайтно: `render/.../textures/pulse/backdrop.png` |
| `textures/speaker.png` | 128x128 | Значок «говорит» над ником (голосовой чат) — вне объёма (нет голосового чата) |
| `textures/target.png` | 1766x1766 | TargetESP — зона функций |
| `textures/totem.png` | 9x9 | TotemBar: значок тотема над хотбаром (9×9, как сердца). **Нет** (§9.4, новый элемент — зона port-pulse-mio) |
| `textures/totem_empty.png` | 9x9 | То же, пустой слот. **Нет** |
| `textures/up_arrow.png` | 10x7 | Ключ без отрисовки. Не переносится |
| `textures/cape/var1.png` | 2048x1024 | Плащ косметики — §10. **Нет** |
| `textures/clickgui/arrow.png` | 13x21 | Стрелка окон настроек (`arrow_v`). **Перенесено**: `render/.../textures/pulse/arrow.png`, перекрашен в белый |
| `textures/clickgui/arrows_left.png` | 64x64 | Ключ в `TextureRegistry`, отрисовки нет (острова музыки рисуют значки шрифтом). Не переносится |
| `textures/clickgui/arrows_right.png` | 64x64 | То же. Не переносится |
| `textures/clickgui/bell.png` | 32x32 | Ключ без отрисовки. Не переносится |
| `textures/clickgui/calendar.png` | 24x24 | Значок метки «календарь» (`MarkerEntry`). **Нет**: страницы меток нет (B-PULSE-PAGES) |
| `textures/clickgui/configs.png` | 24x24 | Не загружается (`TextureRegistry` не регистрирует). Не переносится |
| `textures/clickgui/cooldowns.png` | 32x32 | Ключ без отрисовки (HUD рисует значок шрифтом). Не переносится |
| `textures/clickgui/death.png` | 24x24 | Значок метки «смерть». **Нет** (B-PULSE-PAGES) |
| `textures/clickgui/diamond.png` | 24x24 | Значок метки «алмаз». **Нет** (B-PULSE-PAGES) |
| `textures/clickgui/edit.png` | 24x24 | Ключ без отрисовки. Не переносится |
| `textures/clickgui/events.png` | 24x24 | Не загружается. Не переносится |
| `textures/clickgui/example_group.png` | 28x28 | Заглушка обложки трека острова музыки (`track_cover`). **Нет** (§9.2) |
| `textures/clickgui/fast.png` | 24x24 | Значок метки «скорость». **Нет** (B-PULSE-PAGES) |
| `textures/clickgui/friends.png` | 24x24 | Не загружается. Не переносится |
| `textures/clickgui/friends_overlay_bg.png` | 298x80 | Фон профиля друга по умолчанию (`FriendProfileOverlay`). **Нет** (§5.3) |
| `textures/clickgui/home.png` | 24x24 | Значок метки «дом». **Нет** (B-PULSE-PAGES) |
| `textures/clickgui/hotkeys.png` | 32x32 | Ключ без отрисовки. Не переносится |
| `textures/clickgui/hud.png` | 24x24 | Не загружается. Не переносится |
| `textures/clickgui/key.png` | 24x24 | Ключ без отрисовки. Не переносится |
| `textures/clickgui/keyboard.png` | 24x24 | Ключ без отрисовки (значок клавиатуры — шрифтом). Не переносится |
| `textures/clickgui/load.png` | 24x24 | Ключ без отрисовки. Не переносится |
| `textures/clickgui/locked.png` | 24x24 | Значок метки «замок». **Нет** (B-PULSE-PAGES) |
| `textures/clickgui/markers.png` | 24x24 | Не загружается. Не переносится |
| `textures/clickgui/modules.png` | 24x24 | Не загружается. Не переносится |
| `textures/clickgui/mountain.png` | 24x24 | Значок метки «гора». **Нет** (B-PULSE-PAGES) |
| `textures/clickgui/music.png` | 32x32 | Ключ без отрисовки. Не переносится |
| `textures/clickgui/pause.png` | 64x64 | Ключ без отрисовки. Не переносится |
| `textures/clickgui/play.png` | 24x24 | Ключ без отрисовки. Не переносится |
| `textures/clickgui/play_button.png` | 64x64 | Ключ без отрисовки. Не переносится |
| `textures/clickgui/plus.png` | 24x24 | Ключ без отрисовки. Не переносится |
| `textures/clickgui/potions.png` | 32x32 | Ключ без отрисовки. Не переносится |
| `textures/clickgui/pulse_ico.png` | 32x32 | Ключ без отрисовки. Не переносится |
| `textures/clickgui/pulse_water.png` | 230x50 | Знак Pulse над панелью (`HeaderElement`, 115×25 на 12 выше). Сознательно заменён знаком и именем клиента (отступление ADR-0081) |
| `textures/clickgui/repair.png` | 24x24 | Значок метки «ремонт». **Нет** (B-PULSE-PAGES) |
| `textures/clickgui/save.png` | 24x24 | Ключ без отрисовки (страница конфигов рисует значок шрифтом). Не переносится |
| `textures/clickgui/search.png` | 24x24 | Ключ без отрисовки. Не переносится |
| `textures/clickgui/share.png` | 24x24 | Ключ без отрисовки. Не переносится |
| `textures/clickgui/shield.png` | 24x24 | Значок метки «щит». **Нет** (B-PULSE-PAGES) |
| `textures/clickgui/trash.png` | 24x24 | Ключ без отрисовки. Не переносится |
| `textures/clickgui/utilities.png` | 18x20 | Не загружается. Не переносится |
| `textures/clickgui/visuals.png` | 16x16 | Не загружается. Не переносится |
| `textures/clickgui/warning.png` | 32x32 | Ключ без отрисовки. Не переносится |
| `textures/keybind/kb_arrow.png` | 13x21 | Стрелка всплывающих окон экрана биндов (`KbUtil`). **Нет** (§6) |
| `textures/keybind/kb_beam.png` | 32x32 | Ключ без отрисовки. Не переносится |
| `textures/keybind/kb_shine.png` | 64x64 | Не загружается. Не переносится |
| `textures/keybind/m1.png` | 73x117 | Части мыши на экране биндов (`MouseElement`: корпус m8, кнопки m1–m7). **Нет** (§6) |
| `textures/keybind/m2.png` | 73x117 | Части мыши на экране биндов (`MouseElement`: корпус m8, кнопки m1–m7). **Нет** (§6) |
| `textures/keybind/m3.png` | 22x48 | Части мыши на экране биндов (`MouseElement`: корпус m8, кнопки m1–m7). **Нет** (§6) |
| `textures/keybind/m4.png` | 39x88 | Части мыши на экране биндов (`MouseElement`: корпус m8, кнопки m1–m7). **Нет** (§6) |
| `textures/keybind/m5.png` | 31x82 | Части мыши на экране биндов (`MouseElement`: корпус m8, кнопки m1–m7). **Нет** (§6) |
| `textures/keybind/m6.png` | 39x88 | Части мыши на экране биндов (`MouseElement`: корпус m8, кнопки m1–m7). **Нет** (§6) |
| `textures/keybind/m7.png` | 31x82 | Части мыши на экране биндов (`MouseElement`: корпус m8, кнопки m1–m7). **Нет** (§6) |
| `textures/keybind/m8.png` | 115x179 | Части мыши на экране биндов (`MouseElement`: корпус m8, кнопки m1–m7). **Нет** (§6) |
| `textures/keybind/vec_rad.png` | 16x16 | Скругление-«ухо» шапки и подвала экрана биндов (`HeaderElement`, `FooterElement`). **Нет** (§6) |
| `textures/misc/white.png` | 1x1 | Служебная белая текстура |
| `textures/particle/circle.png` | 512x512 | Частицы Particles/WorldParticles/KillEffect/AeStar — зона функций |
| `textures/particle/dollar.png` | 512x512 | Частицы Particles/WorldParticles/KillEffect/AeStar — зона функций |
| `textures/particle/flare.png` | 512x512 | Частицы Particles/WorldParticles/KillEffect/AeStar — зона функций |
| `textures/particle/glow.png` | 180x180 | Частицы Particles/WorldParticles/KillEffect/AeStar — зона функций |
| `textures/particle/heart.png` | 512x512 | Частицы Particles/WorldParticles/KillEffect/AeStar — зона функций |
| `textures/particle/particle_flare_001.png` | 512x512 | Частицы Particles/WorldParticles/KillEffect/AeStar — зона функций |
| `textures/particle/snowflake.png` | 512x512 | Частицы Particles/WorldParticles/KillEffect/AeStar — зона функций |
| `textures/particle/sparkle.png` | 128x128 | Частицы Particles/WorldParticles/KillEffect/AeStar — зона функций |
| `textures/particle/star.png` | 512x512 | Частицы Particles/WorldParticles/KillEffect/AeStar — зона функций |
| `textures/particle/twirl.png` | 512x512 | Частицы Particles/WorldParticles/KillEffect/AeStar — зона функций |
| `textures/themes/blueberry.png` | 221x43 | Превью тем главного меню (`ThemeOverlay`). **Нет** (§8) |
| `textures/themes/calma.png` | 221x43 | Превью тем главного меню (`ThemeOverlay`). **Нет** (§8) |
| `textures/themes/cherry.png` | 221x43 | Превью тем главного меню (`ThemeOverlay`). **Нет** (§8) |
| `textures/themes/christmas.png` | 221x43 | Превью тем главного меню (`ThemeOverlay`). **Нет** (§8) |
| `textures/themes/fire.png` | 221x43 | Превью тем главного меню (`ThemeOverlay`). **Нет** (§8) |
| `textures/themes/summer.png` | 221x43 | Превью тем главного меню (`ThemeOverlay`). **Нет** (§8) |
| `textures/ui/inv/clear_button.png` | 10x10 | Кнопка очистки менеджера инвентаря. Вне объёма (автоматизация инвентаря) |
| `textures/ui/inv/h_clear_button.png` | 10x10 | Кнопка очистки менеджера инвентаря. Вне объёма (автоматизация инвентаря) |
| `textures/ui/inv/l_clear_button.png` | 10x10 | Кнопка очистки менеджера инвентаря. Вне объёма (автоматизация инвентаря) |
| `resources/shaders/core/bloom.fsh` | 0.9 КБ | Ванильный формат 1.21 (json + fsh) старого рендера Pulse для GUI. есть аналог Strange Visuals (свой код, попиксельно не сверен) (шейдер фигур) |
| `resources/shaders/core/bloom.json` | 1.5 КБ | Ванильный формат 1.21 (json + fsh) старого рендера Pulse для GUI. есть аналог Strange Visuals (свой код, попиксельно не сверен) (шейдер фигур) |
| `resources/shaders/core/blur.fsh` | 0.8 КБ | То же — есть аналог Strange Visuals (свой код, попиксельно не сверен) |
| `resources/shaders/core/blur.json` | 1.5 КБ | То же — есть аналог Strange Visuals (свой код, попиксельно не сверен) |
| `resources/shaders/core/color_picker.fsh` | 0.8 КБ | То же — есть аналог Strange Visuals (свой код, попиксельно не сверен) |
| `resources/shaders/core/color_picker.json` | 0.9 КБ | То же — есть аналог Strange Visuals (свой код, попиксельно не сверен) |
| `resources/shaders/core/default_vertex.vsh` | 0.2 КБ | Служебный |
| `resources/shaders/core/hue_bar.fsh` | 0.7 КБ | есть аналог Strange Visuals (свой код, попиксельно не сверен) |
| `resources/shaders/core/hue_bar.json` | 0.8 КБ | есть аналог Strange Visuals (свой код, попиксельно не сверен) |
| `resources/shaders/core/round.fsh` | 1.7 КБ | Скругления старого рендера. есть аналог Strange Visuals (свой код, попиксельно не сверен) |
| `resources/shaders/core/round.json` | 1.4 КБ | Скругления старого рендера. есть аналог Strange Visuals (свой код, попиксельно не сверен) |
| `resources/shaders/core/round.vsh` | 0.3 КБ | Скругления старого рендера. есть аналог Strange Visuals (свой код, попиксельно не сверен) |
| `resources/shaders/core/round_rect.fsh` | 0.5 КБ | Скругления старого рендера. есть аналог Strange Visuals (свой код, попиксельно не сверен) |
| `resources/shaders/core/round_rect.json` | 0.9 КБ | Скругления старого рендера. есть аналог Strange Visuals (свой код, попиксельно не сверен) |
| `resources/shaders/core/round_rect_outline.fsh` | 0.7 КБ | Скругления старого рендера. есть аналог Strange Visuals (свой код, попиксельно не сверен) |
| `resources/shaders/core/round_rect_outline.json` | 1.0 КБ | Скругления старого рендера. есть аналог Strange Visuals (свой код, попиксельно не сверен) |
| `resources/shaders/core/round_texture.fsh` | 0.8 КБ | Скругления старого рендера. есть аналог Strange Visuals (свой код, попиксельно не сверен) |
| `resources/shaders/core/round_texture.json` | 1.2 КБ | Скругления старого рендера. есть аналог Strange Visuals (свой код, попиксельно не сверен) |
| `resources/shaders/core/round_texture.vsh` | 0.3 КБ | Скругления старого рендера. есть аналог Strange Visuals (свой код, попиксельно не сверен) |
| `resources/shaders/include/common.glsl` | 0.7 КБ | Общие функции шейдеров (SDF). Своё в шейдере фигур |

### 15.1 Набор Pulse Halloween (`PulseVisuals_Halloween/`)

Каждая папка — один предмет: `model.json` (имя, id, тип, категория, автор, текстура PNG в
base64, geometry Bedrock 1.12, анимация 1.8, смещения `x/y/z`, `scale`, `height`, превью) и
`preview.png` (кадры превью столбцом). Статус всех: **нет** — у Strange Visuals нет движка моделей Bedrock
(§10).

| Категория | Предметы |
|---|---|
| Крылья (5) | Глаз, Летучая мышь, Пасть, Паучья икра, Розовый кошмар |
| Питомцы (10) | Ведьма, Ворон, Жнец, Клоун, Паучок, Привидение, Призрак гробовщика, Пугало, Смерть, Франкенштейн |
| Рюкзаки (3) | Гроб, Паучьи лапы, Тыква с конфетами |
| Шапки (3) | Гробовщик, Паук, Тыквенный колдун |
| Граффити (1) | Призрак — только `preview.png` (256×256) |

## 16. Сводка для координатора

| Работа | Зона | Объём | Блокер |
|---|---|---|---|
| Курсор-рука, поля ввода, разделители групп | `render/menu` | малый | — (делает этот агент) |
| Цвет значков шапок карточек HUD, ширина перезарядок, запись ADR-0082 | стиль 6 HUD | малый | переименование |
| Вид Pulse для TargetHud, Inventory, BossBar, Scoreboard, Armor | стиль 6 HUD | средний | переименование |
| Острова уведомлений и переключений функций | стиль 6 HUD | средний | переименование; решение «уведомления внутри водяного знака или отдельно» |
| Остров музыки | стиль 6 HUD + `api` | большой | общий источник медиа (B-STYLES) |
| Окно настроек элемента в редакторе HUD (`ComponentSettingsPanel`) | `core` + стиль | средний | контракт стиля для редактора |
| Вид страниц друзей и конфигов Pulse | `render/menu` | средний | общий для всех раскладок контракт страниц (как B-RAIN-PAGES) |
| Экран клавиатуры биндов | `render/menu` + ассеты `keybind/*` | большой | — |
| Масштаб «2 пикселя на единицу» (R1) | `render/menu`, HUD | малый | решение владельца |
| Главное меню, пауза, выход, темы с GIF | новый `menu-style` | большой | решение о составе модулей |
| Движок моделей Bedrock: косметика Pulse и Halloween | `features-visuals`/`render` | большой | — |
| Эмоции BOBJ, граффити | функции | большой | зона port-pulse-mio |
| Звуки ударов Pulse (`sounds/*.wav`) | `hitsounds` | малый | зона pulse-features |
