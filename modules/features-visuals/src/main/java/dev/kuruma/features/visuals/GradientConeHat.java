package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.render.WorldPipelines;
import java.awt.Color;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.tags.ItemTags;

/**
 * The sixth style's China hat (ADR-0100): a cone on the head, its brim as wide as the player's box,
 * its tip {@code height} above the brim. The brim is laid out as 181 points four degrees apart, so
 * the cone goes round twice; along those points the hue swings by up to 0.08 and back, the brim at
 * half the opacity of the tip. Both windings of every face are drawn, without depth writes. An
 * optional outline follows the brim at full opacity, two units wide.
 */
final class GradientConeHat {

    /** Points along the brim, including both ends. */
    static final int POINTS = 181;
    /** Angle between two brim points: four degrees. */
    static final float STEP_RADIANS = (float) Math.toRadians(4.0);
    /** Largest hue swing along the brim. */
    static final float HUE_SWING = 0.08f;
    private static final float BRIM_DROP = 0.38f;
    private static final float HELMET_DROP = 0.11f;
    private static final float OUTLINE_WIDTH = 2.0f;

    private final int[] rgb = new int[POINTS];
    private final float[] hsb = new float[3];
    private int cachedColor;
    private boolean cached;

    /** The brim colours for {@code color}, cached until it changes. */
    int[] colors(int color) {
        int opaque = color | 0xFF000000;
        if (cached && cachedColor == opaque) {
            return rgb;
        }
        Color.RGBtoHSB(opaque >> 16 & 0xFF, opaque >> 8 & 0xFF, opaque & 0xFF, hsb);
        for (int i = 0; i < POINTS; i++) {
            rgb[i] = Color.HSBtoRGB(hue(hsb[0], i), hsb[1], hsb[2]) & 0xFFFFFF;
        }
        cachedColor = opaque;
        cached = true;
        return rgb;
    }

    /** The hue at brim point {@code index}: the colour's own hue swung by a half sine, wrapped into [0, 1). */
    static float hue(float base, int index) {
        float swing = (float) Math.sin(index / 180.0f * (float) Math.PI) * HUE_SWING;
        float hue = (base + swing) % 1.0f;
        return hue < 0 ? hue + 1 : hue;
    }

    /** Height of the brim above the head's pivot: lower with a helmet on. */
    static float brimDrop(boolean helmet) {
        return helmet ? BRIM_DROP + HELMET_DROP : BRIM_DROP;
    }

    /**
     * Submits the hat with {@code pose} already in the head's space.
     *
     * @param alpha opacity of the tip; the brim has half of it
     */
    void submit(PoseStack pose, SubmitNodeCollector collector, AvatarRenderState state, int color, float height,
                float alpha, boolean outline) {
        int[] colors = colors(color);
        int tip = color & 0xFFFFFF;
        float radius = state.boundingBoxWidth;
        pose.pushPose();
        pose.translate(0.0f, -brimDrop(state.headEquipment.is(ItemTags.HEAD_ARMOR)), 0.0f);
        // Head space points down; turned half round the z axis the tip points up again.
        pose.mulPose(com.mojang.math.Axis.ZP.rotationDegrees(180.0f));
        pose.mulPose(com.mojang.math.Axis.YP.rotationDegrees(90.0f));
        int brimAlpha = alphaByte(alpha * 0.5f);
        int tipAlpha = alphaByte(alpha);
        collector.submitCustomGeometry(pose, WorldPipelines.TRANSLUCENT_TRIANGLES, (at, consumer) -> {
            float lastX = 0;
            float lastZ = 0;
            int last = tip;
            for (int i = 0; i < POINTS; i++) {
                float angle = i * STEP_RADIANS;
                float x = (float) (Math.sin(angle) * radius);
                float z = (float) (Math.cos(angle) * radius);
                if (i > 0) {
                    vertex(consumer, at, lastX, 0, lastZ, last, brimAlpha);
                    vertex(consumer, at, x, 0, z, colors[i], brimAlpha);
                    vertex(consumer, at, 0, height, 0, tip, tipAlpha);
                    vertex(consumer, at, lastX, 0, lastZ, last, brimAlpha);
                    vertex(consumer, at, 0, height, 0, tip, tipAlpha);
                    vertex(consumer, at, x, 0, z, colors[i], brimAlpha);
                }
                lastX = x;
                lastZ = z;
                last = colors[i];
            }
        });
        if (outline) {
            collector.submitCustomGeometry(pose, RenderTypes.lines(), (at, consumer) -> {
                float lastX = 0;
                float lastZ = 0;
                int last = 0;
                for (int i = 0; i < POINTS; i++) {
                    float angle = i * STEP_RADIANS;
                    float x = (float) (Math.sin(angle) * radius);
                    float z = (float) (Math.cos(angle) * radius);
                    if (i > 0) {
                        float dx = x - lastX;
                        float dz = z - lastZ;
                        float length = (float) Math.sqrt(dx * dx + dz * dz);
                        if (length < 1.0e-6f) {
                            length = 1.0f;
                        }
                        consumer.addVertex(at, lastX, 0, lastZ).setColor(tipAlpha << 24 | last)
                            .setNormal(at, dx / length, 0, dz / length).setLineWidth(OUTLINE_WIDTH);
                        consumer.addVertex(at, x, 0, z).setColor(tipAlpha << 24 | colors[i])
                            .setNormal(at, dx / length, 0, dz / length).setLineWidth(OUTLINE_WIDTH);
                    }
                    lastX = x;
                    lastZ = z;
                    last = colors[i];
                }
            });
        }
        pose.popPose();
    }

    private static void vertex(VertexConsumer consumer, PoseStack.Pose at, float x, float y, float z, int rgb, int alpha) {
        consumer.addVertex(at, x, y, z).setColor(alpha << 24 | rgb);
    }

    /** Opacity as a byte, rounded down as vanilla turns float colours into bytes. */
    static int alphaByte(float alpha) {
        return (int) Math.floor(Math.clamp(alpha, 0.0f, 1.0f) * 255.0f);
    }
}
