package dev.kuruma.features.client.targetrender;

import org.joml.Vector3f;

/**
 * Soup-compatible TargetRender ghost orbit math for one rendered frame.
 *
 * <p>The renderer constructs one instance per frame and reuses it for every ghost and subdivision.
 * {@link #offset} writes into a caller-owned vector so the inner loop does not allocate. All values
 * are world units relative to the target center, and {@code currentStep} runs from the head
 * ({@code 0}) to the tail ({@code baseLength}).</p>
 */
final class TargetGhostOrbit {
    private TargetGhostTrajectory trajectory;
    private int ghosts;
    private int baseLength;
    private float width;
    private float radiusModifier;
    private float halfHeight;
    private float speed;
    private double time;
    private double phaseStep;

    TargetGhostOrbit() {
    }

    TargetGhostOrbit(
        TargetGhostTrajectory trajectory,
        int ghosts,
        int baseLength,
        float width,
        float radiusModifier,
        float halfHeight,
        float speed,
        double time
    ) {
        reset(
            trajectory,
            ghosts,
            baseLength,
            width,
            radiusModifier,
            halfHeight,
            speed,
            time
        );
    }

    void reset(
        TargetGhostTrajectory trajectory,
        int ghosts,
        int baseLength,
        float width,
        float radiusModifier,
        float halfHeight,
        float speed,
        double time
    ) {
        this.trajectory = trajectory;
        this.ghosts = Math.max(1, ghosts);
        this.baseLength = Math.max(1, baseLength);
        this.width = width;
        this.radiusModifier = radiusModifier;
        this.halfHeight = halfHeight;
        this.speed = speed;
        this.time = time;
        this.phaseStep = Math.toRadians(360.0 / this.ghosts);
    }

    /**
     * Returns the angular offset of one ghost around the target.
     *
     * @param ghost zero-based ghost index
     * @return phase shift in radians
     */
    double phaseShift(int ghost) {
        return phaseStep * ghost;
    }

    /**
     * Precomputes the three-axis rotation used by the atomic trajectory.
     *
     * @param ghost zero-based ghost index
     * @param out   destination trig, or {@code null} to allocate one
     * @return rotation trig; identity for non-atomic trajectories
     */
    AtomicTrig atomicTrig(int ghost, AtomicTrig out) {
        AtomicTrig trig = out == null ? new AtomicTrig() : out;
        if (trajectory != TargetGhostTrajectory.ATOMIC) {
            trig.identity();
            return trig;
        }
        double shift = phaseShift(ghost);
        trig.set(
            Math.cos(shift + time * 0.02),
            Math.sin(shift + time * 0.02),
            Math.cos(shift * 1.618 + time * 0.024),
            Math.sin(shift * 1.618 + time * 0.024),
            Math.cos(shift * 2.618 + time * 0.016),
            Math.sin(shift * 2.618 + time * 0.016)
        );
        return trig;
    }

    /**
     * Writes the world-space offset of one ghost vertex.
     *
     * @param ghost       zero-based ghost index
     * @param currentStep position along the trail, {@code 0..baseLength}
     * @param shift       per-ghost phase shift from {@link #phaseShift(int)}
     * @param trig        atomic rotation from {@link #atomicTrig(int)}
     * @param out         destination vector
     */
    void offset(
        int ghost,
        float currentStep,
        double shift,
        AtomicTrig trig,
        Vector3f out
    ) {
        switch (trajectory) {
            case SPIRAL -> spiral(ghost, currentStep, shift, out);
            case ATOMIC -> atomic(ghost, currentStep, shift, trig, out);
            case STANDARD -> standard(ghost, currentStep, out);
        }
    }

    private void spiral(int ghost, float currentStep, double shift, Vector3f out) {
        double radians = (
            (currentStep / 2.0 + time * speed) * baseLength
                + Math.toDegrees(shift)
        ) * Math.PI / 180.0;
        double vertical = Math.sin(
            (time * 2.5 * speed + currentStep * (ghost + halfHeight))
                * 2.0 * Math.PI / 180.0
        ) / 2.0;
        double radius = width * radiusModifier;
        out.set(
            (float) (Math.cos(radians) * radius),
            (float) (halfHeight + vertical),
            (float) (Math.sin(radians) * radius)
        );
    }

    private void standard(int ghost, float currentStep, Vector3f out) {
        int orbit = ghost / 3;
        int perOrbit = (ghosts + 2) / 3;
        double orbitShift = orbit * Math.PI * 2.0 / Math.max(1, perOrbit);
        double radians = (time * speed + currentStep * 0.5) * 0.3 + orbitShift;
        double radius = width * radiusModifier * 0.7;
        double sin = Math.sin(radians) * radius;
        double cos = Math.cos(radians) * radius;
        switch (ghost % 3) {
            case 0 -> out.set((float) sin, (float) (halfHeight + cos), (float) -cos);
            case 1 -> out.set((float) -sin, (float) (halfHeight + sin), (float) -cos);
            default -> out.set((float) sin, (float) (halfHeight - cos), (float) -cos);
        }
    }

    private void atomic(
        int ghost,
        float currentStep,
        double shift,
        AtomicTrig trig,
        Vector3f out
    ) {
        double radians = (time * speed + currentStep * 0.5) * 0.15 + shift;
        double radius = width * radiusModifier;
        double baseX = Math.cos(radians * 2.0 + ghost) * radius;
        double baseY = Math.sin(radians * 2.0 + ghost) * radius;
        double rotatedY = baseY * trig.cosX();
        double rotatedZ = baseY * trig.sinX();
        double rotatedX = baseX * trig.cosY() + rotatedZ * trig.sinY();
        rotatedZ = -baseX * trig.sinY() + rotatedZ * trig.cosY();
        double finalX = rotatedX * trig.cosZ() - rotatedY * trig.sinZ();
        double finalY = rotatedX * trig.sinZ() + rotatedY * trig.cosZ();
        out.set((float) finalX, (float) (halfHeight + finalY), (float) rotatedZ);
    }

    /**
     * Per-ghost atomic rotation trig.
     */
    static final class AtomicTrig {
        private double cosX;
        private double sinX;
        private double cosY;
        private double sinY;
        private double cosZ;
        private double sinZ;

        AtomicTrig() {
            identity();
        }

        void identity() {
            set(1.0, 0.0, 1.0, 0.0, 1.0, 0.0);
        }

        void set(
            double cosX,
            double sinX,
            double cosY,
            double sinY,
            double cosZ,
            double sinZ
        ) {
            this.cosX = cosX;
            this.sinX = sinX;
            this.cosY = cosY;
            this.sinY = sinY;
            this.cosZ = cosZ;
            this.sinZ = sinZ;
        }

        double cosX() {
            return cosX;
        }

        double sinX() {
            return sinX;
        }

        double cosY() {
            return cosY;
        }

        double sinY() {
            return sinY;
        }

        double cosZ() {
            return cosZ;
        }

        double sinZ() {
            return sinZ;
        }
    }
}
