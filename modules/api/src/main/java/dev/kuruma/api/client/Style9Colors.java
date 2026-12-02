package dev.kuruma.api.client;

/**
 * The colours the player may change in style 9, as its reference's UI colour settings (ADR-0395): the panel header
 * ("Color"), the panel body ("BgColor"), the line of a feature ("BgButton"), the line of a feature that is on
 * ("BgEnabled"), the foot of the screen gradient ("GradientColor"), and the colour of the text lines of its HUD. Each
 * is ARGB, so the alpha is the player's too; the colour of the header, without its alpha, is also the style's accent
 * (borders, switches, the search line).
 *
 * <p>The defaults are the reference's, so a style whose colours are not touched looks as it always did.
 */
public record Style9Colors(int header, int body, int button, int enabled, int gradient, int hudText) {

    /** The lavender (199, 148, 244) at the alphas of the reference's UI settings; its HUD colour (189, 153, 255). */
    public static final Style9Colors DEFAULT = new Style9Colors(0x82C794F4, 0x1EC794F4, 0x73C794F4, 0x5AC794F4,
        0x0FC794F4, 0xFFBD99FF);

    /** The accent of the style: the header colour, opaque. */
    public int accent() {
        return 0xFF000000 | header;
    }
}
