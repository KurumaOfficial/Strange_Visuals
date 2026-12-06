package dev.kuruma.menu.screens.style8;

import dev.kuruma.api.start.StartScreenContext;
import dev.kuruma.api.start.StartScreenStyle;
import net.minecraft.client.gui.screens.Screen;

/**
 * Style 8's vanilla main menu (ADR-0485): the game's own title screen, its panorama and its pause menu, with the
 * client's name under a larger logo, without the copyright line and the accessibility button, and the Realms button
 * opening the client's menu instead.
 */
public final class Style8VanillaStartScreens implements StartScreenStyle {

    public static final String STYLE = "style8_vanilla";

    @Override
    public String id() {
        return STYLE;
    }

    @Override
    public String nameKey() {
        return "style.start.style8_vanilla.name";
    }

    @Override
    public Screen titleScreen(StartScreenContext context) {
        return new Style8VanillaTitleScreen(context);
    }
}
