# ADR-0085 — Номера стилей вместо названий модов в коде

**Статус:** принято · 2026-11-24 · решение владельца.

## Контекст

Владелец: в коде Strange Visuals не должно быть названий других модов и клиентов. До этого решения они были
везде: модули (`gui-soup`, `hud-strange-legacy`, `gui-rain`…), пакеты, классы (`SoupPalette`,
`RainCard`, `StrangeTrails`, `SystemLook`), константы и значения перечислений
(`Variant.SOUP`, `DesignPreset.RAIN`), id стилей (`soup`, `rain`), id настроек (`strangemode`,
`systemtexture`, `linkenhudstyle`, `betamenuclose`), ключи lang, пути ассетов и шейдеров
(`fonts/rain`, `system_rect.fsh`), комментарии («Rain's …»), тесты и гейты сборки. Всё это было
и в конфигах пользователей: `client.json` хранит id стилей, id настроек и имена значений
перечислений (`SettingCodec` пишет `name()`).

## Решение

### 1. Номера

Номер стиля — постоянный машинный id, он хранится в конфигах и не переиспользуется. Таблица
«номер → источник → модуль» — `STYLE_PORTS.md`, «Номера стилей».

| № | Источник | id GUI | id HUD |
|---|---|---|---|
| 1 | SOUP | `style1` | `style1` |
| 2 | Strange Visuals 1.6.0 (Legacy) | `style2` | `style2` |
| 3 | Strange 2.0 Beta | `style3` | — |
| 4 | System DLC by DENTO | `style4` | `style4` |
| 5 | Linken | `style5`, `style5_panel` | `style5` |
| 6 | Pulse | `style6` | `style6` |
| 7 | Rain | `style7` | `style7` |
| 8 | Strange 2.0 HUD | — | `style8`, `style8_classic` |
| 9 | Mio | — | — |

Функции Strange Visuals 1.6.0 (ADR-0024, ADR-0025), которые раньше назывались просто «Strange»,
получили номер 2: это их источник.

### 2. Схема имён

- Модуль — `gui-style<N>` / `hud-style<N>`, пакет — `dev.kuruma.gui.style<N>`, id мода —
  `kuruma_gui_style<N>`, папка lang — `lang/kuruma_gui_style<N>/`.
- Класс, поле, константа, id и путь ассета — префикс `Style<N>` / `style<N>` / `STYLE<N>` на месте
  названия: `RainCard` → `Style7Card`, `Variant.SOUP` → `Variant.STYLE1`, `strangemode` →
  `style2mode`, `fonts/rain/` → `fonts/style7/`, `system_rect.fsh` → `style4_rect.fsh`.
- Раскладка внутри стиля — суффиксом: `style5_panel`, `style8_classic`.
- Общее для нескольких стилей называется по смыслу: `BrandMark` с `textures/branding/client_mark.png`
  (знак клиента, ADR-0073), лицензия `META-INF/licenses/client-mark.txt`, `OsDarkMode`.
- Комментарии говорят «стиль 7», «эталон стиля 7» (в коде по-английски: `style 7`, `the reference`).

**`hud-soup` → `hud-style1`.** Модуль держит раскладки 1, 5, 6 и 7, но все они построены на
общих карточных рендерерах, палитре и декораторе предметов стиля 1 (`Style1Palette`,
`Style1HudStyle`, `Style1ItemDecorator`); раскладки 5–7 — надстройки над ними. Имя по смыслу
(«cards») пришлось бы объяснять так же, как номер, а номер базового стиля честно говорит, чей код
там лежит. Так же `hud-strange-legacy` → `hud-style2`: в нём раскладки 2 и 8 на общем `Kit` стиля 2.

**Слова, которые не названия.** Обычные английские слова и чужие API остаются: `java.lang.System`,
`RenderSystem`, `org.lwjgl.system`, погода (`rain`, `getRainLevel`, `WeatherPreset.RAIN`),
радуга (`rainbow`), пульсация (`pulseAlpha`, режим `JumpHitFeature.Mode.PULSE`, «пульсирующие»
темы шейдера), «системная информация» водяного знака (`systeminfo`). Режим темы «как в ОС» был
`ThemeFeature.Mode.SYSTEM` — он стал `OS`, чтобы `SYSTEM` не значил двух разных вещей.

### 3. Что видит пользователь

Отображаемые строки lang не менялись: «Soup», «Rain», «Strange Beta» по-прежнему в выборе стиля,
дизайна, темы и вариантов функций. Строки, которые раньше были в коде, переехали в lang:
псевдоним друга (`feature.nameprotect.friendalias` = «SystemFriend»), имя-образец таргет худа
стиля 4 (`hud.style4.sampleplayer`), встроенное второе имя клиента (`client.name.alternate` =
«Strange»). Имена модулей в списке модов — «Strange Visuals GUI: Style 7» и т. п.

> **Изменено [ADR-0481](0481-own-style-names-for-the-player.md) (2026-12-06):** названия эталонов убраны и из
> строк lang. Стили в игре называются своими именами («Компакт», «Аметист», …), псевдоним друга — «Друг»,
> имя-образец — «Игрок»; `verifyModNames` проверяет и значения lang.

### 4. Совместимость конфигов

Схема конфига 10 (`ConfigService.SCHEMA_VERSION`). `ConfigMigration.upgrade` для версий ниже 10
вызывает `LegacyIds.upgrade`: id стилей в `styles`, выбранное имя клиента в `clientName`, id
настроек и имена значений перечислений (и списков значений) каждой функции. То же применяется к
профилям (`upgradeProfile` вызывает `upgrade` до заполнения новых дефолтов, поэтому дефолты уже
пишутся под новыми id) и к блоку функции из буфера обмена (`FeatureTransferImpl.paste`).

Таблица — ресурс `modules/core/src/main/resources/dev/kuruma/core/config/legacy-ids.json`:
8 + 8 id стилей, 210 id настроек в 22 функциях, 95 значений. Она построена из попарного
сравнения ключей lang до и после переименования (`setting.<функция>.<id>.name`,
`….option.<значение>`), поэтому покрывает каждую сохраняемую настройку, у которой есть строка lang.
Переименование идемпотентно; если в документе уже есть новый id, побеждает он.

Проверки: `LegacyIdsTest` — конфиг разработки `devrun/run/config/kuruma/client.json` (схема 3,
стили `system`) грузится в `style4`/`style4` с теми же значениями; каждый старый id настройки
сохраняет значение; каждое старое значение перечисления становится своим номером; списки; профиль
версии 8; идемпотентность. Гейт `verifyModNames` сверяет таблицу с ключами lang всех модулей:
новые id и значения существуют, старые больше не объявлены.

### 5. Гейт `verifyModNames`

`buildSrc/.../ModNames.kt`, задача `verifyModNames` в `check`. Проверяются `modules/*/src/**`,
`modules/*/build.gradle.kts`, `modules.json`, `style-parity.txt`: пути всех файлов, текст текстовых,
в файлах lang — только ключи. Запрещённое слово ищется внутри любого идентификатора без учёта
регистра. Правила и исключения с причинами — `mod-names.txt` в корне: `forbid`, `word`
(обычное слово, содержащее запрещённое: rainbow, grain, training), `allow` (точный идентификатор в
заданных файлах), `skip` (текст файла не проверяется, путь проверяется). Исключение, которое ничего
не покрывает, роняет сборку.

Честные исключения `skip`: таблица миграции и её тестовые данные (миграция обязана знать старые
id); текст MIT-лицензии знака клиента (строка копирайта неизменна); шейдеры `style4_glass.*` и
`style4_face.*` — их сейчас переписывает агент provenance, файлы только переименованы, а их
комментарии получат номера вместе с его переписыванием (после этого строки `skip` убираются).
Бинарные ассеты (шрифты, PNG) проверяются только по пути: внутренние имена гарнитур внутри
`style6_icons.ttf` и атласов не меняются — это байты ассета (`THIRD_PARTY_NOTICES.md`).

### 6. Что сознательно не сделано

- Старые ADR (≤ 0084), журнал фаз, `FEATURE_POOL`, `REFERENCE_STATUS` и снимки в `Docs/evidence/`
  не переписаны: это история, они называют модули и классы старыми именами. Соответствие —
  таблица ниже. Текущие документы (`000`–`009`, `STYLE_PORTS`, `THIRD_PARTY_NOTICES`) обновлены.
- Экраны одного стиля в общем `render/menu` (`Style7MenuScreen`, `Style7Rows`, `DockMenuScreen`
  с `DockRows`/`DockAnim`/`DockTones`, `PanelMenuScreen`) остались в `render`: им нужны
  закрытые в пакете типы (`ThemesPage`, `MenuOptionPane`, `Panel`), а `DockTones` читает и общий
  `FadingPaint`. Перенос в модули стилей требует открыть часть `render/menu` — отдельная задача.
- Знание стилей в `api` (`ClientTheme.style5HudVariant`, `OverrideSlots.FogValue.style4`,
  `Style2ShaderTheme`, `Style4Curves`) только переименовано; логика не переносилась.
- `tools/verify`, `tools/icons`, `tools/fonts` переименованы по номерам, но пути к референсам
  (`_rain_ref/…`) в них остались: это адреса исходников, не код Strange Visuals.

## Соответствие старых имён новым

| Было | Стало |
|---|---|
| `gui-soup` / `dev.kuruma.gui.soup` | `gui-style1` / `dev.kuruma.gui.style1` |
| `gui-strange-legacy` / `dev.kuruma.gui.strange.legacy` | `gui-style2` / `dev.kuruma.gui.style2` |
| `gui-strange-beta` / `dev.kuruma.gui.strange.beta` | `gui-style3` / `dev.kuruma.gui.style3` |
| `gui-system` / `dev.kuruma.gui.system` | `gui-style4` / `dev.kuruma.gui.style4` |
| `gui-linken` / `dev.kuruma.gui.linken` | `gui-style5` / `dev.kuruma.gui.style5` |
| `gui-pulse` / `dev.kuruma.gui.pulse` | `gui-style6` / `dev.kuruma.gui.style6` |
| `gui-rain` / `dev.kuruma.gui.rain` | `gui-style7` / `dev.kuruma.gui.style7` |
| `hud-soup` / `dev.kuruma.hud.soup` | `hud-style1` / `dev.kuruma.hud.style1` |
| `hud-strange-legacy` / `dev.kuruma.hud.strange.legacy` | `hud-style2` / `dev.kuruma.hud.style2` |
| `hud-system` / `dev.kuruma.hud.system` | `hud-style4` / `dev.kuruma.hud.style4` |
| `_planned/hud-strange`, `_planned/gui-pulse`, `_planned/hud-pulse` | `_planned/hud-style8`, `_planned/gui-style6`, `_planned/hud-style6` |
| `Layout.SOUP/LINKEN/PULSE/RAIN` (`SoupHudStyle`) | `Layout.STYLE1/STYLE5/STYLE6/STYLE7` (`Style1HudStyle`) |
| `StrangeHudLayout.LEGACY/MODERN/CLASSIC` (id `strange_legacy`, `strange_2`, `strange_classic`) | `Style2HudLayout.LEGACY/MODERN/CLASSIC` (id `style2`, `style8`, `style8_classic`) |
| `CatalogMenuScreen.Layout.BETA/LINKEN` | `Layout.STYLE3/STYLE5` |
| `DesignPreset`, `SurfaceLook`: `SOUP, STRANGE, SYSTEM, LINKEN, PULSE, RAIN` | `STYLE1, STYLE2, STYLE4, STYLE5, STYLE6, STYLE7` |
| `Variant.SOUP/STRANGE/SYSTEM/LINKEN` во всех функциях | `Variant.STYLE1/STYLE2/STYLE4/STYLE5` |
| `ThemeFeature.Mode.SYSTEM` (тема ОС) | `Mode.OS` |
| `theme.betamenuclose`, `linkenhud*`, `systempanels` | `style3menuclose`, `style5hud*`, `style4panels` |
| `ClientBrandingConfig` id `strange_visuals` | `alternate` (текст — `client.name.alternate`) |
| `textures/branding/strange.png`, `licenses/strange-visuals-logo.txt` | `textures/branding/client_mark.png`, `licenses/client-mark.txt` |
| `fonts/rain/`, `fonts/pulse_icons.ttf`, `textures/pulse/`, `textures/rain/` | `fonts/style7/`, `fonts/style6_icons.ttf`, `textures/style6/`, `textures/style7/` |
| шейдеры `system_*`, `rain_*`, `linken_block_fill`, `hand_system*` | `style4_*`, `style7_*`, `style5_block_fill`, `hand_style4*` |
| `tools/verify/system_*.py`, `rain_port_check.py`, `tools/icons/*`, `tools/fonts/system_sdf_atlas.py` | `style4_*.py`, `style7_port_check.py`, `style2_hud_icons.py`, `style4_icons.py`, `style4_sdf_atlas.py` |

Классы (файлы): `BetaPaint` → `Style3Paint`, `LegacyHotBarPaint` → `Style2HotBarPaint`, `LinkenBlockFill` → `Style5BlockFill`, `LinkenBlockOutline` → `Style5BlockOutline`, `LinkenGuiProvider` → `Style5GuiProvider`, `LinkenHandSwing` → `Style5HandSwing`, `LinkenHudPanel` → `Style5HudPanel`, `LinkenPaint` → `Style5Paint`, `LinkenWatermarkRenderer` → `Style5WatermarkRenderer`, `LinkenZoomMotion` → `Style5ZoomMotion`, `PulseCard` → `Style6Card`, `PulseCooldownsRenderer` → `Style6CooldownsRenderer`, `PulseGuiProvider` → `Style6GuiProvider`, `PulseHotKeysRenderer` → `Style6HotKeysRenderer`, `PulsePaint` → `Style6Paint`, `PulsePotionsRenderer` → `Style6PotionsRenderer`, `PulseWatermarkRenderer` → `Style6WatermarkRenderer`, `RainAnim` → `Style7Anim`, `RainArmorRenderer` → `Style7ArmorRenderer`, `RainBlur` → `Style7Blur`, `RainCard` → `Style7Card`, `RainCooldownsRenderer` → `Style7CooldownsRenderer`, `RainFont` → `Style7Font`, `RainGuiProvider` → `Style7GuiProvider`, `RainHotKeysRenderer` → `Style7HotKeysRenderer`, `RainIcons` → `Style7Icons`, `RainLook` → `Style7Look`, `RainMenuScreen` → `Style7MenuScreen`, `RainNotificationsRenderer` → `Style7NotificationsRenderer`, `RainPaint` → `Style7Paint`, `RainPlayerInfoRenderer` → `Style7PlayerInfoRenderer`, `RainPotionsRenderer` → `Style7PotionsRenderer`, `RainRectElement` → `Style7RectElement`, `RainRows` → `Style7Rows`, `RainTones` → `Style7Tones`, `RainWatermarkRenderer` → `Style7WatermarkRenderer`, `SoupColors` → `Style1Colors`, `SoupGuiProvider` → `Style1GuiProvider`, `SoupGuiTheme` → `Style1GuiTheme`, `SoupHudProvider` → `Style1HudProvider`, `SoupHudStyle` → `Style1HudStyle`, `SoupItemDecorator` → `Style1ItemDecorator`, `SoupMenuScreen` → `Style1MenuScreen`, `SoupOverlays` → `Style1Overlays`, `SoupPalette` → `Style1Palette`, `StrangeBetaGuiProvider` → `Style3GuiProvider`, `StrangeBlockOutline` → `Style2BlockOutline`, `StrangeBoxes` → `Style2Boxes`, `StrangeCrossHair` → `Style2CrossHair`, `StrangeFireflies` → `Style2Fireflies`, `StrangeHat` → `Style2Hat`, `StrangeHitBubbles` → `Style2HitBubbles`, `StrangeHudLayout` → `Style2HudLayout`, `StrangeItemDecorator` → `Style2ItemDecorator`, `StrangeJumpCircles` → `Style2JumpCircles`, `StrangeKillEffect` → `Style2KillEffect`, `StrangeLegacyGuiProvider` → `Style2GuiProvider`, `StrangeLegacyGuiTheme` → `Style2GuiTheme`, `StrangeLegacyHudProvider` → `Style2HudProvider`, `StrangeLegacyHudStyle` → `Style2HudStyle`, `StrangeLegacyScreen` → `Style2Screen`, `StrangeParticles` → `Style2Particles`, `StrangePlayerParticles` → `Style2PlayerParticles`, `StrangeShaderTheme` → `Style2ShaderTheme`, `StrangeSlashEffect` → `Style2SlashEffect`, `StrangeTargetEsp` → `Style2TargetEsp`, `StrangeTrails` → `Style2Trails`, `StrangeWorldParticles` → `Style2WorldParticles`, `SystemAmbientParticles` → `Style4AmbientParticles`, `SystemBlockOutline` → `Style4BlockOutline`, `SystemCurves` → `Style4Curves`, `SystemDarkMode` → `OsDarkMode`, `SystemGuiProvider` → `Style4GuiProvider`, `SystemGuiTheme` → `Style4GuiTheme`, `SystemHandSwing` → `Style4HandSwing`, `SystemHitboxes` → `Style4Hitboxes`, `SystemHudProvider` → `Style4HudProvider`, `SystemHudStyle` → `Style4HudStyle`, `SystemItemDecorator` → `Style4ItemDecorator`, `SystemJumpWaves` → `Style4JumpWaves`, `SystemLook` → `Style4Look`, `SystemOverlays` → `Style4Overlays`, `SystemPaint` → `Style4Paint`, `SystemParticles` → `Style4Particles`, `SystemRectElement` → `Style4RectElement`, `SystemScreen` → `Style4Screen`, `SystemTabView` → `Style4TabView`, `SystemTargetEsp` → `Style4TargetEsp`, `SystemTextElement` → `Style4TextElement`, `SystemWaveOutline` → `Style4WaveOutline`; тесты — так же (`RainBlurTest` → `Style7BlurTest` и т. д.).

Правило для переноса чужих веток на новые имена механическое: в каждом идентификаторе, пути и
строке id `StrangeLegacy`/`strange_legacy`/`strange-legacy` → 2, `StrangeBeta`/`strange_beta` → 3,
`strange_2` → `style8`, `strange_classic` → `style8_classic`, остальное `Strange` → 2, `Soup`
(и `soupapi`) → 1, `System` (стиль) → 4, `Linken` → 5, `Pulse` (стиль) → 6, `Rain` (стиль) → 7, с
сохранением регистра (`Style7`, `style7`, `STYLE7`); исключения — §2 «Слова, которые не названия».
