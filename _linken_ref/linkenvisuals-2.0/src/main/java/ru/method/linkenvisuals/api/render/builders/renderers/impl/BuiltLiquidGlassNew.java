package ru.method.linkenvisuals.api.render.builders.renderers.impl;

import java.awt.Color;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.joml.Matrix4f;

import com.mojang.blaze3d.systems.RenderSystem;
import org.lwjgl.opengl.GL11;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Defines;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.ShaderProgram;
import net.minecraft.client.gl.ShaderProgramKey;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.VertexFormat.DrawMode;
import net.minecraft.client.render.VertexFormats;

import ru.method.linkenvisuals.api.render.builders.renderers.IRenderer;
import ru.method.linkenvisuals.api.render.builders.states.QuadColorState;
import ru.method.linkenvisuals.api.render.builders.states.QuadRadiusState;
import ru.method.linkenvisuals.api.render.builders.states.SizeState;
import ru.method.linkenvisuals.utils.debug.ChatProfiler;
import ru.method.linkenvisuals.api.render.providers.ResourceProvider;
import ru.method.linkenvisuals.api.render.builders.Builder;
import ru.method.linkenvisuals.api.render.builders.renderers.impl.BuiltRectangle;
import ru.method.linkenvisuals.utils.render.ColorUtils;
import ru.method.linkenvisuals.utils.render.LiquidGlassReflectionCache;
import ru.method.linkenvisuals.utils.render.LiquidGlassReflectionCache.ReflectionSource;
import ru.method.linkenvisuals.utils.render.RenderFrameTracker;

public record BuiltLiquidGlassNew(
        SizeState size,
        QuadRadiusState radius,
        QuadColorState color,
        float smoothness,
        float cornerSmoothness,
        float globalAlpha,
        float fresnelPower,
        Color fresnelColor,
        float fresnelAlpha,
        float baseAlpha,
        boolean fresnelInvert,
        float fresnelMix,
        float distortStrength,
        float blurRadius,
        ReflectionSource reflectionSource
    ) implements IRenderer {

    private static final ShaderProgramKey LIQUID_GLASS_NEW_SHADER_KEY = new ShaderProgramKey(
            ResourceProvider.getShaderIdentifier("liquidglassnew"),
            VertexFormats.POSITION_TEXTURE_COLOR,
            Defines.EMPTY
    );

    private static final ThreadLocal<List<BatchEntry>> BATCH_QUEUE = ThreadLocal.withInitial(ArrayList::new);
    private static final ThreadLocal<Boolean> BATCHING = ThreadLocal.withInitial(() -> Boolean.FALSE);

    private static long resolvedFrameId = -1L;
    private static Framebuffer resolvedGameplayFramebuffer;
    private static Framebuffer resolvedMainMenuFramebuffer;
    private static Framebuffer resolvedClickGuiFramebuffer;

    public static void beginBatch() {
        BATCHING.set(Boolean.TRUE);
        BATCH_QUEUE.get().clear();
    }

    public static void flushBatch() {
        BATCHING.set(Boolean.FALSE);
        List<BatchEntry> entries = BATCH_QUEUE.get();
        if (entries.isEmpty()) {
            return;
        }

        MinecraftClient client = MinecraftClient.getInstance();
        long flushStart = ChatProfiler.startSection();

        Map<BuiltLiquidGlassNew, List<BatchEntry>> groups = new LinkedHashMap<>();
        for (BatchEntry entry : entries) {
            groups.computeIfAbsent(entry.style(), ignored -> new ArrayList<>()).add(entry);
        }
        entries.clear();

        boolean wasBlendEnabled = GL11.glIsEnabled(GL11.GL_BLEND);
        boolean wasCullEnabled = GL11.glIsEnabled(GL11.GL_CULL_FACE);
        boolean wasDepthEnabled = GL11.glIsEnabled(GL11.GL_DEPTH_TEST);

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.disableDepthTest();

        for (Map.Entry<BuiltLiquidGlassNew, List<BatchEntry>> group : groups.entrySet()) {
            group.getKey().renderBatchGroup(client, group.getValue());
        }

        RenderSystem.setShaderTexture(0, 0);
        if (wasDepthEnabled) {
            RenderSystem.enableDepthTest();
        } else {
            RenderSystem.disableDepthTest();
        }
        if (wasCullEnabled) {
            RenderSystem.enableCull();
        } else {
            RenderSystem.disableCull();
        }
        RenderSystem.defaultBlendFunc();
        if (!wasBlendEnabled) {
            RenderSystem.disableBlend();
        }

        ChatProfiler.endSection("liquidBatchFlush", flushStart);
    }

    public static boolean isBatching() {
        return Boolean.TRUE.equals(BATCHING.get());
    }

    @Override
    public void render(Matrix4f matrix, float x, float y, float z) {
        render(matrix, x, y, z, x, y, this.size.width(), this.size.height());
    }

    public void render(Matrix4f matrix, float x, float y, float z, float uvWidth, float uvHeight) {
        render(matrix, x, y, z, x, y, uvWidth, uvHeight);
    }

    public void render(Matrix4f matrix, float x, float y, float z, float uvX, float uvY, float uvWidth, float uvHeight) {
        if (Boolean.TRUE.equals(BATCHING.get())) {
            BATCH_QUEUE.get().add(new BatchEntry(new Matrix4f(matrix), x, y, z, uvX, uvY, uvWidth, uvHeight, this));
            return;
        }
        renderImmediate(matrix, x, y, z, uvX, uvY, uvWidth, uvHeight);
    }

    private void renderBatchGroup(MinecraftClient client, List<BatchEntry> entries) {
        if (entries == null || entries.isEmpty()) {
            return;
        }

        ReflectionSource source = this.reflectionSource == null ? ReflectionSource.GAMEPLAY : this.reflectionSource;
        Framebuffer framebuffer = resolveFramebuffer(client, source);
        if (framebuffer == null || framebuffer.textureWidth <= 0 || framebuffer.textureHeight <= 0) {
            for (BatchEntry entry : entries) {
                renderFallbackGlass(entry.matrix(), entry.x(), entry.y());
            }
            return;
        }

        RenderSystem.setShaderTexture(0, framebuffer.getColorAttachment());
        if (!bindShaderUniforms(client, framebuffer)) {
            for (BatchEntry entry : entries) {
                renderFallbackGlass(entry.matrix(), entry.x(), entry.y());
            }
            return;
        }

        float width = this.size.width();
        float height = this.size.height();
        int framebufferWidth = framebuffer.textureWidth;
        int framebufferHeight = framebuffer.textureHeight;
        float screenScaleX = (float) framebufferWidth / (float) client.getWindow().getScaledWidth();
        float screenScaleY = (float) framebufferHeight / (float) client.getWindow().getScaledHeight();

        BufferBuilder builder = RenderSystem.renderThreadTesselator()
                .begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);

        for (BatchEntry entry : entries) {
            appendQuad(builder, entry, width, height, framebufferWidth, framebufferHeight, screenScaleX, screenScaleY);
        }

        BufferRenderer.drawWithGlobalProgram(builder.end());
    }

    private void renderImmediate(Matrix4f matrix, float x, float y, float z, float uvX, float uvY, float uvWidth, float uvHeight) {
        MinecraftClient client = MinecraftClient.getInstance();
        ReflectionSource source = this.reflectionSource == null ? ReflectionSource.GAMEPLAY : this.reflectionSource;
        Framebuffer framebuffer = resolveFramebuffer(client, source);
        if (framebuffer == null || framebuffer.textureWidth <= 0 || framebuffer.textureHeight <= 0) {
            renderFallbackGlass(matrix, x, y);
            return;
        }
        long renderStart = ChatProfiler.startSection();

        boolean wasBlendEnabled = GL11.glIsEnabled(GL11.GL_BLEND);
        boolean wasCullEnabled = GL11.glIsEnabled(GL11.GL_CULL_FACE);
        boolean wasDepthEnabled = GL11.glIsEnabled(GL11.GL_DEPTH_TEST);

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.disableDepthTest();
        RenderSystem.setShaderTexture(0, framebuffer.getColorAttachment());
        if (!bindShaderUniforms(client, framebuffer)) {
            restoreRenderState(wasBlendEnabled, wasCullEnabled, wasDepthEnabled);
            renderFallbackGlass(matrix, x, y);
            return;
        }

        float width = this.size.width();
        float height = this.size.height();
        int framebufferWidth = framebuffer.textureWidth;
        int framebufferHeight = framebuffer.textureHeight;
        float screenScaleX = (float) framebufferWidth / (float) client.getWindow().getScaledWidth();
        float screenScaleY = (float) framebufferHeight / (float) client.getWindow().getScaledHeight();

        BufferBuilder builder = RenderSystem.renderThreadTesselator()
                .begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);

        appendQuad(builder, new BatchEntry(matrix, x, y, z, uvX, uvY, uvWidth, uvHeight, this),
                width, height, framebufferWidth, framebufferHeight, screenScaleX, screenScaleY);

        BufferRenderer.drawWithGlobalProgram(builder.end());

        RenderSystem.setShaderTexture(0, 0);
        restoreRenderState(wasBlendEnabled, wasCullEnabled, wasDepthEnabled);
        ChatProfiler.endSection("liquidShader", renderStart);
    }

    private static void restoreRenderState(boolean wasBlendEnabled, boolean wasCullEnabled, boolean wasDepthEnabled) {
        RenderSystem.setShaderTexture(0, 0);
        if (wasDepthEnabled) {
            RenderSystem.enableDepthTest();
        } else {
            RenderSystem.disableDepthTest();
        }
        if (wasCullEnabled) {
            RenderSystem.enableCull();
        } else {
            RenderSystem.disableCull();
        }
        RenderSystem.defaultBlendFunc();
        if (!wasBlendEnabled) {
            RenderSystem.disableBlend();
        }
    }

    private boolean bindShaderUniforms(MinecraftClient client, Framebuffer framebuffer) {
        float width = this.size.width();
        float height = this.size.height();

        ShaderProgram shader = RenderSystem.setShader(LIQUID_GLASS_NEW_SHADER_KEY);
        if (shader == null) {
            return false;
        }

        var sizeUniform = shader.getUniform("Size");
        if (sizeUniform == null) {
            return false;
        }
        sizeUniform.set(width, height);
        shader.getUniform("Radius").set(
                this.radius.radius1(),
                this.radius.radius2(),
                this.radius.radius3(),
                this.radius.radius4()
        );
        shader.getUniform("Smoothness").set(this.smoothness);
        shader.getUniform("CornerSmoothness").set(this.cornerSmoothness);

        float alphaMultiplier = Math.max(0.0f, Math.min(1.0f, this.globalAlpha * extractMaxAlpha()));
        shader.getUniform("GlobalAlpha").set(alphaMultiplier);

        shader.getUniform("FresnelPower").set(this.fresnelPower);
        Color fresnel = this.fresnelColor == null ? Color.WHITE : this.fresnelColor;
        shader.getUniform("FresnelColor").set(
                fresnel.getRed() / 255.0f,
                fresnel.getGreen() / 255.0f,
                fresnel.getBlue() / 255.0f
        );
        shader.getUniform("FresnelAlpha").set(this.fresnelAlpha);
        shader.getUniform("BaseAlpha").set(this.baseAlpha);
        shader.getUniform("FresnelInvert").set(this.fresnelInvert ? 1 : 0);
        shader.getUniform("FresnelMix").set(this.fresnelMix);
        shader.getUniform("DistortStrength").set(this.distortStrength);

        int framebufferWidth = framebuffer.textureWidth;
        int framebufferHeight = framebuffer.textureHeight;
        float captureScale = resolveCaptureScale(client, framebufferWidth, framebufferHeight);
        shader.getUniform("BlurRadius").set(Math.max(0.0f, this.blurRadius) * captureScale);
        shader.getUniform("FramebufferSize").set((float) framebufferWidth, (float) framebufferHeight);
        return true;
    }

    private void appendQuad(
            BufferBuilder builder,
            BatchEntry entry,
            float localWidth,
            float localHeight,
            int framebufferWidth,
            int framebufferHeight,
            float screenScaleX,
            float screenScaleY
    ) {
        float fx = entry.uvX() * screenScaleX;
        float fy = entry.uvY() * screenScaleY;
        float fwidth = entry.uvWidth() * screenScaleX;
        float fheight = entry.uvHeight() * screenScaleY;

        fy = framebufferHeight - fy - fheight;

        float u0 = fx / (float) framebufferWidth;
        float v0 = fy / (float) framebufferHeight;
        float u1 = (fx + fwidth) / (float) framebufferWidth;
        float v1 = (fy + fheight) / (float) framebufferHeight;

        Matrix4f matrix = entry.matrix();
        float x = entry.x();
        float y = entry.y();
        float z = entry.z();

        emitVertex(builder, matrix, x, y, z, u0, v1, this.color.color1());
        emitVertex(builder, matrix, x, y + localHeight, z, u0, v0, this.color.color2());
        emitVertex(builder, matrix, x + localWidth, y + localHeight, z, u1, v0, this.color.color3());
        emitVertex(builder, matrix, x + localWidth, y, z, u1, v1, this.color.color4());
    }

    private static Framebuffer resolveFramebuffer(MinecraftClient client, ReflectionSource source) {
        long frameId = RenderFrameTracker.getFrameId();
        if (frameId == resolvedFrameId) {
            if (source == ReflectionSource.MAIN_MENU && resolvedMainMenuFramebuffer != null) {
                return resolvedMainMenuFramebuffer;
            }
            if (source == ReflectionSource.CLICK_GUI && resolvedClickGuiFramebuffer != null) {
                return resolvedClickGuiFramebuffer;
            }
            if (source == ReflectionSource.GAMEPLAY && resolvedGameplayFramebuffer != null) {
                return resolvedGameplayFramebuffer;
            }
        } else {
            resolvedFrameId = frameId;
            resolvedGameplayFramebuffer = null;
            resolvedMainMenuFramebuffer = null;
            resolvedClickGuiFramebuffer = null;
        }

        if (source == ReflectionSource.MAIN_MENU) {
            LiquidGlassReflectionCache.requestCapture(ReflectionSource.MAIN_MENU);
            LiquidGlassReflectionCache.captureIfRequested(ReflectionSource.MAIN_MENU);
            resolvedMainMenuFramebuffer = LiquidGlassReflectionCache.getFramebuffer(source, client.getFramebuffer());
            return resolvedMainMenuFramebuffer;
        }

        if (source == ReflectionSource.CLICK_GUI) {
            LiquidGlassReflectionCache.captureClickGuiBackdrop(true);
            resolvedClickGuiFramebuffer = LiquidGlassReflectionCache.getFramebuffer(source, client.getFramebuffer());
            return resolvedClickGuiFramebuffer;
        }

        // Помечаем реальное использование — иначе eager-захват в начале следующего HUD-кадра пропустится.
        LiquidGlassReflectionCache.markGameplayReflectionUsed();
        if (!LiquidGlassReflectionCache.isCapturedThisFrame(ReflectionSource.GAMEPLAY)
                && !ColorUtils.blocksGameplayReflectionRecapture()) {
            LiquidGlassReflectionCache.ensureGameplayCapturedForFrame();
        }
        resolvedGameplayFramebuffer = LiquidGlassReflectionCache.getFramebuffer(source, null);
        return resolvedGameplayFramebuffer;
    }

    private void renderFallbackGlass(Matrix4f matrix, float x, float y) {
        float width = this.size.width();
        float height = this.size.height();
        if (width <= 0f || height <= 0f) {
            return;
        }
        Color glass = ColorUtils.getGlassColor(Math.max(140, (int) (this.baseAlpha * 0.85f)));
        BuiltRectangle built = Builder.rectangle()
                .size(new SizeState(width, height))
                .radius(this.radius)
                .color(new QuadColorState(glass))
                .build();
        built.render(matrix, x, y);
    }

    private float resolveCaptureScale(MinecraftClient client, int framebufferWidth, int framebufferHeight) {
        int windowWidth = Math.max(1, client.getWindow().getWidth());
        int windowHeight = Math.max(1, client.getWindow().getHeight());
        float scaleX = framebufferWidth / (float) windowWidth;
        float scaleY = framebufferHeight / (float) windowHeight;
        return Math.max(0.001f, Math.min(scaleX, scaleY));
    }

    private void emitVertex(BufferBuilder buffer, Matrix4f matrix, float x, float y, float z, float u, float v, int color) {
        int alpha = (color >>> 24) & 0xFF;
        int red = (color >>> 16) & 0xFF;
        int green = (color >>> 8) & 0xFF;
        int blue = color & 0xFF;
        buffer.vertex(matrix, x, y, z).texture(u, v).color(red, green, blue, alpha);
    }

    private float extractMaxAlpha() {
        int a1 = extractAlpha(this.color.color1());
        int a2 = extractAlpha(this.color.color2());
        int a3 = extractAlpha(this.color.color3());
        int a4 = extractAlpha(this.color.color4());
        int max = Math.max(Math.max(a1, a2), Math.max(a3, a4));
        return max / 255.0f;
    }

    private int extractAlpha(int color) {
        return (color >>> 24) & 0xFF;
    }

    private record BatchEntry(
            Matrix4f matrix,
            float x,
            float y,
            float z,
            float uvX,
            float uvY,
            float uvWidth,
            float uvHeight,
            BuiltLiquidGlassNew style
    ) {
    }
}
