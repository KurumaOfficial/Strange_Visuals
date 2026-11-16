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

    /** A switchable feature for binding tests. */
    private static final class ToggleProbe extends Feature {
        private ToggleProbe(String id) {
            super(id, FeatureCategory.VISUALS);
        }
    }

    private final DefaultServiceRegistry services = new DefaultServiceRegistry();
    private final InputDispatcher dispatcher = new InputDispatcher(services);

    private FeatureManager catalogWith(KeyBindProbe keyBind, Feature... extra) {
        FeatureManager manager = new FeatureManager(services);
        manager.register(keyBind);
        for (Feature feature : extra) {
            manager.register(feature);
        }
        manager.freeze();
        services.register(FeatureCatalog.class, manager);
        return manager;
    }

    @Test
    void unclaimedPressesGoToTheListenersUntilOneActs() {
        java.util.List<Integer> seen = new java.util.ArrayList<>();
        dispatcher.addListener(code -> {
            seen.add(code);
            return code == GLFW.GLFW_KEY_P;
        });
        java.util.function.IntPredicate never = code -> {
            seen.add(-code);
            return false;
        };
        dispatcher.addListener(never);

        assertTrue(dispatcher.pressed(GLFW.GLFW_KEY_P));
        assertFalse(dispatcher.pressed(GLFW.GLFW_KEY_O));
        assertEquals(java.util.List.of(GLFW.GLFW_KEY_P, GLFW.GLFW_KEY_O, -GLFW.GLFW_KEY_O), seen);

        dispatcher.removeListener(never);
        assertFalse(dispatcher.pressed(GLFW.GLFW_KEY_O));
        assertEquals(4, seen.size());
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
    void aBoundFeatureTogglesOnItsKey() {
        FeatureManager manager = catalogWith(
            new KeyBindProbe(GLFW.GLFW_KEY_RIGHT_SHIFT), new ToggleProbe("fog"));
        manager.setBind("fog", GLFW.GLFW_KEY_R);

        assertTrue(dispatcher.pressed(GLFW.GLFW_KEY_R));
        assertTrue(manager.isEnabled("fog"));

        assertTrue(dispatcher.pressed(GLFW.GLFW_KEY_R));
        assertFalse(manager.isEnabled("fog"));
    }

    @Test
    void aBindChangeIsPickedUpWithoutRestart() {
        FeatureManager manager = catalogWith(
            new KeyBindProbe(GLFW.GLFW_KEY_RIGHT_SHIFT), new ToggleProbe("fog"));
        manager.setBind("fog", GLFW.GLFW_KEY_R);
        assertTrue(dispatcher.pressed(GLFW.GLFW_KEY_R));
        assertTrue(manager.isEnabled("fog"));

        manager.setBind("fog", GLFW.GLFW_KEY_T);

        assertFalse(dispatcher.pressed(GLFW.GLFW_KEY_R), "the old key must be free at once");
        assertTrue(dispatcher.pressed(GLFW.GLFW_KEY_T));
        assertFalse(manager.isEnabled("fog"));
    }

    @Test
    void theMenuKeyWinsOverAFeatureBinding() {
        ProbeMenu menu = new ProbeMenu();
        services.register(MenuService.class, menu);
        FeatureManager manager = catalogWith(new KeyBindProbe(FALLBACK), new ToggleProbe("fog"));
        manager.setBind("fog", FALLBACK);

        assertTrue(dispatcher.pressed(FALLBACK));

        assertEquals(1, menu.opens);
        assertFalse(manager.isEnabled("fog"), "the menu owns its key");
    }

    @Test
    void duplicateBindingsKeepTheFirstFeature() {
        FeatureManager manager = catalogWith(
            new KeyBindProbe(GLFW.GLFW_KEY_RIGHT_SHIFT), new ToggleProbe("fog"), new ToggleProbe("time"));
        manager.setBind("fog", GLFW.GLFW_KEY_R);
        manager.setBind("time", GLFW.GLFW_KEY_R);

        assertTrue(dispatcher.pressed(GLFW.GLFW_KEY_R));

        assertTrue(manager.isEnabled("fog"));
        assertFalse(manager.isEnabled("time"));
    }

    @Test
    void aKeyWithoutABindingIsLeftToVanillaEvenWhenOthersAreBound() {
        FeatureManager manager = catalogWith(
            new KeyBindProbe(GLFW.GLFW_KEY_RIGHT_SHIFT), new ToggleProbe("fog"));
        manager.setBind("fog", GLFW.GLFW_KEY_R);

        assertFalse(dispatcher.pressed(GLFW.GLFW_KEY_1));
        assertFalse(manager.isEnabled("fog"));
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
