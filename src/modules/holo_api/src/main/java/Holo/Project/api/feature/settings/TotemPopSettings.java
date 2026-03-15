package Holo.Project.api.feature.settings;

/**
 * Контракт настроек модуля TotemPop (F025).
 *
 * <h2>Маппинг 1:1 с оригиналом (TotemPop.java):</h2>
 * <pre>
 * totemSize   — ValueSetting&lt;Float&gt;, default=0.4,  range=[0.1..1.0]
 * totemAlpha  — ValueSetting&lt;Float&gt;, default=0.9,  range=[0.1..1.0]
 * totemVolume — ValueSetting&lt;Float&gt;, default=1.0,  range=[0.0..1.0]
 * fakeTotemKey — BindSetting key=80 (P) — skip: [BLOCKED MX-KeyboardMixin]
 * </pre>
 *
 * <h2>Использование:</h2>
 * <p>Регистрируется в ServiceRegistry при загрузке {@link TotemPopSettings}.
 * Mixin {@code MixinGameRenderer} получает через
 * {@code HoloCoreAccessor → services().get(TotemPopSettings.class)} и применяет
 * {@code scale(size, size, size)} + {@code setShaderColor(1,1,1, alpha)} к
 * анимации floating item тотема.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
public interface TotemPopSettings {

    /**
     * Проверяет, включён ли модуль TotemPop.
     *
     * @return true если модуль активен
     */
    boolean isEnabled();

    /**
     * Масштаб анимации тотема.
     *
     * <p>1:1: {@code TotemPop.totemSize} — 0.4, range [0.1..1.0].</p>
     *
     * @return float масштаб (e.g. 0.4 = 40% от стандарта)
     */
    float getTotemSize();

    /**
     * Прозрачность анимации тотема.
     *
     * <p>1:1: {@code TotemPop.totemAlpha} — 0.9, range [0.1..1.0].</p>
     *
     * @return float значение alpha (1.0 = полностью непрозрачный)
     */
    float getTotemAlpha();

    /**
     * Громкость звука при тест-попе тотема (fake key).
     *
     * <p>1:1: {@code TotemPop.totemVolume} — 1.0, range [0.0..1.0].
     * Используется при имитации тотем-попа через fake-клавишу
     * (реализуется после добавления MX-KeyboardMixin).</p>
     *
     * @return float громкость звука ITEM_TOTEM_USE
     */
    float getTotemVolume();
}
