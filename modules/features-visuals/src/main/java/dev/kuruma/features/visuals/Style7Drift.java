package dev.kuruma.features.visuals;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

/**
 * The seventh style's ambient particles: specks drifting in the air around the player. Each is pulled
 * towards a point a few blocks from it, swayed by a slow wobble, sinks a little, and picks a new
 * point when it arrives; it lives five seconds, fading in and out, and is let go when it is more
 * than thirty blocks away. They are drawn as sprites or as turning wireframe cubes.
 */
final class Style7Drift {

    static final int CAPACITY = 200;
    static final double LIFETIME = 5.0;
    static final double SPAWN_RADIUS = 22.0;
    static final double SPAWN_HEIGHT = 14.0;
    static final double DESPAWN_SQR = 900.0;
    static final double TARGET_RANGE = 3.2;
    static final double MAX_FRAME = 0.1;
    static final double STEP = 1.0 / 120.0;
    private static final long RETARGET_NANOS = 700_000_000L;

    /** One speck. */
    static final class Speck {
        double x;
        double y;
        double z;
        double targetX;
        double targetY;
        double targetZ;
        double vx;
        double vy;
        double vz;
        final long born;
        long retargeted;
        final float baseSize;
        final double drift;
        float rotation;
        float spin;
        float alpha;
        float size;

        Speck(double[] at, double[] target, double[] velocity, long born, float baseSize, double drift, float rotation,
              float spin) {
            this.x = at[0];
            this.y = at[1];
            this.z = at[2];
            this.targetX = target[0];
            this.targetY = target[1];
            this.targetZ = target[2];
            this.vx = velocity[0];
            this.vy = velocity[1];
            this.vz = velocity[2];
            this.born = born;
            this.retargeted = born;
            this.baseSize = baseSize;
            this.drift = drift;
            this.rotation = rotation;
            this.spin = spin;
        }
    }

    private final List<Speck> specks = new ArrayList<>();
    private long last;
    private double carry;

    List<Speck> specks() {
        return specks;
    }

    void clear() {
        specks.clear();
        last = 0L;
        carry = 0.0;
    }

    /** Brings the specks to {@code now} around a player at {@code (px, py, pz)}; {@code amount} is the setting. */
    void update(long now, double px, double py, double pz, double amount) {
        if (last == 0L) {
            last = now;
            return;
        }
        double dt = Math.min(Math.max(now - last, 0L) / 1.0e9, MAX_FRAME);
        carry += dt * amount * 10.0;
        while (carry >= 1.0) {
            spawn(now, px, py, pz);
            carry -= 1.0;
        }
        for (int i = specks.size() - 1; i >= 0; i--) {
            if (!advance(specks.get(i), px, py, pz, now, dt)) {
                specks.remove(i);
            }
        }
        last = now;
    }

    private void spawn(long now, double px, double py, double pz) {
        if (specks.size() >= CAPACITY) {
            return;
        }
        ThreadLocalRandom random = ThreadLocalRandom.current();
        double angle = random.nextDouble() * Math.PI * 2.0;
        double radius = Math.sqrt(random.nextDouble()) * SPAWN_RADIUS;
        double[] at = {px + Math.cos(angle) * radius, py + (random.nextDouble() - 0.5) * SPAWN_HEIGHT,
            pz + Math.sin(angle) * radius};
        specks.add(new Speck(at, around(at), new double[] {(random.nextDouble() - 0.5) * 0.36,
            (random.nextDouble() - 0.5) * 0.36, (random.nextDouble() - 0.5) * 0.36}, now,
            (float) random.nextDouble(0.16, 0.22), random.nextDouble() * Math.PI * 2.0,
            random.nextFloat() * (float) (Math.PI * 2), (float) random.nextDouble(-0.65, 0.65)));
    }

    private static double[] around(double[] at) {
        ThreadLocalRandom random = ThreadLocalRandom.current();
        return new double[] {at[0] + (random.nextDouble() - 0.5) * TARGET_RANGE,
            at[1] + (random.nextDouble() - 0.5) * TARGET_RANGE, at[2] + (random.nextDouble() - 0.5) * TARGET_RANGE};
    }

    /** One speck's frame; false when it is over. */
    static boolean advance(Speck s, double px, double py, double pz, long now, double dt) {
        double age = Math.max(now - s.born, 0L) / 1.0e9;
        if (age >= LIFETIME) {
            return false;
        }
        double dx = px - s.x;
        double dy = py - s.y;
        double dz = pz - s.z;
        if (dx * dx + dy * dy + dz * dz > DESPAWN_SQR) {
            return false;
        }
        float life = clamp((float) (age / LIFETIME));
        float appear = smootherstep(clamp(life / 0.14f));
        float vanish = smootherstep(clamp((1.0f - life) / 0.3f));
        float shrink = 1.0f - smootherstep(clamp((life - 0.68f) / 0.32f)) * 0.35f;
        float breath = 1.0f + (float) Math.sin(age * 2.1 + s.drift) * 0.035f;
        s.alpha = appear * vanish;
        s.size = s.baseSize * (0.72f + appear * 0.28f) * shrink * breath;
        int steps = Math.max(1, (int) Math.ceil(dt / STEP));
        double step = dt / steps;
        for (int i = 0; i < steps; i++) {
            move(s, age, life, step);
        }
        double tx = s.targetX - s.x;
        double ty = s.targetY - s.y;
        double tz = s.targetZ - s.z;
        if (life <= 0.82f && tx * tx + ty * ty + tz * tz < 0.36 && now - s.retargeted > RETARGET_NANOS) {
            double[] next = around(new double[] {s.x, s.y, s.z});
            s.targetX = next[0];
            s.targetY = next[1];
            s.targetZ = next[2];
            s.retargeted = now;
        }
        return true;
    }

    private static void move(Speck s, double age, float life, double dt) {
        double tx = s.targetX - s.x;
        double ty = s.targetY - s.y;
        double tz = s.targetZ - s.z;
        float late = clamp((life - 0.78f) / 0.22000003f);
        double calm = 1.0 - late * 0.65;
        double phase = s.drift;
        double wx = Math.sin(age * 0.85 + phase) * 0.055;
        double wy = Math.sin(age * 0.62 + phase * 1.7) * 0.55 * 0.055;
        double wz = Math.cos(age * 0.78 + phase * 0.73) * 0.055;
        s.vx += tx * 1.08 * calm * dt + wx * dt;
        s.vy += ty * 1.08 * calm * dt + wy * dt - 0.144 * calm * dt;
        s.vz += tz * 1.08 * calm * dt + wz * dt;
        double top = 0.54 * Math.max(calm, 0.35);
        double speed = s.vx * s.vx + s.vy * s.vy + s.vz * s.vz;
        if (speed > top * top) {
            double scale = top / Math.sqrt(speed);
            s.vx *= scale;
            s.vy *= scale;
            s.vz *= scale;
        }
        double keep = Math.exp(-0.3 * dt);
        s.vx *= keep;
        s.vy *= keep;
        s.vz *= keep;
        s.x += s.vx * dt;
        s.y += s.vy * dt;
        s.z += s.vz * dt;
        s.rotation += s.spin * (float) dt * (float) calm;
        s.spin *= (float) Math.exp(-0.08 * dt);
    }

    private static float clamp(float value) {
        return Math.min(Math.max(value, 0.0f), 1.0f);
    }

    static float smootherstep(float t) {
        return t * t * t * (t * (t * 6.0f - 15.0f) + 10.0f);
    }
}
