package Holo.Project.api.feature.settings;

/**
 * Контракт настроек модуля AspectRatio.
 *
 * <h2>Маппинг 1:1 с оригиналом (AspectRatio.java):</h2>
 * <pre>
 * usePreset — BooleanSetting, default=false
 * preset    — SelectSetting, options=[16:9, 5:4, 4:3, 21:9], default=16:9 (vis: usePreset)
 * factor    — ValueSetting&lt;Float&gt;, default=1.0, range=[0.5..1.5]          (vis: !usePreset)
 * </pre>
 *
 * <h2>Логика getRatio():</h2>
 * <pre>
 * usePreset=true:
 *   "16:9" → 1.7777778F
 *   "5:4"  → 1.25F
 *   "4:3"  → 1.3333334F
 *   "21:9" → 2.3333333F
 * usePreset=false:
 *   → factor.value()
 * </pre>
 *
 * <h2>Использование:</h2>
 * <p>Регистрируется в ServiceRegistry при загрузке {@code AspectRatioFeature}.
 * Mixin {@code MixinGameRenderer} получает через
 * {@code HoloCoreAccessor → services().get(AspectRatioSettings.class)}.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
public interface AspectRatioSettings {

    /**
     * Проверяет, включён ли модуль AspectRatio.
     *
     * @return true если модуль активен
     */
    boolean isEnabled();

    /**
     * Возвращает вычисленное соотношение сторон.
     *
     * <p>1:1: {@code AspectRatio.getRatio()} — пресет или кастомный factor.</p>
     *
     * @return float соотношение сторон (например: 1.7777778 для 16:9)
     */
    float getRatio();
}
