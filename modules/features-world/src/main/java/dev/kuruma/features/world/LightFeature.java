package dev.kuruma.features.world;

import dev.kuruma.api.client.LightOverride;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.FloatSetting;
import java.util.function.Consumer;

/**
 * Light: colour of the sky light and its strength.
 *
 * <p>`lightcolor` tints the light, `brightness` multiplies it; both land in the same environment
 * attribute layer, which is assembled once per level. With both settings at their defaults nothing
 * is added at all.
 */
public final class LightFeature extends Feature {

    /** Vanilla strength. */
    public static final float DEFAULT_BRIGHTNESS = 1.0f;
    /** Multiplier applied at brightness 1.0: the value the "Bright" feature is known for. */
    private static final float MAX_BOOST = 5.0f;

    private final BooleanSetting customColor = settings().bool("customlightcolor", false);
    private final ColorSetting color = settings().when(customColor::get).color("lightcolor", 0xFFFFFFFF);
    private final FloatSetting brightness = settings().floating("brightness", 0.0f, 0.0f, 1.0f);
    private final Consumer<Object> applyListener = value -> apply();
    private LightOverride light;

    public LightFeature() {
        super("light", FeatureCategory.WORLD);
    }

    @Override
    public boolean enabledByDefault() {
        return false;
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        light = services.require(LightOverride.class);
        customColor.addListener(applyListener);
        color.addListener(applyListener);
        brightness.addListener(applyListener);
        apply();
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        customColor.removeListener(applyListener);
        color.removeListener(applyListener);
        brightness.removeListener(applyListener);
        if (light != null) {
            light.set(false, 0xFFFFFFFF, DEFAULT_BRIGHTNESS);
        }
        light = null;
    }

    private void apply() {
        if (light != null) {
            float boost = 1.0f + brightness.get() * (MAX_BOOST - 1.0f);
            light.set(customColor.get(), color.get(), boost);
        }
    }

    /** Whether the user asked for a custom light colour. */
    public BooleanSetting customColor() {
        return customColor;
    }

    /** The colour the sky light is tinted with. */
    public ColorSetting color() {
        return color;
    }

    /** 0 = vanilla strength, 1 = the maximum Kuruma boost. */
    public FloatSetting brightness() {
        return brightness;
    }
}
