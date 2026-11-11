package dev.kuruma.features.client.jumpcircles;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.render.PaletteColor;
import dev.kuruma.features.client.render.WorldBillboard;
import dev.kuruma.render.KurumaRenderTypes;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.world.phys.Vec3;
import org.joml.Quaternionf;

import java.util.List;
import java.util.Objects;

/**
 * Soup-compatible jump-circle renderer.
 *
 * <p>Soup applies camera rotation, translation and {@code X90} to a matrix stack that is already
 * camera-relative. Composing {@code X90} with the camera pitch leaves Soup's quad slightly tilted
 * toward the viewer, whereas the 1.21.11 world stack arrives camera-relative and unrotated. Kuruma
 * therefore draws a true XZ ground decal through {@link WorldBillboard#groundPlane} instead of
 * rebuilding a synthetic camera transform: the intentional deviation keeps the ring flat on the
 * block surface. The default pink ring measures {@code 87 px} wide in the golden against Soup's
 * {@code 86 px}; Soup's larger measured height is that camera tilt, not a larger radius.</p>
 */
final class JumpCirclesRenderer {
    private final JumpCirclesSettings settings;
    private final ThemeService theme;
    private final int[] palette = new int[4];
    private final Quaternionf spinRotation = new Quaternionf();

    JumpCirclesRenderer(JumpCirclesSettings settings, ThemeService theme) {
        this.settings = Objects.requireNonNull(settings, "settings");
        this.theme = Objects.requireNonNull(theme, "theme");
    }

    void render(WorldRenderContext context, List<JumpCircle> circles, long nowMs) {
        if (circles.isEmpty()) {
            return;
        }
        Camera camera = context.gameRenderer().getMainCamera();
        Vec3 cameraPos = camera.position();
        PoseStack pose = context.matrices();
        MultiBufferSource consumers = context.consumers();
        RenderType renderType = KurumaRenderTypes.additiveTextured(
            settings.circleTexture().texture()
        );
        VertexConsumer consumer = consumers.getBuffer(renderType);
        int paletteSize = updatePalette();
        boolean vertexColors = settings.colorMode() == JumpCircleColorMode.CUSTOM
            && settings.colorAnimation() == JumpCircleColorAnimation.VERTEX;
        int syncColor = theme.primaryClientColor();
        JumpCircleAnimationType animationType = settings.animationType();

        for (int i = 0; i < circles.size(); i++) {
            JumpCircle circle = circles.get(i);
            double elapsed = circle.elapsedSeconds(nowMs);
            double value = circle.animation().value(elapsed);
            float alpha = animationAlpha(animationType, value);
            float scale = animationScale(animationType, settings.circleScale(), value);
            float size = 2.0f * scale;
            int color0 = circleColor(0, vertexColors, paletteSize, nowMs, alpha, syncColor);
            int color1 = circleColor(1, vertexColors, paletteSize, nowMs, alpha, syncColor);
            int color2 = circleColor(2, vertexColors, paletteSize, nowMs, alpha, syncColor);
            int color3 = circleColor(3, vertexColors, paletteSize, nowMs, alpha, syncColor);

            pose.pushPose();
            try {
                pose.translate(
                    circle.pos().x - cameraPos.x,
                    circle.pos().y - cameraPos.y + 0.01f,
                    circle.pos().z - cameraPos.z
                );
                spinRotation.rotationY((float) Math.toRadians(circle.rotationAngle()));
                pose.mulPose(spinRotation);
                WorldBillboard.groundPlane(
                    pose,
                    consumer,
                    size,
                    color0,
                    color1,
                    color2,
                    color3
                );
            } finally {
                pose.popPose();
            }
        }
        if (consumers instanceof MultiBufferSource.BufferSource bufferSource) {
            bufferSource.endBatch(renderType);
        }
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

    private int circleColor(
        int vertexIndex,
        boolean vertexColors,
        int paletteSize,
        long nowMs,
        float alpha,
        int syncColor
    ) {
        if (settings.colorMode() == JumpCircleColorMode.SYNC) {
            return PaletteColor.multiplyAlpha(syncColor, alpha);
        }
        if (!vertexColors) {
            return PaletteColor.wave(palette, paletteSize, nowMs, alpha, 0);
        }
        return PaletteColor.vertex(palette, paletteSize, vertexIndex * 90, nowMs, alpha);
    }

    static float animationAlpha(JumpCircleAnimationType type, double value) {
        return type.fade() ? clamp(value) : 1.0f;
    }

    static float animationScale(
        JumpCircleAnimationType type,
        float base,
        double value
    ) {
        return type.scale() ? base * clamp(value) : base;
    }

    private static float clamp(double value) {
        return (float) Math.max(0.0, Math.min(1.0, value));
    }
}
