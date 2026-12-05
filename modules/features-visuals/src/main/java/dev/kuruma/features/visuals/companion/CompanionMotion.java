package dev.kuruma.features.visuals.companion;

/**
 * Where a companion is, tick by tick, as a function of the player it follows. A flying one circles
 * the player at a radius and height; a walking one follows behind to one side and stands still when
 * it is near enough; a hopping one does that in hops. Pure arithmetic with fixed storage, so a tick
 * allocates nothing (ADR-0425).
 */
public final class CompanionMotion {

    private static final double FLY_TURN = 0.055;
    private static final double FLY_CHASE = 0.28;
    private static final double FLY_MAX_STEP = 0.9;
    private static final double WALK_BASE = 0.11;
    private static final double WALK_STOP = 0.45;
    private static final double SNAP_DISTANCE = 24.0;
    private static final double HOP_RATE = 0.35;
    private static final double HOP_HEIGHT = 0.4;

    /** Position on the ground (or in the air for a flyer), without the hop. */
    public double x;
    public double y;
    public double z;
    /** Where it faces, in degrees as the game counts yaw. */
    public float yaw;
    /** What the last tick moved it by. */
    public double moveX;
    public double moveY;
    public double moveZ;
    /** How high the hop has lifted it now; zero when it is not hopping. */
    public double hop;

    private double angle;
    private double hopPhase;
    private int ticks;
    private boolean placed;

    /** Forgets where it was; the next step puts it at its place beside the player at once. */
    public void reset() {
        placed = false;
        angle = 0.0;
        hop = 0.0;
        hopPhase = 0.0;
        ticks = 0;
        moveX = 0.0;
        moveY = 0.0;
        moveZ = 0.0;
    }

    public boolean placed() {
        return placed;
    }

    /**
     * How puffed up a pufferfish companion is at {@code seconds}: 0 (flat), 1 (half) or 2 (full), going round
     * once in about 4.7 s - a sine of the time at 1.35 rad/s cut into three equal bands, as the reference does (ADR-0473).
     */
    public static int puff(double seconds) {
        double s = (Math.sin(seconds * 1.35) + 1.0) * 0.5;
        return s < 0.33 ? 0 : s < 0.66 ? 1 : 2;
    }

    /** Whether the creature is standing on something: not while it is up in a hop or flying. */
    public boolean grounded(CompanionKind.Gait gait) {
        return gait != CompanionKind.Gait.FLY && hop < 0.02;
    }

    /**
     * One tick. {@code playerYaw} is the player's body yaw in degrees; {@code radius}, {@code height} and
     * {@code speed} are the settings (blocks, blocks, a multiple).
     */
    public void step(CompanionKind.Gait gait, double px, double py, double pz, float playerYaw, boolean playerGrounded,
                     float radius, float height, float speed) {
        ticks++;
        double fromX = x;
        double fromY = y;
        double fromZ = z;
        if (gait == CompanionKind.Gait.FLY) {
            fly(px, py, pz, radius, height, speed);
        } else {
            walk(gait, px, py, pz, playerYaw, playerGrounded, radius, speed);
        }
        placed = true;
        moveX = x - fromX;
        moveY = y - fromY;
        moveZ = z - fromZ;
    }

    private void fly(double px, double py, double pz, float radius, float height, float speed) {
        angle += FLY_TURN * speed;
        double targetX = px + Math.cos(angle) * radius;
        double targetZ = pz + Math.sin(angle) * radius;
        double targetY = py + height + 0.06 * Math.sin(ticks * 0.11);
        if (!placed) {
            x = targetX;
            y = targetY;
            z = targetZ;
            yaw = (float) Math.toDegrees(angle) + 90.0f;
            return;
        }
        double dx = (targetX - x) * FLY_CHASE;
        double dy = (targetY - y) * FLY_CHASE;
        double dz = (targetZ - z) * FLY_CHASE;
        double length = Math.sqrt(dx * dx + dy * dy + dz * dz);
        if (length > FLY_MAX_STEP) {
            double scale = FLY_MAX_STEP / length;
            dx *= scale;
            dy *= scale;
            dz *= scale;
        }
        x += dx;
        y += dy;
        z += dz;
        if (dx * dx + dz * dz > 1.0e-4) {
            yaw = approach(yaw, (float) Math.toDegrees(Math.atan2(-dx, dz)), 0.3f);
        }
    }

    private void walk(CompanionKind.Gait gait, double px, double py, double pz, float playerYaw, boolean playerGrounded,
                      float radius, float speed) {
        double away = Math.toRadians(playerYaw + 180.0 + 40.0);
        double distance = radius + 0.8;
        double anchorX = px - Math.sin(away) * distance;
        double anchorZ = pz + Math.cos(away) * distance;
        if (!placed) {
            x = anchorX;
            y = py;
            z = anchorZ;
            yaw = playerYaw;
            return;
        }
        double dx = anchorX - x;
        double dz = anchorZ - z;
        double gap = Math.sqrt(dx * dx + dz * dz);
        if (gap > SNAP_DISTANCE) {
            x = anchorX;
            z = anchorZ;
            y = py;
            return;
        }
        boolean moving = gap > WALK_STOP;
        if (moving) {
            double cap = Math.max(WALK_BASE * speed, Math.min(gap * 0.15, 0.4));
            double step = Math.min(cap, gap * 0.5);
            x += dx / gap * step;
            z += dz / gap * step;
            yaw = approach(yaw, (float) Math.toDegrees(Math.atan2(-dx, dz)), 0.35f);
        } else {
            yaw = approach(yaw, (float) Math.toDegrees(Math.atan2(-(px - x), pz - z)), 0.1f);
        }
        if (playerGrounded) {
            y += (py - y) * 0.35;
        }
        if (gait == CompanionKind.Gait.HOP) {
            if (moving || hop > 0.0) {
                double before = hopPhase;
                hopPhase += HOP_RATE;
                if (!moving && Math.floor(hopPhase / Math.PI) > Math.floor(before / Math.PI)) {
                    // Stopped: the hop in the air is finished, then it sits.
                    hopPhase = 0.0;
                    hop = 0.0;
                } else {
                    hop = Math.abs(Math.sin(hopPhase)) * HOP_HEIGHT;
                }
            } else {
                hop = 0.0;
            }
        }
    }

    /** {@code from} turned toward {@code to} by {@code fraction} of the shorter way round, in degrees. */
    static float approach(float from, float to, float fraction) {
        float difference = (to - from) % 360.0f;
        if (difference > 180.0f) {
            difference -= 360.0f;
        } else if (difference < -180.0f) {
            difference += 360.0f;
        }
        return from + difference * fraction;
    }
}
