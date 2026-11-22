package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.features.visuals.TrajectoriesFeature.Flight;
import net.minecraft.world.phys.Vec3;
import org.junit.jupiter.api.Test;

final class TrajectoriesFeatureTest {

    @Test
    void usesTheVanillaLaunchAngleAndPotionVerticalOffset() {
        var straight = TrajectoriesFeature.direction(0, 0, 0);
        assertEquals(1.0, straight.z, 0.0001);
        var east = TrajectoriesFeature.direction(0, -90, 0);
        assertEquals(1.0, east.x, 0.0001);
        var potion = TrajectoriesFeature.direction(0, 0, -20);
        assertEquals(1.0, potion.length(), 0.0001);
        assertTrue(potion.y > 0.3);
    }

    @Test
    void appliesGravityAndWaterResistanceForEachProjectileFamily() {
        var forward = new Vec3(0, 0, 1);
        assertEquals(-0.0297, Flight.THROWN.accelerate(forward, false).y, 0.0001);
        assertEquals(-0.04, Flight.POTION.accelerate(forward, true).y, 0.0001);
        assertEquals(-0.05, Flight.ARROW.accelerate(forward, false).y, 0.0001);
        assertEquals(0.6, Flight.ARROW.accelerate(forward, true).z, 0.0001);
        assertEquals(0.99, Flight.TRIDENT.accelerate(forward, true).z, 0.0001);
        assertEquals(forward, Flight.WIND.accelerate(forward, false));
    }
}
