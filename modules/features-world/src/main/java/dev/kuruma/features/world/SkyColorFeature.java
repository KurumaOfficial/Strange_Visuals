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
import java.util.function.BooleanSupplier;

/**
 * Moves the sky and the fog that blends into it towards a chosen colour; and, with any preset, can
 * paint one of the sixth style's procedural skies over vanilla's sky disc (ADR-0179, ADR-0201) or one of the
 * seventh style's skies in place of vanilla's whole sky (ADR-0211), or one of the eighth style's eleven over the
 * disc (ADR-0216).
 *
 * <p>The atmosphere ({@code atmosphere}, ADR-0207) is a pass over the whole world image before the
 * hand: a procedural sky in one of ten looks with aurora and clouds, a wet ground with ripples and
 * reflections and a volumetric fog layer, each with its own amount. It works with either of the above.
 */
public final class SkyColorFeature extends Feature {

    /** The sixth style's skies, in its order: the index is the sky shader's mode; Halloween is from 2.0 (ADR-0201). */
    public enum SkyShaderMode { NEBULA, AURORA, GALAXY, SUNSET, LAVA, COSMOS, BLACK_HOLE, HALLOWEEN }

    /**
     * Whose skies the shader paints: the sixth style's over the sky disc, the seventh's instead of the
     * sky, or the eighth's over the sky disc (ADR-0216).
     */
    public enum SkyShaderVariant { STYLE6, STYLE7, STYLE8 }

    /** The seventh style's skies, in its order: the index is the sky shader's mode. */
    public enum Style7SkyMode { SKY, CINEMATIC, NIGHTFALL, THEMED }

    /** The eighth style's skies, in its order: the index is the shader's look. */
    public enum Style8Look { VEIL, FACET, INKWELL, HALO, DRIFT, CIRRUS, RIFT, LATTICE, TIDE, NEBULA, CORONA }

    /** The atmosphere's sky looks, in the pass's order: the index is its look number. */
    public enum AtmosphereLook {
        REALISTIC, SUNSET_GOLD, BLOOD_MOON, TWILIGHT_PURPLE, COSMIC_GALAXY, CYBERPUNK, TOXIC_GREEN, DARK_VOID,
        WINTER_FROST, CUSTOM
    }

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
    private final BooleanSetting halloweenSounds = settings().when(this::halloweenSky).bool("halloweensounds", false);
    private final FloatSetting halloweenVolume = settings().when(() -> halloweenSky() && halloweenSounds.get())
        .steppedFloat("halloweenvolume", 1.0f, 0.1f, 2.0f, 0.1f);
    private final WeatherSounds sounds = new WeatherSounds();
    private final EnumSetting<Style7SkyMode> style7SkyMode = settings()
        .when(() -> skyShader.get() && skyShaderVariant.value() == SkyShaderVariant.STYLE7)
        .enumValue("style7skymode", Style7SkyMode.class, Style7SkyMode.SKY);
    private final FloatSetting style7SkyFog = settings()
        .when(() -> skyShader.get() && skyShaderVariant.value() == SkyShaderVariant.STYLE7)
        .steppedFloat("style7skyfog", 1.0f, 0.0f, 1.0f, 0.01f);
    private final FloatSetting skyShaderSpeed = settings()
        .when(() -> skyShader.get() && skyShaderVariant.value() != SkyShaderVariant.STYLE8)
        .steppedFloat("skyshaderspeed", 1.0f, 0.0f, 5.0f, 0.05f);
    private final BooleanSupplier style8Sky = () -> skyShader.get() && skyShaderVariant.value() == SkyShaderVariant.STYLE8;
    // The eighth style's sky (ADR-0216), with its defaults, ranges and steps.
    private final EnumSetting<Style8Look> style8Look = settings().when(style8Sky)
        .enumValue("style8look", Style8Look.class, Style8Look.VEIL);
    private final FloatSetting style8Speed = settings().when(style8Sky)
        .steppedFloat("style8speed", 1.0f, 0.1f, 3.0f, 0.05f);
    private final FloatSetting style8Opacity = settings().when(style8Sky)
        .steppedFloat("style8opacity", 1.0f, 0.0f, 1.0f, 0.01f);
    private final FloatSetting style8Stars = settings().when(style8Sky)
        .steppedFloat("style8stars", 0.75f, 0.0f, 1.0f, 0.01f);
    private final FloatSetting style8Scale = settings().when(style8Sky)
        .steppedFloat("style8scale", 1.0f, 0.4f, 2.5f, 0.05f);
    private final ColorSetting style8Color = settings().when(style8Sky).color("style8color", 0xFFAFC6FF);
    private final BooleanSetting atmosphere = settings().bool("atmosphere", false);
    private final EnumSetting<AtmosphereLook> atmosphereLook = settings().when(atmosphere::get)
        .enumValue("atmospherelook", AtmosphereLook.class, AtmosphereLook.REALISTIC);
    private final ColorSetting atmosphereHorizon = settings()
        .when(() -> atmosphere.get() && atmosphereLook.value() == AtmosphereLook.CUSTOM)
        .color("atmospherehorizon", 0xFF9EC5F0);
    private final ColorSetting atmosphereZenith = settings()
        .when(() -> atmosphere.get() && atmosphereLook.value() == AtmosphereLook.CUSTOM)
        .color("atmospherezenith", 0xFF2850A0);
    private final FloatSetting atmosphereSky = settings().when(atmosphere::get)
        .steppedFloat("atmospheresky", 1.0f, 0.0f, 1.0f, 0.05f);
    private final FloatSetting atmosphereAurora = settings().when(atmosphere::get)
        .steppedFloat("atmosphereaurora", 0.0f, 0.0f, 1.0f, 0.05f);
    private final FloatSetting atmosphereClouds = settings().when(atmosphere::get)
        .steppedFloat("atmosphereclouds", 0.0f, 0.0f, 1.0f, 0.05f);
    private final FloatSetting atmosphereWet = settings().when(atmosphere::get)
        .steppedFloat("atmospherewet", 0.0f, 0.0f, 1.0f, 0.05f);
    private final FloatSetting atmosphereFog = settings().when(atmosphere::get)
        .steppedFloat("atmospherefog", 0.0f, 0.0f, 1.0f, 0.05f);
    private final FloatSetting atmosphereFogHeight = settings().when(() -> atmosphere.get() && atmosphereFog.get() > 0)
        .steppedFloat("atmospherefogheight", 24.0f, 8.0f, 64.0f, 1.0f);
    private final FloatSetting atmosphereFogTexture = settings().when(() -> atmosphere.get() && atmosphereFog.get() > 0)
        .steppedFloat("atmospherefogtexture", 1.0f, 0.0f, 1.0f, 0.05f);
    private final FloatSetting atmosphereFogRays = settings().when(() -> atmosphere.get() && atmosphereFog.get() > 0)
        .steppedFloat("atmospherefograys", 1.0f, 0.0f, 3.0f, 0.05f);
    private final FloatSetting atmosphereFogDistance = settings().when(() -> atmosphere.get() && atmosphereFog.get() > 0)
        .steppedFloat("atmospherefogdistance", 160.0f, 32.0f, 320.0f, 8.0f);
    private final SkyShaderClock clock = new SkyShaderClock();
    private final SkyShader sky = new SkyShader() {
        @Override
        public int mode() {
            return replacesSky() ? style7SkyMode.value().ordinal() : skyShaderMode.value().ordinal();
        }

        @Override
        public float advance() {
            // The sixth and the eighth style move at most 0.1 s a frame; the seventh's time is the wall clock's.
            return clock.advance(System.currentTimeMillis(),
                skyShaderVariant.value() == SkyShaderVariant.STYLE8 ? style8Speed.get() : skyShaderSpeed.get(),
                replacesSky() ? Float.MAX_VALUE : SkyShaderClock.MAX_STEP);
        }

        @Override
        public Style8 style8() {
            if (skyShaderVariant.value() != SkyShaderVariant.STYLE8) {
                return null;
            }
            return new Style8(style8Look.value().ordinal(), style8Opacity.get(), style8Stars.get(), style8Scale.get(),
                style8Color.get() & 0xFFFFFF);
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
        sounds.bind(services.get(dev.kuruma.api.client.Sounds.class).orElse(null));
        clock.restart();
        apply();
    }

    @Override
    public void onTick(ServiceRegistry services) {
        apply();
        sounds.tick(net.minecraft.client.Minecraft.getInstance(),
            halloweenSky() && halloweenSounds.get() ? WeatherSounds.Kind.HALLOWEEN : null, halloweenVolume.get());
    }

    /** Whether the sixth style's sky shader shows its Halloween mode (ADR-0201), which has its own sounds (ADR-0317). */
    private boolean halloweenSky() {
        return skyShader.get() && skyShaderVariant.value() == SkyShaderVariant.STYLE6
            && skyShaderMode.value() == SkyShaderMode.HALLOWEEN;
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        sounds.stop();
        if (overrides != null) {
            overrides.clear(OverrideSlots.SKY_COLOR);
            overrides.clear(OverrideSlots.SKY_SHADER);
            overrides.clear(OverrideSlots.ATMOSPHERE);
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
        applyAtmosphere();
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

    private void applyAtmosphere() {
        if (!atmosphere.get()) {
            if (overrides.get(OverrideSlots.ATMOSPHERE) != null) {
                overrides.clear(OverrideSlots.ATMOSPHERE);
            }
            return;
        }
        var value = new OverrideSlots.AtmosphereValue(atmosphereLook.value().ordinal(), atmosphereSky.get(),
            atmosphereWet.get(), atmosphereAurora.get(), atmosphereClouds.get(), atmosphereFog.get(),
            atmosphereFogHeight.get(), atmosphereFogTexture.get(), atmosphereFogRays.get(), atmosphereFogDistance.get(),
            atmosphereHorizon.get() & 0xFFFFFF, atmosphereZenith.get() & 0xFFFFFF);
        if (!value.equals(overrides.get(OverrideSlots.ATMOSPHERE))) {
            overrides.set(OverrideSlots.ATMOSPHERE, value);
        }
    }
}
