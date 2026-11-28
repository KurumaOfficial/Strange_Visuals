package dev.kuruma.features.visuals;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

/**
 * The seventh style's hit particles: a burst of flat sprites thrown out of the point struck, either
 * flying free and fading ("burst") or falling, bouncing off blocks and settling ("bounce").
 *
 * <p>The simulation is time based (nanoseconds, in steps of 1/120 s, at most 0.12 s per frame) and
 * knows the world only through {@link Ground}, so it runs without a game.
 */
final class Style7Burst {

    enum Physics { BURST, BOUNCE }

    /** Where a segment of travel first meets a block; {@code null} when it meets none. */
    @FunctionalInterface
    interface Ground {
        Hit clip(double fromX, double fromY, double fromZ, double toX, double toY, double toZ);
    }

    /** The point of contact and the unit normal of the face struck. */
    record Hit(double x, double y, double z, int normalX, int normalY, int normalZ) {}

    static final int CAPACITY = 800;
    static final double STEP = 1.0 / 120.0;
    static final double MAX_CATCH_UP = 0.12;
    private static final double GOLDEN_ANGLE = Math.PI * (3.0 - Math.sqrt(5.0));
    private static final double SURFACE_FRICTION = 0.74;
    private static final double GROUND_DRAG = 5.5;
    private static final double SETTLE_FRICTION = 0.72;
    private static final double MIN_BOUNCE_SPEED = 0.24;
    private static final int MAX_BOUNCES = 4;

    /** One sprite. */
    static final class Particle {
        final Physics physics;
        final long born;
        final long lifeNanos;
        final float initialSize;
        final int texture;
        final double drag;
        final double gravity;
        final double fadeStart;
        final double shrink;
        final double restitution;
        double x;
        double y;
        double z;
        double vx;
        double vy;
        double vz;
        float angularVelocity;
        float rotation;
        float impact;
        float alpha;
        float size;
        int bounces;
        boolean grounded;
        long updated;

        Particle(Physics physics, long born, long lifeNanos, float initialSize, int texture, double drag,
                 double gravity, float angularVelocity, double fadeStart, double shrink, double restitution,
                 double[] position, double[] velocity, float rotation) {
            this.physics = physics;
            this.born = born;
            this.updated = born;
            this.lifeNanos = lifeNanos;
            this.initialSize = initialSize;
            this.texture = texture;
            this.drag = drag;
            this.gravity = gravity;
            this.angularVelocity = angularVelocity;
            this.fadeStart = fadeStart;
            this.shrink = shrink;
            this.restitution = restitution;
            this.x = position[0];
            this.y = position[1];
            this.z = position[2];
            this.vx = velocity[0];
            this.vy = velocity[1];
            this.vz = velocity[2];
            this.rotation = rotation;
        }
    }

    private final List<Particle> particles = new ArrayList<>();

    List<Particle> particles() {
        return particles;
    }

    boolean isEmpty() {
        return particles.isEmpty();
    }

    void clear() {
        particles.clear();
    }

    /**
     * Throws {@code count} sprites out of {@code (x, y, z)}.
     *
     * @param speed the throw strength
     * @param gravity the pull of the bounce physics
     * @param lifetime seconds, before the physics' own multiplier
     * @param textures how many textures there are: a negative {@code texture} picks one at random of them
     */
    void spawn(Physics physics, long now, double x, double y, double z, int count, double speed, double gravity,
               float lifetime, float size, int texture, int textures) {
        ThreadLocalRandom random = ThreadLocalRandom.current();
        int amount = Math.max(1, count);
        double phase = random.nextDouble(0.0, Math.PI * 2);
        for (int i = 0; i < amount; i++) {
            double angle = phase + i * GOLDEN_ANGLE + random.nextDouble(-0.09, 0.09);
            double dx;
            double dy;
            double dz;
            double[] velocity;
            double drag;
            double gravityScale;
            double lifeScale;
            double fadeStart;
            double shrink;
            double restitution;
            float spin;
            if (physics == Physics.BURST) {
                double height = 1.0 - 2.0 * ((i + 0.5) / amount);
                double ring = Math.sqrt(Math.max(1.0 - height * height, 0.0));
                double length = Math.sqrt(Math.cos(angle) * ring * Math.cos(angle) * ring + height * height
                    + Math.sin(angle) * ring * Math.sin(angle) * ring);
                dx = Math.cos(angle) * ring / length;
                dy = height / length;
                dz = Math.sin(angle) * ring / length;
                double strength = random.nextDouble(1.5, 2.25) * speed;
                velocity = new double[] {dx * strength, dy * strength + 0.12 * speed, dz * strength};
                drag = random.nextDouble(1.15, 1.65);
                gravityScale = 0.0;
                lifeScale = 0.88;
                fadeStart = 0.48;
                shrink = 0.58;
                restitution = 0.0;
                spin = (float) random.nextDouble(-8.0, 8.0);
            } else {
                double up = random.nextDouble(0.48, 1.05) * speed;
                double out = random.nextDouble(0.9, 1.55) * speed;
                double cos = Math.cos(angle);
                double sin = Math.sin(angle);
                double length = Math.sqrt(cos * 0.78 * cos * 0.78 + 0.62 * 0.62 + sin * 0.78 * sin * 0.78);
                dx = cos * 0.78 / length;
                dy = 0.62 / length;
                dz = sin * 0.78 / length;
                velocity = new double[] {cos * out, up, sin * out};
                drag = random.nextDouble(0.14, 0.28);
                gravityScale = 2.2;
                lifeScale = 1.55;
                fadeStart = 0.7;
                shrink = 0.24;
                restitution = random.nextDouble(0.52, 0.68);
                spin = (float) random.nextDouble(-7.0, 7.0);
            }
            double offset = random.nextDouble(0.035, 0.12);
            double[] position = {
                x + dx * offset + random.nextDouble(-0.025, 0.025),
                y + dy * offset + random.nextDouble(-0.02, 0.025),
                z + dz * offset + random.nextDouble(-0.025, 0.025)};
            float seconds = (float) (lifetime * lifeScale * random.nextDouble(0.88, 1.12));
            long life = (long) (Math.max(seconds, 0.01f) * 1.0e9f);
            particles.add(new Particle(physics, now, life, (float) (size * random.nextDouble(0.82, 1.18)),
                texture >= 0 ? texture : random.nextInt(Math.max(1, textures)), drag,
                gravity * gravityScale * random.nextDouble(0.92, 1.08), spin, fadeStart, shrink, restitution,
                position, velocity, (float) (random.nextFloat() * Math.PI * 2.0)));
        }
        if (particles.size() > CAPACITY) {
            particles.subList(0, particles.size() - CAPACITY).clear();
        }
    }

    /** Moves every sprite to {@code now}, works out how it looks and drops the ones that are done. */
    void update(long now, Ground ground) {
        int kept = 0;
        for (int i = 0; i < particles.size(); i++) {
            Particle p = particles.get(i);
            long age = Math.max(now - p.born, 0L);
            if (age >= p.lifeNanos) {
                continue;
            }
            if (kept != i) {
                particles.set(kept, p);
            }
            kept++;
            double t = Math.min(Math.max((double) age / p.lifeNanos, 0.0), 1.0);
            double dt = Math.min(Math.max(now - p.updated, 0L) / 1.0e9, MAX_CATCH_UP);
            p.updated = now;
            advance(p, dt, ground);
            double appear = smooth(clamp(t / 0.1));
            double fade = smooth(clamp((t - p.fadeStart) / (1.0 - p.fadeStart)));
            double pop = easeOutBack(clamp(t / 0.16));
            p.alpha = (float) clamp(appear * (1.0 - fade));
            p.size = Math.max((float) (p.initialSize * pop * (1.0 - t * p.shrink) * (1.0 + p.impact * 0.16)), 0f);
        }
        if (kept < particles.size()) {
            particles.subList(kept, particles.size()).clear();
        }
    }

    static void advance(Particle p, double dt, Ground ground) {
        double left = dt;
        while (left > 0.0) {
            double step = Math.min(left, STEP);
            if (p.physics == Physics.BURST) {
                fly(p, step);
            } else {
                bounce(p, step, ground);
            }
            p.rotation += p.angularVelocity * (float) step;
            p.angularVelocity *= (float) Math.exp(-0.55 * step);
            p.impact *= (float) Math.exp(-9.0 * step);
            left -= step;
        }
    }

    private static void fly(Particle p, double dt) {
        double keep = Math.exp(-p.drag * dt);
        p.vx *= keep;
        p.vy = (p.vy - p.gravity * dt) * keep;
        p.vz *= keep;
        p.x += p.vx * dt;
        p.y += p.vy * dt;
        p.z += p.vz * dt;
    }

    private static void bounce(Particle p, double dt, Ground ground) {
        if (p.grounded) {
            double keep = Math.exp(-GROUND_DRAG * dt);
            p.vx *= keep;
            p.vy = 0.0;
            p.vz *= keep;
            p.x += p.vx * dt;
            p.z += p.vz * dt;
            return;
        }
        double keep = Math.exp(-p.drag * dt);
        p.vx *= keep;
        p.vy = (p.vy - p.gravity * dt) * keep;
        p.vz *= keep;
        double nx = p.x + p.vx * dt;
        double ny = p.y + p.vy * dt;
        double nz = p.z + p.vz * dt;
        Hit hit = ground.clip(p.x, p.y, p.z, nx, ny, nz);
        if (hit == null) {
            p.x = nx;
            p.y = ny;
            p.z = nz;
            return;
        }
        double gap = Math.max(0.012, p.initialSize * 0.58);
        p.x = hit.x() + hit.normalX() * gap;
        p.y = hit.y() + hit.normalY() * gap;
        p.z = hit.z() + hit.normalZ() * gap;
        double into = p.vx * hit.normalX() + p.vy * hit.normalY() + p.vz * hit.normalZ();
        if (into >= 0.0) {
            return;
        }
        double sx = (p.vx - hit.normalX() * into) * SURFACE_FRICTION;
        double sy = (p.vy - hit.normalY() * into) * SURFACE_FRICTION;
        double sz = (p.vz - hit.normalZ() * into) * SURFACE_FRICTION;
        double away = -into * p.restitution;
        p.bounces++;
        p.impact = 1.0f;
        p.angularVelocity *= -0.72f;
        boolean floor = hit.normalY() > 0.5;
        if (floor && (away < MIN_BOUNCE_SPEED || p.bounces >= MAX_BOUNCES)) {
            p.vx = sx * SETTLE_FRICTION;
            p.vy = 0.0;
            p.vz = sz * SETTLE_FRICTION;
            p.grounded = true;
        } else {
            p.vx = sx + hit.normalX() * away;
            p.vy = sy + hit.normalY() * away;
            p.vz = sz + hit.normalZ() * away;
        }
    }

    private static double clamp(double value) {
        return Math.min(Math.max(value, 0.0), 1.0);
    }

    static double smooth(double t) {
        return t * t * (3.0 - 2.0 * t);
    }

    static double easeOutBack(double t) {
        double u = t - 1.0;
        return 1.0 + 2.70158 * u * u * u + 1.70158 * u * u;
    }
}
