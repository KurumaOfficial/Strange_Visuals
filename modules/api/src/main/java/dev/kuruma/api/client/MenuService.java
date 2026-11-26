package dev.kuruma.api.client;

/**
 * The mod's own screen - the click-GUI the menu key opens.
 *
 * <p>Registered by the composition root together with the first style of that surface. Until then
 * the service is absent, which is a normal state: the key is recognised, but there is nothing to
 * show, and the press is left to vanilla.
 */
public interface MenuService {

    boolean isOpen();

    /** Opens the menu in front of whatever is on screen. Does nothing when it is already open. */
    void open();

    /** Closes the menu if it is open. Does nothing otherwise. */
    void close();

    /** Id of the GUI theme that would build the screen; empty when no theme is installed. */
    default String activeThemeId() {
        return "";
    }

    /** Whether the active GUI style supplies a key manager. */
    default boolean hasKeysScreen() {
        return false;
    }

    /**
     * The active GUI style's key manager, returning to {@code parent} when it closes; {@code null}
     * when the style has none or fails to build it.
     */
    default net.minecraft.client.gui.screens.Screen keysScreen(net.minecraft.client.gui.screens.Screen parent) {
        return null;
    }
}
