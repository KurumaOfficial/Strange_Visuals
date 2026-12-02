package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.management.ManagementFactory;
import java.util.Arrays;
import org.junit.jupiter.api.Test;

/** The model taken every frame for the scanner lands in shared arrays; the one kept does not (ADR-0320). */
class FormBodyCaptureTest {

    private static final com.sun.management.ThreadMXBean THREADS =
        (com.sun.management.ThreadMXBean) ManagementFactory.getThreadMXBean();

    /** What a player model's drawing hands over: {@code quads} quads of four vertices each. */
    private static void model(FormBody.Capture capture, int quads, float shift) {
        for (int q = 0; q < quads; q++) {
            for (int c = 0; c < 4; c++) {
                capture.addVertex(q + c * 0.25f + shift, q * 0.5f, c).setUv(c * 0.5f, q / (float) quads)
                    .setNormal(0.0f, 1.0f, 0.0f);
            }
        }
    }

    private static long allocated() {
        return THREADS.getThreadAllocatedBytes(Thread.currentThread().threadId());
    }

    @Test
    void kept_body_has_arrays_of_its_own_exactly_as_long_as_its_quads() {
        FormBody.Capture capture = FormBody.target(true);
        model(capture, 5, 0.0f);
        FormBody kept = capture.body(null, 1.8f, 20.0f, true);
        assertEquals(5, kept.quads);
        assertEquals(5 * 12, kept.positions.length);
        assertEquals(5 * 8, kept.uvs.length);
        assertEquals(5 * 12, kept.normals.length);
        FormBody.Capture next = FormBody.target(true);
        model(next, 5, 3.0f);
        assertNotSame(capture, next);
        assertEquals(0.0f, kept.x(0, 0), 0.0f);
    }

    @Test
    void frame_body_reads_the_same_numbers_from_the_shared_arrays() {
        FormBody.Capture kept = FormBody.target(true);
        model(kept, 40, 0.5f);
        FormBody expected = kept.body(null, 1.8f, 0.0f, true);
        FormBody.Capture shared = FormBody.target(false);
        model(shared, 40, 0.5f);
        FormBody actual = shared.body(null, 1.8f, 0.0f, false);
        assertEquals(expected.quads, actual.quads);
        assertArrayEquals(expected.positions, Arrays.copyOf(actual.positions, expected.quads * 12));
        assertArrayEquals(expected.uvs, Arrays.copyOf(actual.uvs, expected.quads * 8));
        assertArrayEquals(expected.normals, Arrays.copyOf(actual.normals, expected.quads * 12));
        for (int q = 0; q < expected.quads; q++) {
            for (int c = 0; c < 4; c++) {
                assertEquals(expected.x(q, c), actual.x(q, c), 0.0f);
                assertEquals(expected.v(q, c), actual.v(q, c), 0.0f);
            }
            assertEquals(expected.ny(q), actual.ny(q), 0.0f);
        }
        assertSame(shared, FormBody.target(false));
    }

    @Test
    void fewerThanOneQuadIsNoBody() {
        FormBody.Capture capture = FormBody.target(false);
        capture.addVertex(0, 0, 0).setUv(0, 0).setNormal(0, 1, 0);
        assertNull(capture.body(null, 1.8f, 0.0f, false));
        assertNull(FormBody.target(true).body(null, 1.8f, 0.0f, true));
    }

    @Test
    void a_frame_of_the_scanner_makes_no_arrays() {
        int quads = 150;
        for (int i = 0; i < 3_000; i++) {
            FormBody.Capture capture = FormBody.target(false);
            model(capture, quads, i);
            capture.body(null, 1.8f, 0.0f, false);
        }
        int frames = 2_000;
        long before = allocated();
        for (int i = 0; i < frames; i++) {
            FormBody.Capture capture = FormBody.target(false);
            model(capture, quads, i);
            capture.body(null, 1.8f, 0.0f, false);
        }
        long perFrame = (allocated() - before) / frames;
        // The FormBody object itself, nothing of the three arrays (each over 4 KB at this size).
        assertTrue(perFrame <= 128, "heap bytes per frame: " + perFrame);
    }
}
