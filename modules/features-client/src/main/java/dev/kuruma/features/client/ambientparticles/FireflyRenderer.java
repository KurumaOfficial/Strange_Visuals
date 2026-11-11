package dev.kuruma.features.client.ambientparticles;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.features.client.particles.ParticleVisibility;
import dev.kuruma.render.KurumaRenderTypes;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldExtractionContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.world.phys.Vec3;

import java.util.List;

/**
 * Renders the Firefly trail through the Soup additive textured path.
 */
final class FireflyRenderer {
    private static final Identifier TEXTURE = Identifier.fromNamespaceAndPath(
        "kuruma_features_client",
        "textures/particles/firefly.png"
    );
    private final RenderType renderType = KurumaRenderTypes.additiveTextured(TEXTURE);
    private Frustum frustum;

    void captureFrustum(WorldExtractionContext context) {
        this.frustum = context.frustum();
    }

    void render(
        WorldRenderContext context,
        List<FireflyParticle> fireflies,
        float partialTick
    ) {
        if (fireflies.isEmpty()) {
            return;
        }
        Camera camera = context.gameRenderer().getMainCamera();
        Vec3 cameraPos = camera.position();
        PoseStack pose = context.matrices();
        MultiBufferSource consumers = context.consumers();
        VertexConsumer consumer = consumers.getBuffer(renderType);
        for (int particleIndex = 0; particleIndex < fireflies.size(); particleIndex++) {
            FireflyParticle firefly = fireflies.get(particleIndex);
            float centerX = firefly.x(partialTick);
            float centerY = firefly.y(partialTick);
            float centerZ = firefly.z(partialTick);
            boolean visible = ParticleVisibility.isVisible(
                frustum,
                centerX,
                centerY,
                centerZ,
                firefly.size() * 0.5f
            );
            firefly.setVisible(visible);
            if (!visible) {
                continue;
            }
            List<FireflyParticle.Trail> trails = firefly.trails();
            int total = trails.size();
            for (int trailIndex = 0; trailIndex < total; trailIndex++) {
                FireflyParticle.Trail trail = trails.get(trailIndex);
                float alpha = firefly.alpha() * trail.animation(partialTick);
                int color = firefly.trailColor(trailIndex, total, alpha);
                emit(
                    pose,
                    consumer,
                    trail.interpolateX(partialTick) - cameraPos.x,
                    trail.interpolateY(partialTick) - cameraPos.y,
                    trail.interpolateZ(partialTick) - cameraPos.z,
                    firefly.size(),
                    color,
                    camera
                );
            }
        }
        if (consumers instanceof MultiBufferSource.BufferSource bufferSource) {
            bufferSource.endBatch(renderType);
        }
    }

    private static void emit(
        PoseStack pose,
        VertexConsumer consumer,
        double x,
        double y,
        double z,
        float size,
        int color,
        Camera camera
    ) {
        pose.pushPose();
        try {
            pose.translate(x, y, z);
            pose.mulPose(camera.rotation());
            PoseStack.Pose entry = pose.last();
            vertex(consumer, entry, 0.0f, -size, 0.0f, 1.0f, color);
            vertex(consumer, entry, -size, -size, 1.0f, 1.0f, color);
            vertex(consumer, entry, -size, 0.0f, 1.0f, 0.0f, color);
            vertex(consumer, entry, 0.0f, 0.0f, 0.0f, 0.0f, color);
        } finally {
            pose.popPose();
        }
    }

    private static void vertex(
        VertexConsumer consumer,
        PoseStack.Pose entry,
        float x,
        float y,
        float u,
        float v,
        int color
    ) {
        consumer.addVertex(entry, x, y, 0.0f)
            .setColor(color)
            .setUv(u, v)
            .setOverlay(OverlayTexture.NO_OVERLAY)
            .setLight(LightTexture.FULL_BRIGHT)
            .setNormal(entry, 0.0f, 0.0f, 1.0f);
    }
}
