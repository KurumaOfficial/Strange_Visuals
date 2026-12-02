package dev.kuruma.gui.style1;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import dev.kuruma.api.feature.FeatureCategory;
import org.junit.jupiter.api.Test;

/** The rail lists only categories that have functions (ADR-0305). */
class RailCategoriesTest {

    @Test
    void railHasTheSixCategoriesWithFunctionsInDisplayOrder() {
        assertArrayEquals(new FeatureCategory[] {FeatureCategory.VISUALS, FeatureCategory.WORLD,
            FeatureCategory.PARTICLES, FeatureCategory.CLIENT, FeatureCategory.OTHER, FeatureCategory.HUD},
            Style1MenuScreen.CATEGORIES);
    }

    @Test
    void ordinalsStayTheRailIndices() {
        for (int i = 0; i < Style1MenuScreen.CATEGORIES.length; i++) {
            assertEquals(i, Style1MenuScreen.CATEGORIES[i].ordinal());
        }
    }
}
