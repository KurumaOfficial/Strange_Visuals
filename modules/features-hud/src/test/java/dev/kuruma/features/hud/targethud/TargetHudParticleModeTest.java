package dev.kuruma.features.hud.targethud;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TargetHudParticleModeTest {
    @Test
    void texturedModesHavePortedFiles() {
        TargetHudParticleMode[] modes = TargetHudParticleMode.values();

        assertEquals(18, modes.length);
        for (TargetHudParticleMode mode : modes) {
            switch (mode) {
                case GLYPH, THINGS, CUBE, PYRAMID, NETWORK_2D -> {
                    assertFalse(mode.hasTexture(), mode.name());
                    assertNull(mode.texturePath(), mode.name());
                }
                default -> {
                    assertTrue(mode.hasTexture(), mode.name());
                    assertNotNull(mode.texturePath(), mode.name());
                }
            }
        }
        assertEquals("star.png", TargetHudParticleMode.STARS.texturePath());
        assertEquals("hearts.png", TargetHudParticleMode.HEARTS.texturePath());
        assertEquals("legacy_logo.png", TargetHudParticleMode.LEGACY_LOGO.texturePath());
    }
}
