package dev.kuruma.render;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import dev.kuruma.api.hud.CrossHairView;
import org.junit.jupiter.api.Test;

class HitMarkerOverlayTest {

    @Test
    void theMarkerFadesFromFullToNothingOverItsSeconds() {
        assertEquals(1, HitMarkerOverlay.opacity(0, 0.5f), 1e-6);
        assertEquals(0.25f, HitMarkerOverlay.opacity(0.25f, 0.5f), 1e-6);
        assertEquals(0, HitMarkerOverlay.opacity(0.5f, 0.5f), 1e-6);
        assertEquals(0, HitMarkerOverlay.opacity(2, 0.5f), 1e-6);
        assertEquals(0, HitMarkerOverlay.opacity(-1, 0.5f), 1e-6);
        assertEquals(0, HitMarkerOverlay.opacity(0.1f, 0), 1e-6);
    }

    @Test
    void theMarkerIsOffUnlessTheViewTurnsItOn() {
        var off = new CrossHairView.HitMarker(false, 6, 3, 1, 0.5f, 0xFFFF5050);
        assertFalse(off.enabled());
    }
}
