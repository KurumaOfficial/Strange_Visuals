package dev.kuruma.hooks;

import dev.kuruma.api.start.StartScreens;
import dev.kuruma.hooks.mixin.ScreenAccessor;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;

/**
 * The backdrop of a menu the chosen start screen style claims (ADR-0232): its panorama, vanilla's blur over it
 * unless the style turns that off, its darkening. The two mixins that replace a screen's background ask it, so the
 * order of the three steps is written once.
 */
public final class StartBackdrop {

    private StartBackdrop() {
    }

    /**
     * Paints the backdrop of {@code screen} when the chosen style claims it.
     *
     * @return whether the style painted it; when not, the screen paints its own background as vanilla does
     */
    public static boolean paint(Screen screen, GuiGraphics graphics, float partialTick) {
        StartScreens start = RuntimeBridge.startScreens();
        if (start == null || !start.paintsBackdrop(screen)) {
            return false;
        }
        start.renderPanorama(graphics, screen, screen.width, screen.height, partialTick);
        if (start.blursBackdrop(screen)) {
            ((ScreenAccessor) screen).kuruma$renderBlurredBackground(graphics);
        }
        start.renderDarkening(graphics, screen, 0, 0, screen.width, screen.height);
        return true;
    }
}
