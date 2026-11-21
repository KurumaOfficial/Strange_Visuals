package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SystemHitboxesTest {

    @Test
    void impactKeepsTheRestartValueAndHonorsTheConfiguredFade() {
        assertEquals(0.75f, SystemHitboxes.pulse(0, 800, 0.5f, 0.75f));
        assertEquals(0.875f, SystemHitboxes.pulse(200, 800, 0.5f, 0));
        assertEquals(1.0f, SystemHitboxes.pulse(400, 800, 0.5f, 0));
        assertEquals(0.875f, SystemHitboxes.pulse(600, 800, 0.5f, 0));
        assertEquals(0, SystemHitboxes.pulse(800, 800, 0.5f, 0));
        assertEquals(1.0f, SystemHitboxes.pulse(200, 800, 0.25f, 0));
    }
}
