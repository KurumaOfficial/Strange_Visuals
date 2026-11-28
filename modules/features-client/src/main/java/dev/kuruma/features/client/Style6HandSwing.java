package dev.kuruma.features.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.util.Mth;

/**
 * The sixth style's swings (ADR-0167). The hand is held at vanilla's place without the lowering
 * on an item change and without vanilla's swing shift; the main hand then tilts, waves, spins,
 * grows, shrinks or stretches by the swing, or (the normal one) swings with vanilla's arc scaled by
 * the strength; the other hand always swings that arc. The strength is 1-10 (5); 8 is vanilla's
 * arc. Turns are about the hand's axes in degrees, mirrored for the left arm.
 */
final class Style6HandSwing {

    private Style6HandSwing() {
    }

    static void apply(PoseStack pose, HandTweaksFeature.SwingType type, boolean main, int side, float progress,
                      float strength) {
        pose.translate(side * 0.56f, -0.52f, -0.72f);
        if (!main) {
            arc(pose, side, progress, strength);
            return;
        }
        float wave = (float) Math.sin(progress * 1.5707964293589551 * 2.0);
        switch (type) {
            case STYLE6_TILT -> turn(pose, side, 90.0f, -60.0f, -90.0f - strength * 10.0f * wave);
            case STYLE6_WAVE -> turn(pose, side, 90.0f, -30.0f, -90.0f - strength * 10.0f * wave);
            case STYLE6_SPIN -> turn(pose, side, 360.0f * progress, -90.0f, -90.0f - strength * 10.0f * wave);
            case STYLE6_GROW -> {
                float size = 1.0f + strength / 10.0f * wave;
                pose.scale(size, size, size);
                arc(pose, side, progress, strength);
            }
            case STYLE6_SHRINK -> {
                float size = 1.0f - strength / 10.0f * wave;
                pose.scale(size, size, size);
                arc(pose, side, progress, strength);
            }
            case STYLE6_STRETCH -> {
                float stretch = stretch(progress, strength);
                pose.scale(1.0f / stretch, stretch, 1.0f);
            }
            default -> arc(pose, side, progress, strength);
        }
    }

    /** How far the stretch pulls the hand long: up to {@code 1 + strength / 5} half way through. */
    static float stretch(float progress, float strength) {
        if (progress <= 0.0f) {
            return 1.0f;
        }
        return progress < 0.5f
            ? 1.0f + progress * 2.0f * (strength / 5.0f)
            : 1.0f + (1.0f - (progress - 0.5f) * 2.0f) * (strength / 5.0f);
    }

    private static void turn(PoseStack pose, int side, float yaw, float roll, float pitch) {
        pose.mulPose(Axis.YP.rotationDegrees(yaw * side));
        pose.mulPose(Axis.ZP.rotationDegrees(roll * side));
        pose.mulPose(Axis.XP.rotationDegrees(pitch));
    }

    /** Vanilla's attack arc with its 20 and 80 degree turns as a quarter and the whole of 10 × strength. */
    static void arc(PoseStack pose, int side, float progress, float strength) {
        float reach = strength * 10.0f;
        float early = Mth.sin(progress * progress * (float) Math.PI);
        pose.mulPose(Axis.YP.rotationDegrees(side * (45.0f + early * (-reach / 4.0f))));
        float lift = Mth.sin(Mth.sqrt(progress) * (float) Math.PI);
        pose.mulPose(Axis.ZP.rotationDegrees(side * lift * -(reach / 4.0f)));
        pose.mulPose(Axis.XP.rotationDegrees(lift * -reach));
        pose.mulPose(Axis.YP.rotationDegrees(side * -45.0f));
    }
}
