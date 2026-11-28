package dev.kuruma.menu.screens.style2;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.GenericMessageScreen;
import net.minecraft.client.gui.screens.ProgressScreen;
import net.minecraft.client.gui.screens.LevelLoadingScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.CubeMap;
import net.minecraft.client.renderer.PanoramaRenderer;
import net.minecraft.client.renderer.texture.CubeMapTexture;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The backdrop style 2 puts behind its menus (ADR-0232): the slowly turning night panorama, vanilla's blur
 * over it, and a dark veil with a vignette. The reference claims every screen while no world is
 * loaded, and the screens that stand in front of a world that is being loaded; the rest keep
 * vanilla's backdrop. Render thread only.
 */
final class Style2Backdrop {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/start");
    private static final Identifier FACES = Identifier.fromNamespaceAndPath("kuruma",
        "textures/start/style2/panorama/panorama");
    private static final int TOP = rgba(4, 7, 11, 72);
    private static final int BOTTOM = rgba(1, 2, 4, 142);
    private static final int FALLBACK_TOP = 0xFF05080E;
    private static final int FALLBACK_BOTTOM = 0xFF0D131B;

    private static PanoramaRenderer panorama;
    private static boolean failed;

    private Style2Backdrop() {
    }

    /** Whether the backdrop belongs behind {@code screen}. */
    static boolean claims(Screen screen) {
        return Minecraft.getInstance().level == null || screen instanceof LevelLoadingScreen
            || screen instanceof ProgressScreen || screen instanceof GenericMessageScreen;
    }

    static void panorama(GuiGraphics graphics, int width, int height) {
        if (width <= 0 || height <= 0) {
            return;
        }
        // Not while the game is still reloading its resources (its loading overlay is up): the faces are not readable yet.
        if (panorama == null && !failed && Minecraft.getInstance().getOverlay() == null) {
            try {
                // Registered here and loaded at once: the game registers its own only before the first reload.
                Minecraft.getInstance().getTextureManager().registerAndLoad(FACES, new CubeMapTexture(FACES));
                panorama = new PanoramaRenderer(new CubeMap(FACES));
            } catch (RuntimeException e) {
                failed = true;
                LOGGER.error("The style 2 panorama cannot be loaded; a plain backdrop is drawn", e);
            }
        }
        if (panorama == null) {
            graphics.fillGradient(0, 0, width, height, FALLBACK_TOP, FALLBACK_BOTTOM);
            return;
        }
        panorama.render(graphics, width, height, true);
    }

    /**
     * The veil: a vertical gradient from (4, 7, 11) at 72 to (1, 2, 4) at 142 of 255, then a vignette,
     * rows and columns one GUI pixel each, whose alpha steps down by 2 a row from the top and bottom
     * edges and by 1 a column from the sides.
     */
    static void darkening(GuiGraphics graphics, int x, int y, int width, int height) {
        if (width <= 0 || height <= 0) {
            return;
        }
        graphics.fillGradient(x, y, x + width, y + height, TOP, BOTTOM);
        int vertical = vignetteRows(height);
        int horizontal = vignetteColumns(width);
        for (int i = 0; i < vertical; i++) {
            int color = rgba(0, 0, 0, (vertical - i) * 2);
            graphics.fill(x, y + i, x + width, y + i + 1, color);
            graphics.fill(x, y + height - i - 1, x + width, y + height - i, color);
        }
        for (int i = 0; i < horizontal; i++) {
            int color = rgba(0, 0, 0, horizontal - i);
            graphics.fill(x + i, y, x + i + 1, y + height, color);
            graphics.fill(x + width - i - 1, y, x + width - i, y + height, color);
        }
    }

    /** How many rows the vignette covers at each of the top and bottom edges. */
    static int vignetteRows(int height) {
        return Math.min(96, Math.max(18, height / 8));
    }

    /** How many columns the vignette covers at each side. */
    static int vignetteColumns(int width) {
        return Math.min(128, Math.max(24, width / 8));
    }

    static int rgba(int r, int g, int b, int a) {
        return (Math.max(0, Math.min(255, a)) & 0xFF) << 24 | (Math.max(0, Math.min(255, r)) & 0xFF) << 16
            | (Math.max(0, Math.min(255, g)) & 0xFF) << 8 | Math.max(0, Math.min(255, b)) & 0xFF;
    }
}
