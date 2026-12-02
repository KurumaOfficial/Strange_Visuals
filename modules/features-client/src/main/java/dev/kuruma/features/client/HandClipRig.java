package dev.kuruma.features.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import org.joml.Quaternionf;
import org.joml.Vector3f;

/**
 * The first-person arm rig the hand clips are written for (ADR-0307): a player's arm hanging from a shoulder pivot that
 * sits right (or left) of the eye, below it and ahead of it, laid forward by a rest rotation, with a grip at the
 * hand (the item is placed by vanilla's own turn of an item in a hand, moved by the grip's bone). A clip's rotation (degrees) and position (pixels) are added to the arm's rest pose; the grip's own rotation
 * and position move the held item against the arm.
 *
 * <p>The rig's numbers are the arm bones of the clips' model. The arm model part has its y down, so a bone's
 * rotation is its angles as they are ({@code +x, +y, +z}: about x a negative angle lifts the hand forward, about y a
 * positive one turns it out and a negative one in, about z a negative one rolls a right arm in) and a position is
 * ({@code x, -y, z}); the signs are those the {@code attack_1} and {@code eat_loop} clips need for the hand to wind up
 * outward and cut inward, and to rise to the face ({@code HandClipRigTest}).
 */
final class HandClipRig {

    /** Values of one arm in a pose: arm rotation, arm position, grip rotation, grip position. */
    static final int ARM_VALUES = 12;

    /** Where an arm's pose starts in a clip pose array: the right arm first. */
    static int offset(boolean right) {
        return right ? 0 : ARM_VALUES;
    }

    // Shoulder pivot in the arm model part's frame, pixels, origin at the eye, y down: right arm first.
    private static final float PIVOT_X = 11.0f;
    private static final float PIVOT_Y = 11.4f;
    private static final float PIVOT_Z = -7.0f;
    // The arm's rest rotation in degrees.
    private static final float REST_X = -100.0398f;
    private static final float REST_Y = 6.4619f;
    private static final float REST_Z = 8.5632f;

    /** Half a turn about z, from the view's frame to the arm part's frame; the same for every arm and frame. */
    private static final Quaternionf FLIP = Axis.ZP.rotation((float) Math.PI);
    /** The vanilla third-person turn that lays an item along the hand (about x, then y); the same for every arm and frame. */
    private static final Quaternionf ATTACH = Axis.XP.rotationDegrees(-90.0f).mul(Axis.YP.rotationDegrees(180.0f));
    /** The item's turning point in the hand for the right arm and the left, already laid by {@link #ATTACH}. */
    private static final Vector3f ORIGIN_RIGHT = attached(1.0f);
    private static final Vector3f ORIGIN_LEFT = attached(-1.0f);
    /** The turn of the clip's values, rewritten by every call (the rig runs on the render thread only; ADR-0351). */
    private static final Quaternionf TURN = new Quaternionf();

    private HandClipRig() {
    }

    private static Vector3f attached(float side) {
        return ATTACH.transform(new Vector3f(side / 16.0f, 0.125f, -0.625f));
    }

    /**
     * Moves {@code pose} from the view to the arm's shoulder pivot, turned by its rest rotation and the clip's
     * values {@code bones[at..at+5]}: rotation then position. Render thread only.
     */
    static void placeArm(PoseStack pose, boolean right, float[] bones, int at) {
        placeArm(pose, right, bones, at, null);
    }

    /**
     * As {@link #placeArm(PoseStack, boolean, float[], int)}, with the arm's tuning ({@link HandTuning#armValues}): the
     * move is made before the shoulder is reached, in the model's frame, and the turn and size after the clip's, about the
     * shoulder. {@code tune} may be {@code null}.
     */
    static void placeArm(PoseStack pose, boolean right, float[] bones, int at, float[] tune) {
        float side = right ? -1.0f : 1.0f;
        // The model part's frame has x to the player's left and y down; the view's has x to the right, y up.
        pose.mulPose(FLIP);
        if (tune != null) {
            pose.translate(tune[0], tune[1], tune[2]);
        }
        pose.translate((side * PIVOT_X + bones[at + 3]) / 16.0f, (PIVOT_Y - bones[at + 4]) / 16.0f,
            (PIVOT_Z + bones[at + 5]) / 16.0f);
        float restY = right ? -REST_Y : REST_Y;
        float restZ = right ? -REST_Z : REST_Z;
        pose.mulPose(TURN.rotationZYX(
            (float) Math.toRadians(restZ + bones[at + 2]),
            (float) Math.toRadians(restY + bones[at + 1]),
            (float) Math.toRadians(REST_X + bones[at])));
        if (tune != null) {
            if (tune[3] != 0.0f || tune[4] != 0.0f || tune[5] != 0.0f) {
                pose.mulPose(TURN.rotationXYZ((float) Math.toRadians(tune[3]), (float) Math.toRadians(tune[4]),
                    (float) Math.toRadians(tune[5])));
            }
        }
    }

    /**
     * From the arm's frame to the frame the item is drawn in: the grip's own position and rotation (about the hand), then the
     * vanilla third-person turn that lays an item along the hand. Render thread only.
     */
    static void placeItem(PoseStack pose, boolean right, float[] bones, int at) {
        float side = right ? 1.0f : -1.0f;
        Vector3f origin = right ? ORIGIN_RIGHT : ORIGIN_LEFT;
        pose.translate(bones[at + 9] / 16.0f, -bones[at + 10] / 16.0f, bones[at + 11] / 16.0f);
        pose.translate(origin.x, origin.y, origin.z);
        pose.mulPose(TURN.rotationZYX(
            (float) Math.toRadians(bones[at + 8]),
            (float) Math.toRadians(bones[at + 7]),
            (float) Math.toRadians(bones[at + 6])));
        pose.translate(-origin.x, -origin.y, -origin.z);
        pose.mulPose(ATTACH);
        pose.translate(side / 16.0f, 0.125f, -0.625f);
    }
}
