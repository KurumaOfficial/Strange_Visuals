# Кадры аудита визуала (ADR-0498…0502)

Клиент 1.21.11 на втором мониторе, без фокуса и нажатий; кадр клиентской области раз в 0,25–0,5 с (`qa\cyc.ps1`).
Сцены `QaScreens` с перебором `cycle=<функция>.<настройка>@<тики>`: вариант пишется в чат кадра. В листе — по клетке на
вариант, кадр его отрезка с самым заметным эффектом; подпись — вариант из лога (совпадает с последней строкой чата).
Таблица «функция → режим → что было → что сделано → кадр» — [аудит](../../../audit/2026-12-06-visuals-audit.md).

| Файл | Сцена | Что видно |
| --- | --- | --- |
| `geometric-style1-closeup.jpg` | Ambient, стиль 1, виды Geometric + Cube + Pyramid, размер 8–10 | Плоские «Geometric» (текстура SOUP) и каркасные кубы и пирамиды в перспективе, повёрнутые по-разному |
| `geometric-style6-closeup.jpg` | Ambient, стиль 6 (Pulse), Куб и Ромб, размер 0,8 | Каркасы в перспективе, вращение вокруг случайных осей |
| `hit-particles-style1-looks.jpg` | свинья, удары каждые 11 тиков, 18 видов стиля 1 | Все виды; при размере по умолчанию частицы мелкие |
| `hit-particles-variants.jpg` | то же, 9 стилей, размер следа 1,6 | Новый Slash (полумесяц над целью), Shock на земле у свиньи, Impact, Bubble |
| `ambient-particles-*.jpg` | без цели | 5 стилей, 19 видов стиля 1 |
| `jump-circles-variants.jpg` | вид сзади, прыжки | 5 стилей |
| `trails-variants-back.jpg`, `trails-variants-front.jpg` | бег, вид сзади и спереди | 6 стилей; стиль 2 сзади — белое пятно вспышек, как у эталона |
| `target-render-variants.jpg`, `hit-color-variants.jpg`, `hit-bubbles-variants.jpg`, `hitboxes-variants.jpg`, `misc-hits.jpg` | свинья, удары | все стили |
| `kill-effect-variants.jpg` | новая свинья и кил каждые 4 с | 10 стилей |
| `block-highlight-variants.jpg`, `block-highlight-style4-walls.jpg` | взгляд под ноги | 5 стилей; стиль 4 до и после «Сквозь стены» — в этой сцене одинаково |
| `china-hat-variants.jpg`, `orbit-spheres-*.jpg`, `totem-particles-forms.jpg`, `cosmetics-and-movement.jpg` | вид спереди/сзади, `clear` | шляпы 3 стилей, сферы (эффекты и режимы), формы тотема на фейкплеере, нимбы, плащ, Lightwear, кристалл, кубы, Ghost, Ninja Run |
