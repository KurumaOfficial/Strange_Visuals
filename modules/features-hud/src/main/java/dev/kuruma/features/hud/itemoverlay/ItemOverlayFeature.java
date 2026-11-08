package dev.kuruma.features.hud.itemoverlay;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.render.ItemOverlayService;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.theme.ThemeService;

import java.util.List;
import java.util.Objects;

/**
 * Soup-compatible ItemOverlay feature.
 *
 * <p>Disabled by default. The feature owns all 19 Soup settings and publishes its enabled state to
 * the item-overlay bridge; the renderer reads the live settings on every item-decoration call.</p>
 */
public final class ItemOverlayFeature implements Feature {
    /** Stable feature identifier. */
    public static final String ID = "itemoverlay";

    private final ItemOverlaySettings settings;
    private final ItemOverlayRenderService renderer;

    /**
     * Creates the ItemOverlay feature.
     *
     * @param theme active theme service
     */
    public ItemOverlayFeature(ThemeService theme) {
        Objects.requireNonNull(theme, "theme");
        this.settings = new ItemOverlaySettings();
        this.renderer = new ItemOverlayRenderService(settings, theme);
    }

    /**
     * Returns the bridge consumed by the GUI hooks.
     *
     * @return item-overlay service
     */
    public ItemOverlayService bridge() {
        return renderer;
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
        renderer.setActive(true);
    }

    @Override
    public void onDisable() {
        renderer.setActive(false);
    }
}
