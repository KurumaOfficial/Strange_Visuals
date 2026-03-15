/**
 * AspectRatio Feature — кастомное соотношение сторон игрового рендеринга.
 *
 * <h2>Маппинг 1:1 с оригиналом (AspectRatio.java):</h2>
 * <ul>
 *   <li>Категория: ModuleCategory.OTHER → FeatureCategory.OTHER</li>
 *   <li>Включён по умолчанию: false (1:1 оригинал)</li>
 *   <li>{@code usePreset} — использовать пресет (default=false)</li>
 *   <li>{@code preset}    — пресет [16:9/5:4/4:3/21:9] (default=16:9, vis: usePreset)</li>
 *   <li>{@code factor}    — кастомный фактор (default=1.0, range=[0.5..1.5], vis: !usePreset)</li>
 * </ul>
 *
 * <h2>Логика getRatio() (1:1 с оригиналом):</h2>
 * <pre>
 * usePreset=true:
 *   "16:9" → 1.7777778F
 *   "5:4"  → 1.25F
 *   "4:3"  → 1.3333334F
 *   "21:9" → 2.3333333F
 * usePreset=false → factor.value()
 * </pre>
 *
 * <h2>Интеграция:</h2>
 * <p>Регистрирует себя как {@link AspectRatioSettings} в ServiceRegistry.
 * {@code MixinGameRenderer} перехватывает {@code getBasicProjectionMatrix()}
 * и подменяет матрицу проекции с кастомным aspect ratio.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.features.part1;

import Holo.Project.api.feature.Feature;
import Holo.Project.api.feature.FeatureCategory;
import Holo.Project.api.feature.context.FeatureContext;
import Holo.Project.api.feature.context.RenderContext;
import Holo.Project.api.feature.health.HealthStatus;
import Holo.Project.api.feature.setting.BooleanSetting;
import Holo.Project.api.feature.setting.FeatureSettings;
import Holo.Project.api.feature.setting.SelectSetting;
import Holo.Project.api.feature.setting.ValueSetting;
import Holo.Project.api.feature.setting.impl.AbstractFeatureSettings;
import Holo.Project.api.feature.setting.impl.BooleanSettingImpl;
import Holo.Project.api.feature.setting.impl.FloatSettingImpl;
import Holo.Project.api.feature.setting.impl.SelectSettingImpl;
import Holo.Project.api.feature.settings.AspectRatioSettings;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public final class AspectRatioFeature implements Feature, AspectRatioSettings {

    private final AspectRatioFeatureSettings settings = new AspectRatioFeatureSettings();

    // ═══════════════════════════════════════════════════════════════════════════════
    // FEATURE INTERFACE
    // ═══════════════════════════════════════════════════════════════════════════════

    @Override
    @NotNull
    public String id() {
        return "aspect_ratio";
    }

    @Override
    @NotNull
    public String displayName() {
        return "Aspect Ratio";
    }

    @Override
    @NotNull
    public String description() {
        return "Custom aspect ratio for game rendering";
    }

    @Override
    @NotNull
    public FeatureCategory category() {
        return FeatureCategory.OTHER;
    }

    @Override
    @NotNull
    public FeatureSettings settings() {
        return settings;
    }

    @Override
    public void onRegister(@NotNull FeatureContext ctx) {
        // Регистрируем себя как AspectRatioSettings для MixinGameRenderer
        ctx.services().register(AspectRatioSettings.class, this);
    }

    @Override
    public void onEnable(@NotNull FeatureContext ctx) {
        // Логика в MixinGameRenderer — проверяет isEnabled() при каждом кадре
    }

    @Override
    public void onDisable(@NotNull FeatureContext ctx) {
        // Нет ресурсов для освобождения
    }

    @Override
    public void onTick(@NotNull FeatureContext ctx) {
        // Нет tick-логики
    }

    @Override
    public void onRender(@NotNull RenderContext ctx) {
        // AspectRatio не рисует ничего — изменяет матрицу проекции через mixin
    }

    @Override
    @NotNull
    public HealthStatus healthCheck() {
        return HealthStatus.ok();
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // ASPECT RATIO SETTINGS INTERFACE (для MixinGameRenderer)
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * {@inheritDoc}
     *
     * <p>1:1: проверяет что модуль включён.</p>
     */
    @Override
    public boolean isEnabled() {
        return settings.enabled().isEnabled();
    }

    /**
     * {@inheritDoc}
     *
     * <h3>Алгоритм (1:1 с оригинальным AspectRatio.getRatio()):</h3>
     * <ol>
     *   <li>Если usePreset=true → возвращает float для выбранного пресета</li>
     *   <li>Иначе → возвращает settings.factor().value()</li>
     * </ol>
     */
    @Override
    public float getRatio() {
        if (settings.usePreset().isEnabled()) {
            // 1:1: switch с точными float константами из оригинала
            return switch (settings.preset().value()) {
                case "16:9" -> 1.7777778F;
                case "5:4"  -> 1.25F;
                case "4:3"  -> 1.3333334F;
                case "21:9" -> 2.3333333F;
                default     -> 1.7777778F; // fallback: 16:9
            };
        }
        return settings.factor().value();
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // SETTINGS CLASS
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Настройки модуля AspectRatio (1:1 с оригиналом).
     */
    public static final class AspectRatioFeatureSettings extends AbstractFeatureSettings {

        // ─── Defaults (из оригинала) ──────────────────────────────────────────────
        private static final boolean DEFAULT_USE_PRESET = false;
        private static final String  DEFAULT_PRESET     = "16:9";
        private static final float   DEFAULT_FACTOR     = 1.0F;
        private static final float   MIN_FACTOR         = 0.5F;
        private static final float   MAX_FACTOR         = 1.5F;

        // ─── Settings ─────────────────────────────────────────────────────────────
        private final BooleanSetting         usePreset;
        private final SelectSetting<String>  preset;
        private final ValueSetting<Float>    factor;

        public AspectRatioFeatureSettings() {
            super(false); // 1:1: оригинал Module по умолчанию выключен

            // usePreset — использовать пресет вместо кастомного фактора
            this.usePreset = register(new BooleanSettingImpl(
                "use_preset",
                "Use Preset",
                "Use a preset aspect ratio instead of custom factor",
                DEFAULT_USE_PRESET
            ));

            // preset — выбор пресета (1:1 варианты)
            // 1:1: visible(this.usePreset::isValue)
            this.preset = register(new SelectSettingImpl<>(
                "preset",
                "Preset",
                "Preset aspect ratio (16:9 / 5:4 / 4:3 / 21:9)",
                DEFAULT_PRESET,
                List.of("16:9", "5:4", "4:3", "21:9")
            ));

            // factor — кастомный фактор соотношения сторон
            // 1:1: visible(() -> !this.usePreset.isValue())
            this.factor = register(new FloatSettingImpl(
                "factor",
                "Factor",
                DEFAULT_FACTOR,
                MIN_FACTOR,
                MAX_FACTOR
            ));
        }

        /**
         * Настройка использования пресета.
         */
        @NotNull
        public BooleanSetting usePreset() {
            return usePreset;
        }

        /**
         * Настройка выбора пресета.
         */
        @NotNull
        public SelectSetting<String> preset() {
            return preset;
        }

        /**
         * Настройка кастомного фактора.
         */
        @NotNull
        public ValueSetting<Float> factor() {
            return factor;
        }
    }
}
