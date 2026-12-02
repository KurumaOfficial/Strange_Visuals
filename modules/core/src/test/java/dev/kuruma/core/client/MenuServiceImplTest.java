package dev.kuruma.core.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.gui.GuiTheme;
import dev.kuruma.api.gui.GuiThemeContext;
import dev.kuruma.api.gui.GuiThemeRegistry;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.style.StyleService;
import dev.kuruma.core.style.StyleSlot;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import org.junit.jupiter.api.Test;

/**
 * Tests the failure paths of the menu. The success path needs a real {@code Screen}, whose
 * constructor reads the live {@code Minecraft} instance, so it is verified in the game.
 */
class MenuServiceImplTest {

    private static final class Surface implements MenuServiceImpl.MenuSurface {
        private Screen current;
        private int shows;

        @Override
        public void show(Screen screen) {
            current = screen;
            shows++;
        }

        @Override
        public Screen current() {
            return current;
        }
    }

    private static final class FakeTheme implements GuiTheme {
        private int created;
        private RuntimeException failure;

        @Override
        public String id() {
            return "test_theme";
        }

        @Override
        public String nameKey() {
            return "gui.test.name";
        }

        @Override
        public String descriptionKey() {
            return "gui.test.desc";
        }

        @Override
        public dev.kuruma.api.gui.GuiOverlayRenderer overlays() {
            return null;
        }

        public Screen createScreen(GuiThemeContext context) {
            created++;
            if (failure != null) {
                throw failure;
            }
            return null;
        }
    }

    private static GuiThemeContext context() {
        return new GuiThemeContext() {
            @Override
            public dev.kuruma.api.service.ServiceRegistry services() {
                return null;
            }

            @Override
            public dev.kuruma.api.client.Sounds sounds() {
                return new dev.kuruma.api.client.Sounds() {
                    @Override
                    public void play(String name, float volume, float pitch) {
                    }

                    @Override
                    public void playFlat(String event, net.minecraft.sounds.SoundSource category, float volume, float pitch) {
                    }

                    @Override
                    public Loop loop(String event, net.minecraft.sounds.SoundSource category, float volume) {
                        return null;
                    }

                    @Override
                    public void playWav(String name, float volumePercent) {
                    }

                    @Override
                    public void playWavFile(java.nio.file.Path file, float volumePercent) {
                    }
                };
            }

            @Override
            public Minecraft client() {
                return null;
            }

            @Override
            public FeatureCatalog features() {
                return null;
            }

            @Override
            public LocalizationService localization() {
                return null;
            }

            @Override
            public StyleService styles() {
                return null;
            }

            @Override
            public dev.kuruma.api.client.ClientTheme theme() {
                return new DefaultTheme();
            }

            @Override
            public GuiThemeRegistry themes() {
                return null;
            }

            @Override
            public int screenWidth() {
                return 0;
            }

            @Override
            public int screenHeight() {
                return 0;
            }

            @Override
            public double guiScale() {
                return 0.0;
            }
        };
    }

    private static StyleSlot<GuiTheme> slotWith(GuiTheme theme) {
        StyleSlot<GuiTheme> slot = new StyleSlot<>("gui", "test_theme");
        if (theme != null) {
            slot.register(theme);
        }
        slot.freeze();
        return slot;
    }

    @Test
    void aThemeThatThrowsDoesNotShowAnything() {
        Surface surface = new Surface();
        FakeTheme theme = new FakeTheme();
        theme.failure = new IllegalStateException("broken theme");
        MenuServiceImpl menu = new MenuServiceImpl(surface, slotWith(theme), context());

        menu.open();

        assertFalse(menu.isOpen());
        assertNull(surface.current);
        assertEquals(1, theme.created);
    }

    @Test
    void aThemeWithoutAScreenDoesNotShowAnything() {
        Surface surface = new Surface();
        FakeTheme theme = new FakeTheme();
        MenuServiceImpl menu = new MenuServiceImpl(surface, slotWith(theme), context());

        menu.open();

        assertFalse(menu.isOpen());
        assertNull(surface.current);
        assertEquals(0, surface.shows);
    }

    @Test
    void withoutAThemeNothingOpens() {
        Surface surface = new Surface();
        MenuServiceImpl menu = new MenuServiceImpl(surface, slotWith(null), context());

        menu.open();

        assertFalse(menu.isOpen());
        assertNull(surface.current);
        assertEquals("", menu.activeThemeId());
    }

    @Test
    void closingWhenNothingIsOpenIsHarmless() {
        Surface surface = new Surface();
        MenuServiceImpl menu = new MenuServiceImpl(surface, slotWith(null), context());

        menu.close();
        menu.close();

        assertEquals(0, surface.shows);
    }

    @Test
    void theActiveThemeIdComesFromTheStyleSlot() {
        Surface surface = new Surface();
        MenuServiceImpl menu = new MenuServiceImpl(surface, slotWith(new FakeTheme()), context());

        assertEquals("test_theme", menu.activeThemeId());
        assertEquals(0, surface.shows);
    }
}
