package dev.kuruma.features.world;

import dev.kuruma.api.client.LightOverride;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import java.util.function.Consumer;

/**
 * Light: the colour of the sky light.
 *
 * <p>The colour lands in one environment-attribute layer, which is assembled once per level. With
 * the colour off nothing is added at all. Brightness is a different surface (the lightmap gamma)
 * and lives in {@link BrightFeature}.
 */
public final class LightFeature extends Feature {

    private final BooleanSetting customColor = settings().bool("customlightcolor", false);
    private final ColorSetting color = settings().when(customColor::get).color("lightcolor", 0xFFFFFFFF);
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
        apply();
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        customColor.removeListener(applyListener);
        color.removeListener(applyListener);
        if (light != null) {
            light.set(false, 0xFFFFFFFF);
        }
        light = null;
    }

    private void apply() {
        if (light != null) {
            light.set(customColor.get(), color.get());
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
}
