package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import org.junit.jupiter.api.Test;

/** The sixth style's particles and its Particles settings against the reference. */
final class TexturedParticlesTest {

    @Test
    void everyTextureIncludingTheHalloweenSetAndThe2StarsShipsItsImage() {
        assertEquals(java.util.List.of("STAR", "CIRCLE", "TWIRL", "FLARE", "BAT", "CANDY", "GHOST", "PUMPKIN", "SPARKLE", "LENS_FLARE"),
            java.util.Arrays.stream(TexturedParticles.Texture.values()).map(Enum::name).toList());
        for (TexturedParticles.Texture texture : TexturedParticles.Texture.values()) {
            String path = "/assets/kuruma/textures/style6_particles/" + texture.name().toLowerCase(java.util.Locale.ROOT) + ".png";
            assertTrue(TexturedParticles.class.getResource(path) != null, path);
        }
    }

    @Test
    void particlesFadeInAndOutOverAFifthOfTheirLife() {
        assertEquals(0.25f, TexturedParticles.fade(1, 20), 1e-6f);
        assertEquals(1.0f, TexturedParticles.fade(4, 20), 1e-6f);
        assertEquals(1.0f, TexturedParticles.fade(10, 20), 1e-6f);
        assertEquals(1.0f, TexturedParticles.fade(16, 20), 1e-6f);
        assertEquals(0.25f, TexturedParticles.fade(19, 20), 1e-6f);
        assertEquals(0.0f, TexturedParticles.fade(20, 20), 1e-6f);
    }

    @Test
    void theScaleRunsStartPeakEndAndColoursMixRounded() {
        assertEquals(0.0f, TexturedParticles.scale(0.0f, 0.0f, 2.0f, 1.0f), 1e-6f);
        assertEquals(1.0f, TexturedParticles.scale(0.25f, 0.0f, 2.0f, 1.0f), 1e-6f);
        assertEquals(2.0f, TexturedParticles.scale(0.5f, 0.0f, 2.0f, 1.0f), 1e-6f);
        assertEquals(1.0f, TexturedParticles.scale(1.0f, 0.0f, 2.0f, 1.0f), 1e-6f);
        assertEquals(0xFF808080, TexturedParticles.mix(0xFF000000, 0xFFFFFFFF, 0.5f));
        assertEquals(0x80FF0080, TexturedParticles.mix(0xFFFF0000, 0x01FF00FF, 0.5f));
    }

    @Test
    void farParticlesFadeBetween48And64Blocks() {
        assertEquals(1.0f, TexturedParticles.distanceFade(48.0 * 48.0), 1e-6f);
        assertEquals(0.5f, TexturedParticles.distanceFade(56.0 * 56.0), 1e-6f);
        assertEquals(0.0f, TexturedParticles.distanceFade(65.0 * 65.0), 1e-6f);
        assertEquals(2000, TexturedParticles.LIMIT);
        assertEquals(0.25, TexturedParticles.LIFT);
    }

    @Test
    @SuppressWarnings("unchecked")
    void theParticlesSettingsFollowTheReference() {
        HitParticlesFeature feature = new HitParticlesFeature();
        var variant = (EnumSetting<HitParticlesFeature.Variant>) feature.setting("variant").orElseThrow();
        var group = feature.setting("style6").orElseThrow();
        assertFalse(group.isVisible());
        variant.set(HitParticlesFeature.Variant.STYLE6);
        assertTrue(group.isVisible());
        assertEquals(48, ParticleBursts.burstCount(4));
        var individual = (BooleanSetting) feature.setting("style6individual").orElseThrow();
        var count = (FloatSetting) feature.setting("style6count").orElseThrow();
        var attackCount = (FloatSetting) feature.setting("style6attackcount").orElseThrow();
        var totemSize = (FloatSetting) feature.setting("style6totemsize").orElseThrow();
        assertTrue(count.isVisible());
        assertFalse(attackCount.isVisible());
        assertEquals(4.0f, count.get());
        assertEquals(TexturedParticles.Texture.STAR, feature.setting("style6texture").orElseThrow().value());
        assertEquals(TexturedParticles.Motion.REALISTIC, feature.setting("style6motion").orElseThrow().value());
        assertEquals(0.3f, ((FloatSetting) feature.setting("style6size").orElseThrow()).get());
        assertEquals(20.0f, ((FloatSetting) feature.setting("style6lifetime").orElseThrow()).get());
        assertEquals(0.3f, ((FloatSetting) feature.setting("style6spread").orElseThrow()).get());
        individual.set(true);
        assertFalse(count.isVisible());
        assertTrue(attackCount.isVisible());
        assertFalse(totemSize.isVisible());
        assertTrue(feature.setting("style6totemcount").isEmpty());
        assertFalse(feature.setting("style6scalestart").orElseThrow().isVisible());
    }
}
