package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.mojang.blaze3d.vertex.PoseStack;
import org.joml.Vector3f;
import org.junit.jupiter.api.Test;

/** The rig's rest pose and how the clips' values move it, against numbers worked out by hand. */
class HandClipRigTest {

    private static final float EPS = 1.0e-4f;

    private static Vector3f handEnd(boolean right, float[] bones) {
        PoseStack pose = new PoseStack();
        HandClipRig.placeArm(pose, right, bones, 0);
        // The arm's far end in the arm part's frame: the middle of its width, ten pixels below the shoulder.
        return pose.last().pose().transformPosition(new Vector3f(right ? -1.0f / 16 : 1.0f / 16, 10.0f / 16, 0));
    }

    @Test
    void theArmAtRestReachesForwardTowardsItsOwnSideBelowTheEye() {
        Vector3f right = handEnd(true, new float[HandClipRig.ARM_VALUES]);
        assertTrue(right.x > 0.4f && right.x < 1.0f, "right of the view: " + right);
        assertTrue(right.y < -0.3f && right.y > -1.0f, "below the eye: " + right);
        assertTrue(right.z < -0.5f && right.z > -1.5f, "ahead of the eye: " + right);
    }

    @Test
    void theLeftArmIsTheRightOneMirroredAcrossTheView() {
        Vector3f right = handEnd(true, new float[HandClipRig.ARM_VALUES]);
        Vector3f left = handEnd(false, new float[HandClipRig.ARM_VALUES]);
        assertEquals(-right.x, left.x, EPS);
        assertEquals(right.y, left.y, EPS);
        assertEquals(right.z, left.z, EPS);
    }

    @Test
    void aPositionMovesTheShoulderAndARotationSwingsTheHand() {
        float[] none = new float[HandClipRig.ARM_VALUES];
        Vector3f rest = handEnd(true, none);
        float[] shifted = new float[HandClipRig.ARM_VALUES];
        shifted[3] = 16;
        shifted[4] = 16;
        shifted[5] = 16;
        Vector3f moved = handEnd(true, shifted);
        // One block along the clip's x moves the arm one block to the player's left; up is up; z is ahead as -z.
        assertEquals(rest.x - 1, moved.x, EPS);
        assertEquals(rest.y + 1, moved.y, EPS);
        assertEquals(rest.z + 1, moved.z, EPS);
        float[] turned = new float[HandClipRig.ARM_VALUES];
        turned[0] = -40;
        Vector3f swung = handEnd(true, turned);
        assertTrue(swung.y > rest.y, "a more negative clip x lifts the hand: " + swung + " from " + rest);
    }

    @Test
    void aClipsSwingWindsUpOutwardAndCutsInward() {
        var clip = HandClipSet.Choice.SET1.get().clip("attack_1");
        float[] pose = new float[HandClipRig.ARM_VALUES * 2];
        HandClipPlayer.fill(pose, clip, 0, false);
        float restX = handEnd(true, java.util.Arrays.copyOf(pose, HandClipRig.ARM_VALUES)).x;
        HandClipPlayer.fill(pose, clip, 0.125f, false);
        Vector3f windUp = handEnd(true, java.util.Arrays.copyOf(pose, HandClipRig.ARM_VALUES));
        HandClipPlayer.fill(pose, clip, 1.0f, false);
        Vector3f cut = handEnd(true, java.util.Arrays.copyOf(pose, HandClipRig.ARM_VALUES));
        // The right arm is on the view's right: further right is outward, towards the middle is inward.
        assertTrue(windUp.x > restX, "the wind-up goes out: " + windUp.x + " from " + restX);
        assertTrue(cut.x < windUp.x, "the cut comes in: " + cut.x + " from " + windUp.x);
    }

    @Test
    void eatingBringsTheHandUpAndInTowardsTheFace() {
        var clip = HandClipSet.Choice.SET1.get().clip("eat_loop");
        float[] pose = new float[HandClipRig.ARM_VALUES * 2];
        HandClipPlayer.fill(pose, clip, 0.3f, false);
        float[] right = java.util.Arrays.copyOf(pose, HandClipRig.ARM_VALUES);
        Vector3f eating = handEnd(true, right);
        Vector3f rest = handEnd(true, new float[HandClipRig.ARM_VALUES]);
        assertTrue(eating.x < rest.x, "towards the middle: " + eating + " from " + rest);
        assertTrue(eating.y > rest.y, "up: " + eating + " from " + rest);
    }

    @Test
    void theItemSitsInTheHandAtRest() {
        PoseStack pose = new PoseStack();
        float[] none = new float[HandClipRig.ARM_VALUES];
        HandClipRig.placeArm(pose, true, none, 0);
        pose.pushPose();
        HandClipRig.placeItem(pose, true, none, 0);
        Vector3f item = pose.last().pose().transformPosition(new Vector3f());
        pose.popPose();
        Vector3f hand = pose.last().pose().transformPosition(new Vector3f(-1.0f / 16, 10.0f / 16, 0));
        assertTrue(item.distance(hand) < 3.0f / 16, "the item origin is within three pixels of the hand: " + item + " " + hand);
    }
}
