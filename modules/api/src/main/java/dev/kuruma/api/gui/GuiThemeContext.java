package dev.kuruma.api.gui;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.style.StyleService;
import net.minecraft.client.Minecraft;

/** Everything a theme may use while building and drawing its screen. */
public interface GuiThemeContext {

    Minecraft client();

    FeatureCatalog features();

    LocalizationService localization();

    StyleService styles();

    GuiThemeRegistry themes();

    /** The client's sounds, for the menu's clicks. */
    dev.kuruma.api.client.Sounds sounds();

    /** The client's colours; the accent a style highlights with. */
    ClientTheme theme();

    /** Logical width of the game window in GUI pixels. */
    int screenWidth();

    /** Logical height of the game window in GUI pixels. */
    int screenHeight();

    double guiScale();

    /**
     * The client's services, for what a menu shows beyond features: friends, configs, the
     * clipboard transfer of a feature, the menu's memory.
     */
    dev.kuruma.api.service.ServiceRegistry services();
}
