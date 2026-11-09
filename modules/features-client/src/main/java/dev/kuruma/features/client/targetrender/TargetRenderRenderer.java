package dev.kuruma.features.client.targetrender;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.features.client.render.WorldGeometry;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Quaternionf;

import java.util.Objects;

/**
 * Soup-compatible TargetRender renderer.
 *
 * <p>Legacy and Ghosts use textured emissive billboards; Circle uses per-vertex colored lines.
 * All geometry is emitted into shared world batches and flushed once per frame.</p>
 */
final class TargetRenderRenderer {
    private static final int CIRCLE_SEGMENTS = 90;

    private final TargetRenderSettings settings;
    private final ThemeService theme;
    private final int[] palette = new int[4];
    private final Quaternionf spin = new Quaternionf();

    TargetRenderRenderer(TargetRenderSettings settings, ThemeService theme) {
        this.settings = Objects.requireNonNull(settings, "settings");
        this.theme = Objects.requireNonNull(theme, "theme");
    }

    void render(
        WorldRenderContext context,
        LivingEntity target,
        float animation,
        float red,
        float partialTick,
        float circleStep,
        double espAngle
    ) {
        Camera camera = context.gameRenderer().getMainCamera();
        PoseStack pose = context.matrices();
        MultiBufferSource consumers = context.consumers();
        int paletteSize = updatePalette();
        switch (settings.renderType()) {
            case LEGACY -> renderLegacy(
                pose,
                consumers,
                camera,
                target,
                animation,
                red,
                partialTick,
                paletteSize,
                espAngle
            );
            case CIRCLE -> renderCircle(
                pose,
                consumers,
                camera,
                target,
                animation,
                red,
                partialTick,
                circleStep,
                paletteSize
            );
            case GHOSTS -> renderGhosts(
                pose,
                consumers,
                camera,
                target,
                animation,
                red,
                partialTick,
                paletteSize
            );
        }
    }

    private void renderLegacy(
        PoseStack pose,
        MultiBufferSource consumers,
        Camera camera,
        LivingEntity target,
        float animation,
        float red,
        float partialTick,
        int paletteSize,
        double espAngle
    ) {
        Vec3 cameraPos = camera.position();
        Vec3 targetPos = settings.optimalAim()
            ? closestPoint(target.getBoundingBox(), cameraPos)
            : target.getPosition(partialTick).add(0.0, target.getBbHeight() / 2.0, 0.0);
        float size = (2.2f - animation) * settings.legacySize();
        float half = size / 2.0f;
        int[] colors = {
            tint(gradientColor(0, paletteSize), red, animation),
            tint(gradientColor(1, paletteSize), red, animation),
            tint(gradientColor(2, paletteSize), red, animation),
            tint(gradientColor(3, paletteSize), red, animation)
        };
        RenderType renderType = RenderTypes.entityTranslucentEmissive(
            settings.legacyTexture().texture()
        );
        VertexConsumer consumer = consumers.getBuffer(renderType);
        pose.pushPose();
        try {
            pose.translate(
                targetPos.x - cameraPos.x,
                targetPos.y - cameraPos.y,
                targetPos.z - cameraPos.z
            );
            pose.mulPose(camera.rotation());
            spin.rotationZ((float) Math.toRadians(
                settings.staticMode() ? -90.0 : espAngle
            ));
            pose.mulPose(spin);
            billboardQuad(consumer, pose.last(), -half, -half, half, half, colors);
        } finally {
            pose.popPose();
        }
        if (consumers instanceof MultiBufferSource.BufferSource bufferSource) {
            bufferSource.endBatch(renderType);
        }
    }

    private void renderCircle(
        PoseStack pose,
        MultiBufferSource consumers,
        Camera camera,
        LivingEntity target,
        float animation,
        float red,
        float partialTick,
        float circleStep,
        int paletteSize
    ) {
        Vec3 cameraPos = camera.position();
        Vec3 targetPos = target.getPosition(partialTick);
        float width = target.getBbWidth() * 0.9f;
        float height = target.getBbHeight();
        float yAnim = Math.abs(Mth.sin(circleStep)) * height;
        float yAnim2 = Math.abs(Mth.sin(circleStep - 0.45f)) * height;
        VertexConsumer consumer = consumers.getBuffer(RenderTypes.lines());
        pose.pushPose();
        try {
            pose.translate(-cameraPos.x, -cameraPos.y, -cameraPos.z);
            PoseStack.Pose entry = pose.last();
            for (int index = 0; index <= CIRCLE_SEGMENTS; index++) {
                double angle = Math.PI * 2.0 * index / CIRCLE_SEGMENTS;
                double nextAngle = Math.PI * 2.0 * (index + 1) / CIRCLE_SEGMENTS;
                double x = Math.cos(angle) * width;
                double z = Math.sin(angle) * width;
                double nextX = Math.cos(nextAngle) * width;
                double nextZ = Math.sin(nextAngle) * width;
                int color = circleColor(index, paletteSize, red);
                int bottomColor = multiplyAlpha(color, 0.6f * animation);
                int topColor = multiplyAlpha(color, 0.0f);
                line(
                    entry,
                    consumer,
                    targetPos.x + x, targetPos.y + yAnim, targetPos.z + z,
                    targetPos.x + x, targetPos.y + yAnim2, targetPos.z + z,
                    bottomColor,
                    topColor,
                    3.0f
                );
                line(
                    entry,
                    consumer,
                    targetPos.x + x, targetPos.y + yAnim, targetPos.z + z,
                    targetPos.x + nextX, targetPos.y + yAnim, targetPos.z + nextZ,
                    color, multiplyAlpha(color, animation),
                    3.0f
                );
            }
        } finally {
            pose.popPose();
        }
        if (consumers instanceof MultiBufferSource.BufferSource bufferSource) {
            bufferSource.endBatch(RenderTypes.lines());
        }
    }

    private void renderGhosts(
        PoseStack pose,
        MultiBufferSource consumers,
        Camera camera,
        LivingEntity target,
        float animation,
        float red,
        float partialTick,
        int paletteSize
    ) {
        Vec3 cameraPos = camera.position();
        Vec3 targetPos = target.getPosition(partialTick).subtract(cameraPos);
        float halfHeight = target.getBbHeight() / 2.0f + 0.1f;
        float width = target.getBbWidth();
        float speed = settings.speedMod();
        int ghosts = Math.max(1, Math.round(settings.ghostCount()));
        int baseLength = Math.max(1, Math.round(10.0f * settings.ghostLength()));
        int subdivisions = Math.max(1, Math.round(settings.ghostSubdivision()));
        double phaseStep = Math.toRadians(360.0 / ghosts);
        double time = target.tickCount + partialTick;
        TargetGhostTrajectory trajectory = settings.ghostTrajectory();
        float blendAlpha = settings.ghostBlend() == TargetGhostBlend.PLASMA ? 1.0f : 0.75f;
        RenderType renderType = RenderTypes.entityTranslucentEmissive(
            settings.ghostTexture().texture()
        );
        VertexConsumer consumer = consumers.getBuffer(renderType);

        for (int ghost = 0; ghost < ghosts; ghost++) {
            double phaseShift = phaseStep * ghost;
            double cosX = 0.0;
            double sinX = 0.0;
            double cosY = 0.0;
            double sinY = 0.0;
            double cosZ = 0.0;
            double sinZ = 0.0;
            if (trajectory == TargetGhostTrajectory.ATOMIC) {
                double angleX = phaseStep * ghost + time * 0.02;
                double angleY = phaseStep * ghost * 1.618 + time * 0.024;
                double angleZ = phaseStep * ghost * 2.618 + time * 0.016;
                cosX = Math.cos(angleX);
                sinX = Math.sin(angleX);
                cosY = Math.cos(angleY);
                sinY = Math.sin(angleY);
                cosZ = Math.cos(angleZ);
                sinZ = Math.sin(angleZ);
            }
            for (int step = 0; step < baseLength; step++) {
                for (int sub = 0; sub < subdivisions; sub++) {
                    float t = (float) sub / subdivisions;
                    float currentStep = step + t;
                    float ghostPosition = 1.0f - currentStep / baseLength;
                    Vec3 offset = ghostOffset(
                        trajectory,
                        ghost,
                        ghosts,
                        currentStep,
                        phaseShift,
                        phaseStep,
                        time,
                        speed,
                        width,
                        halfHeight,
                        cosX,
                        sinX,
                        cosY,
                        sinY,
                        cosZ,
                        sinZ
                    );
                    float trail = 1.0f - currentStep / baseLength;
                    int color = multiplyAlpha(
                        ghostColor(
                            ghostPosition,
                            paletteSize,
                            red
                        ),
                        trail * animation * blendAlpha
                    );
                    float baseScale = settings.ghostEndSize()
                        + (settings.ghostStartSize() - settings.ghostEndSize())
                        * ghostPosition;
                    float scale = baseScale * animation;
                    pose.pushPose();
                    try {
                        pose.translate(
                            targetPos.x + offset.x,
                            targetPos.y + offset.y,
                            targetPos.z + offset.z
                        );
                        pose.mulPose(camera.rotation());
                        pose.scale(scale, scale, scale);
                        billboardQuad(
                            consumer,
                            pose.last(),
                            -1.0f,
                            -1.0f,
                            1.0f,
                            1.0f,
                            new int[]{color, color, color, color}
                        );
                    } finally {
                        pose.popPose();
                    }
                }
            }
        }
        if (consumers instanceof MultiBufferSource.BufferSource bufferSource) {
            bufferSource.endBatch(renderType);
        }
    }

    @SuppressWarnings("ParameterNumber")
    private static Vec3 ghostOffset(
        TargetGhostTrajectory trajectory,
        int ghost,
        int ghosts,
        float currentStep,
        double phaseShift,
        double phaseStep,
        double time,
        float speed,
        float width,
        float halfHeight,
        double cosX,
        double sinX,
        double cosY,
        double sinY,
        double cosZ,
        double sinZ
    ) {
        if (trajectory == TargetGhostTrajectory.SPIRAL) {
            double radians = ((currentStep / 2.0 + time * speed) * 10.0
                + Math.toDegrees(phaseShift)) * Math.PI / 180.0;
            double sinQuad = Math.sin(
                (time * 2.5 * speed + currentStep * (ghost + halfHeight))
                    * 2.0 * Math.PI / 180.0
            ) / 2.0;
            return new Vec3(
                Math.cos(radians) * width * 1.6,
                halfHeight + sinQuad,
                Math.sin(radians) * width * 1.6
            );
        }
        if (trajectory == TargetGhostTrajectory.ATOMIC) {
            double radians = (time * speed + currentStep * 0.5) * 0.15 + phaseShift;
            double radius = width * 1.6;
            double baseX = Math.cos(radians * 2.0 + ghost) * radius;
            double baseY = Math.sin(radians * 2.0 + ghost) * radius;
            double tempY = baseY * cosX;
            double tempZ = baseY * sinX;
            double tempX = baseX * cosY + tempZ * sinY;
            tempZ = -baseX * sinY + tempZ * cosY;
            double finalX = tempX * cosZ - tempY * sinZ;
            tempY = tempX * sinZ + tempY * cosZ;
            return new Vec3(finalX, halfHeight + tempY, tempZ);
        }
        int orbit = ghost / 3;
        int perOrbit = (ghosts + 2) / 3;
        double orbitShift = orbit * Math.PI * 2.0 / Math.max(1, perOrbit);
        double radians = (time * speed + currentStep * 0.5) * 0.3 + orbitShift;
        double radius = width * 1.6 * 0.7;
        double s = Math.sin(radians) * radius;
        double c = Math.cos(radians) * radius;
        return switch (ghost % 3) {
            case 0 -> new Vec3(s, halfHeight + c, -c);
            case 1 -> new Vec3(-s, halfHeight + s, -c);
            default -> new Vec3(s, halfHeight - c, -c);
        };
    }

    private static Vec3 closestPoint(AABB box, Vec3 point) {
        return new Vec3(
            Mth.clamp(point.x, box.minX, box.maxX),
            Mth.clamp(point.y, box.minY, box.maxY),
            Mth.clamp(point.z, box.minZ, box.maxZ)
        );
    }

    private int gradientColor(int index, int paletteSize) {
        if (settings.colorMode() == TargetColorMode.CUSTOM) {
            return palette[index % paletteSize];
        }
        return theme.primaryClientColor();
    }

    private int circleColor(int index, int paletteSize, float red) {
        int color;
        if (settings.colorMode() == TargetColorMode.CUSTOM) {
            float degreesPerColor = 360.0f / paletteSize;
            float currentDegree = index * 360.0f / CIRCLE_SEGMENTS;
            int colorIndex = (int) (currentDegree / degreesPerColor) % paletteSize;
            int nextIndex = (colorIndex + 1) % paletteSize;
            float factor = currentDegree % degreesPerColor / degreesPerColor;
            color = mix(palette[colorIndex], palette[nextIndex], factor);
        } else {
            color = theme.primaryClientColor();
        }
        return WorldGeometry.lerpToRed(color, red);
    }

    private int ghostColor(float position, int paletteSize, float red) {
        int color;
        if (settings.colorMode() == TargetColorMode.CUSTOM) {
            float clamped = Math.max(0.0f, Math.min(1.0f, position));
            float scaled = clamped * (paletteSize - 1);
            int index = Math.min((int) Math.floor(scaled), paletteSize - 2);
            if (paletteSize == 1) {
                color = palette[0];
            } else {
                float local = scaled - index;
                color = mix(palette[index], palette[index + 1], local);
            }
        } else {
            color = theme.primaryClientColor();
        }
        return WorldGeometry.lerpToRed(color, red);
    }

    private static int tint(int color, float red, float animation) {
        return multiplyAlpha(WorldGeometry.lerpToRed(color, red), animation);
    }

    private int updatePalette() {
        MultiColor colors = settings.colors();
        int count = switch (settings.colorCount()) {
            case SOLO -> 1;
            case DUO -> 2;
            case TRIPLE -> 3;
            case QUARTET -> 4;
        };
        palette[0] = colors.color1();
        palette[1] = colors.color2();
        palette[2] = colors.color3();
        palette[3] = colors.color4();
        return count;
    }

    private static void billboardQuad(
        VertexConsumer consumer,
        PoseStack.Pose entry,
        float x1,
        float y1,
        float x2,
        float y2,
        int[] colors
    ) {
        vertex(consumer, entry, x1, y2, 0.0f, 0.0f, colors[0]);
        vertex(consumer, entry, x2, y2, 1.0f, 0.0f, colors[1]);
        vertex(consumer, entry, x2, y1, 1.0f, 1.0f, colors[2]);
        vertex(consumer, entry, x1, y1, 0.0f, 1.0f, colors[3]);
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

    private static void line(
        PoseStack.Pose entry,
        VertexConsumer consumer,
        double x1,
        double y1,
        double z1,
        double x2,
        double y2,
        double z2,
        int firstColor,
        int secondColor,
        float width
    ) {
        double dx = x2 - x1;
        double dy = y2 - y1;
        double dz = z2 - z1;
        double length = Math.sqrt(dx * dx + dy * dy + dz * dz);
        if (length < 1.0e-6) {
            return;
        }
        float nx = (float) (dx / length);
        float ny = (float) (dy / length);
        float nz = (float) (dz / length);
        consumer.addVertex(entry, (float) x1, (float) y1, (float) z1)
            .setColor(firstColor)
            .setNormal(entry, nx, ny, nz)
            .setLineWidth(width);
        consumer.addVertex(entry, (float) x2, (float) y2, (float) z2)
            .setColor(secondColor)
            .setNormal(entry, nx, ny, nz)
            .setLineWidth(width);
    }

    static int multiplyAlpha(int color, float factor) {
        int alpha = Math.round(
            ((color >>> 24) & 0xFF) * Math.max(0.0f, Math.min(1.0f, factor))
        );
        return (alpha << 24) | (color & 0x00FFFFFF);
    }

    static int mix(int first, int second, float progress) {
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
}
