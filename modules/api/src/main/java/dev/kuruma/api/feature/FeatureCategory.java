package dev.kuruma.api.feature;

import java.util.Locale;

/**
 * Feature categories shown by the default GUI theme.
 *
 * <p>The identifiers and order mirror Soup Visuals so the category rail and localization keys stay
 * compatible. {@code HOME}, {@code PERSONAL_INFO} and {@code SEARCH} are not feature categories and
 * are therefore not part of this enum.</p>
 */
public enum FeatureCategory {
    /** Visual modules. */
    VISUALS("category.visuals"),
    /** World modules. */
    WORLD("category.world"),
    /** Particle modules. */
    PARTICLES("category.particles"),
    /** Client modules. */
    CLIENT("category.client"),
    /** Other modules. */
    OTHER("category.other"),
    /** HUD modules. */
    HUD("category.hud"),
    /** MC Tiers modules. */
    MCTIERS("category.mctiers");

    private final String translationKey;

    FeatureCategory(String translationKey) {
        this.translationKey = translationKey;
    }

    /**
     * Returns the localization key of the category name.
     *
     * @return translation key
     */
    public String translationKey() {
        return translationKey;
    }

    /**
     * Returns the stable lowercase identifier used by asset paths.
     *
     * @return lowercase identifier
     */
    public String id() {
        return name().toLowerCase(Locale.ROOT);
    }
}
