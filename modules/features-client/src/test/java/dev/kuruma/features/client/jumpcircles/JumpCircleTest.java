package dev.kuruma.features.client.jumpcircles;

import dev.kuruma.features.client.animation.AnimationInterpolation;
import dev.kuruma.features.client.animation.ThreeStageAnimation;
import net.minecraft.world.phys.Vec3;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class JumpCircleTest {
    @Test
    void finishesAfterTotalDuration() {
        ThreeStageAnimation animation = new ThreeStageAnimation(
            0.1,
            0.1,
            0.1,
            AnimationInterpolation.LINEAR,
            AnimationInterpolation.LINEAR
        );
        JumpCircle circle = new JumpCircle(
            new Vec3(0.0, 0.0, 0.0),
            1000L,
            animation,
            2.0f
        );

        assertFalse(circle.finished(1000L));
        assertTrue(circle.finished(1301L));
    }

    @Test
    void rotationAdvancesAcrossFrames() {
        ThreeStageAnimation animation = new ThreeStageAnimation(
            0.1,
            0.1,
            0.1,
            AnimationInterpolation.LINEAR,
            AnimationInterpolation.LINEAR
        );
        JumpCircle circle = new JumpCircle(
            new Vec3(0.0, 0.0, 0.0),
            1000L,
            animation,
            2.0f
        );

        circle.update(1016L, 2.0f);

        assertTrue(circle.rotationAngle() < 0.0f);
        assertTrue(circle.rotationAngle() > -10.0f);
    }
}
