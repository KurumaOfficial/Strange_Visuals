package dev.kuruma.render;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.junit.jupiter.api.Test;

/**
 * How far the hand outline shader samples, which the culling of its pixels relies on (ADR-0390). The shader is the
 * reference's text; this test reads its spiral table from it and replays its ring and field loops, so a change in the
 * shader text breaks the test instead of the picture.
 */
class Style8HandCullTest {

    private static final String SHADER_PATH = "/assets/kuruma/shaders/core/style8_hand_outline.fsh";

    private static String shader() throws IOException {
        try (InputStream in = Style8HandCullTest.class.getResourceAsStream(SHADER_PATH)) {
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        }
    }

    private static float[][] spiral(String text) {
        Matcher block = Pattern.compile("SPIRAL\\[16\\] = vec2\\[\\]\\((.*?)\\);", Pattern.DOTALL).matcher(text);
        assertTrue(block.find());
        Matcher point = Pattern.compile("vec2\\(\\s*(-?[0-9.]+),\\s*(-?[0-9.]+)\\)").matcher(block.group(1));
        float[][] points = new float[16][];
        int n = 0;
        while (point.find()) {
            points[n++] = new float[] {Float.parseFloat(point.group(1)), Float.parseFloat(point.group(2))};
        }
        assertEquals(16, n);
        return points;
    }

    /** The largest distance of any sample the shader takes for the look, replaying its loops (see the shader's ring() and field()). */
    private static double furthest(float[][] spiral, int style, float width, float reach) {
        double most = 0.0;
        if (style > 0) {
            most = Math.max(most, ring(spiral, width));
        }
        if (style == 2) {
            most = Math.max(most, field(spiral, reach));
        } else if (style == 3) {
            most = Math.max(most, field(spiral, reach * 1.6f));
        } else if (style == 4) {
            most = Math.max(most, Math.max(ring(spiral, width * 0.82f), Math.max(ring(spiral, width * 1.2f), field(spiral, reach))));
        }
        return most;
    }

    private static double ring(float[][] spiral, float radius) {
        double most = 0.0;
        for (float[] point : spiral) {
            most = Math.max(most, Math.hypot(point[0], point[1]) * radius);
        }
        return most;
    }

    private static double field(float[][] spiral, float reach) {
        double most = 0.0;
        for (int step = 1; step <= 5; step++) {
            float radius = reach * step * 0.2f;
            for (int i = 0; i < 16; i++) {
                int index = (i + step * 3) % 16;
                float jitter = 1.0f + ((i + step) % 3) * 0.06f;
                most = Math.max(most, Math.hypot(spiral[index][0], spiral[index][1]) * radius * jitter);
            }
        }
        return most;
    }

    @Test
    void theShaderStillHasTheLoopsTheReachIsDerivedFrom() throws IOException {
        String text = shader();
        for (String piece : new String[] {"for (int step = 1; step <= 5; step++)", "reach * float(step) * 0.2",
            "float((i + step) % 3) * 0.06", "int index = (i + step * 3) % 16;", "ring(texel, width * 0.82)",
            "ring(texel, width * 1.2)", "field(texel, reach * 1.6)", "return texture(Sampler1, at).g;"}) {
            assertTrue(text.contains(piece), piece);
        }
    }

    @Test
    void theReachNeverFallsShortOfASampleAndIsNotWasteful() throws IOException {
        float[][] spiral = spiral(shader());
        for (Style8HandFx.Outline outline : Style8HandFx.Outline.values()) {
            for (float strength = 0.2f; strength <= 2.5f + 1e-4f; strength += 0.05f) {
                float width = 1.4f + strength * 1.1f;
                float far = 10.0f + strength * 14.0f;
                double actual = furthest(spiral, outline.ordinal(), width, far);
                float stated = Style8HandFx.sampleReach(outline, strength);
                assertTrue(stated >= actual, outline + " at " + strength + ": " + stated + " < " + actual);
                assertTrue(stated <= actual * 1.02 + 0.01, outline + " at " + strength + ": " + stated + " is far above " + actual);
            }
        }
    }

    @Test
    void theMaskIsWidenedByEnoughBlocksForTheReachAndAFootprintPixel() {
        for (Style8HandFx.Outline outline : Style8HandFx.Outline.values()) {
            for (float strength = 0.2f; strength <= 2.5f + 1e-4f; strength += 0.05f) {
                int blocks = Style8HandFx.cullBlocks(outline, strength);
                assertTrue(blocks >= 1 && blocks <= Style8HandFx.MAX_CULL_BLOCKS, outline + " " + strength + ": " + blocks);
                // A pixel is up to 7 pixels into its block, a sample reads one more pixel (bilinear footprint).
                assertTrue(blocks * Style8HandFx.BLOCK >= Style8HandFx.sampleReach(outline, strength) + 1.0f + 7.0f,
                    outline + " at " + strength);
            }
        }
    }

    @Test
    void knownValues() {
        // Energy at the largest strength: the field's reach, 1.12 * (10 + 2.5 * 14) = 50.4, a little over.
        assertEquals(50.45f, Style8HandFx.sampleReach(Style8HandFx.Outline.ENERGY, 2.5f), 0.01f);
        assertEquals(8, Style8HandFx.cullBlocks(Style8HandFx.Outline.ENERGY, 2.5f));
        // Aura: 1.12 * 1.6 * 45 = 80.6.
        assertEquals(80.72f, Style8HandFx.sampleReach(Style8HandFx.Outline.AURA, 2.5f), 0.02f);
        assertEquals(12, Style8HandFx.cullBlocks(Style8HandFx.Outline.AURA, 2.5f));
        assertEquals(0.0f, Style8HandFx.sampleReach(Style8HandFx.Outline.NONE, 1.0f));
    }

    @Test
    void anOutlineThatReachesTooFarIsNotCulled() {
        assertEquals(-1, Style8HandFx.cullBlocks(Style8HandFx.Outline.AURA, 6.0f));
        assertEquals(-1, Style8HandFx.cullBlocks(Style8HandFx.Outline.AURA, Float.NaN));
    }
}
