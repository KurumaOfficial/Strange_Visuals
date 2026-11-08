package dev.kuruma.features.client.light;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.render.LightService;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.theme.ThemeService;

import java.util.List;
import java.util.Objects;

/**
 * Soup-compatible Light feature.
 *
 * <p>Disabled by default. While enabled the resolved theme or custom color is published to the
 * lightmap bridge each client tick; disabling restores the vanilla light colors.</p>
 */
public final class LightFeature implements Feature {
    /** Stable feature identifier. */
    public static final String ID = "light";

    private final LightService lightmap;
    private final ThemeService theme;
    private final LightSettings settings;

    /**
     * Creates the Light feature.
     *
     * @param lightmap lightmap-color bridge
     * @param theme    active theme service
     */
    public LightFeature(LightService lightmap, ThemeService theme) {
        this.lightmap = Objects.requireNonNull(lightmap, "lightmap");
        this.theme = Objects.requireNonNull(theme, "theme");
        this.settings = new LightSettings();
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
        int color = settings.customColor() ? settings.color() : theme.primaryClientColor();
        lightmap.apply(true, color);
    }
}
