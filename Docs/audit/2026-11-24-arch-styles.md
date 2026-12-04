# Аудит архитектуры стилей — 2026-11-24 (агент «arch-styles»)

База: `main` на `7b089577` («Rain HUD: armor, coordinates and notifications (ADR-0084)»). Все пути
и номера строк — по этому коммиту, до переименования стилей в номера (агент «rename» работает
параллельно). Код не менялся, сборка не запускалась.

## 1. Область и метод

Область: `modules/render` (с `render/menu`, `render/hud`, шейдерами, `GuiFrame`, `GuiPipelines`,
`SurfaceLook`, `Rain*`, `Backdrop`), все `modules/gui-*`, `modules/hud-*`, `modules/_planned`,
гейты `buildSrc` (`StyleParity`, `VerifyStyleParityTask`, `Provenance`, `VerifyProvenanceTask`),
`style-parity.txt`. Сверка с `Docs/000`, `001`, `005`, `007`, `009`, ADR-0023, 0026, 0069, 0070–0084.

Метод (`009` §13): находка = файл:строка + доказательство + исправление + severity; отдельно —
«не нарушение». Честный счёт прочитанного:

- целиком: `StyleParity.kt`, `VerifyStyleParityTask.kt`, `Provenance.kt`, `VerifyProvenanceTask.kt`,
  `style-parity.txt`, `SoupHudStyle`, `SoupHudProvider`, `HudKit`, `SoupPalette`, `SurfaceLook`,
  `RainBlur`, `Backdrop`, `GuiFrame`, `ElementPool`, `RainTones`, `RainPaint`, `RainGuiProvider`,
  `LinkenGuiProvider`, `StrangeLegacyHudProvider`, `StrangeHudLayout`, `BrandMark`,
  `BrandedMenuScreen`, `api/client/ClientTheme`, `hud-soup/TargetHudRenderer` — 24 файла;
- остальные файлы области (~250) — выборочно: поиск по шаблонам, сравнение методов и скрипты ниже.
  Это не полный проход «каждый файл целиком»; находки ниже проверены по коду, но отсутствие других
  находок в непрочитанных целиком файлах не утверждается.

Инструменты (воспроизводимы, лежат вне репозитория, текст — в §8):

- `pergap.py` — какие методы своего `*View` не читает конкретный рисовальщик (по одной раскладке);
- `modgap.py` — то же по модулю без общего `render` (что даёт гейту именно `render`);
- `sim.py`/`common.py` — нормализованное сравнение строк шейдеров с деревом референсов;
- `javasim.py` — длинные (≥45 символов) нормализованные строки Java, совпадающие с референсами;
- `dupmeth.py` — побайтно одинаковые методы (≥6 строк) в разных файлах.

## 2. Сводка

| № | Severity | Статус | Коротко |
|---|---|---|---|
| F-01 | CRITICAL | вероятно (решение владельца) | `system_glass.fsh`, `system_face.fsh` — текст шейдеров DENTO; `verifyProvenance` этого не видит |
| F-02 | HIGH | подтверждено | Гейт паритета HUD считает по модулю, а не по раскладке: 8 раскладок HUD проверяются как 3; найдены скрытые пробелы |
| F-03 | HIGH | подтверждено | Экраны раскладок Rain, Pulse, Linken Panel (≈6,5 тыс. строк) лежат в общем `render/menu`; гейт знает их по именам |
| F-04 | HIGH | подтверждено | Раскладки Rain/Pulse/Linken HUD рисуют иконки PNG и шрифт SOUP (правило «только свои ассеты») |
| F-05 | MEDIUM | подтверждено | Гейт засчитывает «чтение» любым `.x(` в файле, где упомянут вид, и всем модулем `render` |
| F-06 | MEDIUM | подтверждено | Общие классы с ветками под стили: `TargetHudRenderer(rain)`, `HudKit`, `SurfaceLook`, `GuiFrame`, `Backdrop` |
| F-07 | MEDIUM | подтверждено / вероятно | Диспетчер дизайнов продублирован в 5+ местах; «один дизайн» выглядит по-разному в разных раскладках |
| F-08 | MEDIUM | подтверждено | Функция знает id стилей; настройка `betamenuclose` работает в одной раскладке; `ClientTheme` растёт под каждый дизайн |
| F-09 | MEDIUM | подтверждено | Аллокации на кадр в HUD Rain (и в `RainLook.pushClip`) |
| F-10 | MEDIUM | подтверждено (нужно решение) | Раскладка Rain игнорирует поверхности и шрифты выбранного дизайна вопреки ADR-0072; размытие Rain не отключается `menublur` |
| F-11 | MEDIUM | подтверждено | Дублирование поведения меню и анимации таргет худа между раскладками |
| F-12 | LOW | подтверждено | GPU: всё — статические синглтоны `render`; текстуры размытия не освобождаются при смене стиля/дизайна |
| F-13 | LOW | подтверждено | Захардкоженные строки для пользователя в HUD Rain/Pulse |
| F-14 | LOW | подтверждено | Хрупкое изменяемое статическое состояние `SoupPalette`; публичные изменяемые поля `RainTones`; обёртки `ClientTheme` не пересылают часть методов |
| D-01…D-09 | — | подтверждено | Документы устарели или противоречат коду (§5) |

## 3. Находки

### F-01 — CRITICAL, вероятно: шейдеры System скопированы из System DLC by DENTO

**Где.** `modules/render/src/main/resources/assets/kuruma/shaders/core/system_glass.fsh`
(введён в `b149fffc`, 2026-11-21) и `system_face.fsh`.

**Доказательство.** Нормализованное сравнение строк (без пробелов и комментариев, пустые и
одиночные скобки отброшены) с `refs/_dento_ref/ddnt/src/main/resources/assets/minecraft/shaders/core/`:

| Файл Strange Visuals | Эталон DENTO | Строк | Совпало |
|---|---|---|---|
| `system_glass.fsh` | `liquidglass.fsh` | 116 | 73 |
| `system_face.fsh` | `texture.fsh` | 28 | 18 |
| `system_rect.fsh` | `rectangle.fsh` | 169 | 33 |
| `system_text.fsh` | `msdf_font.fsh` | 33 | 12 |
| `rain_rect.fsh` | Rain `rect/rectangle.fsh` | 73 | 6 |

Совпадают не формулы, а текст с идентификаторами эталона: `q_clamped`, `distShadow`,
`edge_gradient`, `texPerFragX`, `distortedTexCoord`, функции `roundedBoxSDF(p, b, r, smoothness)`,
`sigmoid`, `blurSample` с той же таблицей `dirs[8]`; в `system_face.fsh` — функции эталона
`rdist` и `ralpha` целиком.

**Что нарушено.** Правило владельца 1 (DENTO — all rights reserved: «Код референсов не копируем —
пишем свой по поведению»), `009` §2.1 по духу, и запись `THIRD_PARTY_NOTICES.md` («Кода, шейдеров
и прочих ассетов System DLC by DENTO … перенесён по виду и формулам своим кодом») — она неверна.

**Почему гейт молчит.** `Provenance.kt` сравнивает только побайтно и только с ветками
`limbo`/`legacy`; деревья референсов (`codex/references`: SOUP, Strange, DENTO, Pulse, Rain, Linken,
Mio) не проверяются вовсе, хотя запрет SOUP-кода стоит в тех же правилах.

**Сценарий.** Сборка публикуется с кодом DENTO, NOTICES утверждает обратное.

**Исправление.** (1) Владелец решает, допустим ли перенос шейдерного текста; если нет —
переписать `system_glass.fsh` и `system_face.fsh` своей структурой по формулам, совпадение
подтвердить существующими `tools/verify/system_glass_port_check.py` и
`system_face_port_check.py` (попиксельно, иначе — потеря качества). (2) Расширить
`verifyProvenance`: нормализованное построчное сравнение `*.fsh/*.vsh/*.java` модулей с деревом
референсов (ref `codex/references`), порог (например ≥ 30 % значимых строк файла и ≥ 10 строк)
с белым списком файлов из NOTICES; тест гейта на подмешанной копии. Проверка Java
(`javasim.py`) нашла только шаблон API (`RenderPipeline.builder()…`), копий кода нет.

**Риск/объём.** Риск визуальной регрессии — средний (закрывается инструментом сверки).
Объём: 2 шейдера (~150 строк) + гейт (~100 строк Kotlin с тестами).

### F-02 — HIGH, подтверждено: паритет HUD проверяется по модулю, а не по раскладке

**Где.** `buildSrc/.../StyleParity.kt:40-65` (`hudGaps` перебирает модули),
`VerifyStyleParityTask.kt:49`. Модули и раскладки: `hud-soup` — SOUP, Linken, Pulse, Rain
(`SoupHudStyle.java:17-60`); `hud-strange-legacy` — `strange_legacy`, `strange_2`,
`strange_classic`; `gui-linken` — `linken`, `linken_panel`. Восемь раскладок HUD проверяются как
три модуля.

**Доказательство (скрытые пробелы, `pergap.py`).**

| Рисовальщик (`hud-soup`) | Не читает | Чем «закрыто» в гейте |
|---|---|---|
| `RainHotKeysRenderer`+`RainCard`, `PulseHotKeysRenderer`+`PulseCard` | `darkenHeader` | `HotKeysRenderer` SOUP |
| `RainPotionsRenderer`, `PulsePotionsRenderer` | `darkenHeader` | `PotionsRenderer` SOUP |
| `RainCooldownsRenderer`, `PulseCooldownsRenderer` | `darkenHeader` | `CooldownsRenderer` SOUP |
| `HotKeysRenderer` (SOUP, Linken), `PulseHotKeysRenderer` | `category` | `RainHotKeysRenderer` |
| `TargetHudRenderer` в режиме Rain (`:136`, `:62-67`) | `style()` (DEFAULT/ROUND) | ветки SOUP в том же файле |

Значит, настройка `darkenheader` у Hot Keys, Potions и Cooldowns ничего не делает в раскладках
Rain и Pulse, а «Вид» таргет худа (круглый) — в Rain, и сборка зелёная. Кроме того, остатки
`style-parity.txt` записаны «за SOUP» (`hud-soup ScoreboardView.score the reference hides the
scores`, `ModulesListView.category`, `PotionsView.durationProgress SOUP's duration label…`), а
действуют и на Linken, Pulse и Rain, которые рисуют те же элементы общими рисовальщиками SOUP, —
причина остатка для них не написана.

**Что нарушено.** Правило владельца 6, ADR-0026 («каждый стиль…»), смысл гейта.

**Исправление.** Гейт по раскладке: строка остатка `module:layout View.method reason`; набор
файлов раскладки — классы, которые её фабрика создаёт (`new XRenderer(`), плюс транзитивно
их помощники в модуле (как уже сделано для `render/hud/*Renderer`). Проще и надёжнее — явный
реестр «раскладка → рисовальщики» в провайдере, который читает и гейт. Затем закрыть найденные
пробелы: `darkenHeader` в `RainCard`/`PulseCard` (затемнение полосы заголовка в языке стиля), круглый
вид таргет худа Rain, `category` в HotKeys SOUP/Pulse или остаток с причиной.

**Риск/объём.** Гейт — M (~150 строк + тесты), правки рисовальщиков — S–M, каждая с кадром.

### F-03 — HIGH, подтверждено: раскладки конкретных стилей лежат в общем `render/menu`

**Где.** `modules/render/src/main/java/dev/kuruma/render/menu/`:

| Класс | Строк | Единственный потребитель |
|---|---|---|
| `RainMenuScreen` + `RainRows` | 1528 + 1153 | `gui-rain/RainGuiProvider.java:43` |
| `DockMenuScreen` + `DockRows` + `DockAnim` + `DockTones` | 1704 + 1108 + 105 + 142 | `gui-pulse/PulseGuiProvider.java:43` |
| `PanelMenuScreen` | 1006 | `gui-linken/LinkenGuiProvider.java:57` |
| `CatalogMenuScreen` (`enum Layout { BETA, LINKEN }`, `:46-58`, 8 веток `layout ==`, закрытие осколками только для BETA `:728`) | 787 | `gui-strange-beta`, `gui-linken` |

Модули `gui-rain`, `gui-pulse`, `gui-linken`, `gui-strange-beta` содержат по 2 класса: провайдер и
`*Paint`. Гейт паритета знает эти экраны по именам: `StyleParity.kt:79-87` (`dockCall`,
`rainCall`), `VerifyStyleParityTask.kt:57-62` (`DockRows.java`, `RainRows.java`).

**Что нарушено.** `009` §5 («Стиль владеет раскладкой, анимациями, порядком слоёв»; в `render` —
общие примитивы), `001` §2 (раскладка — модуль вида `gui-style`), `009` §1.3 (без `gui-rain`
в обязательном `render` остаются 2,7 тыс. строк Rain), `009` §9 (классы > 400 строк, исключение
не записано). ADR-0069 разрешил вынести в `render.menu` только контролы, страницы и оверлеи, а
ADR-0079/0081/0083 назвали «общими» экраны с одним потребителем.

**Сценарий.** Сборка без `gui-pulse` всё равно везёт весь Pulse-док; правка Rain затрагивает
обязательный модуль; каждый новый стиль добавляет в гейт ещё одно имя экрана.

**Исправление.** Перенести `RainMenuScreen`, `RainRows` → `gui-rain`; `DockMenuScreen`, `DockRows`,
`DockAnim`, `DockTones` → `gui-pulse`; `PanelMenuScreen` → `gui-linken`. Для этого сделать
публичными `ThemesPage`, `MenuOptionPane`, `Panel` (сейчас package-private) или вынести их API.
`CatalogMenuScreen` остаётся в `render` (два потребителя), но `Layout` заменить записью-параметром,
которую передаёт провайдер (размеры, колонки, рельс/табы, «закрытие осколками разрешено»).
После переноса удалить `dockRows`/`rainRows` из гейта: строки окажутся в исходниках модуля стиля.
Переименование (агент «rename») делать до или вместе с переносом, чтобы не двигать файлы дважды.

**Риск/объём.** L (≈6,5 тыс. строк, механически), риск средний: пакеты, видимость, тесты
`render/src/test/.../menu`, ключи lang; поведение не меняется — проверка кадрами до/после.

### F-04 — HIGH, подтверждено: раскладки Rain/Pulse/Linken HUD рисуют ассеты SOUP

**Где.** `hud-soup/SoupHudStyle.java:39-60`: в раскладках Linken, Pulse и Rain общими остаются
`GpsRenderer` (`hud/gps/arrow_fill.png`, `arrow_outline.png`, `loc.png`), `HotBarRenderer`
(`hud/hotbar/hp|armor|food|air.png`), `InventoryRenderer` (`hud/inv.png`), `BossBars`, `Scoreboard`,
`ModulesList`, `Consumable`, `Saturation`; для Linken и Pulse ещё `NotificationsRenderer`
(`hud/bell.png`) и `PlayerInfoRenderer` (`hud/bps|tps|xyz.png`); для Linken — `PotionsRenderer`
(`hud/potion.png`), `CooldownsRenderer` (`hud/clock.png`), `HotKeysRenderer` (`hud/keys.png`) и
`LinkenWatermarkRenderer.java:29` (`WatermarkRenderer.partIcons()` — значки частей SOUP).
Раскладка Rain в режиме «колонками» рисует зелья карточками SOUP: `RainPotionsRenderer.java:25`
(`new PotionsRenderer(theme, false)`). Текст общих карточек в дизайне Rain набран Inter (шрифт SOUP):
`SurfaceLook.font` (`SurfaceLook.java:64-71`) переводит только PULSE и STRANGE, а Google Sans
Rain доступен только через `RainLook` и `RainPaint`.

**Что нарушено.** Правило владельца 7, ADR-0026 «Ассеты: один стиль на стиль» («Чужие иконки
в стиль не переносятся»).

**Исправление.** Для каждой раскладки — свой набор значков: Rain — глифы `RainIcons`/`RainFont.ICON*`,
Pulse — `FontFamily.PULSE_ICONS`, Linken — по решению владельца (собственный набор Strange Visuals, ADR-0076).
Технически: интерфейс «значки элемента» в `HudKit`/общих рисовальщиках, реализация на раскладку;
в `SurfaceLook.RAIN` — текст через `RainFont` (тогда F-10 частично закрывается сам). Альтернатива —
свои рисовальщики этих элементов в раскладке (ADR-0026: «у каждого стиля должен быть свой
рисовальщик каждого элемента»).

**Риск/объём.** M; каждое изменение — с кадром.

### F-05 — MEDIUM, подтверждено: гейт паритета слишком щедр

**Где.** `StyleParity.kt:24-26,57-61`, `VerifyStyleParityTask.kt:56,63`.

1. «Прочитан» = в любом файле, где имя вида встречается хоть в комментарии, есть вызов `.имя(`
   на любом объекте. Совпадения имён (`name`, `color`, `key`, `style`, `progress`) засчитываются
   чужими вызовами.
2. Весь модуль `render` (кроме `render/hud/*Renderer`) считается общим для **каждого** стиля, даже
   если стиль его не использует: `CrossHairView` целиком закрыт `render/CrossHairRenderer.java`,
   `ChatBarView`/`ItemPreviewView`/`CosmeticsView` — `MenuOverlays`, `ChatBarLayout`, `CosmeticsPanel`,
   параметры частиц `TargetHudView` — `TargetHudParticles`. `modgap.py` показывает, что без
   `render` у каждого модуля открыты все 41 метод `CrossHairView` и 11 методов частиц. Сегодня все
   модули эти классы действительно создают (проверено), но новый стиль без них пройдёт гейт.
3. GUI: достаточно, чтобы имя класса настройки встретилось в исходниках (`StyleParity.kt:89-92`);
   свойства настроек (видимость, шаг, варианты) и сами настройки не проверяются — поэтому F-08
   (`betamenuclose`) гейт не видит.

**Исправление.** Общие файлы `render` засчитывать только при использовании (как для
`render/hud/*Renderer`: импорт + `new`/статический вызов); вызовы считать на получателе типа вида
(`view.`/параметр типа вида) — хотя бы регуляркой по параметру метода `draw(…, XView v, …)`;
комментарии вырезать перед поиском. Тесты на каждый случай.

**Риск/объём.** M; после ужесточения появятся новые остатки — их разбор и есть цель.

### F-06 — MEDIUM, подтверждено: общие классы с ветками под конкретные стили

- `hud-soup/TargetHudRenderer.java:49-59,62-67,136-142,159-165,266-335`: флаг `rain` в общем
  рисовальщике SOUP; карточка Rain — отдельный рисунок 70 строк внутри. Сделать
  `RainTargetHudRenderer` по образцу остальных `Rain*Renderer`, общую часть — см. F-11.
- `hud-soup/SoupHudStyle.java:35-60`: цепочки `linken ? … : pulse ? … : rain ? …` для каждого
  элемента — композиция четырёх раскладок в одном конструкторе. Заменить таблицей «раскладка →
  фабрики рисовальщиков» (она же нужна гейту, F-02).
- `hud-soup/HudKit.java:31-57,66`: ветки `LINKEN`, `RAIN`, `STRANGE` (добавляет `Draw.frosted`
  с константой `0x287A99EE`), `PULSE` в «общем» `panel`/`headed`.
- `render/SurfaceLook.java:64-71,99-143`: `if (this == RAIN / PULSE / SYSTEM / STRANGE)` в `font`,
  `panel`, `surface`. Новый дизайн = правка всех методов. Минимум — тела у констант enum, лучше —
  интерфейс дизайна с реализацией на дизайн (там же HUD-панель, ячейка и заголовок, F-07).
- `render/GuiFrame.java:25,41-42`: кадр знает `RAIN_RECTS`, `SYSTEM_RECTS`, `SYSTEM_TEXTS` и
  `RainLook.frameFinished()`; `render/Backdrop.java:47`: `Backdrop.capture()` вызывает
  `RainBlur.capture()`. Реестр участников кадра (пулы и «захват до GUI») в `GuiFrame` снимет
  связность.
- `render/menu/CatalogMenuScreen.java:226,258,272-287,330,728` — ветки `Layout.BETA/LINKEN` (F-03).

**Риск/объём.** M, без изменения поведения; проверка кадрами.

### F-07 — MEDIUM: дизайн-пресеты разбросаны, «один дизайн» неодинаков

**Подтверждено.** Решение «какой дизайн → как рисовать панель» принимается в `SurfaceLook` (GUI),
`HudKit.panel` (`hud-soup`), `Kit.update/panel` (`hud-strange-legacy/Kit.java:86-124,245-262`),
`Look` (`hud-system/Look.java:141-145`) и в каждом `*Paint` GUI. Панель Linken (`LinkenHudPanel`)
не входит в `SurfaceLook.LINKEN.panel`, и её выбор повторён трижды (`HudKit.java:32`,
`Kit.java:256`, `Look.java:141`). Классы `PulsePaint` (147), `LinkenPaint` (99), `BetaPaint` (108),
`RainPaint` (181) повторяют одну схему (`update` → `SurfaceLook.resolve` → палитра → `text`/
`measure`/`ascent`/`lineHeight`/`covers`), отличаясь родным дизайном и значками.

**Вероятно (визуально не проверено).** Дизайн SOUP в HUD Strange (`Kit.java:262` →
`SurfaceLook.SOUP.panel`: плоская заливка и кромка 0,7) не совпадает с дизайном SOUP в HUD SOUP
(`HudKit.java:54-56`: матовая панель + полоса рамки 2).

**Исправление.** Один объект дизайна в `render` (панель GUI, панель/ячейка/шапка HUD, шрифты,
значки по умолчанию), один `DesignPaint(nativeDesign, icons)` в `render/menu` вместо четырёх копий.

**Объём.** M–L; риск средний, кадры по каждой паре «раскладка × дизайн».

### F-08 — MEDIUM, подтверждено: функции и API знают конкретные стили

- `features-client/ThemeFeature.java:99`: видимость `betamenuclose` —
  `"strange_beta".equals(styles.activeGuiTheme())`; `:233` — `"linken".equals(styles.activeHudTheme())`.
  `009` §1.1: функция не знает о стилях.
- Настройка «закрытие меню» действует только в Beta: `CatalogMenuScreen.java:728`
  (`layout == Layout.BETA && … SHATTER`). Остальные 7 раскладок её не реализуют — нарушение
  правила 6/ADR-0026; гейт не видит (F-05 п. 3). `MenuShatter` сам по себе общий (копия
  прямоугольника окна), его можно дать всем раскладкам.
- `api/client/ClientTheme.java:15-20,54-66,75-81`: в общем контракте `menuClose` («How the Strange
  Beta menu closes»), `linkenHudVariant/Shape`, `panel()` («The System style's panel look»). Каждый
  дизайн расширяет интерфейс, и каждая обёртка должна пересылать новый метод:
  `hud-soup/SoupHudProvider.java:73-99` (`LinkenTheme`) не пересылает `panel`, `guiDesign`,
  `menuBlur`, `inventoryBlur`, `menuClose`, `choices`, `chosen` — сейчас в HUD это не читается
  (проверено поиском), то есть ошибка спит до первого потребителя.
- `hud-strange-legacy/Kit.java:111-121`: стиль знает внутренние id палитр функции «Тема»
  (`"neon"`, `"white"`, `"transparent_black"`…).

**Исправление.** `Style.nativeDesign()` в API и `StyleService.activeHudNativeDesign()` вместо
сравнения id; закрытие осколками — для всех раскладок (или остаток с причиной); настройки
дизайнов — `ClientTheme.design(DesignPreset)` с записью параметров дизайна; одна обёртка
«дизайн по умолчанию» с полной пересылкой; цвета прямоугольника палитр — в `Palette`/`Choice`.

**Объём.** M; риск низкий–средний (миграция конфига не нужна, id настроек остаются).

### F-09 — MEDIUM, подтверждено: аллокации в покадровом пути HUD Rain

`009` §8 и §4.2 п. 2 («Объектов на кадр не создаётся»). Каждый кадр (`measure` вызывается на
каждом кадре, `core/hud/HudHost.java:183`):

- `RainHotKeysRenderer.java:28,34`, `RainPotionsRenderer.java:35,42`,
  `RainCooldownsRenderer.java:39,47` — `new ArrayList`, `new RainCard.Data`, `new RainCard.Glyph/
  Item/Effect` на строку; `RainCard.java:173` — `new float[] {width, height}`;
  `RainCooldownsRenderer.java:29,33` — `String.format` на строку;
- `RainWatermarkRenderer.java:70,84`, `RainNotificationsRenderer.java:57,61`,
  `RainPlayerInfoRenderer.java:74` — списки частей на кадр;
- `hud-soup/TargetHudRenderer.java:304,317` — `String.format`, `List.of(…6…)`;
- `render/RainLook.java:169` — `new float[4]` на каждый `pushClip`.

Аналоги Pulse (`PulseCard`, `Pulse*Renderer`) не аллоцируют — значит, это не свойство задачи.
**Исправление:** переиспользуемые слоты/массивы в карточке, строки кешировать по изменению
значения, пул массивов клипа. **Объём** S–M; проверка — сравнение кадров до/после и замер
аллокаций (JFR), без этого «потерь нет» не писать.

### F-10 — MEDIUM, подтверждено (нужно решение): раскладка Rain не следует выбранному дизайну

ADR-0072: «Дизайн определяет поверхности, рамки, акценты и типографику», а `RainGuiProvider`
объявляет `supportsDesign() = true`. Но `RainMenuScreen` рисует 58 вызовами `RainLook` и 3 вызовами
`paint`, `RainRows` — 63 и 0 (у `DockMenuScreen` — 0 и 53): в любом дизайне это прямоугольники,
размытие и Google Sans Rain, от дизайна берётся только акцент (`RainTones.update`). То же в
карточках HUD Rain. ADR-0083 это описывает, но не как исключение из ADR-0072. Кроме того,
размытие окна Rain (`RainMenuScreen.java:372-375`) рисуется при `menublur = DISABLED`.

**Исправление.** Либо явное исключение в ADR (и тогда пункт дизайна в теме для Rain — только
акцент), либо рисовать Rain через `MenuPaint`/объект дизайна (F-07). `menublur = DISABLED` —
снимать размытие и в Rain (примесь 0,95 → чистый цвет). **Объём** S (ADR) или L (перевод).

### F-11 — MEDIUM, подтверждено: дублирование между раскладками

`dupmeth.py` (побайтно одинаковые методы ≥ 6 строк в разных файлах):

- `transfer(boolean)` (16 строк, Ctrl+C/Ctrl+V функции) — одинаков в `DockMenuScreen`,
  `PanelMenuScreen`, `RainMenuScreen`, почти — в `CatalogMenuScreen`; рядом повторяется разбор
  клавиш (Ctrl+F/C/V, Esc, бинд, страницы имён) с небольшими отличиями;
- `suggestion()` (21 строка, Tab-дополнение ника) и `entries` — `render/menu/FriendsPage` и
  `gui-soup/FriendsCard`; `entries` — `ProfilesPage` и `gui-soup/ProfilesCard`; `find`/`entries` —
  `gui-soup/ItemThemesWindow` и `gui-system/ItemsPage`; `labels`/`index` — `DockRows`, `RainRows`,
  `SettingRows`, `gui-system/Controls`;
- машина появления таргет худа (кадровый шаг по `animationMillis`, `useShown` 200 мс, счётчик
  ударов и вспышка частиц, привязка к 3D-позиции в `measure`) повторена в трёх
  `TargetHudRenderer` (`hud-soup:100-121`, `hud-strange-legacy:82-103`, `hud-system:120-205`).

Обратный случай (общий примитив с ветками под стили) — F-06.

**Исправление.** `render/menu/MenuShortcuts` (поведение, без вида), общий помощник дополнения ника
и списков в `NamesPage`, `render/hud/TargetHudMotion` (состояние появления и ударов). **Объём** M.

### F-12 — LOW, подтверждено: владение ресурсами GPU и кадра

- Владельцы — статические синглтоны `render`: `Backdrop` (полный кадр RGBA8, ~8,3 МБ при
  1920×1080), `RainBlur` (4 текстуры половинного размера ~8,3 МБ + 7 буферов uniform),
  `GlassBackdrop`, тема `SystemLook` (`DynamicTexture`), `GuiTexture`, атласы `Fonts`/`RainFont`/
  `SdfFont`. Пересоздаются только при смене размера окна; при смене стиля или дизайна не
  освобождаются. Это не растущая утечка (объём ограничен), а удержание VRAM после того, как Rain/
  стекло больше не используются.
- Сброс кадра корректен: `GuiFrame.reset()` сбрасывает все 5 пулов, клипы `RainLook`, `GlassBackdrop`,
  атласы `Fonts`; пулы ограничены `ElementPool.LIMIT` и не сжимаются (по наибольшему кадру).
  Подписок, которые экран меню оставляет после закрытия, не найдено (единственная — `MenuShatter`,
  статическая).
- Размытие Rain делается каждый кадр с панелью Rain (7 проходов); в раскладке HUD Rain — каждый
  кадр игры. Замера стоимости нет (ADR-0083 честно не утверждает «дёшево»).

**Рекомендация.** Освобождать текстуры размытия после N кадров без запроса (как `Fonts`) и замерить
стоимость Kawase на кадр (`Timings`).

### F-13 — LOW, подтверждено: строки для пользователя не из локализации

`RainHotKeysRenderer.java:49` («KeyBinds»), `RainPotionsRenderer.java:64`, `RainCooldownsRenderer.java:62`,
`PulseHotKeysRenderer.java:47` («Hot Keys»), `PulsePotionsRenderer.java:82`,
`PulseCooldownsRenderer.java:59`, «hp» в `TargetHudRenderer.java:314`; у `hud-soup` нет lang вовсе
(«Potions» в `PotionsRenderer.java:76` — с SOUP). `009` §9. Другие модули HUD берут заголовки из lang
(`hud.system.cooldowns`, `hud.strange_legacy.potions`).

### F-14 — LOW, подтверждено: хрупкое состояние

- `hud-soup/SoupPalette.java:21-25` — изменяемые `private static` поля, общие для четырёх раскладок;
  корректно только потому, что `HudHost` вызывает `measure` прямо перед `draw`, а
  `SoupHudStyle.DesignedRenderer.measure` (`:107-110`) вызывает `use`, `draw` — нет.
- `render/RainTones.java:14-20` — публичные изменяемые поля.
- Обёртки `ClientTheme` без полной пересылки — F-08.

## 4. Не нарушение (проверено, править не нужно)

| Что | Почему не нарушение |
|---|---|
| `RainLook`, `RainFont`, `RainBlur`, `RainTones`, `RainAnim`, `RainIcons`, `SystemLook`, `SystemPaint`, `LinkenHudPanel` в `render` | Это примитивы дизайнов, а дизайн по ADR-0072 применим к любой раскладке; их используют и `gui-*`, и `hud-*` (`RainLook`: `gui-rain` + `hud-soup`; `LinkenHudPanel`: все три `hud-*`), а другого общего модуля у стилей нет |
| `CatalogMenuScreen` в `render/menu` | Два потребителя (`gui-strange-beta`, `gui-linken`); претензия только к веткам `Layout` (F-03, F-06) |
| `BrandMark` (лицо Strange) во всех раскладках | Знак клиента по решению владельца (ADR-0073), не ассет стиля; имя класса/файла — задача «rename» |
| `render/hud/HotBarRenderer` | Общий рисовальщик с `Paint` стиля; гейт засчитывает его только при `new` (`StyleParity.kt:46-56`); сейчас один потребитель — `hud-strange-legacy` |
| Три раскладки в `hud-strange-legacy` | Общие рисовальщики с параметром `StrangeHudLayout`, путь кода один — модульная проверка для них близка к раскладочной (в отличие от `hud-soup`, F-02) |
| `MenuMemory.dockSide` | Положение дока хранит `core` через API; стиль не делает ввода-вывода (`009` §5) |
| Ресурсы стилей между модулями | Скрипт по путям `GuiTexture.classpath`: ни один модуль не читает файлы ресурсов чужого модуля; нарушение F-04 — внутри `hud-soup` |
| Java-код против референсов | `javasim.py`: совпадают только строки шаблона API (`RenderPipeline.builder()`, `.withDepthTestFunction(…)`), копий логики не найдено |
| Сброс пулов по кадру | `GuiFrame.reset()` охватывает все пулы и клипы; переполнение пишет WARN один раз (`ElementPool.java`) |

## 5. Устаревшие и противоречащие документы

| № | Документ | Что не так |
|---|---|---|
| D-01 | `009` §4.2 п. 4 | «Элемент не показывается» — а ядро отдаёт элемент другому стилю (ADR-0023, `005` §4, `core/hud/HudEntry.java:45-73`). Закон противоречит коду и ADR |
| D-02 | `005` §1 | Описаны только стили `soup` (GUI) и `system`; нет Strange Legacy, Beta, Linken (две раскладки), Pulse, Rain, нет разделения «раскладка/дизайн» (ADR-0072), `DesignPreset`, `SurfaceLook`, `MenuPaint` |
| D-03 | `005` §2 | Стили по умолчанию `kuruma_gui_theme_1`/`kuruma_hud_theme_1`; в коде `"soup"` (`core/CompositionRoot.java:115-116`) |
| D-04 | `007` | Нет `render/menu`, `render/hud`, `SurfaceLook`, `MenuPaint`, `LinkenHudPanel`, `TargetHudParticles`, `CrossHairRenderer`, режима `MODE_GLOW`; список `FontFamily` без `PULSE_ICONS`, `SF_PRO_REGULAR`, `SF_PRO_MEDIUM`; «модуль render рисует всё, что рисуют стили» — теперь он ещё и содержит раскладки (F-03). `render/package-info.java` — то же |
| D-05 | `001` §3 «План» | `gui-pulse`, `hud-pulse` числятся планом, хотя `gui-pulse` — модуль, а HUD Pulse — раскладка `hud-soup` (ADR-0082) |
| D-06 | `modules/_planned/` | `gui-pulse/README.md`, `hud-pulse/README.md` — «заглушка, ожидается референс»: устарело; `hud-strange/README.md` говорит, что всё уже сделано. Папка противоречит `009` §1.3 («заготовок нет»); удалить или превратить в ссылки на ADR |
| D-07 | ADR-0026, «Как проверять» | Перечислены `ChatBarView`, `ItemPreviewView`; гейт требует ещё `CosmeticsView`. Не сказано, что проверка идёт по модулю, а не по раскладке (F-02) |
| D-08 | `THIRD_PARTY_NOTICES.md`, «Чего здесь нет» | Утверждение «шейдеров System DLC … своим кодом» опровергается F-01 |
| D-09 | Бриф координатора (нумерация) | «8 — Strange 2.0 → `_planned/hud-strange` (план)», а раскладка `strange_2` уже есть в `hud-strange-legacy` (ADR-0075); стоит учесть агенту «rename» |

Попутно для «rename»: id настроек содержат названия стилей (`betamenuclose`, `linkenhudstyle`,
`linkenhudshape`, `linkenshader`, группа `systempanels`); их переименование требует миграции конфига.

## 6. Предлагаемый порядок работ

1. F-01 — решение владельца по шейдерам; затем расширение `verifyProvenance` на референсы.
2. F-02 + F-05 — гейт по раскладке и без «бесплатного» `render`; закрыть вскрытые пробелы
   (`darkenHeader` Rain/Pulse, круглый таргет худ Rain).
3. F-03 — перенос экранов в модули стилей (вместе с «rename» или сразу после).
4. F-04, F-07, F-06 — объект дизайна и наборы значков раскладок.
5. F-08, F-09, F-10, F-11 — по одному коммиту, каждый с кадрами; F-12…F-14 и документы D-01…D-09
   — попутно (`009` §12: документы в том же коммите, что код).

## 7. Запись для журнала фаз

2026-11-24 — аудит «arch-styles» (`Docs/audit/2026-11-24-arch-styles.md`): 14 находок
(1 CRITICAL — шейдеры System с текстом DENTO, 3 HIGH — паритет проверяется по модулю, а не по
раскладке, раскладки Rain/Pulse/Linken Panel в общем `render/menu`, иконки SOUP в раскладках
Rain/Pulse/Linken HUD), 9 расхождений документов. Код не менялся.

## 8. Скрипты

Лежат в `/tmp/arch-styles/` на машине аудита, вызываются из корня дерева:

```
python3 /tmp/arch-styles/pergap.py . modules/hud-soup/src/main/java/dev/kuruma/hud/soup/RainHotKeysRenderer.java+modules/hud-soup/src/main/java/dev/kuruma/hud/soup/RainCard.java
python3 /tmp/arch-styles/modgap.py .
python3 /tmp/arch-styles/sim.py modules /home/claude/work/refs
python3 /tmp/arch-styles/common.py <наш.fsh> <эталон.fsh> 0
python3 /tmp/arch-styles/javasim.py modules /home/claude/work/refs/_dento_ref …
python3 /tmp/arch-styles/dupmeth.py modules/render/src/main/java/dev/kuruma/render/menu/*.java …
```

`pergap.py`/`modgap.py` повторяют регулярки `StyleParity.kt` (`MEMBER`, `CALL`), поэтому их выводы
сопоставимы с гейтом; `sim.py` нормализует строку удалением пробелов и комментариев и считает
долю строк нашего файла, встречающихся в эталоне.
