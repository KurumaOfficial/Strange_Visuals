# Модели косметики Bedrock — игровая проверка

Ветка `agent/bedrock-cosmetics`, ADR-0174 … ADR-0177. Клиент `:devrun:runClient`, Minecraft
1.21.11, программный рендер (Xvfb, 1920×1080, 2–4 FPS), локальный мир, конфиг с надетыми
`hat_pumpkin_warlock`, `wings_bat`, `pet_witch`, `back_coffin` (все — набор Halloween).

| Кадр | Что видно |
| --- | --- |
| [halloween-third-person-back.png](halloween-third-person-back.png) | Вид сзади: шляпа тыквенного колдуна на голове, гроб на спине, крылья летучей мыши по бокам, ведьма-питомец справа над плечом |
| [halloween-third-person-front.png](halloween-third-person-front.png) | Вид спереди: тыквенная маска со шляпой следует за головой, ведьма у правого плеча, крылья и гроб за спиной |
| [pause-cosmetics-panel.png](pause-cosmetics-panel.png) | Общая панель косметики ESC: категория «Шапки» — конус, нимб, затем модели; «Pumpkin Warlock» надета; кукла с моделями |
| [pause-equip-spider-hat.png](pause-equip-spider-hat.png) | Надевание «Spider» из панели: шляпа колдуна снята автоматически (одна модель на слот), кукла сразу с новой шляпой |
| [spider-hat-front.png](spider-hat-front.png) | Та же шляпа-паук в мире от третьего лица |

В логе клиента нет ошибок и предупреждений `kuruma/cosmetics`. Анимация в кадрах не
измерялась (частота 2–4 FPS); её значения проверены тестами `ModelPoseTest`,
`BedrockAnimationsTest`. Кадров Pulse для попиксельного сравнения нет: совпадение вида не
утверждается, совпадают формулы размещения, геометрии и выбора анимации (ADR-0175–0177).
