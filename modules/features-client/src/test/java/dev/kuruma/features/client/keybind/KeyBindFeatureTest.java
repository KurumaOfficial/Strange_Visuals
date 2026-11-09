package dev.kuruma.features.client.keybind;

import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.gui.MenuService;
import dev.kuruma.api.input.KeyInputListener;
import dev.kuruma.api.input.KeyInputService;
import org.junit.jupiter.api.Test;
import org.lwjgl.glfw.GLFW;

import java.util.concurrent.CopyOnWriteArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class KeyBindFeatureTest {
    @Test
    void featureMirrorsSoupMetadata() {
        TestInput input = new TestInput();
        KeyBindFeature feature = new KeyBindFeature(input, new TestMenus());

        assertEquals("keybind", feature.id());
        assertEquals(FeatureCategory.CLIENT, feature.category());
        assertEquals(1, feature.settings().size());
        assertTrue(feature.isEnabledByDefault());
        assertFalse(feature.showEnable());

        feature.onRegister();
        assertEquals(1, input.listeners.size());
    }

    @Test
    void opensMenuOnTheConfiguredPressOnly() {
        TestMenus menus = new TestMenus();
        KeyBindFeature feature = new KeyBindFeature(new TestInput(), menus);

        assertFalse(feature.handleKey(GLFW.GLFW_KEY_0, GLFW.GLFW_RELEASE, false));
        assertTrue(feature.handleKey(GLFW.GLFW_KEY_0, GLFW.GLFW_PRESS, false));
        assertEquals(1, menus.opened);
        assertFalse(feature.handleKey(GLFW.GLFW_KEY_1, GLFW.GLFW_PRESS, false));
        assertFalse(feature.handleKey(GLFW.GLFW_KEY_0, GLFW.GLFW_PRESS, true));
        assertEquals(1, menus.opened);
    }

    private static final class TestInput implements KeyInputService {
        private final CopyOnWriteArrayList<KeyInputListener> listeners =
            new CopyOnWriteArrayList<>();

        @Override
        public void addListener(KeyInputListener listener) {
            listeners.add(listener);
        }

        @Override
        public void removeListener(KeyInputListener listener) {
            listeners.remove(listener);
        }

        @Override
        public boolean dispatch(int key, int action) {
            return false;
        }
    }

    private static final class TestMenus implements MenuService {
        private int opened;

        @Override
        public boolean openMenu() {
            opened++;
            return true;
        }
    }
}
