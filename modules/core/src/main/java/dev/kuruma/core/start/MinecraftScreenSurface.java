package dev.kuruma.core.start;

import dev.kuruma.api.localization.LocalizationService;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ConfirmScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.network.chat.Component;

/** The start screen host's view of the game: Minecraft's screen and connection. */
public final class MinecraftScreenSurface implements StartScreenHost.ScreenSurface {

    private final Supplier<LocalizationService> lang;

    public MinecraftScreenSurface(Supplier<LocalizationService> lang) {
        this.lang = lang;
    }

    @Override
    public void show(Screen screen) {
        Minecraft.getInstance().setScreen(screen);
    }

    @Override
    public void showTitle() {
        Minecraft.getInstance().setScreen(new TitleScreen());
    }

    /** As vanilla's leave button: an unsent chat report is offered first, then the world is left. */
    @Override
    public void leave(Screen from) {
        Minecraft minecraft = Minecraft.getInstance();
        minecraft.getReportingContext().draftReportHandled(minecraft, from,
            () -> minecraft.disconnectFromWorld(ClientLevel.DEFAULT_QUIT_MESSAGE), true);
    }

    @Override
    public void confirmLeave(Screen from, Runnable leave) {
        Minecraft minecraft = Minecraft.getInstance();
        minecraft.setScreen(new ConfirmScreen(yes -> {
            if (yes) {
                leave.run();
            } else {
                minecraft.setScreen(from);
            }
        }, Component.literal(lang.get().get("startscreen.leave.question")), Component.empty()));
    }
}
