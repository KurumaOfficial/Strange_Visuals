package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;

import net.minecraft.world.phys.Vec3;
import org.junit.jupiter.api.Test;

final class DeathCoordinatesTest {

    @Test
    void reportsTheBlockCoordinatesInXYZOrderIncludingNegativeValues() {
        assertEquals("X=-124 Y=-60 Z=72", AutoRespawnFeature.formatBlock("X=%d Y=%d Z=%d",
            new Vec3(-123.25, -60, 72.99)));
    }
}
