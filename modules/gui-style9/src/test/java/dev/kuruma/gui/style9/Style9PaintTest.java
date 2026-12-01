package dev.kuruma.gui.style9;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.DesignPreset;
import dev.kuruma.api.client.Palette;
import dev.kuruma.render.SurfaceLook;
import org.junit.jupiter.api.Test;

/** Style 9's colours: the lavender at the alphas of the reference, and the design that replaces them. */
class Style9PaintTest {

    private static final Palette LIGHT = new Palette(0xFFF0EDF0, 0xFFE4E0E5, 0xFFD5CDD9, 0xFFF7F4F7, 0xFFE8E3E9,
        0xFF232027, 0xFF555059, 0xFFBDB2C0, 0xFF2D7546, false);

    private static ClientTheme theme(DesignPreset design) {
        return new ClientTheme() {
            @Override
            public int accent(int offset) {
                return 0xFF336699;
            }

            @Override
            public Palette palette() {
                return LIGHT;
            }

            @Override
            public DesignPreset guiDesign() {
                return design;
            }
        };
    }

    @Test
    void ownDesignUsesTheReferencesAlphas() {
        Style9Paint paint = new Style9Paint();
        paint.update(theme(DesignPreset.NATIVE), 0);
        assertTrue(paint.native9());
        assertEquals(130 << 24 | 0xC794F4, paint.header());
        assertEquals(30 << 24 | 0xC794F4, paint.body());
        assertEquals(115 << 24 | 0xC794F4, paint.button());
        assertEquals(90 << 24 | 0xC794F4, paint.enabled());
        assertEquals(15 << 24 | 0xC794F4, paint.gradientBottom());
        assertEquals(0x64200D30, paint.tint());
        assertEquals(Style9Paint.CARD, paint.main());
        assertEquals(0xFFE1E1E1, paint.text());
        assertEquals(0xFFFFFFFF, paint.enabledText());
    }

    @Test
    void anotherDesignTakesOverColoursAndFace() {
        Style9Paint paint = new Style9Paint();
        paint.update(theme(DesignPreset.STYLE1), 0);
        assertTrue(!paint.native9());
        assertEquals(0xFF336699, paint.accent());
        assertEquals(paint.text(), LIGHT.text());
    }

    @Test
    void textMeasuresInTheMenusFace() {
        Style9Paint paint = new Style9Paint();
        paint.update(theme(DesignPreset.NATIVE), 0);
        assertTrue(paint.width("Features") > paint.width("Fea"));
        assertEquals(paint.width("abc"), paint.measure(Style9Paint.SIZE, "abc"));
    }
}
