package ru.method.linkenvisuals.utils.render;

import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;

import com.mojang.blaze3d.systems.RenderSystem;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Defines;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.ShaderProgram;
import net.minecraft.client.gl.ShaderProgramKey;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.VertexFormat.DrawMode;
import net.minecraft.client.render.VertexFormats;

import ru.method.linkenvisuals.api.render.providers.ResourceProvider;
import ru.method.linkenvisuals.utils.debug.RenderProfiler;

/**
 * Separable 5-tap Gaussian blur (1 texel step) applied once per reflection capture.
 */
public final class LiquidGlassCaptureBlur {
    private static final ShaderProgramKey CAPTURE_BLUR_SHADER_KEY = new ShaderProgramKey(
            ResourceProvider.getShaderIdentifier("captureblur"),
            VertexFormats.POSITION_TEXTURE,
            Defines.EMPTY
    );

    private static volatile SimpleFramebuffer pingPong;

    private LiquidGlassCaptureBlur() {
    }

    public static void apply(SimpleFramebuffer target, float blurRadiusPixels) {
        RenderSystem.assertOnRenderThread();
        if (target == null || blurRadiusPixels < 0.5f) {
            return;
        }

        int width = target.textureWidth;
        int height = target.textureHeight;
        if (width <= 0 || height <= 0) {
            return;
        }

        int[] previousViewport = new int[4];
        GL11.glGetIntegerv(GL11.GL_VIEWPORT, previousViewport);
        Framebuffer previousDraw = MinecraftClient.getInstance().getFramebuffer();

        boolean wasBlendEnabled = GL11.glIsEnabled(GL11.GL_BLEND);
        boolean wasDepthEnabled = GL11.glIsEnabled(GL11.GL_DEPTH_TEST);

        try {
            SimpleFramebuffer scratch = ensurePingPong(width, height);
            int iterations = Math.max(2, Math.min(4, Math.round(blurRadiusPixels / 2.5f)));
            RenderProfiler.incrementCounter("glass.blurPasses", iterations * 2);
            for (int i = 0; i < iterations; i++) {
                blurPass(target, scratch, width, height, 1.0f, 0.0f);
                blurPass(scratch, target, width, height, 0.0f, 1.0f);
            }
        } finally {
            if (previousDraw != null) {
                previousDraw.beginWrite(false);
            }
            GL11.glViewport(previousViewport[0], previousViewport[1], previousViewport[2], previousViewport[3]);
            if (wasDepthEnabled) {
                RenderSystem.enableDepthTest();
            }
            if (wasBlendEnabled) {
                RenderSystem.enableBlend();
            }
        }
    }

    public static void release() {
        SimpleFramebuffer current = pingPong;
        if (current != null) {
            current.delete();
            pingPong = null;
        }
    }

    private static void blurPass(
            Framebuffer read,
            Framebuffer write,
            int width,
            int height,
            float directionX,
            float directionY
    ) {
        write.beginWrite(false);
        RenderSystem.viewport(0, 0, width, height);
        RenderSystem.disableBlend();
        RenderSystem.disableDepthTest();
        RenderSystem.setShaderTexture(0, read.getColorAttachment());

        ShaderProgram shader = RenderSystem.setShader(CAPTURE_BLUR_SHADER_KEY);
        shader.getUniform("TexelSize").set(1.0f / width, 1.0f / height);
        shader.getUniform("Direction").set(directionX, directionY);

        Matrix4f matrix = new Matrix4f().ortho(0.0f, width, height, 0.0f, -1.0f, 1.0f);
        BufferBuilder builder = RenderSystem.renderThreadTesselator()
                .begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE);
        builder.vertex(matrix, 0.0f, 0.0f, 0.0f).texture(0.0f, 0.0f);
        builder.vertex(matrix, 0.0f, height, 0.0f).texture(0.0f, 1.0f);
        builder.vertex(matrix, width, height, 0.0f).texture(1.0f, 1.0f);
        builder.vertex(matrix, width, 0.0f, 0.0f).texture(1.0f, 0.0f);
        BufferRenderer.drawWithGlobalProgram(builder.end());
        RenderSystem.setShaderTexture(0, 0);
    }

    private static SimpleFramebuffer ensurePingPong(int width, int height) {
        SimpleFramebuffer current = pingPong;
        if (current == null || current.textureWidth != width || current.textureHeight != height) {
            if (current != null) {
                current.delete();
            }
            current = new SimpleFramebuffer(width, height, false);
            configureTextureFilter(current);
            pingPong = current;
        }
        return current;
    }

    private static void configureTextureFilter(SimpleFramebuffer framebuffer) {
        framebuffer.setTexFilter(GL11.GL_LINEAR);
        RenderSystem.bindTexture(framebuffer.getColorAttachment());
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, GL11.GL_LINEAR);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, GL11.GL_LINEAR);
        RenderSystem.bindTexture(0);
    }
}
