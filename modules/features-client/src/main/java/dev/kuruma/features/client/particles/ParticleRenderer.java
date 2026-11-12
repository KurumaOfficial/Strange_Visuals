package dev.kuruma.features.client.particles;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.render.PaletteColor;
import dev.kuruma.features.client.render.WorldGeometry;
import dev.kuruma.render.KurumaRenderTypes;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldExtractionContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/**
 * Shared textured/line particle renderer.
 *
 * <p>Textured modes use the Soup additive textured path; Cube/Pyramid/Network use {@code lines}.
 * All particles are grouped by render type and each batch is flushed once per frame.</p>
 */
public final class ParticleRenderer {
    static final float WORLD_SCALE = 0.07f;

    private final ThemeService theme;
    private final List<RenderType> usedTextured = new ArrayList<>();
    private final RenderType bloomRenderType = KurumaRenderTypes.additiveTextured(
        ParticleTextures.texture(ParticleMode.BLOOM, null)
    );
    private final int[] palette = new int[4];
    private float[] networkX = new float[0];
    private float[] networkY = new float[0];
    private float[] networkZ = new float[0];
    private float[] networkAlpha = new float[0];
    private int[] networkColor = new int[0];
    private int networkCount;
    private float[] lineX = new float[0];
    private float[] lineY = new float[0];
    private float[] lineZ = new float[0];
    private float[] lineHalf = new float[0];
    private int[] lineColor = new int[0];
    private boolean[] linePyramid = new boolean[0];
    private int lineCount;
    private int[] linkStamp = new int[32];
    private int linkStampCounter;
    private Frustum frustum;
    private final org.joml.Quaternionf spinRotation = new org.joml.Quaternionf();
    private final org.joml.Quaternionf cameraRotation = new org.joml.Quaternionf();
    private final org.joml.Quaternionf quadRotation = new org.joml.Quaternionf();
    private final org.joml.Vector3f cornerScratch = new org.joml.Vector3f();
    private final org.joml.Vector3f normalScratch = new org.joml.Vector3f();
    private long frameTime;

    public ParticleRenderer(ThemeService theme) {
        this.theme = Objects.requireNonNull(theme, "theme");
    }

    /**
     * Caches the extraction frustum used for Soup-style visibility culling.
     *
     * @param context extraction context
     */
    public void captureFrustum(WorldExtractionContext context) {
        this.frustum = context.frustum();
    }

    /**
     * Renders one frame of particles.
     *
     * @param context      world render context
     * @param particles    active particles
     * @param style        color/style source
     * @param partialTick  partial tick
     */
    public void render(
        WorldRenderContext context,
        List<WorldParticle> particles,
        ParticleStyle style,
        float partialTick
    ) {
        if (particles.isEmpty()) {
            return;
        }
        Camera camera = context.gameRenderer().getMainCamera();
        Vec3 cameraPos = camera.position();
        PoseStack pose = context.matrices();
        MultiBufferSource consumers = context.consumers();
        boolean rawPose = WorldGeometry.isIdentity(pose.last());
        if (rawPose) {
            cameraRotation.set(camera.rotation());
        }
        updatePalette(style);
        frameTime = System.currentTimeMillis();
        usedTextured.clear();
        networkCount = 0;
        lineCount = 0;
        boolean networkLinksEnabled = style.linkDistance() > 0.0f;

        for (int index = 0; index < particles.size(); index++) {
            WorldParticle particle = particles.get(index);
            ParticleMode mode = particle.mode();
            float worldX = particle.x(partialTick);
            float worldY = particle.y(partialTick);
            float worldZ = particle.z(partialTick);
            boolean visible = ParticleVisibility.isVisible(
                frustum,
                worldX,
                worldY,
                worldZ,
                particle.scale() * WORLD_SCALE
            );
            particle.setVisible(visible);
            if (!visible) {
                continue;
            }
            float alpha = particle.alpha();
            if (mode == ParticleMode.NETWORK) {
                if (networkLinksEnabled) {
                    addNetworkParticle(
                        worldX,
                        worldY + 0.1f,
                        worldZ,
                        alpha,
                        color(style, particle, 1.0f, 0)
                    );
                }
                continue;
            }
            float x = worldX - (float) cameraPos.x;
            float y = worldY - (float) cameraPos.y;
            float z = worldZ - (float) cameraPos.z;
            if (mode.textured()) {
                RenderType renderType = particle.renderType();
                if (!usedTextured.contains(renderType)) {
                    usedTextured.add(renderType);
                }
                VertexConsumer consumer = consumers.getBuffer(renderType);
                emitTextured(
                    pose,
                    consumer,
                    camera,
                    particle,
                    style,
                    x,
                    y,
                    z,
                    alpha,
                    partialTick,
                    rawPose
                );
            } else if (mode == ParticleMode.CUBE || mode == ParticleMode.PYRAMID) {
                if (!usedTextured.contains(bloomRenderType)) {
                    usedTextured.add(bloomRenderType);
                }
                emitBloom(
                    pose,
                    consumers.getBuffer(bloomRenderType),
                    camera,
                    particle,
                    style,
                    x,
                    y,
                    z,
                    alpha,
                    rawPose
                );
                float half = WORLD_SCALE * particle.scale() / 2.0f;
                addLine(
                    x,
                    y,
                    z,
                    half,
                    color(style, particle, alpha, 0),
                    mode == ParticleMode.PYRAMID
                );
            }
        }

        if (consumers instanceof MultiBufferSource.BufferSource bufferSource) {
            for (int index = 0; index < usedTextured.size(); index++) {
                bufferSource.endBatch(usedTextured.get(index));
            }
        }

        // Connected-primitive types flush on every getBuffer request, so cube/pyramid and network
        // lines are collected first and written through one lines consumer after the textured and
        // bloom batches. Acquiring that consumer earlier is invalidated by those getBuffer calls.
        if (lineCount > 0 || (networkLinksEnabled && networkCount > 1)) {
            VertexConsumer lineConsumer = consumers.getBuffer(RenderTypes.lines());
            for (int index = 0; index < lineCount; index++) {
                if (linePyramid[index]) {
                    emitPyramid(
                        pose,
                        lineConsumer,
                        rawPose,
                        lineX[index],
                        lineY[index],
                        lineZ[index],
                        lineHalf[index],
                        lineColor[index]
                    );
                } else {
                    emitCube(
                        pose,
                        lineConsumer,
                        rawPose,
                        lineX[index],
                        lineY[index],
                        lineZ[index],
                        lineHalf[index],
                        lineColor[index]
                    );
                }
            }
            if (networkLinksEnabled && networkCount > 1) {
                renderNetwork(
                    pose,
                    lineConsumer,
                    style,
                    cameraPos,
                    rawPose
                );
            }
            if (consumers instanceof MultiBufferSource.BufferSource bufferSource) {
                bufferSource.endBatch(RenderTypes.lines());
            }
        }
    }

    private void emitTextured(
        PoseStack pose,
        VertexConsumer consumer,
        Camera camera,
        WorldParticle particle,
        ParticleStyle style,
        float x,
        float y,
        float z,
        float alpha,
        float partialTick,
        boolean rawPose
    ) {
        emitQuad(
            pose,
            consumer,
            camera,
            particle,
            style,
            x,
            y,
            z,
            particle.scale(),
            particle.rotation(partialTick),
            alpha,
            true,
            rawPose
        );
    }

    private void emitBloom(
        PoseStack pose,
        VertexConsumer consumer,
        Camera camera,
        WorldParticle particle,
        ParticleStyle style,
        float x,
        float y,
        float z,
        float alpha,
        boolean rawPose
    ) {
        emitQuad(
            pose,
            consumer,
            camera,
            particle,
            style,
            x,
            y,
            z,
            bloomQuadSize(particle.scale()),
            0.0f,
            alpha,
            false,
            rawPose
        );
    }

    /**
     * Returns Soup's bloom quad edge in particle-local units.
     *
     * @param scale particle scale
     * @return five times the particle scale
     */
    static float bloomQuadSize(float scale) {
        return scale * 5.0f;
    }

    private void emitQuad(
        PoseStack pose,
        VertexConsumer consumer,
        Camera camera,
        WorldParticle particle,
        ParticleStyle style,
        float x,
        float y,
        float z,
        float size,
        float rotation,
        float alpha,
        boolean cornerPivot,
        boolean rawPose
    ) {
        float half = size / 2.0f;
        int color0;
        int color1;
        int color2;
        int color3;
        if (style.colorMode() == ParticleColorMode.CUSTOM
            && style.colorAnimation() == ParticleColorAnimation.VERTEX) {
            color0 = color(style, particle, alpha, 0);
            color1 = color(style, particle, alpha, 90);
            color2 = color(style, particle, alpha, 180);
            color3 = color(style, particle, alpha, 270);
        } else {
            int color = color(style, particle, alpha, 0);
            color0 = color;
            color1 = color;
            color2 = color;
            color3 = color;
        }
        if (rawPose) {
            spinRotation.rotationZ((float) Math.toRadians(rotation));
            quadRotation.set(cameraRotation).mul(spinRotation);
            normalScratch.set(0.0f, 0.0f, 1.0f);
            quadRotation.transform(normalScratch);
            float pivot = cornerPivot ? half : 0.0f;
            emitRawCorner(consumer, x, y, z, -half + pivot, -half + pivot, 0.0f, 1.0f, color0);
            emitRawCorner(consumer, x, y, z, half + pivot, -half + pivot, 1.0f, 1.0f, color1);
            emitRawCorner(consumer, x, y, z, half + pivot, half + pivot, 1.0f, 0.0f, color2);
            emitRawCorner(consumer, x, y, z, -half + pivot, half + pivot, 0.0f, 0.0f, color3);
            return;
        }
        pose.pushPose();
        try {
            pose.translate(x, y, z);
            pose.mulPose(camera.rotation());
            spinRotation.rotationZ((float) Math.toRadians(rotation));
            pose.mulPose(spinRotation);
            pose.scale(WORLD_SCALE, WORLD_SCALE, WORLD_SCALE);
            if (cornerPivot) {
                // Soup's textured batch rotates around the lower-left corner, then offsets.
                pose.translate(half, half, 0.0f);
            }
            PoseStack.Pose entry = pose.last();
            vertex(consumer, entry, -half, -half, 0.0f, 1.0f, color0);
            vertex(consumer, entry, half, -half, 1.0f, 1.0f, color1);
            vertex(consumer, entry, half, half, 1.0f, 0.0f, color2);
            vertex(consumer, entry, -half, half, 0.0f, 0.0f, color3);
        } finally {
            pose.popPose();
        }
    }

    private void emitRawCorner(
        VertexConsumer consumer,
        float x,
        float y,
        float z,
        float localX,
        float localY,
        float u,
        float v,
        int color
    ) {
        rawQuadOffset(quadRotation, localX, localY, cornerScratch);
        consumer.addVertex(
                x + cornerScratch.x,
                y + cornerScratch.y,
                z + cornerScratch.z
            )
            .setColor(color)
            .setUv(u, v)
            .setOverlay(OverlayTexture.NO_OVERLAY)
            .setLight(LightTexture.FULL_BRIGHT)
            .setNormal(normalScratch.x, normalScratch.y, normalScratch.z);
    }

    static void rawQuadOffset(
        org.joml.Quaternionf rotation,
        float localX,
        float localY,
        org.joml.Vector3f out
    ) {
        out.set(localX, localY, 0.0f);
        out.mul(WORLD_SCALE);
        rotation.transform(out);
    }

    private void addLine(
        float x,
        float y,
        float z,
        float half,
        int color,
        boolean pyramid
    ) {
        if (lineCount == lineX.length) {
            int capacity = Math.max(64, lineCount * 2);
            lineX = Arrays.copyOf(lineX, capacity);
            lineY = Arrays.copyOf(lineY, capacity);
            lineZ = Arrays.copyOf(lineZ, capacity);
            lineHalf = Arrays.copyOf(lineHalf, capacity);
            lineColor = Arrays.copyOf(lineColor, capacity);
            linePyramid = Arrays.copyOf(linePyramid, capacity);
        }
        lineX[lineCount] = x;
        lineY[lineCount] = y;
        lineZ[lineCount] = z;
        lineHalf[lineCount] = half;
        lineColor[lineCount] = color;
        linePyramid[lineCount] = pyramid;
        lineCount++;
    }

    private void addNetworkParticle(
        float x,
        float y,
        float z,
        float alpha,
        int color
    ) {
        if (networkCount == networkX.length) {
            int capacity = Math.max(16, networkCount * 2);
            networkX = Arrays.copyOf(networkX, capacity);
            networkY = Arrays.copyOf(networkY, capacity);
            networkZ = Arrays.copyOf(networkZ, capacity);
            networkAlpha = Arrays.copyOf(networkAlpha, capacity);
            networkColor = Arrays.copyOf(networkColor, capacity);
        }
        networkX[networkCount] = x;
        networkY[networkCount] = y;
        networkZ[networkCount] = z;
        networkAlpha[networkCount] = alpha;
        networkColor[networkCount] = color;
        networkCount++;
    }

    private void renderNetwork(
        PoseStack pose,
        VertexConsumer consumer,
        ParticleStyle style,
        Vec3 cameraPos,
        boolean raw
    ) {
        float maxDistance = style.linkDistance();
        double maxDistanceSq = maxDistance * maxDistance;
        int maxLinks = style.maxLinks();
        if (linkStamp.length < networkCount) {
            linkStamp = new int[networkCount];
        }
        float cameraX = (float) cameraPos.x;
        float cameraY = (float) cameraPos.y;
        float cameraZ = (float) cameraPos.z;
        for (int first = 0; first < networkCount; first++) {
            float ax = networkX[first];
            float ay = networkY[first];
            float az = networkZ[first];
            double cameraDistanceSq = (ax - cameraX) * (ax - cameraX)
                + (ay - cameraY) * (ay - cameraY)
                + (az - cameraZ) * (az - cameraZ);
            int effectiveMaxLinks;
            boolean distanceCapped = maxLinks > 0;
            if (!distanceCapped) {
                effectiveMaxLinks = Integer.MAX_VALUE;
            } else if (cameraDistanceSq < 100.0) {
                effectiveMaxLinks = maxLinks;
            } else if (cameraDistanceSq < 400.0) {
                effectiveMaxLinks = Math.max(1, maxLinks / 2);
            } else {
                effectiveMaxLinks = Math.max(1, maxLinks / 4);
            }
            float distanceFade = distanceCapped && cameraDistanceSq > 100.0
                ? Math.max(0.1f, 1.0f - (float) (cameraDistanceSq - 100.0) / 300.0f)
                : 1.0f;

            int currentStamp = ++linkStampCounter;
            int links = 0;
            while (links < effectiveMaxLinks) {
                int nearest = -1;
                double nearestDistanceSq = maxDistanceSq;
                for (int second = first + 1; second < networkCount; second++) {
                    if (linkStamp[second] == currentStamp) {
                        continue;
                    }
                    float bx = networkX[second];
                    float by = networkY[second];
                    float bz = networkZ[second];
                    double dx = ax - bx;
                    double dy = ay - by;
                    double dz = az - bz;
                    double distanceSq = dx * dx + dy * dy + dz * dz;
                    if (distanceSq >= nearestDistanceSq || distanceSq > maxDistanceSq) {
                        continue;
                    }
                    nearest = second;
                    nearestDistanceSq = distanceSq;
                }
                if (nearest < 0) {
                    break;
                }
                linkStamp[nearest] = currentStamp;
                double distance = Math.sqrt(nearestDistanceSq);
                if (distance <= 0.01) {
                    continue;
                }
                float lineAlpha = (float) (1.0 - distance / maxDistance);
                float alpha = Math.min(
                    lineAlpha,
                    Math.min(networkAlpha[first], networkAlpha[nearest])
                ) * distanceFade;
                if (alpha <= 0.01f) {
                    continue;
                }
                int color1 = PaletteColor.multiplyAlpha(networkColor[first], alpha);
                int color2 = PaletteColor.multiplyAlpha(networkColor[nearest], alpha);
                if (raw) {
                    WorldGeometry.drawLineRaw(
                        consumer,
                        ax - cameraX, ay - cameraY, az - cameraZ,
                        networkX[nearest] - cameraX,
                        networkY[nearest] - cameraY,
                        networkZ[nearest] - cameraZ,
                        color1,
                        color2,
                        1.0f
                    );
                } else {
                    WorldGeometry.drawLine(
                        pose,
                        consumer,
                        ax - cameraX, ay - cameraY, az - cameraZ,
                        networkX[nearest] - cameraX,
                        networkY[nearest] - cameraY,
                        networkZ[nearest] - cameraZ,
                        color1,
                        color2,
                        1.0f
                    );
                }
                links++;
            }
        }
    }

    private static void line(
        PoseStack pose,
        VertexConsumer consumer,
        boolean raw,
        double x1,
        double y1,
        double z1,
        double x2,
        double y2,
        double z2,
        int color
    ) {
        if (raw) {
            WorldGeometry.drawLineRaw(consumer, x1, y1, z1, x2, y2, z2, color, 1.0f);
        } else {
            WorldGeometry.drawLine(pose, consumer, x1, y1, z1, x2, y2, z2, color, 1.0f);
        }
    }

    private static void emitCube(
        PoseStack pose,
        VertexConsumer consumer,
        boolean raw,
        float x,
        float y,
        float z,
        float half,
        int color
    ) {
        float x1 = x - half;
        float y1 = y - half;
        float z1 = z - half;
        float x2 = x + half;
        float y2 = y + half;
        float z2 = z + half;
        line(pose, consumer, raw, x1, y1, z1, x2, y1, z1, color);
        line(pose, consumer, raw, x2, y1, z1, x2, y1, z2, color);
        line(pose, consumer, raw, x2, y1, z2, x1, y1, z2, color);
        line(pose, consumer, raw, x1, y1, z2, x1, y1, z1, color);
        line(pose, consumer, raw, x1, y2, z1, x2, y2, z1, color);
        line(pose, consumer, raw, x2, y2, z1, x2, y2, z2, color);
        line(pose, consumer, raw, x2, y2, z2, x1, y2, z2, color);
        line(pose, consumer, raw, x1, y2, z2, x1, y2, z1, color);
        line(pose, consumer, raw, x1, y1, z1, x1, y2, z1, color);
        line(pose, consumer, raw, x2, y1, z1, x2, y2, z1, color);
        line(pose, consumer, raw, x2, y1, z2, x2, y2, z2, color);
        line(pose, consumer, raw, x1, y1, z2, x1, y2, z2, color);
    }

    private static void emitPyramid(
        PoseStack pose,
        VertexConsumer consumer,
        boolean raw,
        float x,
        float y,
        float z,
        float half,
        int color
    ) {
        float x1 = x - half;
        float z1 = z - half;
        float x2 = x + half;
        float z2 = z + half;
        float baseY = y - half;
        float apexY = y + half;
        line(pose, consumer, raw, x1, baseY, z1, x2, baseY, z1, color);
        line(pose, consumer, raw, x2, baseY, z1, x2, baseY, z2, color);
        line(pose, consumer, raw, x2, baseY, z2, x1, baseY, z2, color);
        line(pose, consumer, raw, x1, baseY, z2, x1, baseY, z1, color);
        line(pose, consumer, raw, x1, baseY, z1, x, apexY, z, color);
        line(pose, consumer, raw, x2, baseY, z1, x, apexY, z, color);
        line(pose, consumer, raw, x2, baseY, z2, x, apexY, z, color);
        line(pose, consumer, raw, x1, baseY, z2, x, apexY, z, color);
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

    private int color(
        ParticleStyle style,
        WorldParticle particle,
        float alpha,
        int offset
    ) {
        if (style.colorMode() == ParticleColorMode.SYNC) {
            return PaletteColor.multiplyAlpha(theme.primaryClientColor(), alpha);
        }
        if (style.colorMode() == ParticleColorMode.VANILLA) {
            return PaletteColor.multiplyAlpha(particle.color(), alpha);
        }
        int count = paletteCount;
        if (count <= 1) {
            return PaletteColor.multiplyAlpha(palette[0], alpha);
        }
        int colorOffset = particle.colorOffset() + offset;
        if (style.colorAnimation() == ParticleColorAnimation.WAVE) {
            return PaletteColor.wave(palette, count, frameTime, alpha, colorOffset);
        }
        return PaletteColor.vertex(palette, count, colorOffset, frameTime, alpha);
    }

    private int paletteCount;

    private void updatePalette(ParticleStyle style) {
        MultiColor colors = style.colors();
        palette[0] = colors.color1();
        palette[1] = colors.color2();
        palette[2] = colors.color3();
        palette[3] = colors.color4();
        paletteCount = style.colorCount().count();
    }

    /**
     * Color/style inputs shared by all particle features.
     */
    public record ParticleStyle(
        ParticleColorMode colorMode,
        ParticleColorCount colorCount,
        MultiColor colors,
        ParticleColorAnimation colorAnimation,
        float linkDistance,
        int maxLinks
    ) {
        public ParticleStyle(
            ParticleColorMode colorMode,
            ParticleColorCount colorCount,
            MultiColor colors,
            ParticleColorAnimation colorAnimation,
            float linkDistance
        ) {
            this(colorMode, colorCount, colors, colorAnimation, linkDistance, 0);
        }
    }
}
