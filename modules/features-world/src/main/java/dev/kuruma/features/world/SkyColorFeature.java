package dev.kuruma.features.world;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;

/**
 * Moves the sky and the fog that blends into it towards a chosen colour.
 */
public final class SkyColorFeature extends Feature {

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
    private Overrides overrides;

    public SkyColorFeature() {
        super("skycolor", FeatureCategory.WORLD);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        overrides = services.require(Overrides.class);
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
        }
        overrides = null;
    }

    private void apply() {
        if (overrides == null) {
            return;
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
