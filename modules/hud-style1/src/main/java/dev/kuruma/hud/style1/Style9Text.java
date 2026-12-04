package dev.kuruma.hud.style1;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.render.Argb;
import net.minecraft.client.gui.GuiGraphics;

/**
 * What the HUD of style 9 draws its elements with (ADR-0399): bare text of the colour the theme gives the style's HUD
 * text (or the colour mode's colour for the line), a soft shadow under it, values in white, no card. The text is the
 * reference's size 15 in half units, a line is 12 high, as the list of modules (ADR-0398).
 *
 * <p>Nothing here allocates: a colour is a pure function of the time and the line's place.
 */
final class Style9Text {

    static final float SIZE = 15;
    static final float LINE = 12;
    /** The reference's HUD value colour. */
    static final int VALUE = 0xFFFFFFFF;
    private static final float SHADOW = 0.6f;
    private static final float SHADOW_OFFSET = 0.5f;

    private final ClientTheme theme;

    ClientTheme theme() {
        return theme;
    }

    Style9Text(ClientTheme theme) {
        this.theme = theme;
    }

    /** The colour of the line {@code down} units below its element's top, now. */
    int line(long nowMillis, float down) {
        return theme.style9HudColor().at(theme.style9Colors().hudText(), nowMillis, down);
    }

    /** The colour that has no time in it, for what is not a line of text (a thin bar). */
    int base() {
        return theme.style9Colors().hudText();
    }

    static float width(String text) {
        return HudKit.boldWidth(SIZE, text);
    }

    /** Text with the shadow under it, its line's top at {@code y}; the colour is faded by {@code opacity}. */
    static void draw(GuiGraphics graphics, String text, float x, float y, int color, float opacity) {
        HudKit.boldText(graphics, SIZE, text, x + SHADOW_OFFSET, y + 4 + SHADOW_OFFSET, Argb.fade(0xFF000000, opacity * SHADOW));
        HudKit.boldText(graphics, SIZE, text, x, y + 4, Argb.fade(color, opacity));
    }

    /** The plate behind an element when its view asks for a background: the style's flat square panel. */
    static void plate(GuiGraphics graphics, float x, float y, float width, float height, float opacity) {
        HudKit.panel(graphics, x, y, width, height, 0, 0, 0, 0, Style1Palette.rect(0.7f), opacity);
    }
}
