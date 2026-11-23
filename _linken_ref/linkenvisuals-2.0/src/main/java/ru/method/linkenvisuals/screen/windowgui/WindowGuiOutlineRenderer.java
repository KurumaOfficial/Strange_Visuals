package ru.method.linkenvisuals.screen.windowgui;

import com.mojang.blaze3d.systems.RenderSystem;
import lombok.experimental.UtilityClass;
import net.minecraft.client.gl.Defines;
import net.minecraft.client.gl.ShaderProgram;
import net.minecraft.client.gl.ShaderProgramKey;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import org.joml.Matrix4f;
import ru.method.linkenvisuals.api.render.providers.ResourceProvider;

import java.awt.Color;

/**
 * Drainwalk {@code rounded_outline} shader — soft gradient stroke with vertical fade.
 */
@UtilityClass
public class WindowGuiOutlineRenderer {
    private static final ShaderProgramKey OUTLINE_KEY = new ShaderProgramKey(
            ResourceProvider.getShaderIdentifier("dw_rounded_outline"),
            VertexFormats.POSITION_COLOR,
            Defines.EMPTY
    );

    public void drawVerGradientOutline(MatrixStack stack, float x, float y, float width, float height,
                                       float round, float outlineWidth, Color top, Color bottom) {
        drawGradientOutline(stack, x, y, width, height, round, outlineWidth, top, top, bottom, bottom);
    }

    public void drawHorGradientOutline(MatrixStack stack, float x, float y, float width, float height,
                                       float round, float outlineWidth, Color left, Color right) {
        drawGradientOutline(stack, x, y, width, height, round, outlineWidth, left, right, right, left);
    }

    public void drawDiagonalGradientOutline(MatrixStack stack, float x, float y, float width, float height,
                                            float round, float outlineWidth, Color first, Color second) {
        Color corner = WindowGuiColors.lerp(first, second, 0.5f);
        drawGradientOutline(stack, x, y, width, height, round, outlineWidth, first, corner, second, corner);
    }

    public void drawSolidOutline(MatrixStack stack, float x, float y, float width, float height,
                                 float round, float outlineWidth, Color color) {
        drawGradientOutline(stack, x, y, width, height, round, outlineWidth, color, color, color, color);
    }

    private static Color fadeAlpha(Color c, float fade) {
        if (c == null) return null;
        return new Color(c.getRed(), c.getGreen(), c.getBlue(),
                Math.max(0, Math.min(255, Math.round(c.getAlpha() * fade))));
    }

    private void drawGradientOutline(MatrixStack stack, float x, float y, float width, float height,
                                     float round, float outlineWidth,
                                     Color color1, Color color2, Color color3, Color color4) {
        if (width <= 0f || height <= 0f || outlineWidth <= 0f) return;

        // Прозрачность/анимация Link GUI: гасим обводки вместе со всем GUI (иначе при низкой прозрачности
        // яркие контуры карточек/панелей «выпирают»). Вне Link-рендера fade = 1 (без эффекта).
        float fade = ru.method.linkenvisuals.utils.render.LinkGuiRenderContext.getFadeMultiplier();
        if (fade < 0.999f) {
            color1 = fadeAlpha(color1, fade);
            color2 = fadeAlpha(color2, fade);
            color3 = fadeAlpha(color3, fade);
            color4 = fadeAlpha(color4, fade);
        }

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();

        Matrix4f matrix = stack.peek().getPositionMatrix();
        ShaderProgram shader = RenderSystem.setShader(OUTLINE_KEY);
        shader.getUniform("Size").set(width, height);
        shader.getUniform("Round").set(round, round, round, round);
        shader.getUniform("OutlineWidth").set(outlineWidth);
        shader.getUniform("Color1").set(toRgba(color1, RGBA1));
        shader.getUniform("Color2").set(toRgba(color2, RGBA2));
        shader.getUniform("Color3").set(toRgba(color3, RGBA3));
        shader.getUniform("Color4").set(toRgba(color4, RGBA4));

        BufferBuilder builder = RenderSystem.renderThreadTesselator()
                .begin(VertexFormat.DrawMode.QUADS, VertexFormats.POSITION_COLOR);
        builder.vertex(matrix, x, y, 0f).color(0xFFFFFFFF);
        builder.vertex(matrix, x, y + height, 0f).color(0xFFFFFFFF);
        builder.vertex(matrix, x + width, y + height, 0f).color(0xFFFFFFFF);
        builder.vertex(matrix, x + width, y, 0f).color(0xFFFFFFFF);
        BufferRenderer.drawWithGlobalProgram(builder.end());

        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    // Переиспользуемые буферы юниформ (рендер-поток один): раньше 4 new float[4] на КАЖДУЮ обводку,
    // а их 60-100 за кадр открытого GUI — сотни лишних аллокаций в секунду.
    private static final float[] RGBA1 = new float[4];
    private static final float[] RGBA2 = new float[4];
    private static final float[] RGBA3 = new float[4];
    private static final float[] RGBA4 = new float[4];

    private float[] toRgba(Color color, float[] out) {
        out[0] = color.getRed() / 255f;
        out[1] = color.getGreen() / 255f;
        out[2] = color.getBlue() / 255f;
        out[3] = color.getAlpha() / 255f;
        return out;
    }
}
