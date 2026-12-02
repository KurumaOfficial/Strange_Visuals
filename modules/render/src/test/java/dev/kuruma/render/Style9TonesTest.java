package dev.kuruma.render;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.Palette;
import dev.kuruma.api.client.Style9Colors;
import org.junit.jupiter.api.Test;

/** The ninth style's colours the player can change (ADR-0395): the defaults are the look the style always had. */
class Style9TonesTest {

    private static ClientTheme themeWith(Style9Colors colors) {
        return new ClientTheme() {
            @Override
            public int accent(int offset) {
                return 0xFF123456;
            }

            @Override
            public Palette palette() {
                return SurfaceLook.STYLE9.palette(null);
            }

            @Override
            public Style9Colors style9Colors() {
                return colors;
            }
        };
    }

    @Test
    void theDefaultColoursBuildTheDeclaredPaletteAndAccent() {
        ClientTheme theme = themeWith(Style9Colors.DEFAULT);
        assertEquals(SurfaceLook.STYLE9.palette(null), SurfaceLook.STYLE9.paletteFor(theme));
        assertEquals(0xFFC794F4, SurfaceLook.STYLE9.accent(theme));
        assertEquals(0xFFBD99FF, Style9Colors.DEFAULT.hudText());
    }

    @Test
    void theChosenColoursReachThePaletteAndTheAccent() {
        Style9Colors red = new Style9Colors(0x80FF0000, 0x20FF0000, 0x70FF0000, 0x50FF0000, 0x10FF0000, 0xFFFFFFFF);
        ClientTheme theme = themeWith(red);
        Palette palette = SurfaceLook.STYLE9.paletteFor(theme);
        assertEquals(0x80FF0000, palette.outline());
        assertEquals(0x70FF0000, palette.guiRect());
        assertEquals(0x80FF0000, palette.guiRect2());
        assertEquals(0xFFFF0000, SurfaceLook.STYLE9.accent(theme));
        assertNotEquals(SurfaceLook.STYLE9.palette(null), palette);
    }

    @Test
    void thePaletteIsKeptWhileTheColoursStay() {
        Style9Colors same = new Style9Colors(1, 2, 3, 4, 5, 6);
        Palette first = Style9Tones.palette(same);
        assertSame(first, Style9Tones.palette(new Style9Colors(1, 2, 3, 4, 5, 6)));
    }
}
