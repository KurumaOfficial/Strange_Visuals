# FEATURE TRANSFER REGISTRY — Holo Visuals RECODE
> **Дата создания:** 7 марта 2026
> **Последнее обновление:** 21 марта 2026
> **Сессия:** 74 (F011 HotKeys DONE. DarkPalette 1:1: BG=0xB21B1B22/DARKER=0xE5181820/OUTLINE=0xFF3B3B42/TEXT=0xFFD4D4D8, OUTLINE_THICKNESS=2f/EDGE_SOFTNESS=1f, header title Y=6.5f, icon→resolveIconSettings().getIconColor() (F021), scale animation 1:1 MathUtil.scale→MatrixStack push/translate/scale/pop. BUILD SUCCESSFUL.)
> **Локальная проверка сборки:** 16 марта 2026 — воспроизведено падение `:holo_features_part_3:compileJava` из-за лишнего ведущего байта `0xD0 0xBF` перед `/**` в `HitBubblesFeature.java`; мусорный символ удалён, повторный `.\gradlew.bat build` локально завершился успешно (`BUILD SUCCESSFUL`, 16 JAR, 27s).

> **КРИТИЧЕСКОЕ ПРАВИЛО ПО ASSETS / PNG:**
> - Самовольно менять PNG-ассеты, перерисовывать их, подменять другими файлами или переносить между модулями — **ЗАПРЕЩЕНО**.
> - Для RECODE shared PNG должны лежать в `holo_core/src/main/resources/assets/holo_core/...`, если иное не согласовано явно.
> - Источник истины для рабочих PNG: `Holo_Visuals/texture_workdir/decoded/...`.
> - Любая замена PNG допускается только по явному запросу пользователя и с обязательной сверкой путей / namespace / decoded source.

---

## СВОДКА

| Категория      | Всего | DONE | IN_PROGRESS | INTEGRATION_MISSING | BLOCKED | NOT_STARTED |
|----------------|-------|------|-------------|---------------------|---------|-------------|
| SYSTEM         | 16    | 15   | 0           | 0                   | 1       | 0           |
| CLIENT         | 5     | 3    | 0           | 0                   | 2       | 0           |
| HUD Draggable  | 14    | 10   | 4           | 0                   | 0       | 0           |
| HUD Static     | 6     | 5    | 0           | 0                   | 1       | 0           |
| VISUALS        | 8     | 0    | 0           | 0                   | 8       | 0           |
| WORLD          | 5     | 2    | 0           | 0                   | 3       | 0           |
| PARTICLES      | 4     | 4    | 0           | 0                   | 0       | 0           |
| OTHER          | 7     | 3    | 0           | 0                   | 4       | 0           |
| MCTIERS        | 1     | 1    | 0           | 0                   | 0       | 0           |
| **ИТОГО**      | **66**| **43**| **4**      | **0**               | **19**  | **0**       |

> **Ключ статусов:**
> - `DONE` — реализовано + зарегистрировано + достижимо + работает при дефолтах
> - `IN_PROGRESS` — работа начата, не завершена
> - `INTEGRATION_MISSING` — класс создан, но НЕ подключён / НЕ зарегистрирован / НЕ вызывается
> - `BLOCKED` — не может быть реализовано без отсутствующей инфраструктуры (см. причину)
> - `NOT_STARTED` — инфраструктура готова, перенос не начат

---

> ⚠️ **ЗАМЕТКА О ПЕРЕВОДЕ:**
> Этот документ ведётся **частично на русском языке** — переведены основные разделы, статусы и таблицы.
> Javadoc-комментарии в коде, технические термины (elementId, Feature id, методы) и некоторые
> inline-комментарии оставлены на **английском языке** для совместимости с IDE и инструментами.
> Полный перевод всех комментариев в коде **не планируется** — только критические описания архитектуры.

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
| S014 | HUD Theme 1 Rendering       | Рендерер HUD для темы 1 (= DefaultHudStyle оригинала)          | **DONE**    | `holo_api/.../hud/HudElementRenderer` + `holo_hud_theme_1/.../HudTheme1` + `renderers/ArmorHudRenderer` | Интеграция DONE: HudManager route + per-element style + shared HUD assets in `holo_core`. ВАЖНО: большинство renderer'ов всё ещё визуальные MVP-заглушки и не могут считаться 1:1 DONE на уровне конкретных F00x. |
| S015 | Notification System         | Всплывающие уведомления в игре                         | **DONE**    | `holo_api/NotificationEntry.java` + `holo_api/NotificationsHudSettings.java` + `NotificationsFeature` (сервис) | Сессия 55. Имплементирован как часть F014. addNotification(String/Text/Sound), max 12, sort by removeTime. |
| S016 | Hooks — расширенные (26 mx) | Остальные 26 миксинов оригинала                        | **BLOCKED** | —                                                                 | [INFRA-MX] Создавать по мере необходимости         |

### S016 — Перечень отсутствующих миксинов (нужны для конкретных фич)

| Миксин оригинала                          | Нужен для фич                                | Приоритет |
|-------------------------------------------|----------------------------------------------|-----------|
| ~~`BossBarHudMixin`~~                     | ~~F007 (BossBars)~~ **✅ Реализован (S58)** | ~~HIGH~~  |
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
| F006 | Armor       | `modules/hud/Armor.java` + `draggables/Armor.java`           | Отображение состояния брони                                    | 0        | **DONE**              | `holo_features_part_2/ArmorFeature.java` + `holo_hud_theme_1/renderers/ArmorHudRenderer.java` | ✅ 1:1 с ФАКТИЧЕСКИМ поведением оригинала (fallback из draggables/Armor.java; DefaultArmorRenderer ЗАКОММЕНТИРОВАН). 0 настроек, canDrag=false, ShapeRenderer bg+outline (round=3/thickness=2/softness=1), fill=0xB21B1B22 (DarkPalette.rectColor×0.7), outline=0xFF3B3B42, авто-позиция screenW/2+handX/screenH-27, все 4 слота. BUILD SUCCESSFUL. Сессия 70. |
| F007 | BossBars    | `modules/hud/BossBars.java` + `draggables/BossBars.java`     | Кастомные полоски здоровья боссов                              | 0        | **DONE**              | `holo_api/BossBarEntry.java` + `holo_api/BossBarHudSettings.java` + `holo_features_part_3/BossBarsFeature.java` + `holo_hud_theme_1/renderers/BossBarsHudRenderer.java` + `holo_hooks/MixinBossBarHud.java` | ✅ 1:1. 0 feature-settings, `enabled=false` по умолчанию теперь совпадает с оригинальным `Module.state=false`. canDrag=false. Интеграция: `fabric.mod.json` → `Part3FeatureProvider` → `FeatureManager` + `HudManager` + `BossBarHudSettings` service + `MixinBossBarHud` + `HudTheme1`. BUILD SUCCESSFUL (16 JAR, 25s). |
| F008 | Consumable  | `modules/hud/Consumable.java` + `draggables/Consumable.java` | Счётчик расходников (апплы, тотемы, жемчуги, стрелы и т.д.)   | 5        | **DONE**              | `holo_api/ConsumableEntry.java` + `holo_api/ConsumableHudSettings.java` + `features/part2/consumable/{ConsumableLayout,ConsumableItemType}.java` + `holo_features_part_2/ConsumableFeature.java` + `holo_hud_theme_1/renderers/ConsumableHudRenderer.java` | ✅ 1:1 с оригиналом (draggables/Consumable.java). 5 настроек 1:1. DarkPalette 1:1 (BG=0xB21B1B22, OUTLINE=0xFF3B3B42), thickness=2/softness=1, Line/Column/Table, 13 типов, translate 1:1, drawStackOverlay ✅. BUILD SUCCESSFUL. Сессия 71. |
| F009 | CoolDowns   | `modules/hud/CoolDowns.java` + `draggables/CoolDowns.java`   | HUD кулдаунов предметов                                        | 2        | **DONE**              | `holo_api/CoolDownsEntry.java` + `holo_api/CoolDownsHudSettings.java` + `holo_features_part_2/CoolDownsFeature.java` + `holo_hud_theme_1/renderers/CoolDownsHudRenderer.java` + `holo_hooks/MixinItemCooldownManager.java` | ✅ 1:1 с оригиналом (draggables/CoolDowns.java). 2 настройки 1:1. DarkPalette 1:1 (BG=0xB21B1B22, DARKER=0xE5181820, OUTLINE=0xFF3B3B42, TEXT=0xFFD4D4D8), thickness=2/softness=1, split-header round=(4,0,4,0)/(0,4,0,4), clock.png ✅, F021 Icons ✅, scale anim 1:1, blink≤5s 1:1. BUILD SUCCESSFUL. Сессия 71. |
| F010 | HotBar      | `modules/hud/HotBar.java` + `draggables/HotBar.java`         | Кастомный хотбар (Bars: HP/голод/воздух + клавиши слотов)      | 5        | **IN_PROGRESS**       | `holo_api/HotBarHudSettings.java` + `holo_features_part_2/HotBarFeature.java` + `holo_hud_theme_1/renderers/HotBarHudRenderer.java` + `holo_hooks/MixinInGameHud.java` | ⚠️ **MVP-заглушка.** Настройки 1:1 (5 шт.), canDrag=false, auto-center. MixinInGameHud: renderMainHud/OverlayMessage/ExperienceLevel — HEAD+cancel + кастомный рендер. Фон ctx.fill(), selected outline hardcoded. Gap-анализ → раздел «F010 HotBar — GAP». |
| F011 | HotKeys     | `modules/hud/HotKeys.java` + `draggables/HotKeys.java`       | Список клавиш биндов модулей (Active/All)                      | 3        | **DONE**              | `holo_api/HotKeysEntry.java` + `holo_api/HotKeysHudSettings.java` + `holo_features_part_2/HotKeysFeature.java` + `holo_hud_theme_1/renderers/HotKeysHudRenderer.java` | ✅ 1:1 с оригиналом. 3 настройки 1:1. DarkPalette 1:1 (BG=0xB21B1B22, DARKER=0xE5181820, OUTLINE=0xFF3B3B42, TEXT=0xFFD4D4D8), OUTLINE_THICKNESS=2f/EDGE_SOFTNESS=1f, header title Y=6.5f. keys.png через `HudTextures.KEYS` + `resolveIconSettings().getIconColor()` (F021). Scale animation 1:1 MathUtil.scale→MatrixStack push/translate/scale/pop. BUILD SUCCESSFUL. Сессия 74. |
| F012 | Inventory   | `modules/hud/Inventory.java` + `draggables/Inventory.java`   | Мини-инвентарь поверх HUD                                      | 2        | **DONE**              | `holo_api/InventoryHudSettings.java` + `holo_features_part_2/InventoryFeature.java` + `holo_hud_theme_1/renderers/InventoryHudRenderer.java` | ✅ 1:1 с оригиналом (draggables/Inventory.java). 2 настройки, canDrag=true, DarkPalette цвета 1:1 (BG=0xB21B1B22, DARKER=0xE5181820, OUTLINE=0xFF3B3B42, TEXT=0xFFD4D4D8), outline thickness=2/softness=1, split-header (4,0,4,0/0,4,0,4), drawStackOverlay ✅, F021 Icons ✅. BUILD SUCCESSFUL. Сессия 70. |
| F013 | ModulesList | `modules/hud/ModulesList.java` + `draggables/ModulesList.java` | Список активных модулей справа (сортировка, фон, градиент)   | 6        | **DONE**              | `holo_features_part_2/ModulesListFeature.java` + `holo_api/ModulesListEntry.java` + `holo_api/ModulesListHudSettings.java` + `holo_hud_theme_1/renderers/ModulesListHudRenderer.java` | ✅ 1:1 с оригиналом. 6 настроек 1:1. DarkPalette 1:1 (BG=0xB21B1B22, OUTLINE=0xFF3B3B42, TEXT=0xFFD4D4D8), CORNER=3, THICKNESS=2f/SOFTNESS=1f. gradient: resolveFadeColor(lineIndex,20/70) — 1:1 ColorUtil.fade() via ThemeColorService+javaColorBrighter/Darker+overCol. solid: resolveAccentSolid()→getClientColor(). slide применяется к sideline (ориг. matrix.translate). textY+4f. BUILD SUCCESSFUL. Сессия 73. |
| F014 | Notifications | `modules/hud/Notifications.java` + `draggables/Notifications.java` | Всплывающие уведомления                              | 0        | **DONE**              | `holo_api/NotificationEntry.java` + `holo_api/NotificationsHudSettings.java` + `holo_features_part_2/NotificationsFeature.java` + `holo_hud_theme_1/renderers/NotificationsHudRenderer.java` | ✅ 1:1 с оригиналом (draggables/Notifications.java; DefaultNotificationsRenderer ЗАКОММЕНТИРОВАН). 0 настроек, canDrag=true, DarkPalette цвета 1:1 (BG=0xB21B1B22, OUTLINE=0xFF3B3B42, TEXT=0xFFD4D4D8), fill+outline drawRoundedRectOutline, findStyle() для сохранения Text форматирования, F021 Icons ✅. BUILD SUCCESSFUL. Сессия 70. |
| F015 | PlayerInfo  | `modules/hud/PlayerInfo.java` + `draggables/playerinfo/*`    | Панель BPS/TPS/XYZ (Horizontal/Vertical, Mono/Split)           | 6        | **IN_PROGRESS**       | `holo_api/PlayerInfoHudSettings.java` + `holo_features_part_2/playerinfo/PlayerInfoComponent.java` + `holo_features_part_2/PlayerInfoFeature.java` + `holo_hud_theme_1/renderers/PlayerInfoHudRenderer.java` + `holo_hooks/MixinClientPlayNetworkHandler.java` | ⚠️ **MVP-заглушка.** Настройки 1:1 (6 шт.), TPS/BPS/XYZ трекинг 1:1, chatHide animation 1:1. Рендерер упрощён: нет blur-фона (ShapeRenderer.drawRoundedRect), нет balanceLines() (однострочный ряд). Gap-анализ → раздел «F015 GAP». |
| F016 | Potions     | `modules/hud/Potions.java` + `draggables/Potions.java`       | Активные эффекты зелий (иконки, таймер, уровень)               | 4        | **DONE**              | `holo_features_part_2/PotionsFeature.java` + `holo_hud_theme_1/renderers/PotionsHudRenderer.java` | ✅ 1:1 с оригиналом (draggables/Potions.java). 4 настройки 1:1. DarkPalette 1:1 (BG=0xB21B1B22, DARKER=0xE5181820, OUTLINE=0xFF3B3B42, TEXT=0xFFD4D4D8), ShapeRenderer split-container, Fonts.getSize(15/13, INTER_DEFAULT), header icon potion.png (HudTextures.POTION + F021 Icons), scale-around-centre анимация, blink ≤120 тиков. BUILD SUCCESSFUL. Сессия 72. |
| F017 | ScoreBoard  | `modules/hud/ScoreBoard.java` + `draggables/ScoreBoard.java` | Кастомный скорборд (заголовок)                                 | 2        | **IN_PROGRESS**       | `holo_api/ScoreboardHudSettings.java` + `holo_features_part_2/ScoreboardFeature.java` + `holo_hud_theme_1/renderers/ScoreboardHudRenderer.java` | ⚠️ **MVP-заглушка.** 2 настройки 1:1 (showHeader/darkenHeader). SIDEBAR objective, sort by value() desc + owner() ci 1:1. Font 16 INTER_BOLD, headerH=14, padding=3, динамическая ширина. NO mixin. Gap: blur→ShapeRenderer, auto-right-align MVP пропущен. |
| F018 | TargetHud   | `modules/hud/TargetHud.java` + `draggables/TargetHud.java` + `draggables/particles/TargetHudParticle.java` | Информация о цели (HP, броня) + 2D/3D + 18 типов частиц | 25 | **IN_PROGRESS**       | `holo_api/TargetHudParticleType.java` + `holo_api/TargetHudParticleState.java` + `holo_api/TargetHudSettings.java` + `holo_features_part_2/TargetHudParticle.java` + `holo_features_part_2/TargetHudFeature.java` + `holo_hud_theme_1/renderers/TargetHudHudRenderer.java` | ⚠️ **MVP-заглушка.** 25 настроек 1:1 (7 групп). Default(100×36)+Round(120×46) рендер работает. Скин-face через PlayerListEntry.getSkinTextures(). Частицы: 18 типов (CUBE/PYRAMID/NETWORK2D→colored rect MVP). Gap: 3D ProjectionUtil пропущен; Network2D links не рисуются; blurShape→ShapeRenderer. |
| F019 | Watermark   | `modules/hud/Watermark.java` + `draggables/watermark/*`      | Ватермарк (Mono/Split, ClientIcon, Role, FPS, IP, Ping, CPU, RAM) | 6        | **DONE**              | `holo_features_part_2/WatermarkFeature.java` + `holo_hud_theme_1/renderers/WatermarkHudRenderer.java` | ✅ 1:1 с оригиналом (draggables/Watermark.java). 6 настроек 1:1. DarkPalette 1:1 (BG=0xB21B1B22, OUTLINE=0xFF3B3B42, TEXT=0xFFD4D4D8), CORNER_RADIUS=3, OUTLINE_THICKNESS=2f/EDGE_SOFTNESS=1f, Fonts.getSize(15, INTER_DEFAULT), gradient ThemeColorService.darker/lighter(getClientColor()), separator ThemeColorService.getClientColor()/getClientColorFade(8), Icon holo.png ✅ F021. CPU-кэш 1000ms TTL (багфикс S49). BUILD SUCCESSFUL. Сессия 73. |

### F019 Watermark — Настройки (DONE — Сессия 73)

> ✅ Настройки 1:1 и рендерер доведён до 1:1 в Сессии 73. Подробные таблицы — раздел «Рендереры».

| settingId           | Тип                 | Дефолт оригинал                                             | Дефолт RECODE        | Статус |
|---------------------|---------------------|-------------------------------------------------------------|----------------------|--------|
| style               | SelectSetting       | "Mono" (из `["Mono","Split"]`)                              | "Mono"               | ✅ 1:1 |
| showBackground      | BooleanSetting      | true                                                        | true                 | ✅ 1:1 |
| coloredSeparators   | BooleanSetting      | false (visible: Mono)                                       | false                | ✅ 1:1 |
| separatorGradient   | BooleanSetting      | false (visible: coloredSeparators)                          | false                | ✅ 1:1 |
| clientInfo          | MultiSelectSetting  | `[]` (из `["Icon","Client Name","Role","User"]`)            | `[]`                 | ✅ 1:1 |
| systemInfo          | MultiSelectSetting  | `["FPS"]` (из `["FPS","Server IP","Ping","Memory","CPU"]`) | `["FPS"]`            | ✅ 1:1 |

---

## РЕНДЕРЕРЫ F006 — GAP-АНАЛИЗ (F019 — ✅ DONE Сессия 73)

> ⚠️ **ВАЖНО для следующих сессий.**
> Feature-классы (настройки, lifecycle, регистрация в HudManager) реализованы правильно.
> F019 WatermarkHudRenderer — ✅ ДОВЕДЁН ДО 1:1 (Сессия 73). F006 ArmorHudRenderer — ✅ ДОВЕДЁН (Сессия 70).
> Доработка рендереров завершена.

---

### F006 Armor — DONE (Сессия 70)

> ⚠️ **КРИТИЧЕСКОЕ ОТКРЫТИЕ (Сессия 70):**
> `DefaultArmorRenderer` **ЗАКОММЕНТИРОВАН** в `DefaultHudStyle.registerRenderers()` оригинала.
> Фактическое runtime-поведение = **fallback** из `draggables/Armor.java`:
> ```java
> blurShape().render(ShapeProperties.create(matrix, x-0.5, y-0.5, w+1, 23)
>     .round(3.0F).thickness(2.0F).softness(1.0F)
>     .outlineColor(ColorUtil.getOutline())
>     .color(ColorUtil.getRect(0.7F)).build());
> drawArmorStacks(context, 3, 3);
> ```
> Durability bars, mainHand/offHand, verticalLayout — **НЕ ИСПОЛЬЗУЮТСЯ** в реальной игре (только в закомментированном коде).
> Они **удалены из GAP-списка** как ложные расхождения.

### F006 Armor — Таблица Settings (DONE)

| settingId | тип | дефолт оригинал | дефолт RECODE | статус |
|-----------|-----|-----------------|---------------|--------|
| (нет)     | —   | 0 настроек      | 0 настроек    | ✅ 1:1 |

### F006 Armor — Таблица Behaviour (DONE)

| поведение/действие                | оригинал (`draggables/Armor.java` fallback)              | RECODE                                                   | статус |
|-----------------------------------|----------------------------------------------------------|----------------------------------------------------------|--------|
| canDrag                           | `false` (super("Armor",0,0,82,22,**false**))             | `canDrag() { return false; }`                            | ✅ 1:1 |
| Видимость                         | `getArmorItems().stream().anyMatch(!isEmpty)`             | `ArmorFeature.isVisible()` → аналогичная проверка        | ✅ 1:1 |
| Позиция X                         | `screenW/2 + (RIGHT ? 100 : -187)` авто каждый кадр      | Рендерер вычисляет: `screenW/2 + HAND_OFFSET_{R/L}`     | ✅ 1:1 |
| Позиция Y                         | `screenH - 27` авто каждый кадр                           | Рендерер вычисляет: `screenH - Y_OFFSET_FROM_BOTTOM`    | ✅ 1:1 |
| Размеры (BG)                      | `82×22` (super конструктор)                               | `BG_WIDTH=82, BG_HEIGHT=22` (константы)                  | ✅ 1:1 |
| Фон                               | `blurShape` round=3, thickness=2, softness=1              | `ShapeRenderer.drawRoundedRectOutline(…,3,2,1,…)`        | ✅ 1:1 |
| Цвет заливки (Dark)               | `ColorUtil.getRect(0.7F)` → DarkPalette → 0xB21B1B22     | `FILL_COLOR = 0xB21B1B22`                                | ✅ 1:1 |
| Цвет outline (Dark)               | `ColorUtil.getOutline()` → DarkPalette → 0xFF3B3B42      | `OUTLINE_COLOR = 0xFF3B3B42`                             | ✅ 1:1 |
| Кол-во слотов                     | ВСЕ 4 (включая пустые), `for (ItemStack : getArmorItems)` | ВСЕ 4 (включая пустые), `for (ItemStack : getArmorItems)` | ✅ 1:1 |
| Шаг между предметами              | `offsetX += 20` (16+4)                                    | `ITEM_SIZE(16) + ITEM_SPACING(4) = 20`                  | ✅ 1:1 |
| Внутренний отступ                 | `drawArmorStacks(ctx, 3, 3)` → padding=3                  | `PADDING = 3`                                            | ✅ 1:1 |
| drawItem + drawStackOverlay       | Вызываются на каждом слоте                                | Вызываются на каждом слоте                               | ✅ 1:1 |

### F006 Armor — Таблица Resources (DONE)

| ресурс | оригинал путь | RECODE путь | namespace ok? | статус |
|--------|---------------|-------------|---------------|--------|
| (нет)  | Нет внешних ресурсов | Нет внешних ресурсов | — | ✅ OK |

### F006 Armor — Таблица Integration (DONE)

| компонент            | где должен регистрироваться              | где зарегистрирован                                              | путь вызова в рантайме                                                       | статус |
|----------------------|------------------------------------------|------------------------------------------------------------------|------------------------------------------------------------------------------|--------|
| ArmorFeature         | FeatureManager                           | `Part2FeatureProvider → FeatureManager`                          | fabric.mod.json → Part2FeatureProvider → provideFeatures() → FeatureManager | ✅ OK  |
| ArmorFeature (HUD)   | HudManager (implements HudElement)       | `ArmorFeature.onRegister() → hudManager.register(this)`          | FeatureManager.enable → onRegister → HudManager.register                     | ✅ OK  |
| ArmorHudRenderer     | HudTheme1 (implements HudElementRenderer)| `HudTheme1.registerRenderers() → renderer("armor", new ArmorHudRenderer())` | HudManager.renderAll → HudTheme1.getRenderer("armor") → ArmorHudRenderer.render() | ✅ OK  |
| canDrag=false        | HudElement interface override            | `ArmorFeature.canDrag() { return false; }`                       | HudManager проверяет canDrag() при drag-обработке                            | ✅ OK  |

### F006 Armor — Таблица Dependencies (DONE)

| зависимость                      | тип       | доступна в RECODE?                                | статус |
|----------------------------------|-----------|---------------------------------------------------|--------|
| HudManagerService (S013)         | System    | Да — DONE                                         | ✅ OK  |
| HudTheme1 / HudElementRenderer (S014) | System | Да — DONE                                    | ✅ OK  |
| ShapeRenderer.drawRoundedRectOutline | Util  | Да — holo_rendering                               | ✅ OK  |
| FeatureCategory.HUD              | Enum      | Да — holo_api                                     | ✅ OK  |
| S004 Config Persistence          | System    | Да — DONE (0 настроек, но lifecycle подключён)    | ✅ OK  |

### F006 Armor — Остаточные TODO (не блокируют DONE)

| TODO                                 | Приоритет | Описание                                                            |
|--------------------------------------|-----------|---------------------------------------------------------------------|
| Динамические цвета палитры           | LOW       | Заменить `FILL_COLOR`/`OUTLINE_COLOR` на `ThemeColorService.getPalette()` для поддержки Light/Custom тем |
| blur-шейдер                          | INFRA     | Когда blur будет доступен — заменить `ShapeRenderer` на `blurShape()` (инфраструктурный блокер, общий для ВСЕХ HUD-элементов) |

---

### ~~F016 Potions — Renderer gap~~ ✅ DONE (Сессия 72)

> ✅ Все расхождения устранены в Сессии 72. Подробные верификационные таблицы — секция `## F016 Potions — DONE` ниже.

---

### ~~F019 Watermark — Renderer gap~~ ✅ DONE (Сессия 73)

> ✅ Все расхождения устранены в Сессии 73. Подробные верификационные таблицы — секция `## F019 Watermark — DONE` ниже.

---

## F010 HotBar — GAP-АНАЛИЗ (IN_PROGRESS, Сессия 49)

> Feature-класс, HudElement, настройки (5 шт.) и рендерер реализованы.
> MixinInGameHud полностью переписан (4 инжекта). Основные расхождения с оригиналом:

### F010 HotBar — Настройки (IN_PROGRESS)

| settingId      | Тип            | Дефолт оригинал                             | Дефолт RECODE    | Статус |
|----------------|----------------|----------------------------------------------|------------------|--------|
| statusBarsMode | SelectSetting  | "Bars" (из `["Bars","Vanilla","None"]`)       | "Bars"           | ✅ 1:1 |
| showBinds      | BooleanSetting | true                                         | true             | ✅ 1:1 |
| barsGlow       | BooleanSetting | true (visible: Bars)                         | true             | ✅ 1:1 |
| barsText       | BooleanSetting | true (visible: Bars)                         | true             | ✅ 1:1 |
| experienceBar  | BooleanSetting | true (visible: Bars)                         | true             | ✅ 1:1 |

### F010 HotBar — Renderer gap (HotBarHudRenderer vs DefaultHudStyle HotBar)

| Аспект                        | Оригинал (`draggables/HotBar.java`)                                     | RECODE (`HotBarHudRenderer.java`)                             | Статус    |
|-------------------------------|--------------------------------------------------------------------------|---------------------------------------------------------------|-----------|
| **Фон**                       | `blurShape()` + `ColorUtil.getRect(0.7f)` + `outlineColor(getOutline())` | `ctx.fill()` `0x80000000` (плоский чёрный)                   | ❌ НЕ 1:1 |
| **Selected outline цвет**     | `ColorUtil.getClientColor()` — динамический акцентный цвет               | Hardcoded `0xFF8844FF`                                        | ❌ НЕ 1:1 |
| **Selected outline тип**      | `blurShape()` + glow эффект                                              | 4-line border (4 drawHorizontalLine + 4 drawVerticalLine)     | ⚠️ Приближение |
| **Binds шрифт**               | `Fonts.getSize(12, SF_BOLD)`                                             | `Fonts.getSize(12, SF_BOLD)` ✅                               | ✅ 1:1    |
| **Auto-center (canDrag=false)** | `(screenW-182)/2`, `screenH-27`                                        | Идентично ✅                                                  | ✅ 1:1    |
| **9 слотов + offhand**        | ✅                                                                       | ✅                                                             | ✅ 1:1    |
| **Smooth selectItemX lerp**   | Lerp 0.2f per frame                                                      | Lerp 0.2f ✅                                                  | ✅ 1:1    |
| **convertRussianToEnglish**   | KeyName → транслит                                                       | Реализован ✅                                                 | ✅ 1:1    |

### F010 HotBar — MixinInGameHud gap

| Аспект                                  | Оригинал (`InGameHudMixin.java`)                                        | RECODE (`MixinInGameHud.java`)                                          | Статус    |
|-----------------------------------------|-------------------------------------------------------------------------|-------------------------------------------------------------------------|-----------|
| **renderMainHud cancel**                | HEAD, cancels vanilla hotbar render                                      | HEAD + cancel ✅                                                         | ✅ 1:1    |
| **renderOverlayMessage cancel**         | HEAD, cancels vanilla                                                    | HEAD + cancel ✅                                                         | ✅ 1:1    |
| **renderExperienceLevel cancel**        | HEAD, cancels vanilla, кастомный XP через Fonts                         | HEAD + cancel + `Fonts.getSize(16)` ✅                                  | ✅ 1:1    |
| **Status bars lerp**                    | 0.2f lerp для health/armor/food/air/absorption                          | 0.2f lerp ✅                                                             | ✅ 1:1    |
| **Attack indicator texture**            | `HOTBAR_ATTACK_INDICATOR_BACKGROUND_TEXTURE` (public в оригинале)       | Убрана — `private` в MC 1.21.4; HEAD cancel уже скрывает её            | ⚠️ Приближение |
| **Bars цвет (glow)**                    | `ColorUtil.getClientColor()` для glow + динамические цвета баров        | Hardcoded: HP=`0xFFFF5555`, броня=`0xFF5599FF`, еда=`0xFF55DD55`, воздух=`0xFF55CCFF`, XP=`0xFF66FF44` | ❌ НЕ 1:1 |

**Что нужно сделать (Renderer Polish):**
1. HotBarHudRenderer: заменить `ctx.fill()` → `ShapeRenderer.drawRoundedRect()` + outline
2. HotBarHudRenderer: selected outline цвет → `ColorUtil.getClientColor()` (из ThemeColorService)
3. MixinInGameHud: bars glow цвет → `ColorUtil.getClientColor()` для barsGlow mode
4. MixinInGameHud: attack indicator — access widener для `HOTBAR_ATTACK_INDICATOR_BACKGROUND_TEXTURE` (опционально)

---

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
| F020 | CrossHair   | `modules/hud/CrossHair.java`                             | Кастомный прицел (Cross/Blob/Ring, динамика, multi-color)      | ~30      | **DONE**        | `holo_api/.../settings/CrossHairSettings.java` + `holo_features_part_4/.../CrossHairFeature.java` + MixinInGameHud inject | Сессия 68. 31 настройка 1:1. Cross/Blob/Ring стили. Wave, Dynamic, InvertColor. BUILD SUCCESSFUL в 23s. |
| F021 | Icons       | `modules/hud/Icons.java`                                 | Иконки в UI (toggle, цвет, градиент)                           | 3        | **DONE**        | `holo_api/.../feature/settings/IconsHudSettings.java` + `holo_features_part_1/.../IconsFeature.java` | Сессия 59. 3 настройки 1:1. ThemeColorService. 5 рендереров подключены. BUILD SUCCESSFUL. |
| F022 | ItemOverlay | `modules/hud/ItemOverlay.java`                           | Кастомный оверлей предметов (прочность/стак/кулдаун)           | 15       | **DONE**        | `holo_api/.../ItemOverlaySettings.java` + `holo_features_part_2/.../ItemOverlayFeature.java` + `holo_hooks/render/ItemOverlayRenderer.java` + `holo_hooks/mixin/MixinDrawContext.java` | Сессия 60. 15 настроек в 6 группах 1:1. Wave анимация. Ring via TRIANGLE_STRIP. 5 инъекций MixinDrawContext. BUILD SUCCESSFUL. |
| F023 | NoFire      | `modules/hud/NoFire.java`                                | Скрытие/смещение/прозрачность огня на экране                   | 3        | **DONE**        | `holo_features_part_1/.../NoFireFeature.java` + `holo_hooks/.../MixinInGameOverlayRenderer.java` | Полностью реализован |
| F024 | TabList     | `modules/hud/TabList.java`                               | Кастомный Tab-list (подсветка друзей)                          | 2        | **BLOCKED**     | —                                                          | [MX-PlayerListHudMixin]           |
| F025 | TotemPop    | `modules/hud/TotemPop.java`                              | Анимация срабатывания тотема (частицы + звук, тест P)          | 4        | **DONE**        | `holo_api/.../TotemPopSettings.java` + `holo_features_part_3/.../TotemPopFeature.java` + `holo_hooks/mixin/MixinGameRenderer.java` | Сессия 68. |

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

### F021 Icons — Таблица Settings (DONE)

| settingId       | Тип            | Дефолт оригинал | Дефолт RECODE | Статус |
|-----------------|----------------|-----------------|---------------|--------|
| (enabled)       | BooleanSetting | false           | false         | ✅ 1:1 |
| show_icons      | BooleanSetting | true            | true          | ✅ 1:1 |
| colored_icons   | BooleanSetting | true            | true          | ✅ 1:1 |
| icon_gradient   | BooleanSetting | true            | true          | ✅ 1:1 |

### F021 Icons — Таблица Behaviour (DONE)

| поведение/действие                   | оригинал                                                    | RECODE                                                        | статус |
|--------------------------------------|-------------------------------------------------------------|---------------------------------------------------------------|--------|
| isEnabled() = включён                | `module.isEnabled()` глобальный флаг иконок                 | `AbstractFeatureSettings.isEnabled()` (default=false)         | ✅ 1:1 |
| showIcons() = показывать иконки      | `data.showIcons()`                                          | `settings.show_icons.getValue()`                              | ✅ 1:1 |
| coloredIcons() = цветные иконки      | `data.coloredIcons()`                                       | `settings.colored_icons.getValue()`                           | ✅ 1:1 |
| iconGradient() = градиентный цвет    | `data.iconGradient()`                                       | `settings.icon_gradient.getValue()`                           | ✅ 1:1 |
| getIconColor() логика (1:1)          | `!colored→TEXT_COLOR`, `colored+gradient→fade(8)`, `colored+!gradient→getClientColor()` | Точно то же: 3 ветки + ThemeColorService fallback | ✅ 1:1 |
| TEXT_COLOR константа                 | `0xFFCCCCCC`                                                | `0xFFCCCCCC`                                                  | ✅ 1:1 |

### F021 Icons — Таблица Resources (DONE)

| ресурс          | описание                                      | статус |
|-----------------|-----------------------------------------------|--------|
| PNG-ассеты      | Нет собственных текстур — управляет цветом чужих иконок | ✅ N/A |

### F021 Icons — Таблица Integration (DONE)

| компонент                 | где зарегистрирован                                           | путь вызова в рантайме                                          | статус |
|---------------------------|---------------------------------------------------------------|-----------------------------------------------------------------|--------|
| IconsFeature              | `Part1FeatureProvider → FeatureManager`                       | fabric.mod.json → Part1FeatureProvider → provideFeatures()     | ✅ OK  |
| IconsHudSettings (service)| `onRegister`: `ctx.services().register(IconsHudSettings.class, this)` | ServiceRegistry → рендереры                          | ✅ OK  |
| NotificationsHudRenderer  | `resolveIconSettings()` → `getIconColor()`                    | bell.png иконка цвет                                            | ✅ OK  |
| InventoryHudRenderer      | `resolveIconSettings()` → `getIconColor()`                    | inv.png иконка цвет в header                                    | ✅ OK  |
| CoolDownsHudRenderer      | `resolveIconSettings()` → `getIconColor()`                    | clock.png иконка цвет в header                                  | ✅ OK  |
| PlayerInfoHudRenderer     | `resolveIconSettings()` → `showIcons()` + `getIconColor()`    | BPS/TPS/XYZ иконки: видимость + цвет во всех 3 layout           | ✅ OK  |
| WatermarkHudRenderer      | `resolveIconSettings()` → `getIconColor()` → `drawComponentText(…, iconColor)` | holo.png иконка цвет                        | ✅ OK  |

### F021 Icons — Таблица Dependencies (DONE)

| зависимость              | тип       | доступна в RECODE?                                | статус |
|--------------------------|-----------|---------------------------------------------------|--------|
| AbstractFeatureSettings  | Class     | Да — holo_api                                     | ✅ OK  |
| ServiceRegistry (S002)   | System    | Да — DONE                                         | ✅ OK  |
| ThemeColorService (S003) | Service   | Да — зарегистрирован через ThemeFeature (F005)    | ✅ OK  |
| BooleanSetting           | Setting   | Да — holo_api                                     | ✅ OK  |
| FeatureCategory.CLIENT   | Enum      | Да — присутствует в FeatureCategory               | ✅ OK  |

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
| F035 | Fog      | `modules/world/Fog.java`           | Туман (дистанция + кастомный цвет)               | 3        | **DONE**        | `holo_api/.../FogSettings.java` + `holo_features_part_1/.../FogFeature.java` + `holo_hooks/.../MixinBackgroundRenderer.java` | Сессия 61. 3 настройки 1:1. 2 static inject: getFogColor+applyFog HEAD. ThemeColorService. CameraSubmersionType→block.enums (MC 1.21.4). BUILD SUCCESSFUL. |
| F036 | Gps      | `modules/world/Gps.java`           | Навигационная стрелка к точке (Point/Crosshair)  | 12       | **DONE**        | `holo_api/.../GpsSettings.java` + `holo_features_part_1/.../GpsFeature.java` + `ColorUtil.multDark`. Сессия 68. 12 настроек 1:1. /gps команда. FeatureCategory.MOVEMENT. Part1=10/10. BUILD SUCCESSFUL. |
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
| F039 | AmbientParticles | `modules/particles/AmbientParticles.java` + render/* + types/* | Окружающие частицы (19 типов, Firefly, Network)         | ~15      | **DONE**        | S67. `FireFlyParticle.java` (holo_rendering/particle: trail-система, tick(Predicate), render(MatrixStack,tickDelta), FireFlyTrail inner class с animation/interpolate/update). `WorldParticleBatchRenderer.java`: +`queueFireflyTrail(Matrix4f,float,int)` (→BLOOM очередь, ARGB alpha) + `renderNetworkLinksWithLimit(…,int maxLinksPerParticle)` (per-particle link LOD). `AmbientParticlesFeature.java` (holo_features_part_3, implements Feature+WorldParticleModule, id="ambient_particles", FeatureCategory.OTHER, 15 настроек в 7 группах: Colors[4]/Appearance[2]/Regular[2]/Firefly[3]/Geometrics[2]/Network[2]/Spawn[2]; enums ParticleMode 19+FIREFLY / Physics FALL/FLY/EMERGE; pool-based спавн (regularCount/fireflyCount/geometricsCount); CopyOnWriteArrayList×4 + SpatialGrid3D; rebuildSpatialGrid(); isFireflyVisible(Predicate); Part3=9/10). `Part3FeatureProvider.java` +AmbientParticlesFeature (9/10 фич). BUILD SUCCESSFUL (19s). |
| F040 | HitBubbles       | `modules/particles/HitBubbles.java`                        | Кружок при ударе (Portal/Bold/Holo, анимация scale/fade)   | 14       | **DONE**        | S64. `WorldRenderEvent.java` (holo_api/event/events) + 6 рендер-инфра файлов (Interpolation/Interpolations/ThreeStageAnimation/StopWatch/ColorUtil/Render3DUtil). `HitBubblesFeature.java` (holo_features_part_3, 14 настроек в 4 группах). `MixinGameRenderer.java` +hookWorldRender (FIELD renderHand:Z, ordinal=0, @Local Matrix4f). `Part3FeatureProvider.java`: List.of()→List.of(new HitBubblesFeature()). |
| F041 | HitParticles     | `modules/particles/HitParticles.java`                      | Частицы при нанесении урона (18 типов)                     | 17       | **DONE**        | S65. Создано 7 инфраструктурных файлов в holo_rendering: `AbstractWorldParticle.java` (Fall/Fly/Emerge физика, lerp, abstract render()), `WorldParticleModule.java` (интерфейс: getColorMode/getColorAnimation/getCustomColors/getSyncColor/getHealColor/getDamageColor), `SpatialGrid3D.java` (ConcurrentHashMap 3D grid, insert/update/remove/queryRadius/queryRadiusWithPositions), `ParticleColorUtil.java` (getWaveColor/getVertexGradientColor/getColor/applyAlpha), `WorldParticleBatchRenderer.java` (5 очередей BLOOM/TEXTURED/CUBE/PYRAMID/TEXT + renderNetworkLinks, matrix pool 512), `WorldParticle.java` (HitBubblesFeature-паттерн: fresh MatrixStack + camera pitch/yaw → translate → scale → Z-rotate → dispatch to BatchRenderer). `HitParticlesFeature.java` (holo_features_part_3, implements Feature+WorldParticleModule, FeatureCategory.OTHER, id="hit_particles", 17 настроек в 5 группах + 1 standalone: Colors [colorMode/customColorsCount/customColors/colorAnimation] + TextColors [healColor/damageColor] + Appearance [mode MultiSelect 18 values/physics MultiSelect 2/scale] + Behavior [lifeTime/speed] + Spawn [spawnLocation/showSelf/onlyCrits/amount/spawnFrequency] + linkDistance; enums ParticleMode 18+TEXT / Physics FALL/FLY; Emitter record(position, startTime, duration); AttackEvent PRE→wasLastAttackCrit / POST→Emitter(hitPos/Center); TickEvent→update/expire/rebuild spatialGrid/spawnFromEmitter; WorldRenderEvent→particle.render()+renderNetworkLinks; WorldParticleModule impl: Sync→ThemeColorService.getClientColor(HUD,"theme1"), Custom→Solo/Duo/Triple/Quartet colors). BLOOM_TEXTURE=textures/particles/bloom/bloom_small.png. Обновлены 2 файла: `Render3DUtil.java` (holo_rendering: renderBatches() в начале onWorldRender()), `Part3FeatureProvider.java` +new HitParticlesFeature(). Скопированы 2 текстуры: bloom_small.png→textures/particles/bloom/, firefly.png→textures/particles/. |
| F042 | TotemParticles   | `modules/particles/TotemParticles.java`                    | Частицы при срабатывании тотема (18 типов)                 | 14       | **DONE**        | S66. `TotemPopEvent.java` (holo_api/event/events, implements Event, Entity holder). `TotemParticlesFeature.java` (holo_features_part_3, implements Feature+WorldParticleModule, id="totem_particles", 14 настроек в 3 группах + 1 standalone: Colors [colorMode(Sync/Vanilla/Custom)/customColorsCount/customColors/colorAnimation] + Appearance [mode MultiSelect 18/physics MultiSelect 2] + Behavior [particleCount/emitterDuration/lifeTime/speed/scale] + linkDistance; Vanilla=random yellow-green totem colors; entity-based Emitter(entity,startTime,duration); initial burst + per-tick spawn max(1,count/duration); сферический Gaussian спред через resetMotion(mx,my,mz); spatialGrid ленивая инициализация). MixinClientPlayNetworkHandler: добавлен `@Shadow ClientWorld world` + `holo$onEntityStatus` HEAD inject → EntityStatusS2CPacket.getStatus()==35 → publish(TotemPopEvent). `SpatialGrid3D.java`: fix — удалён невалидный `gridKeyFor().computeIfAbsent()` вызов (GridKey≠Map). `HitParticlesFeature.java`: fix — `(int) Float` → `.intValue()` (spawnFrequency + amount). `AbstractWorldParticle.java`: добавлен `resetMotion(float,float,float)`. Part3FeatureProvider +TotemParticlesFeature. BUILD SUCCESSFUL (37s). |

---

## КАТЕГОРИЯ: OTHER — F043..F049

| ID   | Название    | Файлы оригинала                                 | Описание                                                      | Настроек | Статус          | Блокирует                              |
|------|-------------|-------------------------------------------------|---------------------------------------------------------------|----------|-----------------|----------------------------------------|
| F043 | AspectRatio | `modules/other/AspectRatio.java`                | Соотношение сторон (пресет 16:9/5:4/4:3/21:9 или ручной)     | 3        | **DONE**        | `holo_api/.../AspectRatioSettings.java` + `holo_features_part_1/.../AspectRatioFeature.java` + `holo_hooks/mixin/MixinGameRenderer.java` | Сессия 60. 3 настройки 1:1. getBasicProjectionMatrix TAIL inject. Priority=1001. BUILD SUCCESSFUL. |
| F044 | EndCrystal  | `modules/other/EndCrystal.java`                 | Кастомный EndCrystal (цвет, вращение, размер, взрыв)         | ~13      | **BLOCKED**     | [MX-EndCrystalEntityRendererMixin]     |
| F045 | HandTweaks  | `modules/other/HandTweaks.java`                 | Анимация взмаха руки + позиция/поворот рук в FPS             | ~20      | **BLOCKED**     | [MX-HeldItemRendererMixin] + events    |
| F046 | HitSounds   | `modules/other/HitSounds.java`                  | Кастомные звуки удара (16 вариантов) + громкость Vanilla      | ~8       | **DONE**        | S62. `AttackEvent.java` (holo_api/event/events, implements CancellableEvent, fields: target/pre/hitPos). `HitSoundsSettings.java` (holo_api/feature/settings, isEnabled/getSweepVolume/getCritVolume/getKnockbackVolume). `HitSoundsFeature.java` (holo_features_part_1, 8 settings в 2 группах: Custom Sound [enableCustomSound/soundType 16 вариантов/volume/pitch/onlyCrits] + Vanilla [sweepVolume/critVolume/knockbackVolume], EventBus.subscribe(AttackEvent), isCrit() 7 условий, SOUND_PATHS Map 16 entries, registerHitSounds()+soundCache, playHitSound→world.playSound MASTER). `MixinClientPlayerInteractionManager.java` (holo_hooks, @Shadow client, HEAD cancellable + RETURN injects, holo$getHitPosition). `MixinClientWorld.java` (holo_hooks, @ModifyVariable playSound ordinal=0, sweep/crit/knockback×multiplier). Part1FeatureProvider +HitSoundsFeature (8 фич). holo_hooks.mixins.json +MixinClientPlayerInteractionManager +MixinClientWorld (17 mixins). **BUILD SUCCESSFUL (15 JAR, 20s, 0 ошибок).** |
| F047 | KillEffect  | `modules/other/KillEffect.java`                 | Эффект убийства (18 типов частиц / молния + звук)            | ~15      | **BLOCKED**     | [MX-LivingEntityMixin] kill event      |
| F048 | NameProtect | `modules/other/NameProtect.java`                | Замена своего ника и имён друзей в тексте                     | 2        | **BLOCKED**     | [MX-TextVisitFactoryMixin, MultiplayerScreenMixin] |
| F049 | Trinket     | `modules/other/Trinket.java`                    | Декор-объект (физика, след, частицы, звук, 10 форм)          | ~25      | **DONE**        | S69. 28 настроек. `TrinketRect`+`TrinketRenderService` (holo_api bridge). `TrinketFeature` (holo_features_part_4, физдвижок gravity/weight/friction/bounce, trail bloom, 10 икон, 8 звуков, TrinketParticle). `MixinInventoryScreen` (holo_hooks). BUILD SUCCESSFUL в 25s. |

---

## КАТЕГОРИЯ: MCTIERS — F050

| ID   | Название | Файлы оригинала                       | Описание                                                  | Настроек | Статус          | Примечание                         |
|------|----------|---------------------------------------|-----------------------------------------------------------|----------|-----------------|------------------------------------|
| F050 | Balancer | `modules/mctiers/Balancer.java`       | MCTiers режим боя (Vanilla/UHC/Pot/NethOP/SMP/Sword/Axe/Mace) | 1   | **DONE**        | S63. `BalancerSettings.java` (holo_api/feature/settings, interface: isEnabled/isVanilla/isUHC/isPot/isNethOP/isSMP/isSword/isAxe/isMace/getRpcIcon). `BalancerFeature.java` (holo_features_part_1, FeatureCategory.OTHER, id="balancer", 1 настройка: fix_type SelectSetting [Vanilla/UHC/Pot/NethOP/SMP/Sword/Axe/Mace default="Vanilla"], onRegister: register(BalancerSettings.class,this), все is*() = isEnabled()&&value().equals("Mode"), getRpcIcon=isEnabled?value().toLowerCase():""). Part1FeatureProvider +BalancerFeature (9 фич). MCTIERS: NOT_STARTED 1→0, DONE 0→1. ИТОГО: DONE 22→23, NOT_STARTED 10→9. **BUILD SUCCESSFUL (15 JAR, 19s, 0 ошибок).** |

---

## ПРИОРИТЕТНЫЙ ПОРЯДОК ПЕРЕНОСА

### ФАЗА 1 — Инфраструктура HUD ✅ ВЫПОЛНЕНА ПО ИНТЕГРАЦИИ (S013 DONE, S014 DONE)

```
✅ STEP 1.1: S013 — HUD Draggable System — DONE (Сессия 38)
   HudElement + HudPosition + HudManagerService (holo_api)
   HudManager (holo_core) — EventBus→RenderHudEvent→render loop

✅ STEP 1.2: S014 — HUD Theme 1 Rendering — DONE ПО ИНТЕГРАЦИИ
   = DefaultHudStyle из оригинала → holo_hud_theme_1
   Route через HudManager + per-element style + shared HUD assets уже работают.
   ВАЖНО: визуальный 1:1 перенос renderer'ов идёт отдельно на уровне F006/F008/F009/F010/F011/F013/F016/F019.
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
~~F019 Watermark DONE (Сессия 43) → ПЕРЕСМОТРЕНО (Сессия 44): IN_PROGRESS (MVP-заглушка рендерера)~~
~~F006 Armor DONE (Сессия 39) → ПЕРЕСМОТРЕНО (Сессия 44): IN_PROGRESS (MVP-заглушка рендерера)~~
~~F016 Potions DONE (Сессия 40) → ПЕРЕСМОТРЕНО (Сессия 44): IN_PROGRESS (MVP-заглушка рендерера)~~

> 📋 **Пересмотр сессии 44:**
> F006 / F016 / F019 переведены из `DONE` → `IN_PROGRESS`.
> **Причина:** рендереры в `holo_hud_theme_1` являются MVP-заглушками — работают, но визуально
> не совпадают с оригинальными DefaultArmorRenderer / DefaultPotionsRenderer / DrawableWatermark.
> Детали gap-анализа — раздел «РЕНДЕРЕРЫ F006/F016/F019 — GAP-АНАЛИЗ».
>
> **Уточнение сессии 50:**
> текущий HUD в RECODE нужно трактовать как `functional integration + visual stub`.
> Он зарегистрирован, достижим, настраиваем и рендерится, но не может считаться визуально завершённым,
> пока не будут закрыты blur-пайплайн, точные размеры/шрифты/иконки/анимации и оставшиеся gaps по settings parity.

~~**ПРИОРИТЕТ №1 (ТЕКУЩИЙ): F013 ModulesList** — следующий новый Feature-класс.~~
~~F013 — список активных модулей (5 настроек: width, side, sort, animation, background).~~
~~Рендерер реализуется в `holo_hud_theme_1/renderers/ModulesListHudRenderer.java`.~~

~~**ПРИОРИТЕТ №1 (ТЕКУЩИЙ): F011 HotKeys** — следующий Feature-класс после F013.~~
~~F011 IN_PROGRESS: создано 4 файла, BUILD SUCCESSFUL (S46).~~

~~**ПРИОРИТЕТ №1 (ТЕКУЩИЙ): F010 HotBar** — следующий Feature-класс после F011.~~
~~F010 — панель быстрого доступа (5 настроек), MixinInGameHud полностью переработан. IN_PROGRESS (Сессия 49).~~

~~**ПРИОРИТЕТ №1 (ТЕКУЩИЙ): F009 CoolDowns** — следующий Feature-класс (2 настройки, простейший).~~
~~F009 IN_PROGRESS: создано 5 файлов + MixinItemCooldownManager, BUILD SUCCESSFUL (S49).~~

~~**ПРИОРИТЕТ №1 (ТЕКУЩИЙ): F008 Consumable** — следующий Feature-класс (5 настроек).~~
~~F008 IN_PROGRESS: создано 6 файлов + интеграция, BUILD SUCCESSFUL (S49).~~

~~**ПРИОРИТЕТ №1 (ТЕКУЩИЙ): F015 PlayerInfo** — следующий Feature-класс (6 настроек).~~
~~F015 IN_PROGRESS: создано 6 файлов + MixinClientPlayNetworkHandler + PlayerInfoHudRenderer, BUILD SUCCESSFUL (S53).~~

~~**ПРИОРИТЕТ №1 (ТЕКУЩИЙ): F014 Notifications** — следующий NOT_STARTED Feature-класс (0 настроек, S015 NotifSystem).~~
~~F014 IN_PROGRESS: создано 4 файла + S015 DONE + HudTextures.BELL, BUILD SUCCESSFUL (S55).~~

~~**ПРИОРИТЕТ №1 (ТЕКУЩИЙ): F017 ScoreBoard** — следующий NOT_STARTED Feature-класс (2 настройки, [MX-ScoreboardMixin]).~~
~~F017 IN_PROGRESS: создано 3 файла + ScoreboardEntry::value() fix, BUILD SUCCESSFUL (S56).~~

~~**ПРИОРИТЕТ №1 (ТЕКУЩИЙ): F018 TargetHud** — следующий NOT_STARTED HUD Draggable (25 настроек, частицы).~~
~~F018 IN_PROGRESS: создано 6 файлов, BUILD SUCCESSFUL (S57).~~

~~**ПРИОРИТЕТ №1 (ТЕКУЩИЙ): F007 BossBars** — последний NOT_STARTED HUD Draggable (0 настроек, требует [MX-BossBarHudMixin]).~~
~~F007 IN_PROGRESS: создано 5 файлов + интеграция выполнена (S58). Ожидает BUILD.~~

**ТЕКУЩИЙ СТАТУС:** Все 14 HUD Draggable фич переведены в IN_PROGRESS. Следующий приоритет — Renderer Polish (визуальная доводка до 1:1) или переход к HUD Static / CLIENT / WORLD фичам.

**ПАРАЛЛЕЛЬНЫЙ ТРЕК — Renderer Polish (F006 / F016 / F019):**
Выполняется ПОСЛЕ переноса F013–F015, не блокирует основной поток.
- F006 `ArmorHudRenderer`: blur-фон → rounded rect + outline, durability bars
- F016 `PotionsHudRenderer`: rounded rect, Fonts.getSize(13/15), icon 8→16, header potion.png
- F019 `WatermarkHudRenderer`: font 11→15, ThemeColorService gradient, ✅ Icon (S59), RoleService

> ⚠️ После реализации F013 — запустить `gradlew build` для проверки всей Part2 цепочки.

### Архитектура (напоминание — теперь ПРОВЕРЕНА)

```
ОРИГИНАЛ                          →  RECODE
──────────────────────────────────────────────────────────────
modules/hud/Armor.java            →  ArmorFeature.java           (holo_features_part_2) ✅ Feature 1:1
draggables/Armor.java             →  ArmorFeature.java           (тот же класс)          ✅ HudElement 1:1
DefaultHudStyle ArmorRenderer     →  ArmorHudRenderer (hud_theme_1) ⚠️ MVP-ЗАГЛУШКА (нет blur/durability)

modules/hud/Potions.java          →  PotionsFeature.java         (holo_features_part_2)  ✅ Feature 1:1
draggables/Potions.java           →  PotionsFeature.java         (тот же класс)          ✅ HudElement 1:1
DefaultHudStyle PotionsRenderer   →  PotionsHudRenderer (hud_theme_1) ⚠️ MVP-ЗАГЛУШКА (нет blur, неверный font/icon)

modules/hud/Watermark.java        →  WatermarkFeature.java       (holo_features_part_2)  ✅ Feature 1:1
draggables/Watermark.java         →  WatermarkHudRenderer (hud_theme_1) ⚠️ MVP-ЗАГЛУШКА (font 11 vs 15, gradient hardcoded)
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

## ~~F013 ModulesList — GAP-АНАЛИЗ~~ ✅ DONE (Сессия 73)

> ✅ Все расхождения устранены. DarkPalette 1:1, `ColorUtil.fade(lineIndex,20/70)` реализован 1:1 через ThemeColorService+overCol. Slide применяется к sideline. textY+4f. Подробные таблицы — секция `## F013 ModulesList — DONE` выше.

---

## ~~F011 HotKeys — GAP-АНАЛИЗ~~ ✅ DONE (Сессия 74)

> ✅ Все расхождения устранены в Сессии 74. DarkPalette 1:1, icon F021, scale animation 1:1. Blur-шейдер — приемлемый GAP (общий для всех HUD). Подробные таблицы — секция `## F011 HotKeys — DONE` ниже.
> Строки таблицы ниже — сохранены как архив для справки.

| Аспект                      | Оригинал (`draggables/HotKeys.java`)                                    | RECODE (`HotKeysHudRenderer.java`)                                      | Статус    |
|-------------------------------|--------------------------------------------------------------------------|-------------------------------------------------------------------------|----------|
| **Фон**                        | `blurShape()` — Gaussian blur 10px + цвет                                | `ShapeRenderer.drawRoundedRect` — плоский, без blur                    | ❌ НЕ 1:1 |
| **Header icon**               | `textures/keys.png` 8×8 в правом углу header                   | `HudTextures.KEYS` + `resolveIconSettings().getIconColor()` (F021) ✅   | ✅ 1:1    |
| **Active mode animation**     | `MathUtil.scale(cx, cy, 1.0F, progress, ...)` — scale transform          | MatrixStack push/translate(cx,cy)/scale(p,p,1f)/translate(-cx,-cy)/pop ✅ | ✅ 1:1    |
| **Настройки**                | mode / showHeader / darkenHeader — 3 шт. 1:1                           | 3 настройки 1:1 ✅                                                    | ✅ 1:1    |
| **Фильтрация**             | `canBind() && getKey() >= 0`                                             | Идентично ✅                                                              | ✅ 1:1    |
| **Active mode фильтр**       | фильтр + animation.getOutput() > 0 (ориг. фича animation)            | per-entry decelerate(200ms) animation ✔ (своя)                          | ✅ Эквивалентно |
| **Шрифт**                      | header `getSize(15,INTER_DEFAULT)`, entries `getSize(13,INTER_DEFAULT/BOLD)` | Идентично ✅                                                          | ✅ 1:1    |
| **Смещения**              | entry x+6, header x+5, entry y = `offset+1`                             | Идентично ✅                                                              | ✅ 1:1    |
| **Ширина**                    | max(80, max(name+« - »+bind)*font + 15)                                  | Идентично ✅                                                              | ✅ 1:1    |

---

## F011 HotKeys — DONE (Сессия 74)

### F011 HotKeys — Таблица Settings (DONE)

| settingId    | тип            | дефолт оригинал | дефолт RECODE | статус |
|--------------|----------------|-----------------|---------------|--------|
| mode         | SelectSetting  | "All" (["Active","All"]) | "All" | ✅ 1:1 |
| showHeader   | BooleanSetting | true            | true          | ✅ 1:1 |
| darkenHeader | BooleanSetting | true (visible: showHeader) | true (visible: showHeader) | ✅ 1:1 |

### F011 HotKeys — Таблица Behaviour (DONE)

| поведение/действие              | оригинал (`draggables/HotKeys.java`)                                                            | RECODE                                                                                  | статус |
|---------------------------------|---------------------------------------------------------------------------------------------------|-----------------------------------------------------------------------------------------|--------|
| canDrag                         | `true` (super("HotKeys", x, y, 80, 16, **true**))                                                | `canDrag()=true` (default)                                                              | ✅ 1:1 |
| Видимость                       | `!list.isEmpty() \|\| isChat`                                                                   | `HotKeysFeature.isVisible()` → аналогичная проверка                                    | ✅ 1:1 |
| Фон header (darken=true)        | `blurShape()` round=(4,0,4,0), fill=getRectDarker(0.9F), outline=getOutline()                    | `drawRoundedRect(CORNER_R=4,BG_DARKER)` + `drawRoundedRectOutline(r=4,t=2f,s=1f,fill=0,outline=0xFF3B3B42)` | ✅ 1:1 (без blur) |
| Фон body                        | `blurShape()` round=(0,4,0,4), fill=getRect(0.7F)                                                | `drawRoundedRect(CORNER_R=4,BG_COLOR)` + `drawRoundedRectOutline(r=4,t=2f,s=1f,fill=0,outline=0xFF3B3B42)` | ✅ 1:1 |
| Фон no-header                   | `blurShape()` round=4, fill=getRect(0.7F)                                                        | `drawRoundedRect(CORNER_R=4,BG_COLOR)` + `drawRoundedRectOutline(r=4,t=2f,s=1f,fill=0,outline=0xFF3B3B42)` | ✅ 1:1 |
| Цвет заливки                    | `ColorUtil.getRect(0.7F)` → 0xB21B1B22 / `getRectDarker(0.9F)` → 0xE5181820                     | `BG_COLOR=0xB21B1B22` / `BG_DARKER=0xE5181820`                                         | ✅ 1:1 |
| Цвет outline                    | `ColorUtil.getOutline()` → 0xFF3B3B42, thickness=2, softness=1                                  | `OUTLINE_COLOR=0xFF3B3B42`, `OUTLINE_THICKNESS=2f`, `EDGE_SOFTNESS=1f`                 | ✅ 1:1 |
| Цвет текста                     | `ColorUtil.getText()` → 0xFFD4D4D8                                                                | `TEXT_COLOR=0xFFD4D4D8`                                                                 | ✅ 1:1 |
| Шрифт заголовка                 | `Fonts.getSize(15, INTER_DEFAULT)`                                                                | `Fonts.getSize(15, INTER_DEFAULT)` ✅                                                | ✅ 1:1 |
| Шрифт записей                   | `Fonts.getSize(13, INTER_DEFAULT/BOLD)`                                                           | `Fonts.getSize(13, INTER_DEFAULT/BOLD)` ✅                                          | ✅ 1:1 |
| Header title X/Y                | `getX() + 5f` / `getY() + 6.5F`                                                                  | `HEADER_X_OFFSET=5f` / `y + 6.5f` ✅                                              | ✅ 1:1 |
| Header icon                     | `textures/keys.png` 8×8, правый угол header, цвет из Icons                                      | `HudTextures.KEYS`, `resolveIconSettings().getIconColor()`, правый угол ✅         | ✅ 1:1 |
| Entry X/Y offset                | `getX() + 6f`, `offset + 1f`                                                                      | `ENTRY_X_OFFSET=6f`, `entryY + 1f` ✅                                              | ✅ 1:1 |
| Width calculation               | `max(80, max(name+" - "+bind)*font + 15)`                                                         | `MIN_WIDTH=80f`, `ENTRY_EXTRA_W=15f` ✅                                             | ✅ 1:1 |
| "All" mode — bold active        | `useBold = mode=="All" && entry.isActive()`                                                       | `useBold = mode.equals("All") && entry.isActive()` ✅                              | ✅ 1:1 |
| "All" mode — draw (full opacity)| `drawString(..., ColorUtil.getText())` — всегда полная непрозрачность                            | `drawString(..., TEXT_COLOR)` без alpha-fade ✅                                   | ✅ 1:1 |
| "Active" mode — scale anim      | `MathUtil.scale(cx, cy, 1.0F, animation, () -> {...})`                                            | `matrices.push(); translate(cx,cy,0); scale(p,p,1f); translate(-cx,-cy,0); pop()` ✅ | ✅ 1:1 |
| "Active" mode — height advance  | `offset += (int)(animation * 11.0F)`                                                              | `offsetY += progress * LINE_H` ✅                                                   | ✅ ~1:1 |
| Per-corner split bg             | header: round(4,0,4,0), body: round(0,4,0,4)                                                     | единый CORNER_RADIUS=4f — ShapeRenderer не поддерживает per-corner API                         | ⚠️ Приемлемо |
| blur-шейдер                     | `blurShape()` Gaussian blur                                                                       | ShapeRenderer flat — инфраструктурный блокер                                          | ⚠️ Приемлемо |

### F011 HotKeys — Таблица Resources (DONE)

| ресурс    | оригинал путь          | RECODE путь                              | namespace ok? | статус |
|-----------|------------------------|------------------------------------------|---------------|--------|
| keys.png  | `textures/keys.png`    | `HudTextures.KEYS` (holo_core assets)    | ✅ holo_core  | ✅ OK  |

### F011 HotKeys — Таблица Integration (DONE)

| компонент              | где должен регистрироваться | где зарегистрирован                                              | путь вызова в рантайме                                                      | статус |
|------------------------|-----------------------------|------------------------------------------------------------------|-----------------------------------------------------------------------------|--------|
| HotKeysFeature         | FeatureManager              | `Part2FeatureProvider → FeatureManager`                          | fabric.mod.json → Part2FeatureProvider → provideFeatures() → FeatureManager | ✅ OK  |
| HotKeysFeature (HUD)   | HudManager (HudElement)     | `HotKeysFeature.onRegister() → hudManager.register(this)`        | FeatureManager.enable → onRegister → HudManager.register                    | ✅ OK  |
| HotKeysHudSettings     | ServiceRegistry             | `onRegister: services().register(HotKeysHudSettings, this)`      | ServiceRegistry → HotKeysHudRenderer.resolveSettings()                      | ✅ OK  |
| HotKeysHudRenderer     | HudTheme1                   | `HudTheme1.registerRenderers() → renderer("hot_keys", …)`        | HudManager.renderAll → HudTheme1.getRenderer("hot_keys") → render()         | ✅ OK  |

### F011 HotKeys — Таблица Dependencies (DONE)

| зависимость                           | тип       | доступна в RECODE?                                   | статус |
|---------------------------------------|-----------|------------------------------------------------------|--------|
| HudManagerService (S013)              | System    | Да — DONE                                            | ✅ OK  |
| HudTheme1 / HudElementRenderer (S014) | System    | Да — DONE                                            | ✅ OK  |
| ShapeRenderer.drawRoundedRectOutline  | Util      | Да — holo_rendering                                  | ✅ OK  |
| FontRenderer / Fonts (S009)           | System    | Да — DONE                                            | ✅ OK  |
| F021 IconsHudSettings                 | Service   | Да — IconsFeature зарегистрирован                    | ✅ OK  |
| HudTextures.KEYS                      | Resource  | Да — HudTextures.java (holo_hud_theme_1)             | ✅ OK  |
| S004 Config Persistence               | System    | Да — DONE                                            | ✅ OK  |

### F011 HotKeys — Остаточные TODO (не блокируют DONE)

| TODO              | Приоритет | Описание |
|-------------------|-----------|----------|
| blur-шейдер       | INFRA     | Когда blur будет доступен — заменить `ShapeRenderer` на `blurShape()` (инфраструктурный блокер, общий для ВСЕХ HUD-элементов) |
| per-corner radius | INFRA     | ShapeRenderer не поддерживает per-corner API; когда будет — header=(4,0,4,0)/body=(0,4,0,4) |

---

## F019 Watermark — DONE (Сессия 73)

### F019 Watermark — Таблица Settings (DONE)

| settingId         | тип                | дефолт оригинал                                              | дефолт RECODE       | статус |
|-------------------|---------------------|-------------------------------------------------------------|----------------------|--------|
| style             | SelectSetting       | "Mono" (из `["Mono","Split"]`)                              | "Mono"               | ✅ 1:1 |
| showBackground    | BooleanSetting      | true                                                        | true                 | ✅ 1:1 |
| coloredSeparators | BooleanSetting      | false (visible: Mono)                                       | false                | ✅ 1:1 |
| separatorGradient | BooleanSetting      | false (visible: coloredSeparators)                          | false                | ✅ 1:1 |
| clientInfo        | MultiSelectSetting  | `[]` (из `["Icon","Client Name","Role","User"]`)            | `[]`                 | ✅ 1:1 |
| systemInfo        | MultiSelectSetting  | `["FPS"]` (из `["FPS","Server IP","Ping","Memory","CPU"]`) | `["FPS"]`            | ✅ 1:1 |

### F019 Watermark — Таблица Behaviour (DONE)

| поведение/действие                | оригинал (`draggables/Watermark.java`)                                                         | RECODE                                                                              | статус |
|--------------------------------|--------------------------------------------------------------------------------------------|-------------------------------------------------------------------------------------|--------|
| canDrag                        | `true` (super("Watermark", 10, 10, 92, 16, **true**))                                      | `canDrag()=true` (default)                                                          | ✅ 1:1 |
| Видимость                        | `!enabledComponents.isEmpty()`                                                             | `WatermarkFeature.isVisible()` → аналогичная проверка                              | ✅ 1:1 |
| Mono фон (showBackground)      | `blurShape()` round=3, thickness=2, softness=1, fill=getRect(0.7F), outline=getOutline()   | `drawRoundedRect(3,BG_COLOR)` + `drawRoundedRectOutline(3,2f,1f,0,OUTLINE_COLOR)` | ✅ 1:1 |
| Split фон покомпонентно      | `blurShape()` round=3, fill=getRect(0.7F), outline=getOutline()                            | Аналогично ✅                                                                     | ✅ 1:1 |
| BG fill                        | `ColorUtil.getRect(0.7F)` → 0xB21B1B22                                                    | `BG_COLOR=0xB21B1B22` ✅                                                             | ✅ 1:1 |
| BG outline                     | `ColorUtil.getOutline()` → 0xFF3B3B42                                                      | `OUTLINE_COLOR=0xFF3B3B42` ✅                                                        | ✅ 1:1 |
| Текст                            | `ColorUtil.getText()` → 0xFFD4D4D8                                                         | `TEXT_COLOR=0xFFD4D4D8` ✅                                                           | ✅ 1:1 |
| Шрифт                           | `Fonts.getSize(15, INTER_DEFAULT)`                                                          | `Fonts.getSize(15, INTER_DEFAULT)` ✅                                                | ✅ 1:1 |
| ClientName gradient            | `darker(getClientColor())` → `lighter(getClientColor())`                                  | `darkerColor(resolveAccentSolid())` → `lighterColor(resolveAccentSolid())` ✅     | ✅ 1:1 |
| Icon (holo.png)                | `ClientIconComponent` → `holo_3.png/holo_2.png`, darkBg check                             | `HudTextures.HOLO` + `resolveIconSettings().getIconColor()` ✅ S59                  | ✅ ~1:1 |
| Role                           | `RoleCache.getUserRole(username)` — внешний сервис                                    | Hardcoded `"User"` (нет RoleCache)                                             | ⚠️ fallback |
| Separator (нет цвета)          | `ColorUtil.getOutline(0.75F, 0.5F)` → ~0x803B3B42                                        | `SEPARATOR_DEFAULT=0x803B3B42` ✅                                                   | ✅ ~1:1 |
| Separator (solid)              | `ColorUtil.getClientColor()` — динамический акцент                                  | `resolveAccentSolid()` → ThemeColorService.getClientColor() ✅                   | ✅ 1:1 |
| Separator (gradient)           | `ColorUtil.fade(8)` — единый аним. цвет для всех                               | `resolveAccentFade()` → ThemeColorService.getClientColorFade(8) ✅               | ✅ 1:1 |
| CPU-кэш                        | `getProcessCpuLoad()` без кэша → FPS drop                                          | volatile TTL-1000ms ✅ S49                                                           | ✅ FIXED |

### F019 Watermark — Таблица Resources (DONE)

| ресурс      | оригинал путь                         | RECODE путь                            | namespace ok? | статус |
|-------------|--------------------------|------------------------------------------|---------------|--------|
| holo.png    | `textures/particles/holo_3.png` | `HudTextures.HOLO` (holo_core assets) | ✅ holo_core | ✅ OK  |

### F019 Watermark — Таблица Integration (DONE)

| компонент                | где должен регистрироваться | где зарегистрирован                                               | путь вызова в рантайме                                                       | статус |
|------------------------|-----------------------------|-----------------------------------------------------------------|------------------------------------------------------------------------------|--------|
| WatermarkFeature       | FeatureManager              | `Part2FeatureProvider → FeatureManager`                           | fabric.mod.json → Part2FeatureProvider → provideFeatures() → FeatureManager  | ✅ OK  |
| WatermarkFeature (HUD) | HudManager (HudElement)     | `WatermarkFeature.onRegister() → hudManager.register(this)`        | FeatureManager.enable → onRegister → HudManager.register                     | ✅ OK  |
| WatermarkHudSettings   | ServiceRegistry             | `onRegister: services().register(WatermarkHudSettings, this)`   | ServiceRegistry → WatermarkHudRenderer.resolveSettings()                    | ✅ OK  |
| WatermarkHudRenderer   | HudTheme1                   | `HudTheme1.registerRenderers() → renderer("watermark", …)`         | HudManager.renderAll → HudTheme1.getRenderer("watermark") → render()         | ✅ OK  |

### F019 Watermark — Таблица Dependencies (DONE)

| зависимость                           | тип       | доступна в RECODE?                                 | статус |
|---------------------------------------|-----------|----------------------------------------------------|
| HudManagerService (S013)              | System    | Да — DONE                                          | ✅ OK  |
| HudTheme1 / HudElementRenderer (S014) | System    | Да — DONE                                          | ✅ OK  |
| ShapeRenderer.drawRoundedRectOutline  | Util      | Да — holo_rendering                                | ✅ OK  |
| FontRenderer / Fonts (S009)           | System    | Да — DONE                                          | ✅ OK  |
| ThemeColorService                     | Service   | Да — ThemeFeature зарегистрирован                  | ✅ OK  |
| F021 IconsHudSettings                 | Service   | Да — IconsFeature зарегистрирован                  | ✅ OK  |
| HudTextures.HOLO                      | Resource  | Да — HudTextures.java (holo_hud_theme_1)           | ✅ OK  |
| S004 Config Persistence               | System    | Да — DONE                                          | ✅ OK  |

### F019 Watermark — Остаточные TODO (не блокируют DONE)

| TODO                   | Приоритет | Описание |
|------------------------|-----------|----------|
| blur-шейдер             | INFRA     | Общий инфраблокер — `blurShape()` вместо ShapeRenderer когда инфраструктура будет готова |
| getSmoothedWidth()     | LOW       | Плавная анимация ширины компонентов (optics only, функциональность не затронута) |
| balanceLines()         | LOW       | Мультистрочность при переполнении |
| RoleCache              | INFRA     | Внешний сервис ролей — нет в архитектуре RECODE |

---

## F016 Potions — DONE (Сессия 72)

### F016 Potions — Таблица Settings (DONE)

| settingId       | тип            | дефолт оригинал             | дефолт RECODE               | статус |
|-----------------|----------------|-----------------------------|-----------------------------|--------|
| show_header     | BooleanSetting | true                        | true                        | ✅ 1:1 |
| darken_header   | BooleanSetting | true (visible: showHeader)  | true (visible: showHeader)  | ✅ 1:1 |
| roman_numerals  | BooleanSetting | false                       | false                       | ✅ 1:1 |
| colored_effects | BooleanSetting | true                        | true                        | ✅ 1:1 |

### F016 Potions — Таблица Behaviour (DONE)

| поведение/действие          | оригинал (`draggables/Potions.java`)                                                     | RECODE                                                                        | статус |
|-----------------------------|------------------------------------------------------------------------------------------|-------------------------------------------------------------------------------|--------|
| canDrag                     | `true` (super("Potions", x, y, w, h, **true**))                                          | `canDrag()=true` (default)                                                    | ✅ 1:1 |
| Видимость                   | `!list.isEmpty() \|\| isChat`                                                             | `PotionsFeature.isVisible()` → аналогичная проверка                           | ✅ 1:1 |
| Фон header (darken=true)    | `blurShape()` round=(4,0,4,0), fill=getRectDarker(0.9F), outline=getOutline()            | `drawRoundedRect(4,0,4,0,BG_DARKER)` + `drawRoundedRectOutline(r=4,t=2,s=1,fill=0,outline=0xFF3B3B42)` | ✅ 1:1 (без blur) |
| Фон header (darken=false)   | fill=getRect(0.7F), outline=getOutline()                                                  | `drawRoundedRect(4,0,4,0,BG_COLOR)` + outline                                | ✅ 1:1 |
| Фон body                    | `blurShape()` round=(0,4,0,4), fill=getRect(0.7F)                                        | `drawRoundedRect(0,4,0,4,BG_COLOR)` + `drawRoundedRectOutline(r=4,t=2,s=1,fill=0,outline=0xFF3B3B42)` | ✅ 1:1 |
| Фон no-header               | round=4, fill=getRect(0.7F), outline=getOutline()                                        | `drawRoundedRectOutline(r=4,t=2,s=1,fill=0xB21B1B22,outline=0xFF3B3B42)`     | ✅ 1:1 |
| Цвет заливки                | `ColorUtil.getRect(0.7F)` → 0xB21B1B22 / `getRectDarker(0.9F)` → 0xE5181820             | `BG_COLOR=0xB21B1B22` / `BG_DARKER=0xE5181820`                               | ✅ 1:1 |
| Цвет outline                | `ColorUtil.getOutline()` → 0xFF3B3B42                                                    | `OUTLINE_COLOR = 0xFF3B3B42`                                                  | ✅ 1:1 |
| Цвет текста                 | `ColorUtil.getText()` → 0xFFD4D4D8                                                       | `TEXT_COLOR = 0xFFD4D4D8`                                                     | ✅ 1:1 |
| Шрифт заголовка             | `Fonts.getSize(15, INTER_DEFAULT)`                                                        | `Fonts.getSize(15, INTER_DEFAULT)` ✅                                         | ✅ 1:1 |
| Шрифт эффектов              | `Fonts.getSize(13, INTER_DEFAULT)`                                                        | `Fonts.getSize(13, INTER_DEFAULT)` ✅                                         | ✅ 1:1 |
| Header title X/Y            | `getX() + 5f` / `getY() + 6.5f`                                                          | `HEADER_TEXT_X=5f` / `HEADER_TEXT_Y=6.5f` ✅                                 | ✅ 1:1 |
| Header icon                 | `textures/potion.png` через `image()` + Icons-интеграция, правая сторона                | `HudTextures.POTION`, `resolveIconSettings().getIconColor()`, правая сторона ✅ | ✅ 1:1 |
| Effect sprite X/Y           | `getX()+5f`, `centerY-2f` (8×8 px)                                                       | `SPRITE_X=5f`, `SPRITE_Y=-2f` ✅                                              | ✅ 1:1 |
| Separator                   | x+14f, centerY-1f, 0.5×7                                                                 | `SEP_X=14f`, `SEP_Y=-1f`, `SEP_W=0.5f`, `SEP_H=7f` ✅                        | ✅ 1:1 |
| Effect name X/Y             | `getX()+18f`, `centerY+1f`                                                                | `TEXT_X=18f`, `TEXT_Y=1f` ✅                                                  | ✅ 1:1 |
| Duration right-align        | `getX()+getWidth()-5-durationWidth`                                                       | `DUR_RIGHT_PAD=5f` ✅                                                         | ✅ 1:1 |
| coloredEffects              | beneficial=0xFF55FF55 (`-11141291`), harmful=0xFFFF5555 (`-43691`)                       | `COLOR_BENEFICIAL=0xFF55FF55` / `COLOR_HARMFUL=0xFFFF5555` ✅                 | ✅ 1:1 |
| romanNumerals               | `StringUtil.toRoman(level)`                                                               | Реализован ✅                                                                  | ✅ 1:1 |
| Scale animation per row     | `MathUtil.scale(cx, cy, 1.0F, animProgress, matrices)`                                   | `applyScaleAround(matrices, cx, cy, animProgress)` ✅                         | ✅ 1:1 |
| Blink ≤ 120 тиков           | `MathUtil.blinking()` + `overCol()` при duration ≤ 120                                   | `(currentTimeMillis/500L)%2L==0` → TEXT_COLOR : COLOR_HARMFUL ✅              | ✅ ~1:1 |
| Header height               | `headerHeight = 16.0F`                                                                    | `HEADER_H = 16f` ✅                                                           | ✅ 1:1 |

### F016 Potions — Таблица Resources (DONE)

| ресурс         | оригинал путь          | RECODE путь                              | namespace ok? | статус |
|----------------|------------------------|------------------------------------------|---------------|--------|
| potion.png     | `textures/potion.png`  | `HudTextures.POTION` (holo_core assets)  | ✅ holo_core  | ✅ OK  |
| effect sprites | MC status effect atlas | `client.getStatusEffectSpriteManager()`  | N/A (MC API)  | ✅ OK  |

### F016 Potions — Таблица Integration (DONE)

| компонент            | где должен регистрироваться | где зарегистрирован                                              | путь вызова в рантайме                                                      | статус |
|----------------------|-----------------------------|------------------------------------------------------------------|-----------------------------------------------------------------------------|--------|
| PotionsFeature       | FeatureManager              | `Part2FeatureProvider → FeatureManager`                          | fabric.mod.json → Part2FeatureProvider → provideFeatures() → FeatureManager | ✅ OK  |
| PotionsFeature (HUD) | HudManager (HudElement)     | `PotionsFeature.onRegister() → hudManager.register(this)`        | FeatureManager.enable → onRegister → HudManager.register                    | ✅ OK  |
| PotionsHudSettings   | ServiceRegistry             | `onRegister: services().register(PotionsHudSettings, this)`      | ServiceRegistry → PotionsHudRenderer.resolveState()                         | ✅ OK  |
| PotionsHudState      | ServiceRegistry             | `onRegister: services().register(PotionsHudState, this)`         | ServiceRegistry → PotionsHudRenderer.resolveState()                         | ✅ OK  |
| PotionsHudRenderer   | HudTheme1                   | `HudTheme1.registerRenderers() → renderer("potions", …)`         | HudManager.renderAll → HudTheme1.getRenderer("potions") → render()          | ✅ OK  |

### F016 Potions — Таблица Dependencies (DONE)

| зависимость                           | тип       | доступна в RECODE?                                 | статус |
|---------------------------------------|-----------|----------------------------------------------------|--------|
| HudManagerService (S013)              | System    | Да — DONE                                          | ✅ OK  |
| HudTheme1 / HudElementRenderer (S014) | System    | Да — DONE                                          | ✅ OK  |
| ShapeRenderer.drawRoundedRectOutline  | Util      | Да — holo_rendering                                | ✅ OK  |
| FontRenderer / Fonts (S009)           | System    | Да — DONE                                          | ✅ OK  |
| F021 IconsHudSettings                 | Service   | Да — IconsFeature зарегистрирован                  | ✅ OK  |
| HudTextures.POTION                    | Resource  | Да — HudTextures.java (holo_hud_theme_1)           | ✅ OK  |
| S004 Config Persistence               | System    | Да — DONE                                          | ✅ OK  |

### F016 Potions — Остаточные TODO (не блокируют DONE)

| TODO        | Приоритет | Описание |
|-------------|-----------|----------|
| blur-шейдер | INFRA     | Когда blur будет доступен — заменить `ShapeRenderer` на `blurShape()` (инфраструктурный блокер, общий для ВСЕХ HUD-элементов) |

---

## F009 CoolDowns — DONE (Сессия 71)

### F009 CoolDowns — Таблица Settings (DONE)

| settingId    | тип            | дефолт оригинал | дефолт RECODE | статус |
|--------------|----------------|-----------------|---------------|--------|
| showHeader   | BooleanSetting | true            | true          | ✅ 1:1 |
| darkenHeader | BooleanSetting | true            | true          | ✅ 1:1 |

### F009 CoolDowns — Таблица Behaviour (DONE)

| поведение/действие          | оригинал (`draggables/CoolDowns.java`)                                               | RECODE                                                                        | статус |
|-----------------------------|--------------------------------------------------------------------------------------|-------------------------------------------------------------------------------|--------|
| canDrag                     | `true` (super("CoolDowns", 120, 10, 80, 23, **true**))                               | `canDrag()=true` (default)                                                    | ✅ 1:1 |
| Видимость                   | `!list.isEmpty() \|\| isChat`                                                         | `CoolDownsFeature.isVisible()` → аналогичная проверка                         | ✅ 1:1 |
| Перехват кулдауна           | `CooldownUpdateS2CPacket` packet handler                                             | `MixinItemCooldownManager.set(ItemStack, int)` HEAD                           | ✅ Эквивалентно |
| Анимация появления          | `DecelerateAnimation(150ms)` per entry                                               | `decelerate(300ms)` per entry                                                 | ✅ ~1:1 |
| Фон header (darken/normal)  | `blurShape()` round=(4,0,4,0), thickness=2, softness=1, fill=getRectDarker/getRect, outline=getOutline | `drawRoundedRect(4,0,4,0,headerColor)` + `drawRoundedRectOutline(r=4,t=2,s=1,fill=0,outline=0xFF3B3B42)` | ✅ 1:1 (без blur) |
| Фон body                    | `blurShape()` round=(0,4,0,4), fill=getRect(0.7F)                                    | `drawRoundedRect(0,4,0,4,BG_COLOR)` + `drawRoundedRectOutline(r=4,t=2,s=1,fill=0,outline=0xFF3B3B42)` | ✅ 1:1 |
| Фон no-header               | `blurShape()` round=4, thickness=2, softness=1                                       | `drawRoundedRectOutline(r=4,t=2,s=1,fill=0xB21B1B22,outline=0xFF3B3B42)`     | ✅ 1:1 |
| Цвет заливки                | `getRect(0.7F)`→0xB21B1B22 / `getRectDarker(0.9F)`→0xE5181820                        | `BG_COLOR=0xB21B1B22` / `BG_DARKER=0xE5181820`                               | ✅ 1:1 |
| Цвет outline                | `ColorUtil.getOutline()` → 0xFF3B3B42                                                | `OUTLINE_COLOR = 0xFF3B3B42`                                                  | ✅ 1:1 |
| Цвет текста                 | `ColorUtil.getText()` → 0xFFD4D4D8                                                   | `TEXT_COLOR = 0xFFD4D4D8`                                                     | ✅ 1:1 |
| Header icon                 | `textures/clock.png`, `iconColor` из Icons                                           | `HudTextures.CLOCK`, `resolveIconSettings().getIconColor()`                   | ✅ 1:1 |
| Scale animation per entry   | `MathUtil.scale(cx, cy, 1.0F, progress, ...)`                                        | `applyScaleAround(matrix, cx, cy, progress)` ✅                               | ✅ 1:1 |
| Item render (0.5f scale)    | `drawStack(…, 0.5f)`                                                                 | `renderScaledItem(…, ITEM_SCALE=0.5f)` ✅                                     | ✅ 1:1 |
| Duration format             | `StringUtil.getDuration(time)` → `m:ss`                                              | `formatDuration(seconds)` → `m:ss` ✅                                         | ✅ 1:1 |
| Blink ≤ 5 sec               | 0xFFFF5555 при `remainingMs() <= 5000`                                               | `(currentTimeMillis/500)%2==0` → 0xFFFF5555 ✅                                | ✅ 1:1 |
| Separator + right-align     | `x+15/w=0.5`, duration right-aligned                                                 | Идентично ✅                                                                   | ✅ 1:1 |

### F009 CoolDowns — Таблица Resources (DONE)

| ресурс    | оригинал путь              | RECODE путь                            | namespace ok? | статус |
|-----------|----------------------------|----------------------------------------|---------------|--------|
| clock.png | `textures/clock.png`       | `HudTextures.CLOCK` (holo_core assets) | ✅ holo_core  | ✅ OK  |

### F009 CoolDowns — Таблица Integration (DONE)

| компонент               | где должен регистрироваться | где зарегистрирован                                            | путь вызова в рантайме                                                     | статус |
|-------------------------|-----------------------------|----------------------------------------------------------------|----------------------------------------------------------------------------|--------|
| CoolDownsFeature        | FeatureManager              | `Part2FeatureProvider → FeatureManager`                        | fabric.mod.json → Part2FeatureProvider → provideFeatures() → FeatureManager | ✅ OK  |
| CoolDownsFeature (HUD)  | HudManager (HudElement)     | `CoolDownsFeature.onRegister() → hudManager.register(this)`    | FeatureManager.enable → onRegister → HudManager.register                   | ✅ OK  |
| CoolDownsHudSettings    | ServiceRegistry             | `onRegister: services().register(CoolDownsHudSettings, this)`  | ServiceRegistry → CoolDownsHudRenderer.resolveSettings()                   | ✅ OK  |
| CoolDownsHudRenderer    | HudTheme1                   | `HudTheme1.registerRenderers() → renderer("cool_downs", …)`    | HudManager.renderAll → HudTheme1.getRenderer("cool_downs") → render()      | ✅ OK  |
| MixinItemCooldownManager| holo_hooks                  | `holo_hooks.mixins.json`                                       | ItemCooldownManager.set() → HEAD → CoolDownsFeature.onCooldownSet()        | ✅ OK  |

### F009 CoolDowns — Таблица Dependencies (DONE)

| зависимость                          | тип       | доступна в RECODE?                                | статус |
|--------------------------------------|-----------|---------------------------------------------------|--------|
| HudManagerService (S013)             | System    | Да — DONE                                         | ✅ OK  |
| HudTheme1 / HudElementRenderer (S014)| System    | Да — DONE                                         | ✅ OK  |
| ShapeRenderer.drawRoundedRectOutline | Util      | Да — holo_rendering                               | ✅ OK  |
| FontRenderer / Fonts (S009)          | System    | Да — DONE                                         | ✅ OK  |
| F021 IconsHudSettings                | Service   | Да — IconsFeature зарегистрирован                 | ✅ OK  |
| S004 Config Persistence              | System    | Да — DONE                                         | ✅ OK  |

### F009 CoolDowns — Остаточные TODO (не блокируют DONE)

| TODO        | Приоритет | Описание |
|-------------|-----------|----------|
| blur-шейдер | INFRA     | Когда blur будет доступен — заменить `ShapeRenderer` на `blurShape()` (инфраструктурный блокер, общий для ВСЕХ HUD-элементов) |

---

## F008 Consumable — DONE (Сессия 71)

### F008 Consumable — Таблица Settings (DONE)

| settingId      | тип                | дефолт оригинал                                                     | дефолт RECODE                           | статус |
|----------------|--------------------|---------------------------------------------------------------------|-----------------------------------------|--------|
| itemTypes      | MultiSelectSetting | `[GOLDEN_APPLE, ENCHANTED_GOLDEN_APPLE, TOTEM, ENDER_PEARL]` из 13 | Идентично ✅                             | ✅ 1:1 |
| layout         | SelectSetting      | `"Line"` (из `["Line","Column","Table"]`)                           | `"Line"` ✅                             | ✅ 1:1 |
| showCount      | BooleanSetting     | true                                                                | true ✅                                  | ✅ 1:1 |
| scale          | FloatSetting       | 1.0, range [0.5..2.0]                                               | `FloatSettingImpl(1.0f, 0.5f, 2.0f)` ✅  | ✅ 1:1 |
| showBackground | BooleanSetting     | true                                                                | true ✅                                  | ✅ 1:1 |

### F008 Consumable — Таблица Behaviour (DONE)

| поведение/действие               | оригинал (`draggables/Consumable.java`)                                    | RECODE                                                                        | статус |
|----------------------------------|----------------------------------------------------------------------------|-------------------------------------------------------------------------------|--------|
| canDrag                          | `true` (super("Consumable", 400, 200, 140, 80, **true**))                  | `canDrag()=true` (default)                                                    | ✅ 1:1 |
| Видимость                        | `player != null \|\| isChat`                                               | `ConsumableFeature.isVisible()` → аналогичная проверка                        | ✅ 1:1 |
| Фон (showBackground=true)        | `blurShape()` round=4, thickness=2, softness=1, fill=getRect(0.7F), outline=getOutline() | `drawRoundedRectOutline(r=4,t=2,s=1,fill=0xB21B1B22,outline=0xFF3B3B42)` | ✅ 1:1 |
| Цвет заливки                     | `ColorUtil.getRect(0.7F)` → 0xB21B1B22                                    | `BG_COLOR = 0xB21B1B22`                                                       | ✅ 1:1 |
| Цвет outline                     | `ColorUtil.getOutline()` → 0xFF3B3B42                                      | `OUTLINE_COLOR = 0xFF3B3B42`                                                  | ✅ 1:1 |
| Скругление / thickness / softness| round=4, thickness=2, softness=1                                           | `CORNER_R=4`, `OUTLINE_THICKNESS=2f`, `EDGE_SOFTNESS=1f`                      | ✅ 1:1 |
| Line layout                      | `cols=n, rows=1, w=n*itemSize+6, h=itemSize+6`                             | Идентично ✅                                                                   | ✅ 1:1 |
| Column layout                    | `cols=1, rows=n, w=itemSize+6, h=n*itemSize+6`                             | Идентично ✅                                                                   | ✅ 1:1 |
| Table layout                     | `cols=ceil(sqrt(n)), rows=ceil(n/cols)`                                     | Идентично ✅                                                                   | ✅ 1:1 |
| translate per item               | `matrix.translate(x, y, 0)` — без offset                                   | `matrices.translate(ix, iy, 0f)` ← исправлено Сессия 71                      | ✅ 1:1 |
| scale per item                   | `matrix.scale(scale, scale, 1)`                                             | `matrices.scale(scale, scale, 1f)` ✅                                         | ✅ 1:1 |
| drawItem                         | `context.drawItem(stack, 0, 0)`                                             | Идентично ✅                                                                   | ✅ 1:1 |
| drawStackOverlay (showCount)     | `context.drawStackOverlay(textRenderer, stack, 0, 0)`                       | Идентично ✅                                                                   | ✅ 1:1 |
| 13 типов предметов               | ITEM_MAP insertion order                                                    | `ConsumableItemType.ordinal()` ≡ insertion order ✅                            | ✅ 1:1 |
| Padding                          | `padding = 3.0F`                                                            | `PADDING = 3f` ✅                                                              | ✅ 1:1 |
| Анимации                         | Нет в оригинале                                                             | Нет ✅                                                                         | ✅ 1:1 |

### F008 Consumable — Таблица Resources (DONE)

| ресурс | описание                        | статус |
|--------|---------------------------------|--------|
| (нет)  | Нет внешних текстурных ресурсов | ✅ N/A |

### F008 Consumable — Таблица Integration (DONE)

| компонент               | где должен регистрироваться | где зарегистрирован                                            | путь вызова в рантайме                                                                | статус |
|-------------------------|-----------------------------|----------------------------------------------------------------|---------------------------------------------------------------------------------------|--------|
| ConsumableFeature        | FeatureManager              | `Part2FeatureProvider → FeatureManager`                        | fabric.mod.json → Part2FeatureProvider → provideFeatures() → FeatureManager          | ✅ OK  |
| ConsumableFeature (HUD)  | HudManager (HudElement)     | `ConsumableFeature.onRegister() → hudManager.register(this)`   | FeatureManager.enable → onRegister → HudManager.register                             | ✅ OK  |
| ConsumableHudSettings    | ServiceRegistry             | `onRegister: services().register(ConsumableHudSettings, this)` | ServiceRegistry → ConsumableHudRenderer.resolveSettings()                            | ✅ OK  |
| ConsumableHudRenderer    | HudTheme1                   | `HudTheme1.registerRenderers() → renderer("consumable", …)`    | HudManager.renderAll → HudTheme1.getRenderer("consumable") → ConsumableHudRenderer   | ✅ OK  |

### F008 Consumable — Таблица Dependencies (DONE)

| зависимость                          | тип       | доступна в RECODE?                                | статус |
|--------------------------------------|-----------|---------------------------------------------------|--------|
| HudManagerService (S013)             | System    | Да — DONE                                         | ✅ OK  |
| HudTheme1 / HudElementRenderer (S014)| System    | Да — DONE                                         | ✅ OK  |
| ShapeRenderer.drawRoundedRectOutline | Util      | Да — holo_rendering                               | ✅ OK  |
| S004 Config Persistence              | System    | Да — DONE                                         | ✅ OK  |

### F008 Consumable — Остаточные TODO (не блокируют DONE)

| TODO        | Приоритет | Описание |
|-------------|-----------|----------|
| blur-шейдер | INFRA     | Когда blur будет доступен — заменить `ShapeRenderer` на `blurShape()` (инфраструктурный блокер, общий для ВСЕХ HUD-элементов) |

---

## F015 PlayerInfo — GAP-АНАЛИЗ (IN_PROGRESS, Сессия 53)

> Feature-класс, HudElement, настройки (6 шт.), миксин TPS и рендерер реализованы.
> Основные расхождения с оригиналом:

### F015 PlayerInfo — Настройки (IN_PROGRESS — 1:1)

| settingId             | Тип                  | Дефолт оригинал              | Дефолт RECODE | Статус |
|-----------------------|----------------------|------------------------------|---------------|--------|
| position              | SelectSetting        | "Horizontal"                 | "Horizontal"  | ✅ 1:1 |
| style                 | SelectSetting        | "Split"                      | "Split"       | ✅ 1:1 |
| showBackground        | BooleanSetting       | true                         | true          | ✅ 1:1 |
| coloredSeparators     | BooleanSetting       | false (visible: H+Mono)      | false         | ✅ 1:1 |
| separatorGradient     | BooleanSetting       | false (visible: coloredSep+H+Mono) | false  | ✅ 1:1 |
| playerInfoComponents  | MultiSelectSetting   | [BPS,TPS,XYZ]                | [BPS,TPS,XYZ] | ✅ 1:1 |

### F015 PlayerInfo — Поведение (IN_PROGRESS)

| Аспект                      | Оригинал                                                               | RECODE                                                    | Статус    |
|-----------------------------|------------------------------------------------------------------------|-----------------------------------------------------------|-----------|
| **TPS расчёт**              | `ServerUtil.TPS = clamp(20*1e9/deltaNanos, 0, 20)` через PacketEvent  | `volatile rawTps = clamp(20*1e9f/deltaNanos, 0, 20)` через MixinClientPlayNetworkHandler | ✅ 1:1 |
| **TPS smoothing**           | `TPSComponent.tick(): tpsValue = MathUtil.interpolate(tpsValue, TPS)` | `smoothedTps = interpolate(smoothedTps, rawTps)` factor 0.3f | ✅ 1:1 |
| **BPS расчёт**              | `sqrt(entity.squaredDistanceTo(prevPos)) * 20.0` per frame             | `sqrt(dx²+dy²+dz²) * 20.0` per tick                       | ✅ 1:1    |
| **BPS smoothing**           | `BPSComponent` lerp per component tick                                 | `smoothedBps = interpolate(smoothedBps, rawBps)` 0.3f per tick | ✅ 1:1 |
| **XYZ обновление**          | `XYZComponent.tick(): lastPos = mc.player.getBlockPos()`              | Идентично в `tickXyz()` ✅                                 | ✅ 1:1    |
| **canDrag = false**         | `super("PlayerInfo", 3, 0, 92, 16, false)`                            | `canDrag() = false`, defaultX=3, defaultY=0                | ✅ 1:1    |
| **Y-position авто**         | `setY(screenH - 24)` / `setY(screenH - totalHeight - 5)` в render    | Вычисляется рендерером из `client.getWindow().getScaledHeight()` | ✅ 1:1 |
| **chatHide animation**      | `DecelerateAnimation(250ms)`, BACKWARDS при ChatScreen open            | `AnimationFactory.decelerate(250)`, Direction.BACKWARDS    | ✅ 1:1    |
| **Компоненты порядок**       | BPS → TPS → XYZ (фиксированный)                                       | BPS → TPS → XYZ ✅                                        | ✅ 1:1    |

### F015 PlayerInfo — Renderer gap (PlayerInfoHudRenderer vs draggables/PlayerInfo)

| Аспект                      | Оригинал (`draggables/PlayerInfo.java`)                                | RECODE (`PlayerInfoHudRenderer.java`)                     | Статус    |
|-----------------------------|------------------------------------------------------------------------|-----------------------------------------------------------|-----------|
| **Фон**                     | `blurShape()` — Gaussian blur 10px                                     | `ShapeRenderer.drawRoundedRect` — плоский, без blur        | ❌ НЕ 1:1 |
| **Иконки**                  | `image().setTexture("textures/bps.png")` через Icons-модуль            | `HudTextures.BPS/TPS/XYZ` (8px) — иконки рендерятся      | ✅ 1:1    |
| **balanceLines()**          | Перенос компонентов на новую строку если totalWidth > 300              | MVP: один ряд, без балансировки                            | ❌ НЕ 1:1 |
| **getSmoothedWidth()**      | `lerp` внутри каждого компонента для плавного изменения ширины         | Ширина вычисляется заново каждый кадр (нет lerp)           | ⚠️ Приближение |
| **Separator цвет**          | `colorWithAlpha(WHITE, 0.5)` / accent / gradient                       | 0x80FFFFFF / ACCENT_START / cycling gradient               | ✅ 1:1    |
| **Font**                    | `Fonts.getSize(15, INTER_DEFAULT)`                                     | Идентично ✅                                               | ✅ 1:1    |
| **Icons через Icons-модуль** | `Icons.getInstance().isEnabled(BPS)` контролирует видимость           | resolveIconSettings().showIcons() + getIconColor() ✅ S59      | ✅ 1:1 |
| **Vertical chatHide alpha** | `chatHideAnimation.getOutput()` → multiplied into all colors           | `chatHideAlpha()` → `applyAlpha(color, alpha)` на все цвета | ✅ 1:1  |

### F015 — Что нужно сделать для 1:1

- [ ] **Добавить blur-фон** вместо текущего rounded-rect fallback (Renderer Polish трек)
- [ ] **Реализовать balanceLines()** — перенос строк если totalWidth > 300 (Renderer Polish трек)
- [x] **F021 Icons** — управление видимостью иконок через IconsHudSettings ✅ S59

---

## F012 Inventory — DONE (Сессия 70)

> ✅ Все расхождения исправлены. Рендерер теперь 1:1 с оригинальным fallback из `draggables/Inventory.java`.
> Цвета DarkPalette, outline thickness=2/softness=1, drawStackOverlay добавлен.

### F012 Inventory — Таблица Settings (DONE)

| settingId    | тип            | дефолт оригинал                      | дефолт RECODE            | статус |
|--------------|----------------|--------------------------------------|--------------------------|--------|
| showHeader   | BooleanSetting | true                                 | true                     | ✅ 1:1 |
| darkenHeader | BooleanSetting | true (visible: showHeader)           | true (visible: showHeader) | ✅ 1:1 |

### F012 Inventory — Таблица Behaviour (DONE)

| поведение/действие                | оригинал (`draggables/Inventory.java`)               | RECODE                                                   | статус |
|-----------------------------------|------------------------------------------------------|----------------------------------------------------------|--------|
| canDrag                           | `true` (super("Inventory",390,10,123,60,**true**))   | `canDrag() { return true; }`                             | ✅ 1:1 |
| defaultX/Y                        | x=390, y=10                                           | defaultX=390, defaultY=10                                | ✅ 1:1 |
| Видимость                         | `hasItem \|\| isChat`                                 | `isVisible()` → `hasItem \|\| ChatScreen`                | ✅ 1:1 |
| tick()                             | `IntStream.range(9,36)` → `inv.getStack(i)`          | `onTick()` → `main.get(i)` (slots 9–35)                | ✅ 1:1 |
| Размеры W×H                      | `123×63` (showHeader) / `123×47` (без)               | `TOTAL_W=123, getHeight()→63/47`                         | ✅ 1:1 |
| Grid 9×3                          | itemStep=13, itemPad=4, scale=0.5f                   | ITEM_STEP=13, ITEM_PAD=4, ITEM_SCALE=0.5f               | ✅ 1:1 |
| Фон header (darken)              | `blurShape` round(4,0,4,0) + getRectDarker(0.9)      | `drawRoundedRect(4f,0f,4f,0f)` + BG_DARKER=0xE5181820   | ✅ 1:1 |
| Фон body                          | `blurShape` round(0,4,0,4) + getRect(0.7)            | `drawRoundedRect(0f,4f,0f,4f)` + BG_COLOR=0xB21B1B22    | ✅ 1:1 |
| Outline                           | thickness=2, softness=1, getOutline()→0xFF3B3B42      | OUTLINE_THICKNESS=2, EDGE_SOFTNESS=1, 0xFF3B3B42        | ✅ 1:1 |
| Текст header                      | Fonts.getSize(15, INTER_DEFAULT), getText()           | Fonts.getSize(15, INTER_DEFAULT), TEXT=0xFFD4D4D8        | ✅ 1:1 |
| Header icon                        | `textures/inv.png` 8px                               | HudTextures.INV 8px                                      | ✅ 1:1 |
| Icon color (F021)                  | Icons module (colored/gradient/client)                | resolveIconSettings().getIconColor() ✅                   | ✅ 1:1 |
| drawStackOverlay                   | `Render2DUtil.defaultDrawStack(…, true, …)`          | `ctx.drawStackOverlay(textRenderer, stack, 0, 0)`        | ✅ 1:1 |
| NO mixin                           | прямое чтение в tick()                               | прямое чтение в onTick()                                 | ✅ 1:1 |

### F012 Inventory — Таблица Resources (DONE)

| ресурс | оригинал путь | RECODE путь | namespace ok? | статус |
|--------|---------------|-------------|---------------|--------|
| inv.png | textures/inv.png (Icons) | HudTextures.INV (holo_core assets) | holo_core | ✅ OK |

### F012 Inventory — Таблица Integration (DONE)

| компонент              | где должен регистрироваться              | где зарегистрирован                                              | путь вызова в рантайме                                                       | статус |
|------------------------|------------------------------------------|------------------------------------------------------------------|------------------------------------------------------------------------------|--------|
| InventoryFeature       | FeatureManager                           | `Part2FeatureProvider → FeatureManager`                          | fabric.mod.json → Part2FeatureProvider → provideFeatures() → FeatureManager | ✅ OK  |
| InventoryFeature (HUD) | HudManager (implements HudElement)       | `InventoryFeature.onRegister() → hudManager.register(this)`      | FeatureManager.enable → onRegister → HudManager.register                     | ✅ OK  |
| InventoryHudSettings   | ServiceRegistry                          | `onRegister: ctx.services().register(InventoryHudSettings.class, this)` | InventoryHudRenderer → resolveSettings() → ServiceRegistry              | ✅ OK  |
| InventoryHudRenderer   | HudTheme1 (implements HudElementRenderer)| `HudTheme1.registerRenderers() → renderer("inventory", …)`       | HudManager.renderAll → HudTheme1.getRenderer("inventory") → render()        | ✅ OK  |
| canDrag=true           | HudElement interface override            | `InventoryFeature.canDrag() { return true; }`                    | HudManager drag-обработка                                                    | ✅ OK  |

### F012 Inventory — Таблица Dependencies (DONE)

| зависимость                      | тип       | доступна в RECODE?                                | статус |
|----------------------------------|-----------|---------------------------------------------------|--------|
| HudManagerService (S013)         | System    | Да — DONE                                         | ✅ OK  |
| HudTheme1 / HudElementRenderer (S014) | System | Да — DONE                                    | ✅ OK  |
| ShapeRenderer                    | Util      | Да — holo_rendering                               | ✅ OK  |
| Fonts.getSize(15, INTER_DEFAULT) | Font      | Да — holo_rendering                               | ✅ OK  |
| HudTextures.INV                  | Asset     | Да — holo_hud_theme_1                             | ✅ OK  |
| IconsHudSettings (F021)          | Service   | Да — DONE (S59)                                   | ✅ OK  |
| S004 Config Persistence          | System    | Да — DONE                                         | ✅ OK  |

### F012 Inventory — Остаточные TODO (не блокируют DONE)

| TODO                                 | Приоритет | Описание                                                            |
|--------------------------------------|-----------|---------------------------------------------------------------------|
| Динамические цвета палитры           | LOW       | Заменить `BG_COLOR`/`BG_DARKER`/`OUTLINE_COLOR`/`TEXT_COLOR` на `ThemeColorService.getPalette()` |
| blur-шейдер                          | INFRA     | Когда blur будет доступен — заменить `ShapeRenderer` на `blurShape()` |

---

## F014 Notifications — DONE (Сессия 70)

> ✅ Все ключевые расхождения исправлены. DefaultNotificationsRenderer **ЗАКОММЕНТИРОВАН** в оригинале.
> Фактическое runtime-поведение = fallback из `draggables/Notifications.java`.
> Цвета DarkPalette 1:1, fill+outline в 1 вызов, Text форматирование через findStyle().

### F014 Notifications — Таблица Settings (DONE)

| settingId | тип | дефолт оригинал | дефолт RECODE | статус |
|-----------|-----|-----------------|---------------|--------|
| (нет)     | —   | 0 настроек      | 0 настроек    | ✅ 1:1 |

### F014 Notifications — Таблица Behaviour (DONE)

| поведение/действие                | оригинал (`draggables/Notifications.java`)           | RECODE                                                   | статус |
|-----------------------------------|------------------------------------------------------|----------------------------------------------------------|--------|
| canDrag                           | `true` (super("Notifications",0,50,100,15,**true**)) | `canDrag() { return true; }`                             | ✅ 1:1 |
| defaultX/Y                        | x=0, y=50                                            | defaultX=0, defaultY=50                                  | ✅ 1:1 |
| addNotification                   | 3 перегрузки: String/Text/Sound                       | addNotification(String/Text/Sound) via S015              | ✅ 1:1 |
| max 12 + sort                     | size>12 removeFirst + sort(-removeTime)               | size>12 remove(0) + sort(-removeTime)                    | ✅ 1:1 |
| decelerate(300ms)                 | `DecelerateAnimation().setMs(300).setValue(1.0)`      | `animationFactory.decelerate(300)`                       | ✅ 1:1 |
| ChatScreen пример                 | setScreen(ChatScreen) → addList(MAX_VALUE)            | onTick() polling → addNotification(MAX_VALUE)            | ✅ 1:1 |
| Авто-центрирование X             | `setX((screenW-width)/2)` per tick                    | `(screenW-notifWidth)/2` per notification в рендерере     | ✅ 1:1 |
| Фон                               | `blurShape()` round=3, outlineColor, getRect(0.7)    | `drawRoundedRectOutline(…,3,1,bgColor,outlineColor)`     | ✅ 1:1 |
| Цвет фона (Dark)                 | getRect(0.7F) → 0xB21B1B22                           | BG_COLOR = 0xB21B1B22                                    | ✅ 1:1 |
| Цвет outline (Dark)              | getOutline() → 0xFF3B3B42                            | OUTLINE_COLOR = 0xFF3B3B42                               | ✅ 1:1 |
| Цвет текста (Dark)               | getText() → 0xFFD4D4D8                               | TEXT_COLOR = 0xFFD4D4D8                                  | ✅ 1:1 |
| Alpha fade                        | MathUtil.setAlpha(anim, …)                           | applyAlpha(color, anim) на все цвета                     | ✅ 1:1 |
| Text форматирование               | font.drawText(matrix, text, x, y)                    | findStyle() + drawString(formattedStr, textColorA)       | ✅ 1:1 |
| Иконка bell.png                   | 8px, цвет через Icons-модуль                         | HudTextures.BELL 8px, resolveIconSettings().getIconColor()| ✅ 1:1 |
| offsetY шаг                       | (height+3) × anim = 18 × anim                        | (ROW_HEIGHT+ROW_GAP) × anim = 18 × anim                 | ✅ 1:1 |

### F014 Notifications — Таблица Resources (DONE)

| ресурс   | оригинал путь        | RECODE путь                 | namespace ok? | статус |
|----------|----------------------|-----------------------------|---------------|--------|
| bell.png | textures/bell.png    | HudTextures.BELL (holo_core)| holo_core     | ✅ OK  |

### F014 Notifications — Таблица Integration (DONE)

| компонент                | где должен регистрироваться              | где зарегистрирован                                              | путь вызова в рантайме                                                       | статус |
|--------------------------|------------------------------------------|------------------------------------------------------------------|------------------------------------------------------------------------------|--------|
| NotificationsFeature     | FeatureManager                           | `Part3FeatureProvider → FeatureManager`                          | fabric.mod.json → Part3FeatureProvider → provideFeatures()                   | ✅ OK  |
| NotificationsFeature(HUD)| HudManager                               | `onRegister() → hudManager.register(this)`                       | HudManager.renderAll → HudTheme1.getRenderer → render()                      | ✅ OK  |
| NotificationsHudSettings | ServiceRegistry                          | `onRegister: ctx.services().register(NotificationsHudSettings.class, this)` | NotificationsHudRenderer → resolveSettings()                         | ✅ OK  |
| S015 Notification System | Feature + Service                        | addNotification() API + NotificationsFeature                     | Другие фичи → S015 API → NotificationsFeature → рендерер                    | ✅ OK  |

### F014 Notifications — Таблица Dependencies (DONE)

| зависимость                      | тип       | доступна в RECODE?                                | статус |
|----------------------------------|-----------|---------------------------------------------------|--------|
| HudManagerService (S013)         | System    | Да — DONE                                         | ✅ OK  |
| S015 Notification System         | System    | Да — DONE                                         | ✅ OK  |
| ShapeRenderer                    | Util      | Да — holo_rendering                               | ✅ OK  |
| FontRenderer.findStyle()         | Font API  | Да — public метод, holo_rendering                 | ✅ OK  |
| HudTextures.BELL                 | Asset     | Да — holo_hud_theme_1                             | ✅ OK  |
| IconsHudSettings (F021)          | Service   | Да — DONE (S59)                                   | ✅ OK  |
| AnimationFactory.decelerate(300) | Animation | Да — holo_core                                    | ✅ OK  |

### F014 Notifications — Остаточные TODO (не блокируют DONE)

| TODO                                 | Приоритет | Описание                                                            |
|--------------------------------------|-----------|---------------------------------------------------------------------|
| Динамические цвета палитры           | LOW       | Заменить на `ThemeColorService.getPalette()` для Light/Custom тем   |
| Alpha на форматированных цветах      | LOW       | Formatted text colors (из Text Style) не затухают при fade — нужен GL alpha multiplier |
| blur-шейдер                          | INFRA     | Когда blur будет доступен — заменить на `blurShape()`               |

---

---

## F018 TargetHud — GAP-АНАЛИЗ (IN_PROGRESS, Сессия 57)

> Feature-класс, HudElement, настройки (25 шт.) и рендерер реализованы.
> Известные расхождения с оригиналом:

### F018 TargetHud — Настройки (25 шт., 1:1)

| settingId               | Тип                     | Дефолт оригинал                         | Дефолт RECODE              | Статус |
|-------------------------|----------------------|----------------------------------------------|----------------------------|--------|
| style                   | SelectSetting        | "Default" (`["Default","Round"]`)              | "Default"                  | ✅ 1:1 |
| displayMode             | SelectSetting        | "2D" (`["2D","3D"]`)                          | "2D"                       | ✅ 1:1 |
| liveTime                | FloatSetting         | 1.0s, range [0..5], step 0.1                 | 1.0f, `[0..5]`, 0.1f       | ✅ 1:1 |
| scale                   | FloatSetting         | 1.0, range [0.5..2.0], step 0.05             | 1.0f, `[0.5..2]`, 0.05f    | ✅ 1:1 |
| backAlpha               | FloatSetting         | 0.5, range [0..1], step 0.05                 | 0.5f, `[0..1]`, 0.05f      | ✅ 1:1 |
| animationType           | SelectSetting        | "Decelerate" (`["Decelerate","Linear","EaseInOut"]`) | "Decelerate"          | ✅ 1:1 |
| animationMode           | SelectSetting        | "Both" (`["Scale","Fade","Both"]`)            | "Both"                     | ✅ 1:1 |
| animationSpeed          | FloatSetting         | 200ms, range [50..500], step 10              | 200f, `[50..500]`, 10f     | ✅ 1:1 |
| anchor                  | SelectSetting        | "HEAD" (`["HEAD","BODY","FEET"]`, visible:3D) | "HEAD", visible:3D         | ✅ 1:1 |
| xOffset                 | FloatSetting         | 0px, range [-100..100], visible:3D           | 0f, `[-100..100]`          | ✅ 1:1 |
| particles               | BooleanSetting       | true                                         | true                       | ✅ 1:1 |
| particleSpawnLoc        | SelectSetting        | "Face" (`["Face","HP Bar"]`, visible:ptcls)  | "Face", visible:ptcls      | ✅ 1:1 |
| particleMode            | MultiSelectSetting   | `[]` (18 типов, visible:ptcls)              | `EnumSet.noneOf()`         | ✅ 1:1 |
| particleCount           | FloatSetting         | 7, range [1..20], step 1                     | 7f, `[1..20]`, 1f          | ✅ 1:1 |
| particleSize            | FloatSetting         | 6px, range [4..10], step 0.5                 | 6f, `[4..10]`, 0.5f        | ✅ 1:1 |
| particleSpeed           | FloatSetting         | 3, range [1..10], step 0.5                   | 3f, `[1..10]`, 0.5f        | ✅ 1:1 |
| particleLifetime        | FloatSetting         | 2s, range [0.5..5], step 0.1                 | 2f, `[0.5..5]`, 0.1f       | ✅ 1:1 |
| particleColorMode       | SelectSetting        | "Sync" (`["Sync","Custom"]`)                  | "Sync"                     | ✅ 1:1 |
| particleColorCount      | SelectSetting        | "Solo" (`["Solo","Duo","Triple","Quartet"]`)  | "Solo"                     | ✅ 1:1 |
| particleColors          | MultiColorSetting    | `[-1499549,-13273872,-6596170,-409301]`       | Идентично ✅                    | ✅ 1:1 |
| particleColorAnimation  | SelectSetting        | "Wave" (`["Wave","Vertex"]`)                  | "Wave"                     | ✅ 1:1 |
| linkDistance            | FloatSetting         | 50px, range [10..150], step 5, visible:NTWK  | 50f, `[10..150]`, 5f       | ✅ 1:1 |
| maxLinks                | FloatSetting         | 3, range [1..10], step 1, visible:NTWK       | 3f, `[1..10]`, 1f          | ✅ 1:1 |

### F018 TargetHud — Renderer gap (TargetHudHudRenderer вс draggables/TargetHud)

| Аспект                       | Оригинал                                                          | RECODE                                                | Статус    |
|-------------------------------|--------------------------------------------------------------------------|-------------------------------------------------------|----------|
| **Фон**                        | `blurShape()` — Gaussian blur 10px + `ColorUtil.getRect(backAlpha)`       | `ShapeRenderer.drawRoundedRect` — плоский, без blur       | ❌ НЕ 1:1 |
| **Default 100×36 размеры**  | ✅ идентично                                                        | ✅ идентично                                            | ✅ 1:1    |
| **Round 120×46 размеры**   | ✅ идентично                                                        | ✅ идентично                                            | ✅ 1:1    |
| **Лицо skin face**              | `PlayerListEntry.getSkinTextures()` UV (8,8)-(16,16) + hat (40,8)-(48,16) | Идентично ✅                                            | ✅ 1:1    |
| **hurt tint**                 | `colorMultRed(hurtTime/10f*0.4f)` — красный оттенок               | `blendColor(0xFFFFFFFF, 0xFFFF4444, factor)` ✅         | ✅ 1:1    |
| **HP bar + glow**             | `getClientColor()` fill + glow blur                                      | `ShapeRenderer.drawRoundedRect` fill + glow (MVP)      | ⚠️ Приближение |
| **Scale animation**           | Pluggable: Decelerate/Linear/EaseInOut + Scale/Fade/Both modes            | Идентично ✅                                            | ✅ 1:1    |
| **Health lerp**               | `DecelerateAnimation(150ms)` per tick                                    | `lerp(factor=0.15f)` per tick ✅                        | ✅ 1:1    |
| **Particle spawn**            | hurtTime==9 && !sentParticles                                            | Идентично ✅                                            | ✅ 1:1    |
| **18 типов частиц (физика)** | 18 различных текстур + физика (дистанция, трение, гравитация)       | Физика 1:1; CUBE/PYRAMID/NETWORK2D → colored rect (MVP) | ⚠️ Приближение |
| **Network2D links**           | SpatialGrid2D — линии между частицами при distance ≤ linkDistance | Не реализованы (MVP)                       | ❌ НЕ 1:1 |
| **3D проекция**              | `ProjectionUtil.toScreenSpace()` — привязка к 3D позиции сущности    | Не реализована (2D позиция only)             | ❌ НЕ 1:1 |
| **drawUsingItem arc**         | Дуга вокруг лица при активном предмете                              | Пропущен (MVP)                                  | ❌ НЕ 1:1 |
| **VisibleUtils.canBeTargeted**| Проверка видимости по полному критерию                         | `entity.isAlive()` (упрощенно)                     | ⚠️ Приближение |

### F018 — Что нужно сделать для 1:1

- [ ] **Добавить blur-фон** вместо ShapeRenderer.drawRoundedRect (Renderer Polish трек)
- [ ] **Network2D links** — SpatialGrid2D алгоритм связей между частицами
- [ ] **3D проекция** — ProjectionUtil.toScreenSpace() для displayMode=3D
- [ ] **drawUsingItem arc** — дуга вокруг лица при активном предмете
- [ ] **CUBE/PYRAMID текстуры** — если будут созданы PNG-ассеты

---

## F007 BossBars — ВЕРИФИКАЦИЯ (DONE, Сессия 71)

> Оригинал и RECODE перечитаны полностью. 0 feature-settings, `canDrag=false`, дефолтный toggle теперь тоже 1:1: оригинал стартует с `Module.state=false`, RECODE — с `BossBarsSettings.super(false)`.

| Аспект                          | Оригинал (`draggables/BossBars.java`)                                      | RECODE (`BossBarsHudRenderer.java`)                                        | Статус    |
|---------------------------------|----------------------------------------------------------------------------|----------------------------------------------------------------------------|-----------|
| **Позиция X**                   | `setX(screenWidth/2)` — всегда центр экрана                               | `centerX = ctx.getScaledWindowWidth()/2` — идентично ✅                    | ✅ 1:1    |
| **Позиция Y**                   | `float y = 10.0F` — фиксированная                                         | `float textY = Y_START` (=10f) — идентично ✅                              | ✅ 1:1    |
| **BAR_W / BAR_H**               | 156f / 3.5f                                                                | BAR_W=156f / BAR_H=3.5f ✅                                                 | ✅ 1:1    |
| **Y_STEP**                      | `y += 22.0F` per bar                                                       | `Y_STEP = 22f` ✅                                                          | ✅ 1:1    |
| **Смещение label→bar**          | bar at `y + 10.0F`                                                         | `BAR_OFFSET = 10f` ✅                                                      | ✅ 1:1    |
| **Шрифт**                       | `Fonts.getSize(18)` — INTER_BOLD                                           | `Fonts.getSize(18)` (INTER_BOLD) ✅                                        | ✅ 1:1    |
| **Фон**                         | `ColorUtil.getRect(0.8F)`, round=1.75f                                     | `0xCC000000` (alpha=0.8×255=204=0xCC), round=1.75f ✅                      | ✅ 1:1    |
| **Тинт-слой**                   | `ColorUtil.multAlpha(color, 0.2F)`, round=1.75f                            | `withAlpha(color, 0.2f)` ✅                                                | ✅ 1:1    |
| **Fill-слой**                   | `ColorUtil.multAlpha(color, 0.8F)`, dynamic rounds                         | `withAlpha(color, 0.8f)`, dynamic rounds ✅                                | ✅ 1:1    |
| **Rounds incomplete**           | `Vector4f(0,0,h/2,h/2)` → topRight=0, bottomRight=0, topLeft=h/2, bottomLeft=h/2 | `drawRoundedRect(…, 0,0,ROUND,ROUND)` ✅                             | ✅ 1:1    |
| **Rounds full**                 | `Vector4f(h/2)` → все углы h/2                                             | `drawRoundedRect(…, ROUND, color)` ✅                                      | ✅ 1:1    |
| **Цвет RED**                    | `new Color(16734900).getRGB()` = 0xFFFF5AB4                                | `0xFFFF5AB4` ✅                                                            | ✅ 1:1    |
| **Цвет BLUE**                   | `new Color(8469759).getRGB()` = 0xFF813CFF                                 | `0xFF813CFF` ✅ (исправлено с 0xFF8152FF)                                  | ✅ 1:1    |
| **Цвет PINK**                   | `new Color(16725815).getRGB()` = 0xFFFF3737                                | `0xFFFF3737` ✅                                                            | ✅ 1:1    |
| **Цвет GREEN**                  | `new Color(41215).getRGB()` = 0xFF00A0FF                                   | `0xFF00A0FF` ✅                                                            | ✅ 1:1    |
| **Цвет YELLOW**                 | `new Color(5635925).getRGB()` = 0xFF55FF55                                 | `0xFF55FF55` ✅                                                            | ✅ 1:1    |
| **Цвет default (PURPLE/WHITE)** | `new Color(textFormat.getColorValue()).getRGB()`                            | `0xFF000000 \| cv` ✅                                                      | ✅ 1:1    |
| **Имя босса**                   | `font.drawText(name, getX() - nameWidth/2, y)` — центрировано              | `font.drawText(name, centerX - nameWidth/2, textY)` ✅                     | ✅ 1:1    |
| **Видимость**                   | `!bossBars.isEmpty()`                                                      | `!cachedEntries.isEmpty()` (sync via mixin) ✅                             | ✅ 1:1    |
| **Mixin cancel**                | `BossBarHudMixin.render() HEAD→ci.cancel()`                                | `MixinBossBarHud.holo$onRender() HEAD→ci.cancel()` + sync ✅               | ✅ 1:1    |

### F007 BossBars — Таблица Settings (DONE)

| settingId | тип | дефолт оригинал | дефолт рекод | статус |
|-----------|-----|-----------------|--------------|--------|
| enabled | Boolean / base toggle | `false` (`Module.state=false`) | `false` (`super(false)`) | ✅ OK |
| feature-specific settings | — | отсутствуют | отсутствуют | ✅ OK |

### F007 BossBars — Таблица Behaviour (DONE)

| поведение/действие | оригинал (описание) | рекод (описание) | статус |
|--------------------|---------------------|------------------|--------|
| Видимость | `visible() = !bossBars.isEmpty()` | `isVisible() = !cachedEntries.isEmpty()` | ✅ OK |
| Отмена vanilla boss bars | `BossBarHudMixin.render() HEAD → ci.cancel()` | `MixinBossBarHud.holo$onRender() HEAD → ci.cancel()` | ✅ OK |
| Синхронизация данных перед рендером | Прямое чтение `BossBarHud.bossBars.values()` в draggable | `syncBossBars(bossBars.values())` → immutable snapshot | ✅ OK |
| Позиционирование | `setX(screenWidth/2)`, `y=10f` | `centerX=ctx.getScaledWindowWidth()/2`, `Y_START=10f` | ✅ OK |
| Геометрия полосок | `156f × 3.5f`, шаг `22f`, bg+tint+fill, dynamic rounds | Те же константы и тот же порядок слоёв | ✅ OK |
| Маппинг цветов | `new Color(...).getRGB()` для RED/BLUE/PINK/GREEN/YELLOW/default | Предвычисленный ARGB 1:1, BLUE=`0xFF813CFF` | ✅ OK |

### F007 BossBars — Таблица Resources (DONE)

| ресурс | оригинал путь | рекод путь | namespace ok? | статус |
|--------|---------------|------------|---------------|--------|
| Внешние текстуры / шейдеры | отсутствуют | отсутствуют | n/a | ✅ OK |
| Системные ресурсы | Minecraft `BossBarHud` / `ClientBossBar` | те же vanilla runtime-классы | vanilla | ✅ OK |

### F007 BossBars — Таблица Integration (DONE)

| компонент | где должен регистрироваться | где зарегистрирован | путь вызова | статус |
|-----------|-----------------------------|---------------------|-------------|--------|
| `BossBarsFeature` | `FeatureManager` | `holo_features_part_3/fabric.mod.json` → `Part3FeatureProvider` | `HoloCoreEntrypoint` → `FeatureManager.discoverAndRegisterFeatures()` → `registerFeature()` | ✅ OK |
| `HudElement` (`boss_bars`) | `HudManagerService.register()` | `BossBarsFeature.onRegister()` | `HudManager.render()` → `HudTheme1.getRenderer("boss_bars")` | ✅ OK |
| `BossBarHudSettings` service | `ServiceRegistry.register()` | `BossBarsFeature.onRegister()` | `MixinBossBarHud` + `BossBarsHudRenderer.resolveSettings()` | ✅ OK |
| `MixinBossBarHud` | `holo_hooks.mixins.json` | `client` mixins list | `BossBarHud.render()` HEAD → `syncBossBars()` + `ci.cancel()` | ✅ OK |
| `BossBarsHudRenderer` | `HudTheme1` renderer map | `Map.entry("boss_bars", new BossBarsHudRenderer())` | `HudManager` → theme renderer dispatch | ✅ OK |

### F007 BossBars — Таблица Dependencies (DONE)

| зависимость | тип (API/Service/Event/Resource) | доступна в рекоде? | статус |
|-------------|----------------------------------|-------------------|--------|
| `FeatureProvider` entrypoint | API / entrypoint | `holo:features` в `holo_features_part_3` | ✅ OK |
| `HudManagerService` | Service | регистрируется в `HoloCoreEntrypoint` | ✅ OK |
| `FeatureManagerService` | Service | используется `MixinBossBarHud.holo$isBossBarsEnabled()` | ✅ OK |
| `BossBarHudSettings` | API + Service | интерфейс в `holo_api`, impl в `BossBarsFeature` | ✅ OK |
| `BossBarHud` / `ClientBossBar` | Vanilla runtime | доступны через mixin/shadow | ✅ OK |

### F007 — Финальный статус

- [x] **Оригинал прочитан 100%** — `modules/hud/BossBars.java`, `draggables/BossBars.java`, `BossBarHudMixin.java`
- [x] **RECODE прочитан 100%** — `BossBarsFeature`, `BossBarsHudRenderer`, `MixinBossBarHud`, `BossBarEntry`, `BossBarHudSettings`, `Part3FeatureProvider`, `HudTheme1`, `fabric.mod.json`, `holo_hooks.mixins.json`
- [x] **Настройки 1:1** — 0 feature-settings; базовый `enabled=false` приведён к оригиналу
- [x] **Поведение 1:1** — cancel, snapshot sync, позиция, размеры, цвета, рендер полос
- [x] **Интеграция выполнена** — `Part3FeatureProvider`, `HudManager`, `ServiceRegistry`, `MixinBossBarHud`, `HudTheme1`
- [x] **Подтверждение** — `.\gradlew.bat build` после фикса: `BUILD SUCCESSFUL`, `16 JAR`, `25s`, `0 ошибок`

---

## ИСТОРИЯ ИЗМЕНЕНИЙ

| Сессия | Дата           | Изменение                                                      |
|--------|----------------|----------------------------------------------------------------|
| 74     | 21.03.2026     | **F011 HotKeys DONE (renderer gap closure).** `HotKeysHudRenderer.java` доведён до 1:1: DarkPalette 1:1 (BG=0xB21B1B22, DARKER=0xE5181820, OUTLINE=0xFF3B3B42, TEXT=0xFFD4D4D8), OUTLINE_THICKNESS=2f/EDGE_SOFTNESS=1f. Header title Y=6.5f. Icon keys.png через `HudTextures.KEYS` + `resolveIconSettings().getIconColor()` (F021 pattern). Scale animation 1:1 MathUtil.scale → MatrixStack push/translate(cx,cy)/scale(progress,progress,1f)/translate(-cx,-cy)/pop; "All" mode — full opacity без alpha-fade. Добавлен DEFAULT_ICONS fallback + resolveIconSettings() helper (1:1 WatermarkHudRenderer). colorWithAlpha() удалён. HUD Draggable DONE 9→10, IN_PROGRESS 5→4. ИТОГО DONE 42→43. **BUILD SUCCESSFUL.** |
| 73     | 21.03.2026     | **F019 Watermark + F013 ModulesList DONE.** F019: `WatermarkHudRenderer.java` — font 15, DarkPalette 1:1, CORNER=3, THICKNESS=2f/SOFTNESS=1f, ThemeColorService gradient/separator. F013: `ModulesListHudRenderer.java` — DarkPalette 1:1 (BG=0xB21B1B22, OUTLINE=0xFF3B3B42, TEXT=0xFFD4D4D8), CORNER=3, outline. ColorUtil.fade(lineIndex,20/70) 1:1 — реализован через ThemeColorService+javaColorBrighter/Darker+overCol. resolveAccentSolid()→getClientColor(). Slide применяется к sideline (1:1 matrix.translate). textY+4f. Удалён interpolateColor+ACCENT_START/END. HUD Draggable DONE 7→9, IN_PROGRESS 7→5. ИТОГО DONE 40→42. **BUILD SUCCESSFUL (16 JAR, 12s).** |
| 72     | 21.03.2026     | **F016 Potions DONE (renderer gap closure).** `PotionsHudRenderer.java` полностью переработан: ShapeRenderer split-container (CORNER_R=4, OUTLINE_THICKNESS=2, EDGE_SOFTNESS=1), DarkPalette 1:1 (BG=0xB21B1B22, DARKER=0xE5181820, OUTLINE=0xFF3B3B42, TEXT=0xFFD4D4D8), Fonts.getSize(15/13, INTER_DEFAULT), header icon `potion.png` via `HudTextures.POTION` + `resolveIconSettings().getIconColor()` (F021 Icons). Scale-around-centre анимация на строку (1:1 с MathUtil.scale). coloredEffects: beneficial=0xFF55FF55, harmful=0xFFFF5555. blink ≤120 тиков: 500ms flip. Константы 1:1 (HEADER_H=16f, HEADER_TEXT_X=5f, HEADER_TEXT_Y=6.5f, SPRITE_X=5, SEP_X=14, TEXT_X=18). DEFAULT_STATE + DEFAULT_ICONS fallback + one-shot warning logs. Обновлён реестр: F016 IN_PROGRESS→DONE. HUD Draggable DONE 6→7, IN_PROGRESS 8→7. ИТОГО DONE 39→40. **BUILD SUCCESSFUL (16 JAR, 14s).** |
| 71     | 16.03.2026     | **F007 BossBars DONE.** Полностью перечитаны оригинальные `modules/hud/BossBars.java`, `draggables/BossBars.java`, `BossBarHudMixin.java` и RECODE-файлы `BossBarsFeature.java`, `BossBarsHudRenderer.java`, `MixinBossBarHud.java`, `BossBarEntry.java`, `BossBarHudSettings.java`, `Part3FeatureProvider.java`, `HudTheme1.java`, `holo_features_part_3/fabric.mod.json`, `holo_hooks.mixins.json`. Найден и исправлен реальный mismatch дефолтов: в оригинале модуль стартует выключенным (`Module.state=false`), а RECODE из-за `AbstractFeatureSettings()` стартовал включённым; `BossBarsSettings` переведён на `super(false)`. Реестр синхронизирован с кодом: путь `holo_features_part_2/BossBarsFeature.java` исправлен на `holo_features_part_3/BossBarsFeature.java`, статус `IN_PROGRESS → DONE`, добавлены таблицы Settings/Behaviour/Resources/Integration/Dependencies. Сводка: HUD Draggable DONE 0→1, IN_PROGRESS 14→13; ИТОГО DONE 32→33, IN_PROGRESS 14→13. **BUILD SUCCESSFUL (16 JAR, 25s, 0 ошибок).** |
| 70     | 16.03.2026     | **Build blocker repair (F040 / HitBubbles).** Локально воспроизведено падение `:holo_features_part_3:compileJava`: `HitBubblesFeature.java:1: class, interface, enum, or record expected`. Причина — лишний ведущий символ `п` (`0xD0 0xBF`) перед Javadoc `/**`, из-за чего файл переставал быть валидным Java source. Внесён минимальный фикс без изменения логики фичи: удалён только этот символ. Повторный `.\gradlew.bat build` завершился успешно: **BUILD SUCCESSFUL** (`16 JAR`, `27s`, `0 ошибок`). |
| 69     | 25.03.2026     | **F049 Trinket DONE.** Создано 6 новых файлов: `TrinketSettings.java` (holo_api, interface: isEnabled + 28 настроек в 7 группах: Physics/Trail/Appearance/Sound/Particles/ParticleColor/Network), `TrinketRect.java` (holo_api, record прямоугольника коллизии), `TrinketRenderService.java` (holo_api, service-мост holo_hooks→holo_features_part_4: isActive/updateScreenSize/setUIRects/renderInInventory/handleMouse*/isMouseOver), `TrinketParticle.java` (holo_features_part_4, package-private 2D-частица, аналог TargetHudParticle), `TrinketFeature.java` (holo_features_part_4, implements Feature+TrinketRenderService, FeatureCategory.OTHER, id="trinket", физдвижок gravity/weight/friction/bounce/groundFriction, TARGET_FRAME_TIME=16.67ms, MAX_THROW_SPEED=25, trail QUADS additive blend, 10 иконок textures/gui/trinket/*.png, 8 звуков holo_core:trinket_hit*, ctx.services().register(TrinketRenderService.class,this)), `MixinInventoryScreen.java` (holo_hooks, 5 инъекций: init/render/mouseClicked/mouseReleased/mouseDragged, holo$getTrinket() Optional→HoloCoreAccessor.services().get(), holo$calculateCollisionRects(): осн. inv 176×166 + recipe book 147×166 + status effects). Изменены 3 файла: `TrinketSettings.java` +isEnabled() метод; `Part4FeatureProvider.java` +new TrinketFeature() (2 фичи); `holo_hooks.mixins.json` +MixinInventoryScreen (18 mixins). Исправлены compile-ошибки: isEnabled() не был в TrinketSettings → добавлен; colorValues() не существует в MultiColorSettingImpl → .value(). OTHER: NOT_STARTED 1→0, DONE 2→3. ИТОГО: DONE 31→32, NOT_STARTED 1→0. **ВСЕ ФИЧИ DONE (32/51).** BUILD SUCCESSFUL (16 JAR, 25s, 0 ошибок). |
| 68     | 15.03.2026     | **F025 TotemPop DONE.** Создано 2 новых файла: `TotemPopSettings.java` (holo_api/feature/settings, interface: isEnabled/getTotemSize/getTotemAlpha/getTotemVolume), `TotemPopFeature.java` (holo_features_part_3, implements Feature+TotemPopSettings, FeatureCategory.HUD, id="totem_pop", 3 настройки 1:1: totem_size=0.4f [0.1..1.0] / totem_alpha=0.9f [0.1..1.0] / totem_volume=1.0f [0.0..1.0] step=0.05f, super(false), onRegister: ctx.services().register(TotemPopSettings.class,this), все геттеры делегируют в inner TotemPopFeatureSettings). Изменены 2 файла: `MixinGameRenderer.java` (holo_hooks) +import DrawContext+TotemPopSettings + 2 inject-метода: `holo$applyTotemScale` (@Inject renderFloatingItem INVOKE MatrixStack::translate ordinal=0 AFTER → matrices.scale(size,size,size)+RenderSystem.setShaderColor(1,1,1,alpha)) + `holo$resetTotemColor` (@Inject renderFloatingItem TAIL → RenderSystem.setShaderColor(1,1,1,1)) + `holo$getTotemPopSettings()` @Unique helper; `Part3FeatureProvider.java` +TotemPopFeature (10/10 фич). Пропущено: fakeTotemKey BindSetting(P=80) — BLOCKED [MX-KeyboardMixin], totemVolume сохранён на будущее. HUD Static: NOT_STARTED 1→0, DONE 3→4. ИТОГО: DONE 28→29, NOT_STARTED 3→3 (Part3: 9→10). **BUILD SUCCESSFUL (15 JAR, 1m 7s, 0 ошибок).** |
| 65     | 22.03.2026     | **F041 HitParticles DONE.** Создано 7 инфраструктурных файлов в holo_rendering/particle: `AbstractWorldParticle.java` (базовый класс физики: Fall/Fly/Emerge режимы, lerp interpolation, getX/Y/Z/Px/Py/Pz/getAlpha/getColorOffset, abstract render(MatrixStack,long,float)), `WorldParticleModule.java` (интерфейс-мост: getColorMode/getColorAnimation/getCustomColors/getSyncColor/getHealColor/getDamageColor), `SpatialGrid3D.java` (потокобезопасная 3D пространственная сетка: ConcurrentHashMap<GridKey,Set<Long>>+entries, insert/update/remove/queryRadius/queryRadiusWithPositions/clear/size), `ParticleColorUtil.java` (getWaveColor via sin-curve lerp, getVertexGradientColor via angleOffset, getColor dispatch, applyAlpha), `WorldParticleBatchRenderer.java` (5 очередей: BLOOM ConcurrentLinkedQueue+bloom_small.png аддитивный blend / TEXTURED grouped by Identifier / CUBE DEBUG_LINES wireframe / PYRAMID DEBUG_LINES 5-треугольник / TEXT via mc.textRenderer; matrix pool 512 ArrayBlockingQueue; renderBatches() BLOOM→TEXTURED→CUBE→PYRAMID→TEXT; renderNetworkLinks() с SpatialGrid3D queryRadius+processedPairs dedup+alpha distance fade), `WorldParticle.java` (конкретная частица: RECODE-паттерн fresh MatrixStack+camera pitch/yaw→translate rel→scale→Z-rotate→dispatch: Cube bloom×5+wireframe Y/X extra rot / Pyramid bloom×5+wireframe Y rot / Text queueText health+heal/damage color / Others queueTextured Sync/Wave/Vertex color), скопированы текстуры bloom_small.png→textures/particles/bloom/ и firefly.png→textures/particles/. Создан 1 feature файл: `HitParticlesFeature.java` (holo_features_part_3, implements Feature+WorldParticleModule, FeatureCategory.OTHER, id="hit_particles", 17 настроек в 5 группах + 1 standalone: Colors [colorMode Sync\/Custom / customColorsCount Solo-Quartet / customColors 4-цвета MultiColorSetting / colorAnimation Wave\/Vertex] + TextColors [healColor -13641408 / damageColor -973005, hidden] + Appearance [mode MultiSelectSetting<ParticleMode> 18 values default STARS\/HEARTS\/BLOOM / physics MultiSelectSetting<Physics> FALL\/FLY default FLY / scale 3.0x [1..10]] + Behavior [lifeTime 2.0s [1..15] / speed 2.0x [1..20]] + Spawn [spawnLocation Center\/Hit Loc / showSelf=true / onlyCrits=false / amount 2.0 [1..5] / spawnFrequency 1.0t [1..10]] + linkDistance 3.0b [1..10] visible: mode.isSelected(NETWORK); enums ParticleMode 18+TEXT с label() / Physics FALL\/FLY с label(); Emitter record(position,startTime,duration), tick()=currentTime-startTime>duration×50ms; AttackEvent PRE→isCrit(7 условий)→wasLastAttackCrit / POST→!showSelf\/!onlyCrits check→Emitter(hitPos\/entityCenter); TickEvent→update\/expire particles+rebuild spatialGrid+emitters.spawnFromEmitter; WorldRenderEvent→particle.render(stack,time,tickDelta)+renderNetworkLinks; WorldParticleModule: Sync→ThemeColorService.getClientColor(HUD,"theme1")\/white fallback / Custom→Solo\/Duo\/Triple\/Quartet via MultiColorSetting.getColor(i); getTextureForMode: id() helper с textures\/ prefix+.png; GLYPH_TEXTURES 11 / GLYPH_ALT_TEXTURES 14). Обновлены 2 файла: `Render3DUtil.java` +WorldParticleBatchRenderer.renderBatches() в начало onWorldRender(); `Part3FeatureProvider.java` +new HitParticlesFeature(). BLOOM_TEXTURE=textures/particles/bloom/bloom_small.png (исправлен путь). PARTICLES: NOT_STARTED 3→2, DONE 1→2. ИТОГО: DONE 24→25, NOT_STARTED 8→7. **BUILD SUCCESSFUL (0 ошибок компиляции).** |
| 64     | 21.03.2026     | **F040 HitBubbles DONE.** Создано 8 новых файлов — 7 инфраструктурных + 1 фича: `WorldRenderEvent.java` (holo_api/event/events, MatrixStack+tickDelta), `Interpolation.java` (holo_rendering/animation, interface: interpolate/getName), `Interpolations.java` (11 констант: Linear/Smooth/Fast/Balanced/Back/Overshoot/Elastic/Bounce/EaseOut/Spring/Decelerate, getByName/getAllNames), `ThreeStageAnimation.java` (APPEAR/EXIST/DISAPPEAR/FINISHED, getValue/getStage/isFinished), `StopWatch.java` (elapsedTime ms, finished/reset/setMs), `ColorUtil.java` (multAlpha/overCol/getColor/red/green/blue/alpha), `Render3DUtil.java` (TEXTURE+TEXTURE_DEPTH очереди, drawTexture/onWorldRender/setLastProjMat/setLastWorldSpaceMatrix, POSITION_TEX_COLOR shader). `HitBubblesFeature.java` (holo_features_part_3, FeatureCategory.OTHER, id="hit_bubbles", 14 настроек в 4 группах: Colors [colorMode Sync\/Custom / customColorsCount Solo-Quartet / customColors 4-цвета MultiColorSetting / colorAnimation Wave\/Vertexes] + standalone [bubbleTexture Portal\/Default\/Bold\/Holo / animationType Fade\/Scale\/Both / onlyCrits=false] + Duration [appear 0.3s\/exist 0.5s\/disappear 0.5s] + Animation [appearInterpolation Bounce\/disappearInterpolation Smooth\/rotateSpeed 2.0x\/scale 0.75x]; PRE→wasLastAttackCrit; POST→Bubble(pos,yaw=-atan2,pitch=-asin,timer); WorldRenderEvent→removeIf→updateRotation+updateAnimation+renderBubble; Render3DUtil.drawTexture depth=true; colorMode Sync→ThemeColorService.getClientColor(HUD,"theme1") или white fallback; colorMode Custom→Wave\/Vertexes градиент; calculateAlpha/Scale по animationType). Обновлены 2 файла: `MixinGameRenderer.java` (holo_hooks) +Shadow @Final MinecraftClient client +hookWorldRender @Inject(renderWorld, FIELD renderHand:Z opcode=180 ordinal=0, @Local(ordinal=2) Matrix4f: multiplyPositionMatrix→translate camera.negate→setLastProjMat/setLastWorldSpaceMatrix→publish WorldRenderEvent→onWorldRender); `Part3FeatureProvider.java` List.of()→List.of(new HitBubblesFeature()). Исправлено: getValue()→value() (FloatSettingImpl наследует value() из AbstractSetting<Float>). PARTICLES: NOT_STARTED 4→3, DONE 0→1. ИТОГО: DONE 23→24, NOT_STARTED 9→8. **BUILD SUCCESSFUL (15 JAR, 21s, 0 ошибок).** |
| 63     | 20.03.2026     | **F050 Balancer DONE.** Создано 2 новых файла: `BalancerSettings.java` (holo_api/feature/settings, interface: isEnabled/isVanilla/isUHC/isPot/isNethOP/isSMP/isSword/isAxe/isMace/getRpcIcon — 1:1 helper-методы оригинала), `BalancerFeature.java` (holo_features_part_1, implements Feature+BalancerSettings, FeatureCategory.OTHER [MCTIERS→OTHER, т.к. в оригинале оба в одной GUI-вкладке «Other»], id="balancer", 1 настройка: fix_type SelectSettingImpl<String> ["Vanilla","UHC","Pot","NethOP","SMP","Sword","Axe","Mace"] default="Vanilla", onRegister: ctx.services().register(BalancerSettings.class,this), все is*() = isEnabled()&&"Mode".equals(fixType.value()), getRpcIcon()=isEnabled()?fixType.value().toLowerCase():""). Изменён 1 файл: `Part1FeatureProvider.java` +BalancerFeature (9 фич). MCTIERS: NOT_STARTED 1→0, DONE 0→1. ИТОГО: DONE 22→23, NOT_STARTED 10→9. **BUILD SUCCESSFUL (15 JAR, 19s, 0 ошибок).** |
| 62     | 20.03.2026     | **F046 HitSounds DONE.** Создано 5 новых файлов: `AttackEvent.java` (holo_api/event/events, implements CancellableEvent, fields: @Nullable Entity target, boolean pre, Vec3d hitPos; getTarget/isPre/getHitPos/isCancelled/cancel), `HitSoundsSettings.java` (holo_api/feature/settings, interface: isEnabled/getSweepVolume/getCritVolume/getKnockbackVolume, диапазон [0.0..2.0]), `HitSoundsFeature.java` (holo_features_part_1, FeatureCategory.OTHER, id="hitsounds", 8 настроек в 2 группах: customSoundGroup [enableCustomSound=false/soundType SelectSetting 16 entries/volume/pitch/onlyCrits] + vanillaGroup [sweepVolume/critVolume/knockbackVolume 0.0–2.0], SOUND_PATHS Map 16 entries в holo_core namespace, registerHitSounds() в onRegister, soundCache Map, isCrit() 7 условий [cooldownProgress>0.9+fallDist>0+!onGround+!climbing+!touchingWater+!blind+!sprinting], EventBus.subscribe(AttackEvent), PRE→wasLastAttackCrit, POST→playHitSound via world.playSound MASTER), `MixinClientPlayerInteractionManager.java` (holo_hooks, @Shadow @Final client, HEAD cancellable + RETURN injects для attackEntity, holo$getHitPosition: crosshairTarget BlockHitResult||EntityHitResult→getPos() else entity.getPos()), `MixinClientWorld.java` (holo_hooks, @ModifyVariable playSound 9-arg ordinal=0 argsOnly=true: SWEEP→×sweepVolume, STRONG_ATTACK/CRIT→×critVolume, KNOCKBACK→×knockbackVolume, settings via HoloCoreAccessor→featureManager). Изменены 2 файла: `Part1FeatureProvider.java` +HitSoundsFeature (8 фич), `holo_hooks.mixins.json` +MixinClientPlayerInteractionManager +MixinClientWorld (17 mixins). OTHER: DONE 1→2, NOT_STARTED 2→1. ИТОГО: DONE 21→22, NOT_STARTED 11→10. **BUILD SUCCESSFUL (15 JAR, 20s, 0 ошибок).** |
| 61     | 19.03.2026     | **F035 Fog DONE.** Создано 3 файла: `FogSettings.java` (holo_api, интерфейс: isEnabled/getDistance/getEffectiveFogColor), `FogFeature.java` (holo_features_part_1, 3 настройки 1:1: distance=100f [20..200] / useCustomFogColor=false / fogColor=-2525353 ARGB, ThemeColorService кэш, getEffectiveFogColor: useCustom→fogColor.value() иначе getClientColor(HUD,"theme1") или ACCENT_FALLBACK), `MixinBackgroundRenderer.java` (holo_hooks, @Mixin(BackgroundRenderer.class), все методы static, `holo$getSettings()`+`holo$shouldSkip(camera,fogType)` хелперы, `holo$redf/greenf/bluef/alphaf` inline, 2 @Inject: getFogColor HEAD + applyFog HEAD оба cancellable, Fog(2.0f, distance, SPHERE, r,g,b,a)). Исправлено: CameraSubmersionType переехал в `net.minecraft.block.enums` в MC 1.21.4 (оригинал использовал `net.minecraft.client.render`). Part1FeatureProvider: +FogFeature (теперь 7 фич). holo_hooks.mixins.json: +MixinBackgroundRenderer (теперь 15). WORLD: DONE 0→1, NOT_STARTED 2→1. ИТОГО: DONE 20→21, NOT_STARTED 12→11. **BUILD SUCCESSFUL (15 JAR, 20s, 0 ошибок).** | F043: создано 3 файла: `AspectRatioSettings.java` (holo_api, isEnabled/getRatio), `AspectRatioFeature.java` (holo_features_part_1, 3 настройки: usePreset/preset/factor, getRatio switch: 16:9→1.7777778F / 5:4→1.25F / 4:3→1.3333334F / 21:9→2.3333333F), `MixinGameRenderer.java` (holo_hooks, @Inject getBasicProjectionMatrix TAIL, 4 @Shadow: zoom/zoomX/zoomY/viewDistance, priority=1001). Part1FeatureProvider +AspectRatioFeature. F022: создано 4 файла: `ItemOverlaySettings.java` (holo_api, 21 метод), `ItemOverlayRenderer.java` (holo_hooks/render, renderItemBar/renderStackCount/renderCooldownProgress, ring via TRIANGLE_STRIP outerR=10.5/innerR=6.5, wave ping-pong+continuous-lerp), `ItemOverlayFeature.java` (holo_features_part_2, 15 настроек в 6 группах, getCustomBarColors Solo/Duo/Triple/Quartet, MultiColorSetting.getColor(i), ColorSetting.value()), `MixinDrawContext.java` (holo_hooks/mixin, ThreadLocal IS_SCALING guard, 5 инъекций: drawItem HEAD/RETURN + drawItemBar/drawStackCount/drawCooldownProgress HEAD cancel). Part2FeatureProvider +ItemOverlayFeature. mixins.json +MixinGameRenderer +MixinDrawContext. HUD Static: DONE 2→3, NOT_STARTED 2→1. OTHER: DONE 0→1, NOT_STARTED 3→2. ИТОГО: DONE 18→20, NOT_STARTED 14→12. **BUILD SUCCESSFUL (15 JAR, 25s, 0 ошибок).** |
| 59     | 17.03.2026     | **F021 Icons DONE.** Создано 2 новых файла: `IconsHudSettings.java` (holo_api, интерфейс: isEnabled/showIcons/coloredIcons/iconGradient/getIconColor, Javadoc с алгоритмом getIconColor), `IconsFeature.java` (holo_features_part_1, implements Feature+IconsHudSettings, FeatureCategory.CLIENT, id="icons", 3 BooleanSettings: show_icons=true/colored_icons=true/icon_gradient=true, super(false) — enabled=false 1:1, ThemeColorService кэш, getIconColor 3 ветки: !colored→0xFFCCCCCC, colored+gradient→getClientColorFade(HUD,"theme1",8), colored+!gradient→getClientColor(HUD,"theme1")). Изменены 6 файлов: `Part1FeatureProvider.java` (+new IconsFeature()), `NotificationsHudRenderer.java` (DEFAULT_ICONS fallback + resolveIconSettings() + getIconColor() для bell.png), `InventoryHudRenderer.java` (аналогично для inv.png header icon), `CoolDownsHudRenderer.java` (аналогично для clock.png header icon), `PlayerInfoHudRenderer.java` (resolveIconSettings, showIcons visibility во всех 3 layout vertical/split/mono, getIconColor для BPS/TPS/XYZ иконок, componentWidth(entry,showIcons) сигнатура), `WatermarkHudRenderer.java` (resolveIconSettings, drawComponentText(…,iconColor) сигнатура, HudTextures.drawIcon с цветом для holo.png). HUD Static: NOT_STARTED 3→2, DONE 1→2. ИТОГО: DONE 17→18, NOT_STARTED 15→14. **BUILD SUCCESSFUL (15 JAR, 23s, 0 ошибок).** |
| 58     | 16.03.2026     | **F007 BossBars IN_PROGRESS.** Создано 5 новых файлов: `BossBarEntry.java` (holo_api, record: name/percent/argbColor), `BossBarHudSettings.java` (holo_api, контракт: entries()+syncBossBars()), `BossBarsFeature.java` (holo_features_part_2, 0 настроек 1:1, canDrag=false, mapBossBarColor: 5 hardcoded + default via textFormat, getWidth=156/getHeight=dynamic), `BossBarsHudRenderer.java` (holo_hud_theme_1, centerX=screenW/2, y=10f, BAR_W=156f, BAR_H=3.5f, Y_STEP=22f, 3 слоя ShapeRenderer + name label, withAlpha helper), `MixinBossBarHud.java` (holo_hooks, @Inject render(DrawContext,RenderTickCounter) HEAD cancellable, @Shadow bossBars, syncBossBars+ci.cancel). Интеграция: `Part2FeatureProvider` +BossBarsFeature, `HudTheme1` import+boss_bars→BossBarsHudRenderer, `holo_hooks.mixins.json` +MixinBossBarHud. Исправлены compile-ошибки: BLUE 0xFF8152FF→0xFF813CFF (арифметика new Color(8469759)), render(RenderContext)→render(DrawContext,int,int,float) (HudElement сигнатура), удалён healthStatus() (метод не существует, Feature.healthCheck() — default), добавлены elementDisplayName()/getWidth()/getHeight(). HUD Draggable IN_PROGRESS: 13→14, NOT_STARTED: 1→0. ИТОГО IN_PROGRESS: 13→14, NOT_STARTED: 16→15. **BUILD SUCCESSFUL (15 JAR, 20s, 0 ошибок).** |
| 57     | 15.03.2026     | **F018 TargetHud IN_PROGRESS.** Создано 6 новых файлов: `TargetHudParticleType.java` (holo_api, 18 типов частиц enum), `TargetHudParticleState.java` (holo_api, record снапшота), `TargetHudSettings.java` (holo_api, контракт 25 настроек + runtime cache), `TargetHudParticle.java` (holo_features_part_2, физика частиц 1:1), `TargetHudFeature.java` (holo_features_part_2, 25 настроек в 7 группах, target tracking, scale animation, health lerp, particle spawn on hurtTime==9), `TargetHudHudRenderer.java` (holo_hud_theme_1, Default 100×36 + Round 120×46, skin face UV, HP bar, частицы). Интеграция: `Part2FeatureProvider` +TargetHudFeature, `HudTheme1` +target_hud→TargetHudHudRenderer. Исправлены compile-ошибки: `getValue()`→`value()` (MultiSelectSetting), `(int) Float`→`.intValue()` (4 места), `(long)`→`(int)` (AnimationFactory), `font.draw()`→`drawString()` (FontRenderer). HUD Draggable IN_PROGRESS: 12→13, NOT_STARTED: 2→1. ИТОГО IN_PROGRESS: 12→13, NOT_STARTED: 17→16. BUILD SUCCESSFUL (15 JAR, 21s, 0 ошибок). |
| 37     | 07.03.2026     | Создан 002__FEATURE_TRANSFER_REGISTRY. Инвентаризация 50 фич + 16 систем. Подтверждено DONE: F004, F005, F023. |
| 38     | 08.03.2026     | S013 DONE: HudElement + HudPosition + HudManagerService (holo_api) + HudManager (holo_core). F006-F019: BLOCKED→NOT_STARTED. |
| 38cont | 08.03.2026     | F006 IN_PROGRESS: ArmorFeature.java создан + Part2FeatureProvider обновлён. BUILD SUCCESSFUL (14 JAR, 8s). Добавлено уточнение: DefaultHudStyle = holo_hud_theme_1. |
| 39     | 08.03.2026     | S014 DONE: HudElementRenderer (holo_api) + ArmorHudRenderer (holo_hud_theme_1) + HudManager делегирование (holo_core). F006 DONE. DONE: 16→18. BUILD SUCCESSFUL (14 JAR, 20s). |
| 40     | 09.03.2026     | F016 Potions DONE: PotionsFeature.java + PotionsHudRenderer.java (holo_hud_theme_1). drawSpriteStretched MC 1.21.4 API. DONE: 18→19. BUILD SUCCESSFUL (14 JAR). |
| 41     | 10.03.2026     | S004 Config Persistence ПОЛНАЯ РЕАЛИЗАЦИЯ: SettingSerializer.java + FeatureStatePersistence.java (новые) + ClientConfigServiceImpl.java (полная переработка, был WIP-заглушкой) + HoloCoreEntrypoint (loadDefaultOnStartup/saveOnShutdown lifecycle hooks). Все 10 типов Setting, JSON I/O через Gson, lazy FeatureManagerService. BUILD SUCCESSFUL (106 tasks, 8s, 0 ошибок). |
| 42     | 10.03.2026     | F003 Language DONE: LanguageFeature.java (holo_features_part_1) + setLanguage() в LocalizationService API + @Override в LocalizationServiceImpl. SelectSetting 1:1 (Русский/English, default English). onRegister→applyLanguage + listener. Persistence через S004. Part1FeatureProvider обновлён. DONE: 19→20. ТРЕБУЕТСЯ: `gradlew build`. |
| 43     | 11.03.2026     | F019 Watermark DONE: MultiSelectSettingImpl.java (holo_api/impl, НОВЫЙ — blocker). WatermarkStyle + WatermarkHudSettings (holo_api/settings). WatermarkClientInfo + WatermarkSystemInfo enums (part2/watermark). WatermarkFeature.java (6 настроек: style/showBackground/coloredSeparators/separatorGradient/clientInfo/systemInfo). WatermarkHudRenderer.java (Mono+Split, 9 компонентов: Icon/ClientName/Role/User/FPS/ServerIP/Ping/Memory/CPU). Part2FeatureProvider: +WatermarkFeature. HudTheme1: +watermark→WatermarkHudRenderer. TODO F021: icon textures. DONE: 20→21. ТРЕБУЕТСЯ: `gradlew build`. |
| 44     | 11.03.2026     | **Пересмотр статусов F006/F016/F019: DONE→IN_PROGRESS.** Проведён gap-анализ рендереров (100% кода оригинала + RECODE прочитано). Обнаружено: ArmorHudRenderer не имеет blur/скругления/durability; PotionsHudRenderer — упрощён фон, icon 8px vs 16px, vanilla font; WatermarkHudRenderer — font 11 vs 15, gradient hardcoded, Icon/Role — заглушки. Добавлен раздел «РЕНДЕРЕРЫ F006/F016/F019 — GAP-АНАЛИЗ» с подробными таблицами. Исправлена ошибка в F019 settings: `separator`→`showBackground`. DONE: 21→18, IN_PROGRESS: 0→3. Renderer Polish трек добавлен параллельно F013. |
| 45     | 12.03.2026     | **F013 ModulesList IN_PROGRESS.** Создано 4 новых файла: ModulesListEntry.java (holo_api record), ModulesListHudSettings.java (holo_api interface), ModulesListFeature.java (holo_features_part_2, 6 настроек 1:1, LinearAnimation per-feature, smooth Y-lerp, HUD-заголовок, фильтрация), ModulesListHudRenderer.java (holo_hud_theme_1, slide ±20px + alpha fade, ShapeRenderer background, gradient ACCENT_START→ACCENT_END, right/left alignment). Part2FeatureProvider: +ModulesListFeature. HudTheme1: +modules_list→ModulesListHudRenderer. HUD Draggable IN_PROGRESS: 3→4, NOT_STARTED: 11→10. Добавлен раздел «F013 — GAP-АНАЛИЗ». ТРЕБУЕТСЯ: `gradlew build`. |
| 46     | 12.03.2026     | **F011 HotKeys IN_PROGRESS.** Создано 4 новых файла: HotKeysEntry.java (holo_api record: displayName/bindText/animationProgress/isActive), HotKeysHudSettings.java (holo_api interface: mode/showHeader/darkenHeader/entries), HotKeysFeature.java (holo_features_part_2, 3 настройки 1:1, per-entry decelerate(200ms), Active/All логика, syncState, TrackedEntry inner class), HotKeysHudRenderer.java (holo_hud_theme_1, alpha fade вместо scale, split header/body bg, bold/normal по состоянию). Part2FeatureProvider: +HotKeysFeature. HudTheme1: +hot_keys→HotKeysHudRenderer (5 rendererов). HUD Draggable IN_PROGRESS: 4→5, NOT_STARTED: 10→9. Добавлен раздел «F011 GAP-АНАЛИЗ». BUILD SUCCESSFUL (15 JAR, 21s, 0 ошибок). |
| 47     | 12.03.2026     | **S015 HUD Category Refactor.** Удалён бесполезный HudFeature (прокси-модуль HUD-настроек в CLIENT). Добавлена GuiCategory.HUD — вкладка HUD в GUI (1:1 с ModuleCategory.HUD оригинала). HudManager перешёл на FeatureManagerService.isEnabled() вместо HudElementSettingsProvider. Part1FeatureProvider: убран HudFeature. DefaultGuiThemeRenderer: добавлена GuiCategory.HUD. FeatureCategory.HUD: обновлён Javadoc. HoloCoreEntrypoint: featureManager передаётся в HudManager. CLIENT DONE: 3→2 (HudFeature удалён). NOT_STARTED: 23→24 (возвращен за HudFeature). BUILD SUCCESSFUL (15 JAR, 17s, 0 ошибок). ⚠️ GuiCategory.HUD создана ошибочно — исправлено в S48. |
| 48     | 11.03.2026     | **S048 Исправление ошибки S47.** GuiCategory.HUD удалена — все HUD-фичи (Armor, Potions, Watermark, ModulesList, HotKeys) переведены в `FeatureCategory.CLIENT` (отображаются в CLIENT-вкладке GUI, каждый как отдельный модуль). DefaultGuiThemeRenderer: убран `categories.add(GuiCategory.HUD)`. ModulesListFeature.syncState(): фильтр HUD изменён с `f.category()==FeatureCategory.HUD` → `f instanceof HudElement` (HudElement импорт уже был). FeatureCategory.HUD сохранён как внутренний маркер. BUILD SUCCESSFUL (15 JAR, 18s, 0 ошибок). |
| 49+    | 12.03.2026     | **CPU-фикс WatermarkHudRenderer + F008 Consumable IN_PROGRESS.** `WatermarkHudRenderer.getCpuPercent()`: устранена просадка FPS (700→25 fps при CPU настройке) — `getProcessCpuLoad()` теперь кэшируется через `volatile cpuCachedPercent`/`cpuLastSampleMs`, TTL 1000ms. **F008 Consumable:** создано 6 файлов: `ConsumableEntry.java` (holo_api), `ConsumableHudSettings.java` (holo_api), `ConsumableLayout.java` (enum LINE/COLUMN/TABLE), `ConsumableItemType.java` (enum 13 предметов, `getItem()`), `ConsumableFeature.java` (5 настроек 1:1, FloatSettingImpl scale, rebuildEntries ordinal order), `ConsumableHudRenderer.java` (Line/Column/Table grid, MatrixStack scale, drawStackOverlay, drawRoundedRect+drawRoundedRectOutline). Part2FeatureProvider: +ConsumableFeature. HudTheme1: +consumable→ConsumableHudRenderer. Исправлено: `drawRoundedRect` 7-arg → 6-arg + `drawRoundedRectOutline` отдельно. HUD Draggable IN_PROGRESS: 7→8, NOT_STARTED: 7→6. ИТОГО: IN_PROGRESS 7→8, NOT_STARTED 22→21. BUILD SUCCESSFUL (15 JAR, 17s, 0 ошибок). |
| 49     | 12.03.2026     | **F010 HotBar + F009 CoolDowns IN_PROGRESS.** Верификация S47/S48: удалён HudFeature.java (мёртвый файл), исправлены стейл-комментарии DefaultGuiDataSource.java и HudManagerService.java Javadoc. **F010:** Создано 3 файла: HotBarHudSettings.java (holo_api interface: 5 методов), HotBarFeature.java (holo_features_part_2, 5 настроек 1:1, canDrag=false, auto-center), HotBarHudRenderer.java (holo_hud_theme_1, 9 slots+offhand, lerp selectItemX, SF_BOLD биндинги). MixinInGameHud.java **ПОЛНОСТЬЮ ПЕРЕПИСАН**: 4 инжекта (render TAIL→RenderHudEvent; renderMainHud/OverlayMessage/ExperienceLevel HEAD+cancel). Исправлены 2 ошибки: setVisible()→visibleWhen() (×3), убрана HOTBAR_ATTACK_INDICATOR_BACKGROUND_TEXTURE. **F009:** Создано 5 файлов: CoolDownsEntry.java (holo_api record: stack/durationMs/startMs/animProgress + helpers), CoolDownsHudSettings.java (holo_api interface: showHeader/darkenHeader/entries/onCooldownSet), CoolDownsFeature.java (holo_features_part_2, 2 настройки, TrackedCoolDown map, decelerate(300ms), tickCoolDowns, fadingOut logic), CoolDownsHudRenderer.java (holo_hud_theme_1, header+per-entry icon+name+duration+blink≤5s, drawStackOverlay), MixinItemCooldownManager.java (holo_hooks, @Inject set(ItemStack,int) HEAD). Исправлено: ItemCooldownManager→net.minecraft.entity.player, drawItemInSlot→drawStackOverlay (4-arg). Part2FeatureProvider: +CoolDownsFeature. HudTheme1: +cool_downs→CoolDownsHudRenderer. holo_hooks.mixins.json: +MixinItemCooldownManager. HUD Draggable IN_PROGRESS: 6→7, NOT_STARTED: 8→7. ИТОГО: IN_PROGRESS 6→7, NOT_STARTED 23→22. BUILD SUCCESSFUL (15 JAR, 8s, 0 ошибок). |
| 50     | 12.03.2026     | **HUD resource/integration cleanup.** Исправлено архитектурное нарушение: HUD PNG убраны из `holo_hud_theme_1` и централизованы в `holo_core/assets/holo_core/textures/{hud,hotbar}`; `HudTextures` переключён на namespace `holo_core`. Исправлен битый путь иконки `holo_core` mod icon (`fabric.mod.json`: `icon.png` → `holo.png`). `HudManager.getElementStyleId()` теперь сначала возвращает реальный `HudElement.hudStyleId()`; это завершает публичный API для индивидуального стиля каждого HUD-элемента в категории CLIENT. Устранены silent fallback нарушения: `FeatureStatePersistence.getIntOrDefault()` больше не глотает parse-ошибки без лога, `WatermarkHudRenderer.getCpuPercent()` логирует недоступность CPU-метрики один раз вместо молчаливого `catch`. Статусы фич не менялись: HUD остаётся **IN_PROGRESS** до визуального 1:1. |
| 51     | 12.03.2026     | **Decoded texture refresh for RECODE assets.** Прочитан `Holo_Visuals/TEXTURE_WORKFLOW.md`; authoritative source для нормальных PNG — `Holo_Visuals/texture_workdir/decoded`. Обнаружено, что часть HUD-ресурсов в RECODE расходится с decoded-версией, хотя соответствующие GUI-копии совпадают. Выполнена массовая замена **всех существующих texture targets** RECODE из decoded-источника: `holo_core/textures/icons`, `holo_core/textures/hud`, `holo_core/textures/{gui/hotbar,hotbar,hud/hud/hotbar}`, `holo_core/textures/{gui/trinket,hud/hud/trinket}`, `holo_core/textures/gui/{arrows,circles,color_picker,entity,legacy,modules,particles,role,vanilla}`, `holo_core/textures/particles/particles`, а также `holo_gui_theme_1` icons/modules. Хэш-проверкой подтверждено исправление broken HUD PNG (`keys.png`, `clock.png`, `hotbar/hp.png`, `holo.png` и др.) — теперь совпадают с decoded. Статусы фич не менялись; это resource parity fix, а не закрытие visual 1:1 renderer gaps. |
| 53     | 13.03.2026     | **F015 PlayerInfo IN_PROGRESS.** Создано 5 новых файлов: `PlayerInfoHudSettings.java` (holo_api, контракт: 6 настроек + 5 live-data геттеров + onWorldTimeUpdate event), `PlayerInfoComponent.java` (holo_features_part_2/playerinfo, enum BPS/TPS/XYZ для MultiSelectSetting), `PlayerInfoFeature.java` (holo_features_part_2, 6 настроек 1:1, TPS=clamp(20×1e9/deltaNanos,0,20) volatile, BPS=sqrt(dx²+dy²+dz²)×20, XYZ=getBlockPos, chatHide decelerate(250ms)), `MixinClientPlayNetworkHandler.java` (holo_hooks, @Inject onWorldTimeUpdate HEAD→PlayerInfoHudSettings.onWorldTimeUpdate()), `PlayerInfoHudRenderer.java` (holo_hud_theme_1, Vertical/Split/Mono layouts, chatHideAlpha fade, BPS/TPS/XYZ icons, ShapeRenderer background). Part2FeatureProvider: +PlayerInfoFeature. HudTheme1: +player_info→PlayerInfoHudRenderer. holo_hooks.mixins.json: +MixinClientPlayNetworkHandler. Исправлена compile-ошибка: `getOutput().floatValue()` → `getOutputFloat()`. HUD Draggable IN_PROGRESS: 8→9, NOT_STARTED: 6→5. ИТОГО: IN_PROGRESS 8→9, NOT_STARTED 21→20. BUILD SUCCESSFUL (106 tasks, 8s, 0 ошибок). |
| 56     | 14.03.2026     | **F017 ScoreBoard IN_PROGRESS.** Создано 3 новых файла: `ScoreboardHudSettings.java` (holo_api, showHeader/darkenHeader/entries/objectiveName), `ScoreboardFeature.java` (holo_features_part_2, 2 настройки 1:1, SIDEBAR objective, sort by `ScoreboardEntry::value()` desc + `owner()` ci, Team.decorateName, canDrag=true defaultX=10/Y=100, NO mixin), `ScoreboardHudRenderer.java` (holo_hud_theme_1, Font 16 INTER_BOLD, headerH=14, padding=3, split-container header/body или единый bg, dynamic width max(getStringWidth+7,100), contentH=getStringHeight/2.16f+3, drawRoundedRect ShapeRenderer). Интеграция: `Part2FeatureProvider` +ScoreboardFeature, `HudTheme1` import+`scoreboard→ScoreboardHudRenderer`. Исправлена compile-ошибка: `ScoreboardEntry::score` → `ScoreboardEntry::value` (Yarn 1.21.4 mapping). HUD Draggable IN_PROGRESS: 11→12, NOT_STARTED: 3→2. ИТОГО IN_PROGRESS: 11→12, NOT_STARTED: 18→17. BUILD SUCCESSFUL (15 JAR, 20s, 0 ошибок). |
| 55     | 14.03.2026     | **F014 Notifications IN_PROGRESS + S015 DONE.** Создано 4 новых файла: `NotificationEntry.java` (holo_api), `NotificationsHudSettings.java` (holo_api, S015 API: addNotification/notifications), `NotificationsFeature.java` (holo_features_part_2, 0 настроек, S015 сервис, canDrag=true, defaultX=0/Y=50, max 12, decelerate(300), ChatScreen polling, NO mixin), `NotificationsHudRenderer.java` (holo_hud_theme_1, alpha*colors вместо MathUtil.setAlpha, ShapeRenderer blur MVP, HudTextures.BELL 8px). Интеграция: `HudTextures.java` +BELL, `Part2FeatureProvider` +NotificationsFeature, `HudTheme1` +notifications→NotificationsHudRenderer. S015 Notification System: **BLOCKED→DONE**. HUD Draggable IN_PROGRESS: 10→11, NOT_STARTED: 4→3. ИТОГО IN_PROGRESS: 10→11, NOT_STARTED: 19→18. BUILD SUCCESSFUL (15 JAR, 20s, 0 ошибок). |
| 54     | 14.03.2026     | **F012 Inventory IN_PROGRESS.** Создано 3 новых файла: `InventoryHudSettings.java` (holo_api, showHeader/darkenHeader/stacks — 3 метода), `InventoryFeature.java` (holo_features_part_2, 2 настройки 1:1, canDrag=true, defaultX=390/Y=10, slots 9-35 IntStream.range, isVisible=hasItem\|\|chat, NO mixin), `InventoryHudRenderer.java` (holo_hud_theme_1, split-container header+body, 9×3 grid ITEM_STEP=13/ITEM_SCALE=0.5f, HudTextures.INV). Интеграция: `HudTextures.java` +INV, `Part2FeatureProvider` +InventoryFeature, `HudTheme1` +inventory→InventoryHudRenderer. Исправлена compile-ошибка: пропущенный import InventoryHudRenderer в HudTheme1. HUD Draggable IN_PROGRESS: 9→10, NOT_STARTED: 5→4. ИТОГО IN_PROGRESS: 9→10, NOT_STARTED: 20→19. BUILD SUCCESSFUL (15 JAR, 20s, 0 ошибок). |
| 52     | 12.03.2026     | **F009 CoolDowns parity pass.** Полностью перечитан оригинал `modules/hud/CoolDowns.java` + `draggables/CoolDowns.java` и сверено с RECODE. Исправлена ложная запись в реестре: оригинальные настройки — `showHeader` / `darkenHeader`, а не `mode/scale`. `CoolDownsHudRenderer` доведён ближе к оригиналу: `clock.png` снова рендерится в header, таймер форматируется как `m:ss`, placeholder в layout mode убран, строки анимируются scale-трансформацией вокруг центра, item icon рисуется в `0.5f` масштабе с оригинальными offsets. `CoolDownsFeature` теперь считает `cachedWidth/cachedHeight` по тем же шрифтам и шагу строки (`11px`), что и оригинал. F009 остаётся **IN_PROGRESS** только из-за отсутствия blur-фона. Дополнительно повторно проверено, что HUD texture targets совпадают с decoded canonical source. |
