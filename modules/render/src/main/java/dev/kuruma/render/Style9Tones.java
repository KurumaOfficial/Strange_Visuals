package dev.kuruma.render;

import dev.kuruma.api.client.Palette;
import dev.kuruma.api.client.Style9Colors;

/**
 * Style 9's palette for the colours the player chose (ADR-0395): the deep violet surfaces and the text stay what they
 * are, the three lavender entries follow the settings: the panel header and the edge are the header colour, the line
 * of a feature is the button colour. With the default colours this is the palette {@link SurfaceLook#STYLE9} is
 * declared with.
 *
 * <p>One palette is kept, and made anew only when the colours change, so reading it every frame costs a comparison.
 */
final class Style9Tones {

    private static volatile Held held = new Held(Style9Colors.DEFAULT, build(Style9Colors.DEFAULT));

    private Style9Tones() {
    }

    private record Held(Style9Colors colors, Palette palette) {
    }

    static Palette palette(Style9Colors colors) {
        Held now = held;
        if (now.colors.equals(colors)) {
            return now.palette;
        }
        Held next = new Held(colors, build(colors));
        held = next;
        return next.palette;
    }

    static Palette build(Style9Colors colors) {
        return new Palette(0xE0140E1B, colors.button(), colors.header(), 0xC8140E1B, 0xDC0D0911,
            0xFFE1E1E1, 0xFFA59DB2, colors.header(), 0xFF00FFFF, true);
    }
}
