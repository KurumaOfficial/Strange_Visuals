package dev.kuruma.api.start;

import net.minecraft.client.gui.components.AbstractWidget;

/**
 * A style's pause menu that hosts the client's cosmetic panel, as vanilla's pause menu does: the
 * hooks hand it the panel after every layout of the screen.
 */
public interface PausePanelHost {

    /**
     * Puts {@code panel} on the screen in place of any given before, and centres the menu's column
     * on {@code centreX}, in GUI pixels, so the two do not overlap.
     */
    void showPanel(AbstractWidget panel, int centreX);
}
