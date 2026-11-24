package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.features.client.HandTweaksFeature.SwingType;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.junit.jupiter.api.Test;

final class Style5HandSwingTest {
    @Test
    void placesTheItemAtTheReferencePoseInAllSevenPresets() {
        assertPose(SwingType.STYLE5_CLASSIC, 0.560000f, -0.520000f, -0.720000f, 1.257610f, -0.865264f, -1.238781f);
        assertPose(SwingType.STYLE5_RIPOSTE, 0.246173f, -0.606265f, -0.872406f, 1.057456f, -0.691720f, -0.414676f);
        assertPose(SwingType.STYLE5_LUNGE, 0.560000f, -0.520000f, -0.720000f, 0.951166f, -0.027075f, -1.412109f);
        assertPose(SwingType.STYLE5_CLEAVE, 0.560000f, -0.520000f, -0.720000f, 0.454052f, 0.231355f, -1.267029f);
        assertPose(SwingType.STYLE5_WHIRL, 0.560000f, -1.287279f, -1.284853f, 0.460279f, -2.142280f, -1.289242f);
        assertPose(SwingType.STYLE5_CASCADE, 0.280000f, -0.260000f, -0.360000f, 0.309845f, -0.542467f, -0.731580f);
        assertPose(SwingType.STYLE5_ORBIT, 0.456000f, -0.260000f, -0.488000f, 0.762698f, -0.343602f, -0.794139f);
    }

    @Test
    void whirlExpandsAcrossTheHandButKeepsItsDepth() {
        var pose = new PoseStack();
        Style5HandSwing.apply(pose, SwingType.STYLE5_WHIRL, 1, 0.5f, 0.6f, 7.25f);
        var matrix = pose.last().pose();
        assertEquals(0.98f, matrix.transformDirection(new Vector3f(1, 0, 0)).length(), 1e-6f);
        assertEquals(0.9f, matrix.transformDirection(new Vector3f(0, 0, 1)).length(), 1e-6f);
    }

    @Test
    void usesMainHandEquipProgressAndKeepsTheVanillaDuration() {
        var feature = new HandTweaksFeature();
        var power = (FloatSetting) feature.setting("style5power").orElseThrow();
        var speed = (FloatSetting) feature.setting("swingspeed").orElseThrow();
        var enabled = (BooleanSetting) feature.setting("enableswing").orElseThrow();
        var pose = new PoseStack();
        var swing = swingSetting(feature);

        assertEquals(SwingType.VANILLA, swing.value());
        assertEquals(5f, power.get());
        assertFalse(power.isVisible());
        speed.set(1.5f);
        swing.set(SwingType.STYLE5_RIPOSTE);
        assertFalse(feature.swing(pose, InteractionHand.MAIN_HAND, 0f, 0.6f, 1, HumanoidArm.RIGHT));

        enabled.set(true);
        assertTrue(power.isVisible());
        assertFalse(speed.isVisible());
        power.set(7.24f);
        assertEquals(7.25f, power.get());
        assertFalse(feature.swing(pose, InteractionHand.OFF_HAND, 0f, 0.6f, -1, HumanoidArm.LEFT));
        assertTrue(pose.last().pose().equals(new Matrix4f(), 0f));
        assertTrue(feature.swing(pose, InteractionHand.MAIN_HAND, 0f, 0.6f, 1, HumanoidArm.RIGHT));
        assertTrue(pose.last().pose().equals(new Matrix4f().translation(0.56f, -0.88f, -0.72f), 1e-6f));
        assertEquals(1f, feature.swingDuration());

        swing.set(SwingType.SWIPE);
        assertFalse(power.isVisible());
        assertTrue(speed.isVisible());
        assertEquals(1.5f, feature.swingDuration());
    }

    private static void assertPose(SwingType type, float x, float y, float z, float tipX, float tipY, float tipZ) {
        var right = new PoseStack();
        Style5HandSwing.apply(right, type, 1, 0.25f, 0.6f, 7.25f);
        Matrix4f rightMatrix = right.last().pose();
        assertTrue(new Vector3f(x, y, z).equals(rightMatrix.getTranslation(new Vector3f()), 2e-6f), type::name);
        var tip = rightMatrix.transformPosition(new Vector3f(0.25f, 0.5f, -0.75f));
        assertTrue(new Vector3f(tipX, tipY, tipZ).equals(tip, 2e-6f), type::name);

        var left = new PoseStack();
        Style5HandSwing.apply(left, type, -1, 0.25f, 0.6f, 7.25f);
        var reflected = new Matrix4f().scaling(-1, 1, 1).mul(rightMatrix).scale(-1, 1, 1);
        assertTrue(reflected.equals(left.last().pose(), 1e-6f), type::name);
    }

    @SuppressWarnings("unchecked")
    private static Setting<SwingType> swingSetting(HandTweaksFeature feature) {
        return (Setting<SwingType>) feature.setting("swingtype").orElseThrow();
    }
}
