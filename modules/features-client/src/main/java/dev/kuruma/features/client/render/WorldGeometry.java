package dev.kuruma.features.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.kuruma.render.PaletteColor;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.world.phys.AABB;

/**
 * Shared camera-relative world geometry for the Soup-style box features.
 *
 * <p>Fill uses the vanilla {@code debug_quads} render type with Soup's {@code 0.1} alpha and
 * outline uses {@code lines} with a {@code 2.0} line width. Callers accumulate all geometry for a
 * frame and invoke {@link #flush(MultiBufferSource)} once at the end.</p>
 */
public final class WorldGeometry {
    /** Soup {@code drawBox} fill alpha. */
    public static final float FILL_ALPHA = 0.1f;
    /** Soup {@code drawBox} line width. */
    public static final float LINE_WIDTH = 2.0f;
    /** Soup {@code drawBox} box expansion. */
    public static final double INFLATE = 0.001;

    private static volatile boolean rawPoseEnabled = true;

    private WorldGeometry() {
    }

    /**
     * Enables or disables the identity-pose raw vertex fast paths.
     *
     * <p>This is a development switch for A/B visual and frame-time checks; production code always
     * leaves it enabled.</p>
     *
     * @param enabled {@code true} to use raw paths when the pose is identity
     */
    public static void setRawPoseEnabled(boolean enabled) {
        rawPoseEnabled = enabled;
    }

    /**
     * Returns whether the identity-pose raw vertex fast paths are enabled.
     *
     * @return {@code true} when raw paths are enabled
     */
    public static boolean isRawPoseEnabled() {
        return rawPoseEnabled;
    }

    /**
     * Emits a filled and/or outlined box.
     *
     * @param pose      camera-relative pose stack
     * @param fill      fill buffer, or {@code null} when only the outline is needed
     * @param outline   outline buffer, or {@code null} when only the fill is needed
     * @param box       box in block/world coordinates
     * @param x         x offset applied to every vertex (normally {@code -camera.x})
     * @param y         y offset applied to every vertex (normally {@code -camera.y})
     * @param z         z offset applied to every vertex (normally {@code -camera.z})
     * @param color     ARGB color
     * @param drawFill  whether to emit the six fill faces
     * @param drawOutline whether to emit the twelve outline edges
     */
    public static void drawBox(
        PoseStack pose,
        VertexConsumer fill,
        VertexConsumer outline,
        AABB box,
        double x,
        double y,
        double z,
        int color,
        boolean drawFill,
        boolean drawOutline
    ) {
        if (isIdentity(pose.last())) {
            drawBoxRaw(
                fill,
                outline,
                box,
                x,
                y,
                z,
                color,
                drawFill,
                drawOutline
            );
            return;
        }
        double x1 = x + box.minX - INFLATE;
        double y1 = y + box.minY - INFLATE;
        double z1 = z + box.minZ - INFLATE;
        double x2 = x + box.maxX + INFLATE;
        double y2 = y + box.maxY + INFLATE;
        double z2 = z + box.maxZ + INFLATE;
        if (drawFill && fill != null) {
            int fillColor = multiplyAlpha(color, FILL_ALPHA);
            quad(pose, fill, fillColor, x1, y1, z1, x2, y1, z1, x2, y1, z2, x1, y1, z2);
            quad(pose, fill, fillColor, x1, y1, z1, x1, y2, z1, x2, y2, z1, x2, y1, z1);
            quad(pose, fill, fillColor, x2, y1, z1, x2, y2, z1, x2, y2, z2, x2, y1, z2);
            quad(pose, fill, fillColor, x1, y1, z2, x2, y1, z2, x2, y2, z2, x1, y2, z2);
            quad(pose, fill, fillColor, x1, y1, z1, x1, y1, z2, x1, y2, z2, x1, y2, z1);
            quad(pose, fill, fillColor, x1, y2, z1, x1, y2, z2, x2, y2, z2, x2, y2, z1);
        }
        if (drawOutline && outline != null) {
            drawLine(pose, outline, x1, y1, z1, x2, y1, z1, color, LINE_WIDTH);
            drawLine(pose, outline, x2, y1, z1, x2, y1, z2, color, LINE_WIDTH);
            drawLine(pose, outline, x2, y1, z2, x1, y1, z2, color, LINE_WIDTH);
            drawLine(pose, outline, x1, y1, z2, x1, y1, z1, color, LINE_WIDTH);
            drawLine(pose, outline, x1, y1, z2, x1, y2, z2, color, LINE_WIDTH);
            drawLine(pose, outline, x1, y1, z1, x1, y2, z1, color, LINE_WIDTH);
            drawLine(pose, outline, x2, y1, z2, x2, y2, z2, color, LINE_WIDTH);
            drawLine(pose, outline, x2, y1, z1, x2, y2, z1, color, LINE_WIDTH);
            drawLine(pose, outline, x1, y2, z1, x2, y2, z1, color, LINE_WIDTH);
            drawLine(pose, outline, x2, y2, z1, x2, y2, z2, color, LINE_WIDTH);
            drawLine(pose, outline, x2, y2, z2, x1, y2, z2, color, LINE_WIDTH);
            drawLine(pose, outline, x1, y2, z2, x1, y2, z1, color, LINE_WIDTH);
        }
    }

    /**
     * Emits a filled and/or outlined box with raw camera-relative positions.
     *
     * <p>Only used when the base pose is identity; the geometry, inflation, color and line width
     * match {@link #drawBox}.</p>
     */
    private static void drawBoxRaw(
        VertexConsumer fill,
        VertexConsumer outline,
        AABB box,
        double x,
        double y,
        double z,
        int color,
        boolean drawFill,
        boolean drawOutline
    ) {
        double x1 = x + box.minX - INFLATE;
        double y1 = y + box.minY - INFLATE;
        double z1 = z + box.minZ - INFLATE;
        double x2 = x + box.maxX + INFLATE;
        double y2 = y + box.maxY + INFLATE;
        double z2 = z + box.maxZ + INFLATE;
        if (drawFill && fill != null) {
            int fillColor = multiplyAlpha(color, FILL_ALPHA);
            quadRaw(fill, fillColor, x1, y1, z1, x2, y1, z1, x2, y1, z2, x1, y1, z2);
            quadRaw(fill, fillColor, x1, y1, z1, x1, y2, z1, x2, y2, z1, x2, y1, z1);
            quadRaw(fill, fillColor, x2, y1, z1, x2, y2, z1, x2, y2, z2, x2, y1, z2);
            quadRaw(fill, fillColor, x1, y1, z2, x2, y1, z2, x2, y2, z2, x1, y2, z2);
            quadRaw(fill, fillColor, x1, y1, z1, x1, y1, z2, x1, y2, z2, x1, y2, z1);
            quadRaw(fill, fillColor, x1, y2, z1, x1, y2, z2, x2, y2, z2, x2, y2, z1);
        }
        if (drawOutline && outline != null) {
            drawLineRaw(outline, x1, y1, z1, x2, y1, z1, color, LINE_WIDTH);
            drawLineRaw(outline, x2, y1, z1, x2, y1, z2, color, LINE_WIDTH);
            drawLineRaw(outline, x2, y1, z2, x1, y1, z2, color, LINE_WIDTH);
            drawLineRaw(outline, x1, y1, z2, x1, y1, z1, color, LINE_WIDTH);
            drawLineRaw(outline, x1, y1, z2, x1, y2, z2, color, LINE_WIDTH);
            drawLineRaw(outline, x1, y1, z1, x1, y2, z1, color, LINE_WIDTH);
            drawLineRaw(outline, x2, y1, z2, x2, y2, z2, color, LINE_WIDTH);
            drawLineRaw(outline, x2, y1, z1, x2, y2, z1, color, LINE_WIDTH);
            drawLineRaw(outline, x1, y2, z1, x2, y2, z1, color, LINE_WIDTH);
            drawLineRaw(outline, x2, y2, z1, x2, y2, z2, color, LINE_WIDTH);
            drawLineRaw(outline, x2, y2, z2, x1, y2, z2, color, LINE_WIDTH);
            drawLineRaw(outline, x1, y2, z2, x1, y2, z1, color, LINE_WIDTH);
        }
    }

    /**
     * Emits one line with a normalized direction normal and a fixed line width.
     *
     * @param pose    camera-relative pose stack
     * @param outline line buffer
     * @param x1      start x
     * @param y1      start y
     * @param z1      start z
     * @param x2      end x
     * @param y2      end y
     * @param z2      end z
     * @param color   ARGB color
     * @param width   line width
     */
    public static void drawLine(
        PoseStack pose,
        VertexConsumer outline,
        double x1,
        double y1,
        double z1,
        double x2,
        double y2,
        double z2,
        int color,
        float width
    ) {
        drawLine(pose, outline, x1, y1, z1, x2, y2, z2, color, color, width);
    }

    /**
     * Emits one line with per-endpoint colors, a normalized direction normal and a fixed line width.
     *
     * @param pose    camera-relative pose stack
     * @param outline line buffer
     * @param x1      start x
     * @param y1      start y
     * @param z1      start z
     * @param x2      end x
     * @param y2      end y
     * @param z2      end z
     * @param color1  start ARGB color
     * @param color2  end ARGB color
     * @param width   line width
     */
    public static void drawLine(
        PoseStack pose,
        VertexConsumer outline,
        double x1,
        double y1,
        double z1,
        double x2,
        double y2,
        double z2,
        int color1,
        int color2,
        float width
    ) {
        double dx = x2 - x1;
        double dy = y2 - y1;
        double dz = z2 - z1;
        double length = Math.sqrt(dx * dx + dy * dy + dz * dz);
        if (length < 1.0e-6) {
            return;
        }
        float nx = (float) (dx / length);
        float ny = (float) (dy / length);
        float nz = (float) (dz / length);
        PoseStack.Pose entry = pose.last();
        outline.addVertex(entry, (float) x1, (float) y1, (float) z1)
            .setColor(color1)
            .setNormal(entry, nx, ny, nz)
            .setLineWidth(width);
        outline.addVertex(entry, (float) x2, (float) y2, (float) z2)
            .setColor(color2)
            .setNormal(entry, nx, ny, nz)
            .setLineWidth(width);
    }

    /**
     * Emits one line with raw camera-relative positions.
     *
     * <p>Use this only when the base pose is identity; it skips the per-vertex matrix transform
     * while producing the same vertices as {@link #drawLine(PoseStack, VertexConsumer, double,
     * double, double, double, double, double, int, int, float)}.</p>
     *
     * @param outline line buffer
     * @param x1      start x
     * @param y1      start y
     * @param z1      start z
     * @param x2      end x
     * @param y2      end y
     * @param z2      end z
     * @param color1  start ARGB color
     * @param color2  end ARGB color
     * @param width   line width
     */
    public static void drawLineRaw(
        VertexConsumer outline,
        double x1,
        double y1,
        double z1,
        double x2,
        double y2,
        double z2,
        int color1,
        int color2,
        float width
    ) {
        double dx = x2 - x1;
        double dy = y2 - y1;
        double dz = z2 - z1;
        double length = Math.sqrt(dx * dx + dy * dy + dz * dz);
        if (length < 1.0e-6) {
            return;
        }
        float nx = (float) (dx / length);
        float ny = (float) (dy / length);
        float nz = (float) (dz / length);
        outline.addVertex((float) x1, (float) y1, (float) z1)
            .setColor(color1)
            .setNormal(nx, ny, nz)
            .setLineWidth(width);
        outline.addVertex((float) x2, (float) y2, (float) z2)
            .setColor(color2)
            .setNormal(nx, ny, nz)
            .setLineWidth(width);
    }

    /**
     * Emits one raw line with a single color.
     *
     * @param outline line buffer
     * @param x1      start x
     * @param y1      start y
     * @param z1      start z
     * @param x2      end x
     * @param y2      end y
     * @param z2      end z
     * @param color   ARGB color
     * @param width   line width
     */
    public static void drawLineRaw(
        VertexConsumer outline,
        double x1,
        double y1,
        double z1,
        double x2,
        double y2,
        double z2,
        int color,
        float width
    ) {
        drawLineRaw(outline, x1, y1, z1, x2, y2, z2, color, color, width);
    }

    /**
     * Flushes the shared world batches.
     *
     * @param consumers world buffer source
     */
    public static void flush(MultiBufferSource consumers) {
        if (consumers instanceof MultiBufferSource.BufferSource bufferSource) {
            bufferSource.endBatch(RenderTypes.debugQuads());
            bufferSource.endBatch(RenderTypes.lines());
        }
    }

    /**
     * Returns whether a pose entry is the identity transform.
     *
     * <p>World render events usually provide an identity base pose; callers can then emit raw
     * vertex positions and skip the per-vertex matrix multiply.</p>
     *
     * @param pose pose entry
     * @return {@code true} when the position matrix is exactly identity
     */
    public static boolean isIdentity(PoseStack.Pose pose) {
        if (!rawPoseEnabled) {
            return false;
        }
        org.joml.Matrix4f matrix = pose.pose();
        return matrix.m00() == 1.0f && matrix.m01() == 0.0f && matrix.m02() == 0.0f && matrix.m03() == 0.0f
            && matrix.m10() == 0.0f && matrix.m11() == 1.0f && matrix.m12() == 0.0f && matrix.m13() == 0.0f
            && matrix.m20() == 0.0f && matrix.m21() == 0.0f && matrix.m22() == 1.0f && matrix.m23() == 0.0f
            && matrix.m30() == 0.0f && matrix.m31() == 0.0f && matrix.m32() == 0.0f && matrix.m33() == 1.0f;
    }

    /**
     * Multiplies the existing alpha channel by a factor.
     *
     * @param color  ARGB color
     * @param factor alpha factor
     * @return color with the scaled alpha
     */
    public static int multiplyAlpha(int color, float factor) {
        return PaletteColor.multiplyAlpha(color, factor);
    }

    /**
     * Lerps RGB channels toward red while keeping alpha, matching Soup's damage tint.
     *
     * @param color    ARGB color
     * @param progress tint progress in {@code [0, 1]}
     * @return tinted color
     */
    public static int lerpToRed(int color, float progress) {
        if (progress <= 0.0f) {
            return color;
        }
        int alpha = (color >>> 24) & 0xFF;
        if (progress >= 1.0f) {
            return (alpha << 24) | 0x00FF0000;
        }
        int red = (color >>> 16) & 0xFF;
        int green = (color >>> 8) & 0xFF;
        int blue = color & 0xFF;
        int newRed = Math.round(red + (255 - red) * progress);
        int newGreen = Math.round(green + (0 - green) * progress);
        int newBlue = Math.round(blue + (0 - blue) * progress);
        return (alpha << 24) | (newRed << 16) | (newGreen << 8) | newBlue;
    }

    private static void quad(
        PoseStack pose,
        VertexConsumer consumer,
        int color,
        double x1,
        double y1,
        double z1,
        double x2,
        double y2,
        double z2,
        double x3,
        double y3,
        double z3,
        double x4,
        double y4,
        double z4
    ) {
        PoseStack.Pose entry = pose.last();
        consumer.addVertex(entry, (float) x1, (float) y1, (float) z1).setColor(color);
        consumer.addVertex(entry, (float) x2, (float) y2, (float) z2).setColor(color);
        consumer.addVertex(entry, (float) x3, (float) y3, (float) z3).setColor(color);
        consumer.addVertex(entry, (float) x4, (float) y4, (float) z4).setColor(color);
    }

    private static void quadRaw(
        VertexConsumer consumer,
        int color,
        double x1,
        double y1,
        double z1,
        double x2,
        double y2,
        double z2,
        double x3,
        double y3,
        double z3,
        double x4,
        double y4,
        double z4
    ) {
        consumer.addVertex((float) x1, (float) y1, (float) z1).setColor(color);
        consumer.addVertex((float) x2, (float) y2, (float) z2).setColor(color);
        consumer.addVertex((float) x3, (float) y3, (float) z3).setColor(color);
        consumer.addVertex((float) x4, (float) y4, (float) z4).setColor(color);
    }
}
