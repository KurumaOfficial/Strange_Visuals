# 006 — Запуск, завершение и граница с ваниллой

Корень композиции — `dev.kuruma.core.CompositionRoot`. Это единственное место, которое знает
порядок запуска и завершения; всё остальное в `core` — сервисы, которые он создаёт и регистрирует.
С Fabric связан один класс, `dev.kuruma.core.KurumaCore`: он передаёт корню каталог конфига, источник
модулей и часы и вешает shutdown hook.

## 1. Порядок запуска

| Шаг | Что происходит | Почему здесь |
|---|---|---|
| 1 | Создаётся пустой реестр сервисов и публикуется через `KurumaRuntime.publish` | Дальше любой модуль может дотянуться до реестра, не зная ядра |
| 2 | Создаются менеджер функций, две поверхности стилей (`gui`, `hud`) и сервис конфига | Конфиг — владелец состояния всех трёх |
| 3 | Регистрируются `FeatureCatalog`, `ClientTick`, `ClientInput` | Это то, что видят модули и `hooks` |
| 4 | Опрашиваются модули `kuruma:features`; каждый регистрирует свои функции | До чтения конфига: значения применяются к уже объявленным настройкам |
| 5 | Читается `config/kuruma/client.json` и применяется | Сохранённое состояние решает, что включится |
| 6 | Замораживаются функции и поверхности стилей | Включается ровно то, что должно быть включено; слушатели ещё молчат |
| 7 | Замораживается реестр сервисов | Поздняя регистрация запрещена |
| 8 | `ConfigService.start()` подписывается на функции, привязки, настройки и стили | С этого момента изменение — это выбор пользователя, и он попадёт в файл |
| 9 | `KurumaRuntime.markReady()` | Только теперь `services()` отдаёт реестр |
| 10 | `KurumaCore` вешает shutdown hook | После готовности: падение на шагах 1–9 до хука не доходит, а незавершённый запуск чистит себя сам |

Если шаг с 2 по 9 бросил исключение, корень останавливает поток ввода-вывода, очищает
`KurumaRuntime` и пробрасывает ошибку дальше: Fabric показывает экран ошибки, а не оставляет
наполовину собранный клиент.

## 2. Порядок завершения

1. `ConfigService.saveNowBlocking()` — текущее состояние на диск, с ожиданием до 10 секунд.
2. `FeatureManager.disableAll()` — функции выключаются в обратном порядке регистрации, без
   оповещений.
3. Останавливается поток `kuruma-config-io`.
4. `KurumaRuntime.clear()` — с этого момента `hooks` не делает ничего.
5. В лог уходит одна строка о завершении.

**Сохранение раньше выключения.** Иначе в файл попало бы состояние «всё выключено», которое
пользователь не выбирал. Повторный вызов `shutdown()` с любого потока ничего не делает.

## 3. Сервисы

Контракты в `api`, реализации в `core`, регистрирует `CompositionRoot`. Вызовы `RuntimeBridge`
из `hooks` идут только через контракты.

| Контракт | Реализация | Назначение |
|---|---|---|
| `FeatureCatalog` | `FeatureManager` | Состояние функций, привязки, подписки; единственный способ включить или выключить функцию |
| `ClientTick` | `ClientTicker` | Один клиентский тик: сначала функции, потом запись конфига |
| `ClientInput` | `InputDispatcher` | Разбор нажатия: клавиша меню, привязки функций, слушатели `KeyPresses` |
| `KeyPresses` | `InputDispatcher` | Нажатия клавиш и кнопок мыши для функций (после меню и привязок) |
| `StyleService` | `StyleServiceImpl` | Активный и дефолтный стиль GUI/HUD |
| `MenuService` | `MenuServiceImpl` | Экран активной GUI-темы; открывается клавишей меню |
| `GuiThemeRegistry`, `Themes`, `ClientTheme` | ядро | Темы меню, палитры, акцентный цвет (ADR-0008, ADR-0013) |
| `LocalizationService` | ядро | Строки модулей на языке клиента (ADR-0012); ванильный `Language` их не знает |
| `Hud`, `HudSurface`, `VanillaHud` | `HudHost` и др. | Элементы HUD, их размещение, скрытие ванильных (ADR-0010, ADR-0014) |
| `Notifications` | ядро | Всплывающие уведомления |
| `Overrides` | ядро | Слоты подмены ванильных значений (ADR-0011) |
| `ServerTicks`, `ServerTimeUpdates` | `ServerTickMeter` | TPS сервера по обновлениям времени |
| `Sounds`, `Attacks` | `ClientSounds`, `AttackDispatcher` | Свои звуки, атаки игрока (ADR-0015) |
| `WorldRender` | `WorldRenderDispatcher` | Рисование в мире раз в кадр (ADR-0016) |
| `PlayerDecorations` | `PlayerDecorationDispatcher` | Слой рендера игроков (ADR-0016) |
| `FeatureTransfer` | `FeatureTransferImpl` | Блок одной функции как текст для буфера обмена; тихая вставка (`004__CONFIG.md`) |
| `ConfigProfiles` | `ConfigProfilesImpl` | Именованные профили настроек, активный пишется с конфигом (ADR-0021) |
| `MenuMemory` | `MenuMemoryImpl` | Раскрытые карточки меню между запусками, блок `menu` |
| `HandPass` | `HandPassDispatcher` | Перед рукой от первого лица и после неё (ADR-0020) |
| `InventoryOverlays` | `InventoryOverlayDispatcher` | Поверх инвентаря выживания, с мышью и твёрдыми частями экрана (ADR-0019) |
| `Jumps`, `TotemPops` | диспетчеры | Прыжки игрока; поп тотема с возможностью заменить ванильные частицы (ADR-0016) |
| `ChatTranslation` | `ChatTranslator` | Переводчик чата: полоса над строкой чата (вкл/выкл, свой язык или «Авто», ↔, язык отправки, перевод чужих), Ctrl+T; полосу рисует активный стиль GUI (`ChatBarView`, `GuiOverlays`), ядро держит только данные; при включённом отправляемое сообщение (не команда) переводится сервисом MyMemory и уходит переведённым, при ошибке не уходит; чужие строки вида «<ник> текст» / «ник: текст» получают перевод серой строкой под собой. Свой блок конфига `chattranslator` |
| `ChatMessages` | `ChatDispatcher` | Сообщения, приходящие в чат, до показа и склейки повторов (подписан ли игроком, помечен ли игрой); пользуется авто GPS |
| `WorldProjection` | `WorldProjectionImpl` | Точка мира → координаты GUI по матрицам кадра (ADR-0017); пользуются Gps и TargetHud в режиме 3D (ADR-0014); матрицы последнего кадра (`lastFrame`) — размытие по камере (ADR-0090) |
| `ClientCommands` | `ClientCommandDispatcher` | Свои команды клиента `/имя …` (ADR-0017) |
| `Friends` | `FriendList` | Друзья по нику, блок `friends` конфига, команда `.friend` (ADR-0018; `/friend` уходит на сервер) |

`MenuService` регистрируется, только когда установлена хотя бы одна GUI-тема. Без темы клавиша меню
не потребляется и работает как обычная. Экран создаётся на каждое открытие; ошибка темы
логируется, меню остаётся закрытым.

## 4. Потоки

| Поток | Что делает |
|---|---|
| Клиентский (render thread) | Всё, кроме записи файла: тик функций, чтение и сборка документа конфига, регистрация |
| `kuruma-config-io` (daemon) | Сериализация и атомарная запись `client.json`, по одной задаче за раз |
| `kuruma-shutdown` | Завершение, один раз за жизнь JVM |

Клиентский поток к диску не обращается. Отправка документа изменившегося конфига — единственный
переход между потоками, и он допускает, что исполнитель уже закрыт (`Fix/002`).

## 5. Граница `hooks`

`hooks` — единственный модуль с миксинами и единственный, кто импортирует ванильные классы.

| Миксин | Точка | Что делает |
|---|---|---|
| `MinecraftMixin` | `Minecraft.tick()` → `TAIL`; конструктор `PackRepository`; `setScreen` → `HEAD` | `RuntimeBridge.tick()`; встроенный пакет звуков (ADR-0015); главное меню и пауза выбранного стартового стиля вместо ванильных (ADR-0170) |
| `TitleScreenMixin` | `TitleScreen.init` → `TAIL` | кнопка возврата к стартовым экранам клиента на ванильном главном экране (ADR-0170) |
| `PauseScreenMixin` (выход) | `PauseScreen.init` → `TAIL` | кнопка выхода выходит через `StartScreens.leave`: вопрос при PvP Safe (ADR-0173) |
| `ScreenMixin` (панель паузы) | `Screen.init(II)` после `init()`, `rebuildWidgets` → `TAIL` | панель косметики на паузе стартового стиля (`PausePanelHost`, ADR-0170) |
| `KeyboardHandlerMixin` | `KeyboardHandler.keyPress` → `HEAD` | `RuntimeBridge.press(key)`, при `true` отменяет ванильную обработку |
| `MouseHandlerMixin` | `MouseHandler.turnPlayer` (поворот); `onButton` → `HEAD` | поворот камеры Фри Лука; нажатие кнопки мыши (без экрана, мышь захвачена) → `RuntimeBridge.press(button)`, при `true` отменяет ванильную обработку — привязки к кнопкам мыши (коды 0–7) работают так же, как к клавишам |
| `GuiMixin`, `GuiGraphicsMixin`, `GuiRendererMixin`, `GuiRenderStateMixin` | HUD и GUI ванили | HUD Strange Visuals, скрытие ванильных элементов, оформление предметов (ADR-0010, ADR-0014); в начале отрисовки GUI — копия сцены для матовых панелей и возврат текстур маркеров `Cosmos.guiMarker` на следующий кадр |
| `ChatScreenMixin` | экран чата | редактирование HUD |
| `ChatScreenMixin` (переводчик) | `render` RETURN, `mouseClicked`, `keyPressed`, `handleChatInput` HEAD | `ChatTranslation`: полоса, щелчки, Ctrl+T, перехват отправки |
| `ChatComponentMixin` | `addMessage` `HEAD`; `clearMessages` | `ChatMessages` (повтор, который склейка добавляет заново, не передаётся второй раз); склейка повторов и история (Chat Helper) |
| `ClientPacketListenerMixin` | `handleSetTime` `TAIL`; `sendCommand` `HEAD`; эмиттер тотема в `handleEntityEvent` | TPS; свои команды (ADR-0017); `TotemPops` (ADR-0016) |
| `ClientLevelMixin` | `playSound`; `removeEntity` `HEAD` | громкость (ADR-0015); удаление кристалла для `CrystalLook` |
| `ClientLevelDataMixin`, `FogRendererMixin`, `LightTextureMixin`, `GameRendererMixin`, `ScreenEffectRendererMixin` | время, туман, свет, пропорции, оверлеи | слоты `Overrides` (ADR-0011) |
| `MultiPlayerGameModeMixin` | `attack` `HEAD`/`TAIL` | `Attacks` (ADR-0015) |
| `LevelRendererMixin` | `renderLevel` `HEAD`; `addMainPass` `HEAD`; основной проход после слоя tripwire; `renderBlockOutline` `HEAD` | матрицы для `WorldProjection`; пирамида видимости; `WorldRender`; скрытие контура блока (ADR-0016) |
| `EntityHitboxDebugRendererMixin` | `showHitboxes` | замена вида хитбоксов |
| `AvatarRendererMixin` | конструктор `AvatarRenderer` | слой `PlayerDecorations` (ADR-0016) |
| `LivingEntityMixin` | `jumpFromGround` `HEAD`; `getCurrentSwingDuration` | `Jumps`; длина взмаха (ADR-0017) |
| `ItemInHandRendererMixin` | `renderArmWithItem`; `renderHandsWithItems` | `HandTransform` (ADR-0017); раздельные руки `HandPass` (ADR-0020) |
| `EndCrystalRendererMixin` | `submit` | `CrystalLook` (ADR-0017) |
| `PlayerTabOverlayMixin` | фон слота и выборка записи в `render` | подсветка друзей (TabList) |
| `FontMixin` | раскладка текста | псевдонимы NameProtect с сохранением стилей |
| `EditBoxMixin`, `ChatScreenMixin` | текст, озвучивание и подсказки поля чата | маска аргументов команд входа |
| `ShaderManagerMixin` | шейдеры | шейдеры модуля render (ADR-0009) |
| `RenderTypeMixin` | `RenderType.draw`: `HEAD`, аргумент модулятора цвета `DynamicUniforms.writeTransform`, `TextureAndSampler.textureView()` | блеск зачарования `OverrideSlots.GLINT`: загрузка текстуры до прохода, цвет и текстура конвейера `GLINT` (ADR-0092) |
| `TextureTransformMixin` | `setupGlintTexturing`: аргумент `Matrix4f.scale` | масштаб узора блеска `OverrideSlots.GLINT` (ADR-0092) |
| `GameRendererMixin` (проход руки) | `renderLevel`: `clearDepthTexture`; после первого `endBatch` | `HandPass` (ADR-0020) |
| `InventoryScreenMixin` | `render` `HEAD`/`TAIL`; `mouseReleased` `HEAD` | `InventoryOverlays`: начало кадра, рисование, отпускание (ADR-0019) |
| `AbstractRecipeBookScreenMixin` | `mouseClicked`, `mouseDragged` `HEAD` | нажатие и перетаскивание для `InventoryOverlays` (ADR-0019) |
| `EffectsInInventoryMixin` | `renderBackground` `RETURN` | плашки эффектов как твёрдые части (ADR-0019) |
| `AbstractContainerScreenAccessor`, `AbstractRecipeBookScreenAccessor`, `RecipeBookComponentAccessor` | аксессоры | панель и книга рецептов как твёрдые части (ADR-0019) |

Правила:

- миксин не хранит состояние и не принимает решений — одна строка вызова;
- до готовности runtime мост не делает ничего: `isReady()` проверяется до обращения к сервисам;
- нажатие доходит до ядра только для окна игры, только `GLFW_PRESS` и только когда экрана нет;
- если ядро на нажатие не среагировало (меню не установлено, клавиша не привязана), нажатие
  остаётся ванильным.

Клавиша меню — сырой код GLFW, по умолчанию `GLFW_KEY_0`, а не ванильный `KeyMapping`: она живёт в
настройках клиента (`keybind.openmenu`) и меняется в его же интерфейсе. Fabric API для этого не
нужен (`ADR-0001`, `ADR-0006`).

### Привязки функций

`InputDispatcher` строит карту «код клавиши → функция» на первом нажатии и перестраивает её только
при изменении привязки (`FeatureListener.onBindChanged`), не в кадре. Нажатие, совпавшее с
привязкой, переключает функцию и поглощается; несовпавшее уходит в ваниль. Клавиша меню имеет
приоритет над привязкой. Если две функции привязаны к одной клавише, выигрывает первая в порядке
регистрации, конфликт пишется в лог один раз при сборке карты. Логика чистая и покрыта
`InputDispatcherTest`; миксин по-прежнему только вызывает мост.

## 6. Обнаружение модулей

Модуль объявляет себя в своём `fabric.mod.json`:

```json
"entrypoints": { "kuruma:features": ["dev.kuruma.features.client.ClientFeatureProvider"] }
```

Ядро читает ключ через `ModuleSource` (`FabricModuleSource` в игре), зовёт провайдера и больше о
нём ничего не знает. Ключ — константа контракта в `api` (`FeatureProvider.ENTRYPOINT`), поэтому
опечатка в `fabric.mod.json` видна сразу: модуль просто не найдётся, и в логе останется строка о
нуле провайдеров.

Ключи по видам модулей: `kuruma:features` — сейчас; `kuruma:gui_style`, `kuruma:hud_style`,
`kuruma:menu_style` (стили трёх поверхностей), `kuruma:mainmenu` (сервис главного меню) и
`kuruma:gui_render_bridge` (мост отрисовки из `hooks`) — вместе с соответствующими контрактами в
своих фазах. Новый вид модуля не меняет корень: добавляется контракт в `api`, строка в
`modules.json` и один вызов `ModuleSource` в корне.

## 7. Чего ещё нет

| Что | Фаза |
|---|---|
| Рендер, стили и их контракты отрисовки | 2 и 5 |
| Полная Theme 1: иконки, home/stats/search, style picker, tooltips, drag | 5 |
| HUD-тема и 17 её поверхностей | 6 |
| Главное меню и экраны загрузки | 7 |
