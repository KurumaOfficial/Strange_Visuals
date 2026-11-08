package dev.kuruma.features.client.fog;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.render.FogService;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.theme.ThemeService;

import java.util.List;
import java.util.Objects;

/**
 * Soup-compatible Fog feature.
 *
 * <p>Disabled by default. While enabled the current distance and resolved color are published to
 * the terrain-fog bridge each client tick; disabling restores vanilla fog.</p>
 */
public final class FogFeature implements Feature {
    /** Stable feature identifier. */
    public static final String ID = "fog";

    private final FogService fog;
    private final ThemeService theme;
    private final FogSettings settings;

    /**
     * Creates the Fog feature.
     *
     * @param fog   terrain-fog bridge
     * @param theme active theme service
     */
    public FogFeature(FogService fog, ThemeService theme) {
        this.fog = Objects.requireNonNull(fog, "fog");
        this.theme = Objects.requireNonNull(theme, "theme");
        this.settings = new FogSettings();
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
        fog.reset();
    }

    private void publish() {
        int color = settings.customColor() ? settings.color() : theme.primaryClientColor();
        fog.apply(true, settings.distance(), color);
    }
}
