package dev.kuruma.menu.screens.style5;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.InputStream;
import java.security.MessageDigest;
import java.util.HexFormat;
import org.junit.jupiter.api.Test;

/** The greeting file is the reference's, byte for byte, and the player draws what its keyframes say. */
class StrokeAnimationTest {

    private static final String FILE = "/assets/kuruma/textures/start/style5/welcome.json";

    private static float length(float[] points) {
        float total = 0;
        for (int i = 2; i + 1 < points.length; i += 2) {
            total += (float) Math.hypot(points[i] - points[i - 2], points[i + 1] - points[i - 1]);
        }
        return total;
    }

    @Test
    void theFileIsTheReferencesBytes() throws Exception {
        try (InputStream in = StrokeAnimationTest.class.getResourceAsStream(FILE)) {
            byte[] bytes = in.readAllBytes();
            assertEquals(7778, bytes.length);
            assertEquals("a60bfde0a43329b71d81c34e4cc90b4bf6cb3c982afb439cc600c71758ec60df", HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(bytes)));
        }
    }

    @Test
    void sizeLengthAndStroke() {
        StrokeAnimation animation = StrokeAnimation.load(FILE);
        assertEquals(428, animation.width());
        assertEquals(123, animation.height());
        assertEquals(9, animation.strokeWidth());
        assertEquals(493f / 60f, animation.seconds(), 1e-4);
    }

    @Test
    void theStrokeIsWrittenThenRubbedOutFromItsStart() {
        StrokeAnimation animation = StrokeAnimation.load(FILE);
        // Before the end of the trim starts to move (frame 12) nothing shows.
        assertEquals(0, animation.points(0.1f).length);
        float early = length(animation.points(1.2f));
        float middle = length(animation.points(2.5f));
        float written = length(animation.points(4.0f));
        assertTrue(early > 0 && early < middle && middle < written, early + " " + middle + " " + written);
        // From frame 292 (4.87 s) the start moves up and the shown length falls to nothing at frame 470.
        assertTrue(length(animation.points(6.5f)) < written);
        assertEquals(0, animation.points(493f / 60f - 0.01f).length);
    }

    @Test
    void theStrokeStaysInsideTheArtboard() {
        StrokeAnimation animation = StrokeAnimation.load(FILE);
        for (float seconds = 0.5f; seconds < 7; seconds += 0.25f) {
            float[] points = animation.points(seconds);
            for (int i = 0; i + 1 < points.length; i += 2) {
                assertTrue(points[i] > -30 && points[i] < animation.width() + 30, seconds + " x " + points[i]);
                assertTrue(points[i + 1] > -40 && points[i + 1] < animation.height() + 40, seconds + " y " + points[i + 1]);
            }
        }
    }

    @Test
    void theStartOfTheStrokeIsTheFirstVertexMovedByTheTransforms() {
        StrokeAnimation animation = StrokeAnimation.load(FILE);
        float[] points = animation.points(1.0f);
        // Vertex 0 runs from (-188.45, -48.74) to (-187.45, -42.74) between frames 12 and 110; the layer and the
        // group together move the path by (210.962, 63.445) with a scale of one.
        assertEquals(22.5f, points[0], 1.5f);
        assertTrue(points[1] > 14.6f && points[1] < 20.8f, "y " + points[1]);
    }
}
