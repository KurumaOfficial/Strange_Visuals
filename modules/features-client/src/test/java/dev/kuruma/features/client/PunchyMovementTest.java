package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.kuruma.api.setting.Setting;
import net.minecraft.world.entity.HumanoidArm;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.junit.jupiter.api.Test;

final class PunchyMovementTest {

    @Test
    void buildsDistinctLeftAndRightPosesForBothGaits() {
        PunchyMovement walk = moving(false);
        assertPoint(walk, HumanoidArm.LEFT, 0.126550f, -0.234093f, -0.382110f);
        assertPoint(walk, HumanoidArm.RIGHT, 0.128585f, -0.274350f, -0.353582f);

        PunchyMovement sprint = moving(true);
        assertPoint(sprint, HumanoidArm.LEFT, -0.096623f, -0.303935f, -0.385974f);
        assertPoint(sprint, HumanoidArm.RIGHT, 0.239966f, -0.285723f, -0.253485f);
    }

    @Test
    void leavesThePoseAloneAtRestDuringFullEquipAndWhileMovementIsUnavailable() {
        var neutral = new Matrix4f();
        var movement = new PunchyMovement();
        movement.advance(1.0f / 60.0f, 0, 0, 0, false);
        assertEquals(neutral, pose(movement, HumanoidArm.RIGHT, 0));

        movement = moving(true);
        assertFalse(neutral.equals(pose(movement, HumanoidArm.RIGHT, 0), 1e-6f));
        assertEquals(neutral, pose(movement, HumanoidArm.RIGHT, 1));
        movement.sample(1_000_000_000L, 0, 1, 0.7f, true, false);
        assertEquals(neutral, pose(movement, HumanoidArm.RIGHT, 0));
    }

    @Test
    void retainsThePriorModeValuesAndSwingSelection() {
        var feature = new HandTweaksFeature();
        Setting<HandTweaksFeature.ViewModelMode> mode = setting(feature, "viewmodelmode");
        Setting<Boolean> landing = setting(feature, "punchylanding");
        Setting<Boolean> style4 = setting(feature, "style4viewmodel");
        Setting<Float> manualX = setting(feature, "style5mainx");
        Setting<HandTweaksFeature.SwingType> swing = setting(feature, "swingtype");
        assertEquals(HandTweaksFeature.ViewModelMode.DEFAULT, mode.value());
        assertFalse(landing.value());
        assertFalse(landing.isVisible());
        style4.set(true);
        manualX.set(0.75f);
        swing.set(HandTweaksFeature.SwingType.STYLE5_CLASSIC);

        mode.set(HandTweaksFeature.ViewModelMode.PUNCHY);
        assertTrue(landing.isVisible());
        landing.set(true);
        assertFalse(style4.isVisible());
        assertFalse(manualX.isVisible());
        assertEquals(1.0f, feature.scale(net.minecraft.world.InteractionHand.MAIN_HAND));
        assertEquals(HandTweaksFeature.SwingType.STYLE5_CLASSIC, swing.value());

        mode.set(HandTweaksFeature.ViewModelMode.STYLE5);
        assertFalse(landing.isVisible());
        assertFalse(manualX.isVisible());
        assertEquals(0.75f, manualX.value());
        mode.set(HandTweaksFeature.ViewModelMode.DEFAULT);
        assertTrue(style4.isVisible());
        assertTrue(style4.value());
        assertTrue(landing.value());
    }

    private static PunchyMovement moving(boolean sprint) {
        var motion = new PunchyMovement();
        for (int frame = 0; frame < 30; frame++) {
            motion.advance(1.0f / 60.0f, 0.15f, 1.0f, 0.64f, sprint);
        }
        return motion;
    }

    private static void assertPoint(PunchyMovement motion, HumanoidArm arm, float x, float y, float z) {
        Vector3f actual = pose(motion, arm, 0).transformPosition(new Vector3f(0.1f, -0.25f, -0.37f));
        assertTrue(new Vector3f(x, y, z).equals(actual, 1e-6f), arm::name);
    }

    private static Matrix4f pose(PunchyMovement motion, HumanoidArm arm, float equip) {
        var pose = new PoseStack();
        motion.apply(pose, arm, equip);
        return pose.last().pose();
    }

    @SuppressWarnings("unchecked")
    private static <T> Setting<T> setting(HandTweaksFeature feature, String id) {
        return (Setting<T>) feature.setting(id).orElseThrow();
    }
}
