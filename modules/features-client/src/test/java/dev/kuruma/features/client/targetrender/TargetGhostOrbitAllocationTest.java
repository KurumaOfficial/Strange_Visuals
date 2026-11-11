package dev.kuruma.features.client.targetrender;

import dev.kuruma.features.client.perf.AllocationProbe;
import org.joml.Vector3f;
import org.junit.jupiter.api.Test;

class TargetGhostOrbitAllocationTest {
    private static volatile float sink;

    @Test
    void atomicDispatchReusesScratch() {
        TargetGhostOrbit orbit = new TargetGhostOrbit(
            TargetGhostTrajectory.ATOMIC,
            4,
            13,
            1.0f,
            1.6f,
            0.5f,
            1.0f,
            10.0
        );
        TargetGhostOrbit.AtomicTrig trig = new TargetGhostOrbit.AtomicTrig();
        Vector3f out = new Vector3f();

        AllocationProbe.assertNoAllocation("TargetGhostOrbit.atomic", () -> {
            orbit.atomicTrig(0, trig);
            orbit.offset(0, 1.0f, orbit.phaseShift(0), trig, out);
            sink = out.x;
        });
    }
}
