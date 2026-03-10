# Исправление зависания при загрузке ресурсов (Holo Visuals RECODE)

## Кратко
Клиент зависал на этапе **Reloading ResourceManager**, после чего завершался. Причина — неверные `namespace` в шейдерных ресурсах (shader JSON и `#moj_import`), из‑за чего `ShaderLoader` не находил ресурсы, возвращал `null`, и далее возникал NPE/исключения в цепочке загрузки моделей.

## Симптомы
- Зависание/выход на этапе загрузки ресурсов.
- В логе ошибки вида:
  - `Caught error loading resourcepacks, removing all selected resourcepacks`
  - `NullPointerException` в `net.minecraft.client.gl.ShaderLoader` (`class_10151`)
  - Массовые `Unable to bake model` и `Missing model for variant`.

## Корневая причина
Шейдерные JSON и файлы `*.vsh/*.fsh` ссылались на namespace **`minced:`**, хотя сами ресурсы находятся в namespace мода **`holo_core`**:

- Примеры проблемных ссылок:
  - `"vertex": "minced:core/blur"`
  - `#moj_import <minced:common.glsl>`

Из‑за этого `ResourceManager` не находил нужные файлы, `ShaderLoader` получал `null` и падал на попытке вызова методов у отсутствующего ресурса.

## Исправление
1. **Исправить namespace в shader JSON**:
   - `minced:core/...` → `holo_core:core/...`
2. **Исправить namespace в `#moj_import`**:
   - `#moj_import <minced:common.glsl>` → `#moj_import <holo_core:common.glsl>`
3. **Сделать clean build** и обновить JAR в MultiMC.

## Затронутые файлы
### Shader JSON
- `src/modules/holo_core/src/main/resources/assets/holo_core/shaders/core/blur.json`
- `src/modules/holo_core/src/main/resources/assets/holo_core/shaders/core/circle.json`
- `src/modules/holo_core/src/main/resources/assets/holo_core/shaders/core/msdf_font.json`
- `src/modules/holo_core/src/main/resources/assets/holo_core/shaders/core/outline.json`
- `src/modules/holo_core/src/main/resources/assets/holo_core/shaders/core/rectangle.json`
- `src/modules/holo_core/src/main/resources/assets/holo_core/shaders/core/texture.json`

### Shader source (`#moj_import`)
- `src/modules/holo_core/src/main/resources/assets/holo_core/shaders/core/blur.fsh`
- `src/modules/holo_core/src/main/resources/assets/holo_core/shaders/core/blur.vsh`
- `src/modules/holo_core/src/main/resources/assets/holo_core/shaders/core/circle.vsh`
- `src/modules/holo_core/src/main/resources/assets/holo_core/shaders/core/outline.fsh`
- `src/modules/holo_core/src/main/resources/assets/holo_core/shaders/core/outline.vsh`
- `src/modules/holo_core/src/main/resources/assets/holo_core/shaders/core/rectangle.fsh`
- `src/modules/holo_core/src/main/resources/assets/holo_core/shaders/core/rectangle.vsh`
- `src/modules/holo_core/src/main/resources/assets/holo_core/shaders/core/texture.fsh`
- `src/modules/holo_core/src/main/resources/assets/holo_core/shaders/core/texture.vsh`

## Проверка результата
После исправления:
- В логах **нет** `Caught error loading resourcepacks`.
- Нет `NPE` в `ShaderLoader`.
- Клиент проходит этап `Reloading ResourceManager` и доходит до главного меню.

## Рекомендации
- Проверять, чтобы **namespace в ресурсах совпадал с id мода** (в `fabric.mod.json`).
- Избегать «унаследованных» namespace (например, `minced`) после миграций/рефакторинга.
- При изменении ресурсов всегда выполнять **`clean build`**, чтобы исключить устаревшие файлы в JAR.
