package dev.kuruma.api.hud;

/** Features bound to a key: name and key, all of them or only those switched on. */
public interface HotKeysView extends HudView, Style6Scalable, Style6Blurred {

    boolean showHeader();

    boolean darkenHeader();

    /** Whether only switched-on features are listed; they then grow in and out with their state. */
    boolean activeOnly();

    HudIconStyle icons();

    /** Whether a line starts with its category's icon, or the layout decides (ADR-0356). */
    CategoryIconMode categoryIcons();

    int size();

    String name(int index);

    /** The key, as the menu prints it: {@code R}, {@code LEFT SHIFT}. */
    String key(int index);

    /** The category of the line's feature. */
    dev.kuruma.api.feature.FeatureCategory category(int index);

    boolean active(int index);

    /** How far the feature's switch-on has run, 0..1, at {@code nowMillis}. */
    float appear(int index, long nowMillis);

    @Override
    default boolean hasContent() {
        return size() > 0;
    }
}
