/**
 * Fog Feature — управление туманом (fog).
 *
 * <p>Позволяет:</p>
 * <ul>
 *   <li>Задать дальность тумана (distance)</li>
 *   <li>Включить кастомный цвет тумана (useCustomFogColor)</li>
 *   <li>Выбрать цвет тумана (fogColor)</li>
 * </ul>
 *
 * <h2>Настройки (1:1 с оригиналом):</h2>
 * <ul>
 *   <li>{@code distance} — дальность тумана (default: 100.0, range: [20, 200])</li>
 *   <li>{@code useCustomFogColor} — кастомный цвет (default: false)</li>
 *   <li>{@code fogColor} — цвет тумана (default: -2525353, ARGB)</li>
 * </ul>
 *
 * <h2>Логика (1:1 с оригиналом):</h2>
 * <pre>
 *   onFog: e.setDistance(distance); e.setColor(useCustomFogColor ? fogColor : getClientColor()); e.cancel();
 * </pre>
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
import Holo.Project.api.feature.setting.ColorSetting;
import Holo.Project.api.feature.setting.FeatureSettings;
import Holo.Project.api.feature.setting.ValueSetting;
import Holo.Project.api.feature.setting.impl.AbstractFeatureSettings;
import Holo.Project.api.feature.setting.impl.BooleanSettingImpl;
import Holo.Project.api.feature.setting.impl.ColorSettingImpl;
import Holo.Project.api.feature.setting.impl.FloatSettingImpl;
import Holo.Project.api.feature.settings.FogSettings;
import Holo.Project.api.theme.ThemeColorService;
import Holo.Project.api.theme.ThemeType;
import Holo.Project.api.util.HoloLogger;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class FogFeature implements Feature, FogSettings {

    // ─── Fallback акцент-цвет когда ThemeColorService недоступен ─────────────────
    /** Fallback: фиолетовый акцент (#CC55FF) — аналог оригинального client color. */
    private static final int ACCENT_FALLBACK = 0xFFCC55FF;

    // ─── State ────────────────────────────────────────────────────────────────────
    private final FogFeatureSettings settings = new FogFeatureSettings();

    /** ThemeColorService для getEffectiveFogColor(), заполняется в onRegister(). */
    @Nullable
    private ThemeColorService colorService;
    private boolean colorServiceWarned;

    // ═══════════════════════════════════════════════════════════════════════════════
    // FEATURE INTERFACE
    // ═══════════════════════════════════════════════════════════════════════════════

    @Override
    @NotNull
    public String id() {
        return "fog";
    }

    @Override
    @NotNull
    public String displayName() {
        return "Fog";
    }

    @Override
    @NotNull
    public String description() {
        return "Customize fog distance and color";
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
        // Регистрируем себя как FogSettings для доступа из mixin
        ctx.services().register(FogSettings.class, this);

        // Кэшируем ThemeColorService — нужен для getEffectiveFogColor()
        colorService = ctx.services().get(ThemeColorService.class).orElse(null);
        if (colorService == null) {
            HoloLogger.warn("[FogFeature] ThemeColorService not found — fog color will use fallback " +
                    String.format("0x%08X", ACCENT_FALLBACK));
        }
    }

    @Override
    public void onEnable(@NotNull FeatureContext ctx) {
        // Ничего тяжёлого — логика в mixin
    }

    @Override
    public void onDisable(@NotNull FeatureContext ctx) {
        // Mixin проверяет isEnabled()
    }

    @Override
    public void onTick(@NotNull FeatureContext ctx) {
        // Fog не требует tick
    }

    @Override
    public void onRender(@NotNull RenderContext ctx) {
        // Fog не рисует HUD — только модифицирует рендер через mixin
    }

    @Override
    @NotNull
    public HealthStatus healthCheck() {
        return HealthStatus.ok();
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // FOG SETTINGS INTERFACE (для mixin)
    // ═══════════════════════════════════════════════════════════════════════════════

    @Override
    public boolean isEnabled() {
        return settings.enabled().isEnabled();
    }

    /**
     * {@inheritDoc}
     *
     * <p>1:1: {@code distanceSetting.getValue()}</p>
     */
    @Override
    public float getDistance() {
        return settings.distance().value();
    }

    /**
     * {@inheritDoc}
     *
     * <h3>Алгоритм (1:1 с оригинальным onFog):</h3>
     * <ol>
     *   <li>Если {@code useCustomFogColor=true} → fogColor из настроек</li>
     *   <li>Иначе → {@code ThemeColorService.getClientColor(HUD, "theme1")}</li>
     *   <li>Если ThemeColorService недоступен → {@code ACCENT_FALLBACK}</li>
     * </ol>
     */
    @Override
    public int getEffectiveFogColor() {
        if (settings.useCustomFogColor().isEnabled()) {
            return settings.fogColor().value();
        }
        if (colorService == null) {
            if (!colorServiceWarned) {
                colorServiceWarned = true;
                HoloLogger.warn("[FogFeature] ThemeColorService unavailable — using fallback fog color");
            }
            return ACCENT_FALLBACK;
        }
        // 1:1: ColorUtil.getClientColor()
        return colorService.getClientColor(ThemeType.HUD, "theme1");
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // SETTINGS CLASS
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Настройки Fog (1:1 с оригиналом).
     */
    public static final class FogFeatureSettings extends AbstractFeatureSettings {

        // ─────────────────────────────────────────────────────────────────────────
        // DEFAULTS (из оригинала)
        // ─────────────────────────────────────────────────────────────────────────

        /** 1:1: distanceSetting = new ValueSetting(100F) */
        private static final float DEFAULT_DISTANCE        = 100.0f;
        /** 1:1: useCustomFogColor = new BooleanSetting(false) */
        private static final boolean DEFAULT_USE_CUSTOM    = false;
        /**
         * 1:1: fogColor = new ColorSetting(-2525353)
         * -2525353 = 0xFFD97757 (тёплый туман, ARGB)
         */
        private static final int DEFAULT_FOG_COLOR         = -2525353;

        // ─────────────────────────────────────────────────────────────────────────
        // SETTINGS
        // ─────────────────────────────────────────────────────────────────────────

        private final ValueSetting<Float> distance;
        private final BooleanSetting      useCustomFogColor;
        private final ColorSetting        fogColor;

        public FogFeatureSettings() {
            super(false); // По умолчанию фича ВЫКЛЮЧЕНА

            // Distance — дальность тумана
            this.distance = register(new FloatSettingImpl(
                "distance",
                "Distance",
                "Fog draw distance",
                DEFAULT_DISTANCE,
                20.0f,   // min
                200.0f,  // max
                1.0f,    // step
                "",      // suffix
                0        // decimals
            ));

            // Use Custom Fog Color — переключатель кастомного цвета
            this.useCustomFogColor = register(new BooleanSettingImpl(
                "use_custom_fog_color",
                "Custom Color",
                "Use a custom fog color instead of client accent",
                DEFAULT_USE_CUSTOM
            ));

            // Fog Color — цвет тумана (видим только при useCustomFogColor=true)
            this.fogColor = register(new ColorSettingImpl(
                "fog_color",
                "Fog Color",
                "Custom fog color (ARGB)",
                DEFAULT_FOG_COLOR,
                true
            ));
        }

        /** Дальность тумана. */
        @NotNull
        public ValueSetting<Float> distance() {
            return distance;
        }

        /** Включить кастомный цвет тумана. */
        @NotNull
        public BooleanSetting useCustomFogColor() {
            return useCustomFogColor;
        }

        /** Цвет тумана (ARGB). */
        @NotNull
        public ColorSetting fogColor() {
            return fogColor;
        }
    }
}
