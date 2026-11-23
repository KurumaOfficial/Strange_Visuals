package dev.kuruma.features.client;

/** Visual scales for the focused slot, the last pressed slot and the carried item. */
final class InventoryItemMotion {

    private static final long POP_DURATION = 500_000_000L;
    private static final double MAX_STEP = 1.0 / 60.0;
    private final Spring focus = new Spring(1500.0, 42.0);
    private final Spring carried = new Spring(1250.0, 40.0);
    private int focusedSlot = -1;
    private int pressedSlot = -1;
    private long pressedAt;
    private long lastFrame;
    private long frameTime;

    void reset() {
        focusedSlot = -1;
        pressedSlot = -1;
        lastFrame = 0;
        focus.reset();
        carried.reset();
    }

    void press(int slot, long now) {
        pressedSlot = slot;
        pressedAt = now;
    }

    void frame(int slot, boolean carrying, long now) {
        if (slot != focusedSlot) {
            focusedSlot = slot;
            focus.reset();
        }
        frameTime = now;
        double elapsed = lastFrame == 0 ? 0.0 : Math.min(0.05, (now - lastFrame) * 1.0e-9);
        lastFrame = now;
        focus.advance(focusedSlot >= 0 ? 1.0 : 0.0, elapsed);
        carried.advance(carrying ? 1.0 : 0.0, elapsed);
    }

    float slotScale(int slot) {
        float focusGrowth = focusedSlot == slot ? (float) focus.position * 0.07f : 0.0f;
        float clickGrowth = pressedSlot == slot ? clickGrowth() * 0.34f : 0.0f;
        return 1.0f + focusGrowth + clickGrowth;
    }

    float cursorScale() {
        if (carried.position < 0.001) {
            return 1.0f;
        }
        float breathing = (float) Math.sin(frameTime * 1.0e-9 / 0.19) * 0.035f;
        return 1.0f + (float) carried.position * (0.22f + breathing) + clickGrowth() * 0.16f;
    }

    private float clickGrowth() {
        long age = frameTime - pressedAt;
        if (pressedSlot < 0 || age < 0 || age >= POP_DURATION) {
            return 0.0f;
        }
        float progress = age / (float) POP_DURATION;
        if (progress < 0.16f) {
            float rise = progress / 0.16f;
            return rise * rise * (3.0f - 2.0f * rise);
        }
        float fall = (progress - 0.16f) / 0.84f;
        float remaining = 1.0f - fall;
        return remaining * remaining * (1.0f + 0.22f * (float) Math.sin(fall * 2.0 * Math.PI));
    }

    private static final class Spring {
        final double stiffness;
        final double damping;
        double position;
        double speed;

        Spring(double stiffness, double damping) {
            this.stiffness = stiffness;
            this.damping = damping;
        }

        void reset() {
            position = 0.0;
            speed = 0.0;
        }

        void advance(double target, double elapsed) {
            if (elapsed <= 0.0 || position == target && speed == 0.0) {
                return;
            }
            double slice = Math.min(elapsed, MAX_STEP);
            double drag = 1.0 - damping * slice;
            int updates = (int) Math.ceil(elapsed / slice);
            for (int i = 0; i < updates; i++) {
                speed = (speed + (target - position) * stiffness * slice) * drag;
                position += speed * slice;
            }
            if (Math.abs(target - position) < 0.0005 && Math.abs(speed) < 0.0005) {
                position = target;
                speed = 0.0;
            }
        }
    }
}
