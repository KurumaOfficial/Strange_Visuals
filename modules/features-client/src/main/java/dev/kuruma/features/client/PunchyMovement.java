package dev.kuruma.features.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.HumanoidArm;
import org.joml.Quaternionf;

/** The independent arm cycles from Punchy's procedural walking and sprinting. */
final class PunchyMovement {

    private static final float MAX_FRAME = 1.0f / 30.0f;
    private static final float MODEL_UNIT = 1.0f / 16.0f;
    // The phases include harmonics in fifths, so five turns wrap all of them together.
    private static final float PHASE_PERIOD = (float) (5.0 * Math.TAU);
    private static final float REST = 0.001f;
    private static final float SPRINT_INWARD = (float) Math.toRadians(25.0);

    private final Cycle walk = new Cycle(0.35f, 0.60f, 5.31f, 8.13f, 0.60f);
    private final Cycle sprint = new Cycle(0.07f, 0.35f, 6.63f, 9.69f, 0.52f);
    private final Quaternionf rotation = new Quaternionf();
    private long lastFrame;
    private boolean draw;

    void reset() {
        lastFrame = 0;
        draw = false;
        walk.reset();
        sprint.reset();
    }

    void sample(long now, float strafe, float forward, float stride, boolean sprinting, boolean available) {
        if (!available) {
            reset();
            return;
        }
        float elapsed = lastFrame == 0 ? 0 : Math.clamp((now - lastFrame) * 1.0e-9f, 0, MAX_FRAME);
        lastFrame = now;
        advance(elapsed, strafe, forward, stride, sprinting);
    }

    void advance(float elapsed, float strafe, float forward, float stride, boolean sprinting) {
        float move = Math.clamp(Math.max(Mth.sqrt(strafe * strafe + forward * forward), stride), 0.0f, 1.0f);
        boolean running = sprinting && (forward > 0.1f || stride > 0.05f);
        walk.advance(elapsed, move > 0.02f, move, false);
        sprint.advance(elapsed, running, Math.clamp(stride * 1.6f, 0.0f, 1.0f), true);
        draw = walk.blend > 0 || sprint.blend > 0;
    }

    void apply(PoseStack pose, HumanoidArm side, float equipProgress) {
        if (!draw) {
            return;
        }
        float equipWeight = 1.0f - smooth(Math.clamp(equipProgress, 0.0f, 1.0f));
        if (equipWeight == 0) {
            return;
        }
        Arm motion = side == HumanoidArm.LEFT ? walk.left : walk.right;
        Arm run = side == HumanoidArm.LEFT ? sprint.left : sprint.right;
        float sprintWeight = smooth(sprint.blend) * smooth(sprint.speed);
        float pitch = mix(motion.pitch, run.pitch, sprintWeight) * equipWeight;
        float yaw = mix(motion.yaw, run.yaw, sprintWeight) * equipWeight;
        float roll = mix(motion.roll, run.roll, sprintWeight) * equipWeight;
        pose.mulPose(rotation.rotationXYZ(pitch, yaw, roll));
        pose.translate(mix(motion.side, run.side, sprintWeight) * equipWeight * MODEL_UNIT,
            mix(motion.up, run.up, sprintWeight) * equipWeight * MODEL_UNIT,
            -mix(motion.forward, run.forward, sprintWeight) * equipWeight * MODEL_UNIT);
    }

    private static float mix(float start, float target, float amount) {
        return start + (target - start) * amount;
    }

    private static float smooth(float progress) {
        return progress * progress * (3.0f - 2.0f * progress);
    }

    private static float response(float persistence, float seconds) {
        return 1.0f - (float) Math.pow(persistence, seconds * 20.0f);
    }

    private static final class Cycle {

        final float enter;
        final float release;
        final float minRate;
        final float maxRate;
        final float persistence;
        final Arm left = new Arm();
        final Arm right = new Arm();
        float blend;
        float speed;
        float phase;
        float phaseVelocity;

        Cycle(float enter, float release, float minRate, float maxRate, float persistence) {
            this.enter = enter;
            this.release = release;
            this.minRate = minRate;
            this.maxRate = maxRate;
            this.persistence = persistence;
        }

        void advance(float seconds, boolean moving, float stride, boolean running) {
            if (seconds <= 0 || !moving && blend == 0) {
                return;
            }
            float step = seconds / (moving ? enter : release);
            blend = mix(blend, moving ? 1.0f : 0.0f, moving ? step : step * step);
            speed = mix(speed, moving ? stride : 0.0f, step);
            if (!moving && blend <= REST && speed <= REST) {
                reset();
                return;
            }
            phaseVelocity = mix(phaseVelocity, mix(minRate, maxRate, speed), response(0.75f, seconds));
            phase = (phase + phaseVelocity * seconds) % PHASE_PERIOD;
            float eased = smooth(blend);
            float damping = response(persistence, seconds);
            if (running) {
                left.sprint(phase, 1, eased, speed, damping);
                right.sprint(phase + Mth.PI, -1, eased, speed, damping);
            } else {
                left.walk(phase, 1, eased * speed, damping);
                right.walk(phase + Mth.PI, -1, eased * speed, damping);
            }
        }

        void reset() {
            blend = 0;
            speed = 0;
            phase = 0;
            phaseVelocity = 0;
            left.follow(0, 0, 0, 0, 0, 0, 1);
            right.follow(0, 0, 0, 0, 0, 0, 1);
        }
    }

    private static final class Arm {

        float pitch;
        float yaw;
        float roll;
        float side;
        float up;
        float forward;

        void walk(float phase, int hand, float weight, float damping) {
            float stride = Mth.sin(phase);
            float doubled = phase * 2.0f;
            float stride2 = Mth.sin(doubled + 0.35f);
            float targetPitch = (stride * 0.085f + stride2 * 0.035f * 0.55f) * weight;
            float targetYaw = (Mth.sin(phase + 1.1f) * 0.03f * 0.75f + Mth.sin(doubled + 0.2f) * 0.012f * 0.5f
                + 0.022f) * weight * hand;
            float targetRoll = (Mth.cos(phase + 0.35f) * 0.038f * 0.8f + Mth.sin(phase * 1.4f + 0.3f) * 0.016f * 0.45f
                + 0.018f) * weight * hand;
            float targetSide = Mth.sin(phase + 0.4f) * 1.85f * 0.7f * weight * hand;
            float targetUp = (-Math.abs(stride) * 0.06f * 0.55f + Mth.cos(doubled + 0.2f) * 0.06f * 0.25f
                + stride * stride * 0.11f * 0.35f) * weight;
            follow(targetPitch * 1.22f, targetYaw * 1.22f, targetRoll * 1.22f, targetSide, targetUp, 0, damping);
        }

        void sprint(float phase, int hand, float eased, float speed, float damping) {
            float weight = eased * speed * 0.75f;
            float stride = Mth.sin(phase);
            float doubled = phase * 2.0f;
            float stride2 = Mth.sin(doubled + 0.2f);
            float contact = Math.abs(stride);
            float targetForward = (Math.max(0, stride) * 3.6f * 0.9f + stride2 * 1.56f * 0.45f) * weight;
            float targetPitch = (stride * 0.135f * 1.2f + stride2 * 0.06f * 0.9f - contact * 0.035f) * weight
                - Math.clamp(targetForward, 0.0f, 1.0f) * 0.28f * weight;
            float targetYaw = (Mth.sin(phase + 1.1f) * 0.0375f * 0.65f + Mth.sin(phase * 2.2f + 0.22f) * 0.015f * 0.45f
                + 0.045f) * weight * hand + hand * SPRINT_INWARD * eased * 0.75f;
            float targetRoll = (Mth.cos(phase + 0.35f) * 0.0525f * 0.85f + Mth.sin(phase * 1.6f + 0.35f) * 0.0225f * 0.55f
                + 0.03f) * weight * hand;
            float targetUp = (-contact * 0.12f * 0.7f + Mth.cos(doubled + 0.3f) * 0.12f * 0.25f) * weight;
            follow(targetPitch * 1.28f, targetYaw * 1.28f, targetRoll * 1.28f, 0, targetUp, targetForward, damping);
        }

        void follow(float pitch, float yaw, float roll, float side, float up, float forward, float damping) {
            this.pitch = mix(this.pitch, pitch, damping);
            this.yaw = mix(this.yaw, yaw, damping);
            this.roll = mix(this.roll, roll, damping);
            this.side = mix(this.side, side, damping);
            this.up = mix(this.up, up, damping);
            this.forward = mix(this.forward, forward, damping);
        }
    }
}
