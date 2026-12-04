package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.mojang.blaze3d.vertex.PoseStack;
import org.joml.Vector3f;
import org.junit.jupiter.api.Test;

/** The swing of a hanging item (ADR-0443). */
class HandPendulumTest {

    /** The lantern's numbers in the table. */
    private static final HandPendulum.Spec LANTERN = new HandPendulum.Spec(55.0f, 0.1f, 1.0f, 0.25f, 25.0f);

    private static void run(HandPendulum p, float seconds, float yaw, float pitch) {
        for (float t = 0; t < seconds; t += 1.0f / 60.0f) {
            p.step(1.0f / 60.0f, yaw, pitch, 0.0f, true, LANTERN);
        }
    }

    @Test
    void aStillPlayerLooksAheadAndTheItemHangsStill() {
        HandPendulum p = new HandPendulum();
        run(p, 3, 10, 0);
        assertEquals(0, p.pitch(), 1.0e-3f);
        assertEquals(0, p.roll(), 1.0e-3f);
    }

    @Test
    void lookingDownSettlesTheItemAlongTheWorldsDownAndLookingUpTheOtherWay() {
        HandPendulum p = new HandPendulum();
        run(p, 4, 0, 30);
        assertEquals(30, p.pitch(), 0.5f);
        run(p, 4, 0, -20);
        assertEquals(-20, p.pitch(), 0.5f);
        // A look steeper than the limit does not swing it past the limit.
        run(p, 4, 0, 90);
        assertEquals(55, p.pitch(), 1.0e-3f);
    }

    @Test
    void aTurnToTheRightSwingsTheItemLeftAndItSettlesAgain() {
        HandPendulum p = new HandPendulum();
        run(p, 1, 0, 0);
        float low = 0;
        float yaw = 0;
        for (int i = 0; i < 12; i++) {
            yaw += 3 + i;
            p.step(1.0f / 60.0f, yaw, 0, 0, true, LANTERN);
            low = Math.min(low, p.roll());
        }
        // The turn sped up all the way, so the weight lags to the left; how far is the table's force and sensitivity.
        assertTrue(low < -0.5f, "swung left by " + low);
        run(p, 8, yaw, 0);
        assertEquals(0, p.roll(), 0.05f);
    }

    @Test
    void jumpingAndLandingKickTheItemOppositeWays() {
        HandPendulum p = new HandPendulum();
        run(p, 1, 0, 0);
        p.step(1.0f / 60.0f, 0, 0, 0.42f, false, LANTERN);
        float back = p.pitch();
        run(p, 3, 0, 0);
        p.step(1.0f / 60.0f, 0, 0, -0.1f, true, LANTERN);
        for (int i = 0; i < 6; i++) {
            p.step(1.0f / 60.0f, 0, 0, 0, true, LANTERN);
        }
        assertTrue(back < 0, "the take-off swings it back: " + back);
        assertTrue(p.pitch() > 0, "the landing swings it forward: " + p.pitch());
    }

    @Test
    void aStalledFrameAndBadNumbersDoNotThrowTheItemAbout() {
        HandPendulum p = new HandPendulum();
        p.step(30.0f, 0, 0, 0, true, LANTERN);
        p.step(30.0f, 170, 80, 0, true, LANTERN);
        p.step(Float.NaN, 0, 0, 0, true, LANTERN);
        p.step(0.01f, Float.NaN, 0, 0, true, LANTERN);
        assertTrue(Math.abs(p.pitch()) <= 55.0f && Math.abs(p.roll()) <= 55.0f);
        assertTrue(Float.isFinite(p.pitch()) && Float.isFinite(p.roll()));
        p.reset();
        assertEquals(0, p.pitch());
    }

    @Test
    void theTurnIsMadeInTheViewsFrameWhateverFrameThePoseIsIn() {
        // The frame is turned a quarter about y, which leaves its y axis where it was; a point that hangs one below the frame's
        // origin, seen in the view, swings right by a positive roll and away from the viewer (-z) by a positive pitch.
        PoseStack roll = new PoseStack();
        roll.mulPose(new org.joml.Quaternionf().rotationY((float) Math.toRadians(90)));
        HandPendulum.swing(roll, 0, 10);
        Vector3f seen = roll.last().pose().transformPosition(new Vector3f(0, -1, 0));
        assertEquals((float) Math.sin(Math.toRadians(10)), seen.x, 1.0e-4f);
        assertEquals(-(float) Math.cos(Math.toRadians(10)), seen.y, 1.0e-4f);
        assertEquals(0, seen.z, 1.0e-4f);
        PoseStack pitch = new PoseStack();
        pitch.mulPose(new org.joml.Quaternionf().rotationY((float) Math.toRadians(90)));
        HandPendulum.swing(pitch, 10, 0);
        Vector3f ahead = pitch.last().pose().transformPosition(new Vector3f(0, -1, 0));
        assertEquals(0, ahead.x, 1.0e-4f);
        assertEquals(-(float) Math.sin(Math.toRadians(10)), ahead.z, 1.0e-4f);
        // No swing leaves the pose alone.
        PoseStack none = new PoseStack();
        HandPendulum.swing(none, 0, 0);
        assertEquals(0, none.last().pose().transformPosition(new Vector3f(0, 0, 0)).length(), 0);
    }
}
