package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.kuruma.api.setting.ActionSetting;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.FloatSetting;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemStack;
import org.joml.Matrix4f;
import org.junit.jupiter.api.Test;

class HandTweaksFeatureTest {

    @Test
    void swapsTheRenderedSideForEitherVanillaPreferenceAndClearsOnDisable() {
        HandTweaksFeature feature = new HandTweaksFeature();
        assertEquals(HumanoidArm.RIGHT, feature.renderedMainArm(HumanoidArm.RIGHT));
        assertEquals(HumanoidArm.LEFT, feature.renderedMainArm(HumanoidArm.LEFT));

        feature.toggleRenderedArm();
        assertEquals(HumanoidArm.LEFT, feature.renderedMainArm(HumanoidArm.RIGHT));
        assertEquals(HumanoidArm.RIGHT, feature.renderedMainArm(HumanoidArm.LEFT));

        feature.onDisable(new TestServices());
        assertEquals(HumanoidArm.RIGHT, feature.renderedMainArm(HumanoidArm.RIGHT));
        assertEquals(HumanoidArm.LEFT, feature.renderedMainArm(HumanoidArm.LEFT));
    }

    @Test
    void mirrorsTheRenderedRightPoseAndResetsBothSidesOnlyOnActivation() {
        var feature = new HandTweaksFeature();
        ((BooleanSetting) feature.setting("systemviewmodel").orElseThrow()).set(true);
        var mirror = (BooleanSetting) feature.setting("systemmirror").orElseThrow();
        var rightX = (FloatSetting) feature.setting("systemrightx").orElseThrow();
        var leftX = (FloatSetting) feature.setting("systemleftx").orElseThrow();
        var rightSize = (FloatSetting) feature.setting("systemrightsize").orElseThrow();
        rightX.set(0.4f);
        leftX.set(0.7f);
        rightSize.set(2.4f);
        ((FloatSetting) feature.setting("systemrightyaw").orElseThrow()).set(45f);
        ((FloatSetting) feature.setting("systemrightroll").orElseThrow()).set(15f);

        var right = new PoseStack();
        var left = new PoseStack();
        feature.offset(right, InteractionHand.OFF_HAND, ItemStack.EMPTY, HumanoidArm.RIGHT);
        feature.offset(left, InteractionHand.MAIN_HAND, ItemStack.EMPTY, HumanoidArm.LEFT);
        var reflected = new Matrix4f().scaling(-1, 1, 1).mul(right.last().pose()).scale(-1, 1, 1);
        assertTrue(reflected.equals(left.last().pose(), 1e-6f));
        assertEquals(2.4f * 2.4f * 2.4f, left.last().pose().determinant(), 1e-4f);
        assertEquals(1f, feature.scale(InteractionHand.MAIN_HAND));
        assertFalse(leftX.isVisible());

        mirror.set(false);
        assertTrue(leftX.isVisible());
        left = new PoseStack();
        feature.offset(left, InteractionHand.MAIN_HAND, ItemStack.EMPTY, HumanoidArm.LEFT);
        assertEquals(0.7f, left.last().pose().m30(), 1e-6f);
        assertEquals(1f, left.last().pose().determinant(), 1e-6f);

        var reset = (ActionSetting) feature.setting("systemmodelreset").orElseThrow();
        assertFalse(reset.isPersistent());
        reset.reset();
        assertEquals(0.4f, rightX.get());
        reset.invoke();
        assertEquals(0f, rightX.get());
        assertEquals(0f, leftX.get());
        assertEquals(1f, rightSize.get());
        assertFalse(mirror.get());
    }
}
