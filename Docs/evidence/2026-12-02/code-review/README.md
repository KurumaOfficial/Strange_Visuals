# Игровая проверка среза `code-review`, 2026-12-02

Клиент Fabric 1.21.11 из ветки `agent/code-review` (после коммитов 4c7c4ead…ece7fbc8), экран 1920×1080 (кадры в JPEG), программный
GL, дисплей 171, один запуск, `timeout 280`. Конфигурация: стартовые экраны — стиль 8 (`startScreens.selected = style8` в
`config/kuruma/client.json` запуска). Цель — проверить, что миксины, переписанные в срезе (`ScreenMixin`,
`MessageScreenBackdropMixin`, новый вызов `ScreenAccessor.kuruma$renderBlurredBackground`), применяются и фон стиля 8 рисуется
тем же путём, что и раньше.

| Кадр | Что показывает |
| --- | --- |
| [shot1.jpg](shot1.jpg) | главное меню стиля 8 на шейдере |
| [shot2.jpg](shot2.jpg) | «Выбор мира» (ванильный экран) на фоне стиля 8: путь `StartBackdrop.paint` через `ScreenMixin`, без ванильного размытия (`blursBackdrop` = false) |
| [shot3.jpg](shot3.jpg) | «Загрузка местности», нарисованный статус стиля 8 на том же фоне: путь `MessageScreenBackdropMixin` и `LevelLoadingScreenStatusMixin` |

После экрана загрузки игра вошла в мир (мир «New World»). В журнале клиента нет исключений и ошибок миксинов; из ошибок только
известные для среды: OpenAL (`Failed to open OpenAL device`), Realms. Сравнения «до/после» по пикселям нет: шейдер фона
анимирован, кадр до среза не снимался; проверка — что экран нарисован и клиент не падает.
