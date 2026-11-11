package dev.kuruma.features.client.handtweaks;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.kuruma.api.feature.FeatureCategory;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HandTweaksFeatureTest {
    @Test
    void featureMirrorsSoupMetadata() {
        HandTweaksFeature feature = new HandTweaksFeature();

        assertEquals("handtweaks", feature.id());
        assertEquals(FeatureCategory.OTHER, feature.category());
        assertEquals(26, feature.settings().size());
        assertFalse(feature.isEnabledByDefault());
        assertTrue(feature.showEnable());
        assertFalse(feature.active());
    }

    @Test
    void scalesAndSwingDurationFollowSettings() {
        HandTweaksFeature feature = new HandTweaksFeature();
        assertEquals(1.0f, feature.scale(net.minecraft.world.InteractionHand.MAIN_HAND));
        assertEquals(6, feature.swingDuration(6));

        feature.onEnable();
        set(feature, "mainhandscale", 1.5f);
        set(feature, "offhandscale", 0.5f);
        assertEquals(1.5f, feature.scale(net.minecraft.world.InteractionHand.MAIN_HAND));
        assertEquals(0.5f, feature.scale(net.minecraft.world.InteractionHand.OFF_HAND));

        set(feature, "enableswing", true);
        set(feature, "swingspeed", 2.0f);
        assertEquals(12, feature.swingDuration(6));
        set(feature, "swingspeed", 0.5f);
        assertEquals(3, feature.swingDuration(6));
        assertEquals(1, feature.swingDuration(1));
        set(feature, "swingspeed", 1.5f);
        assertEquals(9, feature.swingDuration(6));
        assertEquals(10, feature.swingDuration(7));
    }

    @Test
    void customSwingReplacesMainHandOnly() {
        HandTweaksFeature feature = new HandTweaksFeature();
        assertFalse(feature.overridesSwing(net.minecraft.world.InteractionHand.MAIN_HAND));

        feature.onEnable();
        set(feature, "enableswing", true);
        assertFalse(feature.overridesSwing(net.minecraft.world.InteractionHand.MAIN_HAND));

        set(feature, "swingtype", SwingType.SMOOTH);
        assertTrue(feature.overridesSwing(net.minecraft.world.InteractionHand.MAIN_HAND));
        assertFalse(feature.overridesSwing(net.minecraft.world.InteractionHand.OFF_HAND));

        PoseStack pose = new PoseStack();
        feature.applySwing(pose, 0.5f);
        assertTrue(Math.abs(pose.last().pose().m31()) > 0.0f);
    }

    @SuppressWarnings("unchecked")
    private static void set(HandTweaksFeature feature, String id, Object value) {
        ((dev.kuruma.api.setting.Setting<Object>) feature.settings().stream()
            .filter(setting -> setting.id().equals(id))
            .findFirst()
            .orElseThrow()).set(value);
    }
}
