package dev.kuruma.features.client.ambientparticles;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.features.client.particles.ParticleVisibility;
import dev.kuruma.features.client.render.WorldGeometry;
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
import org.joml.Quaternionf;
import org.joml.Vector3f;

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
    private final Vector3f[] cameraCorners = {
        new Vector3f(),
        new Vector3f(),
        new Vector3f(),
        new Vector3f()
    };
    private final Vector3f cameraNormal = new Vector3f();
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
        boolean raw = WorldGeometry.isIdentity(pose.last());
        if (raw) {
            prepareCameraBasis(camera.rotation());
        }
        for (int particleIndex = 0; particleIndex < fireflies.size(); particleIndex++) {
            FireflyParticle firefly = fireflies.get(particleIndex);
            float centerX = firefly.x(partialTick);
            float centerY = firefly.y(partialTick);
            float centerZ = firefly.z(partialTick);
            float size = firefly.size();
            boolean visible = ParticleVisibility.isVisible(
                frustum,
                centerX,
                centerY,
                centerZ,
                size * 0.5f
            );
            firefly.setVisible(visible);
            if (!visible) {
                continue;
            }
            float baseAlpha = firefly.alpha();
            List<FireflyParticle.Trail> trails = firefly.trails();
            int total = trails.size();
            for (int trailIndex = 0; trailIndex < total; trailIndex++) {
                FireflyParticle.Trail trail = trails.get(trailIndex);
                float alpha = baseAlpha * trail.animation(partialTick);
                int color = firefly.trailColor(trailIndex, total, alpha);
                float x = (float) trail.interpolateX(partialTick) - (float) cameraPos.x;
                float y = (float) trail.interpolateY(partialTick) - (float) cameraPos.y;
                float z = (float) trail.interpolateZ(partialTick) - (float) cameraPos.z;
                if (raw) {
                    emitRaw(consumer, x, y, z, size, color);
                } else {
                    emit(
                        pose,
                        consumer,
                        x,
                        y,
                        z,
                        size,
                        color,
                        camera
                    );
                }
            }
        }
        if (consumers instanceof MultiBufferSource.BufferSource bufferSource) {
            bufferSource.endBatch(renderType);
        }
    }

    private void prepareCameraBasis(Quaternionf rotation) {
        cameraCorners[0].set(0.0f, -1.0f, 0.0f);
        cameraCorners[1].set(-1.0f, -1.0f, 0.0f);
        cameraCorners[2].set(-1.0f, 0.0f, 0.0f);
        cameraCorners[3].set(0.0f, 0.0f, 0.0f);
        for (int index = 0; index < cameraCorners.length; index++) {
            rotation.transform(cameraCorners[index]);
        }
        cameraNormal.set(0.0f, 0.0f, 1.0f);
        rotation.transform(cameraNormal);
    }

    private void emitRaw(
        VertexConsumer consumer,
        float x,
        float y,
        float z,
        float size,
        int color
    ) {
        float nx = cameraNormal.x;
        float ny = cameraNormal.y;
        float nz = cameraNormal.z;
        vertexRaw(consumer, x + cameraCorners[0].x * size, y + cameraCorners[0].y * size, z + cameraCorners[0].z * size, 0.0f, 1.0f, color, nx, ny, nz);
        vertexRaw(consumer, x + cameraCorners[1].x * size, y + cameraCorners[1].y * size, z + cameraCorners[1].z * size, 1.0f, 1.0f, color, nx, ny, nz);
        vertexRaw(consumer, x + cameraCorners[2].x * size, y + cameraCorners[2].y * size, z + cameraCorners[2].z * size, 1.0f, 0.0f, color, nx, ny, nz);
        vertexRaw(consumer, x + cameraCorners[3].x * size, y + cameraCorners[3].y * size, z + cameraCorners[3].z * size, 0.0f, 0.0f, color, nx, ny, nz);
    }

    private static void vertexRaw(
        VertexConsumer consumer,
        float x,
        float y,
        float z,
        float u,
        float v,
        int color,
        float nx,
        float ny,
        float nz
    ) {
        consumer.addVertex(x, y, z)
            .setColor(color)
            .setUv(u, v)
            .setOverlay(OverlayTexture.NO_OVERLAY)
            .setLight(LightTexture.FULL_BRIGHT)
            .setNormal(nx, ny, nz);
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
