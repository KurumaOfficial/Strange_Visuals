package dev.kuruma.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.client.BodyGlow;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.rendertype.RenderType;
import org.joml.Matrix4f;
import org.joml.Quaternionfc;
import org.joml.Vector3f;

/**
 * The sixth style's Body Glow (ADR-0122): while a living entity's model is posed in the world's
 * entity pass, a glow is drawn at the centre of each of its cuboids, facing the camera, half its
 * size the cuboid's diagonal times the model's scale times the setting. It is drawn there and then,
 * before the models themselves, so the body hides the glow behind it and only its edge shows.
 */
public final class BodyGlowEffect {

    private static final WorldTexture GLOW = WorldTexture.classpath("/assets/kuruma/textures/style6/glow.png");
    private static final Vector3f CENTRE = new Vector3f();
    private static final Matrix4f FACING = new Matrix4f();

    private BodyGlowEffect() {
    }

    /** Draws the glow for {@code root}, posed by {@code pose}, of a model at {@code scale}. Render thread only. */
    public static void draw(ModelPart root, PoseStack pose, float scale, BodyGlow glow) {
        int color = glow.color();
        float red = (color >> 16 & 255) / 255.0f;
        float green = (color >> 8 & 255) / 255.0f;
        float blue = (color & 255) / 255.0f;
        float alpha = (color >>> 24) / 255.0f;
        if (alpha <= 0.0f) {
            return;
        }
        RenderType type = GLOW.cutoff(WorldPipelines.Blend.ADD, true);
        if (type == null) {
            return;
        }
        MultiBufferSource.BufferSource buffers = Minecraft.getInstance().renderBuffers().bufferSource();
        VertexConsumer out = buffers.getBuffer(type);
        Quaternionfc facing = Minecraft.getInstance().gameRenderer.getMainCamera().rotation();
        float size = glow.size();
        root.visit(pose, (part, path, index, cube) -> {
            part.pose().transformPosition((cube.minX + cube.maxX) * 0.5f / 16.0f, (cube.minY + cube.maxY) * 0.5f / 16.0f,
                (cube.minZ + cube.maxZ) * 0.5f / 16.0f, CENTRE);
            float dx = (cube.maxX - cube.minX) / 16.0f;
            float dy = (cube.maxY - cube.minY) / 16.0f;
            float dz = (cube.maxZ - cube.minZ) / 16.0f;
            float half = (float) Math.sqrt(dx * dx + dy * dy + dz * dz) * scale * size * 0.5f;
            FACING.identity().translate(CENTRE.x, CENTRE.y, CENTRE.z).rotate(facing);
            out.addVertex(FACING, -half, -half, 0.0f).setUv(0.0f, 0.0f).setColor(red, green, blue, alpha);
            out.addVertex(FACING, half, -half, 0.0f).setUv(1.0f, 0.0f).setColor(red, green, blue, alpha);
            out.addVertex(FACING, half, half, 0.0f).setUv(1.0f, 1.0f).setColor(red, green, blue, alpha);
            out.addVertex(FACING, -half, half, 0.0f).setUv(0.0f, 1.0f).setColor(red, green, blue, alpha);
        });
        buffers.endBatch(type);
    }
}
