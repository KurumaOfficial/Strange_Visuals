package dev.kuruma.core.style;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.gui.GuiTheme;
import dev.kuruma.api.gui.GuiThemeContext;
import dev.kuruma.api.hud.HudElementType;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.HudStyle;
import dev.kuruma.api.hud.HudView;
import net.minecraft.client.gui.GuiGraphics;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.screens.Screen;
import org.junit.jupiter.api.Test;

class StyleServiceImplTest {

    private static GuiTheme guiTheme(String id) {
        return new GuiTheme() {
            @Override
            public String id() {
                return id;
            }

            @Override
            public String nameKey() {
                return "gui." + id;
            }

            @Override
            public String descriptionKey() {
                return "gui." + id + ".desc";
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

    private static HudStyle hudStyle(String id) {
        return new HudStyle() {
            @Override
            public String id() {
                return id;
            }

            @Override
            public String nameKey() {
                return "hud." + id;
            }

            @Override
            public <V extends HudView> HudRenderer<V> renderer(HudElementType<V> type) {
                return null;
            }

            @Override
            public void drawGuide(GuiGraphics graphics, float x, float y, float width, float height) {
            }
        };
    }

    private final StyleSlot<GuiTheme> gui = new StyleSlot<>("gui", "default_theme");
    private final StyleSlot<HudStyle> hud = new StyleSlot<>("hud", "default_hud");

    private StyleServiceImpl service() {
        gui.register(guiTheme("default_theme"));
        gui.register(guiTheme("other_theme"));
        hud.register(hudStyle("hud_one"));
        gui.freeze();
        hud.freeze();
        return new StyleServiceImpl(gui, hud, "default_theme", "default_hud");
    }

    @Test
    void thePreferredThemeIsActiveByDefault() {
        StyleServiceImpl service = service();

        assertEquals(List.of("default_theme", "other_theme"), service.availableGuiThemes());
        assertEquals("default_theme", service.activeGuiTheme());
        assertEquals("default_theme", service.defaultGuiTheme());
        assertEquals(List.of("hud_one"), service.availableHudThemes());
        assertEquals("hud_one", service.activeHudTheme(), "a missing preferred style falls back to the first");
        assertEquals("default_hud", service.defaultHudTheme());
    }

    @Test
    void selectingAThemeNotifiesAndChangesTheActiveId() {
        StyleServiceImpl service = service();
        List<String> heard = new ArrayList<>();
        service.addGuiListener(heard::add);

        assertTrue(service.setActiveGuiTheme("other_theme"));

        assertEquals("other_theme", service.activeGuiTheme());
        assertEquals(List.of("other_theme"), heard);
    }

    @Test
    void anUnknownThemeIsRejectedAndChangesNothing() {
        StyleServiceImpl service = service();
        service.setActiveGuiTheme("other_theme");

        assertFalse(service.setActiveGuiTheme("ghost"));

        assertEquals("other_theme", service.activeGuiTheme());
    }

    @Test
    void removingTheGuiListenerStopsNotifications() {
        StyleServiceImpl service = service();
        List<String> heard = new ArrayList<>();
        java.util.function.Consumer<String> listener = heard::add;
        service.addGuiListener(listener);
        service.removeGuiListener(listener);

        service.setActiveGuiTheme("other_theme");

        assertTrue(heard.isEmpty());
    }

    @Test
    void hudListenersWorkTheSameWay() {
        StyleServiceImpl service = service();
        List<String> heard = new ArrayList<>();
        service.addHudListener(heard::add);

        assertFalse(service.setActiveHudTheme("ghost"));
        assertEquals("hud_one", service.activeHudTheme());

        assertEquals(List.of(), heard);
    }
}
