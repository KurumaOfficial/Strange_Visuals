package dev.kuruma.core.theme;

import dev.kuruma.api.theme.ThemePalettes;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MutableThemeServiceTest {
    @Test
    void startsWithDarkDefaults() {
        MutableThemeService service = new MutableThemeService();

        assertEquals(ThemePalettes.DARK, service.palette());
        assertArrayEquals(new int[]{0xFFE91E63}, service.clientColors());
        assertEquals(1.0f, service.fadeSpeed());
    }

    @Test
    void appliesAndClonesColors() {
        MutableThemeService service = new MutableThemeService();
        int[] colors = {0xFF112233, 0xFF445566};

        service.apply(ThemePalettes.LIGHT, colors, 2.0f);
        colors[0] = 0;

        assertEquals(ThemePalettes.LIGHT, service.palette());
        assertArrayEquals(new int[]{0xFF112233, 0xFF445566}, service.clientColors());
        assertEquals(0xFF112233, service.primaryClientColor());
        assertEquals(2.0f, service.fadeSpeed());
    }

    @Test
    void rejectsInvalidState() {
        MutableThemeService service = new MutableThemeService();

        assertThrows(IllegalArgumentException.class, () -> service.apply(ThemePalettes.DARK, new int[0], 1.0f));
        assertThrows(IllegalArgumentException.class, () -> service.apply(ThemePalettes.DARK, new int[5], 1.0f));
        assertThrows(IllegalArgumentException.class, () -> service.apply(ThemePalettes.DARK, new int[]{1}, 0.0f));
        assertThrows(IllegalArgumentException.class, () -> service.apply(ThemePalettes.DARK, new int[]{1}, 6.0f));
    }
}
