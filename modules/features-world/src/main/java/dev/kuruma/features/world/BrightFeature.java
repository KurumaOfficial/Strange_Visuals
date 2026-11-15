package dev.kuruma.features.world;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.FloatSetting;
import java.util.function.Consumer;

/**
 * Bright: raises the gamma of the light texture.
 *
 * <p>The reference's {@code Bright} module: setting 0-1 (default 1); the gamma becomes at least ten
 * times the setting, so the default is full bright and 0 leaves vanilla's gamma.
 */
public final class BrightFeature extends Feature {

    /** The reference multiplies the setting by this to get the gamma floor. */
    static final float GAMMA_PER_STEP = 10.0f;

    private final FloatSetting bright = settings().floating("bright", 1.0f, 0.0f, 1.0f);
    private final Consumer<Float> applyListener = value -> apply();
    private Overrides overrides;

    public BrightFeature() {
        super("bright", FeatureCategory.WORLD);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        overrides = services.require(Overrides.class);
        bright.addListener(applyListener);
        apply();
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        bright.removeListener(applyListener);
        if (overrides != null) {
            overrides.clear(OverrideSlots.MIN_GAMMA);
        }
        overrides = null;
    }

    private void apply() {
        if (overrides != null) {
            overrides.set(OverrideSlots.MIN_GAMMA, bright.get() * GAMMA_PER_STEP);
        }
    }
}
