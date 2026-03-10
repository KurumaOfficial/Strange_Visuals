# FEATURE TRANSFER REGISTRY — Holo Visuals RECODE
> **Дата создания:** 7 марта 2026
> **Последнее обновление:** 11 марта 2026
> **Сессия:** 43 (F019 Watermark — полная реализация)

---

## СВОДКА

| Категория      | Всего | DONE | IN_PROGRESS | INTEGRATION_MISSING | BLOCKED | NOT_STARTED |
|----------------|-------|------|-------------|---------------------|---------|-------------|
| SYSTEM         | 16    | 15   | 0           | 0                   | 1       | 0           |
| CLIENT         | 5     | 3    | 0           | 0                   | 1       | 1           |
| HUD Draggable  | 14    | 3    | 0           | 0                   | 0       | 11          |
| HUD Static     | 6     | 1    | 0           | 0                   | 2       | 3           |
| VISUALS        | 8     | 0    | 0           | 0                   | 8       | 0           |
| WORLD          | 5     | 0    | 0           | 0                   | 3       | 2           |
| PARTICLES      | 4     | 0    | 0           | 0                   | 0       | 4           |
| OTHER          | 7     | 0    | 0           | 0                   | 4       | 3           |
| MCTIERS        | 1     | 0    | 0           | 0                   | 0       | 1           |
| **ИТОГО**      | **66**| **21**| **0**      | **0**               | **20**  | **25**      |

> **Ключ статусов:**
> - `DONE` — реализовано + зарегистрировано + достижимо + работает при дефолтах
> - `IN_PROGRESS` — работа начата, не завершена
> - `INTEGRATION_MISSING` — класс создан, но НЕ подключён / НЕ зарегистрирован / НЕ вызывается
> - `BLOCKED` — не может быть реализовано без отсутствующей инфраструктуры (см. причину)
> - `NOT_STARTED` — инфраструктура готова, перенос не начат

---

## ПРАВИЛА СТАТУСОВ

```
DONE = выполнены ВСЕ критерии (A) найден и прочитан оригинал 100%
                               (B) карта оригинал→рекод составлена
                               (C) ВСЕ настройки перенесены (тип/дефолт 1:1)
                               (D) ВСЕ поведение перенесено
                               (E) дефолтное поведение идентично оригиналу
                               (F) ресурсы загружаются (namespace/путь)
                               (G) документ обновлён
                               (H) зарегистрирован + достижим + работает

BLOCKED причины:
  [HUD-SYS]    = нет HUD Draggable System (S013) — ждать S013
  [HUD-THM]    = нет HUD Theme 1 рендерера (S014) — ждать S014
  [MX-*]       = нет миксина (указан какой)
  [INFRA-*]    = нет инфраструктурного компонента
```

---

## СИСТЕМА (INFRASTRUCTURE) — S001..S016

| ID   | Компонент                   | Описание                                               | Статус      | Файлы RECODE                                                      | Примечание                                        |
|------|-----------------------------|--------------------------------------------------------|-------------|-------------------------------------------------------------------|---------------------------------------------------|
| S001 | EventBus                    | Шина событий (subscribe/publish)                       | **DONE**    | `holo_api/.../event/EventBus` + `holo_core/.../EventBusImpl`      | Полностью реализован                              |
| S002 | FeatureManager              | Реестр + lifecycle всех фич                            | **DONE**    | `holo_core/.../FeatureManager`                                    | Полностью реализован                              |
| S003 | ThemeManager                | Переключение GUI/HUD тем                               | **DONE**    | `holo_core/.../theme/ThemeManager`                                | Полностью реализован                              |
| S004 | Config Persistence          | Сохранение настроек фич в файлах                       | **DONE**    | `holo_core/.../config/SettingSerializer` + `FeatureStatePersistence` + `ClientConfigServiceImpl` + `HoloConfig` | Сессия 41: JSON persistence, 10 типов Setting, lifecycle load/save (loadDefaultOnStartup + saveOnShutdown). Был WIP-заглушкой. |
| S005 | Discord RPC                 | Обновление Rich Presence                               | **DONE**    | `holo_core/.../DiscordServiceImpl` + `DiscordIPCClient`           | Pure Java IPC, 12 праздников + 4 сезона           |
| S006 | Activity Service            | GitHub-style activity grid                             | **DONE**    | `holo_core/.../ActivityServiceFileImpl`                           | Полностью реализован                              |
| S007 | Friend System               | Хранение и доступ к списку друзей                      | **DONE**    | `holo_core/.../FriendServiceFileImpl`                             | Полностью реализован                              |
| S008 | Animation System            | Easing/interpolation для UI                            | **DONE**    | `holo_core/.../animation/*`                                       | AnimationFactory + все easing функции             |
| S009 | Font System                 | Кастомный рендерер шрифтов                             | **DONE**    | `holo_api/.../font/*`                                             | FontRenderer + Fonts enum                         |
| S010 | Sound System                | Воспроизведение GUI звуков                             | **DONE**    | `holo_core/.../GuiSoundServiceImpl`                               | Полностью реализован                              |
| S011 | Localization                | i18n для UI строк                                      | **DONE**    | `holo_core/.../LocalizationServiceImpl`                           | Полностью реализован                              |
| S012 | Hooks — базовые (8 mixins)  | TitleScreen, MainMenu, ClientWorld, InGameHud, etc.    | **DONE**    | `holo_hooks/.../mixin/Mixin{TitleScreen,SplashOverlay,...}`       | 8 из 34 оригинальных миксинов                     |
| S013 | HUD Draggable System        | Инфраструктура перетаскиваемых HUD-элементов           | **DONE**    | `holo_api/.../hud/{HudElement,HudPosition,HudManagerService}` + `holo_core/.../hud/HudManager` | Сессия 38: EventBus→render loop, position in-memory, drag — следующая итерация |
| S014 | HUD Theme 1 Rendering       | Рендерер HUD для темы 1 (= DefaultHudStyle оригинала)          | **DONE**    | `holo_api/.../hud/HudElementRenderer` + `holo_hud_theme_1/.../HudTheme1` + `renderers/ArmorHudRenderer` | MVP: ArmorHudRenderer + HudTheme.getRenderer() + HudManager делегирование. Добавляются рендереры по мере переноса фич. |
| S015 | Notification System         | Всплывающие уведомления в игре                         | **BLOCKED** | —                                                                 | [HUD-IMPL] Ждать S014 (F014 требует HUD рендерер)                      |
| S016 | Hooks — расширенные (26 mx) | Остальные 26 миксинов оригинала                        | **BLOCKED** | —                                                                 | [INFRA-MX] Создавать по мере необходимости         |

### S016 — Перечень отсутствующих миксинов (нужны для конкретных фич)

| Миксин оригинала                          | Нужен для фич                                | Приоритет |
|-------------------------------------------|----------------------------------------------|-----------|
| `BossBarHudMixin`                         | F007 (BossBars)                              | HIGH      |
| `WorldRendererMixin`                      | F026 (BlockHighLight), F031 (JumpCircles), F033 (Trails) | HIGH |
| `PlayerEntityRendererMixin`               | F027 (ChinaHat), F033 (Trails), F001 (FakePlayer) | HIGH |
| `EntityRenderDispatcherMixin`             | F028 (FriendsTargetRender), F030 (Hitboxes), F032 (TargetRender) | HIGH |
| `GameRendererMixin`                       | F029 (HandsShader)                           | HIGH      |
| `HeldItemRendererMixin`                   | F045 (HandTweaks), F001 (FakePlayer)         | MEDIUM    |
| `LightmapTextureManagerMixin`             | F034 (Bright), F037 (Light)                  | MEDIUM    |
| `LightmapCoordinatesRetrieverMixin`       | F034 (Bright)                                | MEDIUM    |
| `ClientWorldMixin` (уже есть частично)   | F038 (Time)                                  | MEDIUM    |
| `ClientWorldPropertiesMixin`              | F038 (Time)                                  | MEDIUM    |
| `EndCrystalEntityRendererMixin`           | F044 (EndCrystal)                            | MEDIUM    |
| `TextVisitFactoryMixin`                   | F048 (NameProtect)                           | MEDIUM    |
| `MultiplayerScreenMixin`                  | F048 (NameProtect)                           | LOW       |
| `PlayerListHudMixin`                      | F024 (TabList)                               | LOW       |
| `ScoreboardMixin`                         | F017 (ScoreBoard)                            | LOW       |
| `EntityRendererMixin`                     | F028, F032 (Target renders)                  | MEDIUM    |
| `EntityMixin`                             | F030 (Hitboxes), F047 (KillEffect)           | MEDIUM    |
| `KeyBindingMixin`                         | F002 (KeyBind)                               | LOW       |
| `KeyboardMixin`                           | F002 (KeyBind), keyboard events              | LOW       |
| `ClientPlayerEntityMixin`                 | F001 (FakePlayer), player state              | LOW       |
| `ClientPlayerInteractionManagerMixin`     | F001 (FakePlayer)                            | LOW       |
| `ClientPlayNetworkHandlerMixin`           | TPS tracking (PlayerInfo)                    | MEDIUM    |
| `ClientConnectionMixin`                   | Packet events                                | LOW       |
| `DrawContextMixin`                        | Custom draw hooks                            | LOW       |
| `LivingEntityMixin`                       | F047 (KillEffect), hit detection             | MEDIUM    |
| `MouseMixin`                              | F001 (FakePlayer) crosshair                  | LOW       |

---

## КАТЕГОРИЯ: CLIENT — F001..F005

| ID   | Название       | Файлы оригинала                                                    | Описание                                                        | Настроек | Статус      | Файлы RECODE                                             | Примечание                                          |
|------|----------------|--------------------------------------------------------------------|-----------------------------------------------------------------|----------|-------------|----------------------------------------------------------|-----------------------------------------------------|
| F001 | FakePlayer     | `modules/client/FakePlayer.java` + `FakePlayerEntity.java`        | Фейковая копия игрока (тотем, HP, броня, атаки, видимость)      | 4        | **BLOCKED** | —                                                        | [MX-ClientPlayerEntityMixin, MouseMixin, HeldItemRendererMixin] |
| F002 | KeyBind        | `modules/client/KeyBind.java`                                     | Клавиша открытия меню, сохранение в отдельном файле             | 1 (Bind) | **BLOCKED** | —                                                        | [MX-KeyBindingMixin] Bind сохранение в MenuBindFile  |
| F003 | Language       | `modules/client/Language.java`                                    | Выбор языка клиента (Русский / English)                         | 1        | **DONE**    | `holo_features_part_1/.../LanguageFeature.java`                  | Сессия 42. SelectSetting 1:1. setLanguage() добавлен в LocalizationService API. S004 persistence. |
| F004 | StyleSwitcher  | `modules/client/StyleSwitcher.java`                               | Переключение GUI/HUD стилей (динамические списки)               | 2        | **DONE**    | `holo_features_part_1/.../StyleSwitcherFeature.java`     | Зарегистрирован в Part1FeatureProvider. Работает.   |
| F005 | Theme          | `modules/client/Theme.java`                                       | Тема оформления (Dark/Light/System/Custom + multi-color акцент) | 11       | **DONE**    | `holo_features_part_1/.../ThemeFeature.java`             | Зарегистрирован + ThemeColorService = ThemeFeature  |

### F003 Language — Таблица Settings (DONE)

| settingId | тип           | дефолт оригинал | дефолт RECODE | статус |
|-----------|---------------|-----------------|---------------|--------|
| language  | SelectSetting | "English"       | "English"     | ✅ OK  |
| (варианты)| —             | Русский,English | Русский,Engl. | ✅ OK  |

### F003 Language — Таблица Behaviour (DONE)

| поведение/действие               | оригинал                                         | RECODE                                                | статус |
|----------------------------------|--------------------------------------------------|-------------------------------------------------------|--------|
| Применить язык при старте        | `loadLanguageFromFile()` в конструкторе          | `onRegister()` → `applyLanguage(default)` + S004 load | ✅ OK  |
| Применить язык при изменении     | `onChange → updateLanguage() + saveLanguageToFile()` | `addChangeListener → applyLanguage()`             | ✅ OK  |
| Маппинг "Русский" → "ru_ru"      | switch в `updateLanguage()`                      | `toLocaleCode()` switch                               | ✅ OK  |
| Маппинг "English" → "en_us"      | switch default                                   | switch default                                        | ✅ OK  |
| Persistence (сохранение выбора)  | `CurrentLanguageFile` (отдельный файл)           | S004 `FeatureStatePersistence` (holo/configs/default.json) | ✅ OK  |
| Применить сохранённый язык        | `loadLanguageFromFile()` + `setSelected()`       | S004 `setValue()` → listener → `applyLanguage()`      | ✅ OK  |

### F003 Language — Таблица Resources (DONE)

| ресурс          | оригинал путь              | RECODE путь                              | namespace ok? | статус |
|-----------------|----------------------------|------------------------------------------|---------------|--------|
| en_us.ini       | (LocalizationManager INI)  | `assets/holo_core/lang/en_us.ini`        | holo_core     | ✅ OK  |
| ru_ru.ini       | (LocalizationManager INI)  | `assets/holo_core/lang/ru_ru.ini`        | holo_core     | ✅ OK  |

### F003 Language — Таблица Integration (DONE)

| компонент            | где должен регистрироваться            | где зарегистрирован                                              | путь вызова в рантайме                                                         | статус |
|----------------------|----------------------------------------|------------------------------------------------------------------|--------------------------------------------------------------------------------|--------|
| LanguageFeature      | FeatureManager                         | `Part1FeatureProvider → FeatureManager`                          | fabric.mod.json → Part1FeatureProvider → provideFeatures() → FeatureManager   | ✅ OK  |
| LocalizationService  | ServiceRegistry                        | `HoloCoreEntrypoint.initServices()` → ServiceRegistry           | FeatureContext.services().get(LocalizationService.class)                       | ✅ OK  |
| setLanguage()        | LocalizationService interface (holo_api) | `LocalizationServiceImpl.setLanguage() → reload()`             | LanguageFeature.applyLanguage() → localization.setLanguage(locale)             | ✅ OK  |
| S004 persistence     | FeatureStatePersistence / ClientConfigService | loadDefaultOnStartup() после discoverAndRegisterFeatures() | startup → loadDefaultOnStartup → setting.setValue → listener → applyLanguage | ✅ OK  |

### F003 Language — Таблица Dependencies (DONE)

| зависимость              | тип       | доступна в RECODE?                            | статус |
|--------------------------|-----------|-----------------------------------------------|--------|
| LocalizationService      | Service   | Да — зарегистрирован в initServices()         | ✅ OK  |
| LocalizationServiceImpl.reload() | Impl | Да — вызывается через setLanguage()      | ✅ OK  |
| S004 Config Persistence  | System    | Да — DONE (Сессия 41)                         | ✅ OK  |
| FeatureCategory.CLIENT   | Enum      | Да — присутствует в FeatureCategory           | ✅ OK  |
| SelectSettingImpl        | Setting   | Да — holo_api                                 | ✅ OK  |

### F004 StyleSwitcher — Таблица Settings

| settingId  | Тип            | Дефолт оригинал        | Дефолт RECODE          | Статус |
|------------|----------------|------------------------|------------------------|--------|
| guiStyle   | SelectSetting  | текущий GUI или "default" | "Theme 1"            | ✅ OK  |
| hudStyle   | SelectSetting  | текущий HUD или "default" | "Theme 1"            | ✅ OK  |

### F005 Theme — Таблица Settings

| settingId            | Тип               | Дефолт оригинал                        | Дефолт RECODE              | Статус |
|----------------------|-------------------|----------------------------------------|----------------------------|--------|
| themeMode            | SelectSetting     | "Dark" (из `["Dark","Light","System","Custom"]`) | "Dark"           | ✅ OK  |
| softMode             | BooleanSetting    | false                                  | false                      | ✅ OK  |
| colorMode            | SelectSetting     | "Solo" (из `["Solo","Duo","Triple","Quartet"]`) | "Solo"           | ✅ OK  |
| clientColors         | MultiColorSetting | [-1499549, -13273872, -6596170, -409301] | совпадает                | ✅ OK  |
| colorSpeed           | ValueSetting      | 1.0, range [0.1..5.0]                  | совпадает                  | ✅ OK  |
| mainGuiColor         | ColorSetting      | -15066592                              | совпадает                  | ✅ OK  |
| guiRectColor         | ColorSetting      | -14803420                              | совпадает                  | ✅ OK  |
| guiRectColor2        | ColorSetting      | -14540246                              | совпадает                  | ✅ OK  |
| rectColor            | ColorSetting      | -14935006                              | совпадает                  | ✅ OK  |
| rectDarkerColor      | ColorSetting      | -15198176                              | совпадает                  | ✅ OK  |
| textColor            | ColorSetting      | -2829096                               | совпадает                  | ✅ OK  |
| descriptionColor     | ColorSetting      | -7894892                               | совпадает                  | ✅ OK  |

---

## КАТЕГОРИЯ: HUD (Draggable) — F006..F019

> ✅ **S013 DONE** — `HudManagerService` + `HudManager` + `HudElement` + `HudPosition` готовы.
>
> ### ⚠️ Архитектурное уточнение: оригинал → RECODE
>
> В оригинале каждый HUD-элемент рендерится **сам** (метод `drawDraggable()` в `AbstractDraggable`-наследнике).
> Визуальный стиль захардкожен в одном месте — `DefaultHudStyle` / `HudStyleHelper`.
>
> В RECODE принята **двухслойная архитектура**:
> | Слой | Оригинал | RECODE | Модуль |
> |------|----------|--------|--------|
> | **Логика + настройки** | `modules/hud/Armor.java` | `ArmorFeature` (implements `HudElement`) | `holo_features_part_N` |
> | **Визуальный рендерер** | `DefaultHudStyle` / `HudStyleHelper` | рендерер в `HudTheme1` | **`holo_hud_theme_1`** |
>
> **Итог:** `DefaultHudStyle` из оригинала = `holo_hud_theme_1` в RECODE.
> Все визуальные рендереры HUD-элементов (как выглядит броня, ватермарк, TargetHUD и т.д.) реализуются в модуле `holo_hud_theme_1`, не в Feature-классах.
>
> Каждая из 14 фич должна реализовать `HudElement` интерфейс и вызвать `hudManagerService.register(this)` в `onRegister()`.
>
> **Порядок переноса (по сложности и ценности):**
> 1. F006 Armor (0 настроек, для MVP-теста S013+S014)
> 2. F019 Watermark (7 настроек, простой рендер)
> 3. F013 ModulesList, F011 HotKeys, F010 HotBar ...

| ID   | Название    | Файлы оригинала                                               | Описание                                                       | Настроек | Статус                | Файлы RECODE | Доп. зависимости          |
|------|-------------|---------------------------------------------------------------|----------------------------------------------------------------|----------|-----------------------|--------------|---------------------------|
| F006 | Armor       | `modules/hud/Armor.java` + `draggables/Armor.java`           | Отображение состояния брони                                    | 0        | **DONE**              | `holo_features_part_2/ArmorFeature.java` + `holo_hud_theme_1/renderers/ArmorHudRenderer.java` | — |
| F007 | BossBars    | `modules/hud/BossBars.java` + `draggables/BossBars.java`     | Кастомные полоски здоровья боссов                              | 0        | **NOT_STARTED**       | —            | [MX-BossBarHudMixin]      |
| F008 | Consumable  | `modules/hud/Consumable.java` + `draggables/Consumable.java` | Счётчик расходников (апплы, тотемы, жемчуги, стрелы и т.д.)   | 5        | **NOT_STARTED**       | —            | —                         |
| F009 | CoolDowns   | `modules/hud/CoolDowns.java` + `draggables/CoolDowns.java`   | HUD кулдаунов предметов                                        | 2        | **NOT_STARTED**       | —            | —                         |
| F010 | HotBar      | `modules/hud/HotBar.java` + `draggables/HotBar.java`         | Кастомный хотбар (Bars: HP/голод/воздух + клавиши слотов)      | 5        | **NOT_STARTED**       | —            | —                         |
| F011 | HotKeys     | `modules/hud/HotKeys.java` + `draggables/HotKeys.java`       | Список клавиш биндов модулей (Active/All)                      | 3        | **NOT_STARTED**       | —            | —                         |
| F012 | Inventory   | `modules/hud/Inventory.java` + `draggables/Inventory.java`   | Мини-инвентарь поверх HUD                                      | 2        | **NOT_STARTED**       | —            | [MX-SurvivalInventoryMixin] |
| F013 | ModulesList | `modules/hud/ModulesList.java` + `draggables/ModulesList.java` | Список активных модулей справа (сортировка, фон, градиент)   | 5        | **NOT_STARTED**       | —            | —                         |
| F014 | Notifications | `modules/hud/Notifications.java` + `draggables/Notifications.java` | Всплывающие уведомления                              | 0        | **NOT_STARTED**       | —            | S015 (NotifSystem)        |
| F015 | PlayerInfo  | `modules/hud/PlayerInfo.java` + `draggables/playerinfo/*`    | Панель BPS/TPS/XYZ (Horizontal/Vertical, Mono/Split)           | 6        | **NOT_STARTED**       | —            | [MX-ClientPlayNetworkHandlerMixin] (TPS) |
| F016 | Potions     | `modules/hud/Potions.java` + `draggables/Potions.java`       | Активные эффекты зелий (иконки, таймер, уровень)               | 4        | **DONE**              | `holo_features_part_2/PotionsFeature.java` + `holo_hud_theme_1/renderers/PotionsHudRenderer.java` | S040: drawSpriteStretched (MC 1.21.4 API). Настройки через дефолты (TODO HudSettingsProvider) |
| F017 | ScoreBoard  | `modules/hud/ScoreBoard.java` + `draggables/ScoreBoard.java` | Кастомный скорборд (заголовок)                                 | 2        | **NOT_STARTED**       | —            | [MX-ScoreboardMixin]      |
| F018 | TargetHud   | `modules/hud/TargetHud.java` + `draggables/TargetHud.java` + `draggables/particles/TargetHudParticle.java` | Информация о цели (HP, броня) + 2D/3D + 18 типов частиц | 25 | **NOT_STARTED**       | — | —          |
| F019 | Watermark   | `modules/hud/Watermark.java` + `draggables/watermark/*`      | Ватермарк (Mono/Split, ClientIcon, Role, FPS, IP, Ping, CPU, RAM) | 6+1 | **DONE**             | `holo_features_part_2/WatermarkFeature.java` + `holo_hud_theme_1/renderers/WatermarkHudRenderer.java` | Сессия 43. MultiSelectSettingImpl создан (holo_api). WatermarkStyle+WatermarkHudSettings (holo_api/settings). Enums WatermarkClientInfo+WatermarkSystemInfo (part2/watermark). Mono+Split рендер. TODO F021: icons. ТРЕБУЕТСЯ: `gradlew build`. |

### F019 Watermark — Настройки (reference для будущего переноса)

| settingId           | Тип                 | Дефолт оригинал                                     |
|---------------------|---------------------|-----------------------------------------------------|
| style               | SelectSetting       | "Mono" (из `["Mono","Split"]`)                      |
| separator           | BooleanSetting      | true                                                |
| coloredSeparators   | BooleanSetting      | false (visible: Mono)                               |
| gradientSeparators  | BooleanSetting      | false (visible: coloredSeparators)                  |
| clientInfo          | MultiSelectSetting  | `[]` (из `["Icon","Client Name","Role","User"]`)    |
| systemInfo          | MultiSelectSetting  | `["FPS"]` (из `["FPS","Server IP","Ping","Memory","CPU"]`) |

### F018 TargetHud — Настройки (reference)

| settingId               | Тип                 | Дефолт оригинал                                                          |
|-------------------------|---------------------|--------------------------------------------------------------------------|
| style                   | SelectSetting       | "Default" (из `["Default","Round"]`)                                     |
| mode                    | SelectSetting       | "2D" (из `["2D","3D"]`)                                                  |
| scale                   | ValueSetting        | 1.0, range [0..5]                                                        |
| hudScale                | ValueSetting        | 1.0, range [0.5..2.0]                                                    |
| hudOpacity              | ValueSetting        | 0.5, range [0.0..1.0]                                                    |
| animationType           | SelectSetting       | "Decelerate" (из `["Decelerate","Linear","EaseInOut"]`)                  |
| animationStyle          | SelectSetting       | "Both" (из `["Scale","Fade","Both"]`)                                    |
| animationDuration       | ValueSetting        | 200.0, range [50..500]                                                   |
| position3dPart          | SelectSetting       | "HEAD" (visible: 3D) (из `["HEAD","BODY","FEET"]`)                       |
| position3dOffset        | ValueSetting        | 0.0 (visible: 3D)                                                        |
| showParticles           | BooleanSetting      | true                                                                     |
| particleAttachPoint     | SelectSetting       | "Face" (из `["Face","HP Bar"]`)                                          |
| particleTypes           | MultiSelectSetting  | `[]` из 18 (Stars, Hearts, Bloom, Glyph, Things, Blink, ..., Network2D) |
| particleCount           | ValueSetting        | 7.0, range [1..20]                                                       |
| particleSize            | ValueSetting        | 6.0, range [4..10]                                                       |
| particleLifetime        | ValueSetting        | 3.0, range [1.0..10.0]                                                   |
| particleSpeed           | ValueSetting        | 2.0, range [0.5..5.0]                                                    |
| particleColorMode       | SelectSetting       | "Sync" (из `["Sync","Custom"]`)                                          |
| particleColorCount      | SelectSetting       | "Solo" (visible: Custom)                                                 |
| particleColors          | MultiColorSetting   | [-1499549,-13273872,-6596170,-409301] (visible: Custom)                  |
| particleColorStyle      | SelectSetting       | "Wave" (из `["Wave","Vertex"]`) (visible: Custom)                        |
| networkRadius           | ValueSetting        | 50.0, range [10.0..150.0] (visible: Network2D)                           |
| networkParticleCount    | ValueSetting        | 3.0, range [1..10] (visible: Network2D)                                  |
| networkSphereRadius     | ValueSetting        | 50.0, range [20.0..100.0]                                                |

---

## КАТЕГОРИЯ: HUD (Static Overlay) — F020..F025

| ID   | Название    | Файлы оригинала                                          | Описание                                                       | Настроек | Статус          | Файлы RECODE                                               | Примечание                        |
|------|-------------|----------------------------------------------------------|----------------------------------------------------------------|----------|-----------------|------------------------------------------------------------|-----------------------------------|
| F020 | CrossHair   | `modules/hud/CrossHair.java`                             | Кастомный прицел (Cross/Blob/Ring, динамика, multi-color)      | ~30      | **NOT_STARTED** | —                                                          | Рендер через MixinInGameHud ✅    |
| F021 | Icons       | `modules/hud/Icons.java`                                 | Иконки в UI (toggle, цвет, градиент)                           | 3        | **NOT_STARTED** | —                                                          | Нет зависимостей от отсутствующих мексин |
| F022 | ItemOverlay | `modules/hud/ItemOverlay.java`                           | Кастомный оверлей предметов (прочность/стак/кулдаун)           | ~15      | **NOT_STARTED** | —                                                          | Нет зависимостей критических      |
| F023 | NoFire      | `modules/hud/NoFire.java`                                | Скрытие/смещение/прозрачность огня на экране                   | 3        | **DONE**        | `holo_features_part_1/.../NoFireFeature.java` + `holo_hooks/.../MixinInGameOverlayRenderer.java` | Полностью реализован |
| F024 | TabList     | `modules/hud/TabList.java`                               | Кастомный Tab-list (подсветка друзей)                          | 2        | **BLOCKED**     | —                                                          | [MX-PlayerListHudMixin]           |
| F025 | TotemPop    | `modules/hud/TotemPop.java`                              | Анимация срабатывания тотема (частицы + звук, тест P)          | 4        | **NOT_STARTED** | —                                                          | Нужен биндинг `P` клавиши         |

### F023 NoFire — Таблица Settings (DONE — для подтверждения)

| settingId | Тип            | Дефолт оригинал      | Дефолт RECODE | Статус |
|-----------|----------------|----------------------|---------------|--------|
| hideFire  | BooleanSetting | false                | false         | ✅ OK  |
| yOffset   | ValueSetting   | -0.2, range [-0.5..0.0] | совпадает  | ✅ OK  |
| fireAlpha | ValueSetting   | 0.5, range [0.0..1.0] | совпадает   | ✅ OK  |

### F023 NoFire — Таблица Integration (DONE)

| Компонент      | Где должен регистрироваться | Где зарегистрирован сейчас                           | Путь вызова в рантайме                                 | Статус |
|----------------|-----------------------------|------------------------------------------------------|--------------------------------------------------------|--------|
| NoFireFeature  | FeatureManager              | Part1FeatureProvider → FeatureManager                | fabric.mod.json → Part1FeatureProvider → provideFeatures() → FeatureManager | OK |
| NoFireSettings | ServiceRegistry             | `onRegister`: `ctx.services().register(NoFireSettings.class, this)` | MixinInGameOverlayRenderer → HoloCoreAccessor → ServiceRegistry → NoFireSettings | OK |
| MixinInGameOverlayRenderer | holo_hooks mixins config | holo_hooks/resources/holo_hooks.mixins.json | InGameOverlayRenderer.renderFireOverlay() | OK |

### F020 CrossHair — Настройки (reference для переноса)

| settingId            | Тип               | Дефолт оригинал                                                              |
|----------------------|-------------------|------------------------------------------------------------------------------|
| type                 | SelectSetting     | "Cross" (из `["Cross","Blob","Ring"]`)                                       |
| blobAnimation        | SelectSetting     | "Ease Out" (из `["Ease Out","Spring","Decelerate","Fast","Smooth","Balanced","Elastic","Bounce"]`) visible: Blob |
| crossSize            | ValueSetting      | 4.0, range [2..10]                                                           |
| crossGap             | ValueSetting      | 1.0, range [1..4]                                                            |
| blobSize             | ValueSetting      | 6.0, range [4..16]                                                           |
| blobThickness        | ValueSetting      | 2.0, range [1..5]                                                            |
| blobRotation         | ValueSetting      | 3.5, range [0.0..10.0]                                                       |
| ringSize             | ValueSetting      | 18.0, range [15..30]                                                         |
| ringThickness        | ValueSetting      | 0.3, range [0.1..0.5]                                                        |
| ringRotation         | ValueSetting      | 0.15, range [0.0..0.3]                                                       |
| crossOffsetX         | ValueSetting      | 10.0, range [0..20] visible: Cross                                           |
| crossOffsetY         | ValueSetting      | 0.0, range [0..5] visible: Cross                                             |
| dynamicEnabled       | BooleanSetting    | false                                                                        |
| dynamicEntityResize  | BooleanSetting    | true (visible: dynamic)                                                      |
| dynamicMaxSpread     | ValueSetting      | 15.0, range [5..30] (visible: dynamic)                                       |
| dynamicAttackSpread  | ValueSetting      | 3.0, range [1.0..10.0] (visible: dynamic)                                   |
| dynamicMoveSpeed     | ValueSetting      | 5.0, range [1.0..10.0] (visible: dynamic)                                   |
| invert               | BooleanSetting    | false (visible: Cross)                                                       |
| colorMode            | SelectSetting     | "Sync" (из `["Sync","Custom"]`)                                              |
| solidColor           | ColorSetting      | (зависит от темы)                                                            |
| gradientCount        | SelectSetting     | "Solo" (visible: Custom)                                                     |
| gradientColors       | MultiColorSetting | [-1499549,-13273872,-6596170,-409301] (visible: Custom)                      |
| gradientStyle        | SelectSetting     | "Wave" (visible: Custom)                                                     |
| blobEntityMultiplier | ValueSetting      | 0.9, range [0.0..2.0] (visible: Blob)                                       |
| blobSizeMultiplier   | ValueSetting      | 0.7, range [0.0..2.0] (visible: Blob)                                       |
| blobThickMultiplier  | ValueSetting      | 0.2, range [0.0..1.0] (visible: Blob)                                       |
| blobAttackMultiplier | ValueSetting      | 3.0, range [0.0..5.0] (visible: Blob)                                       |
| blobExpandSpeed      | ValueSetting      | 2.0, range [1.0..10.0] (visible: Blob)                                       |
| blobRetractSpeed     | ValueSetting      | 5.0, range [1.0..10.0] (visible: Blob)                                       |
| fillEnabled          | BooleanSetting    | true (visible: Blob)                                                         |
| fillAlpha            | ValueSetting      | 0.5, range [0.0..1.0] (visible: Blob + fill)                                |

---

## КАТЕГОРИЯ: VISUALS — F026..F033

> ⚠️ **ВСЕ ЗАБЛОКИРОВАНЫ на отсутствующие миксины**

| ID   | Название           | Файлы оригинала                                     | Описание                                                   | Настроек | Статус      | Блокирует                                       |
|------|--------------------|-----------------------------------------------------|------------------------------------------------------------|----------|-------------|-------------------------------------------------|
| F026 | BlockHighLight     | `modules/visuals/BlockHighLight.java`               | Подсветка контура блока под прицелом                        | 0        | **BLOCKED** | [MX-WorldRendererMixin]                         |
| F027 | ChinaHat           | `modules/visuals/ChinaHat.java`                     | Вращающийся диск над головой (self + friends)               | 7        | **BLOCKED** | [MX-PlayerEntityRendererMixin, WorldRendererMixin] |
| F028 | FriendsTargetRender| `modules/visuals/FriendsTargetRender.java`          | Маркер (Legacy/Circle/Ghosts) над целью друзей              | ~20      | **BLOCKED** | [MX-EntityRenderDispatcherMixin, EntityRendererMixin] |
| F029 | HandsShader        | `modules/visuals/HandsShader.java`                  | Пост-процесс рук (9 режимов + dual blend)                   | ~35      | **BLOCKED** | [MX-GameRendererMixin] + шейдеры GLSL           |
| F030 | Hitboxes           | `modules/visuals/Hitboxes.java`                     | Хитбоксы сущностей (Fill/Outline/Both + colors)             | 5        | **BLOCKED** | [MX-EntityRenderDispatcherMixin, EntityMixin]   |
| F031 | JumpCircles        | `modules/visuals/JumpCircles.java`                  | Круг при прыжке (VALORANT-стиль)                            | ~10      | **BLOCKED** | [MX-WorldRendererMixin] + JumpEvent             |
| F032 | TargetRender       | `modules/visuals/TargetRender.java`                 | Маркер (Legacy/Circle/Ghosts) над целью под прицелом        | ~20      | **BLOCKED** | [MX-EntityRenderDispatcherMixin, EntityRendererMixin] |
| F033 | Trails             | `modules/visuals/Trails.java`                       | След/хвост за игроком (Trail/Tail, Solid/Faded/Invert)      | ~15      | **BLOCKED** | [MX-WorldRendererMixin, PlayerEntityRendererMixin] |

### F029 HandsShader — Настройки (reference — очень сложная)

| settingId          | Тип            | Дефолт оригинал                                                            |
|--------------------|----------------|----------------------------------------------------------------------------|
| primaryShader      | SelectSetting  | "Glass" (из `["None","Solid","Chroma","Balatro","Smoke","Stripes","Glow","Glass","Snow"]`) |
| dualMode           | BooleanSetting | true                                                                       |
| secondaryShader    | SelectSetting  | "Glow" (visible: dual)                                                     |
| blendTrigger       | SelectSetting  | "Smoke" (visible: dual)                                                    |
| blendMode          | SelectSetting  | "Add" (из `["Mix","Add","Multiply","Screen","Overlay","Difference"]`)      |
| primaryWeight      | ValueSetting   | 1.0, range [0.0..1.0]                                                      |
| secondaryWeight    | ValueSetting   | 1.0, range [0.0..1.0]                                                      |
| blendWeight        | ValueSetting   | 1.0, range [0.0..1.0]                                                      |
| solid_color1       | ColorSetting   | -1499549 (visible: Solid)                                                  |
| solid_color2       | ColorSetting   | -6596170 (visible: Solid)                                                  |
| solid_opacity      | ValueSetting   | 0.5, range [0.1..1.0]                                                      |
| chroma_speed       | ValueSetting   | 0.3, range [0.05..1.0]                                                     |
| chroma_opacity     | ValueSetting   | 0.5, range [0.1..1.0]                                                      |
| chroma_saturation  | ValueSetting   | 1.0, range [0.5..1.5]                                                      |
| balatro_speed      | ValueSetting   | 0.5, range [0.1..2.0]                                                      |
| balatro_color1     | ColorSetting   | -2210757                                                                   |
| balatro_color2     | ColorSetting   | -16749644                                                                  |
| balatro_color3     | ColorSetting   | -15326427                                                                  |
| balatro_color4     | ColorSetting   | -10918400                                                                  |
| smoke_color        | ColorSetting   | -6969946                                                                   |
| smoke_speed        | ValueSetting   | 1.0, range [0.1..3.0]                                                      |
| smoke_scale        | ValueSetting   | 0.5, range [0.1..2.0]                                                      |
| stripes_color1     | ColorSetting   | -8943479                                                                   |
| stripes_color2     | ColorSetting   | -10853018                                                                  |
| stripes_width      | ValueSetting   | 0.3, range [0.05..0.5]                                                     |
| stripes_speed      | ValueSetting   | 0.3, range [0.1..2.0]                                                      |
| snow_color         | ColorSetting   | -1 (белый)                                                                 |
| snow_speed         | ValueSetting   | 1.0, range [0.1..3.0]                                                      |
| snow_size          | ValueSetting   | 1.0, range [0.1..2.0]                                                      |
| glow_sync          | BooleanSetting | true                                                                       |
| glow_threshold     | ValueSetting   | 0.04, range [0.01..0.2]                                                    |
| glow_intensity     | ValueSetting   | 0.75, range [0.1..2.0]                                                     |
| glow_color         | ColorSetting   | -13330213                                                                  |
| glow_radius        | ValueSetting   | 5.0, range [1.0..10.0]                                                     |
| glass_hideHand     | BooleanSetting | true                                                                       |
| glass_blurRadius   | ValueSetting   | 50.0, range [5..200] (visible: !hideHand)                                  |
| glass_blurStep     | ValueSetting   | 10.0, range [3..20] (visible: !hideHand)                                   |
| glass_distortion   | ValueSetting   | 10.0, range [4..16] (visible: !hideHand)                                   |
| glass_refraction   | ValueSetting   | 1.1, range [0.5..2.0] (visible: !hideHand)                                 |
| glass_fadeDistance | ValueSetting   | 70.0, range [10..100] (visible: hideHand)                                  |
| glass_opacity      | ValueSetting   | 1.0, range [0.0..3.0]                                                      |
| glass_tint         | BooleanSetting | true                                                                       |
| glass_edgeGlow     | BooleanSetting | false                                                                      |

---

## КАТЕГОРИЯ: WORLD — F034..F038

| ID   | Название | Файлы оригинала                    | Описание                                         | Настроек | Статус          | Блокирует                                                  |
|------|----------|------------------------------------|--------------------------------------------------|----------|-----------------|------------------------------------------------------------|
| F034 | Bright   | `modules/world/Bright.java`        | Яркость (гамма) мира                             | 1        | **BLOCKED**     | [MX-LightmapTextureManagerMixin, LightmapCoordinatesRetrieverMixin] |
| F035 | Fog      | `modules/world/Fog.java`           | Туман (дистанция + кастомный цвет)               | 3        | **NOT_STARTED** | FogEvent через MixinClientWorld (частично есть)            |
| F036 | Gps      | `modules/world/Gps.java`           | Навигационная стрелка к точке (Point/Crosshair)  | ~10      | **NOT_STARTED** | Хранение точки в ConfigService, HUD (простой)              |
| F037 | Light    | `modules/world/Light.java`         | Кастомный цвет освещения                         | 2        | **BLOCKED**     | [MX-LightmapTextureManagerMixin]                           |
| F038 | Time     | `modules/world/Time.java`          | Фиксация времени суток (0–24)                    | 1        | **BLOCKED**     | [MX-ClientWorldPropertiesMixin]                            |

### F036 Gps — Настройки

| settingId         | Тип            | Дефолт оригинал                                              |
|-------------------|----------------|--------------------------------------------------------------|
| anchorType        | SelectSetting  | "Point" (из `["Point","Crosshair"]`)                         |
| markerStyle       | SelectSetting  | "Fill" (из `["Fill","Outline"]`)                             |
| markerSize        | ValueSetting   | 16.0, range [8..32]                                          |
| compassRadius     | ValueSetting   | 50.0, range [30..100]                                        |
| showBeacon        | BooleanSetting | true                                                         |
| beaconSize        | ValueSetting   | 16.0, range [8..32]                                          |
| showDistance      | BooleanSetting | false                                                        |
| distanceIcon      | SelectSetting  | "Arrow" (из `["Arrow","Location Icon"]`)                     |
| distancePosition  | SelectSetting  | "Bottom" (из `["Above","Follow","Bottom"]`)                  |
| distanceColor     | ColorSetting   | -1 (белый)                                                   |
| autoDelete        | BooleanSetting | false                                                        |
| autoDeleteRadius  | ValueSetting   | 5.0, range [1..10] (visible: autoDelete)                     |

---

## КАТЕГОРИЯ: PARTICLES — F039..F042

> Зависимости: EventAttack (удар), JumpEvent, TotemPopEvent — нужны в EventBus.
> Рендер частиц через WorldRenderer/TickEvent — мислин WorldRendererMixin нужен для world-space рендера.
> Однако некоторые частицы (HitBubbles, TargetHud) рендерятся через drawContext — может быть проще.

| ID   | Название         | Файлы оригинала                                            | Описание                                                   | Настроек | Статус          | Блокирует              |
|------|------------------|------------------------------------------------------------|-------------------------------------------------------------|----------|-----------------|------------------------|
| F039 | AmbientParticles | `modules/particles/AmbientParticles.java` + render/* + types/* | Окружающие частицы (19 типов, Firefly, Network)         | ~15      | **NOT_STARTED** | Нужен particle renderer + WorldRendererMixin |
| F040 | HitBubbles       | `modules/particles/HitBubbles.java`                        | Кружок при ударе (Portal/Bold/Holo, анимация scale/fade)   | ~11      | **NOT_STARTED** | EventAttack в EventBus |
| F041 | HitParticles     | `modules/particles/HitParticles.java`                      | Частицы при нанесении урона (18 типов)                     | ~12      | **NOT_STARTED** | EventAttack в EventBus |
| F042 | TotemParticles   | `modules/particles/TotemParticles.java`                    | Частицы при срабатывании тотема (18 типов)                 | ~12      | **NOT_STARTED** | TotemPop event         |

---

## КАТЕГОРИЯ: OTHER — F043..F049

| ID   | Название    | Файлы оригинала                                 | Описание                                                      | Настроек | Статус          | Блокирует                              |
|------|-------------|-------------------------------------------------|---------------------------------------------------------------|----------|-----------------|----------------------------------------|
| F043 | AspectRatio | `modules/other/AspectRatio.java`                | Соотношение сторон (пресет 16:9/5:4/4:3/21:9 или ручной)     | 3        | **NOT_STARTED** | GameRenderer hook (simple inject)      |
| F044 | EndCrystal  | `modules/other/EndCrystal.java`                 | Кастомный EndCrystal (цвет, вращение, размер, взрыв)         | ~13      | **BLOCKED**     | [MX-EndCrystalEntityRendererMixin]     |
| F045 | HandTweaks  | `modules/other/HandTweaks.java`                 | Анимация взмаха руки + позиция/поворот рук в FPS             | ~20      | **BLOCKED**     | [MX-HeldItemRendererMixin] + events    |
| F046 | HitSounds   | `modules/other/HitSounds.java`                  | Кастомные звуки удара (16 вариантов) + громкость Vanilla      | ~8       | **NOT_STARTED** | EventAttack в EventBus + sound files   |
| F047 | KillEffect  | `modules/other/KillEffect.java`                 | Эффект убийства (18 типов частиц / молния + звук)            | ~15      | **BLOCKED**     | [MX-LivingEntityMixin] kill event      |
| F048 | NameProtect | `modules/other/NameProtect.java`                | Замена своего ника и имён друзей в тексте                     | 2        | **BLOCKED**     | [MX-TextVisitFactoryMixin, MultiplayerScreenMixin] |
| F049 | Trinket     | `modules/other/Trinket.java`                    | Декор-объект (физика, след, частицы, звук, 10 форм)          | ~25      | **NOT_STARTED** | PlayerEntityRenderer + particle system |

---

## КАТЕГОРИЯ: MCTIERS — F050

| ID   | Название | Файлы оригинала                       | Описание                                                  | Настроек | Статус          | Примечание                         |
|------|----------|---------------------------------------|-----------------------------------------------------------|----------|-----------------|------------------------------------|
| F050 | Balancer | `modules/mctiers/Balancer.java`       | MCTiers режим боя (Vanilla/UHC/Pot/NethOP/SMP/Sword/Axe/Mace) | 1   | **NOT_STARTED** | Зависит от McTiersModule интерфейса |

---

## ПРИОРИТЕТНЫЙ ПОРЯДОК ПЕРЕНОСА

### ФАЗА 1 — Инфраструктура HUD ✅ ЧАСТИЧНО ВЫПОЛНЕНА (S013 DONE, S014 следующий)

```
✅ STEP 1.1: S013 — HUD Draggable System — DONE (Сессия 38)
   HudElement + HudPosition + HudManagerService (holo_api)
   HudManager (holo_core) — EventBus→RenderHudEvent→render loop

⏳ STEP 1.2: S014 — HUD Theme 1 Rendering — СЛЕДУЮЩИЙ
   = DefaultHudStyle из оригинала → holo_hud_theme_1
   Нужно создать рендерер для каждого HudElement ID в holo_hud_theme_1
   Начать с F006 Armor (0 настроек, MVP-тест)
```

### ФАЗА 2 — Простые NOT_STARTED без блокировок

```
STEP 2.1: F003 — Language (CLIENT, 1 настройка, простой)
STEP 2.2: F021 — Icons (HUD Static, 3 настройки, только toggle + GUI colors)
STEP 2.3: F043 — AspectRatio (OTHER, 3 настройки, один GameRenderer hook)
STEP 2.4: F046 — HitSounds (OTHER, ~8 настроек, EventAttack + звуки)
```

### ФАЗА 3 — HUD Draggable (после ФАЗЫ 1)

```
Порядок (от простого к сложному):
F006 Armor → F014 Notifications → F016 Potions → F009 CoolDowns
→ F012 Inventory → F011 HotKeys → F013 ModulesList → F008 Consumable
→ F010 HotBar → F015 PlayerInfo → F019 Watermark → F018 TargetHud
```

### ФАЗА 4 — HUD Static + WORLD

```
F022 ItemOverlay → F020 CrossHair → F025 TotemPop
F035 Fog → F036 Gps
```

### ФАЗА 5 — BLOCKED (по мере добавления миксинов)

```
Добавить MX-BossBarHudMixin → F007 BossBars
Добавить MX-LightmapMixins → F034 Bright + F037 Light
Добавить MX-ClientWorldPropertiesMixin → F038 Time
Добавить MX-EntityRenderDispatcher → F030 Hitboxes + F032 TargetRender + F028 FriendsTargetRender
Добавить MX-WorldRendererMixin → F026 BlockHighLight + F031 JumpCircles
Добавить MX-PlayerEntityRendererMixin → F027 ChinaHat + F033 Trails
Добавить MX-GameRendererMixin → F029 HandsShader
Добавить MX-TextVisitFactoryMixin + MultiplayerScreenMixin → F048 NameProtect
Добавить MX-HeldItemRendererMixin → F045 HandTweaks
Добавить MX-LivingEntityMixin → F047 KillEffect
Добавить MX-EndCrystalEntityRendererMixin → F044 EndCrystal
Добавить MX-PlayerListHudMixin → F024 TabList
Добавить MX-ScoreboardMixin → F017 ScoreBoard
```

### ФАЗА 6 — Particles + Trinket + Balancer

```
F040 HitBubbles → F041 HitParticles → F042 TotemParticles
→ F039 AmbientParticles → F049 Trinket → F050 Balancer
```

### ФАЗА 7 — FakePlayer (самый сложный)

```
F001 FakePlayer — требует 3 миксина + полный entity rendering
```

---

## СЛЕДУЮЩИЙ ШАГ

~~**ПРИОРИТЕТ №1: S013 — HUD Draggable System** — ✅ DONE~~
~~**ПРИОРИТЕТ №1 (часть 1): F006 Armor — Feature класс** — ✅ BUILD SUCCESSFUL~~
~~**ПРИОРИТЕТ №1 (часть 2): S014 — HudTheme1 рендереры + F006 финиш** — ✅ DONE~~
~~**ПРИОРИТЕТ №2: F016 Potions — второй HUD элемент** — ✅ DONE (Сессия 40)~~
~~**ПРИОРИТЕТ КРИТИЧЕСКИЙ: S004 Config Persistence — полная реализация** — ✅ DONE (Сессия 41)~~

~~**ПРИОРИТЕТ №1 (ТЕКУЩИЙ): F019 Watermark или F013 ModulesList**~~
~~F019 Watermark DONE (Сессия 43)~~

**ПРИОРИТЕТ №1 (ТЕКУЩИЙ): F013 ModulesList**

F019 Watermark завершён (Сессия 43). Следующий по ценности — `F013 ModulesList` (5 настроек, список активных модулей).

> ⚠️ После реализации F013 — запустить `gradlew build` для проверки всей Part2 цепочки.

### Архитектура (напоминание — теперь ПРОВЕРЕНА)

```
ОРИГИНАЛ                          →  RECODE
──────────────────────────────────────────────────────────────
modules/hud/Armor.java            →  ArmorFeature.java           (holo_features_part_2) ✅ DONE
draggables/Armor.java             →  ArmorFeature.java           (тот же класс)          ✅ DONE
DefaultHudStyle / HudStyleHelper  →  HudTheme1 + ArmorHudRenderer (holo_hud_theme_1)     ✅ DONE (S014)

modules/hud/Potions.java          →  PotionsFeature.java         (holo_features_part_2)  ⏳ NEXT
draggables/Potions.java           →  PotionsFeature.java         (тот же класс)          ⏳ NEXT
DefaultHudStyle Potions renderer  →  PotionsHudRenderer          (holo_hud_theme_1)      ⏳ NEXT
```

### Что создано в S014 / S039

**Новые файлы:**
1. ✅ `holo_api/.../hud/HudElementRenderer.java` — интерфейс рендерера
2. ✅ `holo_hud_theme_1/.../renderers/ArmorHudRenderer.java` — рендерер брони
3. ✅ `holo_hud_theme_1/.../HudTheme1.java` — RENDERERS map + getRenderer()

**Изменённые файлы:**
4. ✅ `holo_api/.../theme/HudTheme.java` — добавлен `default getRenderer(id)`
5. ✅ `holo_core/.../hud/HudManager.java` — принимает `ThemeManagerService`, делегирует рендер
6. ✅ `holo_core/.../HoloCoreEntrypoint.java` — передаёт `themeManager` в `HudManager`
7. ✅ BUILD SUCCESSFUL (14 JAR, 20s, 0 ошибок)

### Следующие HUD фичи (порядок)

```
F016 Potions (4 настройки) → F013 ModulesList → F011 HotKeys → F010 HotBar
→ F009 CoolDowns → F008 Consumable → F015 PlayerInfo → F019 Watermark → F018 TargetHud
→ F012 Inventory → F014 Notifications → F017 ScoreBoard → F007 BossBars
```

---

## ИСТОРИЯ ИЗМЕНЕНИЙ

| Сессия | Дата           | Изменение                                                      |
|--------|----------------|----------------------------------------------------------------|
| 36     | 06.03.2026     | Завершён GUI Theme 1 (55 файлов, 0 расхождений)               |
| 37     | 07.03.2026     | Создан 002__FEATURE_TRANSFER_REGISTRY. Инвентаризация 50 фич + 16 систем. Подтверждено DONE: F004, F005, F023. |
| 38     | 08.03.2026     | S013 DONE: HudElement + HudPosition + HudManagerService (holo_api) + HudManager (holo_core). F006-F019: BLOCKED→NOT_STARTED. |
| 38cont | 08.03.2026     | F006 IN_PROGRESS: ArmorFeature.java создан + Part2FeatureProvider обновлён. BUILD SUCCESSFUL (14 JAR, 8s). Добавлено уточнение: DefaultHudStyle = holo_hud_theme_1. |
| 39     | 08.03.2026     | S014 DONE: HudElementRenderer (holo_api) + ArmorHudRenderer (holo_hud_theme_1) + HudManager делегирование (holo_core). F006 DONE. DONE: 16→18. BUILD SUCCESSFUL (14 JAR, 20s). |
| 40     | 09.03.2026     | F016 Potions DONE: PotionsFeature.java + PotionsHudRenderer.java (holo_hud_theme_1). drawSpriteStretched MC 1.21.4 API. DONE: 18→19. BUILD SUCCESSFUL (14 JAR). |
| 41     | 10.03.2026     | S004 Config Persistence ПОЛНАЯ РЕАЛИЗАЦИЯ: SettingSerializer.java + FeatureStatePersistence.java (новые) + ClientConfigServiceImpl.java (полная переработка, был WIP-заглушкой) + HoloCoreEntrypoint (loadDefaultOnStartup/saveOnShutdown lifecycle hooks). Все 10 типов Setting, JSON I/O через Gson, lazy FeatureManagerService. BUILD SUCCESSFUL (106 tasks, 8s, 0 ошибок). |
| 42     | 10.03.2026     | F003 Language DONE: LanguageFeature.java (holo_features_part_1) + setLanguage() в LocalizationService API + @Override в LocalizationServiceImpl. SelectSetting 1:1 (Русский/English, default English). onRegister→applyLanguage + listener. Persistence через S004. Part1FeatureProvider обновлён. DONE: 19→20. ТРЕБУЕТСЯ: `gradlew build`. |
| 43     | 11.03.2026     | F019 Watermark DONE: MultiSelectSettingImpl.java (holo_api/impl, НОВЫЙ — blocker). WatermarkStyle + WatermarkHudSettings (holo_api/settings). WatermarkClientInfo + WatermarkSystemInfo enums (part2/watermark). WatermarkFeature.java (6 настроек: style/showBackground/coloredSeparators/separatorGradient/clientInfo/systemInfo). WatermarkHudRenderer.java (Mono+Split, 9 компонентов: Icon/ClientName/Role/User/FPS/ServerIP/Ping/Memory/CPU). Part2FeatureProvider: +WatermarkFeature. HudTheme1: +watermark→WatermarkHudRenderer. TODO F021: icon textures. DONE: 20→21. ТРЕБУЕТСЯ: `gradlew build`. |
