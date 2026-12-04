package dev.kuruma.features.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.util.Mth;

/**
 * The seventh style's five swings (ADR-0416), worked out from how its swing animation module behaves. Only the
 * main hand swings this way; the hand is put where the module puts it (a fixed offset, no lowering on an item change),
 * then turned by the swing:
 *
 * <ol>
 *   <li>a vanilla-like arc, with its turns taken from a sine of the whole swing and of its square root;
 *   <li>the hand tipped forward, the item turned about the arm and rolled out by the strength;
 *   <li>the same tipped hand, swung sideways by the strength;
 *   <li>the hand laid across, swung up and over by the strength;
 *   <li>a full turn about the forearm axis, no strength.
 * </ol>
 *
 * <p>The strength is 20 to 75 (20), read by the second, third and fourth. Turns are about the hand's own axes in
 * degrees, mirrored for the left arm. Nothing is allocated.
 */
final class Style7HandSwing {

    private Style7HandSwing() {
    }

    /** Whether the swing has a strength setting. */
    static boolean usesStrength(HandTweaksFeature.SwingType type) {
        return type == HandTweaksFeature.SwingType.STYLE7_2 || type == HandTweaksFeature.SwingType.STYLE7_3
            || type == HandTweaksFeature.SwingType.STYLE7_4;
    }

    static void apply(PoseStack pose, HandTweaksFeature.SwingType type, int side, float progress, float strength) {
        pose.translate(side * 0.56f, -0.52f, -0.72f);
        float root = Mth.sin(Mth.sqrt(progress) * (float) Math.PI);
        float whole = Mth.sin(progress * (float) Math.PI);
        switch (type) {
            case STYLE7_2 -> {
                pose.mulPose(Axis.XP.rotationDegrees(50.0f));
                pose.mulPose(Axis.YP.rotationDegrees(side * -60.0f));
                pose.mulPose(Axis.ZP.rotationDegrees(side * (110.0f + strength * root)));
            }
            case STYLE7_3 -> {
                pose.mulPose(Axis.XP.rotationDegrees(50.0f));
                pose.mulPose(Axis.YP.rotationDegrees(side * (-30.0f * (1.0f - root) - 30.0f + (strength - 20.0f) * root)));
                pose.mulPose(Axis.ZP.rotationDegrees(side * 110.0f));
            }
            case STYLE7_4 -> {
                pose.mulPose(Axis.YP.rotationDegrees(side * 90.0f));
                pose.mulPose(Axis.ZP.rotationDegrees(side * -30.0f));
                pose.mulPose(Axis.XP.rotationDegrees(-90.0f - strength * whole + 10.0f));
            }
            case STYLE7_5 -> pose.mulPose(Axis.XP.rotationDegrees(progress * -360.0f));
            default -> {
                pose.mulPose(Axis.YP.rotationDegrees(side * (45.0f + whole * -20.0f)));
                pose.mulPose(Axis.ZP.rotationDegrees(side * root * -20.0f));
                pose.mulPose(Axis.XP.rotationDegrees(root * -80.0f));
                pose.mulPose(Axis.YP.rotationDegrees(side * -45.0f));
            }
        }
    }
}
