package dev.kuruma.core.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.client.MenuService;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.KeyBindSetting;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.core.feature.FeatureManager;
import dev.kuruma.core.service.DefaultServiceRegistry;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.lwjgl.glfw.GLFW;

class InputDispatcherTest {

    private static final int FALLBACK = GLFW.GLFW_KEY_0;

    /** Remembers what the dispatcher asked of it. */
    private static final class ProbeMenu implements MenuService {
        private boolean open;
        private int opens;
        private int closes;

        @Override
        public boolean isOpen() {
            return open;
        }

        @Override
        public void open() {
            open = true;
            opens++;
        }

        @Override
        public void close() {
            open = false;
            closes++;
        }
    }

    /** The feature the client reads the menu key from, with whatever key a test needs. */
    private static final class KeyBindProbe extends Feature {
        private final KeyBindSetting openMenu;

        private KeyBindProbe(int key) {
            super("keybind", FeatureCategory.CLIENT);
            this.openMenu = settings().keyBind("openmenu", key);
        }

        @Override
        public boolean alwaysEnabled() {
            return true;
        }

        @Override
        public boolean bindable() {
            return false;
        }
    }

    private final DefaultServiceRegistry services = new DefaultServiceRegistry();
    private final InputDispatcher dispatcher = new InputDispatcher(services);

    private FeatureManager catalogWith(KeyBindProbe keyBind) {
        FeatureManager manager = new FeatureManager(services);
        manager.register(keyBind);
        manager.freeze();
        services.register(FeatureCatalog.class, manager);
        return manager;
    }

    @Test
    void theMenuKeyOpensAndClosesTheMenu() {
        ProbeMenu menu = new ProbeMenu();
        services.register(MenuService.class, menu);

        assertTrue(dispatcher.pressed(FALLBACK));
        assertEquals(1, menu.opens);
        assertTrue(menu.isOpen());

        assertTrue(dispatcher.pressed(FALLBACK));
        assertEquals(1, menu.closes);
        assertFalse(menu.isOpen());
    }

    @Test
    void theConfiguredKeyIsReadFromTheKeyBindFeature() {
        ProbeMenu menu = new ProbeMenu();
        services.register(MenuService.class, menu);
        catalogWith(new KeyBindProbe(GLFW.GLFW_KEY_RIGHT_SHIFT));

        assertFalse(dispatcher.pressed(FALLBACK), "the fallback key must be free once the feature says otherwise");
        assertTrue(dispatcher.pressed(GLFW.GLFW_KEY_RIGHT_SHIFT));
        assertEquals(1, menu.opens);
    }

    @Test
    void anUnboundSettingFallsBackToTheDefaultKey() {
        ProbeMenu menu = new ProbeMenu();
        services.register(MenuService.class, menu);
        KeyBindProbe keyBind = new KeyBindProbe(GLFW.GLFW_KEY_RIGHT_SHIFT);
        catalogWith(keyBind);
        keyBind.openMenu.set(KeyBindSetting.UNBOUND);

        assertTrue(dispatcher.pressed(FALLBACK));
        assertEquals(1, menu.opens);
    }

    @Test
    void withoutTheFeatureTheDefaultKeyStillWorks() {
        ProbeMenu menu = new ProbeMenu();
        services.register(MenuService.class, menu);

        assertTrue(dispatcher.pressed(FALLBACK));
        assertEquals(1, menu.opens);
    }

    @Test
    void withoutAMenuSurfaceThePressIsNotConsumed() {
        catalogWith(new KeyBindProbe(FALLBACK));

        assertFalse(dispatcher.pressed(FALLBACK));
        assertFalse(dispatcher.pressed(FALLBACK));
    }

    @Test
    void otherKeysAreLeftToVanilla() {
        ProbeMenu menu = new ProbeMenu();
        services.register(MenuService.class, menu);

        assertFalse(dispatcher.pressed(GLFW.GLFW_KEY_1));
        assertFalse(dispatcher.pressed(KeyBindSetting.UNBOUND));
        assertEquals(0, menu.opens + menu.closes);
    }

    @Test
    void aForeignSettingWithTheSameIdIsIgnored() {
        ProbeMenu menu = new ProbeMenu();
        services.register(MenuService.class, menu);
        FeatureManager manager = new FeatureManager(services);
        manager.register(new Feature("keybind", FeatureCategory.CLIENT) {
            private final Setting<?> openMenu = settings().integer("openmenu", 70, 0, 100);

            @Override
            public boolean alwaysEnabled() {
                return true;
            }
        });
        manager.freeze();
        services.register(FeatureCatalog.class, manager);

        assertTrue(dispatcher.pressed(FALLBACK));
        assertEquals(1, menu.opens);
    }
}
