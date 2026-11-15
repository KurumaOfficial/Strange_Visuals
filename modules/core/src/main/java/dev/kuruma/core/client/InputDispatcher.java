package dev.kuruma.core.client;

import dev.kuruma.api.client.ClientInput;
import dev.kuruma.api.client.MenuService;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.KeyBindSetting;
import dev.kuruma.api.setting.Setting;
import java.util.Objects;
import java.util.Optional;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Turns a raw key press into an action of the runtime.
 *
 * <p>The menu key comes from the {@code keybind} feature ({@code openmenu}); when that feature is not
 * installed, its setting is gone or the key is unbound, the client falls back to GLFW_KEY_0, so the
 * menu always has a key. The setting is looked up once, on the first press, and then read without
 * allocation: features cannot be registered after the registry is frozen.
 *
 * <p>While no menu surface is installed the press is left to vanilla, so the key keeps its normal
 * meaning instead of silently disappearing.
 */
public final class InputDispatcher implements ClientInput {

    private static final int FALLBACK_MENU_KEY = GLFW.GLFW_KEY_0;
    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/input");

    private final ServiceRegistry services;
    private KeyBindSetting menuKey;
    private boolean menuKeyResolved;
    private boolean menuMissingReported;

    public InputDispatcher(ServiceRegistry services) {
        this.services = Objects.requireNonNull(services, "services");
    }

    @Override
    public boolean pressed(int code) {
        if (code != menuKey()) {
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

    /** The configured menu key, or the fallback when the feature or its setting is unavailable. */
    private int menuKey() {
        if (!menuKeyResolved) {
            menuKeyResolved = true;
            menuKey = findMenuKey();
        }
        if (menuKey == null || !menuKey.isBound()) {
            return FALLBACK_MENU_KEY;
        }
        return menuKey.get();
    }

    private KeyBindSetting findMenuKey() {
        Optional<FeatureCatalog> catalog = services.get(FeatureCatalog.class);
        if (catalog.isEmpty()) {
            return null;
        }
        Optional<Feature> feature = catalog.get().find("keybind");
        if (feature.isEmpty()) {
            return null;
        }
        Optional<Setting<?>> setting = feature.get().setting("openmenu");
        return setting.orElse(null) instanceof KeyBindSetting key ? key : null;
    }
}
