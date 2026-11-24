package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import net.minecraft.world.phys.Vec3;
import org.junit.jupiter.api.Test;

final class Style4TrailsTest {

    @Test
    void usesHorizontalDistanceAndPreservesTheZeroThreshold() {
        assertFalse(TrailsFeature.movedHorizontally(Vec3.ZERO, new Vec3(0, 10, 0), 0.05f));
        assertFalse(TrailsFeature.movedHorizontally(Vec3.ZERO, new Vec3(0.01, 0, 0.01), 0.05f));
        assertTrue(TrailsFeature.movedHorizontally(Vec3.ZERO, new Vec3(0.04, 0, -0.04), 0.05f));
        assertTrue(TrailsFeature.movedHorizontally(Vec3.ZERO, Vec3.ZERO, 0));
    }
}
