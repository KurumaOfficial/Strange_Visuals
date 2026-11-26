package dev.kuruma.core.client;

import dev.kuruma.api.client.MenuService;
import dev.kuruma.api.gui.GuiTheme;
import dev.kuruma.api.gui.GuiThemeContext;
import dev.kuruma.api.style.StyleSelection;
import java.util.Objects;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Opens and closes the screen of the active GUI theme.
 *
 * <p>The screen is created per open and is never reused. A theme failure is contained: the menu
 * stays closed and the error is logged, instead of leaving the client on a half-built screen.
 */
public final class MenuServiceImpl implements MenuService {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/menu");

    private final MenuSurface surface;
    private final StyleSelection<GuiTheme> themes;
    private final GuiThemeContext context;
    private Screen opened;
    private boolean missingReported;

    public MenuServiceImpl(StyleSelection<GuiTheme> themes, GuiThemeContext context) {
        this(new MinecraftMenuSurface(), themes, context);
    }

    MenuServiceImpl(MenuSurface surface, StyleSelection<GuiTheme> themes, GuiThemeContext context) {
        this.surface = Objects.requireNonNull(surface, "surface");
        this.themes = Objects.requireNonNull(themes, "themes");
        this.context = Objects.requireNonNull(context, "context");
    }

    @Override
    public boolean isOpen() {
        return opened != null && surface.current() == opened;
    }

    @Override
    public void open() {
        if (isOpen()) {
            return;
        }
        GuiTheme theme = themes.active().orElse(null);
        if (theme == null) {
            if (!missingReported) {
                missingReported = true;
                LOGGER.error("No GUI theme is installed; the menu stays closed");
            }
            return;
        }
        Screen screen;
        try {
            screen = theme.createScreen(context);
        } catch (RuntimeException e) {
            LOGGER.error("GUI theme '{}' failed to create its screen", theme.id(), e);
            return;
        }
        if (screen == null) {
            LOGGER.error("GUI theme '{}' returned no screen", theme.id());
            return;
        }
        try {
            surface.show(screen);
        } catch (RuntimeException e) {
            LOGGER.error("Could not show the screen of GUI theme '{}'", theme.id(), e);
            return;
        }
        opened = screen;
    }

    @Override
    public void close() {
        if (opened == null) {
            return;
        }
        if (surface.current() == opened) {
            try {
                surface.show(null);
            } catch (RuntimeException e) {
                LOGGER.error("Could not close the menu", e);
            }
        }
        opened = null;
    }

    @Override
    public boolean hasKeysScreen() {
        return themes.active().map(GuiTheme::supportsKeysScreen).orElse(false);
    }

    @Override
    public Screen keysScreen(Screen parent) {
        GuiTheme theme = themes.active().orElse(null);
        if (theme == null || !theme.supportsKeysScreen()) {
            return null;
        }
        try {
            return theme.createKeysScreen(context, parent);
        } catch (RuntimeException e) {
            LOGGER.error("GUI theme '{}' failed to create its key manager", theme.id(), e);
            return null;
        }
    }

    @Override
    public String activeThemeId() {
        return themes.active().map(GuiTheme::id).orElse("");
    }

    /** How the menu reaches the game screen stack; a test supplies its own. */
    interface MenuSurface {

        void show(Screen screen);

        Screen current();
    }

    private static final class MinecraftMenuSurface implements MenuSurface {

        @Override
        public void show(Screen screen) {
            Minecraft.getInstance().setScreen(screen);
        }

        @Override
        public Screen current() {
            return Minecraft.getInstance().screen;
        }
    }
}
