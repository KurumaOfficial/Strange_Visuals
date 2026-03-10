/**
 * Категории GUI Theme 1.
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.theme.gui.t1.model;

import Holo.Project.api.feature.FeatureCategory;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public enum GuiCategory {
    HOME("home", "Home", null, true),
    PERSONAL_INFO("profile", "Profile", null, true),
    SEARCH("search", "Search", null, true),

    VISUAL(FeatureCategory.VISUAL.id(), FeatureCategory.VISUAL.displayName(), FeatureCategory.VISUAL, false),
    RENDER(FeatureCategory.RENDER.id(), FeatureCategory.RENDER.displayName(), FeatureCategory.RENDER, false),
    COMBAT(FeatureCategory.COMBAT.id(), FeatureCategory.COMBAT.displayName(), FeatureCategory.COMBAT, false),
    MOVEMENT(FeatureCategory.MOVEMENT.id(), FeatureCategory.MOVEMENT.displayName(), FeatureCategory.MOVEMENT, false),
    CLIENT(FeatureCategory.CLIENT.id(), FeatureCategory.CLIENT.displayName(), FeatureCategory.CLIENT, false),
    OTHER(FeatureCategory.OTHER.id(), FeatureCategory.OTHER.displayName(), FeatureCategory.OTHER, false);

    private final String id;
    private final String displayName;
    private final FeatureCategory featureCategory;
    private final boolean special;

    GuiCategory(@NotNull String id, @NotNull String displayName, @Nullable FeatureCategory featureCategory, boolean special) {
        this.id = id;
        this.displayName = displayName;
        this.featureCategory = featureCategory;
        this.special = special;
    }

    @NotNull
    public String id() {
        return id;
    }

    @NotNull
    public String displayName() {
        return displayName;
    }

    @Nullable
    public FeatureCategory featureCategory() {
        return featureCategory;
    }

    public boolean isSpecial() {
        return special;
    }
}
