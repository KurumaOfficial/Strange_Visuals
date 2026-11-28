package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.IntSetting;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import org.joml.Matrix4f;
import org.junit.jupiter.api.Test;

/** The sixth style's swings (ADR-0167), against the reference's turns written out step by step. */
final class Style6HandSwingTest {

    private static final float[] PROGRESS = {0f, 0.01f, 0.2f, 1f / 3f, 0.5f, 0.61f, 0.9f, 1f};

    private static Matrix4f matrix(PoseStack pose) {
        return new Matrix4f(pose.last().pose());
    }

    private static PoseStack held(int side) {
        PoseStack pose = new PoseStack();
        pose.translate(side * 0.56f, -0.52f, -0.72f);
        return pose;
    }

    /** The reference's attack arc with its strength, as written there. */
    private static void referenceArc(PoseStack pose, int side, float progress, float strength) {
        float reach = strength * 10.0f;
        float early = Mth.sin(progress * progress * (float) Math.PI);
        pose.mulPose(Axis.YP.rotationDegrees(side * (45.0f + early * (-reach / 4.0f))));
        float lift = Mth.sin(Mth.sqrt(progress) * (float) Math.PI);
        pose.mulPose(Axis.ZP.rotationDegrees(side * lift * -(reach / 4.0f)));
        pose.mulPose(Axis.XP.rotationDegrees(lift * -reach));
        pose.mulPose(Axis.YP.rotationDegrees(side * -45.0f));
    }

    /** Vanilla's attack transform (strength 8 is the same arc). */
    private static void vanillaArc(PoseStack pose, int side, float progress) {
        float early = Mth.sin(progress * progress * (float) Math.PI);
        pose.mulPose(Axis.YP.rotationDegrees(side * (45.0f + early * -20.0f)));
        float lift = Mth.sin(Mth.sqrt(progress) * (float) Math.PI);
        pose.mulPose(Axis.ZP.rotationDegrees(side * lift * -20.0f));
        pose.mulPose(Axis.XP.rotationDegrees(lift * -80.0f));
        pose.mulPose(Axis.YP.rotationDegrees(side * -45.0f));
    }

    @Test
    void strengthEightIsVanillasArcBitForBit() {
        for (int side : new int[] {1, -1}) {
            for (float progress : PROGRESS) {
                PoseStack ours = new PoseStack();
                Style6HandSwing.arc(ours, side, progress, 8f);
                PoseStack vanilla = new PoseStack();
                vanillaArc(vanilla, side, progress);
                assertEquals(matrix(vanilla), matrix(ours));
            }
        }
    }

    @Test
    void turnsTheMainHandAsTheReferenceDoes() {
        for (int side : new int[] {1, -1}) {
            for (float progress : PROGRESS) {
                for (float strength : new float[] {1f, 5f, 7.5f, 10f}) {
                    float wave = (float) Math.sin(progress * 1.5707964293589551 * 2.0);
                    for (HandTweaksFeature.SwingType type : HandTweaksFeature.SwingType.values()) {
                        if (!type.style6()) {
                            continue;
                        }
                        PoseStack expected = held(side);
                        switch (type) {
                            case STYLE6_TILT, STYLE6_WAVE, STYLE6_SPIN -> {
                                float yaw = type == HandTweaksFeature.SwingType.STYLE6_SPIN ? 360.0f * progress : 90.0f;
                                float roll = switch (type) {
                                    case STYLE6_TILT -> -60.0f;
                                    case STYLE6_WAVE -> -30.0f;
                                    default -> -90.0f;
                                };
                                expected.mulPose(Axis.YP.rotationDegrees(yaw * side));
                                expected.mulPose(Axis.ZP.rotationDegrees(roll * side));
                                expected.mulPose(Axis.XP.rotationDegrees(-90.0f - strength * 10.0f * wave));
                            }
                            case STYLE6_GROW, STYLE6_SHRINK -> {
                                float size = type == HandTweaksFeature.SwingType.STYLE6_GROW
                                    ? 1.0f + strength / 10.0f * wave : 1.0f - strength / 10.0f * wave;
                                expected.scale(size, size, size);
                                referenceArc(expected, side, progress, strength);
                            }
                            case STYLE6_STRETCH -> {
                                float k = 1.0f;
                                if (progress > 0.0f) {
                                    k = progress < 0.5f ? 1.0f + progress * 2.0f * (strength / 5.0f)
                                        : 1.0f + (1.0f - (progress - 0.5f) * 2.0f) * (strength / 5.0f);
                                }
                                expected.scale(1.0f / k, k, 1.0f);
                            }
                            default -> referenceArc(expected, side, progress, strength);
                        }
                        PoseStack ours = new PoseStack();
                        Style6HandSwing.apply(ours, type, true, side, progress, strength);
                        assertEquals(matrix(expected), matrix(ours), type + " " + side + " " + progress + " " + strength);
                        PoseStack off = new PoseStack();
                        Style6HandSwing.apply(off, type, false, side, progress, strength);
                        PoseStack offExpected = held(side);
                        referenceArc(offExpected, side, progress, strength);
                        assertEquals(matrix(offExpected), matrix(off));
                    }
                }
            }
        }
    }

    @Test
    void stretchesLongestHalfWay() {
        assertEquals(1f, Style6HandSwing.stretch(0f, 5f));
        assertEquals(2f, Style6HandSwing.stretch(0.5f, 5f));
        assertEquals(1.5f, Style6HandSwing.stretch(0.25f, 5f));
        assertEquals(1.5f, Style6HandSwing.stretch(0.75f, 5f));
        assertEquals(1f, Style6HandSwing.stretch(1f, 5f));
    }

    @Test
    @SuppressWarnings("unchecked")
    void replacesTheSwingAndSetsItsLengthInTicks() {
        HandTweaksFeature feature = new HandTweaksFeature();
        BooleanSetting enable = (BooleanSetting) feature.setting("enableswing").orElseThrow();
        var type = (EnumSetting<HandTweaksFeature.SwingType>) feature.setting("swingtype").orElseThrow();
        FloatSetting strength = (FloatSetting) feature.setting("style6strength").orElseThrow();
        IntSetting duration = (IntSetting) feature.setting("style6duration").orElseThrow();
        assertEquals(5f, strength.get());
        assertEquals(1f, strength.min());
        assertEquals(10f, strength.max());
        assertEquals(6, duration.get());
        assertEquals(1, duration.min());
        assertEquals(20, duration.max());
        assertEquals(6, feature.swingDuration(6, 6));
        enable.set(true);
        type.set(HandTweaksFeature.SwingType.STYLE6_SPIN);
        assertTrue(strength.isVisible() && duration.isVisible());
        assertTrue(!feature.setting("swingspeed").orElseThrow().isVisible());
        assertTrue(!type.value().style5());
        duration.set(12);
        assertEquals(12, feature.swingDuration(6, 6));
        // Mining fatigue's extra ticks and haste's fewer stay.
        assertEquals(16, feature.swingDuration(10, 6));
        assertEquals(10, feature.swingDuration(4, 6));
        duration.set(1);
        assertEquals(1, feature.swingDuration(3, 6));
        PoseStack pose = new PoseStack();
        assertTrue(feature.swing(pose, InteractionHand.MAIN_HAND, 0.4f, 0.7f, 1, HumanoidArm.RIGHT));
        PoseStack expected = new PoseStack();
        Style6HandSwing.apply(expected, HandTweaksFeature.SwingType.STYLE6_SPIN, true, 1, 0.4f, 5f);
        assertEquals(matrix(expected), matrix(pose));
        type.set(HandTweaksFeature.SwingType.STYLE5_ORBIT);
        assertTrue(type.value().style5() && !type.value().style6());
        assertEquals(1, (int) (1 * feature.swingDuration()));
    }
}
