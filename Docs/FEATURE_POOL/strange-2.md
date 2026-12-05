# Сверка функций эталона Strange 2.0 с Strange Visuals

Проверен снимок `0f4becbc` из `origin/codex/references`.
Исходники лежат в `_strange_ref/2.0/StrangeVisuals-1.21.11/source/`.
Границы этой сверки — точки входа, 14 записей `clickgui/ModuleRegistry.java`
и элементы `hud/HudManager.java`. Снимок содержит лицензию MIT.
Код, шейдеры и ассеты в Strange Visuals в рамках сверки не добавлялись (с 2026-11-28 шейдеры неба, рук и меню добавлены по решению владельца, ADR-0216).

## Интерфейс

`StrangeVisuals.onTick` обрабатывает клавишу меню и открывает
`ClassicGuiScreen` или `ClickGuiScreen`. Начальное значение `GUI Style`
в `ModuleRegistry` — Classic, второй вариант — Beta. У Classic и Beta
свои экраны. Закрытие и параметры оформления следует сверять на
каждом пути отдельно.

По уточнению владельца Classic GUI уже есть в Strange Visuals. Новый срез GUI —
Beta. У `ClickGuiScreen` окно 496×271 в единицах GUI. Категории находятся
на правой рейке, слева — список функций и поиск под ним, по центру —
настройки выбранной функции. Список функций и панель настроек имеют
свою прокрутку. Меню Strange Visuals получает функции из `FeatureCatalog`, открывается через
`GuiTheme` и использует `MenuMemory`, `FeatureTransfer` и
`ConfigProfiles`. Для его выпуска нужен паритет настроек и представлений
с текущими стилями, включая `GuiOverlayRenderer`, поиск, друзей, профили,
темы и редактор HUD ([ADR-0026](../ADR/0026-style-parity.md)).

Стиль поставляется как `gui-style3` с идентификатором `style3`.
Параметры функций берутся из общего каталога. Вид и способы закрытия
зафиксированы в [ADR-0069](../ADR/0069-strange-beta-gui.md).

## Пул функций

**Статус на 2026-11-24** — сверка по коду `main` `7b089577`
([сводка полноты](../audit/2026-11-24-completeness.md)): из 15 объектов
`ModuleInfo` перенесено полностью 3, частично 8, нет 4.

### Перенесено

| Эталон Strange 2.0 | Код Strange Visuals | Примечание |
| --- | --- | --- |
| ~~Name Tags~~ | `NameTagsFeature` (`size`, `showhands`) | штатная видимость, проверка глубины |
| ~~Filters~~ | `ScreenFiltersFeature`, все десять настроек | насыщенность Strange Visuals 0–2,2 и 1,0, эталона Strange 0–2,5 и 1,2 — сознательно не менялась ради старых конфигов |
| ~~Config~~ | профили конфига ядра (`ConfigProfiles`) | — |
| Hit Effect | `hitparticles`, варианты Impact, Shock, Bubble и существующий Slash | [ADR-0095](../ADR/0095-strike-marks.md) |
| Kill Effect | `killeffect`, варианты Shatter, Soul, Portal и Tornado | [ADR-0097](../ADR/0097-death-styles-and-world-lens.md) |
| Target ESP | `targetrender`, вариант `RIG` с Orbit, Cubes и Sweep | [ADR-0096](../ADR/0096-target-rig.md) |
| Ambience | образ и свечение — группа `screenfilters.ambience`; время — пресеты `time.preset` `STYLE8_*`; туман — `fog.variant = STYLE8` | шейдеры совпали со Strange во всех пикселях, [ADR-0192](../ADR/0192-style8-ambience.md) |
| Better Animations | `smoothinterface`: чат, таб, камера, слоты и предмет на курсоре; раскрытие и закрытие контейнера пружиной и вспышка нажатого слота (`smoothinventory`) | [ADR-0193](../ADR/0193-container-open-close-and-slot-light.md) |
| Cosmetics | `lightwear`: Crown (Halo, Orbit, Spires), Back (Kagune, Seraph, Tendrils), Aura (Shards, Embers, Runes), цвет, размер, скорость — девять предметов панели ESC | геометрия совпала со Strange во всех 522 800 проверенных вершинах, [ADR-0191](../ADR/0191-worn-light-cosmetics.md) |

### Перенесено (2026-11-28, `agent/strange2-3`)

| Эталон Strange 2.0 | Код Strange Visuals | Примечание |
| --- | --- | --- |
| Better Hands | `hands` с вариантом `STYLE8` (`Style8HandFx`): контуры None, Line, Glow, Aura, Energy; следы None, Soft, Long, Smoke; цвет, силы контура 0,2–2,5 и следа 0,2–3 | Шейдеры эталона побайтно по решению владельца ([ADR-0216](../ADR/0216-style8-sky-and-hands-held-back.md), [ADR-0218](../ADR/0218-style8-better-hands.md)); 120 случаев — все пиксели совпали; ревизия качества — [ADR-0219](../ADR/0219-style8-shader-review.md); отбраковка пикселей вдали от руки перед проходом контура, без изменения вывода — [ADR-0390](../ADR/0390-style8-hand-outline-culling-built.md) |
| Shaders (11 небес) | `skycolor`, `skyshadervariant = STYLE8`: Veil, Facet, Inkwell, Halo, Drift, Cirrus, Rift, Lattice, Tide, Nebula, Corona; скорость, прозрачность, звёзды, размер узора, цвет | Текст эталона, вход по оси камеры и ранний возврат ниже горизонта (замер); 88 случаев, все байты совпали ([ADR-0219](../ADR/0219-style8-shader-review.md)) |
| Custom Screens: главное меню | `menu-screens`, пакет `style8`: фон `menu_background.fsh` (Cosmos), знак, название, слоган, ряды, карточка игрока | [ADR-0220](../ADR/0220-style8-start-screens.md) |
| Custom Screens: пауза | ванильная пауза без кнопок «Отзыв» и «Нашли ошибку» (`PauseScreenMixin`) | [ADR-0220](../ADR/0220-style8-start-screens.md) |

### Перенесено (2026-12-02, `agent/strange2-rest`)

| Эталон Strange 2.0 | Код Strange Visuals | Примечание |
| --- | --- | --- |
| Custom Screens: экраны загрузки и подключения | `menu-screens/style8` `Style8Status`, миксины `ConnectScreenStatusMixin`, `ProgressScreenStatusMixin`, `LevelLoadingScreenStatusMixin`; кнопка «Отмена» остаётся игры | [ADR-0289](../ADR/0289-style8-backdrop-and-status-screens.md) |
| Custom Screens: настройки, пауза над миром | фон `Style8Backdrop` за всеми меню вне мира, стекло с акцентом над миром у паузы и настроек | [ADR-0289](../ADR/0289-style8-backdrop-and-status-screens.md) |
| Custom Screens: список серверов | `Style8ServerListScreen` и `Style8ServerGrid`: сетка карточек 3–4 в ряд, страницы, пинг/игроки/значок/описание из `ServerData` ванильным `ServerStatusPinger`, локальные игры ванильного поиска, правка/удаление/прямое подключение ванильными окнами | [ADR-0292](../ADR/0292-style8-server-list.md) |
| Режимы фона меню | общая настройка `theme.startscreenbackground`: 15 шейдеров, картинка игрока (`config/kuruma/menu_backgrounds`), панорама игры | [ADR-0289](../ADR/0289-style8-backdrop-and-status-screens.md) |
| Shaders: дождь Fast / Quality | вариант `downpourlook` функции `time` (+ `downpourstrength`, `downpourcolor`): капли `Style8Downpour` и мокрая земля `Style8WetPass` на шейдере эталона побайтно | [ADR-0290](../ADR/0290-style8-rain.md) |

### Перенесено частично

| Эталон Strange 2.0 | Есть в Strange Visuals | Чего нет |
| --- | --- | --- |
| ClickGUI | Classic и Beta (`gui-style3`, [ADR-0069](../ADR/0069-strange-beta-gui.md)), закрытие Shatter/Zoom Out (`theme.betamenuclose`); Corner Rounding 0–10 (5) и переключатели Colour Watermark/Hotbar/Potions/Keybinds — группа `theme.style8surfaces`, читают HUD `style8`, `style8_classic` и меню Beta ([ADR-0217](../ADR/0217-style8-surfaces.md)) | Accent Colour = общий акцент клиента (`ClientTheme`), отдельной настройки нет. Радиус на уровне ≠ 5 — пропорция к радиусу каждой поверхности, не пиксели трёх конвейеров Strange |
| Fake Player | `FakePlayerFeature` | режим урона Killable/Invincible, здоровье 10–200, повторное появление, подпись — не переносятся по решению владельца |
| Custom Screens | хотбар и эффекты — элементы HUD `hotbar` и `potions`; главное меню, пауза, загрузка, подключение, фон, список серверов (сетка карточек, [ADR-0292](../ADR/0292-style8-server-list.md)) — выше | шесть наборов панорам эталона (≈ 42 МБ) — не переносятся; в игре не подтверждён только экран прогресса `ProgressScreen`; загрузка уровня и панорама игры — кадры qa-4 ([ADR-0289](../ADR/0289-style8-backdrop-and-status-screens.md), [ADR-0340](../ADR/0340-qa4-game-pass.md)) |

### Нет в Strange Visuals

| Strange 2.0 | Что нужно | База для переноса |
| --- | --- | --- |
| Media Player | обложка, панель медиаплеера, 3D-текст песен (`LyricsHud`) | после решения по источникам медиаданных; в [Strange Legacy](strange-legacy.md) музыкальная панель ждёт решения о SMTC **2026-12-05:** общий источник медиа (Windows SMTC через помощник) и общая карточка HUD «Музыка» во всех раскладках сделаны ([ADR-0461](../ADR/0461-media-smtc-helper-and-music-card.md)); собственный вид этого плеера эталона не перенесён (остаток, строится поверх `MediaPlayback`). |
| Shaders | 11 небес и дождь Fast/Quality — выше | подкраска брызг дождя (`RainSplashParticle`) |

Главное меню (`MainMenuScreen`) перенесено ([ADR-0220](../ADR/0220-style8-start-screens.md)). Менеджер аккаунтов и макросы (`macro/*`)
вне объёма.

`Custom Screens` создаётся в `ModuleRegistry`, но отсутствует в `MODULES`.
Его переключатели охватывают главное меню, загрузку, список серверов,
настройки, паузу, хотбар и эффекты состояния. Проверять каждый из этих
экранов по его точке входа. Аккаунты и автоматизация вне объёма переноса
визуального стиля.

### Предметы в инвентаре

`anim/Animations.java` и `mixin/HandledScreenMixin.java` в Strange 2.0 задают три масштаба.
Предмет под курсором увеличивается пружиной на 7%. Нажатый слот получает импульс до 34%
за 80 мс, который затухает за полсекунды. Предмет, взятый на курсор, увеличивается примерно
на 22%, слегка пульсирует и реагирует на тот же импульс.

Переключатель `smoothinterface.smoothinventory` выключен по умолчанию. В Minecraft 1.21.11
`AbstractContainerScreen.renderSlots` получает уже выбранный слот, а `renderSlot` и
`renderCarriedItem` меняют только матрицу отрисовки. Нажатие наблюдается через
`onMouseClickAction`. Ввод и координаты слотов остаются у Minecraft. Проверка в игре ожидается.

При запуске сохранённый `smoothinterface` регистрирует анимации до загрузки настроек Minecraft.
Переход камеры берёт начальное положение из первого доступного режима обзора.

### Shatter в Kill Effect

`ClientPlayerInteractionManagerMixin` и `player/KillEffects.java` в Strange 2.0 дают путь
от атаки до смерти цели. Strange Visuals следит за восемью недавно атакованными целями в течение
восьми секунд и хранит до четырёх активных эффектов в текущем мире. Эффект срабатывает
для цели в пределах штатной дальности отрисовки с прямой видимостью. Отсоединение,
смена мира и выключение варианта очищают состояние.

Модель замирает, затем раскачивается и исчезает между 16 и 32% длительности. На 28%
начинают разлетаться 46 вращающихся осколков с хвостами, рядом появляются 26 искр
и расширяющиеся кольца. Звуки стекла и аметиста играют при запуске, через 0,14 с
следует тихий звук взрыва. Все звуки локальные и используют ресурсы Minecraft.

Группа `shatter` задаёт цвет `shattercolor` (по умолчанию `#AFC6FF`, с прозрачностью геометрии
в Strange Visuals), размер `shattersize` (1,0×, 0,5–3,0× с шагом 0,05) и время `shatterduration`
(4,5 с, 1,5–8,0 с с шагом 0,1). В конфиге вариант хранится как `"variant": "SHATTER"`.

В Minecraft 1.21.11 модель отправляется в штатную очередь в конце `LevelRenderer.submitEntities`
через `DEATH_EFFECT_MODEL`. Кольца, хвосты и осколки используют полупрозрачный и аддитивный
проходы `WorldRender` с проверкой глубины. Геометрия вычисляется один раз для двух проходов.
Три теста прошли в `:modules:features-visuals:test`. Проверка в игре и попиксельная сверка ожидаются.

## HUD

В объёме переноса два стиля — новый HUD Strange 2.0 и Classic HUD.
`InGameHudMixin` в снимке 2.0 вызывает `HudManager.render` независимо
от выбора ClickGUI. В `HudManager.ELEMENTS` восемь объектов — водяной
знак, бинды, медиаплеер, четыре слота зелий и блок зелий.
Водяной знак, бинды и зелья следует
сопоставить с текущими представлениями `watermark`, `hotkeys` и `potions`.
Для медиаплеера действует вопрос из таблицы. Хотбар имеет отдельный путь
и сверяется с `hotbar`. `PotionLayoutMode` переключает общий блок и до
четырёх самостоятельно размещаемых капсул. `HudManager` также вызывает
уведомления через `NotificationManager` и текст через `LyricsHud`.

По уточнению владельца общий HUD из снимка 2.0 служит эталоном поведения
для обоих вариантов. В новом HUD ориентиром служит `HudSurface` со
стеклянным фоном, тёмной подложкой и светящимся контуром. `HotbarHud`
показывает девять слотов и отдельный слот второй руки. Classic HUD
использует компактные сплошные панели от палитры клиента, сдержанный
акцент и тонкие разделители в духе существующего Classic GUI.
Данные, выбор расположения и состояние элементов общие. Для обоих
стилей нужны виды для всех представлений Strange Visuals по ADR-0026.

Позиции общего блока и четырёх отдельных слотов уже сохраняются
независимо. Все слоты используют рендерер эффектов выбранного стиля
и редактируются в чате. [ADR-0071](../ADR/0071-separate-potion-slots.md)

`PotionsView` отдаёт оставшееся время и долю от последней наблюдаемой
полной длительности. Обе новые раскладки используют долю в капсулах.
Решения по регистрации раскладок описаны в [ADR-0075](../ADR/0075-strange-hud-layouts.md).

Перед реализацией отдельной строки нужно прочитать вызываемый рендер
или обработчик и зафиксировать параметры, условия появления и проверку
в игре. Сверка по реестру фиксирует место будущих изменений и пока
не доказывает визуальный паритет.
