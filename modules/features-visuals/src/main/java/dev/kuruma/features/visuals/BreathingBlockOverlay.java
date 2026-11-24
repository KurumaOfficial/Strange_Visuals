package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.render.WorldPipelines;
import net.minecraft.world.phys.AABB;

/**
 * The sixth style's block overlay (ADR-0100): the looked-at block's outline box, its twelve edges
 * and a fill grown by 0.002, both drawn over everything, both windings of every face. It can
 * breathe (a one-second sine grows the box by up to a tenth and dims the fill to half) or send a
 * wave (every second an outline grows by up to 0.15 of the box while fading out). The fill can be
 * one of four animated shader patterns instead (ADR-0121).
 */
final class BreathingBlockOverlay {

    /** How far the fill stands out of the box. */
    static final double FILL_GROW = 0.002;

    /** The animation over the box. */
    enum Animation { NONE, BREATH, WAVE }

    /**
     * What to draw, resolved from the settings. With a {@code shader} the fill is that animated
     * pattern ({@link dev.kuruma.render.ShaderFill}) at {@code shaderSpeed} and {@code shaderAlpha}
     * instead of the plain fill (ADR-0121).
     */
    record Look(Animation animation, boolean outline, float lineWidth, boolean fill, float fillAlpha, int rgb,
                dev.kuruma.render.ShaderFill.Pattern shader, float shaderSpeed, float shaderAlpha) {
    }

    /** The pattern's clock: seconds within a 100-second loop, times the speed. */
    static float shaderTime(long millis, float speed) {
        return (float) (millis % 100000L) / 1000.0F * speed;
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
    void render(dev.kuruma.api.client.WorldRender.Context context, AABB box, Look look, long millis) {
        net.minecraft.client.renderer.MultiBufferSource buffers = context.buffers();
        PoseStack.Pose pose = context.pose().last();
        AABB body = box;
        float fillAlpha = look.fillAlpha();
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
                outline(buffers, pose, wave, look.rgb(), waveAlpha, look.lineWidth());
            }
            outline(buffers, pose, body, look.rgb(), 1.0f, look.lineWidth());
        }
        context.flush(WorldPipelines.TRANSLUCENT_LINES_THROUGH);
        if (look.fill()) {
            if (look.shader() != null) {
                shaderFill(context, pose, body, look, millis);
            } else {
                fill(buffers, pose, body, look.rgb(), fillAlpha);
            }
        }
    }

    /**
     * The pattern on the three faces turned toward the camera (a face is chosen by which side of
     * the box's centre the camera is), each one winding, over everything; the vertices carry the
     * time, the colour and the opacity.
     */
    private static void shaderFill(dev.kuruma.api.client.WorldRender.Context context, PoseStack.Pose pose, AABB box,
                                   Look look, long millis) {
        var type = dev.kuruma.render.ShaderFill.triangles(look.shader(), false);
        VertexConsumer out = context.buffers().getBuffer(type);
        float x1 = (float) (box.minX - FILL_GROW);
        float y1 = (float) (box.minY - FILL_GROW);
        float z1 = (float) (box.minZ - FILL_GROW);
        float x2 = (float) (box.maxX + FILL_GROW);
        float y2 = (float) (box.maxY + FILL_GROW);
        float z2 = (float) (box.maxZ + FILL_GROW);
        float time = shaderTime(millis, look.shaderSpeed());
        float r = (look.rgb() >> 16 & 255) / 255.0f;
        float g = (look.rgb() >> 8 & 255) / 255.0f;
        float b = (look.rgb() & 255) / 255.0f;
        float a = look.shaderAlpha();
        double cx = (box.minX - FILL_GROW + box.maxX + FILL_GROW) * 0.5;
        double cy = (box.minY - FILL_GROW + box.maxY + FILL_GROW) * 0.5;
        double cz = (box.minZ - FILL_GROW + box.maxZ + FILL_GROW) * 0.5;
        if (cy > 0.0) {
            shaderFace(out, pose, x1, y1, z1, x2, y1, z1, x2, y1, z2, x1, y1, z2, time, r, g, b, a);
        } else {
            shaderFace(out, pose, x1, y2, z1, x1, y2, z2, x2, y2, z2, x2, y2, z1, time, r, g, b, a);
        }
        if (cz > 0.0) {
            shaderFace(out, pose, x1, y1, z1, x1, y2, z1, x2, y2, z1, x2, y1, z1, time, r, g, b, a);
        } else {
            shaderFace(out, pose, x1, y1, z2, x2, y1, z2, x2, y2, z2, x1, y2, z2, time, r, g, b, a);
        }
        if (cx > 0.0) {
            shaderFace(out, pose, x1, y1, z1, x1, y1, z2, x1, y2, z2, x1, y2, z1, time, r, g, b, a);
        } else {
            shaderFace(out, pose, x2, y1, z1, x2, y2, z1, x2, y2, z2, x2, y1, z2, time, r, g, b, a);
        }
        context.flush(type);
    }

    /** A face as two triangles, a, c, b and a, d, c. */
    private static void shaderFace(VertexConsumer out, PoseStack.Pose pose, float ax, float ay, float az, float bx, float by,
                                   float bz, float cx, float cy, float cz, float dx, float dy, float dz, float time,
                                   float r, float g, float b, float a) {
        out.addVertex(pose, ax, ay, az).setUv(time, 0.0f).setColor(r, g, b, a);
        out.addVertex(pose, cx, cy, cz).setUv(time, 0.0f).setColor(r, g, b, a);
        out.addVertex(pose, bx, by, bz).setUv(time, 0.0f).setColor(r, g, b, a);
        out.addVertex(pose, ax, ay, az).setUv(time, 0.0f).setColor(r, g, b, a);
        out.addVertex(pose, dx, dy, dz).setUv(time, 0.0f).setColor(r, g, b, a);
        out.addVertex(pose, cx, cy, cz).setUv(time, 0.0f).setColor(r, g, b, a);
    }

    private static void outline(net.minecraft.client.renderer.MultiBufferSource buffers, PoseStack.Pose pose, AABB box,
                                int rgb, float alpha, float width) {
        VertexConsumer lines = buffers.getBuffer(WorldPipelines.TRANSLUCENT_LINES_THROUGH);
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
