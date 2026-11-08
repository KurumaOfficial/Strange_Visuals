package dev.kuruma.features.client.aspectratio;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.render.AspectRatioService;
import dev.kuruma.api.setting.Setting;

import java.util.List;
import java.util.Objects;

/**
 * Soup-compatible AspectRatio feature.
 *
 * <p>Disabled by default. While enabled the current ratio is published to the projection bridge
 * each client tick; disabling restores the vanilla window aspect.</p>
 */
public final class AspectRatioFeature implements Feature {
    /** Stable feature identifier. */
    public static final String ID = "aspectratio";

    private final AspectRatioService projection;
    private final AspectRatioSettings settings;

    /**
     * Creates the AspectRatio feature.
     *
     * @param projection projection bridge
     */
    public AspectRatioFeature(AspectRatioService projection) {
        this.projection = Objects.requireNonNull(projection, "projection");
        this.settings = new AspectRatioSettings();
    }

    @Override
    public String id() {
        return ID;
    }

    @Override
    public FeatureCategory category() {
        return FeatureCategory.OTHER;
    }

    @Override
    public List<Setting<?>> settings() {
        return settings.all();
    }

    @Override
    public void onEnable() {
        publish();
    }

    @Override
    public void onTick() {
        publish();
    }

    @Override
    public void onDisable() {
        projection.reset();
    }

    private void publish() {
        projection.apply(true, ratio());
    }

    float ratio() {
        return settings.usePreset() ? settings.preset().ratio() : settings.factor();
    }
}
