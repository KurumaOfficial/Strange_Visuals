package dev.kuruma.features.hud.icons;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.setting.Setting;

import java.util.List;
import java.util.Objects;

/**
 * Settings-only Icons feature.
 *
 * <p>Soup's {@code Icons} module has no HUD element; its three settings are consumed by other
 * features. The feature exists so the settings appear in the GUI and persist in the config.</p>
 */
public final class IconsFeature implements Feature {
    /** Stable feature identifier. */
    public static final String ID = "icons";

    private final IconStyle style;

    /**
     * Creates the Icons feature around the shared icon settings.
     *
     * @param style shared icon settings
     */
    public IconsFeature(IconStyle style) {
        this.style = Objects.requireNonNull(style, "style");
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
        return style.all();
    }
}
