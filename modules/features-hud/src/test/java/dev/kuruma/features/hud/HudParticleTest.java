package dev.kuruma.features.hud;

import net.minecraft.resources.Identifier;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HudParticleTest {
    private enum Mode {
        TEST
    }

    @Test
    void storesSharedSpawnStateAndAges() {
        Identifier texture = Identifier.fromNamespaceAndPath("kuruma", "test.png");
        TestParticle particle = new TestParticle(
            10.0f,
            20.0f,
            1.0f,
            2.0f,
            6.0f,
            0xFF112233,
            texture
        );

        assertEquals(10.0f, particle.x());
        assertEquals(20.0f, particle.y());
        assertEquals(6.0f, particle.size());
        assertEquals(0xFF112233, particle.color());
        assertEquals(Mode.TEST, particle.type());
        assertEquals(texture, particle.texture());

        float alpha = particle.alpha();
        assertFalse(particle.update());
        assertTrue(particle.alpha() < alpha);
    }

    private static final class TestParticle extends HudParticle<Mode> {
        private TestParticle(
            float x,
            float y,
            float motionX,
            float motionY,
            float size,
            int color,
            Identifier texture
        ) {
            super(
                x,
                y,
                motionX,
                motionY,
                size,
                color,
                Mode.TEST,
                texture,
                2.0f,
                1.0f,
                50.0f
            );
        }
    }
}
