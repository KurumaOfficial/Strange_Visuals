package dev.kuruma.api.hud;

import java.util.List;

/**
 * The enabled features, one line each, with lines for the HUD and World groups standing in for
 * their features. The renderer orders the lines and slides them to their places.
 */
public interface ModulesListView extends HudView {

    /** What the longest-first order is by. */
    enum SortMode { LENGTH, SETTINGS_COUNT }

    SortMode sortMode();

    boolean showBackground();

    boolean gradientText();

    boolean sideLine();

    boolean gradientSideLine();

    /** Whether a line starts with its category's icon, or the layout decides (ADR-0356). */
    CategoryIconMode categoryIcons();

    int size();

    /** A stable key of line {@code index}, to follow it as the order changes. */
    String key(int index);

    /** The displayed name, already lower-cased when that is chosen. */
    String name(int index);

    /** The category of the line: its feature's, or the group's for a grouped line. */
    dev.kuruma.api.feature.FeatureCategory category(int index);

    /** How many settings the feature has, nested ones included; 0 for a group line. */
    int settingCount(int index);

    /** Linear 0..1 over 100 ms as the line turns on, and back as it turns off. */
    float appear(int index, long nowMillis);

    /** Every name a line could show, to keep the element as wide as the widest of them. */
    List<String> candidates();

    /** What to show when there are no lines. */
    String placeholder();
}
