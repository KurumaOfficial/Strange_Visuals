package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.Setting;
import org.junit.jupiter.api.Test;

final class TargetRigTest {

    @Test
    void theRigHasItsOwnSettingsAndHidesTheSharedBehaviour() {
        var feature = new TargetRenderFeature();
        @SuppressWarnings("unchecked")
        var variant = (Setting<TargetRenderFeature.Variant>) feature.setting("variant").orElseThrow();
        var rig = feature.setting("rig").orElseThrow();
        var behaviour = feature.setting("behavior").orElseThrow();
        assertFalse(rig.isVisible());
        assertTrue(behaviour.isVisible());

        variant.set(TargetRenderFeature.Variant.RIG);
        assertTrue(rig.isVisible());
        assertFalse(behaviour.isVisible());
        assertEquals(TargetRig.Style.ORBIT, feature.setting("rigstyle").orElseThrow().value());
        assertEquals(true, feature.setting("rigreact").orElseThrow().value());
        assertEquals(0xFFAFC6FF, feature.setting("rigcolor").orElseThrow().value());
        var size = (FloatSetting) feature.setting("rigsize").orElseThrow();
        var hold = (FloatSetting) feature.setting("righold").orElseThrow();
        var speed = (FloatSetting) feature.setting("rigspeed").orElseThrow();
        assertEquals(1.0f, size.get());
        assertEquals(1.8f, hold.get());
        assertEquals(1.0f, speed.get());
        hold.set(5.4f);
        speed.set(0.1f);
        assertEquals(5.0f, hold.get());
        assertEquals(0.2f, speed.get());
    }

    @Test
    void theFlareFadesQuadraticallyOverFourTenthsOfASecond() {
        assertEquals(1.0f, TargetRig.reaction(0.0f));
        assertEquals(0.25f, TargetRig.reaction(0.2f), 1.0e-6f);
        assertEquals(0.0f, TargetRig.reaction(0.4f));
        assertEquals(0.0f, TargetRig.reaction(3.0f));
    }

    @Test
    void theRunnerLightsAnArcBehindItsHead() {
        assertEquals(1.0f, TargetRig.runner(1.0f, 1.0f));
        assertEquals(0.25f, TargetRig.runner(0.35f, 1.0f), 1.0e-5f);
        assertEquals(0.0f, TargetRig.runner(1.2f, 1.0f));
        assertEquals(0.0f, TargetRig.runner(-1.0f, 1.0f));
        float wrapped = TargetRig.runner((float) (Math.PI * 2.0) - 0.1f, 0.2f);
        assertTrue(wrapped > 0.5f && wrapped < 0.6f);
    }

    @Test
    void stepsAreCappedAndNothingIsShownWithoutATarget() {
        var rig = new TargetRig();
        assertEquals(0.0f, rig.step(5_000_000_000L));
        assertEquals(0.05f, rig.step(9_000_000_000L));
        assertEquals(0.02f, rig.step(9_020_000_000L), 1.0e-6f);
        assertTrue(rig.follow(null, 1.8f, 0.05f));
        assertEquals(0.0f, rig.presence());
    }
}
