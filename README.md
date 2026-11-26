# Референсы Kuruma Visuals

Снимки исходников и материалов для сверки на другом устройстве.
В этой ветке отдельная история Git. Код Kuruma находится в `main`.

| Каталог | Содержимое |
| --- | --- |
| [SOUP](_soup_ref/) | SOUP Visuals 3.0.0-beta |
| [DENTO](_dento_ref/ddnt/) | System DLC by DENTO, клиент Minecraft 1.21.4 |
| [Strange Legacy GUI](_strange_ref/legacy-gui/) | Референс GUI |
| [Strange Legacy HUD](_strange_ref/legacy-hud/) | Референс HUD |
| [Strange 2.0](_strange_ref/2.0/StrangeVisuals-1.21.11/) | Снимок `StrangeVisuals-1.21.11 (2).zip`, исходники и ресурсы для Minecraft 1.21.11 |
| [Linken](_linken_ref/linkenvisuals-2.0/) | Клиентский снимок из `визу34алы.rar`, включая исходники и ассеты |
| [Pulse Halloween](_pulse_ref/PulseVisuals_Halloween/) | Модели и превью из тематического набора косметики |
| [Pulse 1.21.11](_pulse_ref/PulseVisuals-1.21.11/) | Исходники и ассеты Pulse Visuals для Minecraft 1.21.11 (`PulseVisuals-1_21_11-SRC.zip`, без нативных библиотек, вложенных JAR и папки запуска) |
| [Rain Visuals](_rain_ref/RainVisuals/) | Исходники и ресурсы Rain Visuals, Minecraft 1.21.11, лицензия CC0-1.0 в `resurse/fabric.mod.json` (`RainVisuals-java-project.zip`, без библиотек `libs`) |
| [Mio](_mio_ref/mio-sources/) | Восстановленные декомпиляцией исходники Mio для Minecraft 1.21.11 (`mio-sources.rar`, только `src/main` и описания). Чит-клиент: читаются только визуальные функции |
| [Образцы](samples/) | Выбранные JAR и изображения для сверки |

В снимки вошли файлы референсов, которые нужны для изучения клиента.
Вложенная история Git, кэши, папки запуска, журналы, серверный проект
Linken и служебные файлы инструментов остались в исходных каталогах
и архивах. Контрольные суммы входных архивов и число файлов
зафиксированы в [REFERENCE_SOURCES.json](REFERENCE_SOURCES.json).
Исторические версии Kuruma доступны в `origin/legacy` и `origin/limbo`.

## Получение на другом устройстве

```text
git clone --single-branch --branch codex/references-next https://github.com/KurumaOfficial/Kuruma-Visuals.git Kuruma_References
```

Если Kuruma уже клонирован, альтернативный способ открыть ветку
в отдельном каталоге:

```text
git fetch origin refs/heads/codex/references-next:refs/remotes/origin/codex/references-next
git worktree add --detach ../Kuruma_References origin/codex/references-next
```

Для путей из рабочего промпта можно взять папки `_soup_ref`,
`_dento_ref`, `_strange_ref`, `_linken_ref`, `_pulse_ref`, `_rain_ref` и `_mio_ref`
из `Kuruma_References` и разместить рядом с репозиторием Kuruma.
В каталоге Pulse доступны исходники 1.21.11 и набор Halloween.

Используй референсы в соответствии с правилами и решениями владельца
в `main`. Исходники DENTO предназначены для чтения. Материалы ветки
сохраняют исходные условия использования.
