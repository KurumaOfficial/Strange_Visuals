package dev.kuruma.render.hud;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.Palette;
import dev.kuruma.render.Argb;
import dev.kuruma.render.Draw;
import dev.kuruma.render.Style5HudPanel;
import dev.kuruma.render.Style7Look;
import dev.kuruma.render.SurfaceLook;
import net.minecraft.client.gui.GuiGraphics;

/**
 * A rounded HUD panel in a layout's design: style 5's glowing panel, style 7's blurred glass, style 1's
 * frosted box, or the design's own surface and outline. The cards that keep one look in every layout
 * (the island, the player badge) draw their body with it.
 */
final class DesignPanel {

    private DesignPanel() {
    }

    /** Draws the panel; every colour is multiplied by {@code opacity}. */
    static void draw(GuiGraphics graphics, SurfaceLook design, ClientTheme theme, Palette palette, float x, float y,
                     float width, float height, float radius, float opacity) {
        int fill = palette.rect();
        if (design == SurfaceLook.STYLE5) {
            Style5HudPanel.panel(graphics, theme.style5HudVariant(), x, y, width, height, radius, radius, radius, radius,
                fill & 0xFFFFFF, design.accent(theme) & 0xFFFFFF, opacity);
        } else if (design == SurfaceLook.STYLE7) {
            Style7Look.blurred(graphics, x, y, width, height, radius, radius, radius, radius, Argb.fade(fill, opacity), 0,
                0, true);
        } else if (design == SurfaceLook.STYLE1) {
            Draw.frosted(graphics, x, y, width, height, radius, Argb.fade(fill, opacity));
            Draw.bordered(graphics, x, y, width, height, radius, radius, radius, radius, 2, 1, 0, 0, 0, 0,
                Argb.fade(palette.outline(), opacity));
        } else {
            design.panel(graphics, x, y, width, height, radius, Argb.fade(fill, opacity),
                Argb.fade(palette.outline(), opacity));
        }
    }
}
