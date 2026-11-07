package dev.kuruma.features.hud.armor;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.HudRenderService;
import dev.kuruma.api.theme.ThemeService;

import java.util.Objects;

/**
 * Armor durability HUD feature.
 *
 * <p>Soup keeps the armor element disabled by default; the user enables it through the HUD
 * category. The element itself is a non-draggable hotbar-relative overlay, so it does not use a
 * persisted HUD position.</p>
 */
public final class ArmorFeature implements Feature {
    /** Stable feature identifier. */
    public static final String ID = "armor";

    private final HudRenderService hud;
    private final ArmorHudElement element;

    /**
     * Creates the armor feature.
     *
     * @param catalog feature catalog used to detect the optional HotBar feature
     * @param hud     HUD registration service
     * @param theme   theme service
     */
    public ArmorFeature(FeatureCatalog catalog, HudRenderService hud, ThemeService theme) {
        this.hud = Objects.requireNonNull(hud, "hud");
        this.element = new ArmorHudElement(
            Objects.requireNonNull(catalog, "catalog"),
            Objects.requireNonNull(theme, "theme")
        );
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
    public boolean isEnabledByDefault() {
        return false;
    }

    @Override
    public void onEnable() {
        hud.register(element);
    }

    @Override
    public void onDisable() {
        hud.unregister(element.id());
    }
}
