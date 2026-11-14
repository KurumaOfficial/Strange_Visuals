package dev.kuruma.api.gui;

import dev.kuruma.api.activity.ActivityService;
import dev.kuruma.api.config.ConfigProfileService;
import dev.kuruma.api.feature.FeatureBindings;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.social.FriendManagementService;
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

    /**
     * Returns saved configuration profiles.
     *
     * @return profile service
     */
    ConfigProfileService profiles();

    /**
     * Returns the play-time ledger.
     *
     * @return activity service
     */
    ActivityService activity();

    /**
     * Returns the mutable friend list used by the Home tab.
     *
     * @return friend management service
     */
    FriendManagementService friends();
}
