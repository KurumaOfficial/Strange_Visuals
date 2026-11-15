package dev.kuruma.features.client;

import dev.kuruma.api.client.AspectOverride;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.FloatSetting;
import java.util.function.Consumer;

/**
 * Horizontal field of view scale.
 *
 * <p>1.0 is vanilla and changes nothing; the setting is published to {@code AspectOverride} and the
 * projection hook applies it to the world matrix. The value is a scale, not a screen ratio: 1.5 makes
 * the world one and a half times wider without touching the vertical axis.
 */
public final class AspectRatioFeature extends Feature {

    /** Vanilla. */
    public static final float DEFAULT_SCALE = 1.0f;

    private final FloatSetting ratio = settings().floating("ratio", DEFAULT_SCALE, 0.5f, 2.0f);
    private final Consumer<Float> applyListener = value -> apply();
    private AspectOverride aspect;

    public AspectRatioFeature() {
        super("aspectratio", FeatureCategory.OTHER);
    }

    @Override
    public boolean enabledByDefault() {
        return false;
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        aspect = services.require(AspectOverride.class);
        ratio.addListener(applyListener);
        apply();
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        ratio.removeListener(applyListener);
        if (aspect != null) {
            aspect.set(false, DEFAULT_SCALE);
        }
        aspect = null;
    }

    /** The scale the world is projected with; 1.0 is vanilla. */
    public FloatSetting ratio() {
        return ratio;
    }

    private void apply() {
        if (aspect != null) {
            aspect.set(true, ratio.get());
        }
    }
}
