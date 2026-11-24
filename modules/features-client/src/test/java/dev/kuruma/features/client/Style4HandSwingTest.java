package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.features.client.HandTweaksFeature.SwingType;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import org.junit.jupiter.api.Test;

final class Style4HandSwingTest {

    @Test
    void smoothsOnTheReferenceCurveAtSixtyFramesAndComposesAcrossFrameRates() {
        assertEquals(0.01f, Style4HandSwing.ease(0f, 0.5f, 2f, 1), 1e-7f);
        assertEquals(0.47f, Style4HandSwing.ease(0.5f, 0f, 2f, 1), 1e-7f);

        float halfway = Style4HandSwing.ease(0f, 0.5f, 2f, 0.5);
        assertEquals(Style4HandSwing.ease(0f, 0.5f, 2f, 1),
            Style4HandSwing.ease(halfway, 0.5f, 2f, 0.5), 1e-7f);
    }

    @Test
    void punchUsesTheRenderedSideAndOnlyOverridesAnAllowedHand() {
        float scale = 0.75f;
        var pose = new PoseStack();
        Style4HandSwing.applyPose(pose, SwingType.STYLE4_PUNCH, -1, 0.5f, scale);
        var matrix = pose.last().pose();
        assertEquals(-0.55f, matrix.m30(), 1e-6f);
        assertEquals(-0.5f, matrix.m31(), 1e-6f);
        assertEquals(-0.7015f, matrix.m32(), 1e-6f);
        assertEquals(1.0f + 0.5f * scale, matrix.determinant(), 1e-6f);

        var feature = new HandTweaksFeature();
        select(feature, SwingType.STYLE4_PUNCH);
        ((BooleanSetting) feature.setting("enableswing").orElseThrow()).set(true);
        assertFalse(feature.swing(new PoseStack(), InteractionHand.OFF_HAND, 0.5f, -1, HumanoidArm.LEFT));
        assertTrue(feature.swing(new PoseStack(), InteractionHand.MAIN_HAND, 0.5f, 1, HumanoidArm.RIGHT));
        ((BooleanSetting) feature.setting("style4mainonly").orElseThrow()).set(false);
        assertTrue(feature.swing(new PoseStack(), InteractionHand.OFF_HAND, 0.5f, -1, HumanoidArm.LEFT));
        assertEquals(1f, feature.swingDuration());
    }

    @SuppressWarnings("unchecked")
    private static void select(HandTweaksFeature feature, SwingType type) {
        ((Setting<SwingType>) feature.setting("swingtype").orElseThrow()).set(type);
    }
}
