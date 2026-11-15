package dev.kuruma.render;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ArgbTest {

    @Test
    void fadeMultipliesOnlyTheAlpha() {
        assertEquals(0x801C1C22, Argb.fade(0xFF1C1C22, 0.5f));
        assertEquals(0x001C1C22, Argb.fade(0xFF1C1C22, -1.0f));
        assertEquals(0xFF1C1C22, Argb.fade(0xFF1C1C22, 2.0f));
    }

    @Test
    void mixBlendsEveryChannel() {
        assertEquals(0x80808080, Argb.mix(0x00000000, 0xFFFFFFFF, 0.5f));
    }
}
