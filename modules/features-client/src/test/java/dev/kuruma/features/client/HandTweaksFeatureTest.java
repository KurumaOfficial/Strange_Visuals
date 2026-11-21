package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;

import net.minecraft.world.entity.HumanoidArm;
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
}
