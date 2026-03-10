/**
 * Default {@link Holo.Project.api.mainmenu.MainMenuService} implementation.
 */
package Holo.Project.mainmenu.service;

import Holo.Project.api.event.EventBus;
import Holo.Project.api.event.events.MainMenuEvent;
import Holo.Project.api.mainmenu.MainMenuService;
import Holo.Project.api.service.ServiceRegistry;
import Holo.Project.mainmenu.screen.HoloMainMenuScreen;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class MainMenuServiceImpl implements MainMenuService {

    private static final Logger LOGGER = LoggerFactory.getLogger("HoloMainMenu");

    private final ServiceRegistry services;
    private final EventBus eventBus;

    private boolean mainMenuEnabled = true;
    private boolean loadingScreenEnabled = true;

    public MainMenuServiceImpl(
        @NotNull ServiceRegistry services,
        @NotNull EventBus eventBus
    ) {
        this.services = services;
        this.eventBus = eventBus;
    }

    @Override
    public boolean isEnabled() {
        return mainMenuEnabled;
    }

    @Override
    public void setEnabled(boolean enabled) {
        mainMenuEnabled = enabled;
        LOGGER.debug("Main menu enabled: {}", enabled);
    }

    @Override
    public boolean openMainMenu() {
        MinecraftClient client = MinecraftClient.getInstance();
        Screen screen = createHoloMainMenuScreen();

        if (screen == null) {
            LOGGER.warn("Failed to create main menu screen, falling back to vanilla");
            return false;
        }

        client.setScreen(screen);
        eventBus.publish(MainMenuEvent.Opened.INSTANCE);
        LOGGER.debug("Holo main menu opened");
        return true;
    }

    @Nullable
    private Screen createHoloMainMenuScreen() {
        if (!mainMenuEnabled) {
            return null;
        }

        try {
            return new HoloMainMenuScreen(services, eventBus);
        } catch (Exception e) {
            LOGGER.error("Failed to create HoloMainMenuScreen", e);
            return null;
        }
    }

    @Override
    public boolean isLoadingScreenEnabled() {
        return loadingScreenEnabled;
    }

    @Override
    public void setLoadingScreenEnabled(boolean enabled) {
        loadingScreenEnabled = enabled;
        LOGGER.debug("Loading screen enabled: {}", enabled);
    }
}
