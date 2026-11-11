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
import net.minecraft.resources.Identifier;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/**
 * Shared textured/line particle renderer.
 *
 * <p>Textured modes use the Soup additive textured path; Cube/Pyramid/Network use {@code lines}.
 * All particles are grouped by render type and each batch is flushed once per frame.</p>
 */
public final class ParticleRenderer {
    private static final float WORLD_SCALE = 0.07f;

    private final ThemeService theme;
    private final Map<Identifier, RenderType> renderTypes = new HashMap<>();
    private final Set<RenderType> usedTextured = new LinkedHashSet<>();
    private final List<WorldParticle> networkScratch = new ArrayList<>();
    private final int[] palette = new int[4];
    private int[] linkStamp = new int[32];
    private int linkStampCounter;
    private Frustum frustum;
    private final org.joml.Quaternionf spinRotation = new org.joml.Quaternionf();
    private long frameTime;
    private boolean usedLines;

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
        updatePalette(style);
        frameTime = System.currentTimeMillis();
        usedTextured.clear();
        usedLines = false;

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
            if (!visible || mode == ParticleMode.NETWORK) {
                continue;
            }
            float x = worldX - (float) cameraPos.x;
            float y = worldY - (float) cameraPos.y;
            float z = worldZ - (float) cameraPos.z;
            float alpha = particle.alpha();
            if (mode.textured()) {
                Identifier texture = texture(mode, particle.glyphTexture());
                RenderType renderType = renderTypes.computeIfAbsent(
                    texture,
                    KurumaRenderTypes::additiveTextured
                );
                usedTextured.add(renderType);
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
                    partialTick
                );
            } else if (mode == ParticleMode.CUBE || mode == ParticleMode.PYRAMID) {
                Identifier bloomTexture = texture(ParticleMode.BLOOM, null);
                RenderType bloomType = renderTypes.computeIfAbsent(
                    bloomTexture,
                    KurumaRenderTypes::additiveTextured
                );
                usedTextured.add(bloomType);
                emitBloom(
                    pose,
                    consumers.getBuffer(bloomType),
                    camera,
                    particle,
                    style,
                    x,
                    y,
                    z,
                    alpha
                );
                VertexConsumer consumer = consumers.getBuffer(RenderTypes.lines());
                usedLines = true;
                float half = WORLD_SCALE * particle.scale() / 2.0f;
                int color = color(style, particle, alpha, 0);
                if (mode == ParticleMode.CUBE) {
                    emitCube(pose, consumer, x, y, z, half, color);
                } else {
                    emitPyramid(pose, consumer, x, y, z, half, color);
                }
            }
        }

        if (style.linkDistance() > 0.0f) {
            renderNetwork(
                pose,
                consumers,
                particles,
                style,
                cameraPos,
                partialTick
            );
        }

        if (consumers instanceof MultiBufferSource.BufferSource bufferSource) {
            for (RenderType renderType : usedTextured) {
                bufferSource.endBatch(renderType);
            }
            if (usedLines) {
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
        float partialTick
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
            true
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
        float alpha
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
            false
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
        boolean cornerPivot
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

    private void renderNetwork(
        PoseStack pose,
        MultiBufferSource consumers,
        List<WorldParticle> particles,
        ParticleStyle style,
        Vec3 cameraPos,
        float partialTick
    ) {
        networkScratch.clear();
        for (int index = 0; index < particles.size(); index++) {
            WorldParticle particle = particles.get(index);
            if (particle.mode() == ParticleMode.NETWORK && particle.visible()) {
                networkScratch.add(particle);
            }
        }
        if (networkScratch.size() < 2) {
            return;
        }
        VertexConsumer consumer = consumers.getBuffer(RenderTypes.lines());
        usedLines = true;
        float maxDistance = style.linkDistance();
        double maxDistanceSq = maxDistance * maxDistance;
        int maxLinks = style.maxLinks();
        if (linkStamp.length < networkScratch.size()) {
            linkStamp = new int[networkScratch.size()];
        }
        float cameraX = (float) cameraPos.x;
        float cameraY = (float) cameraPos.y;
        float cameraZ = (float) cameraPos.z;
        for (int first = 0; first < networkScratch.size(); first++) {
            WorldParticle a = networkScratch.get(first);
            float ax = a.x(partialTick);
            float ay = a.y(partialTick) + 0.1f;
            float az = a.z(partialTick);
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
                float nearestX = 0.0f;
                float nearestY = 0.0f;
                float nearestZ = 0.0f;
                for (int second = first + 1; second < networkScratch.size(); second++) {
                    if (linkStamp[second] == currentStamp) {
                        continue;
                    }
                    WorldParticle b = networkScratch.get(second);
                    float bx = b.x(partialTick);
                    float by = b.y(partialTick) + 0.1f;
                    float bz = b.z(partialTick);
                    double dx = ax - bx;
                    double dy = ay - by;
                    double dz = az - bz;
                    double distanceSq = dx * dx + dy * dy + dz * dz;
                    if (distanceSq >= nearestDistanceSq || distanceSq > maxDistanceSq) {
                        continue;
                    }
                    nearest = second;
                    nearestDistanceSq = distanceSq;
                    nearestX = bx;
                    nearestY = by;
                    nearestZ = bz;
                }
                if (nearest < 0) {
                    break;
                }
                linkStamp[nearest] = currentStamp;
                double distance = Math.sqrt(nearestDistanceSq);
                if (distance <= 0.01) {
                    continue;
                }
                WorldParticle b = networkScratch.get(nearest);
                float lineAlpha = (float) (1.0 - distance / maxDistance);
                float alpha = Math.min(
                    lineAlpha,
                    Math.min(a.alpha(), b.alpha())
                ) * distanceFade;
                if (alpha <= 0.01f) {
                    continue;
                }
                int color1 = color(style, a, alpha, 0);
                int color2 = color(style, b, alpha, 0);
                WorldGeometry.drawLine(
                    pose,
                    consumer,
                    ax - cameraX, ay - cameraY, az - cameraZ,
                    nearestX - cameraX, nearestY - cameraY, nearestZ - cameraZ,
                    color1,
                    color2,
                    1.0f
                );
                links++;
            }
        }
    }

    private static void emitCube(
        PoseStack pose,
        VertexConsumer consumer,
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
        WorldGeometry.drawLine(pose, consumer, x1, y1, z1, x2, y1, z1, color, 1.0f);
        WorldGeometry.drawLine(pose, consumer, x2, y1, z1, x2, y1, z2, color, 1.0f);
        WorldGeometry.drawLine(pose, consumer, x2, y1, z2, x1, y1, z2, color, 1.0f);
        WorldGeometry.drawLine(pose, consumer, x1, y1, z2, x1, y1, z1, color, 1.0f);
        WorldGeometry.drawLine(pose, consumer, x1, y2, z1, x2, y2, z1, color, 1.0f);
        WorldGeometry.drawLine(pose, consumer, x2, y2, z1, x2, y2, z2, color, 1.0f);
        WorldGeometry.drawLine(pose, consumer, x2, y2, z2, x1, y2, z2, color, 1.0f);
        WorldGeometry.drawLine(pose, consumer, x1, y2, z2, x1, y2, z1, color, 1.0f);
        WorldGeometry.drawLine(pose, consumer, x1, y1, z1, x1, y2, z1, color, 1.0f);
        WorldGeometry.drawLine(pose, consumer, x2, y1, z1, x2, y2, z1, color, 1.0f);
        WorldGeometry.drawLine(pose, consumer, x2, y1, z2, x2, y2, z2, color, 1.0f);
        WorldGeometry.drawLine(pose, consumer, x1, y1, z2, x1, y2, z2, color, 1.0f);
    }

    private static void emitPyramid(
        PoseStack pose,
        VertexConsumer consumer,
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
        WorldGeometry.drawLine(pose, consumer, x1, baseY, z1, x2, baseY, z1, color, 1.0f);
        WorldGeometry.drawLine(pose, consumer, x2, baseY, z1, x2, baseY, z2, color, 1.0f);
        WorldGeometry.drawLine(pose, consumer, x2, baseY, z2, x1, baseY, z2, color, 1.0f);
        WorldGeometry.drawLine(pose, consumer, x1, baseY, z2, x1, baseY, z1, color, 1.0f);
        WorldGeometry.drawLine(pose, consumer, x1, baseY, z1, x, apexY, z, color, 1.0f);
        WorldGeometry.drawLine(pose, consumer, x2, baseY, z1, x, apexY, z, color, 1.0f);
        WorldGeometry.drawLine(pose, consumer, x2, baseY, z2, x, apexY, z, color, 1.0f);
        WorldGeometry.drawLine(pose, consumer, x1, baseY, z2, x, apexY, z, color, 1.0f);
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

    private static Identifier texture(ParticleMode mode, String glyph) {
        String path;
        if (mode == ParticleMode.GLYPH) {
            path = "glyph/" + glyph;
        } else if (mode == ParticleMode.THINGS) {
            path = "glyph_alt/" + glyph;
        } else {
            path = mode.textureFile();
        }
        return Identifier.fromNamespaceAndPath(
            "kuruma_features_client",
            "textures/particles/" + path
        );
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
