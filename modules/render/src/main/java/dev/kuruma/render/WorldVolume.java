package dev.kuruma.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.client.WorldRender;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import org.joml.Quaternionf;
import org.joml.Vector3f;

/** Depth-tested outlines and translucent fills for placement previews. Render thread only. */
public final class WorldVolume {

    private static final int SEGMENTS = 64;
    private static final double[] SIN = new double[SEGMENTS];
    private static final double[] COS = new double[SEGMENTS];

    static {
        for (int index = 0; index < SEGMENTS; index++) {
            double angle = index * Math.TAU / SEGMENTS;
            SIN[index] = Math.sin(angle);
            COS[index] = Math.cos(angle);
        }
    }

    private final Vector3f direction = new Vector3f();
    private final Quaternionf rotation = new Quaternionf();

    /** A horizontal disc centred in world space. */
    public void disc(WorldRender.Context context, double x, double y, double z, double radius,
                     float width, int edge, int fill) {
        var eye = context.camera();
        x -= eye.x;
        y -= eye.y;
        z -= eye.z;
        var pose = context.pose().last();
        if (fill >>> 24 != 0) {
            var triangles = context.buffers().getBuffer(WorldPipelines.TRANSLUCENT_TRIANGLES);
            for (int index = 0; index < SEGMENTS; index++) {
                int next = (index + 1) % SEGMENTS;
                triangles.addVertex(pose, (float) x, (float) y, (float) z).setColor(fill);
                triangles.addVertex(pose, (float) (x + SIN[index] * radius), (float) y,
                    (float) (z - COS[index] * radius)).setColor(fill);
                triangles.addVertex(pose, (float) (x + SIN[next] * radius), (float) y,
                    (float) (z - COS[next] * radius)).setColor(fill);
            }
            context.flush(WorldPipelines.TRANSLUCENT_TRIANGLES);
        }
        var lines = context.buffers().getBuffer(RenderTypes.linesTranslucent());
        for (int index = 0; index < SEGMENTS; index++) {
            int next = (index + 1) % SEGMENTS;
            line(lines, pose, x + SIN[index] * radius, y, z - COS[index] * radius,
                x + SIN[next] * radius, y, z - COS[next] * radius, width, edge);
        }
    }

    /**
     * A flat horizontal band between two radii, centred in world space: a ribbon whose width is in blocks
     * (a line's width is in pixels). Depth tested, both sides, no depth writes.
     */
    public void band(WorldRender.Context context, double x, double y, double z, double inner, double outer, int color) {
        if (color >>> 24 == 0) {
            return;
        }
        var eye = context.camera();
        bandTriangles(context.buffers().getBuffer(WorldPipelines.TRANSLUCENT_TRIANGLES), context.pose().last(),
            (float) (x - eye.x), (float) (y - eye.y), (float) (z - eye.z), inner, outer, color);
        context.flush(WorldPipelines.TRANSLUCENT_TRIANGLES);
    }

    /** The band's triangles, two to each of the segments, around a centre that is already relative to the camera. */
    static void bandTriangles(VertexConsumer triangles, PoseStack.Pose pose, float centreX, float centreY, float centreZ,
                              double inner, double outer, int color) {
        for (int index = 0; index < SEGMENTS; index++) {
            int next = (index + 1) % SEGMENTS;
            float innerFromX = centreX + (float) (SIN[index] * inner);
            float innerFromZ = centreZ - (float) (COS[index] * inner);
            float outerFromX = centreX + (float) (SIN[index] * outer);
            float outerFromZ = centreZ - (float) (COS[index] * outer);
            float innerToX = centreX + (float) (SIN[next] * inner);
            float innerToZ = centreZ - (float) (COS[next] * inner);
            float outerToX = centreX + (float) (SIN[next] * outer);
            float outerToZ = centreZ - (float) (COS[next] * outer);
            triangles.addVertex(pose, outerFromX, centreY, outerFromZ).setColor(color);
            triangles.addVertex(pose, innerFromX, centreY, innerFromZ).setColor(color);
            triangles.addVertex(pose, outerToX, centreY, outerToZ).setColor(color);
            triangles.addVertex(pose, outerToX, centreY, outerToZ).setColor(color);
            triangles.addVertex(pose, innerFromX, centreY, innerFromZ).setColor(color);
            triangles.addVertex(pose, innerToX, centreY, innerToZ).setColor(color);
        }
    }

    /** A shaded box centred in world space with optional local yaw and pitch in degrees. */
    public void box(WorldRender.Context context, double x, double y, double z, float yaw, float pitch,
                    double halfWidth, double halfHeight, double halfDepth, float width, int edge, int fill) {
        var eye = context.camera();
        var stack = context.pose();
        stack.pushPose();
        stack.translate(x - eye.x, y - eye.y, z - eye.z);
        stack.mulPose(rotation.rotationY((float) Math.toRadians(yaw)).rotateX((float) Math.toRadians(pitch)));
        var pose = stack.last();
        if (fill >>> 24 != 0) {
            var quads = context.buffers().getBuffer(WorldPipelines.TRANSLUCENT_QUADS);
            WorldBoxOutline.fillBox(quads, pose, fill, -halfWidth, -halfHeight, -halfDepth, halfWidth, halfHeight, halfDepth);
            context.flush(WorldPipelines.TRANSLUCENT_QUADS);
        }
        var lines = context.buffers().getBuffer(RenderTypes.linesTranslucent());
        for (int index = 0; index < 8; index++) {
            double a = (index & 1) == 0 ? -halfWidth : halfWidth;
            double b = (index & 2) == 0 ? -halfHeight : halfHeight;
            double c = (index & 4) == 0 ? -halfDepth : halfDepth;
            if ((index & 1) == 0) {
                line(lines, pose, a, b, c, halfWidth, b, c, width, edge);
            }
            if ((index & 2) == 0) {
                line(lines, pose, a, b, c, a, halfHeight, c, width, edge);
            }
            if ((index & 4) == 0) {
                line(lines, pose, a, b, c, a, b, halfDepth, width, edge);
            }
        }
        stack.popPose();
    }

    private void line(VertexConsumer lines, PoseStack.Pose pose, double x, double y, double z, double toX, double toY,
                      double toZ, float width, int color) {
        direction.set((float) (toX - x), (float) (toY - y), (float) (toZ - z)).normalize();
        lines.addVertex(pose, (float) x, (float) y, (float) z).setColor(color).setNormal(pose, direction).setLineWidth(width);
        lines.addVertex(pose, (float) toX, (float) toY, (float) toZ).setColor(color).setNormal(pose, direction).setLineWidth(width);
    }
}
