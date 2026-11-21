package dev.kuruma.features.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import dev.kuruma.features.client.HandTweaksFeature.SwingType;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;

/** First-person poses and frame-rate independent visual swing progress for System. */
final class SystemHandSwing {

    private static final float PI = (float) Math.PI;
    private static final long RESET_AFTER_NANOS = 250_000_000L;
    private final Motion main = new Motion();
    private final Motion off = new Motion();

    void reset() {
        main.reset();
        off.reset();
    }

    void render(PoseStack pose, SwingType type, InteractionHand hand, int side, float progress,
                float strength, float smoothing, long now) {
        Motion motion = hand == InteractionHand.MAIN_HAND ? main : off;
        float eased = motion.update(progress * 0.5f, smoothing, now);
        applyPose(pose, type, side, eased, strength / 20.0f);
    }

    static float ease(float previous, float target, float smoothing, double framesAt60) {
        float perFrame = smoothing / 100f;
        if (target < previous) {
            perFrame = Math.min(perFrame * 3, 0.5f);
        }
        float blend = (float) (1.0 - Math.pow(1.0 - perFrame, framesAt60));
        return Mth.lerp(blend, previous, target);
    }

    static void applyPose(PoseStack pose, SwingType type, int side, float progress, float strength) {
        switch (type) {
            case SYSTEM_SMOOTH -> {
                float windup = Mth.sin(progress * progress * PI) * strength;
                float sweep = Mth.sin(Mth.sqrt(progress) * PI) * strength;
                pose.translate(side * 0.56f, -0.52f, -0.72f);
                pose.mulPose(Axis.YP.rotationDegrees(side * (45f - 20f * windup)));
                pose.mulPose(Axis.ZP.rotationDegrees(-20f * side * sweep));
                pose.mulPose(Axis.XP.rotationDegrees(-80f * sweep));
                pose.mulPose(Axis.YP.rotationDegrees(-45f * side));
            }
            case SYSTEM_PUNCH -> {
                float thrust = (float) Math.sin(progress * Math.PI) * strength;
                pose.translate(side * 0.55f, -0.5, -(0.7f + 0.002 * thrust));
                pose.scale(1f, 1f, 1f + 0.5f * thrust);
                pose.mulPose(Axis.XP.rotationDegrees(-90f * thrust));
            }
            case SYSTEM_SLIDE -> {
                float sweep = (float) Math.sin(progress * Math.PI) * strength;
                pose.translate(side * 0.75f, -0.35f, -1f);
                pose.mulPose(Axis.YP.rotationDegrees(90f * side));
                pose.mulPose(Axis.ZP.rotationDegrees(-60f * side));
                pose.mulPose(Axis.XP.rotationDegrees(-90f - 50f * sweep));
            }
            case SYSTEM_SWAG -> {
                float sweep = Mth.sin(progress * PI) * strength;
                pose.translate(side * 0.56f, -0.32f, -0.72f);
                pose.translate(0f, 0f, -0.3f * sweep);
                pose.mulPose(Axis.YP.rotationDegrees(80f));
                pose.mulPose(Axis.ZN.rotationDegrees(45f));
                pose.mulPose(Axis.YP.rotationDegrees(-10f));
                pose.translate(0f, 0f, -0.4f * sweep);
                pose.mulPose(Axis.XN.rotationDegrees(-100f * sweep));
                pose.mulPose(Axis.XP.rotationDegrees(-180f * sweep));
                pose.mulPose(Axis.XP.rotationDegrees(-70f));
            }
            case SYSTEM_SELF_BACK -> {
                float swing = (float) Math.sin(progress * Math.PI);
                pose.translate(side * 0.56f, -0.52f, -0.72f);
                pose.mulPose(Axis.YP.rotationDegrees(90f * side));
                pose.mulPose(Axis.ZP.rotationDegrees(-70f * side));
                pose.mulPose(Axis.XP.rotationDegrees((-100f - 60f * swing) * strength));
            }
            default -> throw new IllegalArgumentException("Not a System swing: " + type);
        }
    }

    private static final class Motion {
        private long lastFrame;
        private float progress;

        float update(float target, float smoothing, long now) {
            long elapsed = now - lastFrame;
            if (lastFrame == 0 || elapsed > RESET_AFTER_NANOS) {
                progress = 0f;
                elapsed = 16_666_667L;
            }
            progress = ease(progress, target, smoothing, elapsed * 60e-9);
            lastFrame = now;
            return progress;
        }

        void reset() {
            lastFrame = 0;
            progress = 0f;
        }
    }
}
