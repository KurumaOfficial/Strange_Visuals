package dev.kuruma.render;

import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PipelinesTest {
    @Test
    void guiSolidUsesModernGuiState() {
        var pipeline = Pipelines.GUI_SOLID;

        assertEquals("kuruma:pipeline/gui_solid", pipeline.getLocation().toString());
        assertEquals("kuruma:core/gui_solid", pipeline.getVertexShader().toString());
        assertEquals("kuruma:core/gui_solid", pipeline.getFragmentShader().toString());
        assertEquals(DefaultVertexFormat.POSITION_COLOR, pipeline.getVertexFormat());
        assertEquals(VertexFormat.Mode.QUADS, pipeline.getVertexFormatMode());
        assertEquals(DepthTestFunction.NO_DEPTH_TEST, pipeline.getDepthTestFunction());
        assertFalse(pipeline.isCull());
        assertFalse(pipeline.isWriteDepth());
        assertTrue(pipeline.getBlendFunction().isPresent());
        assertTrue(pipeline.getSamplers().isEmpty());
    }
}
