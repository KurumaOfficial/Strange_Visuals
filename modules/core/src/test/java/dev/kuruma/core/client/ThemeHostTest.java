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
}
