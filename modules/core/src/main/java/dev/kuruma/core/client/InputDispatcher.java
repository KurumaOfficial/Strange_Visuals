package dev.kuruma.core.client;

import dev.kuruma.api.client.ClientInput;
import dev.kuruma.api.client.KeyPresses;
import dev.kuruma.api.client.MenuService;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.feature.FeatureListener;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.KeyBindSetting;
import dev.kuruma.api.setting.Setting;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.IntPredicate;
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
 * <p>Every other key is matched against the toggle bindings of the features. The map is built on the
 * first press and rebuilt only when a binding changes, never per frame. When two features claim the
 * same key the first in registration order wins and the conflict is logged.
 *
 * <p>A press neither claims goes to the {@link KeyPresses} listeners in the order they were added.
 *
 * <p>While no menu surface is installed the menu press is passed on to the feature bindings and, if
 * nothing claims it, left to vanilla, so the key keeps its normal meaning instead of silently
 * disappearing.
 */
public final class InputDispatcher implements ClientInput, KeyPresses {

    private static final int FALLBACK_MENU_KEY = GLFW.GLFW_KEY_0;
    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/input");

    private final ServiceRegistry services;
    private final Map<Integer, Feature> bindings = new HashMap<>();
    private final List<IntPredicate> listeners = new CopyOnWriteArrayList<>();
    private final FeatureListener bindListener = new FeatureListener() {
        @Override
        public void onBindChanged(Feature feature, int code) {
            bindingsBuilt = false;
        }
    };
    private KeyBindSetting menuKey;
    private FeatureCatalog catalog;
    private boolean catalogResolved;
    private boolean menuKeyResolved;
    private boolean bindingsBuilt;
    private boolean menuMissingReported;

    public InputDispatcher(ServiceRegistry services) {
        this.services = Objects.requireNonNull(services, "services");
    }

    @Override
    public boolean pressed(int code) {
        if (code == menuKey() && openMenu()) {
            return true;
        }
        if (toggleBound(code)) {
            return true;
        }
        for (IntPredicate listener : listeners) {
            if (listener.test(code)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void addListener(IntPredicate listener) {
        listeners.add(Objects.requireNonNull(listener, "listener"));
    }

    @Override
    public void removeListener(IntPredicate listener) {
        listeners.remove(listener);
    }

    /** @return whether a menu surface consumed the press */
    private boolean openMenu() {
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

    private boolean toggleBound(int code) {
        FeatureCatalog features = catalog();
        if (features == null) {
            return false;
        }
        if (!bindingsBuilt) {
            rebuildBindings(features);
        }
        Feature feature = bindings.get(code);
        if (feature == null) {
            return false;
        }
        features.toggle(feature.id());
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
        FeatureCatalog features = catalog();
        if (features == null) {
            return null;
        }
        Optional<Feature> feature = features.find("keybind");
        if (feature.isEmpty()) {
            return null;
        }
        Optional<Setting<?>> setting = feature.get().setting("openmenu");
        return setting.orElse(null) instanceof KeyBindSetting key ? key : null;
    }

    private FeatureCatalog catalog() {
        if (!catalogResolved) {
            catalogResolved = true;
            if (services.isRegistered(FeatureCatalog.class)) {
                catalog = services.require(FeatureCatalog.class);
                catalog.addListener(bindListener);
            }
        }
        return catalog;
    }

    private void rebuildBindings(FeatureCatalog features) {
        bindings.clear();
        for (Feature feature : features.all()) {
            if (!feature.bindable() || feature.alwaysEnabled()) {
                continue;
            }
            int code = features.bind(feature.id());
            if (code == KeyBindSetting.UNBOUND) {
                continue;
            }
            Feature previous = bindings.putIfAbsent(code, feature);
            if (previous != null) {
                LOGGER.warn("Features '{}' and '{}' share key {}; '{}' wins",
                    previous.id(), feature.id(), code, previous.id());
            }
        }
        bindingsBuilt = true;
    }
}
