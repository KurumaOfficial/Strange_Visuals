package dev.kuruma.features.visuals;

import static dev.kuruma.api.anim.Smoothstep.smooth;

import java.util.Random;
import org.joml.Matrix4f;
import org.joml.Vector3f;

/**
 * The drone scene's timing and piece placement (ADR-0271): a drone comes in from the side, low and fast, hits the
 * ground where the target died, and breaks apart: the front fuselage is gone, the wings' outer parts and the tail
 * fly off, skin plates scatter; soot, a crater and thrown soil lie where it hit. The shader places each of the model's
 * twelve pieces by a matrix; this class computes them for a scene time. Numbers and path are this client's own.
 */
final class ShahedRig {

    /** Seconds of the scene, and the second of the hit. */
    static final float DURATION = 8.0f;
    static final float HIT = 2.7f;
    private static final float START_DISTANCE = 44.0f;
    private static final float START_HEIGHT = 17.0f;
    private static final float END_HEIGHT = 0.5f;
    private static final float GRAVITY = 9.8f;
    private static final float FLOOR = 0.12f;
    private static final int PIECES = DroneShape.PIECES;

    final float seed;
    /** Horizontal unit direction from the hit point to where the drone starts. */
    final Vector3f heading = new Vector3f();
    /** +1 when the drone starts on the viewer's right and flies to the left, -1 the other way. */
    final float side;
    final float paint;
    final Matrix4f[] pieces = new Matrix4f[PIECES];
    private final Vector3f[] plateCentres;
    private final Vector3f[] velocity = new Vector3f[PIECES];
    private final Vector3f[] axis = new Vector3f[PIECES];
    private final float[] omega = new float[PIECES];
    private final Matrix4f hitPose = new Matrix4f();
    private final Matrix4f scratch = new Matrix4f();
    /** Where each piece's middle is at the hit, in the scene; fixed once the hit pose is. */
    private final Vector3f[] hitCentres = new Vector3f[PIECES];
    // scratch for the flight's frame: no vector is made in a frame (ADR-0323)
    private final Vector3f where = new Vector3f();
    private final Vector3f ahead = new Vector3f();
    private final Vector3f axisX = new Vector3f();
    private final Vector3f axisY = new Vector3f();
    private final Vector3f axisZ = new Vector3f();

    // ---- what the shader's block gets for this frame ----------------------------------------------------
    float tau = -1.0f;
    float appear;
    float propAngle;
    /** Radians the blade turns in one second while it flies, for the blur of one frame. */
    float propSpeed;
    float glow;
    float debris;
    /** Opacity of the soot and the crater. */
    float groundAlpha;
    final float scorchRadius;
    final float craterRadius;

    /** @param towardsX @param towardsZ the horizontal direction from the viewer to the target; the drone comes from a side of it */
    ShahedRig(float seed, float towardsX, float towardsZ, DroneShape.Model model) {
        this.seed = seed;
        this.plateCentres = model.plateCentres();
        Random random = new Random(Float.floatToIntBits(seed) * 2654435761L + 11L);
        Vector3f d = new Vector3f(towardsX, 0.0f, towardsZ);
        if (d.lengthSquared() < 1.0e-6f) {
            d.set(0.0f, 0.0f, 1.0f);
        }
        d.normalize();
        Vector3f right = new Vector3f(d).cross(0.0f, 1.0f, 0.0f).normalize();
        side = random.nextBoolean() ? 1.0f : -1.0f;
        heading.set(right).mul(0.93f * side).fma(-0.37f, d).normalize();
        paint = seed > 0.5f ? 1.0f : 0.0f;
        scorchRadius = 3.2f + random.nextFloat() * 0.6f;
        craterRadius = 1.3f + random.nextFloat() * 0.3f;
        for (int i = 0; i < PIECES; i++) {
            pieces[i] = new Matrix4f();
            axis[i] = new Vector3f(random.nextFloat() - 0.5f, random.nextFloat() - 0.5f, random.nextFloat() - 0.5f).normalize();
            omega[i] = (3.0f + 6.0f * random.nextFloat()) * (random.nextBoolean() ? 1.0f : -1.0f);
            velocity[i] = new Vector3f();
        }
        // the pose at the hit, and where each piece goes from it
        flight(HIT, hitPose);
        Vector3f forward = new Vector3f(hitPose.m00(), hitPose.m01(), hitPose.m02());
        Vector3f lateral = new Vector3f(hitPose.m20(), hitPose.m21(), hitPose.m22());
        velocity[1].set(lateral).mul(5.0f + 2.0f * random.nextFloat()).fma(3.0f, forward).add(0.0f, 5.5f + 2.0f * random.nextFloat(), 0.0f);
        velocity[2].set(lateral).mul(-(5.0f + 2.0f * random.nextFloat())).fma(3.0f, forward).add(0.0f, 5.5f + 2.0f * random.nextFloat(), 0.0f);
        velocity[3].set(forward).mul(2.5f).add(0.0f, 4.0f, 0.0f).fma(random.nextFloat() - 0.5f, lateral);
        for (int i = 4; i < PIECES; i++) {
            float a = random.nextFloat() * (float) (Math.PI * 2.0);
            float speed = 4.0f + 8.0f * random.nextFloat();
            velocity[i].set((float) Math.cos(a) * speed, 4.0f + 6.0f * random.nextFloat(), (float) Math.sin(a) * speed);
        }
        for (int i = 1; i < PIECES; i++) {
            Vector3f centre = i >= 4 ? plateCentres[i - 4] : DroneShape.centre(i);
            hitCentres[i] = hitPose.transformPosition(new Vector3f(centre));
        }
        update(0.0f);
    }

    /** The drone's centre in the scene at time {@code t} (up to the hit). */
    Vector3f position(float t, Vector3f out) {
        float k = Math.clamp(1.0f - t / HIT, 0.0f, 1.0f);
        float distance = START_DISTANCE * k;
        float height = END_HEIGHT + (START_HEIGHT - END_HEIGHT) * (float) Math.pow(k, 1.5);
        return out.set(heading).mul(distance).add(0.0f, height, 0.0f);
    }

    /** The matrix taking the drone's axes (x forward, y up, z to the right) to the scene while it flies. */
    private void flight(float t, Matrix4f out) {
        Vector3f p = position(t, where);
        Vector3f v = position(Math.min(t + 0.02f, HIT + 0.02f), ahead).sub(p);
        if (t >= HIT) {
            // past the hit the path ends: keep the last heading
            position(HIT - 0.04f, p);
            v = position(HIT - 0.02f, ahead).sub(p);
            position(HIT, p);
        }
        if (v.lengthSquared() < 1.0e-8f) {
            v.set(heading).negate();
        }
        // x forward along the path, z to the right wing, y = z x x up: the drone's back is to the sky (ADR-0493)
        Vector3f x = axisX.set(v).normalize();
        Vector3f z = axisZ.set(x).cross(0.0f, 1.0f, 0.0f).normalize();
        Vector3f y = axisY.set(z).cross(x).normalize();
        out.identity().m00(x.x).m01(x.y).m02(x.z).m10(y.x).m11(y.y).m12(y.z).m20(z.x).m21(z.y).m22(z.z)
            .m30(p.x).m31(p.y).m32(p.z);
    }

    /** Sets everything for scene time {@code t}. */
    void update(float t) {
        tau = t < HIT ? -1.0f : t - HIT;
        appear = smooth(0.0f, 1.0f, t);
        propAngle = 130.0f * Math.min(t, HIT + 0.3f);
        propSpeed = t < HIT ? 130.0f : 0.0f;
        float fade = 1.0f - smooth(DURATION - 1.8f, DURATION, t);
        groundAlpha = tau < 0.0f ? 0.0f : Math.min(1.0f, tau * 8.0f) * fade;
        debris = smooth(0.0f, 0.9f, tau);
        glow = tau < 0.0f ? 0.0f : Math.max(0.0f, 1.0f - tau / 3.2f) * fade;
        if (tau < 0.0f) {
            flight(t, scratch);
            for (int i = 0; i < PIECES; i++) {
                if (i <= 3) {
                    pieces[i].set(scratch);
                } else {
                    pieces[i].zero();
                }
            }
            return;
        }
        pieces[0].zero();
        for (int i = 1; i < PIECES; i++) {
            Vector3f at = hitCentres[i];
            // fall: until the middle meets the floor, then a short slide
            float landed = fall(at.y, velocity[i].y);
            float moving = Math.min(tau, landed + 0.25f);
            float dy = velocity[i].y * moving - 0.5f * GRAVITY * moving * moving;
            if (at.y + dy < FLOOR) {
                dy = FLOOR - at.y;
            }
            Matrix4f m = pieces[i];
            m.identity().translate(velocity[i].x * moving, dy, velocity[i].z * moving).translate(at)
                .rotate(omega[i] * moving, axis[i]).translate(-at.x, -at.y, -at.z).mul(hitPose);
        }
    }

    /** Seconds after the hit when a point starting at height {@code y} with upward speed {@code vy} reaches the floor. */
    private static float fall(float y, float vy) {
        float a = 0.5f * GRAVITY;
        float disc = vy * vy + 4.0f * a * (y - FLOOR);
        return disc <= 0.0f ? 0.0f : (vy + (float) Math.sqrt(disc)) / (2.0f * a);
    }
}
