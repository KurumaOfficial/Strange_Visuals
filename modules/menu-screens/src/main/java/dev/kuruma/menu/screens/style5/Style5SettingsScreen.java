package dev.kuruma.menu.screens.style5;

import dev.kuruma.api.start.StartScreenContext;
import net.minecraft.client.gui.screens.Screen;

/**
 * Style 5's settings hub (ADR-0274), in place of vanilla's options screen: every section of the game,
 * and of the mods that add one, as a tile, two to a row. A tile opens the section's own screen, which
 * is style 5's where it has one (resource packs, key binds, language, credits) and vanilla's where it
 * has not.
 */
final class Style5SettingsScreen extends Style5ButtonsScreen {

    Style5SettingsScreen(StartScreenContext context, Screen vanilla) {
        super(context, vanilla, "startscreen.style5.options", 2);
    }
}
