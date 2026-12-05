package dev.kuruma.hooks.gui;

import dev.kuruma.api.runtime.KurumaRuntime;
import net.minecraft.client.Minecraft;

/**
 * Opens a menu by itself for screenshot runs on a window that never has focus (ADR-0476): the property
 * {@code kuruma.qa.screen} ({@code -Pqa=...} of the dev run) is {@code pause}, {@code wardrobe} or
 * {@code wardrobe:<item id>} (the wardrobe with that item's settings open, so the doll wears it). It acts once, three
 * seconds into the first world; without the property it is a null check a tick.
 */
public final class QaScreens {

    private static final String SCREEN = System.getProperty("kuruma.qa.screen");
    private static final int WAIT_TICKS = 60;

    private static int ticks;
    private static boolean done;

    private QaScreens() {}

    public static void tick() {
        if (SCREEN == null || done) {
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player == null || minecraft.level == null || !KurumaRuntime.isReady() || ++ticks < WAIT_TICKS) {
            return;
        }
        done = true;
        minecraft.pauseGame(false);
        if (SCREEN.startsWith("wardrobe")) {
            var wardrobe = new WardrobeScreen(minecraft.screen, KurumaRuntime.services());
            int colon = SCREEN.indexOf(':');
            if (colon > 0) {
                wardrobe.openItem(SCREEN.substring(colon + 1));
            }
            minecraft.setScreen(wardrobe);
        }
    }
}
