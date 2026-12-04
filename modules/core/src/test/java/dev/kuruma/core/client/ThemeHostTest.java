package dev.kuruma.core.client;

import static org.junit.jupiter.api.Assertions.assertEquals;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.Palette;
import org.junit.jupiter.api.Test;

class ThemeHostTest {

    @Test
    void surfacesSeeTheActiveStyle7ColorAndTheDefaultAfterRelease() {
        ThemeHost host = new ThemeHost();
        ClientTheme configured = new ClientTheme() {
            @Override
            public int accent(int offset) {
                return 0xFF112233;
            }

            @Override
            public Palette palette() {
                return new DefaultTheme().palette();
            }

            @Override
            public int style7Color() {
                return 0xFF42CABC;
            }
        };

        assertEquals(0xFFFFFFFF, host.style7Color());
        host.use(configured);
        assertEquals(0xFF42CABC, host.style7Color());
        assertEquals(0xFF112233, host.accent());
        host.release(configured);
        assertEquals(0xFFFFFFFF, host.style7Color());
    }

    @Test
    void surfacesSeeStyle5sUiSettingsAndTheirNeutralValuesAfterRelease() {
        ThemeHost host = new ThemeHost();
        ClientTheme configured = new ClientTheme() {
            @Override
            public int accent(int offset) {
                return 0xFF112233;
            }

            @Override
            public Palette palette() {
                return new DefaultTheme().palette();
            }

            @Override
            public float style5MenuScale() {
                return 1.25f;
            }

            @Override
            public float style5HudScale() {
                return 1.5f;
            }

            @Override
            public float style5MenuOpacity() {
                return 0.55f;
            }

            @Override
            public boolean style5CustomScoreboard() {
                return true;
            }

            @Override
            public float style5ScoreboardRadius() {
                return 18;
            }

            @Override
            public int style5ScoreboardBackground() {
                return 0x80102030;
            }

            @Override
            public boolean style5CustomTab() {
                return true;
            }

            @Override
            public int style5TabColor() {
                return 0x40010203;
            }
        };

        host.use(configured);
        assertEquals(1.25f, host.style5MenuScale());
        assertEquals(1.5f, host.style5HudScale());
        assertEquals(0.55f, host.style5MenuOpacity());
        assertEquals(true, host.style5CustomScoreboard());
        assertEquals(18f, host.style5ScoreboardRadius());
        assertEquals(0x80102030, host.style5ScoreboardBackground());
        assertEquals(true, host.style5CustomTab());
        assertEquals(0x40010203, host.style5TabColor());
        host.release(configured);
        assertEquals(1f, host.style5MenuScale());
        assertEquals(1f, host.style5HudScale());
        assertEquals(1f, host.style5MenuOpacity());
        assertEquals(false, host.style5CustomScoreboard());
    }
}
