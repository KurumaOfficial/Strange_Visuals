package dev.kuruma.render;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;

/** Depth-tested procedural patterns for the six faces of the selected block. */
public final class BlockPatternFill {

    public enum Style6Pattern { NEBULA, STARS, WEB, PLASMA }

    private static final float SURFACE_OFFSET = 0.002f;
    private static final int CYCLE_STEPS = 32_000;
    private static final double CYCLE_NANOS = 12_000_000_000.0;
    private static final long START = System.nanoTime();
    private static final VertexFormat FORMAT = VertexFormat.builder()
        .add("Position", VertexFormatElement.POSITION)
        .add("Color", VertexFormatElement.COLOR)
        .add("UV0", VertexFormatElement.UV0)
        .add("UV1", VertexFormatElement.UV1)
        .build();
    private static final RenderType STYLE5 = fill("style5_block_fill");
    private static final RenderType STYLE6 = fill("style6_block_fill");

    private static RenderType fill(String shader) {
        return RenderType.create("kuruma_" + shader, RenderSetup.builder(RenderPipeline.builder()
            .withLocation(GuiPipelines.id("pipeline/" + shader))
            .withVertexShader(GuiPipelines.id("core/style5_block_fill"))
            .withFragmentShader(GuiPipelines.id("core/" + shader))
            .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
            .withUniform("Projection", UniformType.UNIFORM_BUFFER)
            .withBlend(BlendFunction.TRANSLUCENT)
            .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
            .withDepthWrite(false)
            .withCull(true)
            .withVertexFormat(FORMAT, VertexFormat.Mode.QUADS)
            .build()).createRenderSetup());
    }

    private BlockPatternFill() {
    }

    /**
     * Submits a camera-relative box. Pattern indices follow the nine style 5 palette options;
     * colour and opacity are supplied by the feature.
     */
    public static void style5(MultiBufferSource buffers, PoseStack.Pose pose, int pattern, float speed, int color,
                              double minX, double minY, double minZ, double maxX, double maxY, double maxZ) {
        box(buffers.getBuffer(STYLE5), pose, pattern, speed, color, minX, minY, minZ, maxX, maxY, maxZ);
    }

    /** Submits an animated style 6 pattern on the visible faces of the selected block. */
    public static void style6(MultiBufferSource buffers, PoseStack.Pose pose, Style6Pattern pattern, float speed, int color,
                              net.minecraft.world.phys.AABB bounds) {
        box(buffers.getBuffer(STYLE6), pose, pattern.ordinal(), speed, color,
            bounds.minX, bounds.minY, bounds.minZ, bounds.maxX, bounds.maxY, bounds.maxZ);
    }

    private static void box(VertexConsumer vertices, PoseStack.Pose pose, int pattern, float speed, int color,
                            double minX, double minY, double minZ, double maxX, double maxY, double maxZ) {
        int phase = phaseStep(System.nanoTime() - START, speed);
        float x1 = (float) minX - SURFACE_OFFSET;
        float y1 = (float) minY - SURFACE_OFFSET;
        float z1 = (float) minZ - SURFACE_OFFSET;
        float x2 = (float) maxX + SURFACE_OFFSET;
        float y2 = (float) maxY + SURFACE_OFFSET;
        float z2 = (float) maxZ + SURFACE_OFFSET;
        quad(vertices, pose, pattern, phase, color, x1, y1, z1, x2, y1, z1, x2, y1, z2, x1, y1, z2);
        quad(vertices, pose, pattern, phase, color, x1, y2, z1, x1, y2, z2, x2, y2, z2, x2, y2, z1);
        quad(vertices, pose, pattern, phase, color, x2, y1, z1, x1, y1, z1, x1, y2, z1, x2, y2, z1);
        quad(vertices, pose, pattern, phase, color, x1, y1, z2, x2, y1, z2, x2, y2, z2, x1, y2, z2);
        quad(vertices, pose, pattern, phase, color, x1, y1, z1, x1, y1, z2, x1, y2, z2, x1, y2, z1);
        quad(vertices, pose, pattern, phase, color, x2, y1, z2, x2, y1, z1, x2, y2, z1, x2, y2, z2);
    }

    static int phaseStep(long elapsed, float speed) {
        double cycle = elapsed * (speed / CYCLE_NANOS);
        return (int) ((cycle - Math.floor(cycle)) * CYCLE_STEPS);
    }

    private static void quad(VertexConsumer vertices, PoseStack.Pose pose, int pattern, int phase, int color,
                             float ax, float ay, float az, float bx, float by, float bz,
                             float cx, float cy, float cz, float dx, float dy, float dz) {
        vertices.addVertex(pose, ax, ay, az).setColor(color).setUv(0, 1).setUv1(pattern, phase);
        vertices.addVertex(pose, bx, by, bz).setColor(color).setUv(1, 1).setUv1(pattern, phase);
        vertices.addVertex(pose, cx, cy, cz).setColor(color).setUv(1, 0).setUv1(pattern, phase);
        vertices.addVertex(pose, dx, dy, dz).setColor(color).setUv(0, 0).setUv1(pattern, phase);
    }
}
