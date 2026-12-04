package dev.kuruma.features.client;

import com.mojang.blaze3d.vertex.PoseStack;
import org.joml.Matrix4f;
import org.joml.Quaternionf;

/**
 * The swing of an item that hangs from the hand, such as a lantern (ADR-0443): two angles that follow the camera and the body
 * the way a weight on a short cord does. The table of the hand clips names the items and gives the numbers
 * ({@link HandTuning.Physics}); the model below is written from how a damped pendulum behaves, not taken from any mod's code.
 *
 * <ul>
 *   <li>Pitch ({@link #pitch()}, about the view's x axis, positive swings the weight away from the player): the weight tries
 *       to hang along the world's down, which in the view is the camera's pitch; it also gets a kick when the player leaves
 *       the ground and when the player lands.</li>
 *   <li>Roll ({@link #roll()}, about the view's forward axis, positive swings it to the right): a change in how fast the
 *       camera turns pushes the weight the other way, as a turn of the hand does to a weight on a cord.</li>
 * </ul>
 *
 * <p>Both angles are springs of strength {@code gravity} with damping {@code 2.2 / speed} per second, kept within
 * {@code ±limit} degrees. The state is stepped once a frame in sub-steps, with no allocation. Render thread only.
 */
final class HandPendulum {

    /** The numbers one item's swing has in the table. Degrees; {@code force}, {@code cameraSens}, {@code speed} are factors. */
    record Spec(float limit, float force, float speed, float cameraSens, float gravity) {}

    /** The longest time one {@link #step} follows, seconds (a stalled frame must not throw the weight about). */
    static final float MAX_DT = 0.25f;
    private static final float SUB_STEP = 1.0f / 120.0f;
    /** The most the camera's turn may change by in one frame, degrees per second. */
    private static final float MAX_TURN_CHANGE = 1500.0f;
    private static final float REST_EPS = 2.5e-4f;

    private float pitch;
    private float roll;
    private float pitchSpeed;
    private float rollSpeed;
    private float lastYaw = Float.NaN;
    private float lastTurn;
    private float lastRise;
    private boolean lastGround = true;
    private boolean primed;

    private static final Quaternionf VIEW = new Quaternionf();
    private static final Quaternionf FRAME = new Quaternionf();
    private static final Quaternionf LOCAL = new Quaternionf();

    /** Forgets the swing: the weight hangs still. */
    void reset() {
        pitch = 0;
        roll = 0;
        pitchSpeed = 0;
        rollSpeed = 0;
        lastYaw = Float.NaN;
        lastTurn = 0;
        lastRise = 0;
        lastGround = true;
        primed = false;
    }

    float pitch() {
        return pitch;
    }

    float roll() {
        return roll;
    }

    /**
     * Moves the swing on by {@code dt} seconds.
     *
     * @param yaw the camera's yaw, degrees (positive turns to the right)
     * @param cameraPitch the camera's pitch, degrees (positive looks down)
     * @param rise the player's vertical speed, blocks per tick
     * @param onGround whether the player stands
     */
    void step(float dt, float yaw, float cameraPitch, float rise, boolean onGround, Spec spec) {
        if (!(dt > 0.0f) || !Float.isFinite(yaw) || !Float.isFinite(cameraPitch)) {
            return;
        }
        dt = Math.min(dt, MAX_DT);
        float limit = Math.max(spec.limit, 0.0f);
        float kick = spec.force * 10.0f;
        if (!primed || Float.isNaN(lastYaw)) {
            lastYaw = yaw;
            lastRise = rise;
            lastGround = onGround;
            lastTurn = 0;
            primed = true;
        }
        float turned = wrap(yaw - lastYaw);
        lastYaw = yaw;
        float turn = turned / dt;
        float change = Math.max(-MAX_TURN_CHANGE, Math.min(MAX_TURN_CHANGE, turn - lastTurn));
        lastTurn = turn;
        // The weight lags the hand: a turn that speeds up to the right pushes it to the left.
        rollSpeed -= change * spec.cameraSens * kick * 2.0f;
        if (lastGround && !onGround && rise > 0.05f) {
            pitchSpeed -= 150.0f * kick;
        } else if (!lastGround && onGround) {
            pitchSpeed += 200.0f * kick;
        }
        lastGround = onGround;
        lastRise = rise;
        float target = Math.max(-limit, Math.min(limit, cameraPitch));
        float damping = 2.2f / Math.max(spec.speed, 0.001f);
        for (float left = dt; left > 0.0f; left -= SUB_STEP) {
            float h = Math.min(SUB_STEP, left);
            pitchSpeed += ((target - pitch) * spec.gravity - damping * pitchSpeed) * h;
            rollSpeed += (-roll * spec.gravity - damping * rollSpeed) * h;
            pitch += pitchSpeed * h;
            roll += rollSpeed * h;
            if (pitch > limit) {
                pitch = limit;
                pitchSpeed = pitchSpeed > 0.0f ? -pitchSpeed * 0.025f : pitchSpeed;
            } else if (pitch < -limit) {
                pitch = -limit;
                pitchSpeed = pitchSpeed < 0.0f ? -pitchSpeed * 0.025f : pitchSpeed;
            }
            if (roll > limit) {
                roll = limit;
                rollSpeed = rollSpeed > 0.0f ? -rollSpeed * 0.025f : rollSpeed;
            } else if (roll < -limit) {
                roll = -limit;
                rollSpeed = rollSpeed < 0.0f ? -rollSpeed * 0.025f : rollSpeed;
            }
        }
        if (!Float.isFinite(pitch) || !Float.isFinite(roll) || !Float.isFinite(pitchSpeed) || !Float.isFinite(rollSpeed)) {
            reset();
            return;
        }
        if (Math.abs(roll) < REST_EPS && Math.abs(rollSpeed) < REST_EPS) {
            roll = 0;
            rollSpeed = 0;
        }
    }

    private static float wrap(float degrees) {
        float wrapped = degrees % 360.0f;
        if (wrapped >= 180.0f) {
            wrapped -= 360.0f;
        } else if (wrapped < -180.0f) {
            wrapped += 360.0f;
        }
        return wrapped;
    }

    /**
     * Swings the origin of {@code pose}'s frame (the point the item hangs from) by {@code pitch} about the view's x axis and
     * {@code roll} about its forward axis. The turn is made in the view's frame, so it is carried into the frame the pose has
     * now.
     */
    static void swing(PoseStack pose, float pitch, float roll) {
        if (pitch == 0.0f && roll == 0.0f) {
            return;
        }
        Matrix4f now = pose.last().pose();
        now.getNormalizedRotation(FRAME);
        VIEW.rotationZYX((float) Math.toRadians(roll), 0.0f, (float) Math.toRadians(pitch));
        LOCAL.set(FRAME).conjugate().mul(VIEW).mul(FRAME);
        pose.mulPose(LOCAL);
    }
}
