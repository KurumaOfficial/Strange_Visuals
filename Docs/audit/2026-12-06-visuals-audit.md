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
| Jump Hit: каждый кадр ~625 колонок `getCollisionShape` на эффект; волна блоков стиля 6 и скан стиля 2 — так же, как у эталонов | Цена кадра не замерялась (замеры на видеокарте запрещены, владелец играет); кандидат на кэш высот при появлении эффекта |
| Шейдерная заливка стиля 5 выключена по умолчанию (у Linken включена) | Нет кадров эталона для сравнения вида; решение владельца |
| Halo Sprites: нет «Shader Colors» Strange | Новая настройка, не поломка; в бэклог |
| Подписи «Shader Colors», «Shader Theme», «Circle Radius» по-английски в ru | Это названия настроек эталона Strange; по решению владельца названия эталонов не переводятся |
| Style2 World Particles: числа legacy-hud (6 спавнов, ±1,2), а у legacy-gui — 7, ±2 | Два снимка эталона расходятся; взят более новый (legacy-hud) |
| Totem Particles: при «количество < длительность» частиц больше | Так же у SOUP |

## Не успел

- Покадрово в игре не сняты: Kuruma Cape, Capes, Model Cosmetics, Shoulder Parrot, Emotes, Graffiti, Trinket, Break
  Highlight, Borders, TNT Timer, Arrow Nametag, NameTags, Player Outlines, Dropped Items, Trajectories, Item Radius,
  Shulker Preview, Hands Shader, Screen Filters, Glint, Armor Color, Fog Blur, World Tint, Player Scaler, Skin Swap,
  Friends Target Render, Particle Tweaks, Cursor Particles (меню). Код этих функций сверен.
- Подрежимы внутри стилей сняты не все: виды стилей 2, 4, 6, 7 у Hit Particles и Trails, режимы Kill Effect стиля 2,
  формы Target Render стиля 6 и т. п. — снят вид по умолчанию каждого стиля.
- Не сверены по исходникам (нативный код Pulse 2.0 или оракулы): формы тотема, Walk Trail, Spark Trails, Trail Ribbons,
  Trail Echoes, Jump Distortion, пепел стиля 9, внутренности Emotes, Graffiti, Bedrock-моделей, Lightwear.
