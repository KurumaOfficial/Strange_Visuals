# ADR-0180 — Шейдеры Pulse для руки и неба: решение владельца и происхождение

Принято 2026-11-28.

## Контекст

По `provenance.txt` код Pulse запрещён к переносу (в `fabric.mod.json` снимка — all rights
reserved). Для подсветки блока шейдеры Pulse поэтому были написаны заново
([ADR-0121](0121-pulse-shader-fills.md)), и точного совпадения с эталоном там нет. Для рук и неба
владелец 2026-11-28 решил иначе: шейдеры Pulse переносятся, лицензия каждого записывается в
`THIRD_PARTY_NOTICES.md`, а в `provenance.txt` — строка `allow` с причиной; вывод взятого шейдера
сравнивается с эталоном офскрин.

## Решение

Взяты 13 файлов из `_pulse_ref/PulseVisuals-1.21.11/src/main/resources/assets/pulse/shaders`
(в Strange Visuals — `modules/render/src/main/resources/assets/kuruma/shaders/core`):

| Эталон | Strange Visuals |
| --- | --- |
| `core/hand_silhouette.vsh` | `style6_hand_silhouette.vsh` |
| `core/hand_silhouette_{nebula,starfield,cobweb,plasma}.fsh` | `style6_hand_{nebula,stars,web,plasma}.fsh` |
| `core/hand_silhouette_{solid,mask}.fsh` | `style6_hand_{solid,mask}.fsh` |
| `post/hand_outline.fsh` | `style6_hand_outline.fsh` |
| `post/skybox.fsh` | `style6_sky.fsh` |
| `post/bh_bloom_{bright,downsample,upsample,composite}.fsh` | `style6_sky_{bright,down,up,composite}.fsh` |

Код шейдеров не менялся. Изменены только комментарии, где назывались классы и прежняя версия
эталона или стояло запрещённое гейтом `verifyModNames` слово: шапка `hand_outline`, строка о
следе в `hand_silhouette_solid`, строка об упаковке времени в вершинном шейдере и заголовок
режима Cosmos в шейдере неба. Java-код рисования (`HandSilhouettes`, `ProceduralSky`) написан
заново по поведению (ADR-0178, ADR-0179).

Происхождение, насколько его удалось установить, записано в `THIRD_PARTY_NOTICES.md`:

- `hand_silhouette_starfield` построен на объёмном цикле Star Nest (Pablo Roman Andrioli,
  Shadertoy `XlfGRj`, лицензия MIT; имена и смысл параметров `iterations`, `formuparam`,
  `volsteps`, `stepsize`, `tile`, `brightness`, `darkmatter`, `distfading`, `saturation`);
  функция `field`, поперечное движение и облака взяты из неназванной производной, её автор и
  лицензия не установлены.
- Режим BlackHole шейдера неба, по комментарию в файле, — перенос
  `BlackHole_AccretionDisc_Stars` из шейдерпака iterationT 3.2.0 с процедурным шумом вместо
  текстуры; лицензия iterationT не установлена.
- У остальных (узоры небулы, паутины и плазмы, режимы неба 0–5, маска, обводка, цепочка
  свечения) первоисточник в файлах не указан и не установлен; права — как у снимка Pulse.

Каждую пару, которую находит гейт `verifyProvenance`, записывает строка `allow` в
`provenance.txt` с причиной: десять взятых файлов с их источниками, а также совпадения с
неиспользуемыми файлами эталона (`fragment/hand_shader.fsh`, из которого выделена обводка, и
старый `core/skybox.fsh`), взаимные совпадения файлов цепочки свечения (одинаковые выборки
«коробка» и «тент») и совпадение структуры шейдера неба с шумом значений в двух шейдерах
Strange 2.0 (0 и 1 из 632 строк дословно — общий приём хеша и трилинейного шума). Вершинный
шейдер, `solid` и `mask` короче порогов гейта, строки им не нужны.

## Проверка

`python3 tools/verify/style6_shader_port_check.py <эталон>/assets/pulse/shaders
modules/render/src/main/resources/assets/kuruma/shaders/core <игра>/assets/minecraft/shaders/core`
компилирует каждую пару на одном драйвере (moderngl, EGL) и сравнивает все каналы всех
пикселей в float-кадре: 528 случаев, ALL IDENTICAL (2026-11-28, llvmpipe).

## Риски

Права на взятые шейдеры у владельца снимка и, частично, у неустановленных авторов; риск принят
владельцем Strange Visuals так же, как для шрифтов и ассетов эталонов (правило 10 брифа).
