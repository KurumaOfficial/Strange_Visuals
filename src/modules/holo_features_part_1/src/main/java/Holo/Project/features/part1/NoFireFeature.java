/**
 * NoFire Feature — управление отображением огня на экране.
 *
 * <p>Позволяет:</p>
 * <ul>
 *   <li>Полностью скрыть огонь</li>
 *   <li>Сместить огонь вниз (лучший обзор)</li>
 *   <li>Изменить прозрачность огня</li>
 * </ul>
 *
 * <h2>Настройки (1:1 с оригиналом):</h2>
 * <ul>
 *   <li>{@code hideFire} — полностью скрыть огонь (default: false)</li>
 *   <li>{@code yOffset} — смещение по Y (default: -0.2, range: [-0.5, 0.0])</li>
 *   <li>{@code fireAlpha} — прозрачность (default: 0.5, range: [0.0, 1.0])</li>
 * </ul>
 *
 * <h2>При дефолтах:</h2>
 * <p>Огонь отображается полупрозрачным (50%) и смещённым вниз на 0.2 единицы.</p>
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
import Holo.Project.api.feature.setting.ValueSetting;
import Holo.Project.api.feature.setting.impl.AbstractFeatureSettings;
import Holo.Project.api.feature.setting.impl.BooleanSettingImpl;
import Holo.Project.api.feature.setting.impl.FloatSettingImpl;
import Holo.Project.api.feature.settings.NoFireSettings;
import org.jetbrains.annotations.NotNull;

public final class NoFireFeature implements Feature, NoFireSettings {

    private final NoFireFeatureSettings settings = new NoFireFeatureSettings();

    // ═══════════════════════════════════════════════════════════════════════════════
    // FEATURE INTERFACE
    // ═══════════════════════════════════════════════════════════════════════════════

    @Override
    @NotNull
    public String id() {
        return "nofire";
    }

    @Override
    @NotNull
    public String displayName() {
        return "No Fire";
    }

    @Override
    @NotNull
    public String description() {
        return "Reduce or hide fire overlay";
    }

    @Override
    @NotNull
    public FeatureCategory category() {
        return FeatureCategory.VISUAL;
    }

    @Override
    @NotNull
    public FeatureSettings settings() {
        return settings;
    }

    @Override
    public void onRegister(@NotNull FeatureContext ctx) {
        // Регистрируем себя как NoFireSettings для доступа из mixin
        ctx.services().register(NoFireSettings.class, this);
    }

    @Override
    public void onEnable(@NotNull FeatureContext ctx) {
        // Ничего тяжёлого — логика в mixin
    }

    @Override
    public void onDisable(@NotNull FeatureContext ctx) {
        // Ничего особенного — mixin проверяет isEnabled()
    }

    @Override
    public void onTick(@NotNull FeatureContext ctx) {
        // NoFire не требует tick — всё делается в mixin при рендере
    }

    @Override
    public void onRender(@NotNull RenderContext ctx) {
        // NoFire не рисует ничего сама — только модифицирует рендер огня через mixin
    }

    @Override
    @NotNull
    public HealthStatus healthCheck() {
        return HealthStatus.ok();
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // NO FIRE SETTINGS INTERFACE (для mixin)
    // ═══════════════════════════════════════════════════════════════════════════════

    @Override
    public boolean isEnabled() {
        return settings.enabled().isEnabled();
    }

    @Override
    public boolean shouldHideFire() {
        return settings.hideFire().isEnabled();
    }

    @Override
    public float getYOffset() {
        return settings.yOffset().value();
    }

    @Override
    public float getFireAlpha() {
        return settings.fireAlpha().value();
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // SETTINGS CLASS
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Настройки NoFire (1:1 с оригиналом).
     */
    public static final class NoFireFeatureSettings extends AbstractFeatureSettings {

        // ─────────────────────────────────────────────────────────────────────────
        // DEFAULTS (из оригинала)
        // ─────────────────────────────────────────────────────────────────────────

        private static final boolean DEFAULT_HIDE_FIRE = false;
        private static final float DEFAULT_Y_OFFSET = -0.2f;
        private static final float DEFAULT_FIRE_ALPHA = 0.5f;

        // ─────────────────────────────────────────────────────────────────────────
        // SETTINGS
        // ─────────────────────────────────────────────────────────────────────────

        private final BooleanSetting hideFire;
        private final ValueSetting<Float> yOffset;
        private final ValueSetting<Float> fireAlpha;

        public NoFireFeatureSettings() {
            super(false); // По умолчанию фича ВЫКЛЮЧЕНА

            // Hide Fire — полностью скрыть огонь
            this.hideFire = register(new BooleanSettingImpl(
                "hide_fire",
                "Hide Fire",
                "Completely hide fire overlay",
                DEFAULT_HIDE_FIRE
            ));

            // Y Offset — смещение вниз
            this.yOffset = register(new FloatSettingImpl(
                "y_offset",
                "Y Offset",
                "Vertical offset of fire overlay",
                DEFAULT_Y_OFFSET,
                -0.5f,  // min
                0.0f,   // max
                0.05f,  // step
                "",     // suffix
                2       // decimals
            ));

            // Fire Alpha — прозрачность
            this.fireAlpha = register(new FloatSettingImpl(
                "fire_alpha",
                "Fire Alpha",
                "Transparency of fire overlay",
                DEFAULT_FIRE_ALPHA,
                0.0f,   // min
                1.0f,   // max
                0.05f,  // step
                "",     // suffix
                2       // decimals
            ));
        }

        /**
         * Настройка полного скрытия огня.
         */
        @NotNull
        public BooleanSetting hideFire() {
            return hideFire;
        }

        /**
         * Настройка смещения огня по Y.
         */
        @NotNull
        public ValueSetting<Float> yOffset() {
            return yOffset;
        }

        /**
         * Настройка прозрачности огня.
         */
        @NotNull
        public ValueSetting<Float> fireAlpha() {
            return fireAlpha;
        }
    }
}
