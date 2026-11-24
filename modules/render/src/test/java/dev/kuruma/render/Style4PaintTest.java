package dev.kuruma.render;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.DesignPreset;
import dev.kuruma.api.client.Palette;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

final class Style4PaintTest {

    private static final int ACCENT = 0xFFE62A6B;
    private static final Palette LIGHT = new Palette(0xFFF0EDF0, 0xFFE4E0E5, 0xFFD5CDD9, 0xFFF7F4F7, 0xFFE8E3E9,
        0xFF232027, 0xFF555059, 0xFFBDB2C0, 0xFF2D7546, false);

    @Test
    void menuAndHudKeepIndependentInkAndAccent() {
        ClientTheme theme = new ClientTheme() {
            @Override
            public int accent(int offset) {
                return ACCENT;
            }

            @Override
            public Palette palette() {
                return LIGHT;
            }
        };
        Style4Paint menu = new Style4Paint();
        Style4Paint hud = new Style4Paint();
        assertEquals(0x64FFFFFF, menu.ink(0x64FFFFFF));

        menu.prepare(theme, DesignPreset.STYLE1);
        hud.prepare(theme, DesignPreset.STYLE2);
        assertEquals(0x64232027, menu.ink(0x64FFFFFF));
        assertEquals(0xD9555059, menu.ink(0x647E7E7E));
        assertEquals(ACCENT, menu.accent(0xFFFFFFFF));
        assertEquals(0x64F5F6FC, hud.ink(0x64FFFFFF));
        assertEquals(0xFFAFC6FF, hud.accent(0xFFFFFFFF));
        assertEquals(0xFF35A347, hud.ink(0xFF35A347));

        menu.prepare(theme, DesignPreset.NATIVE);
        assertEquals(0x64FFFFFF, menu.ink(0x64FFFFFF));
        assertEquals(0xFFFFFFFF, menu.accent(0xFFFFFFFF));
        assertEquals(0x64F5F6FC, hud.ink(0x64FFFFFF));
    }
}
