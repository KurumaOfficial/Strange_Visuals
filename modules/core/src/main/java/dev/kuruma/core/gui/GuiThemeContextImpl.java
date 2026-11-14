package dev.kuruma.core.gui;

import dev.kuruma.api.activity.ActivityService;
import dev.kuruma.api.config.ConfigProfileService;
import dev.kuruma.api.feature.FeatureBindings;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.gui.GuiThemeContext;
import dev.kuruma.api.gui.GuiThemeRegistry;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.social.FriendManagementService;
import dev.kuruma.api.theme.ThemeService;

import java.util.Objects;

/**
 * Immutable GUI theme context owned by the core composition root.
 *
 * @param features     feature catalog
 * @param bindings     module-level keybind registry
 * @param localization localization service
 * @param theme        theme service
 * @param themes       GUI theme registry
 * @param profiles     saved configuration profiles
 * @param activity     play-time ledger
 * @param friends      mutable friend list
 */
public record GuiThemeContextImpl(
    FeatureCatalog features,
    FeatureBindings bindings,
    LocalizationService localization,
    ThemeService theme,
    GuiThemeRegistry themes,
    ConfigProfileService profiles,
    ActivityService activity,
    FriendManagementService friends
) implements GuiThemeContext {
    /**
     * Validates the context.
     */
    public GuiThemeContextImpl {
        Objects.requireNonNull(features, "features");
        Objects.requireNonNull(bindings, "bindings");
        Objects.requireNonNull(localization, "localization");
        Objects.requireNonNull(theme, "theme");
        Objects.requireNonNull(themes, "themes");
        Objects.requireNonNull(profiles, "profiles");
        Objects.requireNonNull(activity, "activity");
        Objects.requireNonNull(friends, "friends");
    }
}
