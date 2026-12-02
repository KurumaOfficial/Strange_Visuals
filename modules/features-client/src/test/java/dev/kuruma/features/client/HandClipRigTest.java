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

    // ---- ADR-0351: the rig makes no objects of its own, and its numbers are those of the version that did ----------------

    /** The rig as it was written before its constants were kept (a new quaternion and vector on every call). */
    private static void referenceArm(PoseStack pose, boolean right, float[] bones, int at) {
        float side = right ? -1.0f : 1.0f;
        pose.mulPose(com.mojang.math.Axis.ZP.rotation((float) Math.PI));
        pose.translate((side * 11.0f + bones[at + 3]) / 16.0f, (11.4f - bones[at + 4]) / 16.0f, (-7.0f + bones[at + 5]) / 16.0f);
        float restY = right ? -6.4619f : 6.4619f;
        float restZ = right ? -8.5632f : 8.5632f;
        pose.mulPose(new org.joml.Quaternionf().rotationZYX((float) Math.toRadians(restZ + bones[at + 2]),
            (float) Math.toRadians(restY + bones[at + 1]), (float) Math.toRadians(-100.0398f + bones[at])));
    }

    private static void referenceItem(PoseStack pose, boolean right, float[] bones, int at) {
        float side = right ? 1.0f : -1.0f;
        Vector3f origin = new Vector3f(side / 16.0f, 0.125f, -0.625f);
        org.joml.Quaternionf attach = com.mojang.math.Axis.XP.rotationDegrees(-90.0f)
            .mul(com.mojang.math.Axis.YP.rotationDegrees(180.0f));
        attach.transform(origin);
        pose.translate(bones[at + 9] / 16.0f, -bones[at + 10] / 16.0f, bones[at + 11] / 16.0f);
        pose.translate(origin.x, origin.y, origin.z);
        pose.mulPose(new org.joml.Quaternionf().rotationZYX((float) Math.toRadians(bones[at + 8]),
            (float) Math.toRadians(bones[at + 7]), (float) Math.toRadians(bones[at + 6])));
        pose.translate(-origin.x, -origin.y, -origin.z);
        pose.mulPose(attach);
        pose.translate(side / 16.0f, 0.125f, -0.625f);
    }

    @Test
    void armAndItemPlaceToTheLastBitAsTheVersionThatMadeObjectsDid() {
        java.util.Random random = new java.util.Random(11);
        for (int n = 0; n < 400; n++) {
            float[] bones = new float[HandClipRig.ARM_VALUES * 2];
            for (int i = 0; i < bones.length; i++) {
                bones[i] = random.nextFloat() * 120.0f - 60.0f;
            }
            boolean right = random.nextBoolean();
            int at = HandClipRig.offset(right);
            PoseStack expected = new PoseStack();
            referenceArm(expected, right, bones, at);
            referenceItem(expected, right, bones, at);
            PoseStack actual = new PoseStack();
            HandClipRig.placeArm(actual, right, bones, at);
            HandClipRig.placeItem(actual, right, bones, at);
            float[] a = new float[16];
            float[] b = new float[16];
            expected.last().pose().get(a);
            actual.last().pose().get(b);
            for (int i = 0; i < 16; i++) {
                assertEquals(Float.floatToRawIntBits(a[i]), Float.floatToRawIntBits(b[i]), "pose " + i + " in run " + n);
            }
            org.joml.Matrix3f normalExpected = expected.last().normal();
            org.joml.Matrix3f normalActual = actual.last().normal();
            float[] na = new float[9];
            float[] nb = new float[9];
            normalExpected.get(na);
            normalActual.get(nb);
            for (int i = 0; i < 9; i++) {
                assertEquals(Float.floatToRawIntBits(na[i]), Float.floatToRawIntBits(nb[i]), "normal " + i + " in run " + n);
            }
        }
    }

    private interface Placing {
        void place(PoseStack pose, boolean right, float[] bones, int at);
    }

    /** CPU nanoseconds and heap bytes of placing one arm and its item, with the pose stack's own matrices left out. */
    private static long[] cost(Placing arm, Placing item) {
        com.sun.management.ThreadMXBean threads = (com.sun.management.ThreadMXBean) java.lang.management.ManagementFactory
            .getThreadMXBean();
        float[] bones = new float[HandClipRig.ARM_VALUES];
        for (int i = 0; i < bones.length; i++) {
            bones[i] = i * 1.7f;
        }
        PoseStack pose = new PoseStack();
        for (int i = 0; i < 30_000; i++) {
            pose.last().pose().identity();
            arm.place(pose, (i & 1) == 0, bones, 0);
            item.place(pose, (i & 1) == 0, bones, 0);
        }
        long before = threads.getThreadAllocatedBytes(Thread.currentThread().threadId());
        long cpu = threads.getCurrentThreadCpuTime();
        int n = 30_000;
        for (int i = 0; i < n; i++) {
            pose.last().pose().identity();
            arm.place(pose, (i & 1) == 0, bones, 0);
            item.place(pose, (i & 1) == 0, bones, 0);
        }
        return new long[] {(threads.getCurrentThreadCpuTime() - cpu) / n,
            (threads.getThreadAllocatedBytes(Thread.currentThread().threadId()) - before) / n};
    }

    @Test
    void placingAnArmAndItsItemMakesNoGarbage() {
        long[] before = cost(HandClipRigTest::referenceArm, HandClipRigTest::referenceItem);
        long[] after = cost(HandClipRig::placeArm, HandClipRig::placeItem);
        System.out.println("MEASURE HandClipRig per arm, before: " + before[0] + " ns, " + before[1] + " B; after: " + after[0]
            + " ns, " + after[1] + " B");
        assertTrue(after[1] <= 16, "heap bytes per arm: " + after[1]);
        assertTrue(before[1] >= 100, "the version it replaced made garbage: " + before[1]);
    }
}
