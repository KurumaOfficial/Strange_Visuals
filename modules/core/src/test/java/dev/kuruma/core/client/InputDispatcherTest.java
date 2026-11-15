package dev.kuruma.core.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.client.MenuService;
import dev.kuruma.api.setting.KeyBindSetting;
import dev.kuruma.core.service.DefaultServiceRegistry;
import org.junit.jupiter.api.Test;
import org.lwjgl.glfw.GLFW;

class InputDispatcherTest {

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

    private final DefaultServiceRegistry services = new DefaultServiceRegistry();
    private final InputDispatcher dispatcher = new InputDispatcher(services);

    @Test
    void theMenuKeyOpensAndClosesTheMenu() {
        ProbeMenu menu = new ProbeMenu();
        services.register(MenuService.class, menu);

        assertTrue(dispatcher.pressed(menuKey()));
        assertEquals(1, menu.opens);
        assertTrue(menu.isOpen());

        assertTrue(dispatcher.pressed(menuKey()));
        assertEquals(1, menu.closes);
        assertFalse(menu.isOpen());
    }

    @Test
    void otherKeysAreLeftToVanilla() {
        ProbeMenu menu = new ProbeMenu();
        services.register(MenuService.class, menu);

        assertFalse(dispatcher.pressed(menuKey() + 1));
        assertFalse(dispatcher.pressed(KeyBindSetting.UNBOUND));
        assertEquals(0, menu.opens + menu.closes);
    }

    @Test
    void withoutAMenuSurfaceThePressIsNotConsumed() {
        assertFalse(dispatcher.pressed(menuKey()));
        assertFalse(dispatcher.pressed(menuKey()));
    }

    private static int menuKey() {
        return GLFW.GLFW_KEY_0;
    }
}
