# Аудит функций визуала — 2026-12-06/07

Владелец: «нужно на 100% пройтись по каждой функции визуала и довести её до идеала… мне кажется, Geometric-штуки в
частицах фейковые; багов много, нужно всё найти». Ветка `claude/visuals-full-audit-d1a2ad`.

## Как проверялось

1. **Код против эталонов.** 58 функций `VisualsFeatureProvider` разбиты на пять групп (частицы, движение, бой, косметика,
   мир). По каждой — настройки, умолчания, пределы, числа, способ рисования, условия — против эталона из ADR функции
   (`refs/_soup_ref`, `_pulse_ref`, `_strange_ref`, `_linken_ref`, `_dento_ref`, `_rain_ref`, `_mio_ref`). Первый проход
   сделали подагенты (Haiku), каждую находку я перепроверил по обоим исходникам; ложные — в таблице «Проверено и
   оставлено».
2. **Кадры в игре.** Новые части QA-сцен ([ADR-0498](../ADR/0498-qa-scenes-cycle-mob-kills-clear.md)): `cycle=` перебирает
   стили или виды функции за один запуск, вариант пишется в чат; `mob=` — живучая цель для ударов; `kill=…*N` — кил
   каждые 4 с; `clear` — без жителей в кадре. Клиент на втором мониторе, без фокуса и нажатий. Листы кадров — в
   [`evidence/2026-12-06/visuals-audit/`](../evidence/2026-12-06/visuals-audit/): по клетке на вариант, подпись — вариант
   из лога, в чате кадра тот же вариант.

## Geometric — настоящая ли геометрия

| Где | Что это у эталона | У нас | Итог |
| --- | --- | --- | --- |
| Hit / Totem / Ambient Particles, Kill Effect, Trinket, TargetHud: вид **Geometric** (стиль 1) | SOUP: плоская текстура `geometric.png` (`ParticleRenderer`: `case "Geometric" -> queueTexturedParticle`) | та же плоская текстура (ассет SOUP) | совпадает: в эталоне это картинка, не 3D |
| Те же функции: **Cube / Pyramid** (стиль 1), группа «Geometrics» у Ambient | SOUP: каркас из линий, но повёрнутый вместе с камерой (`WorldParticle.render`) — «нарисованный» куб, со всех сторон одинаковый | с ADR-0497 (коммит `e6a66cab`) — каркас вращается в осях мира: обходишь — видишь другие грани; пирамида — поворот z, затем y, как у эталона | настоящая 3D-геометрия; кадр `hit-particles-style1-looks.jpg`, `geometric-style1-closeup.jpg` |
| World Particles стиля 6: **Куб / Ромб** | Pulse (`ParticleHandler`): 8 / 6 вершин, поворот вокруг случайной оси (матрица Родрига), тень по глубине `1 − 0,55·(0,5 + 0,5·d)`, линия 1,5 | `ParticleWireframe`: те же вершины, `rotationAxis` вокруг случайной оси, та же тень и линия | настоящая 3D-геометрия, совпадает; кадр `geometric-style6-closeup.jpg` |
| Частицы прыжка и следа стиля 6 (Pulse «Круг + частицы», «След + частицы») | только текстуры: Звезда, Кольцо, Спираль, Лучи (`ParticleTextures`) | те же текстуры | совпадает (это спрайты и у эталона) |
| GUI-частицы (TargetHud, Trinket): Cube / Pyramid | SOUP: каркас в 2D | `GuiParticles.wireframe`: поворот x и y, ортографическая проекция | совпадает |

Вывод: после ADR-0497 подмены нет нигде. «Geometric» в списке видов — это и в эталоне плоская картинка с
геометрическим узором; объёмные — Cube, Pyramid (стиль 1) и Куб, Ромб (стиль 6), они рисуются линиями в 3D.

## Таблица функций

Кадр — файл в [`evidence/2026-12-06/visuals-audit/`](../evidence/2026-12-06/visuals-audit/). «—» в «Что сделано» — расхождений не найдено.

| Функция | Стиль / режим | Что было не так | Что сделано | Кадр |
| --- | --- | --- | --- | --- |
| Hit Particles | STYLE1, 18 видов | — (SOUP: умолчания, виды, излучатель, разлёт совпадают) | — | `hit-particles-style1-looks.jpg` |
| Hit Particles | STYLE2, STYLE4, STYLE6, STYLE7, Impact, Bubble | — (Strange legacy, DENTO, Pulse, Rain, Strange 2.0 — числа совпадают) | — | `hit-particles-variants.jpg` |
| Hit Particles | STYLE2_SLASH | Свой придуманный эффект: 460 мс, цвет клиента, 16 кусков, наклон 0,6; в игре почти не виден. У эталона Slash — один из видов удара с общими цветом, размером, длительностью | Slash по Strange 2.0: 22 куска, дуга 2,1 рад, раскрытие 0,5→1,25, наклон ±0,85, группа «След удара» ([ADR-0502](../ADR/0502-hit-slash-as-reference-shock-floor.md)) | `hit-particles-variants.jpg` |
| Hit Particles | Shock | Кольцо на 1,1 ниже точки удара: у цели ниже игрока уходило под землю (у эталона так же) | Кольцо не ниже ног цели ([ADR-0502](../ADR/0502-hit-slash-as-reference-shock-floor.md)) | `hit-particles-variants.jpg` |
| Totem Particles | STYLE1, формы Phoenix, Soul, Chains, Glitch, Joker | — (SOUP; формы — оракулы ADR-0264…0266) | — | `totem-particles-forms.jpg` |
| Ambient Particles | STYLE1, 19 видов | Светлячки: блок под частицей брался по `(int)` — при отрицательных координатах соседний блок | `BlockPos.containing` ([ADR-0501](../ADR/0501-small-fixes-jump-ghost-cursor-firefly.md)) | `ambient-particles-style1-looks.jpg` |
| Ambient Particles | STYLE2, STYLE4, STYLE6, STYLE7 | — (стиль 6 — мелкие кольца в радиусе 30, как Pulse) | — | `ambient-particles-variants.jpg` |
| Cursor Particles | — | «Радуга» и «Цвет» видны, хотя цвет задаёт шейдерная тема | Скрыты, когда не влияют ([ADR-0501](../ADR/0501-small-fixes-jump-ghost-cursor-firefly.md)) | тест (оракул) |
| Particle Tweaks | — | — | — | — |
| Jump Circles | STYLE1, 2, 4, 6, 7 | При смене стиля круги прежнего дорисовывались 2–4 с под новым | Смена стиля очищает все наборы ([ADR-0501](../ADR/0501-small-fixes-jump-ghost-cursor-firefly.md)) | `jump-circles-variants.jpg` |
| Trails | STYLE1, 2, 4, 6, 7, 9 | — (стиль 2: при беге сзади вспышки «штрихов» складываются в белое пятно — так и у эталона: ×7, аддитивно) | — | `trails-variants-back.jpg`, `trails-variants-front.jpg` |
| Ghost | — | Время до 5000 мс, у Strange 300–3000 | 300–3000 ([ADR-0501](../ADR/0501-small-fixes-jump-ghost-cursor-firefly.md)) | `cosmetics-and-movement.jpg` |
| Flying Cubes, Dash Cubes, Jump Hit, Ninja Run, Player Animations | — | — (Strange, Linken — числа совпадают) | — | `cosmetics-and-movement.jpg` |
| Target Render | STYLE1, 2, 4, Rig, 6, 5, 7 | — (SOUP Legacy/Circle/Ghosts, Strange Image — числа совпадают; «разыменование null» в `prepareLegacy` — ложное, `visible` уже требует цель) | — | `target-render-variants.jpg` |
| Hit Color | Standard, 6, 7 | — | — | `hit-color-variants.jpg` |
| Hit Bubbles | STYLE1, 2, 6, 7 | — | — | `hit-bubbles-variants.jpg` |
| Hitboxes | STYLE1, 2, 4, 6, 7 | — | — | `hitboxes-variants.jpg` |
| Damage Numbers, Hit Waves, Hit Range | — | — (Hit Range стиля 5: нет настроек вращения и глубины Linken — вращение у ровного кольца не видно) | — | `misc-hits.jpg` |
| Kill Effect | STYLE1, 2, Shatter, Spirit, Soul, Portal, Tornado, Souls, 5, 9 | — («Шахед» не трогали — другая сессия) | — | `kill-effect-variants.jpg` |
| End Crystal | — | — | — | `cosmetics-and-movement.jpg` |
| Block Highlight | STYLE4 | Нет настройки «Сквозь стены» (у DENTO есть, по умолчанию вкл.) | `style4walls`, по умолчанию да ([ADR-0499](../ADR/0499-block-highlight-style4-walls-style5-speed.md)); на кадре блока под ногами до/после разницы не видно — сцены с закрытой частью коробки не снято | `block-highlight-style4-walls.jpg` |
| Block Highlight | STYLE5 | Скорость шейдера не влияла на обычную заливку и контур (у Linken влияет) | Фаза × скорость ([ADR-0499](../ADR/0499-block-highlight-style4-walls-style5-speed.md)) | `block-highlight-variants.jpg` |
| Block Highlight | STYLE1, 2, 6 | — | — | `block-highlight-variants.jpg` |
| China Hat | STYLE1 | «На друзьях» по умолчанию выключено, у SOUP и Linken включено | Включено ([ADR-0500](../ADR/0500-cosmetics-orbit-trails-hat-friends.md)) | `china-hat-variants.jpg` |
| China Hat | STYLE2, 6 | — (стиль 2 — расширенная Strange legacy-hud: альфа 255, контур 2,5) | — | `china-hat-variants.jpg` |
| Orbit Spheres | эффекты Нет / След / Огненный след, режимы | Следы не очищались при выключении эффекта и уменьшении числа сфер — старые точки возвращались | Очистка каждый кадр ([ADR-0500](../ADR/0500-cosmetics-orbit-trails-hat-friends.md)) | `orbit-spheres-effects.jpg`, `orbit-spheres-modes.jpg` |
| Halo, Halo Sprites, Halo Torus, Wave Cape, Lightwear | — | — (Halo Sprites сложением — верно: фон текстуры эталона чёрный непрозрачный) | — | `cosmetics-and-movement.jpg` |
| Kuruma Cape, Capes, Model Cosmetics, Shoulder Parrot, Rudy, Emotes, Graffiti, Trinket | — | — по коду; в игре сняты ранее (Руди, гардероб — ADR-0482, 0486) | — | — |
| BreakHighlight, Borders, TNT Timer, Arrow Nametag, NameTags, Player Outlines, Dropped Items, Trajectories, Item Radius, Shulker Preview, Hands Shader, Screen Filters, Glint, Armor Color, Fog Blur, World Tint, Player Scaler, Skin Swap | — | — по коду (TNT Timer — Pulse; Trajectories — ванильная физика и Mio; «порядок гравитации» у бросков — ложная находка, у ванили сначала гравитация и сопротивление, потом шаг) | — | — |

## Проверено и оставлено

| Находка | Почему оставлено |
| --- | --- |
| Выделения памяти в кадре: `String.format` в TNT Timer (только при TNT рядом), лямбды и `AABB` в Break Highlight, `Vec3`/`ClipContext` в Trajectories, `new double[]` в следах сфер, `new Matrix4f` в Target ESP стиля 2 | ADR-0323 п. 4: мелкие выделения, которые снимает JIT, без замера не «чинят» |
| Волна блоков стиля 6 проверяет рельеф в кадре | Это отдельный алгоритм Pulse. Замер и снимок рельефа сделаны для Jump Hit ([ADR-0503](../ADR/0503-jump-hit-ground-snapshot.md)) |
| Шейдерная заливка стиля 5 выключена по умолчанию (у Linken включена) | Нет кадров эталона для сравнения вида; решение владельца |
| Halo Sprites: нет «Shader Colors» Strange | Новая настройка, не поломка; в бэклог |
| Подписи «Shader Colors», «Shader Theme», «Circle Radius» по-английски в ru | Это названия настроек эталона Strange; по решению владельца названия эталонов не переводятся |
| Style2 World Particles: числа legacy-hud (6 спавнов, ±1,2), а у legacy-gui — 7, ±2 | Два снимка эталона расходятся; взят более новый (legacy-hud) |
| Totem Particles: при «количество < длительность» частиц больше | Так же у SOUP |

## Вторая часть аудита, 7 декабря

| Проверка | Результат |
| --- | --- |
| Block Highlight, стиль 4 | Видимые нижние рёбра и заливка поверх передней плиты только при включённом «Сквозь стены». Серия OFF → ON → OFF в `block-highlight-style4-occlusion.jpg`, [ADR-0505](../ADR/0505-visual-audit-scene-fixtures.md). |
| Jump Hit | Снимок коллизий при появлении эффекта, включая все коробки ступенчатых форм. В тесте на 48 кадров 3 125 760 → 158 400 Б выделений на подготовку поверхности. [ADR-0503](../ADR/0503-jump-hit-ground-snapshot.md). |
| Jump Circles, стиль 6 | После смены подрежима дорисовывались эффекты предыдущего. Смена подрежима теперь очищает все активные формы этого стиля. [ADR-0504](../ADR/0504-jump-mode-switch-and-ash.md). |
| Kill Effect, стиль 9 | По источнику Mio пепел опускается от точки на два блока выше ног цели. За одно срабатывание используется один вид пепла и срок увеличивается на 15 тиков. Приведено к этому поведению с существующими настройками количества и разлёта. [ADR-0504](../ADR/0504-jump-mode-switch-and-ash.md). |
| Hands Shader, Balatro | Проверка происхождения обнаружила совпадающие фрагменты в существующем шейдере. Узору оставлены базовая геометрия, сетка и палитра, расчёт перенесён в диагональные координаты. Численное сравнение и игровой кадр в [ADR-0506](../ADR/0506-balatro-hand-diagonal-folds.md). |

### Повторная сверка по исходникам

| Эффект | Сопоставление |
| --- | --- |
| Формы тотема | В Pulse 2.0 открыты пять пар `core/totem_*`. Phoenix задаёт изгиб и свечение перьев, Soul обрабатывает оболочку и нить, Glitch смещает клетки, Chains сегментирует и разрывает звенья, Joker рисует грань карты и знак. Меши эталона строит нативный код. В проекте собственные сетки и загрузка параметров под эти шейдеры. Совпадение вершин, креплений и времён нативного генератора по снимку исходников не устанавливается. [ADR-0264](../ADR/0264-style6-totem-effect.md), [ADR-0265](../ADR/0265-style6-totem-shackles-glitch.md), [ADR-0266](../ADR/0266-style6-totem-joker.md). |
| Walk Trail | В читаемом `TrailsModule` Pulse 1.21.11 есть три режима, история позиций своего игрока для ленты, спавн под ногами или по высоте тела и выбор физики частиц. Базовая длина 8 в диапазоне 2–16, разлёт частиц 0,3 в диапазоне 0,15–0,35. Эти режимы и параметры есть в `WalkTrail`. Правила формирования пунктиров и затухания в нативном Pulse 2.0 не доступны. Собственная реализация описана в [ADR-0242](../ADR/0242-style6-trail-types.md). |
| Spark Trails | В `WorldParticlesModule` Pulse 1.21.11 видны спавн вокруг игрока, восемь звёзд на единицу плотности, падение на 0,04 за тик, отдельная искрящаяся частица и след снаряда. `Style6WorldParticles` и `SparkTrails` воспроизводят этот сценарий. След снаряда ограничен дальностью и видимостью по [ADR-0126](../ADR/0126-pulse-world-particles.md). |
| Trail Ribbons | В читаемом `TrailsModule` Pulse 1.21.11 длительность 0,7 с, размер 0,35, свечение 40, четыре ленты и 44 выборки истории. `TrailRibbons` сохраняет эти параметры и затухание на ходу. Сопоставление по кадрам нативного Pulse 2.0 ограничено доступным снимком. |
| Trail Echoes | `trail_echo` Pulse 2.0 задаёт подсветку краёв по координатам грани, бегущие строки и распад снизу. `TrailEchoes` передаёт снимок позы и время жизни в этот проход. Порог нового снимка, лимит копий и доля скина заданы проектом, поскольку генератор в эталоне нативный. [ADR-0242](../ADR/0242-style6-trail-types.md). |
| Jump Distortion | `JumpShockwave` Pulse 1.21.11 хранит восемь фронтов, параметры по умолчанию 1,4 с, 24 блока, 2,5 блока и 18 блоков/с. Проект использует те же настройки, восстанавливает поверхность по глубине и применяет искажение в одном проходе. Код огибающей и компоновка буфера свои. [ADR-0125](../ADR/0125-pulse-jump-shockwave.md). |
| Emotes | `BobjLoader`, `BobjSkinning` и `BobjEmoteFeatureRenderer` Pulse 1.21.11 сопоставлены с `RigReader`, `BoneClip`, `RiggedMesh` и `EmotesFeature` по порядку преобразований, весам костей, типам интерполяции и условиям остановки. Сетевой каталог, синхронизация и раздельные сегменты ванильной брони ног исключены при переносе локального режима. [ADR-0183](../ADR/0183-local-emotes.md). |
| Graffiti | `GraffitiDecoder` Pulse 1.21.11 использует минимум 20 мс на кадр и задержку 100 мс при отсутствии значения. `GraffitiLibrary`, `GraffitiFeature` и `Decals` используют подготовленные кадры, привязывают рисунок к грани и проверяют, что блок ещё существует. Перенос рассчитан на локальное размещение. [ADR-0184](../ADR/0184-local-graffiti.md). |
| Bedrock-модели | `GeoModelParser` и `GeckolibCosmeticRenderer` Pulse сопоставлены с `BedrockGeometry`, `BedrockAnimations` и `ModelPose` по зеркалу X, pivot, повороту UV, раздутию куба, переходу состояния и циклу текстуры. Явные режимы интерполяции в проекте учитываются как расширение формата. [ADR-0175](../ADR/0175-bedrock-geometry.md), [ADR-0176](../ADR/0176-bedrock-animations.md). |
| Lightwear | В `cosmetic/Cosmetics` Strange 2.0 те же три слота, ограничение шага часов 0,05 с, догоняющий поворот короны ×7,5 и три прохода материала. Свои формы строятся в `WearMesh` и пакетах косметики. По умолчанию слоты пусты по решению о гардеробе. [ADR-0191](../ADR/0191-worn-light-cosmetics.md). |

### Сопоставление новых игровых сцен с решениями о переносе

| Сцена | Граница паритета |
| --- | --- |
| Плащи, попугай, модели | Kuruma Cape — собственный плащ. Capes показывают неподвижную текстуру и вертикальную ленту кадров. Попугай использует ванильную модель на выбранном плече по DENTO. Модели используют отдельные слоты головы, спины и крыльев. [ADR-0066](../ADR/0066-kuruma-cape.md), [ADR-0067](../ADR/0067-system-shoulder-parrot.md), [ADR-0174](../ADR/0174-bedrock-model-cosmetics.md), [ADR-0233](../ADR/0233-capes-folder.md). |
| Границы, блок и предметы | Borders стиля 9 строит границы чанков по Mio. Break Highlight растит область покрытия по стадиям разрушения. Item Radius использует имя и тип предмета для выбора формы. Dropped Items использует подпись количества и вариант контура по DENTO. [ADR-0262](../ADR/0262-style9-borders.md), [ADR-0058](../ADR/0058-system-item-radius.md), [ADR-0063](../ADR/0063-system-dropped-items.md). |
| Таймер и траектория | В TNT Timer видны время над взрывчаткой и карточка Pulse. В траектории Mio проверены линия и маркер попадания с проверкой глубины, параметры полёта берутся из поведения предмета. [ADR-0251](../ADR/0251-tnt-and-fall-cards.md), [ADR-0261](../ADR/0261-style9-trajectories.md). |
| Подписи, контур и масштаб | NameTags отображает экипировку видимого игрока по правилам DENTO. Player Scaler меняет отображение видимого игрока. Подмена скина по Linken использует локальную текстуру проекта. [ADR-0060](../ADR/0060-system-name-tags.md), [ADR-0210](../ADR/0210-player-glow.md), [ADR-0055](../ADR/0055-system-player-scale.md), [ADR-0428](../ADR/0428-skin-swap.md). |
| Шейдеры, цвет и размытие | Блеск зачарования проверялся на мече с ванильным флагом свечения. Окраска брони проверена на трёх алгоритмах. Дымка по дальности соответствует переносу Linken, глубина резкости — Mio, оттенок мира — DENTO. [ADR-0263](../ADR/0263-style6-custom-enchant-glint.md), [ADR-0241](../ADR/0241-armor-color.md), [ADR-0077](../ADR/0077-linken-fog-blur.md), [ADR-0314](../ADR/0314-depth-of-field.md), [ADR-0054](../ADR/0054-system-world-tint.md), [ADR-0484](../ADR/0484-hand-pass-whole-frame-order.md). |
| Интерфейс и частицы | Shulker Preview сохраняет два сценария Linken, показ при наведении и при удержании. Trinket работает в инвентаре выживания. Particle Tweaks меняет ванильные виды по отдельности. В Cursor Particles показаны три способа окраски. [Карточка Linken](../FEATURE_POOL/linken.md), [ADR-0019](../ADR/0019-inventory-overlays-and-gui-particles.md), [ADR-0311](../ADR/0311-particle-tweaks.md), [ADR-0501](../ADR/0501-small-fixes-jump-ghost-cursor-firefly.md). |

## Покрытие реестра

Эта таблица относится к `VisualsFeatureProvider`. Ссылки на файлы кадров собраны в [индексе](../evidence/2026-12-06/visuals-audit/README.md). Листы первой части подтверждают ранее отснятые сочетания. Отдельный [перечень режима и кадра по каждой настройке](2026-12-07-visuals-options.md) содержит 215 перечислений и списков выбора из запущенного клиента.

| Функция | Стили, режимы и покрытие |
| --- | --- |
| Block Highlight | 1, 2, 4, 5, 6 — `block-highlight-variants.jpg`. Стиль 4 OFF/ON — `block-highlight-style4-occlusion.jpg`. Для шейдерных палитр и анимаций стилей 2, 5 и 6 кадр показывает один набор параметров, остальные конфигурации сверены по коду. |
| Hitboxes | 1, 2, 4, 6, 7 — `hitboxes-variants.jpg`. Стиль 6 NORMAL/CORNERS при включённом ванильном показе — `hitboxes-style6-modes.jpg`. Остальные сочетания заливки и шейдерных тем отдельно не переснимались. |
| China Hat | 1, 2, 6 — `china-hat-variants.jpg`. Шляпа друга при двух сетевых игроках проверена только по логике отбора. |
| Halo | `cosmetics-and-movement.jpg`, кольцо. |
| Halo Sprites | `cosmetics-and-movement.jpg`, спрайты с аддитивным свечением. |
| Halo Torus | `cosmetics-and-movement.jpg`, тор. |
| Orbit Spheres | STATIC, ORBIT, SPIRAL, SPIRAL_V2, WAVES — `orbit-spheres-modes.jpg`. NONE, TRAIL и FIRE_TRAIL с шестью сферами — `orbit-spheres-six.jpg`. |
| Emotes | Колесо и воспроизведение одной эмоции — `emotes-graffiti.jpg`. Все 14 клипов проверены существующим `RiggedMeshTest` на обоих ригах, отдельные игровые кадры остальных клипов отсутствуют. |
| Graffiti | Панель, предварительный просмотр и декаль — `emotes-graffiti.jpg`. Покадровая проверка всех 21 изображений каталога отсутствует. |
| Kuruma Cape | `cape-model-cosmetics.jpg`, фирменная текстура со спины. |
| Shoulder Parrot | Четыре расцветки и оба плеча — `shoulder-parrot-modes.jpg`. Сочетание каждого цвета с каждым плечом отдельно не снималось. |
| Model Cosmetics | Голова, спина, анимированные крылья и анимированная текстура — `cape-model-cosmetics.jpg`. Каждая модель каталога отдельно не снималась. Слот питомцев по ограничению задачи исключён. |
| Capes | Статический и анимированный плащи — `cape-model-cosmetics.jpg`. Остальные PNG и пользовательская папка по коду загрузчика, отдельные кадры отсутствуют. |
| Wave Cape | `cosmetics-and-movement.jpg`. |
| Ninja Run | `cosmetics-and-movement.jpg`. |
| Rudy Character | `cape-model-cosmetics.jpg` и игровая проверка [ADR-0482](../ADR/0482-rudy-character.md). |
| Lightwear | HALO, ORBIT, SPIRES, KAGUNE, SERAPH, TENDRILS, SHARDS, EMBERS, RUNES — `lightwear-modes.jpg`. NONE очищает соответствующий слот. |
| Jump Circles | 1, 2, 4, 6, 7 — `jump-circles-variants.jpg`. Стиль 4 PARTICLES/WAVES, стиль 6 CIRCLE, PARTICLES, CIRCLE_AND_PARTICLES, BLOCK_WAVE, SHADER_WAVE, FROST, LOTUS — `jump-circles-style4-6-modes.jpg`. Независимые текстуры и триггеры других стилей отдельно не переснимались. |
| Target Render | 1, 2, 4, Rig, 5, 6, 7 — `target-render-variants.jpg`. Семь режимов стиля 6, в том числе ARROWS, DIAMONDS, CUBES для ORBIT — `target-render-style6-modes.jpg`. Внутренние варианты текстур и траекторий прочих стилей остались проверкой по исходникам. |
| Friends Target Render | LEGACY, CIRCLE, GHOSTS — `avatar-targets.jpg`. Взаимодействие с настоящим вторым игроком и три приоритета при совпадении целей отдельно не снимались. |
| Trails | 1, 2, 4, 6, 7, 9 — `trails-variants-back.jpg`, `trails-variants-front.jpg`. PARTICLES/STRIP стиля 2, пять форм и три режима движения стиля 6, STEPS/LINE/SPRITES стиля 7, цвет и радуга стиля 9 — `trails-submodes.jpg`. |
| Borders | `world-overlays.jpg`, границы соседних колонн чанков. Дальность и затухание на одном наборе параметров. |
| Particle Tweaks | TOTEM, FIREWORK, EXPLOSION, DAMAGE, PORTAL, ASH, WHITE_ASH — `particle-tweaks-modes.jpg`, по одной видимой окраске. Скорость и количество покрывает `ParticleTweaksFeatureTest`. |
| Break Highlight | `world-overlays.jpg`, собственное разрушение белого блока. Чужое разрушение требует отдельного второго игрока. |
| Hit Particles | Стиль 1 — `hit-particles-style1-looks.jpg`. Стили 2 и 4 — `hit-particles-style2-4.jpg`, стиль 6 — `hit-particles-style6-textures.jpg` и `hit-particles-style6-motion.jpg`, стиль 7 — `hit-particles-style7-modes.jpg`. Slash, Impact, Shock, Bubble — `hit-particles-variants.jpg`. Условия каждого вида со всеми настройками физики в комбинации отдельно не снимались. |
| Hit Color | Standard, 6, 7 — `hit-color-variants.jpg`. |
| Damage Numbers | `misc-hits.jpg`. |
| TNT Timer | `world-overlays.jpg`, таймер у TNT и карточка HUD. |
| Arrow Nametag | `named-arrow.jpg`, именованная неподвижная стрела. |
| Totem Particles | STYLE1 / формы Phoenix, Soul, Chains, Glitch, Joker — `totem-particles-forms.jpg`. Остальные сочетания текстур и цвета имеют общие проверки эмиттера. |
| Hit Bubbles | 1, 2, 6, 7 — `hit-bubbles-variants.jpg`. |
| Ambient Particles | 1 (19 видов), 2, 4, 6, 7 — `ambient-particles-style1-looks.jpg`, `ambient-particles-variants.jpg`, `geometric-style6-closeup.jpg`. Особые траектории звёзд и следа снаряда дополнительно проверены по коду. |
| Kill Effect | 1, 2, Shatter, Spirit, Soul, Portal, Tornado, Souls, 5, 9 — `kill-effect-variants.jpg`. Семь режимов стиля 2 для убийства и срабатывания тотема — `kill-effect-style2-modes.jpg` и `kill-effect-style2-totem-modes.jpg`. В части кадров тотем закрывает середину эффекта. ASH, LIGHTNING, BOTH — `kill-effect-style9-modes.jpg`. Для «Шахеда» действует проверка [ADR-0493](../ADR/0493-style6-shahed-orientation-freeze-runner.md). |
| End Crystal | `cosmetics-and-movement.jpg`. |
| Trinket | 10 значков — `trinket-icons.jpg`. Бросок, полный набор звуков и сочетаний частиц отдельно не проверены. |
| Hands Shader | Пять стилей 1, 2, 4, 6, 8 — `hands-shader-styles.jpg`. Balatro после правки — `hands-balatro.jpg`. Остальные внутренние наборы шейдеров, режимы смешивания и индивидуальные правила предметов отдельно не переснимались. |
| Screen Filters | NATURAL, CINEMATIC, COLD_NIGHT, GOLDEN_HOUR, DREAM и режимы FRAMES/CAMERA — `screen-filters-modes.jpg`. Статический кадр сам по себе не показывает историю размытия. |
| Glint | CLASSIC и STYLE6 — `glint-armor-color.jpg`. Показан градиент стиля 6. STATIC, PEARL и все сочетания SILK/SNAKE/PIXELS имеют только кодовую проверку. |
| Armor Color | STATIC, GRADIENT, DURABILITY — `glint-armor-color.jpg`. SELF и OTHERS сверены по условиям выборки, отдельно не снимались. |
| Fog Blur | По дальности и с глубиной резкости — `tint-fog-blur.jpg`. Автофокус и радуга отдельно не снимались. |
| World Tint | `tint-fog-blur.jpg`. |
| Player Scaler | Пропорциональный и по осям — `avatar-targets.jpg` на локальном представителе удалённого игрока. |
| NameTags | `avatar-targets.jpg`, имя друга и его экипировка. Дополнительные настройки подписи проверены по коду. |
| Player Outlines | SILHOUETTE, AURA, STYLE6, GLOW — `avatar-targets.jpg` на локальном представителе удалённого игрока. |
| Dropped Items | CORNERS + TEXT и BOX + PLATE — `world-overlays.jpg`. Кластеризация проверяется исходниками и тестом. |
| Trajectories | 1, 9 — `trajectories-styles.jpg` на жемчуге. Разные предметы поддерживаются по коду и тестам режима полёта. |
| Item Radius | AURA, TRAP, PLATE, DISORIENT, REVEAL, FIRE_CHARGE — `item-radius-modes.jpg`, `item-radius-round.jpg`. |
| Shulker Preview | ALWAYS, HOLD до и во время удержания — `shulker-preview-modes.jpg`. |
| Cursor Particles | Shader Theme, радуга и ручной цвет — `cursor-particles-modes.jpg`. |
| Flying Cubes | `cosmetics-and-movement.jpg`. |
| Dash Cubes | `cosmetics-and-movement.jpg`. |
| Jump Hit | WAVE, PULSE, CIRCLES, EXPLOSION и триггер при приземлении — `jump-hit-patterns.jpg`. |
| Ghost | BOXES и PLAYER — `ghost-modes.jpg`. Альтернативные настройки шейдерной заливки проверены существующим оракулом. |
| Player Animations | XB, LOW и HI — `player-animations-modes.jpg`. |
| Hit Waves | `misc-hits.jpg`. |
| Hit Range | `misc-hits.jpg`. |
| Skin Swap | OTHERS и EVERYONE — `avatar-targets.jpg`, SELF — `skin-swap-self.jpg`. |

След летящей стрелы стиля 9 отдельно снят в `trails-style9-arrow.jpg`. Равномерное движение показано с выключенным следом собственного игрока.

## Сборка

`build --continue -Pkuruma.references=...` на JDK 21 завершился успешно. Прошли тесты, `verifyModNames`, `verifyStyleParity` и `verifyProvenance` по каталогу `refs`. Последний сообщил, что текстовое сравнение с ветками `legacy` и `limbo` пропущено, хотя их ссылки и объекты доступны через Git. Строгое совпадение с кодом этих веток по результату текстовой проверки не заявляется.

## Не успел

- Подтвердить на реальном втором игроке условия для друзей, чужого разрушения и серверные ограничения. В таблице отмечены сцены с локальным представителем удалённого игрока.
- Получить кадр каждого ассета гардероба, каждой эмоции и каждой декали. Показаны типы ассетов и примеры воспроизведения, детальное покрытие перечислено в строках функций.
- Получить исходники нативных генераторов Pulse 2.0 и живые референсные кадры для всех режимов. Сопоставлены читаемые исходники, шейдеры и доступные проверки. Умолчание шейдерной заливки Linken (стиль 5 Block Highlight) осталось на решении владельца, как в ADR-0499.
