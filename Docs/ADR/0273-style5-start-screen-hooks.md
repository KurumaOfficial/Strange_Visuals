# ADR-0273 — Хуки остальных стартовых экранов и рамка списков стиля 5

**Статус:** принято · 2026-12-01.

## Контекст

ADR-0170 дал стилю три экрана (главное меню, пауза, вопрос выхода), ADR-0225 — четвёртый (потеря
соединения). Linken 2.0 заменяет ещё загрузку и подключение (`LinkenLoadingScreen`,
`LinkenConnectRenderer`), список серверов (`CustomMultiplayerScreen`), хаб настроек
(`SettingsHubScreen`) и подэкраны паков, клавиш, языка и авторов (`screen/settings/*`).

## Решение

- В `StartScreenStyle` восемь методов по умолчанию, возвращающих `null` (ванильный экран остаётся):
  `connectScreen`, `loadingScreen`, `serverListScreen`, `settingsScreen`, `packsScreen`, `keybindsScreen`,
  `languageScreen`, `creditsScreen`. Каждый получает **ванильный экран**, а не его параметры.
- `StartScreens.replacement(Screen)` — одна точка: `StartScreenHost` по классу экрана
  (`ConnectScreen`, `LevelLoadingScreen`, `JoinMultiplayerScreen`, `OptionsScreen`, `PackSelectionScreen`
  с заголовком `resourcePack.title` — список пакетов данных создания мира остаётся ванильным —,
  `KeyBindsScreen`, `LanguageSelectScreen`, `CreditsAndAttributionScreen`) зовёт нужный метод; упавший
  стиль пишет ERROR со стеком и показывается ванильный экран. Хук — прежний `RuntimeBridge.startScreen`
  (`Minecraft.setScreen`), по одной ветке на ванильный экран.
- Стиль рисует, а **ванильный экран остаётся владельцем логики**: стиль-обёртка вызывает его `init`,
  `tick`, `removed`, `onClose` и (где нужно) нажатие его кнопок. Так подключение, загрузка, сохранение
  настроек, опрос серверов и возврат к предыдущему экрану остаются ванильными и не дублируются. Закрытые
  поля читаются через `kuruma_menu_screens.accesswidener` (модель пакетов, статус подключения, трекер
  загрузки, родитель списка серверов).
- Пакет `menu-screens/style5`: общая рамка `Style5ListScreen` — окно 1060 с верхней полосой (кнопка
  назад, «Настройки / имя», поиск 250×36), строки 44 через 8 (с подписью — 60), прокрутка, подвал с
  кнопками 40, рамка и уголки паузы; строки с чипами-кнопками и сеткой в несколько колонок. Подклассы дают
  строки и кнопки подвала. Перед миром (нет `minecraft.level`) фоном служит арт главного меню.

## Отличия от эталона

Шрифты — Inter Kuruma (ADR-0188); текст на русском и английском из lang `kuruma_menu_screens`;
музыкальный плеер не переносился (источник медиа не решён).

## Проверка

`StartScreenHostTest` (без стиля и без экрана остаётся ванильный), гейты сборки; кадры —
`Docs/evidence/2026-12-01/linken-rest/`.
