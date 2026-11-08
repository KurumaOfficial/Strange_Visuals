package dev.kuruma.features.hud.icons;

import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.Settings;
import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.features.hud.HudPaint;

import java.util.List;

/**
 * Global icon settings shared by HUD features.
 *
 * <p>Mirrors Soup's {@code Icons} module: icons are shown by default, colored with the animated
 * client gradient. Consumers read these values regardless of the feature's enable state, exactly
 * like Soup's settings-only module.</p>
 */
public final class IconStyle {
    private final Setting<Boolean> showIcons;
    private final Setting<Boolean> coloredIcons;
    private final Setting<Boolean> iconGradient;
    private final List<Setting<?>> all;

    /**
     * Creates the Soup defaults: show, colored and gradient.
     */
    public IconStyle() {
        this.showIcons = Settings.bool("showicons", true);
        this.coloredIcons = Settings.bool("coloredicons", true);
        this.iconGradient = Settings.bool("icongradient", true)
            .visibleWhen(coloredIcons::value);
        this.all = List.of(showIcons, coloredIcons, iconGradient);
    }

    public List<Setting<?>> all() {
        return all;
    }

    public boolean showIcons() {
        return showIcons.value();
    }

    public boolean coloredIcons() {
        return coloredIcons.value();
    }

    public boolean iconGradient() {
        return iconGradient.value();
    }

    /**
     * Resolves the current icon tint.
     *
     * @param theme active theme
     * @return ARGB icon color
     */
    public int color(ThemeService theme) {
        if (!coloredIcons.value()) {
            return theme.palette().textColor();
        }
        if (iconGradient.value()) {
            return HudPaint.fadeClientColor(theme.primaryClientColor(), 8);
        }
        return theme.primaryClientColor();
    }
}
