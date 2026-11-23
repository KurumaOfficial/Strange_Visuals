package ru.method.linkenvisuals.utils.render;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gl.Defines;
import net.minecraft.client.gl.GlUniform;
import net.minecraft.client.gl.ShaderProgram;
import net.minecraft.client.gl.ShaderProgramKey;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import ru.method.linkenvisuals.api.render.providers.ResourceProvider;

/**
 * Превью плаща «живой тканью»: видимая грань текстуры (UV 1..11 / 1..17) натягивается на карточку и
 * колышется бегущей складкой — сдвиг UV по горизонтали плюс светотень по наклону складки. Всё считает
 * шейдер, поэтому одна карточка = один draw call, и в сетке косметики их может быть сколько угодно.
 */
public final class CapePreviewRenderer {

    private static final ShaderProgramKey KEY = new ShaderProgramKey(
            ResourceProvider.getShaderIdentifier("cape_preview"),
            VertexFormats.POSITION_TEXTURE_COLOR,
            Defines.EMPTY
    );

    // Видимая грань плаща в нормированных координатах текстуры 64×32 (работает и для HD-версий).
    private static final float FACE_U0 = 1f / 64f, FACE_V0 = 1f / 32f;
    private static final float FACE_U1 = 11f / 64f, FACE_V1 = 17f / 32f;

    private CapePreviewRenderer() {
    }

    /**
     * @param amount 0 — плоская картинка, 1 — полная волна (можно гасить, например, для выключенных плащей)
     */
    public static void render(MatrixStack matrices, float x, float y, float width, float height,
                              float radius, Identifier texture, float alpha, float amount) {
        render(matrices, x, y, width, height, radius, texture, alpha, amount,
                FACE_U0, FACE_V0, FACE_U1, FACE_V1);
    }

    /** То же, но с явным UV-прямоугольником: для текстур, которые УЖЕ являются готовой гранью (0..1). */
    public static void render(MatrixStack matrices, float x, float y, float width, float height,
                              float radius, Identifier texture, float alpha, float amount,
                              float u0, float v0, float u1, float v1) {
        if (width <= 0f || height <= 0f || alpha <= 0f || texture == null) {
            return;
        }

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.disableDepthTest();

        ShaderProgram shader = RenderSystem.setShader(KEY);
        RenderSystem.setShaderTexture(0, texture);
        set(shader, "Size", width, height);
        set4(shader, "Radius", radius, radius, radius, radius);
        set(shader, "Smoothness", 1.0f);
        set4(shader, "UvRect", u0, v0, u1, v1);
        set(shader, "Time", (System.currentTimeMillis() % 100_000L) / 1000.0f);
        set(shader, "Amount", Math.max(0f, Math.min(1f, amount)));

        float a = Math.max(0f, Math.min(1f, alpha));
        MatrixStack.Entry entry = matrices.peek();
        BufferBuilder builder = RenderSystem.renderThreadTesselator()
                .begin(VertexFormat.DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
        // Порядок вершин обязан совпадать с rvertexcoord() в шейдере: (0,0) (0,1) (1,1) (1,0).
        builder.vertex(entry, x, y, 0f).texture(0f, 0f).color(1f, 1f, 1f, a);
        builder.vertex(entry, x, y + height, 0f).texture(0f, 1f).color(1f, 1f, 1f, a);
        builder.vertex(entry, x + width, y + height, 0f).texture(1f, 1f).color(1f, 1f, 1f, a);
        builder.vertex(entry, x + width, y, 0f).texture(1f, 0f).color(1f, 1f, 1f, a);
        BufferRenderer.drawWithGlobalProgram(builder.end());

        RenderSystem.enableCull();
        RenderSystem.enableDepthTest();
    }

    private static void set(ShaderProgram shader, String name, float value) {
        GlUniform uniform = shader.getUniform(name);
        if (uniform != null) {
            uniform.set(value);
        }
    }

    private static void set(ShaderProgram shader, String name, float x, float y) {
        GlUniform uniform = shader.getUniform(name);
        if (uniform != null) {
            uniform.set(x, y);
        }
    }

    private static void set4(ShaderProgram shader, String name, float x, float y, float z, float w) {
        GlUniform uniform = shader.getUniform(name);
        if (uniform != null) {
            uniform.set(x, y, z, w);
        }
    }
}
