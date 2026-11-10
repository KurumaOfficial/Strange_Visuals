package dev.kuruma.api.gui;

import dev.kuruma.api.feature.FeatureBindings;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.theme.ThemeService;

/**
 * Services available to GUI theme providers and menu screens.
 */
public interface GuiThemeContext {
    /**
     * Returns the live feature catalog.
     *
     * @return feature catalog
     */
    FeatureCatalog features();

    /**
     * Returns the module-level keybind registry.
     *
     * @return feature bindings
     */
    FeatureBindings bindings();

    /**
     * Returns the localization service.
     *
     * @return localization service
     */
    LocalizationService localization();

    /**
     * Returns the shared theme palette service.
     *
     * @return theme service
     */
    ThemeService theme();

    /**
     * Returns the GUI theme registry.
     *
     * @return theme registry
     */
    GuiThemeRegistry themes();
}
