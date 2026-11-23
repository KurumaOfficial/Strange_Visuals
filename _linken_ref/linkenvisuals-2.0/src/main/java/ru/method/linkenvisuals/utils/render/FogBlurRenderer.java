package ru.method.linkenvisuals.utils.render;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.render.VertexFormats;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;
import ru.method.linkenvisuals.LinkenVisuals;
import ru.method.linkenvisuals.utils.Wrapper;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.awt.Color;
import java.util.HashMap;
import java.util.Map;

public final class FogBlurRenderer implements Wrapper {

    private static final float SQRT_2PI = 2.50662f;

    private static ShaderProgram gaussianShader;
    private static ShaderProgram depthShader;
    private static ShaderProgram tintShader;
    private static ShaderProgram passThroughShader;

    private static SimpleFramebuffer copyFbo;
    private static SimpleFramebuffer tintFbo;
    private static SimpleFramebuffer blurPingFbo;
    private static SimpleFramebuffer blurPongFbo;
    private static SimpleFramebuffer depthMaskFbo;

    private static boolean initAttempted;
    private static boolean initialized;
    private static long tintInitTime = System.nanoTime();

    private FogBlurRenderer() {
    }

    public static void render(
            float strength,
            float distance,
            boolean linearSampling,
            boolean rainbow,
            float rainbowOpacity,
            float rainbowSaturation,
            float rainbowBrightness,
            Color fogColor
    ) {
        RenderSystem.assertOnRenderThread();
        if (!ensureInitialized()) return;

        try {
            float safeStrength = Math.min(strength, 14.0f);
            float blurScale = resolveBlurResolutionScale(safeStrength);
            ensureFramebuffers(blurScale);
            if (copyFbo == null || depthMaskFbo == null) return;

            Framebuffer mainFbo = mc.getFramebuffer();
            blitColorAndDepth(mainFbo, copyFbo);

            int sourceTexture = copyFbo.getColorAttachment();
            if (rainbow) {
                sourceTexture = runRainbowTintPass(sourceTexture, rainbowOpacity, rainbowSaturation, rainbowBrightness);
            } else if (fogColor != null && fogColor.getAlpha() > 0) {
                sourceTexture = runColorTintPass(sourceTexture, fogColor);
            }

            int blurredTexture = runGaussianPass(sourceTexture, safeStrength, linearSampling);
            int maskedTexture = runDepthMaskPass(blurredTexture, distance);
            runCompositePass(maskedTexture);
        } catch (Throwable throwable) {
            LinkenVisuals.LOGGER.warn("[LinkenVisuals] FogBlur pass failed, releasing resources.", throwable);
            release();
        } finally {
            mc.getFramebuffer().beginWrite(false);
            RenderSystem.activeTexture(GL30.GL_TEXTURE0);
        }
    }

    public static void release() {
        RenderSystem.assertOnRenderThread();
        deleteShader(gaussianShader);
        deleteShader(depthShader);
        deleteShader(tintShader);
        deleteShader(passThroughShader);
        gaussianShader = null;
        depthShader = null;
        tintShader = null;
        passThroughShader = null;

        deleteFramebuffer(copyFbo);
        deleteFramebuffer(tintFbo);
        deleteFramebuffer(blurPingFbo);
        deleteFramebuffer(blurPongFbo);
        deleteFramebuffer(depthMaskFbo);
        copyFbo = null;
        tintFbo = null;
        blurPingFbo = null;
        blurPongFbo = null;
        depthMaskFbo = null;

        initAttempted = false;
        initialized = false;
    }

    private static boolean ensureInitialized() {
        if (initialized) return true;
        if (initAttempted) return false;

        initAttempted = true;
        try {
            gaussianShader = new ShaderProgram("blurs/gaussian");
            depthShader = new ShaderProgram("effects/depth");
            tintShader = new ShaderProgram("effects/tint");
            passThroughShader = new ShaderProgram("effects/passthrough");
            tintInitTime = System.nanoTime();
            initialized = true;
        } catch (Throwable throwable) {
            LinkenVisuals.LOGGER.error("[LinkenVisuals] Failed to initialize FogBlur shaders.", throwable);
            release();
            return false;
        }
        return true;
    }

    private static void ensureFramebuffers() {
        ensureFramebuffers(1.0f);
    }

    private static void ensureFramebuffers(float blurScale) {
        int width = mc.getWindow().getFramebufferWidth();
        int height = mc.getWindow().getFramebufferHeight();
        if (width <= 0 || height <= 0) return;

        int blurWidth = Math.max(1, Math.round(width * blurScale));
        int blurHeight = Math.max(1, Math.round(height * blurScale));

        boolean recreateMain =
                copyFbo == null || copyFbo.textureWidth != width || copyFbo.textureHeight != height
                        || tintFbo == null || tintFbo.textureWidth != width || tintFbo.textureHeight != height
                        || depthMaskFbo == null || depthMaskFbo.textureWidth != width || depthMaskFbo.textureHeight != height;

        if (recreateMain) {
            deleteFramebuffer(copyFbo);
            deleteFramebuffer(tintFbo);
            deleteFramebuffer(depthMaskFbo);

            copyFbo = new SimpleFramebuffer(width, height, true);
            tintFbo = new SimpleFramebuffer(width, height, false);
            depthMaskFbo = new SimpleFramebuffer(width, height, false);

            configureLinearFilter(copyFbo);
            configureLinearFilter(tintFbo);
            configureLinearFilter(depthMaskFbo);
        }

        boolean recreateBlur =
                blurPingFbo == null || blurPingFbo.textureWidth != blurWidth || blurPingFbo.textureHeight != blurHeight
                        || blurPongFbo == null || blurPongFbo.textureWidth != blurWidth || blurPongFbo.textureHeight != blurHeight;

        if (recreateBlur) {
            deleteFramebuffer(blurPingFbo);
            deleteFramebuffer(blurPongFbo);

            blurPingFbo = new SimpleFramebuffer(blurWidth, blurHeight, false);
            blurPongFbo = new SimpleFramebuffer(blurWidth, blurHeight, false);

            configureLinearFilter(blurPingFbo);
            configureLinearFilter(blurPongFbo);
        }
    }

    private static int runRainbowTintPass(int sourceTexture, float opacity, float saturation, float brightness) {
        tintFbo.beginWrite(true);
        tintShader.bind();
        tintShader.set1i("Tex0", 0);
        tintShader.setBool("RGBPuke", true);
        tintShader.setBool("UseCustomColor", false);
        tintShader.set2f("SV", saturation, brightness);
        tintShader.set1f("Opacity", opacity);
        tintShader.set1f("Time", (System.nanoTime() - tintInitTime) / 1_000_000_000.0f);
        if (mc.player != null) {
            tintShader.set1f("Yaw", mc.player.getYaw());
            tintShader.set1f("Pitch", mc.player.getPitch());
        } else {
            tintShader.set1f("Yaw", 0.0f);
            tintShader.set1f("Pitch", 0.0f);
        }

        RenderSystem.activeTexture(GL30.GL_TEXTURE0);
        RenderSystem.bindTexture(sourceTexture);
        drawFullscreenQuad();
        tintShader.unbind();
        return tintFbo.getColorAttachment();
    }

    private static int runColorTintPass(int sourceTexture, Color color) {
        tintFbo.beginWrite(true);
        tintShader.bind();
        tintShader.set1i("Tex0", 0);
        tintShader.setBool("RGBPuke", false);
        tintShader.setBool("UseCustomColor", true);
        tintShader.set3f("CustomColor", color.getRed() / 255.0f, color.getGreen() / 255.0f, color.getBlue() / 255.0f);
        tintShader.set1f("Opacity", color.getAlpha() / 255.0f);

        RenderSystem.activeTexture(GL30.GL_TEXTURE0);
        RenderSystem.bindTexture(sourceTexture);
        drawFullscreenQuad();
        tintShader.unbind();
        return tintFbo.getColorAttachment();
    }

    private static int runGaussianPass(int sourceTexture, float strength, boolean linearSampling) {
        float blurScale = blurPingFbo == null || copyFbo == null || copyFbo.textureWidth <= 0
                ? 1.0f
                : Math.min(1.0f, blurPingFbo.textureWidth / (float) copyFbo.textureWidth);
        float sigma = Math.max(1.0f, strength * blurScale + (1.0f - blurScale) * 4.0f);
        float[] gaussian = calculateGaussian(sigma);
        int support = Math.min(20, (int) Math.ceil(sigma * 2.2f));

        gaussianShader.bind();
        gaussianShader.set1i("Tex0", 0);
        gaussianShader.setBool("Alpha", false);
        gaussianShader.set3f("Gaussian", gaussian[0], gaussian[1], gaussian[2]);
        gaussianShader.set1i("Support", support);
        gaussianShader.setBool("LinearSampling", linearSampling);

        blurPingFbo.beginWrite(true);
        gaussianShader.set2f("Direction", 1.0f, 0.0f);
        gaussianShader.set2f("TexelSize", 1.0f / blurPingFbo.textureWidth, 1.0f / blurPingFbo.textureHeight);
        RenderSystem.activeTexture(GL30.GL_TEXTURE0);
        RenderSystem.bindTexture(sourceTexture);
        drawFullscreenQuad();

        blurPongFbo.beginWrite(true);
        gaussianShader.set2f("Direction", 0.0f, 1.0f);
        gaussianShader.set2f("TexelSize", 1.0f / blurPongFbo.textureWidth, 1.0f / blurPongFbo.textureHeight);
        RenderSystem.activeTexture(GL30.GL_TEXTURE0);
        RenderSystem.bindTexture(blurPingFbo.getColorAttachment());
        drawFullscreenQuad();

        gaussianShader.unbind();
        return blurPongFbo.getColorAttachment();
    }

    private static float resolveBlurResolutionScale(float strength) {
        if (strength >= 14.0f) return 0.45f;
        if (strength >= 10.0f) return 0.55f;
        if (strength >= 6.0f) return 0.7f;
        return 0.85f;
    }

    private static int runDepthMaskPass(int blurredTexture, float distance) {
        depthMaskFbo.beginWrite(true);
        depthShader.bind();
        depthShader.set1i("Tex0", 0);
        depthShader.set1i("Tex1", 1);
        depthShader.set1f("Near", 0.05f);
        depthShader.set1f("Far", mc.gameRenderer.getFarPlaneDistance());
        depthShader.set1f("MinThreshold", 0.10f * distance / 100.0f);
        depthShader.set1f("MaxThreshold", 0.28f * distance / 100.0f);

        RenderSystem.activeTexture(GL30.GL_TEXTURE0);
        RenderSystem.bindTexture(blurredTexture);

        RenderSystem.activeTexture(GL30.GL_TEXTURE1);
        RenderSystem.bindTexture(copyFbo.getDepthAttachment());
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, GL11.GL_NEAREST);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, GL11.GL_NEAREST);

        drawFullscreenQuad();
        depthShader.unbind();
        RenderSystem.activeTexture(GL30.GL_TEXTURE0);
        return depthMaskFbo.getColorAttachment();
    }

    private static void runCompositePass(int texture) {
        Framebuffer mainFbo = mc.getFramebuffer();
        mainFbo.beginWrite(false);

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableDepthTest();
        RenderSystem.disableCull();
        // Композит — чистый color-pass: НЕ пишем глубину, иначе fullscreen-квад затёр бы буфер глубины мира
        // (z=0.5 везде) и геометрия, рисуемая ПОСЛЕ FogBlur (глифы/партиклы мода), тестилась бы неверно.
        RenderSystem.depthMask(false);

        passThroughShader.bind();
        passThroughShader.set1i("Tex0", 0);
        passThroughShader.setBool("Alpha", true);
        RenderSystem.activeTexture(GL30.GL_TEXTURE0);
        RenderSystem.bindTexture(texture);
        drawFullscreenQuad();
        passThroughShader.unbind();

        RenderSystem.enableCull();
        RenderSystem.disableBlend();
        // Возвращаем штатный стейт глубины — дальше мод рисует свою 3D-геометрию поверх блюра.
        RenderSystem.depthMask(true);
        RenderSystem.enableDepthTest();
    }

    private static float[] calculateGaussian(float sigma) {
        float safeSigma = Math.max(0.2f, sigma);
        float y = (float) Math.exp(-0.5f / (safeSigma * safeSigma));
        return new float[]{
                1.0f / (SQRT_2PI * safeSigma),
                y,
                y * y
        };
    }

    private static void drawFullscreenQuad() {
        BufferBuilder builder = RenderSystem.renderThreadTesselator().begin(VertexFormat.DrawMode.QUADS, VertexFormats.POSITION);
        builder.vertex(-1.0f, -1.0f, 0.0f);
        builder.vertex(1.0f, -1.0f, 0.0f);
        builder.vertex(1.0f, 1.0f, 0.0f);
        builder.vertex(-1.0f, 1.0f, 0.0f);
        BufferRenderer.draw(builder.end());
    }

    private static void blitColorAndDepth(Framebuffer source, Framebuffer target) {
        if (source == null || target == null) return;
        if (source.fbo <= 0 || target.fbo <= 0) {
            target.beginWrite(true);
            source.draw(target.textureWidth, target.textureHeight);
            source.beginWrite(false);
            return;
        }

        int previousRead = GL11.glGetInteger(GL30.GL_READ_FRAMEBUFFER_BINDING);
        int previousDraw = GL11.glGetInteger(GL30.GL_DRAW_FRAMEBUFFER_BINDING);
        GL30.glBindFramebuffer(GL30.GL_READ_FRAMEBUFFER, source.fbo);
        GL30.glBindFramebuffer(GL30.GL_DRAW_FRAMEBUFFER, target.fbo);
        GL30.glBlitFramebuffer(
                0,
                0,
                source.textureWidth,
                source.textureHeight,
                0,
                0,
                target.textureWidth,
                target.textureHeight,
                GL11.GL_COLOR_BUFFER_BIT | GL11.GL_DEPTH_BUFFER_BIT,
                GL11.GL_NEAREST
        );
        GL30.glBindFramebuffer(GL30.GL_READ_FRAMEBUFFER, previousRead);
        GL30.glBindFramebuffer(GL30.GL_DRAW_FRAMEBUFFER, previousDraw);
        source.beginWrite(false);
    }

    private static void configureLinearFilter(Framebuffer framebuffer) {
        if (framebuffer == null) return;
        framebuffer.setTexFilter(GL11.GL_LINEAR);
        RenderSystem.bindTexture(framebuffer.getColorAttachment());
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, GL11.GL_LINEAR);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, GL11.GL_LINEAR);
        RenderSystem.bindTexture(0);
    }

    private static void deleteFramebuffer(Framebuffer framebuffer) {
        if (framebuffer != null) {
            framebuffer.delete();
        }
    }

    private static void deleteShader(ShaderProgram shader) {
        if (shader != null) {
            shader.delete();
        }
    }

    private static final class ShaderProgram {
        private final int id;
        private final Map<String, Integer> uniformCache = new HashMap<>();

        private ShaderProgram(String shaderPath) {
            String vertexSource = readShader("assets/linkenvisuals/shaders/impl/" + shaderPath + ".vsh");
            String fragmentSource = readShader("assets/linkenvisuals/shaders/impl/" + shaderPath + ".fsh");
            int vertexShader = compile(vertexSource, GL20.GL_VERTEX_SHADER);
            int fragmentShader = compile(fragmentSource, GL20.GL_FRAGMENT_SHADER);

            int program = GL20.glCreateProgram();
            GL20.glAttachShader(program, vertexShader);
            GL20.glAttachShader(program, fragmentShader);
            GL20.glLinkProgram(program);
            if (GL20.glGetProgrami(program, GL20.GL_LINK_STATUS) == GL11.GL_FALSE) {
                String error = GL20.glGetProgramInfoLog(program);
                GL20.glDeleteProgram(program);
                GL20.glDeleteShader(vertexShader);
                GL20.glDeleteShader(fragmentShader);
                throw new IllegalStateException("Failed to link shader: " + shaderPath + " -> " + error);
            }

            GL20.glDetachShader(program, vertexShader);
            GL20.glDetachShader(program, fragmentShader);
            GL20.glDeleteShader(vertexShader);
            GL20.glDeleteShader(fragmentShader);
            this.id = program;
        }

        private void bind() {
            GL20.glUseProgram(id);
        }

        private void unbind() {
            GL20.glUseProgram(0);
        }

        private void set1i(String name, int value) {
            GL20.glUniform1i(uniform(name), value);
        }

        private void set1f(String name, float value) {
            GL20.glUniform1f(uniform(name), value);
        }

        private void set2f(String name, float x, float y) {
            GL20.glUniform2f(uniform(name), x, y);
        }

        private void set3f(String name, float x, float y, float z) {
            GL20.glUniform3f(uniform(name), x, y, z);
        }

        private void setBool(String name, boolean value) {
            set1i(name, value ? 1 : 0);
        }

        private void delete() {
            GL20.glDeleteProgram(id);
        }

        private int uniform(String name) {
            return uniformCache.computeIfAbsent(name, key -> GL20.glGetUniformLocation(id, key));
        }
    }

    private static int compile(String source, int type) {
        int shader = GL20.glCreateShader(type);
        GL20.glShaderSource(shader, source);
        GL20.glCompileShader(shader);
        if (GL20.glGetShaderi(shader, GL20.GL_COMPILE_STATUS) == GL11.GL_FALSE) {
            String error = GL20.glGetShaderInfoLog(shader);
            GL20.glDeleteShader(shader);
            throw new IllegalStateException("Failed to compile shader: " + error);
        }
        return shader;
    }

    private static String readShader(String path) {
        String normalized = path.startsWith("/") ? path : "/" + path;
        try (InputStream inputStream = FogBlurRenderer.class.getResourceAsStream(normalized)) {
            if (inputStream == null) {
                throw new IllegalStateException("Shader file is missing: " + normalized);
            }
            return new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
        } catch (Exception exception) {
            throw new IllegalStateException("Unable to read shader: " + normalized, exception);
        }
    }
}
