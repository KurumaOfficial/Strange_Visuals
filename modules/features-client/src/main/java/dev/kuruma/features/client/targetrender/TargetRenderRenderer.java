package dev.kuruma.features.client.targetrender;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.render.PaletteColor;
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
    private static final double[] CIRCLE_COS = new double[CIRCLE_SEGMENTS + 1];
    private static final double[] CIRCLE_SIN = new double[CIRCLE_SEGMENTS + 1];

    static {
        for (int index = 0; index <= CIRCLE_SEGMENTS; index++) {
            double angle = Math.PI * 2.0 * index / CIRCLE_SEGMENTS;
            CIRCLE_COS[index] = Math.cos(angle);
            CIRCLE_SIN[index] = Math.sin(angle);
        }
    }

    private final ThemeService theme;
    private TargetRenderStyle style;
    private final int[] palette = new int[4];
    private final int[] legacyColors = new int[4];
    private final int[] circleColors = new int[CIRCLE_SEGMENTS + 1];
    private final Quaternionf spin = new Quaternionf();
    private final Vector3f ghostOffset = new Vector3f();
    private final GhostBillboard ghostBillboard = new GhostBillboard();
    private final TargetGhostOrbit ghostOrbit = new TargetGhostOrbit();
    private final TargetGhostOrbit.AtomicTrig ghostTrig = new TargetGhostOrbit.AtomicTrig();
    private final GhostMeshWriter ghostMeshWriter = new GhostMeshWriter();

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
                player,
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
                paletteSize,
                nowMs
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
                ghostTime,
                nowMs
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
        LocalPlayer player,
        long nowMs,
        boolean targetVisible
    ) {
        Vec3 cameraPos = camera.position();
        double targetX;
        double targetY;
        double targetZ;
        if (style.optimalAim()) {
            Vec3 aimOrigin = player.getEyePosition(partialTick);
            AABB box = target.getBoundingBox();
            targetX = Mth.clamp(aimOrigin.x, box.minX, box.maxX);
            targetY = Mth.clamp(aimOrigin.y, box.minY, box.maxY);
            targetZ = Mth.clamp(aimOrigin.z, box.minZ, box.maxZ);
        } else {
            targetX = Mth.lerp(partialTick, target.xo, target.getX());
            targetY = Mth.lerp(partialTick, target.yo, target.getY())
                + target.getBbHeight() / 2.0;
            targetZ = Mth.lerp(partialTick, target.zo, target.getZ());
        }
        float size = (2.2f - animation) * style.legacySize();
        legacyColors[0] = tint(legacyColor(22, paletteSize, nowMs), red, animation);
        legacyColors[1] = tint(legacyColor(0, paletteSize, nowMs), red, animation);
        legacyColors[2] = tint(legacyColor(45, paletteSize, nowMs), red, animation);
        legacyColors[3] = tint(legacyColor(67, paletteSize, nowMs), red, animation);
        RenderType renderType = targetVisible
            ? KurumaRenderTypes.additiveOverlayTextured(style.legacyTexture().texture())
            : KurumaRenderTypes.additiveTextured(style.legacyTexture().texture());
        VertexConsumer consumer = consumers.getBuffer(renderType);
        pose.pushPose();
        try {
            pose.translate(
                targetX - cameraPos.x,
                targetY - cameraPos.y,
                targetZ - cameraPos.z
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
                legacyColors[0],
                legacyColors[1],
                legacyColors[2],
                legacyColors[3]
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
        int paletteSize,
        long nowMs
    ) {
        Vec3 cameraPos = camera.position();
        double targetX = Mth.lerp(partialTick, target.xo, target.getX());
        double targetY = Mth.lerp(partialTick, target.yo, target.getY());
        double targetZ = Mth.lerp(partialTick, target.zo, target.getZ());
        float width = target.getBbWidth() * 0.9f;
        float height = target.getBbHeight();
        float yAnim = absSinAnimation(circleStep) * height;
        float yAnim2 = absSinAnimation(circleStep - 0.45f) * height;
        for (int index = 0; index <= CIRCLE_SEGMENTS; index++) {
            circleColors[index] = circleColor(index, paletteSize, red, nowMs);
        }
        RenderType bandType = KurumaRenderTypes.targetCircleBand();
        pose.pushPose();
        try {
            pose.translate(-cameraPos.x, -cameraPos.y, -cameraPos.z);
            PoseStack.Pose entry = pose.last();
            VertexConsumer band = consumers.getBuffer(bandType);
            for (int index = 0; index <= CIRCLE_SEGMENTS; index++) {
                int nextIndex = nextCircleIndex(index);
                if (nextIndex == index) {
                    continue;
                }
                double x = CIRCLE_COS[index] * width;
                double z = CIRCLE_SIN[index] * width;
                double nextX = CIRCLE_COS[nextIndex] * width;
                double nextZ = CIRCLE_SIN[nextIndex] * width;
                int color = circleColors[index];
                int bandTop = PaletteColor.multiplyAlpha(color, 0.6f * animation);
                int bandBottom = color & 0x00FFFFFF;
                band.addVertex(entry, (float) (targetX + x), (float) (targetY + yAnim), (float) (targetZ + z))
                    .setColor(bandTop);
                band.addVertex(entry, (float) (targetX + x), (float) (targetY + yAnim2), (float) (targetZ + z))
                    .setColor(bandBottom);
                band.addVertex(entry, (float) (targetX + nextX), (float) (targetY + yAnim2), (float) (targetZ + nextZ))
                    .setColor(bandBottom);
                band.addVertex(entry, (float) (targetX + nextX), (float) (targetY + yAnim), (float) (targetZ + nextZ))
                    .setColor(bandTop);
            }
            if (consumers instanceof MultiBufferSource.BufferSource bufferSource) {
                bufferSource.endBatch(bandType);
            }
            VertexConsumer lineConsumer = consumers.getBuffer(RenderTypes.lines());
            for (int index = 0; index <= CIRCLE_SEGMENTS; index++) {
                int nextIndex = nextCircleIndex(index);
                if (nextIndex == index) {
                    continue;
                }
                double x = CIRCLE_COS[index] * width;
                double z = CIRCLE_SIN[index] * width;
                double nextX = CIRCLE_COS[nextIndex] * width;
                double nextZ = CIRCLE_SIN[nextIndex] * width;
                int ringColor = PaletteColor.multiplyAlpha(circleColors[index], animation);
                line(
                    entry,
                    lineConsumer,
                    targetX + x, targetY + yAnim, targetZ + z,
                    targetX + nextX, targetY + yAnim, targetZ + nextZ,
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
        double time,
        long nowMs
    ) {
        Vec3 cameraPos = camera.position();
        boolean raw = TargetRenderFeature.rawGhostsEnabled()
            && WorldGeometry.isIdentity(pose.last());
        if (raw) {
            ghostBillboard.prepare(camera.rotation());
        }
        double targetX = Mth.lerp(partialTick, target.xo, target.getX()) - cameraPos.x;
        double targetY = Mth.lerp(partialTick, target.yo, target.getY()) - cameraPos.y;
        double targetZ = Mth.lerp(partialTick, target.zo, target.getZ()) - cameraPos.z;
        float halfHeight = target.getBbHeight() / 2.0f + 0.1f;
        float width = target.getBbWidth();
        float speed = style.speedMod();
        int ghosts = Math.max(1, Math.round(style.ghostCount()));
        int baseLength = Math.max(1, Math.round(10.0f * style.ghostLength()));
        int subdivisions = Math.max(1, Math.round(style.ghostSubdivision()));
        ghostOrbit.reset(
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
        int ghostVertices = Math.multiplyExact(
            Math.multiplyExact(ghosts, baseLength),
            Math.multiplyExact(subdivisions, 4)
        );
        // Keep the vanilla BufferBuilder for any path that needs sorting, a non-identity pose or
        // a different vertex format; the direct writer is byte-identical for this exact case.
        boolean direct = raw
            && TargetRenderFeature.directGhostMeshEnabled()
            && consumers instanceof MultiBufferSource.BufferSource
            && !renderType.sortOnUpload()
            && ghostMeshWriter.begin(renderType.format(), renderType.mode(), ghostVertices);
        VertexConsumer consumer = direct ? null : consumers.getBuffer(renderType);

        for (int ghost = 0; ghost < ghosts; ghost++) {
            double phaseShift = ghostOrbit.phaseShift(ghost);
            TargetGhostOrbit.AtomicTrig trig = ghostOrbit.atomicTrig(ghost, ghostTrig);
            for (int step = 0; step < baseLength; step++) {
                for (int sub = 0; sub < subdivisions; sub++) {
                    float t = (float) sub / subdivisions;
                    float currentStep = step + t;
                    float ghostPosition = 1.0f - currentStep / baseLength;
                    ghostOrbit.offset(ghost, currentStep, phaseShift, trig, ghostOffset);
                    float trail = 1.0f - currentStep / baseLength;
                    int color = PaletteColor.multiplyAlpha(
                        ghostColor(
                            ghostPosition,
                            paletteSize,
                            red,
                            nowMs
                        ),
                        trail * animation
                    );
                    float baseScale = style.ghostEndSize()
                        + (style.ghostStartSize() - style.ghostEndSize())
                        * ghostPosition;
                    float scale = baseScale * animation;
                    float ghostX = (float) (targetX + ghostOffset.x);
                    float ghostY = (float) (targetY + ghostOffset.y);
                    float ghostZ = (float) (targetZ + ghostOffset.z);
                    if (raw) {
                        if (direct) {
                            ghostBillboard.emit(
                                ghostMeshWriter,
                                ghostX,
                                ghostY,
                                ghostZ,
                                scale,
                                color
                            );
                        } else {
                            ghostBillboard.emit(consumer, ghostX, ghostY, ghostZ, scale, color);
                        }
                    } else {
                        pose.pushPose();
                        try {
                            pose.translate(ghostX, ghostY, ghostZ);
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
        }
        if (direct) {
            ghostMeshWriter.draw(renderType);
        } else if (consumers instanceof MultiBufferSource.BufferSource bufferSource) {
            bufferSource.endBatch(renderType);
        }
    }

    /**
     * Releases the direct ghost writer after a disable/reload cycle.
     */
    void close() {
        ghostMeshWriter.close();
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
        return PaletteColor.fade(color, index * 4, nowMs);
    }

    static float absSinAnimation(double input) {
        return (float) (Math.abs(1.0 + Math.sin(input)) / 2.0);
    }

    /**
     * Returns the ring vertex that closes the segment starting at {@code index}.
     *
     * <p>Soup clamps {@code cosSin(i + 1, size)} to {@code size}; the last ring segment is therefore
     * zero-length and only the vertical wave line is emitted at the closing vertex.</p>
     *
     * @param index ring vertex index in {@code [0, CIRCLE_SEGMENTS]}
     * @return next vertex index, clamped at the closing vertex
     */
    static int nextCircleIndex(int index) {
        return index >= CIRCLE_SEGMENTS ? CIRCLE_SEGMENTS : index + 1;
    }

    private int circleColor(int index, int paletteSize, float red, long nowMs) {
        int color;
        if (style.colorMode() == TargetColorMode.CUSTOM) {
            float degreesPerColor = 360.0f / paletteSize;
            float currentDegree = index * 360.0f / CIRCLE_SEGMENTS;
            int colorIndex = (int) (currentDegree / degreesPerColor) % paletteSize;
            int nextIndex = (colorIndex + 1) % paletteSize;
            float factor = currentDegree % degreesPerColor / degreesPerColor;
            color = PaletteColor.mix(palette[colorIndex], palette[nextIndex], factor);
        } else {
            color = legacyGradient(theme.primaryClientColor(), index, nowMs);
        }
        return WorldGeometry.lerpToRed(color, red);
    }

    private int ghostColor(float position, int paletteSize, float red, long nowMs) {
        int color;
        if (style.colorMode() == TargetColorMode.CUSTOM) {
            float clamped = Math.max(0.0f, Math.min(1.0f, position));
            float scaled = clamped * (paletteSize - 1);
            int index = Math.min((int) Math.floor(scaled), paletteSize - 2);
            if (paletteSize == 1) {
                color = palette[0];
            } else {
                float local = scaled - index;
                color = PaletteColor.mix(palette[index], palette[index + 1], local);
            }
        } else {
            color = PaletteColor.fade(
                theme.primaryClientColor(),
                (int) (position * 180.0f),
                nowMs
            );
        }
        return WorldGeometry.lerpToRed(color, red);
    }

    private static int tint(int color, float red, float animation) {
        return PaletteColor.multiplyAlpha(WorldGeometry.lerpToRed(color, red), animation);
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

}
