package dev.kuruma.render;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

final class ScreenMotionBlurTest {
    @Test
    void seedsTheFirstFrameAndAlternatesDistinctReadAndWriteTargets() {
        var history = new ScreenMotionBlur.History();
        history.observeWorld(new Object());
        history.observeSource(new Object());
        assertNeedsSeed(history);

        history.commitFrame();
        assertEquals(0, history.readIndex());
        assertEquals(1, history.writeIndex());
        assertFalse(history.blended());

        for (int frame = 0; frame < 16; frame++) {
            assertNotEquals(history.readIndex(), history.writeIndex());
            int next = history.writeIndex();
            history.commitFrame();
            assertEquals(next, history.readIndex());
            assertTrue(history.blended());
        }
    }

    @Test
    void worldChangeTargetReplacementAndReleaseEachRequireASeed() {
        var history = new ScreenMotionBlur.History();
        Object world = new Object();
        Object resizedTarget = new Object();
        history.observeWorld(world);
        history.observeSource(new Object());
        history.commitFrame();
        history.commitFrame();

        history.observeWorld(world);
        assertTrue(history.blended());
        history.observeSource(resizedTarget);
        assertNeedsSeed(history);

        history.commitFrame();
        history.observeSource(resizedTarget);
        assertEquals(0, history.readIndex());
        history.observeWorld(new Object());
        assertNeedsSeed(history);

        history.commitFrame();
        history.commitFrame();
        history.clear();
        assertNeedsSeed(history);
    }

    private static void assertNeedsSeed(ScreenMotionBlur.History history) {
        assertEquals(-1, history.readIndex());
        assertEquals(0, history.writeIndex());
        assertFalse(history.blended());
    }
}
