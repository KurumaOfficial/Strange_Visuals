# ADR-0128 — No Fluid: туман жидкостей; сверка остатков Pulse (срез pulse-features-2)

**Статус:** принято · 2026-11-24.

## No Fluid

Pulse `NoFluidModule` (без настроек, поведение — в миксинах): не рисует наложение воды на экран
(`renderUnderwaterOverlay`) **и** под водой и в лавой туман берётся атмосферный
(`FogRenderer.getCameraSubmersionType` → `ATMOSPHERIC`). Наложение в Kuruma уже есть
(`nofire.wateroverlay`, ADR-0100). Добавлено: `nofire.fluidfog` («Без тумана жидкостей», выкл.) —
`OverlayEffect.FLUID_FOG`, хук `FogRenderer.getFogType` отдаёт `ATMOSPHERIC` для воды и лавы.
Отступление: у Pulse одна кнопка на оба, здесь две настройки (наложение уже было отдельной
настройкой с дефолтом «выкл.»; совмещать — менять её смысл для других вариантов).

## Что из списка ADR-0100 в этом срезе не сверено построчно

Predictions (1000 строк), Optimization (727), Shulker Preview, Streamer Mode, Cooldowns, Full
Bright, Item Physic, Self Nametag, Arrow Nametag: у пяти последних модулей Pulse нет настроек,
их поведение — в миксинах (`grep ModuleRegistry.<поле>` в `pulse/mixin`). Сверка не сделана —
время среза ушло на Target ESP, шейдеры, Kill Effect, туман, волну, Body Glow, частицы и звуки.
Также не перенесены: Custom Hand (анимации взмаха, смещения рук, шейдер и обводка руки, след
руки — `HeldItemRendererMixin`, `HandShaderRenderer`, `HandOutlineRenderer`), Animations
(`smoothinterface`/`handtweaks`), ленты Trails («Ленты»: сплайн по истории, рамка по касательной,
12 искр), плавная смена погоды Atmosphere, разделы Custom Sounds кроме удара, каркасные «Куб» и
«Ромб» World Particles, небо и шейдер неба World Customizer.
