# Кадры аудита визуала (ADR-0498…0506)

Клиент 1.21.11 на втором мониторе, без фокуса и нажатий; кадр клиентской области раз в 0,25–0,5 с (`qa\cyc.ps1`).
Сцены `QaScreens` с перебором `cycle=<функция>.<настройка>@<тики>`: вариант пишется в чат кадра. В листе — по клетке на
вариант, кадр его отрезка с самым заметным эффектом; подпись — вариант из лога (совпадает с последней строкой чата).
Таблица «функция → режим → что было → что сделано → кадр» — [аудит](../../../audit/2026-12-06-visuals-audit.md).

| Файл | Сцена | Что видно |
| --- | --- | --- |
| `geometric-style1-closeup.jpg` | Ambient, стиль 1, виды Geometric + Cube + Pyramid, размер 8–10 | Плоские «Geometric» (текстура SOUP) и каркасные кубы и пирамиды в перспективе, повёрнутые по-разному |
| `geometric-style6-closeup.jpg` | Ambient, стиль 6 (Pulse), Куб и Ромб, размер 0,8 | Каркасы в перспективе, вращение вокруг случайных осей |
| `hit-particles-style1-looks.jpg` | свинья, удары каждые 11 тиков, 18 видов стиля 1 | Все виды; при размере по умолчанию частицы мелкие |
| `hit-particles-variants.jpg` | то же, 9 стилей, размер следа 1,6 | Новый Slash (полумесяц над целью), Shock на земле у свиньи, Impact, Bubble |
| `ambient-particles-*.jpg` | без цели | 5 стилей, 19 видов стиля 1 |
| `jump-circles-variants.jpg` | вид сзади, прыжки | 5 стилей |
| `trails-variants-back.jpg`, `trails-variants-front.jpg` | бег, вид сзади и спереди | 6 стилей; стиль 2 сзади — белое пятно вспышек, как у эталона |
| `target-render-variants.jpg`, `hit-color-variants.jpg`, `hit-bubbles-variants.jpg`, `hitboxes-variants.jpg`, `misc-hits.jpg` | свинья, удары | все стили |
| `kill-effect-variants.jpg` | новая свинья и кил каждые 4 с | 10 стилей |
| `block-highlight-variants.jpg`, `block-highlight-style4-walls.jpg` | взгляд под ноги | 5 стилей; стиль 4 до и после «Сквозь стены» — в этой сцене одинаково |
| `china-hat-variants.jpg`, `orbit-spheres-*.jpg`, `totem-particles-forms.jpg`, `cosmetics-and-movement.jpg` | вид спереди/сзади, `clear` | шляпы 3 стилей, сферы (эффекты и режимы), формы тотема на фейкплеере, нимбы, плащ, Lightwear, кристалл, кубы, Ghost, Ninja Run |

## Вторая часть аудита

Кадры сняты последовательно в копии мира `probe`. Клиент появлялся на правом дополнительном мониторе без активации окна. Координаты курсора, удержание привязок и действия в мире задавались внутри игры. Для листов кадры сопоставлены с отметками `qa frame` и `qa cycle` в логе. Номер справа от подписи — номер исходного кадра.

| Лист | Что проверялось |
| --- | --- |
| [block-highlight-style4-occlusion.jpg](block-highlight-style4-occlusion.jpg) | Один жёлтый куб за плитой. OFF → ON → OFF, видимый ориентир и ракурс прежние. Нижние грани появляются при ON. |
| [jump-hit-patterns.jpg](jump-hit-patterns.jpg) | Волна, пульс, три круга, взрыв, волна при приземлении. |
| [jump-circles-style4-6-modes.jpg](jump-circles-style4-6-modes.jpg) | Два режима стиля 4 и семь режимов стиля 6, включая шейдерную волну, иней и лотос. |
| [hit-particles-style2-4.jpg](hit-particles-style2-4.jpg) | Девять текстур и тема стиля 2, фиксированный и радужный цвета стиля 4. |
| [hit-particles-style6-textures.jpg](hit-particles-style6-textures.jpg), [hit-particles-style6-motion.jpg](hit-particles-style6-motion.jpg) | Десять текстур и восемь видов движения частиц стиля 6. |
| [hit-particles-style7-modes.jpg](hit-particles-style7-modes.jpg) | Девять видов стиля 7, включая RANDOM, и физика BOUNCE. |
| [target-render-style6-modes.jpg](target-render-style6-modes.jpg), [hitboxes-style6-modes.jpg](hitboxes-style6-modes.jpg) | Наведение на свинью, семь режимов Target Render и три формы ORBIT. Hitboxes показываются с включённым режимом хитбоксов Minecraft. |
| [kill-effect-style2-modes.jpg](kill-effect-style2-modes.jpg), [kill-effect-style2-totem-modes.jpg](kill-effect-style2-totem-modes.jpg), [kill-effect-style9-modes.jpg](kill-effect-style9-modes.jpg) | Режимы стиля 2 при убийстве и срабатывании тотема у собственного игрока. Оседающий пепел и молния стиля 9. |
| [trails-submodes.jpg](trails-submodes.jpg), [trails-style9-arrow.jpg](trails-style9-arrow.jpg), [ghost-modes.jpg](ghost-modes.jpg), [orbit-spheres-six.jpg](orbit-spheres-six.jpg) | Следы игрока стилей 2, 6, 7, 9, отдельный след стрелы, Ghost в двух режимах и три эффекта SPIRAL_V2 с шестью сферами. |
| [cape-model-cosmetics.jpg](cape-model-cosmetics.jpg), [shoulder-parrot-modes.jpg](shoulder-parrot-modes.jpg), [lightwear-modes.jpg](lightwear-modes.jpg) | Обычный и анимированный плащи, слой моделей, Руди, оба плеча и четыре окраски попугая, девять форм носимого света. |
| [emotes-graffiti.jpg](emotes-graffiti.jpg), [player-animations-modes.jpg](player-animations-modes.jpg) | Колесо эмоций и воспроизведение, предварительный просмотр и размещение граффити, три позы Player Animations. |
| [shulker-preview-modes.jpg](shulker-preview-modes.jpg), [trinket-icons.jpg](trinket-icons.jpg), [cursor-particles-modes.jpg](cursor-particles-modes.jpg) | Контейнер с двумя стопками, ALWAYS и HOLD, десять значков Trinket, три источника цвета следа курсора. |
| [world-overlays.jpg](world-overlays.jpg), [named-arrow.jpg](named-arrow.jpg) | Свой разрушаемый блок, границы чанков, TNT, два сочетания подписей и обводок предмета, подпись неподвижной стрелы. |
| [item-radius-modes.jpg](item-radius-modes.jpg), [item-radius-round.jpg](item-radius-round.jpg), [particle-tweaks-modes.jpg](particle-tweaks-modes.jpg) | Шесть подходящих предметов Item Radius и семь групп ванильных частиц с тестовой окраской. |
| [hands-shader-styles.jpg](hands-shader-styles.jpg), [hands-balatro.jpg](hands-balatro.jpg), [screen-filters-modes.jpg](screen-filters-modes.jpg) | Пять стилей рук с мечом и щитом, Balatro после переработки, фильтры и варианты размытия кадра. |
| [glint-armor-color.jpg](glint-armor-color.jpg), [tint-fog-blur.jpg](tint-fog-blur.jpg), [trajectories-styles.jpg](trajectories-styles.jpg) | Блеск меча, три варианта окраски брони, цвет мира, два вида размытия и два стиля линии броска жемчуга. |
| [avatar-targets.jpg](avatar-targets.jpg), [skin-swap-self.jpg](skin-swap-self.jpg) | Локальный представитель удалённого игрока с экипировкой, записью в друзьях и фиксированным направлением взгляда. Проверены NameTags, Player Outlines, Player Scaler, Skin Swap и Friends Target Render. На отдельном кадре Skin Swap включён только для своего игрока. |

Сценарии в [scenes](scenes/) запускаются с конфигурацией из `runs.json`. Текстовые файлы нужно положить в `devrun/run/qa/` внутри рабочего дерева. Базовые конфиги для кадров — из переданного набора QA. Тестовые координаты относятся к копии `probe`. Изолированное окно задаётся свойством `kuruma.qa.window=right` в JVM клиента. Поля `cfg` добавляют значения к базовым конфигам.

Покрытие по всем 57 функциям из реестра и причины, по которым отдельные варианты остались без кадров, указаны в [таблице аудита](../../../audit/2026-12-06-visuals-audit.md#покрытие-реестра).
