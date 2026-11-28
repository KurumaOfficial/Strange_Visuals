package dev.kuruma.api.start;

import dev.kuruma.api.service.ServiceRegistry;
import net.minecraft.client.gui.screens.Screen;

/** What the client gives a start screen style: its services, the stored choices and the actions it must not do itself. */
public interface StartScreenContext {

    ServiceRegistry services();

    /** The background the player chose in style {@code styleId}, or {@code fallback} before any choice. */
    String background(String styleId, String fallback);

    /** Remembers {@code backgroundId} as the background of style {@code styleId}; saved with the config. */
    void chooseBackground(String styleId, String backgroundId);

    /** Switches the shared choice to vanilla's screens and shows vanilla's title screen. */
    void useVanilla();

    /**
     * Leaves the world from {@code from} as vanilla's pause menu does, first asking with the style's
     * leave screen when the leave guard holds (PvP Safe).
     */
    void leave(Screen from);
}
