package dev.kuruma.features.hud.nofire;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.render.FireOverlayService;
import dev.kuruma.api.setting.Setting;

import java.util.List;
import java.util.Objects;

/**
 * Soup-compatible NoFire feature.
 *
 * <p>Disabled by default. While enabled the current hide/offset/alpha settings are published to the
 * fire-overlay bridge each client tick; disabling restores vanilla rendering.</p>
 */
public final class NoFireFeature implements Feature {
    /** Stable feature identifier. */
    public static final String ID = "nofire";

    private final FireOverlayService fire;
    private final NoFireSettings settings;

    /**
     * Creates the NoFire feature.
     *
     * @param fire fire-overlay bridge
     */
    public NoFireFeature(FireOverlayService fire) {
        this.fire = Objects.requireNonNull(fire, "fire");
        this.settings = new NoFireSettings();
    }

    @Override
    public String id() {
        return ID;
    }

    @Override
    public FeatureCategory category() {
        return FeatureCategory.HUD;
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
        fire.reset();
    }

    private void publish() {
        fire.apply(true, settings.hideFire(), settings.yOffset(), settings.fireAlpha());
    }
}
