package ru.method.linkenvisuals.utils.render;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Defines;
import net.minecraft.client.gl.GlUniform;
import net.minecraft.client.gl.ShaderProgram;
import net.minecraft.client.gl.ShaderProgramKey;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import ru.method.linkenvisuals.api.render.providers.ResourceProvider;

import java.awt.Color;

public final class CobwebUiShaderRenderer {
    private static final ShaderProgramKey COBWEB_SHADER_KEY = new ShaderProgramKey(
            ResourceProvider.getShaderIdentifier("block_overlay_cobweb"),
            VertexFormats.POSITION_TEXTURE_COLOR,
            Defines.EMPTY
    );

    private CobwebUiShaderRenderer() {}

    public static void render(MatrixStack matrices, float x, float y, float width, float height, Color color, float alpha) {
        if (width <= 0f || height <= 0f || alpha <= 0f) return;

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.disableDepthTest();
        RenderSystem.depthMask(false);

        ShaderProgram shader = RenderSystem.setShader(COBWEB_SHADER_KEY);
        MinecraftClient client = MinecraftClient.getInstance();
        int framebufferWidth = Math.max(1, client.getWindow().getFramebufferWidth());
        int framebufferHeight = Math.max(1, client.getWindow().getFramebufferHeight());
        float time = (System.currentTimeMillis() % 12_000L) / 1000.0f;
        float safeAlpha = Math.max(0f, Math.min(1f, alpha));

        set(shader, "time", time);
        set(shader, "screenSize", framebufferWidth, framebufferHeight);
        set(shader, "baseColor", color.getRed() / 255.0f, color.getGreen() / 255.0f, color.getBlue() / 255.0f, safeAlpha);
        set(shader, "alpha", safeAlpha);

        BufferBuilder builder = RenderSystem.renderThreadTesselator().begin(VertexFormat.DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
        MatrixStack.Entry entry = matrices.peek();
        builder.vertex(entry, x, y + height, 0f).texture(0f, 1f).color(1f, 1f, 1f, safeAlpha);
        builder.vertex(entry, x + width, y + height, 0f).texture(1f, 1f).color(1f, 1f, 1f, safeAlpha);
        builder.vertex(entry, x + width, y, 0f).texture(1f, 0f).color(1f, 1f, 1f, safeAlpha);
        builder.vertex(entry, x, y, 0f).texture(0f, 0f).color(1f, 1f, 1f, safeAlpha);
        BufferRenderer.drawWithGlobalProgram(builder.end());

        RenderSystem.depthMask(true);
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

    private static void set(ShaderProgram shader, String name, float x, float y, float z, float w) {
        GlUniform uniform = shader.getUniform(name);
        if (uniform != null) {
            uniform.set(x, y, z, w);
        }
    }
}
