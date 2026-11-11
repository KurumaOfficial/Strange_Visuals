package dev.kuruma.features.client.perf;

import com.sun.management.ThreadMXBean;
import org.junit.jupiter.api.Assumptions;

import java.lang.management.ManagementFactory;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Allocation probe for hot-path regression tests.
 *
 * <p>Uses HotSpot's per-thread allocation counter so tests can verify that a warmed-up operation does
 * not create objects. The threshold is deliberately large enough for JIT/class-loading noise but far
 * below one allocation per iteration.</p>
 */
public final class AllocationProbe {
    private static final int WARMUP_ITERATIONS = 100_000;
    private static final int MEASURE_ITERATIONS = 200_000;
    private static final long MAX_BYTES = 1_000_000L;

    private AllocationProbe() {
    }

    /**
     * Runs a warmed-up action and asserts that it allocates less than the probe budget.
     *
     * @param label  assertion label
     * @param action operation to measure
     */
    public static void assertNoAllocation(String label, Runnable action) {
        ThreadMXBean bean = allocationBean();
        long threadId = Thread.currentThread().threadId();
        for (int index = 0; index < WARMUP_ITERATIONS; index++) {
            action.run();
        }
        long before = bean.getThreadAllocatedBytes(threadId);
        for (int index = 0; index < MEASURE_ITERATIONS; index++) {
            action.run();
        }
        long allocated = bean.getThreadAllocatedBytes(threadId) - before;
        assertTrue(
            allocated < MAX_BYTES,
            label + " allocated " + allocated + " bytes over " + MEASURE_ITERATIONS + " iterations"
        );
    }

    private static ThreadMXBean allocationBean() {
        java.lang.management.ThreadMXBean bean = ManagementFactory.getThreadMXBean();
        Assumptions.assumeTrue(bean instanceof ThreadMXBean, "allocation counters unavailable");
        return (ThreadMXBean) bean;
    }
}
