package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.features.client.HandTweaksFeature.ViewModelMode;
import net.minecraft.SharedConstants;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.joml.Matrix4f;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

final class LinkenItemPoseTest {
    @BeforeAll
    static void bootstrapItems() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @Test
    void appliesIndependentHandSettingsAfterTheVanillaPose() {
        var feature = new HandTweaksFeature();
        enableLinken(feature);
        setting(feature, "linkenmainx").set(0.39f);
        setting(feature, "linkenmainy").set(0.3f);
        setting(feature, "linkenmainz").set(-0.25f);
        setting(feature, "linkenmainscalex").set(1.5f);
        setting(feature, "linkenmainscaley").set(2f);
        setting(feature, "linkenmainscalez").set(0.5f);
        setting(feature, "linkenoffx").set(0.15f);
        setting(feature, "linkenoffscalex").set(2.5f);
        ItemStack held = new ItemStack(Items.IRON_SWORD);

        var right = new PoseStack();
        right.mulPose(Axis.YP.rotationDegrees(30));
        var original = new Matrix4f(right.last().pose());
        feature.offset(right, InteractionHand.MAIN_HAND, held, HumanoidArm.RIGHT);
        assertMatrix(original, right);
        feature.itemPose(right, InteractionHand.MAIN_HAND, held, HumanoidArm.RIGHT, ItemStack.EMPTY);
        assertMatrix(new Matrix4f(original).translate(-0.4f, 0.3f, -0.25f).scale(1.5f, 2f, 0.5f), right);

        var left = new PoseStack();
        feature.itemPose(left, InteractionHand.MAIN_HAND, held, HumanoidArm.LEFT, ItemStack.EMPTY);
        assertMatrix(new Matrix4f().translation(0.4f, 0.3f, -0.25f).scale(1.5f, 2f, 0.5f), left);

        var off = new PoseStack();
        feature.itemPose(off, InteractionHand.OFF_HAND, held, HumanoidArm.LEFT, ItemStack.EMPTY);
        assertMatrix(new Matrix4f().translation(0.15f, 0f, 0f).scale(2.5f, 1f, 1f), off);
    }

    @Test
    void eatingAndDrinkingKeepVerticalOffsetAndScale() {
        var feature = new HandTweaksFeature();
        enableLinken(feature);
        setting(feature, "linkenmainx").set(0.7f);
        setting(feature, "linkenmainy").set(0.3f);
        setting(feature, "linkenmainz").set(-0.45f);
        setting(feature, "linkenmainscalez").set(1.5f);
        var apple = new ItemStack(Items.APPLE);
        var potion = new ItemStack(Items.POTION);
        var sword = new ItemStack(Items.IRON_SWORD);

        assertMatrix(new Matrix4f().translation(0, 0.3f, 0).scale(1, 1, 1.5f), itemPose(feature, apple, apple));
        assertMatrix(new Matrix4f().translation(0, 0.3f, 0).scale(1, 1, 1.5f), itemPose(feature, potion, potion));
        assertMatrix(new Matrix4f().translation(-0.7f, 0.3f, -0.45f).scale(1, 1, 1.5f), itemPose(feature, apple, potion));
        assertMatrix(new Matrix4f().translation(-0.7f, 0.3f, -0.45f).scale(1, 1, 1.5f), itemPose(feature, sword, sword));
    }

    @Test
    void leavesCompatibleSettingsAvailableAndCollapsesAnAxisWithoutInvalidNormals() {
        var feature = new HandTweaksFeature();
        Setting<ViewModelMode> mode = setting(feature, "viewmodelmode");
        Setting<Boolean> system = setting(feature, "systemviewmodel");
        Setting<Float> systemX = setting(feature, "systemrightx");
        Setting<Float> linkenScale = setting(feature, "linkenmainscalex");
        var sword = new ItemStack(Items.IRON_SWORD);

        assertEquals(ViewModelMode.DEFAULT, mode.value());
        assertFalse(linkenScale.isVisible());
        setting(feature, "mainhandscale").set(1.5f);
        assertMatrix(new Matrix4f().scaling(1.5f), itemPose(feature, sword, ItemStack.EMPTY));
        system.set(true);
        systemX.set(0.55f);

        mode.set(ViewModelMode.LINKEN);
        assertFalse(linkenScale.isVisible());
        assertFalse(system.isVisible());
        assertFalse(systemX.isVisible());
        linkenScale.set(0f);
        PoseStack flattened = itemPose(feature, sword, ItemStack.EMPTY);
        assertMatrix(new Matrix4f().scaling(0f, 1f, 1f), flattened);
        assertTrue(flattened.last().normal().isFinite());

        mode.set(ViewModelMode.DEFAULT);
        assertFalse(linkenScale.isVisible());
        assertTrue(system.value());
        assertFalse(systemX.isVisible());
        var pose = new PoseStack();
        feature.offset(pose, InteractionHand.MAIN_HAND, sword, HumanoidArm.RIGHT);
        assertMatrix(new Matrix4f().translation(0.55f, 0f, 0f), pose);
        assertMatrix(new Matrix4f(), itemPose(feature, sword, ItemStack.EMPTY));
    }

    private static PoseStack itemPose(HandTweaksFeature feature, ItemStack item, ItemStack active) {
        var pose = new PoseStack();
        feature.itemPose(pose, InteractionHand.MAIN_HAND, item, HumanoidArm.RIGHT, active);
        return pose;
    }

    private static void assertMatrix(Matrix4f expected, PoseStack actual) {
        assertTrue(expected.equals(actual.last().pose(), 1e-6f));
    }

    private static void enableLinken(HandTweaksFeature feature) {
        setting(feature, "viewmodelmode").set(ViewModelMode.LINKEN);
    }

    @SuppressWarnings("unchecked")
    private static <T> Setting<T> setting(HandTweaksFeature feature, String id) {
        return (Setting<T>) feature.setting(id).orElseThrow();
    }
}
