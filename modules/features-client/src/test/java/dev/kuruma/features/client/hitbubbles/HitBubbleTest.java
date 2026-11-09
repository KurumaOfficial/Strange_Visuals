package dev.kuruma.features.client.hitbubbles;

import dev.kuruma.features.client.animation.AnimationInterpolation;
import dev.kuruma.features.client.animation.ThreeStageAnimation;
import net.minecraft.world.phys.Vec3;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HitBubbleTest {
    private final ThreeStageAnimation animation = new ThreeStageAnimation(
        0.1,
        0.1,
        0.1,
        AnimationInterpolation.LINEAR,
        AnimationInterpolation.LINEAR
    );

    @Test
    void finishesAfterTotalDuration() {
        HitBubble bubble = bubble(1000L);

        assertFalse(bubble.finished(1000L));
        assertFalse(bubble.finished(1299L));
        assertTrue(bubble.finished(1301L));
        assertEquals(0.301, bubble.elapsedSeconds(1301L), 1.0e-9);
    }

    @Test
    void rotationAdvancesAcrossFrames() {
        HitBubble bubble = bubble(1000L);

        bubble.update(1016L, 2.0f);

        assertTrue(bubble.rotationAngle() < 0.0f);
        assertTrue(bubble.rotationAngle() > -10.0f);
    }

    private HitBubble bubble(long nowMs) {
        return new HitBubble(
            new Vec3(0.0, 0.0, 0.0),
            0.0f,
            0.0f,
            nowMs,
            animation,
            2.0f
        );
    }
}
