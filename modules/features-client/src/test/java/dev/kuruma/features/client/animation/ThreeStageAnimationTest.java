package dev.kuruma.features.client.animation;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ThreeStageAnimationTest {
    private final ThreeStageAnimation animation = new ThreeStageAnimation(
        0.3,
        0.5,
        0.5,
        AnimationInterpolation.BOUNCE,
        AnimationInterpolation.SMOOTH
    );

    @Test
    void totalDurationSumsStages() {
        assertEquals(1.3, animation.totalDuration(), 1.0e-9);
    }

    @Test
    void valueFollowsThreeStages() {
        assertEquals(0.0, animation.value(0.0), 1.0e-9);
        assertEquals(1.0, animation.value(0.3), 1.0e-9);
        assertEquals(1.0, animation.value(0.8), 1.0e-9);
        assertTrue(animation.value(1.0) < 1.0);
        assertTrue(animation.value(1.0) > 0.0);
        assertEquals(0.0, animation.value(1.3), 1.0e-9);
    }

    @Test
    void stagesMatchBoundaries() {
        assertEquals(ThreeStageAnimation.Stage.APPEAR, animation.stage(0.1));
        assertEquals(ThreeStageAnimation.Stage.EXIST, animation.stage(0.5));
        assertEquals(ThreeStageAnimation.Stage.DISAPPEAR, animation.stage(1.0));
        assertEquals(ThreeStageAnimation.Stage.FINISHED, animation.stage(1.4));
        assertFalse(animation.finished(1.29));
        assertTrue(animation.finished(1.3));
    }

    @Test
    void disappearProgressIsNormalized() {
        assertEquals(0.0, animation.disappearProgress(0.8), 1.0e-9);
        assertEquals(0.4, animation.disappearProgress(1.0), 1.0e-9);
        assertEquals(1.0, animation.disappearProgress(2.0), 1.0e-9);
    }
}
