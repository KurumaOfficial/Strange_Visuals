package dev.kuruma.features.hud;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.hud.HudElements;
import org.junit.jupiter.api.Test;

class PlayerModelFeatureTest {

    @Test
    void defaultsShowThePlateAndFollowThePitch() {
        var feature = new PlayerModelFeature();
        assertTrue(feature.background());
        assertTrue(feature.follow());
        assertEquals(1.0f, feature.scale(), 1e-6);
        assertEquals("playermodel", HudElements.PLAYER_MODEL.id());
    }
}
