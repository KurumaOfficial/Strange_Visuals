package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import net.minecraft.world.phys.Vec3;
import org.junit.jupiter.api.Test;

class Style9AshTest {

    @Test
    void ashStartsAboveTheTargetAndFalls() {
        var center = Style9Ash.drift(new Vec3(-3.0, 71.0, 8.0), 1.0f, 0.0, 0.0, 0.0, 0.0);
        assertEquals(new Style9Ash.Drift(-3.0, 73.0, 8.0, -0.1), center);
    }

    @Test
    void spreadScalesTheSourceCloudAndVariationInFallSpeed() {
        var wide = Style9Ash.drift(Vec3.ZERO, 2.0f, 1.0, 1.0, -1.0, 1.0);
        assertEquals(0.4, wide.x(), 1e-9);
        assertEquals(-0.4, wide.z(), 1e-9);
        assertEquals(1.9070162554, wide.y(), 1e-9);
        assertEquals(-0.1929837446, wide.down(), 1e-9);
    }

    @Test
    void theAmountStaysInItsBand() {
        assertTrue(Style9Ash.MIN_AMOUNT >= 10 && Style9Ash.MAX_AMOUNT <= 80);
    }
}
