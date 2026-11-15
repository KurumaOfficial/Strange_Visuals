package dev.kuruma.features.world;

import dev.kuruma.api.client.BrightOverride;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.FloatSetting;
import java.util.function.Consumer;

/**
 * Bright: the lightmap gamma is multiplied, so the world stays visible at night.
 *
 * <p>Vanilla's gamma option clamps at 1.0 and is not the effect this feature needs; the value is
 * published to {@link BrightOverride} and applied by the lightmap hook, where vanilla builds the
 * brightness factor. The default is the maximum, exactly like the original module: switching the
 * feature on gives the full boost, and the slider is there to dial it down.
 */
public final class BrightFeature extends Feature {

    /** The value the feature starts with: full boost. */
    public static final float DEFAULT_BRIGHTNESS = 1.0f;

    private final FloatSetting brightness = settings().floating("bright", DEFAULT_BRIGHTNESS, 0.0f, 1.0f);
    private final Consumer<Float> applyListener = value -> apply();
    private BrightOverride override;

    public BrightFeature() {
        super("bright", FeatureCategory.WORLD);
    }

    @Override
    public boolean enabledByDefault() {
        return false;
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        override = services.require(BrightOverride.class);
        brightness.addListener(applyListener);
        apply();
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        brightness.removeListener(applyListener);
        if (override != null) {
            override.set(0.0f);
        }
        override = null;
    }

    private void apply() {
        if (override != null) {
            override.set(brightness.get());
        }
    }

    /** 0 = vanilla gamma, 1 = the maximum boost. */
    public FloatSetting brightness() {
        return brightness;
    }
}
