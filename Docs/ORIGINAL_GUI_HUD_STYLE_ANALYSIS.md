# Документация: оригинальная система GUI/HUD/стилей (Holo_Visuals)

Дата: 1 февраля 2026 г.

> Этот документ основан на чтении исходников оригинального проекта Holo_Visuals. Цель — зафиксировать поведение, архитектуру, интеграции и ресурсы для точного воспроизведения в RECODE.

---

## 1. Краткое резюме (TL;DR)

- В оригинале есть **3 GUI-стиля**: `default`, `minimal`, `minced`.
- В оригинале есть **2 HUD-стиля**: `default`, `minimal`.
- Единая точка входа для GUI — **StyledMenuScreen**, который делегирует всё текущему `GuiStyle`.
- HUD-рендер интегрируется через **HudStyleHelper**, который сначала пытается отрендерить элемент стилем, и только при неудаче применяет fallback.
- Draggable элементы сохраняют позиции через `ConfigManager.scheduleSave()`.
- Minced GUI использует vanilla-текстуры: `minecraft:textures/edit.png` и `minecraft:textures/trash.png`.
- HUD/драггл-рендеры используют vanilla-текстуры `textures/hotbar/*`, `textures/trinket/*` и `textures/particles/bloom/bloom.png`.

### 1.1. Чек‑лист покрытия (факт‑аудит)

- [x] StyleRepository / StyleManager / StyleSwitcher (регистрация, переключение, lazy‑init, listeners)
- [x] StyledMenuScreen (delegation, lifecycle, input delegation, pause)
- [x] GuiStyle / AbstractGuiStyle (контракты, контекст, позиционирование, render‑flow)
- [x] Default / Minimal / Minced GUI (рендер‑порядок, анимации, input priority)
- [x] HudStyle / AbstractHudStyle / HudStyleHelper (fallback, renderer lookup)
- [x] Default / Minimal HUD styles (фактическая регистрация рендереров)
- [x] Draggables (AbstractDraggable + ключевые элементы)
- [x] Render‑утилиты (DrawEngine, Render2DUtil, Blur, ScissorManager)
- [x] WindowManager (z‑order, popups, hover descriptions)
- [x] InGameHudMixin (интеграция с vanilla HUD, порядок слоя)
- [x] ConfigManager (автосейв, сохранение позиций, применение настроек)
- [x] Edge‑cases (blur setup, batched‑quad flush, fallback/partials)

---

## 2. Архитектура и основные компоненты

### 2.1. Центральные менеджеры

#### StyleRepository
- **Назначение**: регистрация доступных GUI/HUD стилей.
- Регистрируются конкретные реализации GUI/HUD стилей.
- Реестр используется `StyleManager`.
- Фактическая регистрация:
  - GUI: `DefaultGuiStyle`, `MinimalGuiStyle`, `MincedGuiStyle`.
  - HUD: `DefaultHudStyle`, `MinimalHudStyle`.
- Инициализация одноразовая (флаг `initialized`), но метод безопасен при повторных вызовах.
- Позволяет внешним аддонам регистрировать кастомные стили через `registerCustomGuiStyle/registerCustomHudStyle`.

#### StyleManager
- **Назначение**: хранение зарегистрированных стилей, текущего выбранного GUI/HUD стиля и слушателей.
- Функции:
  - Получение текущего стиля (GUI/HUD).
  - Регистрация стилей.
  - Переключение активного стиля.
  - Список доступных ID стилей.
- Внутренние детали:
  - Thread‑safe singleton (holder pattern).
  - Хранение в `ConcurrentHashMap`.
  - Текущие стили — `volatile` (visibility для потоков).
  - Слушатели — `CopyOnWriteArrayList` (безопасная итерация).
  - Значения по умолчанию: `default` для GUI и HUD.
- Поведение регистрации:
  - GUI: при регистрации первого стиля или стиля с ID по умолчанию вызывается **silent‑установка** (`setCurrentGuiStyleSilent`), без `onOpen()`.
  - HUD: при регистрации первого/дефолтного стиля вызывается `setCurrentHudStyle` **сразу** (без дополнительных lifecycle‑хуков).
- Переключение GUI (`setCurrentGuiStyle`):
  - вызывает `onClose()` у предыдущего стиля;
  - вызывает `onOpen()` у нового стиля;
  - уведомляет слушателей.

#### StyleSwitcher (модуль)
- **Назначение**: пользовательский выбор стиля через `SelectSetting`.
- Список стилей динамический, обновляется после регистрации стилей.
- Проверяет валидность выбора и применяет его через `StyleManager`.
- Lazy‑инициализация: если стили ещё не зарегистрированы — список содержит только `default`.
- Сохраняет **ID стиля**, а не локализованное имя (критично для стабильности конфигов).
- `ensureStylesRefreshed()` вызывается при открытии меню, чтобы списки были актуальны.
- Нюанс: `StyleSwitcher` проверяет `manager.getGuiStyle(styleId) != null`, но `getGuiStyle()` возвращает `Optional` — это всегда не‑null. Валидация фактически переносится на `setCurrentGuiStyle()` (логирует ошибку и возвращает `false` если стиль не найден).

### 2.2. Рендер‑инфраструктура (ядро 2D)

Ниже — фундамент, на котором построены GUI/HUD:

#### DrawEngine / DrawEngineImpl
- Низкоуровневая отрисовка quad‑примитивов через `BufferBuilder`.
- Используется большинством shapes и утилит для 2D‑отрисовки.
- `DrawEngineImpl.quad(...)` имеет две перегрузки:
  - запись вершин в заранее созданный `BufferBuilder`;
  - одиночный отрисовочный вызов с собственным `BufferBuilder` и `BufferRenderer.drawWithGlobalProgram()`.

#### Shape‑система (Rectangle / Blur / Arc / Image)
- Все формы строятся на `AbstractShape` (Template Method).
- Общая схема:
  1) `setupRenderState()` — включение blend/depth/cull.
  2) вычисление контекста (позиция/масштаб/окно).
  3) подготовка quad‑геометрии.
  4) установка шейдера и uniform.
  5) `BufferRenderer.drawWithGlobalProgram(...)`.

#### Blur (важно)
- Эффект размытия захватывает **текущий кадр** в framebuffer.
- Захват выполняется через `blurShape().setup()`.
- В оригинале `setup()` вызывается только в HUD‑контуре (InGameHudMixin).
  Это означает, что **весь GUI‑blur зависит от актуальности HUD‑кадра**.
- `Blur.setup()`:
  - создаёт/resize‑ит внутренний `SimpleFramebuffer` при необходимости;
  - копирует текущий `MinecraftClient.getFramebuffer()` в input‑buffer;
  - обновляет `InputResolution` для шейдера.
- `Blur.render(...)` использует шейдер `minecraft:core/blur` и вычисляет:
  - координаты и размеры с учётом текущей матрицы и scale‑factor окна;
  - `radius/softness/thickness/quality` и цветовые uniform‑ы.

#### Render2DUtil (batched quads)
- Имеет внутренний буфер quad‑объектов.
- Фактический flush выполняется в `Render2DUtil.onRender(...)`, вызываемом
  при HUD‑рендере в `InGameHudMixin`.
- Любые накопленные quad‑ы будут отрисованы в этот момент, поверх HUD‑слоя.
- `drawQuad(...)` **не рендерит сразу** — добавляет в список `QUAD`.
- Flush происходит только в `onRender(...)` (после `DrawEvent`).
- `Render2DUtil.onRender(...)` вызывается **всегда** после `InGameHud.render()`,
  независимо от `hudHidden`, поэтому batched‑квады могут появляться даже при скрытом HUD.

#### ScissorManager (клиппинг)
- Поддерживает **стек scissor‑областей**.
- Новая область пересекается с предыдущей (nested‑клиппинг).
- Координаты трансформируются через матрицу и масштаб окна.
- Используется в скроллируемых областях GUI/HUD (категории, списки, профили).
- Реализация:
  - входные координаты трансформируются через `matrix4f.transformPosition(...)`;
  - размеры учитывают `matrix4f.getScale(...)`;
  - пересечение с предыдущим scissor вычисляется по min/max;
  - итог переводится в координаты окна с учётом `scaleFactor` и инвертированного Y.

#### WindowManager (GUI‑оверлеи)
- Управляет всплывающими окнами (настройки, группы, цветовые окна).
- Рендерится **поверх** основного GUI‑контента.
- При вводе (mouse/keys) имеет **приоритет** над остальными компонентами.
- При клике по окну оно поднимается в верхний z‑order (перемещается в конец списка).
- Клик вне окон запускает close‑анимацию всех окон.
- Поддержка hover‑описаний:
  - для `GroupWindow` вычисляются описания настроек;
  - для `ColorWindow` используются описания по типу компонента.

---

## 3. GUI-часть (Screen + Styles)

### 3.1. StyledMenuScreen
- **Единственная точка входа** для отображения GUI.
- Делегирует **весь** рендер и ввод текущему `GuiStyle`.
- **Не рисует стандартный фон Minecraft**, фон полностью на стороне стиля.
- Использование:
  - `open()` — открыть меню с текущим стилем.
  - `open(styleId)` — открыть меню с конкретным стилем.

Фактические детали lifecycle:
- `open()` вызывает `GuiStyle.onOpen()` и затем `MinecraftClient.setScreen(this)`.
- `open(styleId)` сначала вызывает `StyleManager.setCurrentGuiStyle(styleId)` (внутри — `onClose()` старого и `onOpen()` нового), затем снова `open()`.
  - **Нюанс:** при `open(styleId)` `onOpen()` может быть вызван дважды (через `StyleManager` и затем `open()`), что влияет на анимации/сброс состояния.
- `close()` вызывает `GuiStyle.onClose()` и затем `super.close()`.
- `shouldPause()` всегда `false`.

> Важно: `StyledMenuScreen` не вызывает `super.render()`, поэтому UI‑фон
> Minecraft и blur‑подложка полностью зависят от конкретного стиля.

### 3.2. Интерфейс GuiStyle
- Определяет контракт для GUI-стилей:
  - `render`/`tick`
  - ввод: `mouseClicked`, `mouseReleased`, `mouseDragged`, `mouseScrolled`, `keyPressed`, `keyReleased`, `charTyped`
  - жизненный цикл: `onOpen`, `onClose`
  - позиционирование/контекст

### 3.3. AbstractGuiStyle
- Базовая логика:
  - позиционирование окна
  - хранение выбранной категории/модуля
  - доступ к `ModuleProvider`
  - интеграция с legacy-MenuScreen
  - `render(...)` всегда вызывает `updatePosition()` и только затем `onRender(...)`.
  - `updatePosition()`:
    - использует `customX/customY` (если заданы);
    - иначе центрирует окно относительно `Window.getScaledWidth/ScaledHeight`.
  - `GuiContextProvider` собирает контекст с флагами `dragging` и `searchActive`.
  - `setDragging(...)` и `setSearchActive(...)` управляют внутренними флагами для компонентов.

### 3.5. Ввод и приоритеты (GUI)

Общий приоритет ввода в Default/Legacy стилях:
1) **WindowManager** — если клик/скролл/клавиши попали в окно, оно поглощает ввод.
2) **Компоненты** (Search/Home/User/категории/модули).
3) **Глобальные списки** (`SelectComponent`, `MultiSelectComponent`).

Особенность: `WindowManager` поднимает окно на верх (z‑order) при клике.

Фактические приоритеты ввода для Minced GUI:
1) **Bind‑settings** (модули ожидают нажатия для привязки) — `handleBindSettingMouseClick`.
2) **Dropdown‑списки** (открытые выпадающие настройки).
3) **Footer** (профиль + категории). Клик в области footer поглощается даже если не попал на элемент.
4) **Header** (drag‑зона).
5) **Content**:
  - если не PROFILE — клики по модулям;
  - если PROFILE — делегирование в `MincedProfileContent`.

Клавиатура в Minced:
- сначала `MincedProfileContent` (если вкладка PROFILE),
- затем обработчики текстовых настроек,
- затем bind‑настройки и общая обработка модулей.

### 3.4. Порядок рендера и слои (GUI)

> Ниже — **фактический** порядок слоёв, как он реализован в конкретных стилях. Это важно для точного воспроизведения визуальных перекрытий, blur‑эффектов и кликабельных зон.

#### 3.4.1. Default GUI — порядок слоёв

Рендер происходит внутри scale‑области (анимация открытия) и **строго в следующем порядке**:
1) **BackgroundComponent** — фон окна, основная подложка.
2) **UserComponent** — блок пользователя (аватар/имя).
3) **SearchComponent** — поле поиска.
4) **CategoryContainerComponent** — список категорий.
5) **HomeComponent** — кнопка/домик (или верхний элемент навигации).
6) **ModuleDescriptionComponent** — описание модуля.
7) **WindowManager** — отдельный слой окон/попапов (поверх всего GUI).

Особенности:
- Сначала синхронизируется состояние с legacy `MenuScreen` (позиция, категория).
- Рендер проходит через `MathUtil.scale(...)` (анимация открытия).
- Линии выравнивания при перетаскивании рисуются **после** контента (поверх).

#### 3.4.2. Minimal GUI — порядок слоёв

1) **Основной фон** (прямоугольник окна).
2) **Заголовок** (`HOLO` + стиль).
3) **Панель категорий** (левый блок).
4) **Панель модулей** (середина).
5) **Панель настроек** (если модуль выбран).

Особенности:
- Рендер выполняется внутри `MathUtil.scale(...)`.
- Нет внешних текстур, только цветовые заливки.
- Строгая визуальная иерархия: фон → заголовок → панели → текст.

#### 3.4.3. Minced GUI — порядок слоёв (критично)

Minced содержит **явно задокументированный порядок** рендера:
1) **Header + Footer** — рисуются первыми и содержат blur (важны overlap‑слои).
2) **Content** — рисуется поверх overlap‑зон header/footer.
3) **Контент header/footer** — текст, иконки, профиль.
4) **Outline** — контур поверх всего.
5) **Content‑area (scissor)** — рендер модулей/профиля внутри clip‑области.
6) **Dropdowns** — поверх контента.
7) **Alignment lines** при drag — поверх всего.

Дополнительно:
- Применяется scale‑анимация (`openAnimation`) и fade‑анимация для альфы.
- Скролл реализован через `ScrollHandler` + scissor‑область.
- Контент переключается между модулями и профилем.

---

## 4. GUI-стили (оригинал)

### 4.1. Default GUI
- Legacy стиль, основан на старой структуре компонентов.
- Основной набор компонентов и рендер-логики.
- Жёсткая привязка к `MenuScreen` (двусторонняя синхронизация).
- Анимация открытия: `LinearAnimation` 200ms, масштабирование через `MathUtil.scale`.
- Drag‑поведение:
  - drag‑зона: верхняя часть окна (header 25px);
  - drag‑offset сохраняется для плавного перемещения;
  - ограничение по границам окна;
  - «магнит» к центру экрана при радиусе 3px;
  - линии выравнивания рисуются **после** рендера компонентов.
- Input:
  - `WindowManager` приоритетен;
  - далее компоненты;
  - затем глобальные `SelectComponent`/`MultiSelectComponent`.

### 4.2. Minimal GUI
- Кодовый минимализм, **без дополнительных текстур**.
- Фокус на простой, “чистой” композиции.
- Рендер полностью кодовый: заливки, текст, простая геометрия.
- Анимация открытия: `DecelerateAnimation` 300ms (scale).
- Жёсткие константы панелей: категории/модули/настройки.
- Скроллинг **не реализован** (TODO в коде) — модули отсекаются по высоте панели.

### 4.3. Minced GUI
- Более сложная сетка, константы и внешний вид.
- Использует `MincedConstants` и `MincedProfileContent`.
- **Ресурсы**:
  - `minecraft:textures/edit.png`
  - `minecraft:textures/trash.png`
- Содержит строгую модель слоёв, скроллинг, клиппинг и анимации.

Ключевые факты из кода:
- Layout‑кэш: пересчёт позиции меню и колонок при изменении размера окна или drag‑позиции.
- Анимации:
  - `openAnimation` (scale $0.85 \rightarrow 1.0$);
  - `contentFadeAnimation` влияет на alpha слоёв.
- Header/Footer рисуются с overlap‑швом (2px), чтобы избежать артефактов.
- Scissor применяется к контенту (`Main.getScissorManager().push(...)`).
- Dropdown‑рендер выполняется **после** основного контента, но до alignment lines.
- Input учитывает `ScaleUtil.getEffectiveScale()` для консистентного input/рендера.
- Drag‑магнит к центру экрана (radius 10px) + визуальные линии выравнивания.

### 4.4. MincedProfileContent (PROFILE‑вкладка)
- Содержит 3 секции: Friends / Configs / Stats (каждая со своим скроллом).
- Для списков используется `ScissorManager` (clip), чтобы обрезать контент внутри карточек.
- Есть отдельные input‑поля с фокусом, курсором и горизонтальным скроллом текста.
- Анимации:
  - hover‑scale карточек;
  - появление/исчезновение элементов списка;
  - плавный скролл (smooth‑offset).
- Иконки редактирования/удаления используют vanilla‑текстуры `edit.png`/`trash.png`.

---

## 5. HUD-часть (Styles + Elements)

### 5.1. Интерфейс HudStyle
- Контракт на поддержку и рендер HUD элементов.
- Рендерер на каждый `HudElements`.

### 5.2. AbstractHudStyle
- Базовая реализация с registry рендереров.
- Реестр `ConcurrentHashMap<String, HudElementRenderer>`.
- `initialize()` вызывает `registerRenderers()` ровно один раз (double‑checked sync).
- `getSupportedElements()` кешируется в `AtomicReference<String[]>` и инвалидируется при регистрации/удалении.

### 5.3. HudStyleHelper
- **Ключевая интеграция** между HUD-стилями и draggables.
- Поведение:
  - Проверка валидности данных.
  - Проверка наличия renderer для элемента.
  - Безопасный рендер (try/catch).
  - Возврат `true`/`false` для fallback.
- Также предоставляет `getWidth/getHeight` для вычисления размера элемента.
- `render(...)` выполняет строгую валидацию:
  - `data == null` или `!data.isValid()` → fallback;
  - отсутствует текущий стиль → fallback;
  - стиль не поддерживает элемент → fallback;
  - `renderer == null` → fallback;
  - исключение в рендерере логируется и приводит к fallback.

### 5.4. HUD стили
- **Default HUD** — основной набор renderers.
- **Minimal HUD** — облегчённая графика/упрощённые рендеры.

**Критичный нюанс:**
- В `DefaultHudStyle` реально зарегистрирован **только TargetHud**.
- Остальные рендереры закомментированы — значит, **для большинства HUD‑элементов используется fallback на Draggable**.
- В `MinimalHudStyle` зарегистрированы TargetHud/Watermark/ModulesList, остальные — fallback.
- `HudElements` предоставляет централизованные string‑ID (например `targethud`, `watermark`, `hotbar`).

### 5.5. Порядок рендера HUD (InGameHud + Draggables)

HUD‑рендер происходит после стандартного `InGameHud.render()` — через миксин `InGameHudMixin`:

1) **Hook AFTER InGameHud.render**
  - Вызывается `blurShape().setup()` (захват текущего кадра).
  - Вызывается `DrawEvent`.
  - Обновляется `Render2DUtil.onRender(context)`.

2) **Draggable слой** (только если `!client.options.hudHidden`)
  - Проход по списку draggables в порядке регистрации `DraggableRepository.setup()`.
  - Для каждого draggable:
    - Обновляется анимация (`startAnimation/stopAnimation`).
    - Рендер происходит в `MathUtil.setAlpha(scale, ...)`.
    - Рисуются элементы (внутренние текстуры/фон/шрифты).

3) **TargetHud particles**
  - После общего прохода по draggables.
  - `TargetHud.renderParticlesAlways()` рисует частицы и связи поверх HUD.

Дополнительно:
- `blurShape().setup()` вызывается **всегда**, даже если HUD скрыт.
- Draggables не рендерятся при `hudHidden`, но batched‑quads (`Render2DUtil`) — да.

Фактический порядок draggables по умолчанию:
1) ModulesList
2) TargetHud
3) Potions
4) HotKeys
5) BossBars
6) Armor
7) Watermark
8) Inventory
9) Consumable
10) CoolDowns
11) Notifications
12) ScoreBoard
13) HotBar
14) PlayerInfo

### 5.6. Взаимодействие с ванильным HUD

Некоторые элементы vanilla HUD подавляются, если включены соответствующие модули:
- `HotBar` отключает vanilla hotbar/overlay/XP и рисует собственную версию.
- `Potions` отключает vanilla status effects overlay.
- `ScoreBoard` отключает vanilla scoreboard sidebar.
- `CrossHair` подменяет vanilla crosshair.

Фактические хуки `InGameHudMixin`:
- `renderCrosshair` — отменяется при включённом `CrossHair`.
- `renderStatusEffectOverlay` — отменяется при включённом `Potions`.
- `renderScoreboardSidebar` — отменяется при включённом `ScoreBoard`.
- `renderOverlayMessage` и `renderExperienceLevel` — отменяются при включённом `HotBar`.
- `renderMainHud` — полностью заменяется при включённом `HotBar`:
  - отрисовка статуса (`Bars`/`Vanilla`) и маунта;
  - собственные бары HP/Armor/Hunger/Air/XP.

Это критично для корректного layer‑stack: пользовательский HUD полностью замещает vanilla‑оверлеи в соответствующих зонах.

### 5.7. Алгоритм выбора рендера HUD элемента

1) Draggable формирует `HudElementData`.
2) `HudStyleHelper.render(...)` проверяет:
  - валидность данных
  - наличие текущего HUD‑стиля
  - поддержку элемента `supportsElement(elementId)`
3) Если рендерер найден — выполняется стиль.
4) Если нет — **fallback** к оригинальному `drawDraggable(...)`.

### 5.8. ASCII‑схемы слоёв (Minecraft → Holo GUI/HUD)

#### 5.8.1. Общий стек слоёв кадра

Визуальный порядок слоёв от «дна» к «верху»:

```
┌────────────────────────────────────────────────────────────┐
│ 3D‑мир (рендер мира, сущности, блоки, частицы)             │
├────────────────────────────────────────────────────────────┤
│ Vanilla InGameHud (стандартные элементы HUD)              │
│  - hotbar / crosshair / scoreboard / эффекты и т.д.        │
│  (часть может быть отключена миксинами Holo)               │
├────────────────────────────────────────────────────────────┤
│ Holo HUD Layer (draggables)                                │
│  - ModulesList, TargetHud, Potions, HotKeys, ...           │
│  - Alpha/scale анимации + blur‑подложки                     │
├────────────────────────────────────────────────────────────┤
│ TargetHud Particles (поверх всех draggables)               │
├────────────────────────────────────────────────────────────┤
│ GUI Screen (StyledMenuScreen → GuiStyle)                   │
│  - свой фон и контент                                      │
│  - WindowManager поверх основного GUI                      │
└────────────────────────────────────────────────────────────┘
```

#### 5.8.2. Детализация HUD‑слоёв (после InGameHud.render)

```
┌────────────────────────────────────────────────────────────┐
│ InGameHud.render() завершён                                │
├────────────────────────────────────────────────────────────┤
│ blurShape().setup()  ← захват текущего кадра в framebuffer  │
├────────────────────────────────────────────────────────────┤
│ DrawEvent + Render2DUtil.onRender() (batched quads flush)   │
├────────────────────────────────────────────────────────────┤
│ Draggables loop (в порядке регистрации)                    │
│  1) ModulesList                                             │
│  2) TargetHud                                               │
│  3) Potions                                                 │
│  4) HotKeys                                                 │
│  5) BossBars                                                │
│  6) Armor                                                   │
│  7) Watermark                                               │
│  8) Inventory                                               │
│  9) Consumable                                              │
│ 10) CoolDowns                                               │
│ 11) Notifications                                           │
│ 12) ScoreBoard                                              │
│ 13) HotBar                                                  │
│ 14) PlayerInfo                                              │
├────────────────────────────────────────────────────────────┤
│ TargetHud.renderParticlesAlways()                           │
└────────────────────────────────────────────────────────────┘

Примечание: блок draggables/particles выполняется только если `hudHidden == false`.
```

#### 5.8.3. Детализация GUI‑слоёв (StyledMenuScreen)

```
┌────────────────────────────────────────────────────────────┐
│ StyledMenuScreen.render()                                  │
├────────────────────────────────────────────────────────────┤
│ GuiStyle.render()                                          │
│  - фон и базовые панели                                     │
│  - основной контент                                         │
│  - скроллируемые зоны (ScissorManager)                     │
├────────────────────────────────────────────────────────────┤
│ WindowManager.render()  (попап‑окна, цветовые окна)         │
├────────────────────────────────────────────────────────────┤
│ Overlay эффекты (alignment lines, hover descriptions)      │
└────────────────────────────────────────────────────────────┘
```

---

## 6. Draggable элементы (HUD)

### 6.1. AbstractDraggable
- Поддерживает drag & drop.
- Двигается в пределах окна.
- Поддерживает “магниты” (snap) по границам других draggables и центра экрана.
- При отпускании вызывает `ConfigManager.scheduleSave()`.
- Рендер drag‑линиий выполняется прямо в `AbstractDraggable.render(...)` через `Render2DUtil.drawQuad(...)`.
- `scaleAnimation` управляет видимостью (alpha) и направлением анимации.
- `canDraw(...)` проверяет включённость соответствующего `Module`.
- `setScreen(...)` сбрасывает drag при открытии чата.

### 6.2. Watermark
- Сначала пытается рендерить через `HudStyleHelper`.
- Если стиль поддерживает элемент — обновляет размеры (`getWidth/getHeight`).
- Иначе — fallback на оригинальный рендер.
- Fallback‑рендер поддерживает два режима: `Split` и `Mono`.
- Использует blur‑подложки (`blurShape().render(...)`) при включённом фоне.

### 6.3. TargetHud
- Тяжёлый элемент с анимациями и режимами (2D/3D).
- Стратегия:
  1. Попытка рендера через HUD-стиль.
  2. При неуспехе — fallback на локальную логику.
- Режимы отображения:
  - `2D` (по фиксированной позиции draggable),
  - `3D` (проецируется по якорю: HEAD/BODY/FEET через `ProjectionUtil`).
- Управляет отдельными анимациями: масштаб/alpha/здоровье.
- Частицы и связи (links) рисуются **после** всех draggables в `InGameHudMixin`.

### 6.4. HotBar
- Не является перетаскиваемым (`canDrag=false`).
- Сам выставляет позицию относительно экрана.
- Рисует слоты, offhand, опыт, оверлеи.
- Заменяет vanilla hotbar/overlay/XP через миксин `InGameHudMixin`.

---

## 7. Конфиги и сохранение

### 7.1. ConfigManager
- Хранит конфиги в `runDirectory/Holo/configs`.
- Автосохранение с отложенным таймером.
- Сохраняет:
  - модули
  - настройки
  - позиции draggables
- Детали автосейва:
  - глобальные listeners для `Setting` и `Module` вызывают `scheduleSave()`;
  - `scheduleSave()` просто помечает `lastChangeTime`;
  - background‑scheduler (200ms) сохраняет при простое $\ge 1000$ мс;
  - во время загрузки конфига (`isLoadingConfig`) автосейв блокируется.
- Draggables сохраняются в секции `Draggables` с полями `x/y`.

### 7.2. Интеграция со стилями
- Выбор GUI/HUD стиля хранится в `SelectSetting` модуля `StyleSwitcher`.
- После загрузки конфигурации стиль применяется, если зарегистрирован.

---

## 8. Ресурсы и ассеты

### 8.1. GUI
- `Minced` использует vanilla-ресурсы edit/trash.
- `Default` и `Minimal` не требуют дополнительных текстур.

### 8.2. HUD/Draggables
- `textures/hotbar/*`
- `textures/trinket/*`
- `textures/particles/bloom/bloom.png`

---

## 9. Критичные нюансы и edge‑cases

1) **StyledMenuScreen не рисует фон** — стиль обязан сделать это сам.
2) **HudStyleHelper** строгий: если данных нет или элемент не поддерживается, рендер не выполняется.
3) **SelectSetting хранит ID**, а не displayName — важно для стабильности конфига.
4) Draggables сохраняют позиции асинхронно, что может приводить к последнему “окну” задержки до автосейва.
5) `StyleManager.registerGuiStyle` использует silent‑установку без `onOpen()`, поэтому GUI‑инициализация должна происходить в `StyledMenuScreen.open()`.
6) `StyledMenuScreen.open(styleId)` вызывает `onOpen()` дважды (через `StyleManager` и затем `open()`), что может дублировать сбросы/звук/анимации.
7) `StyleSwitcher` проверяет `getGuiStyle(...) != null`, но метод возвращает `Optional` → реальная валидация происходит только в `setCurrentGuiStyle()`.
8) `Render2DUtil.drawQuad(...)` не рендерит сразу — всё отложено до `Render2DUtil.onRender()` после HUD‑рендера.
9) `blurShape().setup()` вызывается только в HUD‑потоке (`InGameHudMixin`), поэтому GUI‑blur зависит от HUD‑кадра.
10) В `MincedGuiStyle` есть self‑healing: если список модулей пуст (например, onOpen ещё не сработал), в рендере выполняется принудительная переинициализация.

---

## 10. Карта соответствий (для RECODE)

| Оригинал | Назначение | RECODE-модуль |
|---|---|---|
| default GUI | Базовый GUI стиль | Theme 1 |
| minimal GUI | Минималистичный GUI стиль | Theme 2 |
| minced GUI | “Rich” GUI стиль | Theme 3 |
| default HUD | Базовый HUD | Theme 1 |
| minimal HUD | Минималистичный HUD | Theme 2 |

**Критично для RECODE:**
- ID стилей должны быть **строго**: `Theme 1`, `Theme 2`, `Theme 3`, ...
- Никаких `default/minimal/minced` в ID на стороне RECODE.
- Исторические имена используются только как источник поведения/визуала.

---

## 11. Рекомендуемые шаги для RECODE

1) Реализовать `GuiTheme` и `HudTheme` провайдеры с реальным списком тем.
2) Привязать темы 1:1 с оригиналом, но **ID должны быть `Theme N`**.
3) Убедиться, что `StyleSwitcher` корректно обновляет список стилей после регистрации тем.
4) Воссоздать корректные fallback-цепочки HUD (HudStyleHelper → fallback).
5) Проверить ресурсы: для Minced GUI использовать vanilla edit/trash.

---

## 12. Перечень ключевых исходников

Core Style:
- padej/holo/api/style/StyleManager.java
- padej/holo/api/style/StyleRepository.java
- padej/holo/implement/features/modules/client/StyleSwitcher.java

GUI:
- padej/holo/api/style/gui/GuiStyle.java
- padej/holo/api/style/gui/AbstractGuiStyle.java
- padej/holo/implement/styles/gui/DefaultGuiStyle.java
- padej/holo/implement/styles/gui/MinimalGuiStyle.java
- padej/holo/implement/styles/gui/minced/MincedGuiStyle.java
- padej/holo/implement/styles/gui/minced/element/MincedProfileContent.java

HUD:
- padej/holo/api/style/hud/HudStyle.java
- padej/holo/api/style/hud/AbstractHudStyle.java
- padej/holo/api/style/hud/HudStyleHelper.java
- padej/holo/api/style/hud/HudElements.java
- padej/holo/implement/styles/hud/DefaultHudStyle.java
- padej/holo/implement/styles/hud/MinimalHudStyle.java

Screen:
- padej/holo/implement/styles/StyledMenuScreen.java

Draggables:
- padej/holo/api/feature/draggable/AbstractDraggable.java
- padej/holo/api/feature/draggable/DraggableRepository.java
- padej/holo/implement/features/draggables/Watermark.java
- padej/holo/implement/features/draggables/TargetHud.java
- padej/holo/implement/features/draggables/HotBar.java

Конфиги:
- padej/holo/api/repository/config/ConfigManager.java

Render/Util:
- padej/holo/api/system/draw/DrawEngine.java
- padej/holo/api/system/draw/DrawEngineImpl.java
- padej/holo/base/util/render/Render2DUtil.java
- padej/holo/api/system/shape/implement/Blur.java
- padej/holo/base/util/render/ScissorManager.java

Mixins:
- padej/holo/mixins/InGameHudMixin.java

GUI Windows:
- padej/holo/implement/menu/components/implement/window/WindowManager.java

---

## 13. ДЕТАЛЬНЫЙ АНАЛИЗ DEFAULT GUI (Theme 1)

> Этот раздел добавлен по результатам глубокого аудита исходников для точного 1:1 воспроизведения.

### 13.1. Константы и размеры

| Параметр | Значение | Файл-источник |
|----------|----------|---------------|
| MENU_WIDTH | 322px | MenuScreen.java |
| MENU_HEIGHT | 233px | MenuScreen.java |
| HEADER_HEIGHT | 25px | MenuScreen.java (drag zone) |
| Open animation | 200ms LinearAnimation | DefaultGuiStyle.java |
| Home button pos | x+8, y+5, size 17x17 | HomeComponent.java |
| Search collapsed | 17x17px | SearchComponent.java |
| Search expanded | 78x17px | SearchComponent.java |
| User panel pos | x+257, y+36, size 54x16 | UserComponent.java |
| Category icon | 11x11px | CategoryContainerComponent.java |
| Category selector | 17x17px | CategoryContainerComponent.java |
| Slider width | 45px | ValueComponent.java |
| Color preview | 7x7px, round 3.5 | ColorComponent.java |
| ColorWindow | 150x165px | ColorComponent.java |
| Checkbox | 8x8px | CheckboxComponent.java |

### 13.2. Цветовая палитра (DarkPalette - дефолт)

| Константа | Decimal | Hex (ARGB) |
|-----------|---------|------------|
| MAIN_GUI_COLOR | -15066592 | `0xFF191A20` |
| GUI_RECT_COLOR | -14803420 | `0xFF1D1E24` |
| GUI_RECT_COLOR_2 | -14540246 | `0xFF212228` |
| RECT_COLOR | -14935006 | `0xFF1B1C22` |
| RECT_DARKER_COLOR | -15198176 | `0xFF171820` |
| TEXT_COLOR | -2829096 | `0xFFD4D4D8` |
| DESCRIPTION_COLOR | -7894892 | `0xFF878794` |
| OUTLINE_COLOR | -12961214 | `0xFF3A3A42` |

### 13.3. Компоненты настроек (Settings Components)

#### ValueComponent (Slider)
```java
// Константы
SLIDER_WIDTH = 45px
SLIDER_TRACK_HEIGHT = 1px
THUMB_SIZE = 6x6px (внутренний 4x4)
THUMB_ROUND = 3px

// Анимация значения
animation = MathUtil.interpolate(animation, percentValue)

// Звук
SoundManager.playSound(SLIDER_STEP) при изменении значения
```

#### CheckboxComponent
```java
// Размеры
CHECKBOX_SIZE = 8x8px
CHECKBOX_ROUND = 0px (квадрат)

// Анимации
alphaAnimation = DecelerateAnimation(300ms)
stencilAnimation = DecelerateAnimation(200ms)
```

#### ColorComponent
```java
// Превью цвета
PREVIEW_SIZE = 7x7px
PREVIEW_ROUND = 3.5px

// При клике открывает ColorWindow
ColorWindow размер = 150x165px
```

#### MultiColorComponent
```java
// До 4 цветов
// Каждый цвет имеет свой превью 7x7
// При клике открывает соответствующее ColorWindow
```

#### SelectComponent / MultiSelectComponent
```java
// Dropdown списки
// Глобальный клик закрывает открытые списки
SelectComponent.handleGlobalClick(mouseX, mouseY)
MultiSelectComponent.handleGlobalClick(mouseX, mouseY)
```

#### GroupComponent
```java
// Сворачиваемая группа настроек
// При клике открывает GroupWindow
```

#### ResetIconComponent
```java
// Появляется при изменении настройки
// getTextOffset() = смещение текста при видимой иконке
// Клик сбрасывает настройку на дефолт
```

### 13.4. Анимации

| Компонент | Тип | Длительность | Формула |
|-----------|-----|--------------|---------|
| Menu open | LinearAnimation | 200ms | linear |
| Hover scale | DecelerateAnimation | 200ms | 1-(1-x)² |
| Selection color | DecelerateAnimation | 300ms | 1-(1-x)² |
| Category selector | interpolateSmooth | 4.0 factor | smooth lerp |
| Checkbox alpha | DecelerateAnimation | 300ms | 1-(1-x)² |
| Checkbox stencil | DecelerateAnimation | 200ms | 1-(1-x)² |
| Setting visibility | DecelerateAnimation | 350ms | 1-(1-x)² |
| Window scale | DecelerateAnimation | 200ms | 1-(1-x)² |

### 13.5. Shape Rendering (обязательно для 1:1)

Все элементы GUI рендерятся через `ShapeProperties`:

```java
rectangle().render(
    ShapeProperties.create(matrix, x, y, width, height)
        .round(4.0F)      // скругление углов
        .softness(1.0F)   // мягкость краёв
        .thickness(2.0F)  // толщина outline
        .outlineColor(ColorUtil.getOutline())
        .color(ColorUtil.getMainGuiColor())
        .build()
);
```

**Критично:** без скруглений визуал будет отличаться от оригинала!

### 13.6. Звуки GUI

| Событие | Звук | Volume | Pitch |
|---------|------|--------|-------|
| Открытие меню | OPEN_GUI | 1.0 | 1.0 |
| Закрытие меню | CLOSE_GUI | 1.0 | 1.0 |
| Смена категории | CHANGE_CATEGORY | 2.0 | 1.3 |
| Клик элемента | CLICK | 1.0 | 1.0 |
| Перетаскивание слайдера | SLIDER_STEP | 1.0 | 1.0 |
| Открытие окна | OPEN_GUI | 1.0 | 1.5 |
| Закрытие окна | CLOSE_GUI | 1.0 | 1.5 |

### 13.7. WindowManager (подробно)

```java
// Singleton паттерн
WindowManager.INSTANCE

// Основные методы
add(AbstractWindow window)      // добавить окно
delete(AbstractWindow window)   // запустить close animation

// Z-order
// При клике окно перемещается в конец списка (на верх)
windows.remove(window);
windows.add(window);

// Hover descriptions
// Для GroupWindow - описания настроек
// Для ColorWindow - описания компонентов (Hue/Saturation/Alpha)
```

### 13.8. Порядок рендера компонентов

```
1. BackgroundComponent      - фон меню с outline
2. UserComponent            - панель пользователя
3. SearchComponent          - поле поиска  
4. CategoryContainerComponent - категории слева
5. HomeComponent            - кнопка домой
6. ModuleDescriptionComponent - описание при hover
7. WindowManager            - popup окна (поверх всего)
8. Alignment lines          - линии при drag (самый верх)
```

### 13.9. Input Priority (порядок обработки)

```
1. WindowManager (если есть открытые окна)
2. Header drag zone (25px сверху)
3. SearchComponent / HomeComponent / UserComponent
4. CategoryContainerComponent
5. ModuleComponents (модули и их настройки)
6. SelectComponent.handleGlobalClick()
7. MultiSelectComponent.handleGlobalClick()
```

---

## 14. Итог

Оригинальная система построена вокруг **StyleManager + StyledMenuScreen + HudStyleHelper**. Это позволяет централизованно управлять стилями и переключением, сохраняя совместимость с legacy‑компонентами и draggables. Для 1:1 воспроизведения в RECODE важно сохранить:

- точные ID стилей (`default`, `minimal`, `minced`),
- fallback‑механику HUD,
- механизмы автосохранения позиций,
- ограничения и поведение при отсутствии поддержки элемента стилем.

**Для Theme 1 критически важно:**
- Все размеры и позиции из раздела 13.1
- Цвета из раздела 13.2 (DarkPalette)
- Shape rendering со скруглениями (раздел 13.5)
- Все анимации из раздела 13.4
- Компоненты настроек из раздела 13.3

Документ завершён.
