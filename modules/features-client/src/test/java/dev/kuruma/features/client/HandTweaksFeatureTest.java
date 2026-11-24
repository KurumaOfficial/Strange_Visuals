package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.kuruma.api.setting.ActionSetting;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.Setting;
import net.minecraft.SharedConstants;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemStack;
import org.joml.Matrix4f;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class HandTweaksFeatureTest {

    @BeforeAll
    static void bootstrapItems() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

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
        ((BooleanSetting) feature.setting("style4viewmodel").orElseThrow()).set(true);
        var mirror = (BooleanSetting) feature.setting("style4mirror").orElseThrow();
        var rightX = (FloatSetting) feature.setting("style4rightx").orElseThrow();
        var leftX = (FloatSetting) feature.setting("style4leftx").orElseThrow();
        var rightSize = (FloatSetting) feature.setting("style4rightsize").orElseThrow();
        rightX.set(0.4f);
        leftX.set(0.7f);
        rightSize.set(2.4f);
        ((FloatSetting) feature.setting("style4rightyaw").orElseThrow()).set(45f);
        ((FloatSetting) feature.setting("style4rightroll").orElseThrow()).set(15f);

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
        assertFalse(leftX.isVisible());
        left = new PoseStack();
        feature.offset(left, InteractionHand.MAIN_HAND, ItemStack.EMPTY, HumanoidArm.LEFT);
        assertEquals(0.7f, left.last().pose().m30(), 1e-6f);
        assertEquals(1f, left.last().pose().determinant(), 1e-6f);

        var reset = (ActionSetting) feature.setting("style4modelreset").orElseThrow();
        assertFalse(reset.isPersistent());
        reset.reset();
        assertEquals(0.4f, rightX.get());
        reset.invoke();
        assertEquals(0f, rightX.get());
        assertEquals(0f, leftX.get());
        assertEquals(1f, rightSize.get());
        assertFalse(mirror.get());
    }

    @Test
    void editorWritesTheActivePoseAndPreservesMirroredSemantics() {
        var feature = new HandTweaksFeature();
        var ordinary = feature.editablePose(InteractionHand.MAIN_HAND, HumanoidArm.RIGHT);
        ordinary.place(0.38f, 0.20f);
        ordinary.depth(2);
        ordinary.resize(2, -1);
        ordinary.rotate(15, 30);
        assertEquals(0.38f, feature.setting("mainhandx").orElseThrow().value());
        assertEquals(0.03f, ordinary.z(), 1e-6f);
        assertTrue(feature.scale(InteractionHand.MAIN_HAND) > 1);
        assertEquals(30f, feature.setting("mainhandyaw").orElseThrow().value());
        assertFalse(feature.setting("mainhandx").orElseThrow().isVisible());

        ((BooleanSetting) feature.setting("style4viewmodel").orElseThrow()).set(true);
        var left = feature.editablePose(InteractionHand.OFF_HAND, HumanoidArm.LEFT);
        var right = feature.editablePose(InteractionHand.MAIN_HAND, HumanoidArm.RIGHT);
        left.place(-0.4f, 0.2f);
        left.rotate(16, -24);
        assertEquals(0.4f, right.x());
        assertEquals(24f, right.yaw());
        left.reset();
        assertEquals(0f, right.x());
        assertEquals(0.38f, ordinary.x());
    }

    @Test
    void style5EditorRestoresCollapsedAxisAndPunchyKeepsItsOwnPose() {
        var feature = new HandTweaksFeature();
        @SuppressWarnings("unchecked")
        var mode = (Setting<HandTweaksFeature.ViewModelMode>) feature.setting("viewmodelmode").orElseThrow();
        mode.set(HandTweaksFeature.ViewModelMode.STYLE5);
        var pose = feature.editablePose(InteractionHand.MAIN_HAND, HumanoidArm.RIGHT);
        ((FloatSetting) feature.setting("style5mainscalex").orElseThrow()).set(0);
        pose.resize(1, 0);
        pose.depth(1);
        pose.place(0.2f, 0.35f);
        assertEquals(0.05f, pose.size());
        assertEquals(0.05f, pose.z());
        assertEquals(-0.2f, feature.setting("style5mainx").orElseThrow().value());
        assertEquals(1f, feature.setting("style5mainscaley").orElseThrow().value());
        mode.set(HandTweaksFeature.ViewModelMode.PUNCHY);
        var punchy = feature.editablePose(InteractionHand.MAIN_HAND, HumanoidArm.RIGHT);
        assertEquals(0f, punchy.x());
        punchy.place(0.1f, 0.3f);
        assertEquals(0.1f, feature.setting("punchymainx").orElseThrow().value());
        assertEquals(0.2f, pose.x());
    }
}
