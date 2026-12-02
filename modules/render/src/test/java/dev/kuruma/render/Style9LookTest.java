package dev.kuruma.render;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.DesignPreset;
import dev.kuruma.api.client.Palette;
import org.junit.jupiter.api.Test;

/** Style 9's surface look: its colours, its face and the licence that ships with the face. */
class Style9LookTest {

    private static final Palette LIGHT = new Palette(0xFFF0EDF0, 0xFFE4E0E5, 0xFFD5CDD9, 0xFFF7F4F7, 0xFFE8E3E9,
        0xFF232027, 0xFF555059, 0xFFBDB2C0, 0xFF2D7546, false);

    private static final ClientTheme THEME = new ClientTheme() {
        @Override
        public int accent(int offset) {
            return 0xFF11AA11;
        }

        @Override
        public Palette palette() {
            return LIGHT;
        }
    };

    @Test
    void designResolvesToItsOwnLook() {
        assertSame(SurfaceLook.STYLE9, SurfaceLook.resolve(DesignPreset.STYLE9, SurfaceLook.STYLE1));
        assertSame(SurfaceLook.STYLE9, SurfaceLook.resolve(DesignPreset.NATIVE, SurfaceLook.STYLE9));
    }

    @Test
    void colourIsTheLavenderOfTheReferenceWhateverTheClientAccent() {
        assertEquals(0xFFC794F4, SurfaceLook.STYLE9.accent(THEME));
        assertEquals(0xFFE1E1E1, SurfaceLook.STYLE9.paletteFor(THEME).text());
        assertEquals(SurfaceLook.STYLE9.paletteFor(THEME), SurfaceLook.STYLE9.palette(THEME.palette()));
    }

    @Test
    void textIsSetInTheLiberationFaceExceptIcons() {
        assertSame(FontFamily.STYLE9_SANS, SurfaceLook.STYLE9.font(FontFamily.INTER_MEDIUM));
        assertSame(FontFamily.STYLE9_SANS, SurfaceLook.STYLE9.font(FontFamily.SF_PRO_MEDIUM));
        assertSame(FontFamily.STYLE6_ICONS, SurfaceLook.STYLE9.font(FontFamily.STYLE6_ICONS));
    }

    @Test
    void faceLoadsWithStyle1MetricsAndCoversCyrillic() {
        float latin = Fonts.width(FontFamily.STYLE9_SANS, 8, "Module");
        assertTrue(latin > 20 && latin < 50, "width of a word of 8 units: " + latin);
        assertEquals(0.0f, Fonts.width(FontFamily.STYLE9_SANS, 8, "AVATAR") * 2 % 1.0f, 1.0e-5f);
        assertTrue(Fonts.covers(FontFamily.STYLE9_SANS, "Модули"));
    }

    @Test
    void faceShipsWithItsLicence() {
        assertNotNull(Style9LookTest.class.getResource("/assets/kuruma/fonts/style9_sans.ttf"));
        assertNotNull(Style9LookTest.class.getResource("/META-INF/licenses/style9-sans-ofl.txt"));
    }
}
