package dev.kuruma.api.gui;

import dev.kuruma.api.feature.FeatureCategory;

/**
 * What the menu remembers when the theme is reloaded.
 *
 * @param category    feature category shown on the features page
 * @param tab         {@code features}, {@code home}, {@code stats} or {@code search}
 * @param searchQuery current search text, empty when search is closed
 * @param scroll      vertical scroll offset in GUI pixels
 */
public record MenuState(FeatureCategory category, String tab, String searchQuery, double scroll) {
}
