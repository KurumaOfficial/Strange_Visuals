package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.client.ClientBranding;
import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.ClientTheme.TintedPanel;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.IntSetting;
import dev.kuruma.api.setting.SelectOption;
import dev.kuruma.api.style.StyleService;
import java.util.List;
import java.util.function.Consumer;
import org.junit.jupiter.api.Test;

/** The eighth style's corner rounding and glass tints in the theme (ADR-0217). */
class ThemeStyle8SurfacesTest {

    @Test
    void defaultsAndRangeAreTheReferenceOnes() {
        ThemeFeature theme = new ThemeFeature();
        IntSetting corners = (IntSetting) theme.setting("cornerrounding").orElseThrow();

        assertEquals(ClientTheme.CORNER_LEVEL_DEFAULT, theme.cornerLevel());
        assertEquals(5, corners.get());
        assertEquals(0, corners.min());
        assertEquals(10, corners.max());
        for (TintedPanel panel : TintedPanel.values()) {
            assertTrue(theme.tintsPanel(panel), panel.name());
        }
        corners.set(0);
        assertEquals(0, theme.cornerLevel());
        corners.set(10);
        assertEquals(10, theme.cornerLevel());
    }

    @Test
    void eachSwitchTurnsOffOnlyItsPanel() {
        ThemeFeature theme = new ThemeFeature();
        String[] ids = {"tintwatermark", "tinthotbar", "tintpotions", "tintkeybinds"};
        TintedPanel[] panels = TintedPanel.values();
        for (int i = 0; i < ids.length; i++) {
            ((BooleanSetting) theme.setting(ids[i]).orElseThrow()).set(false);
            for (int j = 0; j < panels.length; j++) {
                assertEquals(j > i, theme.tintsPanel(panels[j]), ids[i] + " " + panels[j]);
            }
        }
    }

    @Test
    void showsWhileAnEighthStyleSurfaceIsInUse() {
        ThemeFeature theme = new ThemeFeature();
        Styles styles = new Styles();
        TestServices services = new TestServices();
        services.put(StyleService.class, styles);
        services.put(ClientBranding.class, new Branding());
        theme.onInstalled(services);
        var group = theme.setting("style8surfaces").orElseThrow();

        assertFalse(group.isVisible());
        styles.gui = "style3";
        assertTrue(group.isVisible());
        styles.gui = "style1";
        styles.hud = "style8";
        assertTrue(group.isVisible());
        styles.hud = "style8_classic";
        assertTrue(group.isVisible());
        styles.hud = "style2";
        assertFalse(group.isVisible());
    }

    private static final class Styles implements StyleService {
        String gui = "style1";
        String hud = "style1";

        @Override
        public List<String> availableGuiThemes() {
            return List.of();
        }

        @Override
        public List<String> availableHudThemes() {
            return List.of();
        }

        @Override
        public List<SelectOption> guiThemeOptions() {
            return List.of();
        }

        @Override
        public List<SelectOption> hudThemeOptions() {
            return List.of();
        }

        @Override
        public String activeGuiTheme() {
            return gui;
        }

        @Override
        public String activeHudTheme() {
            return hud;
        }

        @Override
        public String defaultGuiTheme() {
            return "style1";
        }

        @Override
        public String defaultHudTheme() {
            return "style1";
        }

        @Override
        public boolean setActiveGuiTheme(String themeId) {
            gui = themeId;
            return true;
        }

        @Override
        public boolean setActiveHudTheme(String themeId) {
            hud = themeId;
            return true;
        }

        @Override
        public void addGuiListener(Consumer<String> listener) {
        }

        @Override
        public void removeGuiListener(Consumer<String> listener) {
        }

        @Override
        public void addHudListener(Consumer<String> listener) {
        }

        @Override
        public void removeHudListener(Consumer<String> listener) {
        }
    }

    private static final class Branding implements ClientBranding {
        @Override
        public String name() {
            return "Kuruma";
        }

        @Override
        public String selectedId() {
            return ClientBranding.DEFAULT_ID;
        }

        @Override
        public List<SelectOption> options() {
            return List.of();
        }

        @Override
        public void select(String id) {
        }
    }
}
