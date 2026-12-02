# ADR-0349 — `ProgressScreen` стиля 8 подтверждён в игре; места вызова

**Статус:** принято · 2026-12-02. Закрывает остаток [ADR-0340](0340-qa4-game-pass.md) по [ADR-0289](0289-style8-backdrop-and-status-screens.md).

## Что показала игра

Экран состояния стиля 8 на месте `ProgressScreen` показан двумя путями (кадры — [`evidence/2026-12-02/qa-5/`](../evidence/2026-12-02/qa-5/README.md)):

- **выход с сервера** — локальный выделенный сервер 1.21.11 (`online-mode=false`, плоский мир, порт 25598), клиент входит `-PquickPlayServer`, «Disconnect» в меню
  паузы: кадр `progress-screen-disconnect` — знак, полоса, «0 %» на фоне шейдера стиля 8;
- **вход в одиночный мир из списка миров** — кадр `progress-screen-world-load`: тот же экран между «Preparing Resources…» (ванильная рамка) и `LevelLoadingScreen`.

В журнале клиента при временной печати в миксине (в коммит не вошла) `ProgressScreen.render` вызван на потоке рисования, `stop=false`, стиль отрисовал экран (`painted=true`).

## Места вызова (по байткоду `Minecraft`, `javap -c`)

`disconnectWithProgressScreen()` → `disconnect(new ProgressScreen(true), false, …)` → `setScreenAndShow(экран)` = `setScreen` + один принудительный `runTick(false)`, то есть
**один кадр рисуется сразу**, до всего остального. Вызывают его четыре места: `doWorldLoad` (начало загрузки любого одиночного мира: из списка миров, `quickPlaySingleplayer`),
`disconnectFromWorld(Component)` при выходе не из встроенного сервера (выход с сервера, кик, ошибка соединения), `abortResourcePackRecovery` и `destroy`
(закрытие клиента). Выход из одиночного мира идёт другим путём — `disconnectWithSavingScreen()`: рамка «Saving world» (`GenericMessageScreen`), поэтому в qa-4 экрана не было.

## Почему qa-4 его не увидел

1. Выход из одиночного мира `ProgressScreen` не создаёт (см. выше).
2. Вход в мир: экран живёт одну–две секунды (до `LevelLoadingScreen`), а при `-PquickPlay` он целиком закрыт затухающей заставкой Mojang.
3. Выход с сервера: кадр лежит в окне, пока следующий кадр не нарисует меню «Мультиплеер» (после выхода с сервера игра возвращается в список серверов, не в заголовок).
   Снимать нужно с шагом около 0,1 с сразу после нажатия «Disconnect».

## Отклонения от эталона

Не найдено: фон, знак, полоса и проценты те же, что на `LevelLoadingScreen` и `ConnectScreen` ([ADR-0289](0289-style8-backdrop-and-status-screens.md)). Заголовок `ProgressScreen`
у игры пуст (`header == null`, пока никто не вызвал `progressStart`), поэтому строки на экране нет; миксин `ProgressScreenStatusMixin` ничего не разыменовывает у заголовка и этого не ломает.
