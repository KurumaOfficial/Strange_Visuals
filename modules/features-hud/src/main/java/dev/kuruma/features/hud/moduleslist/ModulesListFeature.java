package dev.kuruma.features.hud.moduleslist;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.HudPositionService;
import dev.kuruma.api.hud.HudRenderService;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.theme.ThemeService;

import java.util.List;
import java.util.Objects;

/**
 * Soup-compatible ModulesList feature.
 *
 * <p>Disabled by default. Enabling registers the draggable element at Soup's default top-right
 * position and starts the per-tick animation/ordering pass; disabling unregisters the element, so a
 * disabled list performs zero render or tick work.</p>
 */
public final class ModulesListFeature implements Feature {
    /** Stable feature identifier. */
    public static final String ID = "moduleslist";

    private final HudRenderService hud;
    private final ModulesListSettings settings;
    private final ModulesListHudElement element;

    /**
     * Creates the ModulesList feature.
     *
     * @param catalog      live feature catalog
     * @param hud          HUD registration service
     * @param positions    persisted HUD position service
     * @param theme        active theme service
     * @param localization client localization service
     */
    public ModulesListFeature(
        FeatureCatalog catalog,
        HudRenderService hud,
        HudPositionService positions,
        ThemeService theme,
        LocalizationService localization
    ) {
        this.hud = Objects.requireNonNull(hud, "hud");
        Objects.requireNonNull(positions, "positions");
        this.settings = new ModulesListSettings();
        ModulesListRenderer renderer = new ModulesListRenderer(
            settings,
            Objects.requireNonNull(theme, "theme"),
            Objects.requireNonNull(catalog, "catalog"),
            Objects.requireNonNull(localization, "localization")
        );
        this.element = new ModulesListHudElement(positions, renderer);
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
        element.reset();
        element.reloadPosition();
        hud.register(element);
    }

    @Override
    public void onTick() {
        element.tick();
    }

    @Override
    public void onDisable() {
        hud.unregister(element.id());
    }
}
