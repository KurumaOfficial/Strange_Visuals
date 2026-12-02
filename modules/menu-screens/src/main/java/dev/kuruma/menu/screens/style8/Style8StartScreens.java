package dev.kuruma.menu.screens.style8;

import dev.kuruma.api.start.StartScreenContext;
import dev.kuruma.api.setting.SelectOption;
import dev.kuruma.api.start.StartScreenStyle;
import dev.kuruma.api.start.StartStatus;
import java.util.List;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.ConnectScreen;
import net.minecraft.client.gui.screens.LevelLoadingScreen;
import net.minecraft.client.gui.screens.ProgressScreen;
import net.minecraft.client.gui.screens.Screen;

/**
 * Style 8's start screens (ADR-0220, ADR-0289, ADR-0292): its main menu on a shader background, the same background
 * (the player's choice: a shader, their own picture, the game's panorama) behind every menu outside a world
 * and the connection and loading screens in its look, dark glass over a world for the pause menu and the
 * settings. Its pause menu is vanilla's with the feedback and bug report buttons taken out (a hook in the
 * pause screen, which asks which style is chosen), and it has no leave question of its own, so vanilla's is kept.
 * The server list is its own grid of cards ({@link Style8ServerListScreen}).
 */
public final class Style8StartScreens implements StartScreenStyle {

    @Override
    public String id() {
        return Style8TitleScreen.STYLE;
    }

    @Override
    public String nameKey() {
        return "style.start.style8.name";
    }

    @Override
    public Screen titleScreen(StartScreenContext context) {
        return new Style8TitleScreen(context);
    }

    @Override
    public Screen pauseScreen(StartScreenContext context) {
        return null;
    }

    @Override
    public Screen leaveScreen(StartScreenContext context, Screen back, Runnable leave) {
        return null;
    }

    @Override
    public Screen serverListScreen(StartScreenContext context, Screen vanilla) {
        return new Style8ServerListScreen(context, vanilla);
    }

    // ---- backdrop, status screens, background choice (ADR-0289) ----

    /** The screen whose backdrop is being painted: set by the claim, which the hooks ask just before painting. */
    private Screen painting;

    @Override
    public boolean paintsBackdrop(Screen screen) {
        painting = screen;
        return Style8Backdrop.claims(screen);
    }

    @Override
    public boolean blursBackdrop(Screen screen) {
        return false;
    }

    @Override
    public void renderPanorama(GuiGraphics graphics, int width, int height, float partialTick) {
        if (painting == null || !Style8Backdrop.isInWorldGlass(painting) || net.minecraft.client.Minecraft.getInstance().level == null) {
            Style8Backdrop.picture(graphics, width, height, 1.0F);
        }
    }

    @Override
    public void renderDarkening(GuiGraphics graphics, int x, int y, int width, int height) {
        if (net.minecraft.client.Minecraft.getInstance().level != null && painting != null
            && Style8Backdrop.isInWorldGlass(painting)) {
            Style8Backdrop.glass(graphics, x, y, width, height);
        } else {
            Style8Backdrop.veil(graphics, x, y, width, height, painting != null && paintsStatus(painting));
        }
    }

    @Override
    public boolean paintsStatus(Screen screen) {
        return screen instanceof ConnectScreen || screen instanceof ProgressScreen || screen instanceof LevelLoadingScreen;
    }

    @Override
    public void renderStatus(GuiGraphics graphics, int width, int height, StartStatus status, float partialTick) {
        Style8Status.render(graphics, width, height, status);
    }

    @Override
    public List<SelectOption> backgroundOptions() {
        return Style8Backdrop.options();
    }

    @Override
    public String defaultBackground() {
        return Style8Backdrop.DEFAULT;
    }
}
