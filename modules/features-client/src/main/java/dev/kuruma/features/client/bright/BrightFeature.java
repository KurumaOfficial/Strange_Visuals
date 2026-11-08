package dev.kuruma.features.client.bright;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.render.BrightService;
import dev.kuruma.api.setting.Setting;

import java.util.List;
import java.util.Objects;

/**
 * Soup-compatible Bright feature.
 *
 * <p>Disabled by default. While enabled the slider value is published to the lightmap bridge each
 * client tick; disabling restores the vanilla gamma.</p>
 */
public final class BrightFeature implements Feature {
    /** Stable feature identifier. */
    public static final String ID = "bright";

    private final BrightService lightmap;
    private final BrightSettings settings;

    /**
     * Creates the Bright feature.
     *
     * @param lightmap lightmap-brightness bridge
     */
    public BrightFeature(BrightService lightmap) {
        this.lightmap = Objects.requireNonNull(lightmap, "lightmap");
        this.settings = new BrightSettings();
    }

    @Override
    public String id() {
        return ID;
    }

    @Override
    public FeatureCategory category() {
        return FeatureCategory.WORLD;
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
        lightmap.reset();
    }

    private void publish() {
        lightmap.apply(true, settings.brightness());
    }
}
