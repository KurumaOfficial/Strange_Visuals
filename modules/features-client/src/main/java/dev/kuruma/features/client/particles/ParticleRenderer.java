package dev.kuruma.features.client.particles;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.features.client.render.WorldGeometry;
import dev.kuruma.render.KurumaRenderTypes;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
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
    private final org.joml.Quaternionf spinRotation = new org.joml.Quaternionf();
    private long frameTime;
    private boolean usedLines;

    public ParticleRenderer(ThemeService theme) {
        this.theme = Objects.requireNonNull(theme, "theme");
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
            if (mode == ParticleMode.NETWORK) {
                continue;
            }
            float x = particle.x(partialTick) - (float) cameraPos.x;
            float y = particle.y(partialTick) - (float) cameraPos.y;
            float z = particle.z(partialTick) - (float) cameraPos.z;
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
            if (particle.mode() == ParticleMode.NETWORK) {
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
        for (int first = 0; first < networkScratch.size(); first++) {
            WorldParticle a = networkScratch.get(first);
            float ax = a.x(partialTick);
            float ay = a.y(partialTick);
            float az = a.z(partialTick);
            int links = 0;
            for (int second = first + 1; second < networkScratch.size(); second++) {
                WorldParticle b = networkScratch.get(second);
                float bx = b.x(partialTick);
                float by = b.y(partialTick);
                float bz = b.z(partialTick);
                double dx = ax - bx;
                double dy = ay - by;
                double dz = az - bz;
                if (dx * dx + dy * dy + dz * dz > maxDistanceSq) {
                    continue;
                }
                float alpha = (a.alpha() + b.alpha()) / 2.0f;
                int color = averageColor(
                    color(style, a, alpha, 0),
                    color(style, b, alpha, 0)
                );
                WorldGeometry.drawLine(
                    pose,
                    consumer,
                    ax - cameraPos.x, ay - cameraPos.y, az - cameraPos.z,
                    bx - cameraPos.x, by - cameraPos.y, bz - cameraPos.z,
                    color,
                    1.0f
                );
                links++;
                if (maxLinks > 0 && links >= maxLinks) {
                    break;
                }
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
            return multiplyAlpha(theme.primaryClientColor(), alpha);
        }
        if (style.colorMode() == ParticleColorMode.VANILLA) {
            return multiplyAlpha(particle.color(), alpha);
        }
        int count = paletteCount;
        if (count <= 1) {
            return multiplyAlpha(palette[0], alpha);
        }
        if (style.colorAnimation() == ParticleColorAnimation.WAVE) {
            return waveColor(
                palette,
                count,
                frameTime,
                alpha,
                particle.colorOffset() + offset
            );
        }
        return vertexColor(
            palette,
            count,
            frameTime,
            alpha,
            particle.colorOffset() + offset
        );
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

    private static int waveColor(
        int[] colors,
        int count,
        long nowMs,
        float alpha,
        int offset
    ) {
        if (count <= 1) {
            return multiplyAlpha(colors[0], alpha);
        }
        int angle = (int) ((nowMs / 8L + offset) % 360L);
        if (count == 2) {
            if (angle >= 180) {
                angle = 360 - angle;
            }
            return multiplyAlpha(mix(colors[0], colors[1], angle / 180.0f), alpha);
        }
        float timeProgress = (float) ((nowMs / 10L + offset) % (count * 360L)) / 360.0f;
        int index1 = (int) Math.floor(timeProgress) % count;
        int index2 = (index1 + 1) % count;
        float lerp = timeProgress - (float) Math.floor(timeProgress);
        return multiplyAlpha(mix(colors[index1], colors[index2], lerp), alpha);
    }

    private static int vertexColor(
        int[] colors,
        int count,
        long nowMs,
        float alpha,
        int offset
    ) {
        if (count <= 1) {
            return multiplyAlpha(colors[0], alpha);
        }
        int angle = (int) ((nowMs / 8L + offset) % 360L);
        if (count == 2) {
            if (angle >= 180) {
                angle = 360 - angle;
            }
            return multiplyAlpha(mix(colors[0], colors[1], angle / 180.0f), alpha);
        }
        float progress = angle / 360.0f;
        float colorIndex = progress * count;
        int index1 = (int) colorIndex % count;
        int index2 = (index1 + 1) % count;
        float lerp = colorIndex - (int) colorIndex;
        return multiplyAlpha(mix(colors[index1], colors[index2], lerp), alpha);
    }

    private static int averageColor(int first, int second) {
        int a = (((first >>> 24) & 0xFF) + ((second >>> 24) & 0xFF)) / 2;
        int r = (((first >>> 16) & 0xFF) + ((second >>> 16) & 0xFF)) / 2;
        int g = (((first >>> 8) & 0xFF) + ((second >>> 8) & 0xFF)) / 2;
        int b = ((first & 0xFF) + (second & 0xFF)) / 2;
        return (a << 24) | (r << 16) | (g << 8) | b;
    }

    public static int multiplyAlpha(int color, float alpha) {
        int outAlpha = Math.round(
            ((color >>> 24) & 0xFF) * Math.max(0.0f, Math.min(1.0f, alpha))
        );
        return (outAlpha << 24) | (color & 0x00FFFFFF);
    }

    public static int mix(int first, int second, float progress) {
        float clamped = Math.max(0.0f, Math.min(1.0f, progress));
        int a = channel(first, second, clamped, 24);
        int r = channel(first, second, clamped, 16);
        int g = channel(first, second, clamped, 8);
        int b = channel(first, second, clamped, 0);
        return (a << 24) | (r << 16) | (g << 8) | b;
    }

    private static int channel(int first, int second, float progress, int shift) {
        int start = (first >>> shift) & 0xFF;
        int end = (second >>> shift) & 0xFF;
        return (int) Math.floor(start + (end - start) * progress);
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
