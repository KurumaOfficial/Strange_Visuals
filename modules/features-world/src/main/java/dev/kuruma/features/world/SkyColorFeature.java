package dev.kuruma.features.world;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.client.SkyShader;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;

/**
 * Moves the sky and the fog that blends into it towards a chosen colour; and, with any preset, can
 * paint one of the sixth style's procedural skies over vanilla's sky disc (ADR-0179) or one of the
 * seventh style's skies in place of vanilla's whole sky (ADR-0211).
 */
public final class SkyColorFeature extends Feature {

    /** The sixth style's skies, in its order: the index is the sky shader's mode. */
    public enum SkyShaderMode { NEBULA, AURORA, GALAXY, SUNSET, LAVA, COSMOS, BLACK_HOLE }

    /** Whose skies the shader paints: the sixth style's over the sky disc, or the seventh's instead of the sky. */
    public enum SkyShaderVariant { STYLE6, STYLE7 }

    /** The seventh style's skies, in its order: the index is the sky shader's mode. */
    public enum Style7SkyMode { SKY, CINEMATIC, NIGHTFALL, THEMED }

    /** Style 2's presets and style 5's alpha-driven mode. */
    public enum Preset {
        CUSTOM(0), RED(0xDC5050), BLUE(0x5078DC), GREEN(0x50C850), PURPLE(0xA050C8), ORANGE(0xDC8C32), PINK(0xDC64A0),
        STYLE5(0);

        private final int rgb;

        Preset(int rgb) {
            this.rgb = rgb;
        }
    }

    private final EnumSetting<Preset> preset = settings().enumValue("preset", Preset.class, Preset.CUSTOM);
    private final ColorSetting color = settings().when(() -> preset.value() == Preset.CUSTOM).color("skycolor", 0xFF87CEEB);
    private final FloatSetting blend = settings().when(() -> preset.value() != Preset.STYLE5)
        .floating("blend", 1.0f, 0.0f, 1.0f);
    private final BooleanSetting weather = settings().when(() -> preset.value() != Preset.STYLE5).bool("weather", false);
    private final ColorSetting style5Color = settings().when(() -> preset.value() == Preset.STYLE5)
        .color("style5color", 0xB4783CC8);
    private final BooleanSetting skyShader = settings().bool("skyshader", false);
    private final EnumSetting<SkyShaderVariant> skyShaderVariant = settings().when(skyShader::get)
        .enumValue("skyshadervariant", SkyShaderVariant.class, SkyShaderVariant.STYLE6);
    private final EnumSetting<SkyShaderMode> skyShaderMode = settings()
        .when(() -> skyShader.get() && skyShaderVariant.value() == SkyShaderVariant.STYLE6)
        .enumValue("skyshadermode", SkyShaderMode.class, SkyShaderMode.NEBULA);
    private final EnumSetting<Style7SkyMode> style7SkyMode = settings()
        .when(() -> skyShader.get() && skyShaderVariant.value() == SkyShaderVariant.STYLE7)
        .enumValue("style7skymode", Style7SkyMode.class, Style7SkyMode.SKY);
    private final FloatSetting style7SkyFog = settings()
        .when(() -> skyShader.get() && skyShaderVariant.value() == SkyShaderVariant.STYLE7)
        .steppedFloat("style7skyfog", 1.0f, 0.0f, 1.0f, 0.01f);
    private final FloatSetting skyShaderSpeed = settings().when(skyShader::get)
        .steppedFloat("skyshaderspeed", 1.0f, 0.0f, 5.0f, 0.05f);
    private final SkyShaderClock clock = new SkyShaderClock();
    private final SkyShader sky = new SkyShader() {
        @Override
        public int mode() {
            return replacesSky() ? style7SkyMode.value().ordinal() : skyShaderMode.value().ordinal();
        }

        @Override
        public float advance() {
            // The sixth style moves at most 0.1 s a frame; the seventh's time is the wall clock's.
            return clock.advance(System.currentTimeMillis(), skyShaderSpeed.get(),
                replacesSky() ? Float.MAX_VALUE : SkyShaderClock.MAX_STEP);
        }

        @Override
        public boolean replacesSky() {
            return skyShaderVariant.value() == SkyShaderVariant.STYLE7;
        }

        @Override
        public float fogStrength() {
            return style7SkyFog.get();
        }
    };
    private Overrides overrides;

    public SkyColorFeature() {
        super("skycolor", FeatureCategory.WORLD);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        overrides = services.require(Overrides.class);
        clock.restart();
        apply();
    }

    @Override
    public void onTick(ServiceRegistry services) {
        apply();
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (overrides != null) {
            overrides.clear(OverrideSlots.SKY_COLOR);
            overrides.clear(OverrideSlots.SKY_SHADER);
        }
        overrides = null;
    }

    private void apply() {
        if (overrides == null) {
            return;
        }
        if (skyShader.get()) {
            if (overrides.get(OverrideSlots.SKY_SHADER) != sky) {
                overrides.set(OverrideSlots.SKY_SHADER, sky);
            }
        } else if (overrides.get(OverrideSlots.SKY_SHADER) != null) {
            overrides.clear(OverrideSlots.SKY_SHADER);
        }
        Preset mode = preset.value();
        int rgb;
        float amount;
        boolean useWeather;
        if (mode == Preset.STYLE5) {
            int argb = style5Color.get();
            rgb = argb & 0xFFFFFF;
            amount = (argb >>> 24) / 255f;
            useWeather = false;
        } else {
            rgb = mode == Preset.CUSTOM ? color.get() & 0xFFFFFF : mode.rgb;
            amount = blend.get();
            useWeather = weather.get();
        }
        OverrideSlots.SkyColorValue current = overrides.get(OverrideSlots.SKY_COLOR);
        if (current == null || current.rgb() != rgb || current.blend() != amount || current.weather() != useWeather) {
            overrides.set(OverrideSlots.SKY_COLOR, new OverrideSlots.SkyColorValue(rgb, amount, useWeather));
        }
    }
}
