package dev.kuruma.menu.screens.style2;

import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.runtime.KurumaRuntime;
import dev.kuruma.api.start.StartScreenContext;
import dev.kuruma.api.start.StartScreenStyle;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;

/**
 * Style 2's start screens (ADR-0232): its main menu with the devlog and the games, the loading
 * screen, and the night panorama behind every menu outside a world. The reference has no pause menu
 * or leave question of its own - its pause additions are the cosmetics the client's pause menu
 * already has - so vanilla's are kept.
 */
public final class Style2StartScreens implements StartScreenStyle {

    @Override
    public String id() {
        return Style2TitleScreen.STYLE;
    }

    @Override
    public String nameKey() {
        return "style.start.style2.name";
    }

    @Override
    public Screen titleScreen(StartScreenContext context) {
        return new Style2TitleScreen(context);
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
    public boolean paintsBackdrop(Screen screen) {
        return Style2Backdrop.claims(screen);
    }

    @Override
    public void renderPanorama(GuiGraphics graphics, Screen screen, int width, int height, float partialTick) {
        Style2Backdrop.panorama(graphics, width, height);
    }

    @Override
    public void renderDarkening(GuiGraphics graphics, Screen screen, int x, int y, int width, int height) {
        Style2Backdrop.darkening(graphics, x, y, width, height);
    }

    @Override
    public boolean paintsLoading() {
        return true;
    }

    @Override
    public void renderLoading(GuiGraphics graphics, int width, int height, float progress, long millis, float alpha,
                              float backgroundAlpha, boolean reloading) {
        LocalizationService lang = KurumaRuntime.services().require(LocalizationService.class);
        Style2Loading.render(graphics, width, height, progress, millis, alpha, backgroundAlpha, reloading,
            lang.get(reloading ? "startscreen.style2.loading.reloading" : "startscreen.style2.loading.game"));
    }
}
