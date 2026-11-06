package dev.kuruma.core.gui;

import dev.kuruma.api.gui.GuiTheme;
import dev.kuruma.api.gui.GuiThemeContext;
import net.minecraft.client.gui.screens.Screen;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class GuiThemeRegistryImplTest {
    @Test
    void registersThemesInOrder() {
        GuiThemeRegistryImpl registry = new GuiThemeRegistryImpl();

        registry.register(new TestTheme("first"));
        registry.register(new TestTheme("second"));

        assertEquals(2, registry.size());
        assertEquals("first", registry.themes().get(0).id());
        assertEquals("second", registry.themes().get(1).id());
    }

    @Test
    void rejectsBlankAndDuplicateIds() {
        GuiThemeRegistryImpl registry = new GuiThemeRegistryImpl();
        registry.register(new TestTheme("theme"));

        assertThrows(IllegalArgumentException.class, () -> registry.register(new TestTheme("")));
        assertThrows(IllegalArgumentException.class, () -> registry.register(new TestTheme("theme")));
    }

    private record TestTheme(String id) implements GuiTheme {
        @Override
        public String nameKey() {
            return "test.theme";
        }

        @Override
        public Screen createScreen(GuiThemeContext context) {
            return null;
        }
    }
}
