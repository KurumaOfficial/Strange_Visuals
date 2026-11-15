package dev.kuruma.core.client;

import dev.kuruma.api.client.ClientInput;
import dev.kuruma.api.client.MenuService;
import dev.kuruma.api.service.ServiceRegistry;
import java.util.Objects;
import java.util.Optional;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Turns a raw key press into an action of the runtime.
 *
 * <p>The menu key is the only binding that exists independently of the features: it belongs to the
 * client itself. While no menu surface is installed the press is left to vanilla, so the key keeps
 * its normal meaning instead of silently disappearing.
 */
public final class InputDispatcher implements ClientInput {

    /** GLFW_KEY_0, the default of the {@code openmenu} setting of the {@code keybind} feature. */
    private static final int MENU_KEY = GLFW.GLFW_KEY_0;

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/input");

    private final ServiceRegistry services;
    private boolean menuMissingReported;

    public InputDispatcher(ServiceRegistry services) {
        this.services = Objects.requireNonNull(services, "services");
    }

    @Override
    public boolean pressed(int code) {
        if (code != MENU_KEY) {
            return false;
        }
        Optional<MenuService> menu = services.get(MenuService.class);
        if (menu.isEmpty()) {
            if (!menuMissingReported) {
                menuMissingReported = true;
                LOGGER.debug("The menu key was pressed, but this build installs no menu surface");
            }
            return false;
        }
        MenuService surface = menu.get();
        if (surface.isOpen()) {
            surface.close();
        } else {
            surface.open();
        }
        return true;
    }
}
