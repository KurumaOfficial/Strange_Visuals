package dev.kuruma.features.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import dev.kuruma.features.client.HandTweaksFeature.SwingType;
import net.minecraft.util.Mth;

/** First-person poses of the style 5 swing presets, evaluated at vanilla's progress. */
final class Style5HandSwing {
    private static final float PI = (float) Math.PI;
    private static final double SINE_SAMPLE_ANGLE = Math.TAU / 65536.0;

    private Style5HandSwing() {
    }

    static void apply(PoseStack pose, SwingType type, int side, float progress, float equip, float power) {
        float phase = type == SwingType.STYLE5_WHIRL ? progress : Mth.sqrt(progress);
        float sweep = referenceSine(PI * phase);
        switch (type) {
            case STYLE5_CLASSIC -> {
                place(pose, side, 0f);
                pose.mulPose(Axis.XP.rotationDegrees(-60f * sweep * power / 5f));
                pose.mulPose(Axis.YP.rotationDegrees(-30f * side * sweep * power / 5f));
            }
            case STYLE5_RIPOSTE -> riposte(pose, side, progress, equip, power, sweep);
            case STYLE5_LUNGE -> {
                place(pose, side, 0f);
                pose.mulPose(Axis.XP.rotationDegrees(50f));
                pose.mulPose(Axis.YP.rotationDegrees(-60f * side));
                pose.mulPose(Axis.ZP.rotationDegrees(side * (110f + 20f * sweep * power / 5f)));
            }
            case STYLE5_CLEAVE -> {
                place(pose, side, 0f);
                pose.mulPose(Axis.XP.rotationDegrees(50f));
                pose.mulPose(Axis.YP.rotationDegrees(side * (-30f * (1f - sweep) - 30f)));
                pose.mulPose(Axis.ZP.rotationDegrees(110f * side));
            }
            case STYLE5_WHIRL -> whirl(pose, side, equip, power, sweep);
            case STYLE5_CASCADE -> {
                pose.scale(0.5f, 0.5f, 0.5f);
                place(pose, side, 0f);
                pose.mulPose(Axis.YP.rotationDegrees(15f * side * sweep));
                pose.mulPose(Axis.XP.rotationDegrees(-10f * power * sweep));
            }
            case STYLE5_ORBIT -> {
                pose.scale(0.6f, 0.5f, 0.4f);
                place(pose, side, 0f);
                pose.translate(0.2f * side * sweep, 0f, -0.5f);
                pose.mulPose(Axis.YP.rotationDegrees(90f * side * sweep * power / 5f));
                pose.mulPose(Axis.XP.rotationDegrees(-140f * sweep * power / 5f));
            }
            default -> throw new IllegalArgumentException("Not a Style5 swing: " + type);
        }
    }

    private static void riposte(PoseStack pose, int side, float progress, float equip, float power, float sweep) {
        if (progress == 0f) {
            place(pose, side, equip);
            return;
        }
        pose.translate(0.56f * side, -0.50f - 0.20f * equip, -0.70f);
        pose.mulPose(Axis.YP.rotationDegrees(45f * side));
        pose.mulPose(Axis.XP.rotationDegrees(-85f * sweep * power / 5f));
        pose.translate(-0.1f * side, 0.28f, 0.2f);
        pose.mulPose(Axis.XP.rotationDegrees(-85f));
    }

    private static void whirl(PoseStack pose, int side, float equip, float power, float arc) {
        float strength = power / 5f;
        place(pose, side, equip);
        pose.translate(0f, -0.28f - 0.18f * arc, -0.48f - 0.12f * arc);
        pose.mulPose(Axis.YP.rotationDegrees(side * (95f * arc * strength)));
        pose.mulPose(Axis.XP.rotationDegrees(-110f * arc * strength - 15f * equip));
        pose.mulPose(Axis.ZP.rotationDegrees(side * (35f * arc)));
        float width = 0.9f + 0.08f * arc;
        pose.scale(width, 0.92f + 0.05f * arc, 0.9f);
    }

    private static void place(PoseStack pose, int side, float equip) {
        pose.translate(0.56f * side, -0.52f - 0.6f * equip, -0.72f);
    }

    /** Keeps the 1.21.4 float-to-index rounding while reusing the current game's sine table. */
    private static float referenceSine(float angle) {
        int sample = (int) (angle * 10430.378f);
        return Mth.sin((sample + 0.5) * SINE_SAMPLE_ANGLE);
    }
}
