package dev.kuruma.features.hud.watermark;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class WatermarkLayoutTest {
    private static final float EPSILON = 0.001f;

    @Test
    void defaultFpsIsOnePanelLine() {
        WatermarkLayout layout = new WatermarkLayout();
        WatermarkComponent[] components = {WatermarkComponent.FPS};
        float[] widths = {60.0f};

        layout.compute(WatermarkStyle.MONO, components, widths, 1);

        assertEquals(1, layout.lineCount());
        assertEquals(0, layout.lineStart(0));
        assertEquals(1, layout.lineEnd(0));
        assertEquals(70.0f, layout.contentWidth(), EPSILON);
        assertEquals(16.0f, layout.totalHeight(), EPSILON);
    }

    @Test
    void iconAddsPanelAndGapButNoSeparatorToFirstText() {
        WatermarkLayout layout = new WatermarkLayout();
        WatermarkComponent[] components = {WatermarkComponent.ICON, WatermarkComponent.FPS};
        float[] widths = {16.0f, 60.0f};

        layout.compute(WatermarkStyle.MONO, components, widths, 2);

        assertEquals(1, layout.lineCount());
        assertEquals(16.0f + 4.0f + 60.0f + 10.0f, layout.contentWidth(), EPSILON);
    }

    @Test
    void threeComponentsGetSeparatorSpacing() {
        WatermarkLayout layout = new WatermarkLayout();
        WatermarkComponent[] components = {
            WatermarkComponent.FPS,
            WatermarkComponent.PING,
            WatermarkComponent.MEMORY
        };
        float[] widths = {50.0f, 40.0f, 30.0f};

        layout.compute(WatermarkStyle.MONO, components, widths, 3);

        assertEquals(1, layout.lineCount());
        assertEquals(50.0f + 40.0f + 30.0f + 3 * 10.0f + 2 * 10.0f, layout.contentWidth(), EPSILON);
    }

    @Test
    void manyComponentsWrapWithoutExceedingContentWidth() {
        WatermarkLayout layout = new WatermarkLayout();
        WatermarkComponent[] components = {
            WatermarkComponent.FPS,
            WatermarkComponent.SERVER_IP,
            WatermarkComponent.PING,
            WatermarkComponent.MEMORY,
            WatermarkComponent.CPU
        };
        float[] widths = {70.0f, 90.0f, 55.0f, 50.0f, 60.0f};

        layout.compute(WatermarkStyle.MONO, components, widths, 5);

        assertTrue(layout.lineCount() > 1);
        for (int line = 0; line < layout.lineCount(); line++) {
            assertTrue(layout.lineWidth(line) <= WatermarkLayout.CONTENT_MAX_WIDTH + EPSILON);
        }
        assertEquals(
            layout.lineCount() * 16.0f + (layout.lineCount() - 1) * 4.0f,
            layout.totalHeight(),
            EPSILON
        );
    }

    @Test
    void splitStyleKeepsEachComponentInItsOwnPanel() {
        WatermarkLayout layout = new WatermarkLayout();
        WatermarkComponent[] components = {WatermarkComponent.ICON, WatermarkComponent.FPS};
        float[] widths = {16.0f, 60.0f};

        layout.compute(WatermarkStyle.SPLIT, components, widths, 2);

        assertEquals(1, layout.lineCount());
        assertEquals(16.0f + 4.0f + 60.0f + 10.0f, layout.contentWidth(), EPSILON);
    }

    @Test
    void digitCountHasNoAllocationSensitiveStringConversion() {
        assertEquals(1, WatermarkMetrics.digits(0));
        assertEquals(1, WatermarkMetrics.digits(9));
        assertEquals(2, WatermarkMetrics.digits(10));
        assertEquals(3, WatermarkMetrics.digits(999));
        assertEquals(4, WatermarkMetrics.digits(-1000));
    }
}
