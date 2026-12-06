package dev.kuruma.features.visuals.companion;

/**
 * The raven's scene (ADR-0483), timed from its start: the raven rises above the head, a flock of ravens of the same
 * picture gathers from a wide ring onto the body and circles it in layers, then breaks outward and fades while the
 * raven comes back. Pure arithmetic over the time since the start; positions are in blocks from the player's feet.
 */
public final class RavenScene {

    public static final long RISE = 1500L;
    public static final long GATHER = 2000L;
    public static final long CIRCLE = 5000L;
    public static final long BURST = 1600L;
    public static final long RETURN = 1400L;
    public static final long LENGTH = RISE + GATHER + CIRCLE + BURST + RETURN;
    public static final int FLOCK = 24;
    /** How high above its usual place the raven is at the top of the rise, in blocks. */
    public static final double LIFT = 1.6;

    private static final double WIDE = 2.6;
    private static final double TIGHT = 0.62;
    private static final double TALL = 1.7;
    private static final double GOLDEN = 0.6180339887;
    private static final long STAGGER = 45L;
    private static final long GROW = 420L;

    private long start = -1L;

    public void start(long now) {
        if (!active(now)) {
            start = now;
        }
    }

    public void stop() {
        start = -1L;
    }

    public boolean active(long now) {
        return start >= 0L && now - start < LENGTH;
    }

    /** Time since the start, or {@code -1} when the scene is not playing. */
    public long elapsed(long now) {
        return active(now) ? now - start : -1L;
    }

    /** How far up the raven is, 0 at its usual place and 1 at {@link #LIFT}: up during the rise, down in the return. */
    public static float rise(long elapsed) {
        if (elapsed < 0L) {
            return 0.0f;
        }
        long back = LENGTH - RETURN;
        if (elapsed < RISE) {
            return ease(elapsed / (float) RISE);
        }
        if (elapsed < back) {
            return 1.0f;
        }
        return 1.0f - ease(Math.min(1.0f, (elapsed - back) / (float) RETURN));
    }

    /** How thick the dark smoke about the body is, 0 to 1: it rises while the flock gathers and goes with the burst. */
    public static float smoke(long elapsed) {
        if (elapsed < RISE || elapsed >= LENGTH - RETURN) {
            return 0.0f;
        }
        long in = elapsed - RISE;
        if (in < GATHER) {
            return ease(in / (float) GATHER);
        }
        in -= GATHER;
        if (in < CIRCLE) {
            return 1.0f;
        }
        return 1.0f - ease((in - CIRCLE) / (float) BURST);
    }

    /**
     * Where the {@code index}th raven of the flock is: fills {@code out} with x, y, z from the feet, the way it faces
     * (degrees, the game's yaw) and its size (0 to 1); {@code false} when it is not shown at that time.
     */
    public static boolean bird(int index, long elapsed, double[] out) {
        long appear = RISE + index * STAGGER;
        if (elapsed < appear || elapsed >= LENGTH - RETURN) {
            return false;
        }
        double t = elapsed / 1000.0;
        double layer = (index * GOLDEN) % 1.0;
        double turn = index % 3 == 0 ? -1.0 : 1.0;
        double spin = 2.2 + 0.5 * ((index * 7) % 5) / 4.0;
        double angle = index * (Math.PI * 2.0 / FLOCK) + turn * spin * t;
        double gather = ease(Math.min(1.0f, (elapsed - RISE) / (float) GATHER));
        double radius = WIDE + (TIGHT - WIDE) * gather;
        radius *= 0.8 + 0.45 * Math.sin(layer * Math.PI);
        double y = 0.15 + layer * TALL + Math.sin(t * 3.3 + index) * 0.08;
        double size = ease(Math.min(1.0f, (elapsed - appear) / (float) GROW));
        long burstStart = RISE + GATHER + CIRCLE;
        double outward = 0.0;
        if (elapsed >= burstStart) {
            double burst = ease((elapsed - burstStart) / (float) BURST);
            outward = burst;
            radius += 9.0 * burst;
            y += 2.4 * burst + Math.sin(index * 1.7) * burst;
            size *= 1.0 - burst;
        }
        double x = Math.cos(angle) * radius;
        double z = Math.sin(angle) * radius;
        // Along the ring while circling, straight out from the body as it breaks.
        double dx = -Math.sin(angle) * turn * (1.0 - outward) + Math.cos(angle) * outward;
        double dz = Math.cos(angle) * turn * (1.0 - outward) + Math.sin(angle) * outward;
        out[0] = x;
        out[1] = y;
        out[2] = z;
        out[3] = Math.toDegrees(Math.atan2(-dx, dz));
        out[4] = size;
        return size > 0.01;
    }

    private static float ease(float p) {
        float c = Math.max(0.0f, Math.min(1.0f, p));
        return c * c * (3.0f - 2.0f * c);
    }
}
