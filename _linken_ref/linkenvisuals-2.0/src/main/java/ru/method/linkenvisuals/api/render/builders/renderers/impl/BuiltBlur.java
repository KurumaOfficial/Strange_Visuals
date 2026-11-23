package ru.method.linkenvisuals.api.render.builders.renderers.impl;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Defines;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.ShaderProgram;
import net.minecraft.client.gl.ShaderProgramKey;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.VertexFormat.DrawMode;
import net.minecraft.client.render.VertexFormats;

import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;

import com.mojang.blaze3d.systems.RenderSystem;

import ru.method.linkenvisuals.api.render.builders.states.QuadColorState;
import ru.method.linkenvisuals.api.render.builders.states.QuadRadiusState;
import ru.method.linkenvisuals.api.render.builders.states.SizeState;
import ru.method.linkenvisuals.api.render.providers.ResourceProvider;
import ru.method.linkenvisuals.api.render.builders.renderers.IRenderer;
import ru.method.linkenvisuals.utils.render.ColorUtils;
import ru.method.linkenvisuals.utils.render.LiquidGlassReflectionCache;
import ru.method.linkenvisuals.utils.render.RenderFrameTracker;

public record BuiltBlur(
        SizeState size,
        QuadRadiusState radius,
        QuadColorState color,
        float smoothness,
        float blurRadius
    ) implements IRenderer {

    private static final ShaderProgramKey BLUR_SHADER_KEY = new ShaderProgramKey(ResourceProvider.getShaderIdentifier("blur"), VertexFormats.POSITION_COLOR, Defines.EMPTY);
    private static volatile SimpleFramebuffer tempFbo;
    private static volatile long capturedFrameId = -1L;
    private static volatile int capturedDownsample = 1;
    // Снапшот сцены ПРЕДРАЗМЫТ на захвате (сепарабельный гаусс, один раз на кадр) — тогда каждый
    // blur-квад делает 1 выборку/пиксель (Iterations=0) вместо 30-40. Раньше главный GPU-пожиратель
    // открытого GUI: каждая панель гоняла кольцевой блюр по всей своей площади каждый кадр.
    private static volatile boolean captureBlurred;
    private static final int MAX_ITERATIONS = 16;

    @Override
    public void render(Matrix4f matrix, float x, float y, float z) {
        RenderSystem.assertOnRenderThread();
        Framebuffer mainFbo = MinecraftClient.getInstance().getFramebuffer();
        int targetWidth = mainFbo.textureWidth;
        int targetHeight = mainFbo.textureHeight;
        if (targetWidth <= 0 || targetHeight <= 0) {
            return;
        }

        float requestedRadius = Math.max(0.0f, Math.abs(this.blurRadius));
        int downsample = downsampleFactor(requestedRadius);
        int fboWidth = Math.max(1, targetWidth / downsample);
        int fboHeight = Math.max(1, targetHeight / downsample);
        SimpleFramebuffer fbo = ensureTempFramebuffer(fboWidth, fboHeight);
        captureSceneIfNeeded(mainFbo, fbo, downsample, requestedRadius / downsample);

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.setShaderTexture(0, fbo.getColorAttachment());

        float width = this.size.width(), height = this.size.height();

        ShaderProgram shader = RenderSystem.setShader(BLUR_SHADER_KEY);
        if (shader == null) {
            // gl4es/Pojav (Android): blur-шейдер не скомпилировался — setShader вернул null. Раньше
            // следом shader.getUniform(...) давал NPE и краш экрана. Фолбэк: простой цветной квад
            // ванильным POSITION_COLOR (без блюра) — экран остаётся рабочим.
            drawFallbackQuad(matrix, x, y, width, height, z,
                    this.color.color1(), this.color.color2(), this.color.color3(), this.color.color4());
            RenderSystem.setShaderTexture(0, 0);
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
            return;
        }
        shader.getUniform("Size").set(width, height);
        shader.getUniform("Radius").set(this.radius.radius1(), this.radius.radius2(), this.radius.radius3(), this.radius.radius4());
        shader.getUniform("Smoothness").set(this.smoothness);
        shader.getUniform("Resolution").set((float) fbo.textureWidth, (float) fbo.textureHeight);

        int iterations;
        float step;
        if (requestedRadius <= 0.001f) {
            iterations = 0;
            step = 0.0f;
        } else if (captureBlurred) {
            // Снапшот уже размыт на захвате — квадy достаточно одной выборки (Iterations=0:
            // шейдер берёт базовый сэмпл, применяет скруглённую маску и тинт).
            iterations = 0;
            step = 0.0f;
        } else {
            float textureRadius = requestedRadius / downsample;
            int maxIterations;
            if (ColorUtils.isClickGuiOpen()) {
                maxIterations = 4;
            } else if (ColorUtils.isOverlayGuiOpen()) {
                maxIterations = 5;
            } else if (downsample == 1) {
                maxIterations = MAX_ITERATIONS;
            } else if (downsample == 2) {
                maxIterations = 12;
            } else {
                maxIterations = 8;
            }
            iterations = Math.max(1, Math.min(maxIterations, Math.round(textureRadius)));
            step = textureRadius / iterations;
        }

        shader.getUniform("BlurRadius").set(step);
        shader.getUniform("Iterations").set(iterations);

        BufferBuilder builder = RenderSystem.renderThreadTesselator().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
        builder.vertex(matrix, x, y, z).color(this.color.color1());
        builder.vertex(matrix, x, y + height, z).color(this.color.color2());
        builder.vertex(matrix, x + width, y + height, z).color(this.color.color3());
        builder.vertex(matrix, x + width, y, z).color(this.color.color4());
        BufferRenderer.drawWithGlobalProgram(builder.end());
        RenderSystem.setShaderTexture(0, 0);
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    /** Фолбэк без кастомного шейдера: простой цветной квад ванильным POSITION_COLOR (для gl4es/Pojav,
     *  где blur-шейдер не компилируется). */
    private static void drawFallbackQuad(Matrix4f matrix, float x, float y, float width, float height, float z,
                                         int c1, int c2, int c3, int c4) {
        RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
        BufferBuilder builder = RenderSystem.renderThreadTesselator().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
        builder.vertex(matrix, x, y, z).color(c1);
        builder.vertex(matrix, x, y + height, z).color(c2);
        builder.vertex(matrix, x + width, y + height, z).color(c3);
        builder.vertex(matrix, x + width, y, z).color(c4);
        BufferRenderer.drawWithGlobalProgram(builder.end());
    }

    /**
     * Full-screen backdrop blur: no LRU cache, no rounded mask, samples live main framebuffer.
     */
    public static void renderBackdrop(Matrix4f matrix, float x, float y, float width, float height, float blurRadius, int tintArgb) {
        RenderSystem.assertOnRenderThread();
        Framebuffer mainFbo = MinecraftClient.getInstance().getFramebuffer();
        int targetWidth = mainFbo.textureWidth;
        int targetHeight = mainFbo.textureHeight;
        if (targetWidth <= 0 || targetHeight <= 0 || width <= 0f || height <= 0f) {
            return;
        }

        float requestedRadius = Math.max(0.0f, blurRadius);
        int downsample = Math.max(2, Math.min(3, Math.round(requestedRadius / 18f)));
        int fboWidth = Math.max(1, targetWidth / downsample);
        int fboHeight = Math.max(1, targetHeight / downsample);
        SimpleFramebuffer fbo = ensureTempFramebuffer(fboWidth, fboHeight);
        capturedFrameId = -1L;
        LiquidGlassReflectionCache.blitColor(mainFbo, fbo);
        capturedFrameId = RenderFrameTracker.getFrameId();
        capturedDownsample = downsample;
        captureBlurred = false; // этот снапшот не предразмыт — потребители кадра сами решат

        boolean blendEnabled = GL11.glIsEnabled(GL11.GL_BLEND);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.setShaderTexture(0, fbo.getColorAttachment());

        ShaderProgram shader = RenderSystem.setShader(BLUR_SHADER_KEY);
        if (shader == null) {
            // gl4es/Pojav: blur-шейдер недоступен — фолбэк на простой тинт-квад (см. render()).
            drawFallbackQuad(matrix, x, y, width, height, 0f, tintArgb, tintArgb, tintArgb, tintArgb);
            RenderSystem.setShaderTexture(0, 0);
            RenderSystem.enableCull();
            if (!blendEnabled) {
                RenderSystem.disableBlend();
            }
            return;
        }
        shader.getUniform("Size").set(width, height);
        shader.getUniform("Radius").set(0f, 0f, 0f, 0f);
        shader.getUniform("Smoothness").set(0.001f);
        shader.getUniform("Resolution").set((float) fbo.textureWidth, (float) fbo.textureHeight);

        float textureRadius = requestedRadius / downsample;
        int iterations = Math.max(2, Math.min(6, Math.round(textureRadius)));
        float step = textureRadius / iterations;
        shader.getUniform("BlurRadius").set(step);
        shader.getUniform("Iterations").set(iterations);

        BufferBuilder builder = RenderSystem.renderThreadTesselator().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
        builder.vertex(matrix, x, y, 0f).color(tintArgb);
        builder.vertex(matrix, x, y + height, 0f).color(tintArgb);
        builder.vertex(matrix, x + width, y + height, 0f).color(tintArgb);
        builder.vertex(matrix, x + width, y, 0f).color(tintArgb);
        BufferRenderer.drawWithGlobalProgram(builder.end());
        RenderSystem.setShaderTexture(0, 0);
        RenderSystem.enableCull();
        if (!blendEnabled) {
            RenderSystem.disableBlend();
        }
    }

    private static void captureSceneIfNeeded(Framebuffer mainFbo, SimpleFramebuffer target, int downsample, float textureRadius) {
        long frameId = RenderFrameTracker.getFrameId();
        SimpleFramebuffer current = tempFbo;
        if (current != target) {
            capturedFrameId = -1L;
            capturedDownsample = 1;
            captureBlurred = false;
        }
        if (capturedFrameId == frameId && capturedDownsample == downsample) {
            return;
        }

        LiquidGlassReflectionCache.blitColor(mainFbo, target);

        // Предразмываем снапшот один раз (сепарабельный гаусс по даунсемпл-текстуре — копейки),
        // чтобы все blur-квады кадра семплировали готовую текстуру по 1 разу/пиксель.
        captureBlurred = textureRadius >= 0.5f;
        if (captureBlurred) {
            ru.method.linkenvisuals.utils.render.LiquidGlassCaptureBlur.apply(target, textureRadius);
        }

        capturedFrameId = frameId;
        capturedDownsample = downsample;
    }

    private static SimpleFramebuffer ensureTempFramebuffer(int width, int height) {
        SimpleFramebuffer current = tempFbo;
        if (current == null || current.textureWidth != width || current.textureHeight != height) {
            if (current != null) {
                current.delete();
            }
            current = new SimpleFramebuffer(width, height, false);
            configureTextureFilter(current);
            tempFbo = current;
            capturedFrameId = -1L;
            capturedDownsample = 1;
            captureBlurred = false;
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

    private static int downsampleFactor(float blurRadius) {
        if (ColorUtils.isClickGuiOpen()) {
            return 5;
        }
        if (ColorUtils.isOverlayGuiOpen()) {
            return 4;
        }
        if (blurRadius >= 36.0f) return 3;
        // Порог опущен 18→8: HUD-плашки в геймплее (radius 12-13) раньше блюрились в ПОЛНОМ разрешении
        // (full-res tempFbo + блит + 100+ выборок/пиксель). При radius>=8 полуразрешение с линейной
        // фильтрацией неотличимо (блюр и так уничтожает детали <2px), а стоимость падает в ~4 раза.
        if (blurRadius >= 8.0f) return 2;
        return 1;
    }

    public static void releaseTempFramebuffer() {
        SimpleFramebuffer current = tempFbo;
        if (current != null) {
            current.delete();
            tempFbo = null;
            capturedFrameId = -1L;
            capturedDownsample = 1;
        }
    }
}
