package dev.kuruma.core.style;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.gui.GuiTheme;
import dev.kuruma.api.gui.GuiThemeContext;
import java.util.List;
import net.minecraft.client.gui.screens.Screen;
import org.junit.jupiter.api.Test;

class GuiThemeRegistryImplTest {

    private static GuiTheme theme(String id) {
        return new GuiTheme() {
            @Override
            public String id() {
                return id;
            }

            @Override
            public String nameKey() {
                return "gui.theme." + id + ".name";
            }

            @Override
            public String descriptionKey() {
                return "gui.theme." + id + ".desc";
            }

            @Override
            public dev.kuruma.api.gui.GuiOverlayRenderer overlays() {
                return null;
            }

            public Screen createScreen(GuiThemeContext context) {
                return null;
            }
        };
    }

    private final GuiThemeRegistryImpl registry = new GuiThemeRegistryImpl();

    @Test
    void themesKeepRegistrationOrder() {
        GuiTheme first = theme("first");
        GuiTheme second = theme("second");

        registry.register(first);
        registry.register(second);

        assertEquals(List.of(first, second), registry.themes());
        assertSame(first, registry.require("first"));
        assertEquals(2, registry.size());
        assertTrue(registry.find("second").isPresent());
        assertFalse(registry.find("ghost").isPresent());
    }

    @Test
    void duplicateIdsAreRejected() {
        registry.register(theme("same"));

        assertThrows(IllegalArgumentException.class, () -> registry.register(theme("same")));
    }

    @Test
    void malformedIdsAreRejected() {
        assertThrows(IllegalArgumentException.class, () -> registry.register(theme("NotValid")));
    }

    @Test
    void registrationEndsAtFreeze() {
        registry.freeze();

        assertThrows(IllegalStateException.class, () -> registry.register(theme("late")));
    }

    @Test
    void anUnknownIdIsRejectedByRequire() {
        assertThrows(IllegalArgumentException.class, () -> registry.require("ghost"));
    }

    @Test
    void aRegistryOfABuildKeepsOnlyTheThemesItOffers() {
        GuiThemeRegistryImpl restricted = new GuiThemeRegistryImpl(StyleFilter.only(List.of("style2")));
        GuiTheme kept = theme("style2");
        restricted.register(theme("style1"));
        restricted.register(kept);
        restricted.register(theme("style2_new"));
        restricted.register(theme("style3"));

        assertEquals(2, restricted.size());
        assertTrue(restricted.find("style1").isEmpty());
        assertSame(kept, restricted.require("style2"));
        assertThrows(IllegalArgumentException.class, () -> restricted.require("style3"));
        assertEquals(List.of("style2", "style2_new"), restricted.themes().stream().map(GuiTheme::id).toList());
    }
}
