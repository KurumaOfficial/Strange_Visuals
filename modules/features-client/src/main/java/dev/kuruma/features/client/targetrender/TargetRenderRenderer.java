package dev.kuruma.features.client.targetrender;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.features.client.render.WorldBillboard;
import dev.kuruma.features.client.render.WorldGeometry;
import dev.kuruma.render.KurumaRenderTypes;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.client.Camera;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Quaternionf;
import org.joml.Vector3f;

import java.util.Objects;

/**
 * Soup-compatible TargetRender renderer.
 *
 * <p>Legacy and Ghosts use textured emissive billboards; Circle uses per-vertex colored lines.
 * All geometry is emitted into shared world batches and flushed once per frame.</p>
 */
final class TargetRenderRenderer {
    private static final int CIRCLE_SEGMENTS = 90;

    private final ThemeService theme;
    private TargetRenderStyle style;
    private final int[] palette = new int[4];
    private final Quaternionf spin = new Quaternionf();
    private final Vector3f ghostOffset = new Vector3f();

    TargetRenderRenderer(ThemeService theme) {
        this.theme = Objects.requireNonNull(theme, "theme");
    }

    void render(
        WorldRenderContext context,
        LocalPlayer player,
        LivingEntity target,
        float animation,
        float red,
        float partialTick,
        float circleStep,
        double espAngle,
        long nowMs,
        TargetRenderStyle style
    ) {
        this.style = style;
        Camera camera = context.gameRenderer().getMainCamera();
        PoseStack pose = context.matrices();
        MultiBufferSource consumers = context.consumers();
        int paletteSize = updatePalette();
        Vec3 aimOrigin = player.getEyePosition(partialTick);
        double ghostTime = player.tickCount - 1.0 + partialTick;
        boolean targetVisible = !target.isInvisibleTo(player);
        switch (style.renderType()) {
            case LEGACY -> renderLegacy(
                pose,
                consumers,
                camera,
                target,
                animation,
                red,
                partialTick,
                paletteSize,
                espAngle,
                aimOrigin,
                nowMs,
                targetVisible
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
                paletteSize,
                ghostTime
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
        double espAngle,
        Vec3 aimOrigin,
        long nowMs,
        boolean targetVisible
    ) {
        Vec3 cameraPos = camera.position();
        Vec3 targetPos = style.optimalAim()
            ? closestPoint(target.getBoundingBox(), aimOrigin)
            : target.getPosition(partialTick).add(0.0, target.getBbHeight() / 2.0, 0.0);
        float size = (2.2f - animation) * style.legacySize();
        int[] colors = {
            tint(legacyColor(22, paletteSize, nowMs), red, animation),
            tint(legacyColor(0, paletteSize, nowMs), red, animation),
            tint(legacyColor(45, paletteSize, nowMs), red, animation),
            tint(legacyColor(67, paletteSize, nowMs), red, animation)
        };
        RenderType renderType = targetVisible
            ? KurumaRenderTypes.additiveOverlayTextured(style.legacyTexture().texture())
            : KurumaRenderTypes.additiveTextured(style.legacyTexture().texture());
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
                style.staticMode() ? -90.0 : espAngle
            ));
            pose.mulPose(spin);
            WorldBillboard.cameraFacing(
                pose,
                consumer,
                size,
                colors[0],
                colors[1],
                colors[2],
                colors[3]
            );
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
        float yAnim = absSinAnimation(circleStep) * height;
        float yAnim2 = absSinAnimation(circleStep - 0.45f) * height;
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
                int ringColor = multiplyAlpha(color, animation);
                line(
                    entry,
                    consumer,
                    targetPos.x + x, targetPos.y + yAnim, targetPos.z + z,
                    targetPos.x + x, targetPos.y + yAnim2, targetPos.z + z,
                    multiplyAlpha(color, 0.6f * animation),
                    multiplyAlpha(color, 0.0f),
                    3.0f
                );
                line(
                    entry,
                    consumer,
                    targetPos.x + x, targetPos.y + yAnim, targetPos.z + z,
                    targetPos.x + nextX, targetPos.y + yAnim, targetPos.z + nextZ,
                    ringColor,
                    ringColor,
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
        int paletteSize,
        double time
    ) {
        Vec3 cameraPos = camera.position();
        Vec3 targetPos = target.getPosition(partialTick).subtract(cameraPos);
        float halfHeight = target.getBbHeight() / 2.0f + 0.1f;
        float width = target.getBbWidth();
        float speed = style.speedMod();
        int ghosts = Math.max(1, Math.round(style.ghostCount()));
        int baseLength = Math.max(1, Math.round(10.0f * style.ghostLength()));
        int subdivisions = Math.max(1, Math.round(style.ghostSubdivision()));
        TargetGhostOrbit orbit = new TargetGhostOrbit(
            style.ghostTrajectory(),
            ghosts,
            baseLength,
            width,
            style.ghostRadiusModifier(),
            halfHeight,
            speed,
            time
        );
        RenderType renderType = style.ghostBlend() == TargetGhostBlend.PLASMA
            ? KurumaRenderTypes.additiveTextured(style.ghostTexture().texture())
            : KurumaRenderTypes.smokeTextured(style.ghostTexture().texture());
        VertexConsumer consumer = consumers.getBuffer(renderType);

        for (int ghost = 0; ghost < ghosts; ghost++) {
            double phaseShift = orbit.phaseShift(ghost);
            TargetGhostOrbit.AtomicTrig trig = orbit.atomicTrig(ghost);
            for (int step = 0; step < baseLength; step++) {
                for (int sub = 0; sub < subdivisions; sub++) {
                    float t = (float) sub / subdivisions;
                    float currentStep = step + t;
                    float ghostPosition = 1.0f - currentStep / baseLength;
                    orbit.offset(ghost, currentStep, phaseShift, trig, ghostOffset);
                    float trail = 1.0f - currentStep / baseLength;
                    int color = multiplyAlpha(
                        ghostColor(
                            ghostPosition,
                            paletteSize,
                            red
                        ),
                        trail * animation
                    );
                    float baseScale = style.ghostEndSize()
                        + (style.ghostStartSize() - style.ghostEndSize())
                        * ghostPosition;
                    float scale = baseScale * animation;
                    pose.pushPose();
                    try {
                        pose.translate(
                            targetPos.x + ghostOffset.x,
                            targetPos.y + ghostOffset.y,
                            targetPos.z + ghostOffset.z
                        );
                        pose.mulPose(camera.rotation());
                        pose.scale(scale, scale, scale);
                        WorldBillboard.cameraFacing(
                            pose,
                            consumer,
                            1.0f,
                            color,
                            color,
                            color,
                            color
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

    private static Vec3 closestPoint(AABB box, Vec3 point) {
        return new Vec3(
            Mth.clamp(point.x, box.minX, box.maxX),
            Mth.clamp(point.y, box.minY, box.maxY),
            Mth.clamp(point.z, box.minZ, box.maxZ)
        );
    }

    private int legacyColor(int index, int paletteSize, long nowMs) {
        if (style.colorMode() == TargetColorMode.CUSTOM) {
            return palette[index % paletteSize];
        }
        return legacyGradient(theme.primaryClientColor(), index, nowMs);
    }

    /**
     * Soup's animated brighter/darker accent shade for the Legacy corners.
     *
     * <p>Soup calls {@code ColorUtil.fade(index * 4)} for Sync mode: the primary client color is
     * converted to a brighter and a darker Java {@code Color}, then interpolated by a
     * {@code (now / 8 + index * 4) mod 360} triangle wave folded at 180 degrees.</p>
     *
     * @param color primary client color
     * @param index Soup corner index (22, 0, 45 or 67)
     * @param nowMs current time
     * @return interpolated corner color
     */
    static int legacyGradient(int color, int index, long nowMs) {
        int angle = (int) ((nowMs / 8L + index * 4L) % 360L);
        if (angle >= 180) {
            angle = 360 - angle;
        }
        return mix(brighten(color), darken(color), angle / 180.0f);
    }

    static int brighten(int color) {
        return scaleRgb(color, 1.0f / 0.7f, 255);
    }

    static int darken(int color) {
        return scaleRgb(color, 0.7f, 255);
    }

    private static int scaleRgb(int color, float factor, int limit) {
        int alpha = color >>> 24;
        int red = Math.min(limit, (int) (((color >> 16) & 0xFF) * factor));
        int green = Math.min(limit, (int) (((color >> 8) & 0xFF) * factor));
        int blue = Math.min(limit, (int) ((color & 0xFF) * factor));
        return (alpha << 24) | (red << 16) | (green << 8) | blue;
    }

    static float absSinAnimation(double input) {
        return (float) (Math.abs(1.0 + Math.sin(input)) / 2.0);
    }

    private int circleColor(int index, int paletteSize, float red) {
        int color;
        if (style.colorMode() == TargetColorMode.CUSTOM) {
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
        if (style.colorMode() == TargetColorMode.CUSTOM) {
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
        MultiColor colors = style.colors();
        int count = switch (style.colorCount()) {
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
