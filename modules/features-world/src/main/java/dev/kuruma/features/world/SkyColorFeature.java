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
 * Strange Visuals' Sky Color: moves the sky's colour - and the fog that blends into it at the
 * horizon - towards a preset or a chosen colour, optionally darkened by rain and thunder.
 */
public final class SkyColorFeature extends Feature {

    /** The reference's presets; {@code CUSTOM} takes the colour setting. */
    public enum Preset {
        CUSTOM(0), RED(0xDC5050), BLUE(0x5078DC), GREEN(0x50C850), PURPLE(0xA050C8), ORANGE(0xDC8C32), PINK(0xDC64A0);

        private final int rgb;

        Preset(int rgb) {
            this.rgb = rgb;
        }
    }

    private final EnumSetting<Preset> preset = settings().enumValue("preset", Preset.class, Preset.CUSTOM);
    private final ColorSetting color = settings().when(() -> preset.value() == Preset.CUSTOM).color("skycolor", 0xFF87CEEB);
    private final FloatSetting blend = settings().floating("blend", 1.0f, 0.0f, 1.0f);
    private final BooleanSetting weather = settings().bool("weather", false);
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
        int rgb = preset.value() == Preset.CUSTOM ? color.get() & 0xFFFFFF : preset.value().rgb;
        OverrideSlots.SkyColorValue value = new OverrideSlots.SkyColorValue(rgb, blend.get(), weather.get());
        if (!value.equals(overrides.get(OverrideSlots.SKY_COLOR))) {
            overrides.set(OverrideSlots.SKY_COLOR, value);
        }
    }
}
