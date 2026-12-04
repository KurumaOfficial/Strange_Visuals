# ADR-0415: стиль 7, второй остаток — Menu3D, HitSounds, ник FakePlayer, пресеты взмаха (частично)

Статус: влито 2026-12-04 координатором. Полная сборка после `git merge main` зелёная (все гейты); в игре не проверялось. Ниже — записка агента на паузе, без изменений; номера 0416–0419 не использованы.

Ветка `agent/rain-rest-2`, дерево `/home/claude/work/wt-rain-rest-2`, дисплей 156. Сборка после последних правок НЕ запускалась.

## Сделано в коде (не проверено полной сборкой)
1. Menu3D (задача 1): причина найдена по декомпиляции — ванильный `GlCommandEncoder.copyTextureToTexture` передаёт ширину и высоту в `glBlitNamedFramebuffer` как дальний угол, поэтому копия с ненулевым смещением источника читает меньший прямоугольник и растягивает его (отсюда ~0,87×0,90 от нижнего левого угла). Исправление: `MenuShatter.Snapshot` копирует от (0,0) до дальнего угла обрезки, а обрезка находится по UV (`MenuShatter.Window`); `MenuGhost` и `MenuShatter` берут UV из снимка. Тесты `MenuShatterTest` дополнены; точечные тесты `MenuShatterTest`/`MenuGhostTest` были зелёными. Кадров «до/после» ещё нет («до» — `Docs/evidence/2026-12-02/rain-rest/m1_ghost_whole.png`).
2. HitSounds: 6 звуков эталона `style7_{bell,bonk,bubble,pop,uwu,vk}.ogg` (модуль hooks, `sounds.json`), `HitSound.STYLE7_*` в конце перечисления, `wav()` ограничен, тесты и lang (en/ru) обновлены, хеши добавлены в `SoundAssetsTest`.
3. FakePlayer: настройка `nickname` (по умолчанию `[Fake]`, пусто — по умолчанию), пересоздание копии при смене; тест и lang. Последняя правка — `this.fake` в слушателе (была ошибка «illegal forward reference»).
4. SwingAnimation: `SwingType.STYLE7_1..5`, `Style7HandSwing`, настройка `style7strength` (20–75), `Style7HandSwingTest`, lang; в `HandTweaksOracleTest` исключены типы и настройки стиля 7.

## Ещё не сделано
- Сборка и проверка пунктов выше (`compileJava` features-client падал только на forward reference — исправлено, не перепроверено).
- COPYRIGHT_RISKS.md: добавить строки (звуки `style7_*` — в т.ч. «VK»; ассеты `bubble.png`, `glow.png`, `rain.png` при переносе) и THIRD_PARTY_NOTICES.
- CustomHitBox как вариант `STYLE7` у `HitboxesFeature` (заливка = альфа цвета ×0,25, пунктир отрезками длины «разрыв», эффект урона к красному со скоростью 14/11 в секунду и силой 0,78, только игроки, предел MarkRange, без аллокаций в кадре).
- Вид HitBubbles и JumpCircle стиля 7 (текстуры `bubble.png`, `glow.png`, `rain.png` из `_rain_ref`), пунктир Blink (`GhostFeature`, режим «Боксы»), размер ScoreBoard (в ядре `HudEntry` + 8 строк в `style-parity.txt`), «Плавность» HitColor, значки голода и подъём пузырей у Saturation, увеличение GUI при Zoom.
- Темы Interface: в коде уже есть (шесть пресетов, ADR-0148) — карточка устарела, пометить перенесённым.
- ItemViewModel «интерактивное перемещение» — решено оставить остатком (перетаскивание предмета мышью, большой срез).
- Документы: ADR 0415–0419, `FEATURE_POOL/rain.md`, `TRANSFER_QUEUE.md`, HANDOFF §5.2; кадры в `Docs/evidence/2026-12-02/style7-rest-2/`; `git merge main`; полная сборка; один запуск клиента (`free -m` ≥ 2,5 ГБ, -Xmx2G).

## Следующий шаг
`git merge main`, `flock … ./gradlew :modules:features-client:compileJava`, затем тесты затронутых модулей; дальше CustomHitBox.
