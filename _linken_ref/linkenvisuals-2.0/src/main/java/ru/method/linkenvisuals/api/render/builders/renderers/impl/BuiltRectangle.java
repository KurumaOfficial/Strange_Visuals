package ru.method.linkenvisuals.api.render.builders.renderers.impl;

import net.minecraft.client.gl.Defines;
import net.minecraft.client.gl.ShaderProgram;
import net.minecraft.client.gl.ShaderProgramKey;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.client.render.VertexFormat.DrawMode;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import org.joml.Matrix4f;

import com.mojang.blaze3d.systems.RenderSystem;

import ru.method.linkenvisuals.api.render.builders.states.QuadColorState;
import ru.method.linkenvisuals.api.render.builders.states.QuadRadiusState;
import ru.method.linkenvisuals.api.render.builders.states.SizeState;
import ru.method.linkenvisuals.api.render.providers.ResourceProvider;
import ru.method.linkenvisuals.api.render.builders.renderers.IRenderer;

public record BuiltRectangle(
        SizeState size,
        QuadRadiusState radius,
        QuadColorState color,
        float smoothness
    ) implements IRenderer {

    private static final ShaderProgramKey RECTANGLE_SHADER_KEY = new ShaderProgramKey(ResourceProvider.getShaderIdentifier("rectangle"), VertexFormats.POSITION_COLOR, Defines.EMPTY);

    @Override
    public void render(Matrix4f matrix, float x, float y, float z) {
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();

        float width = this.size.width(), height = this.size.height();

        ShaderProgram shader = RenderSystem.setShader(RECTANGLE_SHADER_KEY);
        if (shader == null) {
            // gl4es/Pojav: кастомный rectangle-шейдер не скомпилировался (setShader вернул null).
            // Фолбэк на ванильный POSITION_COLOR — без скругления/сглаживания, но без краша.
            RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
            BufferBuilder fb = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
            fb.vertex(matrix, x, y, z).color(this.color.color1());
            fb.vertex(matrix, x, y + height, z).color(this.color.color2());
            fb.vertex(matrix, x + width, y + height, z).color(this.color.color3());
            fb.vertex(matrix, x + width, y, z).color(this.color.color4());
            BufferRenderer.drawWithGlobalProgram(fb.end());
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
            return;
        }
        shader.getUniform("Size").set(width, height);
        shader.getUniform("Radius").set(this.radius.radius1(), this.radius.radius2(), this.radius.radius3(), this.radius.radius4());
        shader.getUniform("Smoothness").set(this.smoothness);

        BufferBuilder builder = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
        builder.vertex(matrix, x, y, z).color(this.color.color1());
        builder.vertex(matrix, x, y + height, z).color(this.color.color2());
        builder.vertex(matrix, x + width, y + height, z).color(this.color.color3());
        builder.vertex(matrix, x + width, y, z).color(this.color.color4());
        BufferRenderer.drawWithGlobalProgram(builder.end());
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    /**
     * Прямой рендер прямоугольника без кэша/аллокаций: тело идентично {@link #render}, но всё берётся из
     * параметров. render() всё равно ре-тесселирует каждый вызов, поэтому кэш давал нулевой выигрыш на GPU и
     * лишь плодил объекты (ключ, лямбда, BuiltRectangle + стейты) на каждый кадр анимированных элементов.
     */
    public static void renderDirect(Matrix4f matrix, float x, float y, float z, float width, float height,
                                    float r1, float r2, float r3, float r4, float smoothness,
                                    int c1, int c2, int c3, int c4) {
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();

        ShaderProgram shader = RenderSystem.setShader(RECTANGLE_SHADER_KEY);
        if (shader == null) {
            RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
            BufferBuilder fb = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
            fb.vertex(matrix, x, y, z).color(c1);
            fb.vertex(matrix, x, y + height, z).color(c2);
            fb.vertex(matrix, x + width, y + height, z).color(c3);
            fb.vertex(matrix, x + width, y, z).color(c4);
            BufferRenderer.drawWithGlobalProgram(fb.end());
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
            return;
        }
        shader.getUniform("Size").set(width, height);
        shader.getUniform("Radius").set(r1, r2, r3, r4);
        shader.getUniform("Smoothness").set(smoothness);

        BufferBuilder builder = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
        builder.vertex(matrix, x, y, z).color(c1);
        builder.vertex(matrix, x, y + height, z).color(c2);
        builder.vertex(matrix, x + width, y + height, z).color(c3);
        builder.vertex(matrix, x + width, y, z).color(c4);
        BufferRenderer.drawWithGlobalProgram(builder.end());
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }
}
