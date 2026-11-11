package dev.kuruma.render;

import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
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

    @Test
    void guiTextBatchesGlyphQuadsWithAtlasSampler() {
        var pipeline = Pipelines.GUI_TEXT;

        assertEquals("kuruma:pipeline/gui_text", pipeline.getLocation().toString());
        assertEquals("kuruma:core/gui_text", pipeline.getVertexShader().toString());
        assertEquals("kuruma:core/gui_text", pipeline.getFragmentShader().toString());
        assertEquals(DefaultVertexFormat.POSITION_TEX_COLOR, pipeline.getVertexFormat());
        assertEquals(VertexFormat.Mode.QUADS, pipeline.getVertexFormatMode());
        assertEquals(DepthTestFunction.NO_DEPTH_TEST, pipeline.getDepthTestFunction());
        assertFalse(pipeline.isCull());
        assertFalse(pipeline.isWriteDepth());
        assertTrue(pipeline.getBlendFunction().isPresent());
        assertEquals(1, pipeline.getSamplers().size());
        assertEquals("Sampler0", pipeline.getSamplers().getFirst());
    }

    @Test
    void guiTexturedBlendsMatchSoup() {
        var additive = Pipelines.GUI_TEXTURED_ADDITIVE;
        var screen = Pipelines.GUI_TEXTURED_SCREEN;

        assertEquals("kuruma:core/gui_textured", additive.getVertexShader().toString());
        assertEquals("kuruma:core/gui_textured", additive.getFragmentShader().toString());
        assertEquals(DefaultVertexFormat.POSITION_TEX_COLOR, additive.getVertexFormat());
        assertEquals(DepthTestFunction.NO_DEPTH_TEST, additive.getDepthTestFunction());
        assertFalse(additive.isCull());
        assertFalse(additive.isWriteDepth());
        assertEquals(
            java.util.Optional.of(Pipelines.ADDITIVE_SRC_ALPHA),
            additive.getBlendFunction()
        );
        assertEquals(java.util.List.of("Sampler0"), additive.getSamplers());

        assertEquals("kuruma:pipeline/gui_textured_screen", screen.getLocation().toString());
        assertEquals(
            java.util.Optional.of(Pipelines.SMOKE_SCREEN),
            screen.getBlendFunction()
        );
        assertEquals(DefaultVertexFormat.POSITION_TEX_COLOR, screen.getVertexFormat());
        assertEquals(java.util.List.of("Sampler0"), screen.getSamplers());
    }

    @Test
    void sdfRectCarriesSdfVertexData() {
        var pipeline = Pipelines.SDF_RECT;
        var format = Pipelines.SDF_RECT_FORMAT;

        assertEquals("kuruma:pipeline/sdf_rect", pipeline.getLocation().toString());
        assertEquals("kuruma:core/sdf_rect", pipeline.getVertexShader().toString());
        assertEquals("kuruma:core/sdf_rect", pipeline.getFragmentShader().toString());
        assertEquals(format, pipeline.getVertexFormat());
        assertEquals(VertexFormat.Mode.QUADS, pipeline.getVertexFormatMode());
        assertEquals(DepthTestFunction.NO_DEPTH_TEST, pipeline.getDepthTestFunction());
        assertFalse(pipeline.isCull());
        assertFalse(pipeline.isWriteDepth());
        assertTrue(pipeline.getBlendFunction().isPresent());
        assertTrue(pipeline.getSamplers().isEmpty());

        assertEquals(5, format.getElements().size());
        assertTrue(format.contains(VertexFormatElement.POSITION));
        assertTrue(format.contains(VertexFormatElement.COLOR));
        assertTrue(format.contains(VertexFormatElement.UV0));
        assertTrue(format.contains(VertexFormatElement.UV1));
        assertTrue(format.contains(VertexFormatElement.UV2));
    }

    @Test
    void sdfOutlineReusesSdfVertexFormat() {
        var pipeline = Pipelines.SDF_OUTLINE;

        assertEquals("kuruma:pipeline/sdf_outline", pipeline.getLocation().toString());
        assertEquals("kuruma:core/sdf_rect", pipeline.getVertexShader().toString());
        assertEquals("kuruma:core/sdf_outline", pipeline.getFragmentShader().toString());
        assertEquals(Pipelines.SDF_RECT_FORMAT, pipeline.getVertexFormat());
        assertEquals(VertexFormat.Mode.QUADS, pipeline.getVertexFormatMode());
        assertEquals(DepthTestFunction.NO_DEPTH_TEST, pipeline.getDepthTestFunction());
        assertFalse(pipeline.isCull());
        assertFalse(pipeline.isWriteDepth());
        assertTrue(pipeline.getBlendFunction().isPresent());
    }

    @Test
    void sdfArcUsesArcVertexLayout() {
        var pipeline = Pipelines.SDF_ARC;
        var format = Pipelines.SDF_ARC_FORMAT;

        assertEquals("kuruma:pipeline/sdf_arc", pipeline.getLocation().toString());
        assertEquals("kuruma:core/sdf_arc", pipeline.getVertexShader().toString());
        assertEquals("kuruma:core/sdf_arc", pipeline.getFragmentShader().toString());
        assertEquals(format, pipeline.getVertexFormat());
        assertEquals(VertexFormat.Mode.QUADS, pipeline.getVertexFormatMode());
        assertEquals(DepthTestFunction.NO_DEPTH_TEST, pipeline.getDepthTestFunction());
        assertFalse(pipeline.isCull());
        assertFalse(pipeline.isWriteDepth());
        assertTrue(pipeline.getBlendFunction().isPresent());

        assertEquals(6, format.getElements().size());
        assertTrue(format.contains(VertexFormatElement.POSITION));
        assertTrue(format.contains(VertexFormatElement.COLOR));
        assertTrue(format.contains(VertexFormatElement.UV0));
        assertTrue(format.contains(VertexFormatElement.UV1));
        assertTrue(format.contains(VertexFormatElement.UV2));
        assertTrue(format.contains(VertexFormatElement.NORMAL));
    }

    @Test
    void guiInvertUsesBlazeInvertBlend() {
        var pipeline = Pipelines.GUI_INVERT;

        assertEquals("kuruma:pipeline/gui_invert", pipeline.getLocation().toString());
        assertEquals("kuruma:core/gui_solid", pipeline.getVertexShader().toString());
        assertEquals("kuruma:core/gui_solid", pipeline.getFragmentShader().toString());
        assertEquals(DefaultVertexFormat.POSITION_COLOR, pipeline.getVertexFormat());
        assertEquals(VertexFormat.Mode.QUADS, pipeline.getVertexFormatMode());
        assertEquals(DepthTestFunction.NO_DEPTH_TEST, pipeline.getDepthTestFunction());
        assertFalse(pipeline.isCull());
        assertEquals(
            java.util.Optional.of(com.mojang.blaze3d.pipeline.BlendFunction.INVERT),
            pipeline.getBlendFunction()
        );
    }

    @Test
    void trailRibbonUsesTranslucentDepthState() {
        var pipeline = Pipelines.TRAIL_RIBBON;

        assertEquals("kuruma:pipeline/trail_ribbon", pipeline.getLocation().toString());
        assertEquals("kuruma:core/gui_solid", pipeline.getVertexShader().toString());
        assertEquals("kuruma:core/gui_solid", pipeline.getFragmentShader().toString());
        assertEquals(DefaultVertexFormat.POSITION_COLOR, pipeline.getVertexFormat());
        assertEquals(VertexFormat.Mode.QUADS, pipeline.getVertexFormatMode());
        assertEquals(DepthTestFunction.LEQUAL_DEPTH_TEST, pipeline.getDepthTestFunction());
        assertFalse(pipeline.isCull());
        assertFalse(pipeline.isWriteDepth());
        assertEquals(
            java.util.Optional.of(com.mojang.blaze3d.pipeline.BlendFunction.TRANSLUCENT),
            pipeline.getBlendFunction()
        );
        assertTrue(pipeline.getSamplers().isEmpty());
    }

    @Test
    void particleAdditiveUsesSoupBlend() {
        var pipeline = Pipelines.PARTICLE_ADDITIVE;

        assertEquals("kuruma:pipeline/particle_additive", pipeline.getLocation().toString());
        assertEquals("kuruma:core/particle_textured", pipeline.getVertexShader().toString());
        assertEquals("kuruma:core/particle_textured", pipeline.getFragmentShader().toString());
        assertEquals(DefaultVertexFormat.POSITION_TEX_COLOR, pipeline.getVertexFormat());
        assertEquals(VertexFormat.Mode.QUADS, pipeline.getVertexFormatMode());
        assertEquals(DepthTestFunction.LEQUAL_DEPTH_TEST, pipeline.getDepthTestFunction());
        assertFalse(pipeline.isCull());
        assertFalse(pipeline.isWriteDepth());
        assertEquals(
            java.util.Optional.of(Pipelines.ADDITIVE_SRC_ALPHA),
            pipeline.getBlendFunction()
        );
        assertEquals(java.util.List.of("Sampler0"), pipeline.getSamplers());
    }

    @Test
    void particleOverlaySkipsDepthTest() {
        var pipeline = Pipelines.PARTICLE_ADDITIVE_OVERLAY;

        assertEquals(
            "kuruma:pipeline/particle_additive_overlay",
            pipeline.getLocation().toString()
        );
        assertEquals("kuruma:core/particle_textured", pipeline.getVertexShader().toString());
        assertEquals("kuruma:core/particle_textured", pipeline.getFragmentShader().toString());
        assertEquals(DefaultVertexFormat.POSITION_TEX_COLOR, pipeline.getVertexFormat());
        assertEquals(VertexFormat.Mode.QUADS, pipeline.getVertexFormatMode());
        assertEquals(DepthTestFunction.NO_DEPTH_TEST, pipeline.getDepthTestFunction());
        assertFalse(pipeline.isCull());
        assertFalse(pipeline.isWriteDepth());
        assertEquals(
            java.util.Optional.of(Pipelines.ADDITIVE_SRC_ALPHA),
            pipeline.getBlendFunction()
        );
        assertEquals(java.util.List.of("Sampler0"), pipeline.getSamplers());
    }

    @Test
    void particleSmokeUsesSoupScreenBlend() {
        var pipeline = Pipelines.PARTICLE_SMOKE;

        assertEquals("kuruma:pipeline/particle_smoke", pipeline.getLocation().toString());
        assertEquals("kuruma:core/particle_textured", pipeline.getVertexShader().toString());
        assertEquals("kuruma:core/particle_textured", pipeline.getFragmentShader().toString());
        assertEquals(DefaultVertexFormat.POSITION_TEX_COLOR, pipeline.getVertexFormat());
        assertEquals(VertexFormat.Mode.QUADS, pipeline.getVertexFormatMode());
        assertEquals(DepthTestFunction.LEQUAL_DEPTH_TEST, pipeline.getDepthTestFunction());
        assertFalse(pipeline.isCull());
        assertFalse(pipeline.isWriteDepth());
        assertEquals(
            java.util.Optional.of(Pipelines.SMOKE_SCREEN),
            pipeline.getBlendFunction()
        );
        assertEquals(java.util.List.of("Sampler0"), pipeline.getSamplers());
    }
}
