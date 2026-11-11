package dev.kuruma.features.client.trails;

import dev.kuruma.features.client.perf.AllocationProbe;
import org.junit.jupiter.api.Test;

class TrailAllocationTest {
    private static volatile float sink;

    @Test
    void resetAndInterpolationReuseTheSegment() {
        Trail trail = new Trail();
        trail.reset(
            0.0f, 0.0f, 0.0f,
            1.0f, 2.0f, 3.0f,
            0xFFFFFFFF,
            1.8f,
            1000L,
            0L
        );

        AllocationProbe.assertNoAllocation("Trail.interpolate", () -> {
            sink = trail.interpolateX(0.5f)
                + trail.interpolateY(0.5f)
                + trail.interpolateZ(0.5f);
        });
    }
}
