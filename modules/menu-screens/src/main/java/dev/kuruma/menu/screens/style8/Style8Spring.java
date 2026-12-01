package dev.kuruma.menu.screens.style8;

/**
 * A value that follows a target as a damped spring: it overshoots a little and settles, the way the
 * menu's rows and icons move when the pointer comes and goes.
 */
final class Style8Spring {

    /** The longest slice of time stepped at once, in seconds. */
    private static final double SLICE = 1.0 / 60.0;
    private static final double SETTLED = 0.0005;

    private final double stiffness;
    private final double damping;
    private double value;
    private double velocity;

    Style8Spring(double stiffness, double damping) {
        this.stiffness = stiffness;
        this.damping = damping;
    }

    /** Moves towards {@code target} for {@code seconds}, in slices no longer than 1/60 s. */
    void step(double target, double seconds) {
        int slices = Math.max(1, (int) Math.ceil(seconds / SLICE));
        double dt = Math.min(seconds, SLICE);
        for (int i = 0; i < slices; i++) {
            velocity += (target - value) * stiffness * dt;
            velocity -= velocity * Math.min(1.0, damping * dt);
            value += velocity * dt;
        }
        if (Math.abs(target - value) < SETTLED && Math.abs(velocity) < SETTLED) {
            value = target;
            velocity = 0.0;
        }
    }

    float get() {
        return (float) value;
    }
}
