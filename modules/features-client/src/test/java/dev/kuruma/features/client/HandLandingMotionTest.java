package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.mojang.blaze3d.vertex.PoseStack;
import org.joml.Matrix4f;
import org.junit.jupiter.api.Test;

final class HandLandingMotionTest {

    private static final long IMPACT = 1_000_000_000L;
    private static final long TICK = 50_000_000L;

    @Test
    void dipsThenReboundsAndReturnsToTheVanillaPose() {
        var motion = landing(-0.6);
        var neutral = new Matrix4f();
        motion.sampleFrame(IMPACT);
        assertEquals(neutral, pose(motion, 0));

        // A subsequent grounded tick leaves the original impact time in place.
        motion.observeTick(IMPACT + TICK, true, 0);
        motion.sampleFrame(IMPACT + 75_000_000L);
        Matrix4f dip = pose(motion, 0);
        assertEquals(-0.06f, dip.m31(), 1e-6f);
        assertTrue(dip.m12() < 0);
        assertEquals(dip, pose(motion, 0));

        motion.sampleFrame(IMPACT + 160_000_000L);
        assertTrue(pose(motion, 0).m31() > 0);
        motion.sampleFrame(IMPACT + 235_000_000L);
        assertEquals(neutral, pose(motion, 0));
    }

    @Test
    void scalesWithDescentAndFadesDuringEquip() {
        var soft = landing(-0.3);
        var hard = landing(-0.8);
        soft.sampleFrame(IMPACT + 75_000_000L);
        hard.sampleFrame(IMPACT + 75_000_000L);
        float softDip = pose(soft, 0).m31();
        float hardDip = pose(hard, 0).m31();
        assertTrue(hardDip < softDip && softDip < 0);
        assertEquals(hardDip * 0.5f, pose(hard, 0.5f).m31(), 1e-6f);
        assertEquals(new Matrix4f(), pose(hard, 1));
    }

    @Test
    void ignoresGroundedTicksAndSmallDrops() {
        var grounded = new HandLandingMotion();
        grounded.observeTick(IMPACT, true, -0.7);
        grounded.sampleFrame(IMPACT + 75_000_000L);
        assertEquals(new Matrix4f(), pose(grounded, 0));

        var smallDrop = landing(-0.08);
        smallDrop.sampleFrame(IMPACT + 75_000_000L);
        assertEquals(new Matrix4f(), pose(smallDrop, 0));
    }

    @Test
    void clearsAirborneSamplesAndActiveImpacts() {
        var motion = new HandLandingMotion();
        motion.observeTick(IMPACT - TICK, false, -0.6);
        motion.reset();
        motion.observeTick(IMPACT, true, 0);
        motion.sampleFrame(IMPACT + 75_000_000L);
        assertEquals(new Matrix4f(), pose(motion, 0));

        motion = landing(-0.6);
        motion.sampleFrame(IMPACT + 75_000_000L);
        motion.observeTick(IMPACT + 2 * TICK, false, 0.4);
        motion.sampleFrame(IMPACT + 2 * TICK);
        assertEquals(new Matrix4f(), pose(motion, 0));
    }

    private static HandLandingMotion landing(double descent) {
        var motion = new HandLandingMotion();
        motion.observeTick(IMPACT - TICK, false, descent);
        motion.observeTick(IMPACT, true, 0);
        return motion;
    }

    private static Matrix4f pose(HandLandingMotion motion, float equipProgress) {
        var pose = new PoseStack();
        motion.apply(pose, equipProgress);
        return pose.last().pose();
    }
}
