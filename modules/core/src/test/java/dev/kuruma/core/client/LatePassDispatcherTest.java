package dev.kuruma.core.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.client.LatePasses.Stage;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.core.feature.FeatureManager;
import dev.kuruma.core.service.DefaultServiceRegistry;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

/** The late world stage: nothing runs with no pass, stages keep their order, a failing pass is dropped (ADR-0359). */
class LatePassDispatcherTest {

    private final FeatureManager features = new FeatureManager(new DefaultServiceRegistry());
    private final LatePassDispatcher late = new LatePassDispatcher(features);
    private final List<String> calls = new ArrayList<>();

    private WorldRender.DepthEffect pass(String name) {
        return (target, far, yaw, pitch) -> calls.add(name);
    }

    @Test
    void nothingIsWantedAndNothingRunsWithoutAPass() {
        assertFalse(late.wanted(Stage.LAYERS));
        assertFalse(late.wanted(Stage.BLUR));
        late.run(null, 256f, 0f, 0f);
        assertTrue(calls.isEmpty());
    }

    @Test
    void layersRunBeforeTheBlurWhateverTheOrderTheyWereAdded() {
        late.add(Stage.BLUR, pass("blur"));
        late.add(Stage.LAYERS, pass("weather"));
        late.add(Stage.LAYERS, pass("fire"));
        late.run(null, 256f, 0f, 0f);
        assertEquals(List.of("weather", "fire", "blur"), calls);
    }

    @Test
    void whatStaysSharpRunsAfterTheBlur() {
        late.add(Stage.AFTER_BLUR, pass("marks"));
        late.add(Stage.BLUR, pass("blur"));
        late.add(Stage.LAYERS, pass("weather"));
        assertTrue(late.wanted(Stage.AFTER_BLUR));
        late.run(null, 256f, 0f, 0f);
        assertEquals(List.of("weather", "blur", "marks"), calls);
    }

    @Test
    void aPassRemovedIsNotCalledAndTheStageEmpties() {
        WorldRender.DepthEffect blur = pass("blur");
        late.add(Stage.BLUR, blur);
        late.add(Stage.BLUR, blur);
        assertTrue(late.wanted(Stage.BLUR));
        late.remove(blur);
        assertFalse(late.wanted(Stage.BLUR), "added twice is added once");
        late.run(null, 256f, 0f, 0f);
        assertTrue(calls.isEmpty());
        late.remove(blur);
        assertFalse(late.wanted(Stage.BLUR), "removing what is not there changes nothing");
    }

    @Test
    void aFailingPassIsDroppedAndTheOthersStillRun() {
        late.add(Stage.LAYERS, (target, far, yaw, pitch) -> {
            calls.add("broken");
            throw new IllegalStateException("late pass failure under test");
        });
        late.add(Stage.BLUR, pass("blur"));
        late.run(null, 256f, 0f, 0f);
        late.run(null, 256f, 0f, 0f);
        assertEquals(List.of("broken", "blur", "blur"), calls);
        assertFalse(late.wanted(Stage.LAYERS));
        assertTrue(late.wanted(Stage.BLUR));
    }

    /** With no pass added the stage costs a few counter reads and not a byte (ADR-0323, ADR-0359). */
    @Test
    void anEmptyStageAllocatesNothing() {
        var threads = (com.sun.management.ThreadMXBean) java.lang.management.ManagementFactory.getThreadMXBean();
        for (int i = 0; i < 20_000; i++) {
            late.run(null, 256f, 0f, 0f);
            late.wanted(Stage.BLUR);
        }
        long before = threads.getThreadAllocatedBytes(Thread.currentThread().threadId());
        for (int i = 0; i < 100_000; i++) {
            late.run(null, 256f, 0f, 0f);
            late.wanted(Stage.LAYERS);
        }
        long after = threads.getThreadAllocatedBytes(Thread.currentThread().threadId());
        assertTrue(after - before < 4096, "allocated " + (after - before) + " bytes in 100000 empty frames");
    }
}
