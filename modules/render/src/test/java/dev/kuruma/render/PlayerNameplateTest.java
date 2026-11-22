package dev.kuruma.render;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

final class PlayerNameplateTest {

    @Test
    void usesFixedOrDistanceScaledLetterSizeWithBoundedEndpoints() {
        assertEquals(PlayerNameplate.scale(0.35f, true, 1), PlayerNameplate.scale(0.35f, true, 3000));
        assertEquals(PlayerNameplate.scale(0.35f, false, 1), PlayerNameplate.scale(0.35f, false, 100));
        assertTrue(PlayerNameplate.scale(0.35f, false, 900) > PlayerNameplate.scale(0.35f, false, 100));
        assertEquals(PlayerNameplate.scale(0.35f, false, 4000), PlayerNameplate.scale(0.35f, false, 9000));
    }
}
