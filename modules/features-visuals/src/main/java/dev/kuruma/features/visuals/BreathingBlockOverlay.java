package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.render.BlockPatternFill;
import dev.kuruma.render.BlockPatternFill.Style6Pattern;
import dev.kuruma.render.WorldPipelines;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.world.phys.AABB;

/**
 * The sixth style's block overlay (ADR-0100): the looked-at block's outline box, its twelve edges
 * and a fill grown by 0.002, both drawn over everything, both windings of every face. It can
 * breathe (a one-second sine grows the box by up to a tenth and dims the fill to half) or send a
 * wave (every second an outline grows by up to 0.15 of the box while fading out).
 */
final class BreathingBlockOverlay {

    /** How far the fill stands out of the box. */
    static final double FILL_GROW = 0.002;

    /** The animation over the box. */
    enum Animation { NONE, BREATH, WAVE }

    /** What to draw, resolved from the settings. */
    record Look(Animation animation, boolean outline, float lineWidth, boolean fill, float fillAlpha, int rgb,
                Style6Pattern pattern, float shaderSpeed, float shaderAlpha) {
    }

    /** The breath's phase at {@code millis}: a sine of one cycle a second, from 0 to 1. */
    static float breath(long millis) {
        return (float) (Math.sin(millis / 1000.0 * Math.PI * 2.0) * 0.5 + 0.5);
    }

    /** The wave's phase at {@code millis}: rising from 0 to 2 every second; a wave shows below 1. */
    static float wave(long millis) {
        return (float) (millis / 500.0 % 2.0);
    }

    /** {@code box} scaled about its centre by {@code factor}. */
    static AABB scaled(AABB box, double factor) {
        double cx = (box.minX + box.maxX) / 2.0;
        double cy = (box.minY + box.maxY) / 2.0;
        double cz = (box.minZ + box.maxZ) / 2.0;
        double hx = (box.maxX - box.minX) / 2.0 * factor;
        double hy = (box.maxY - box.minY) / 2.0 * factor;
        double hz = (box.maxZ - box.minZ) / 2.0 * factor;
        return new AABB(cx - hx, cy - hy, cz - hz, cx + hx, cy + hy, cz + hz);
    }

    /**
     * Draws the overlay round {@code box}, which is already relative to the camera. As in the
     * reference, every line is drawn before every fill, so the fill lies over the lines.
     */
    void render(WorldRender.Context context, AABB box, Look look, long millis) {
        var buffers = context.buffers();
        PoseStack.Pose pose = context.pose().last();
        boolean shaded = look.pattern() != null;
        RenderType lines = shaded ? WorldPipelines.TRANSLUCENT_WIDE_LINES : WorldPipelines.TRANSLUCENT_LINES_THROUGH;
        AABB body = box;
        float fillAlpha = shaded ? look.shaderAlpha() : look.fillAlpha();
        AABB wave = null;
        float waveAlpha = 0;
        if (look.animation() == Animation.BREATH) {
            float phase = breath(millis);
            body = scaled(box, 1.0f + phase * 0.1f);
            fillAlpha *= 0.5f + phase * 0.5f;
        } else if (look.animation() == Animation.WAVE) {
            float phase = wave(millis);
            if (phase < 1.0f) {
                wave = scaled(box, 1.0f + phase * 0.15f);
                waveAlpha = 1.0f - phase;
            }
        }
        if (look.outline()) {
            if (wave != null) {
                outline(buffers.getBuffer(lines), pose, wave, look.rgb(), waveAlpha, look.lineWidth());
            }
            outline(buffers.getBuffer(lines), pose, body, look.rgb(), 1.0f, look.lineWidth());
        }
        if (shaded) {
            if (look.outline()) {
                context.flush(lines);
            }
            int color = GradientConeHat.alphaByte(fillAlpha) << 24 | look.rgb();
            BlockPatternFill.style6(buffers, pose, look.pattern(), look.shaderSpeed(), color, body);
        } else if (look.fill()) {
            fill(buffers, pose, body, look.rgb(), fillAlpha);
        }
    }

    private static void outline(VertexConsumer lines, PoseStack.Pose pose, AABB box,
                                int rgb, float alpha, float width) {
        WorldDraw.boxLines(lines, pose, box, GradientConeHat.alphaByte(alpha) << 24 | rgb, width);
    }

    private static void fill(net.minecraft.client.renderer.MultiBufferSource buffers, PoseStack.Pose pose, AABB box,
                             int rgb, float alpha) {
        VertexConsumer triangles = buffers.getBuffer(WorldPipelines.TRANSLUCENT_TRIANGLES_THROUGH);
        int color = GradientConeHat.alphaByte(alpha) << 24 | rgb;
        float x1 = (float) (box.minX - FILL_GROW);
        float y1 = (float) (box.minY - FILL_GROW);
        float z1 = (float) (box.minZ - FILL_GROW);
        float x2 = (float) (box.maxX + FILL_GROW);
        float y2 = (float) (box.maxY + FILL_GROW);
        float z2 = (float) (box.maxZ + FILL_GROW);
        face(triangles, pose, color, x1, y1, z1, x2, y1, z1, x2, y1, z2, x1, y1, z2);
        face(triangles, pose, color, x1, y2, z1, x1, y2, z2, x2, y2, z2, x2, y2, z1);
        face(triangles, pose, color, x1, y1, z1, x1, y2, z1, x2, y2, z1, x2, y1, z1);
        face(triangles, pose, color, x1, y1, z2, x2, y1, z2, x2, y2, z2, x1, y2, z2);
        face(triangles, pose, color, x1, y1, z1, x1, y1, z2, x1, y2, z2, x1, y2, z1);
        face(triangles, pose, color, x2, y1, z1, x2, y2, z1, x2, y2, z2, x2, y1, z2);
    }

    /** A face as two triangles, then the same two wound the other way. */
    private static void face(VertexConsumer triangles, PoseStack.Pose pose, int color,
                             float ax, float ay, float az, float bx, float by, float bz,
                             float cx, float cy, float cz, float dx, float dy, float dz) {
        triangles.addVertex(pose, ax, ay, az).setColor(color);
        triangles.addVertex(pose, bx, by, bz).setColor(color);
        triangles.addVertex(pose, cx, cy, cz).setColor(color);
        triangles.addVertex(pose, ax, ay, az).setColor(color);
        triangles.addVertex(pose, cx, cy, cz).setColor(color);
        triangles.addVertex(pose, dx, dy, dz).setColor(color);
        triangles.addVertex(pose, ax, ay, az).setColor(color);
        triangles.addVertex(pose, cx, cy, cz).setColor(color);
        triangles.addVertex(pose, bx, by, bz).setColor(color);
        triangles.addVertex(pose, ax, ay, az).setColor(color);
        triangles.addVertex(pose, dx, dy, dz).setColor(color);
        triangles.addVertex(pose, cx, cy, cz).setColor(color);
    }
}
