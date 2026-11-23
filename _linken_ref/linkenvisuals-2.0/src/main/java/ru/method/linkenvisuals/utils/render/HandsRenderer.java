package ru.method.linkenvisuals.utils.render;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.MinecraftClient;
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
import ru.method.linkenvisuals.modules.impl.render.Hands;
import ru.method.linkenvisuals.utils.Wrapper;

import java.awt.Color;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

public final class HandsRenderer implements Wrapper {

    private static final Map<String, ShaderProgram> SHADERS = new HashMap<>();
    private static final int RESOLUTION_SCALE = 2;
    private static SimpleFramebuffer handFramebuffer;

    private HandsRenderer() {}

    public static void render(float farPlane) {
        if (!isActive()) return;
        RenderSystem.assertOnRenderThread();

        try {
            MinecraftClient client = MinecraftClient.getInstance();
            Framebuffer mainFramebuffer = client.getFramebuffer();
            ensureFramebuffer();
            if (mainFramebuffer == null || handFramebuffer == null) return;

            blitColorAndDepth(mainFramebuffer, handFramebuffer);
            mainFramebuffer.beginWrite(false);

            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.disableDepthTest();
            RenderSystem.depthMask(false);
            RenderSystem.disableCull();

            ShaderProgram shader = shaderFor(resolveMode());
            shader.bind();
            bindTexture(GL30.GL_TEXTURE0, handFramebuffer.getColorAttachment(), GL11.GL_LINEAR);
            bindTexture(GL30.GL_TEXTURE1, handFramebuffer.getDepthAttachment(), GL11.GL_NEAREST);
            setupUniforms(shader, farPlane);
            drawFullscreenQuad();
            shader.unbind();

            RenderSystem.activeTexture(GL30.GL_TEXTURE1);
            RenderSystem.bindTexture(0);
            RenderSystem.activeTexture(GL30.GL_TEXTURE0);
            RenderSystem.bindTexture(mainFramebuffer.getColorAttachment());
            RenderSystem.depthMask(true);
            RenderSystem.enableDepthTest();
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
        } catch (Throwable throwable) {
            LinkenVisuals.LOGGER.warn("[LinkenVisuals] Hands shader pass failed.", throwable);
            release();
        } finally {
            if (mc != null && mc.getFramebuffer() != null) {
                mc.getFramebuffer().beginWrite(false);
            }
            RenderSystem.activeTexture(GL30.GL_TEXTURE0);
        }
    }

    public static void release() {
        for (ShaderProgram shader : SHADERS.values()) {
            shader.delete();
        }
        SHADERS.clear();
        deleteFramebuffer(handFramebuffer);
        handFramebuffer = null;
    }

    public static boolean isActive() {
        if (mc == null || mc.player == null || mc.world == null) return false;
        LinkenVisuals instance = LinkenVisuals.getInstance();
        if (instance == null || instance.isPanic() || instance.getModuleManager() == null) return false;
        Hands hands = instance.getModuleManager().getModule(Hands.class);
        return hands != null && hands.isToggled();
    }

    private static Hands resolveModule() {
        LinkenVisuals instance = LinkenVisuals.getInstance();
        return instance == null || instance.getModuleManager() == null ? null : instance.getModuleManager().getModule(Hands.class);
    }

    private static Hands.Mode resolveMode() {
        Hands hands = resolveModule();
        return hands == null ? Hands.Mode.OwnColor : hands.mode.getValue();
    }

    private static String shaderName(Hands.Mode mode) {
        return switch (mode) {
            case Transparent -> "glass";
            case Plasma -> "plasma";
            case Nebula -> "nebula";
            case Cobweb -> "cobweb";
            default -> "solid";
        };
    }

    private static ShaderProgram shaderFor(Hands.Mode mode) {
        String name = shaderName(mode);
        return SHADERS.computeIfAbsent(name, shader -> new ShaderProgram("hands/" + shader));
    }

    private static void setupUniforms(ShaderProgram shader, float farPlane) {
        int width = Math.max(1, handFramebuffer.textureWidth);
        int height = Math.max(1, handFramebuffer.textureHeight);
        Hands hands = resolveModule();
        Hands.Mode mode = hands == null ? Hands.Mode.OwnColor : hands.mode.getValue();
        float speed = hands == null ? 0.5f : hands.gradientSpeed.getValue();
        float blurStrength = hands == null ? 10.0f : hands.blurStrength.getValue();
        boolean transparent = mode == Hands.Mode.Transparent;
        float quality = transparent ? 5.0f : 4.0f;
        float direction = transparent ? 6.0f : 5.0f;
        Color shaderColor = hands == null ? new Color(151, 71, 255, 255) : hands.getResolvedShaderColor();
        Color solidColor = hands == null ? new Color(0, 255, 0, 255) : hands.solidColor.getValue();
        Color solidColor2 = hands == null ? new Color(255, 0, 0, 255) : hands.solidColor2.getValue();
        float alpha = Math.max(solidColor.getAlpha(), solidColor2.getAlpha()) / 255.0f;
        float time = (System.nanoTime() % 1_000_000_000_000L) / 1_000_000_000.0f * speed;

        shader.set1i("ColorTexture", 0);
        shader.set1i("DepthTexture", 1);
        shader.set1f("time", time);
        shader.set2f("resolution", width, height);
        shader.set2f("iResolution", width, height);
        shader.set3f("color1", colorComponent(shaderColor.getRed()), colorComponent(shaderColor.getGreen()), colorComponent(shaderColor.getBlue()));
        shader.set3f("color2", colorComponent(shaderColor.getRed()), colorComponent(shaderColor.getGreen()), colorComponent(shaderColor.getBlue()));
        shader.set3f("color3", colorComponent(shaderColor.getRed()), colorComponent(shaderColor.getGreen()), colorComponent(shaderColor.getBlue()));
        shader.set3f("color4", 0.65f, 0.62f, 0.0f);
        shader.set3f("customColor1", colorComponent(mode == Hands.Mode.OwnColor ? solidColor.getRed() : shaderColor.getRed()), colorComponent(mode == Hands.Mode.OwnColor ? solidColor.getGreen() : shaderColor.getGreen()), colorComponent(mode == Hands.Mode.OwnColor ? solidColor.getBlue() : shaderColor.getBlue()));
        shader.set3f("customColor2", colorComponent(mode == Hands.Mode.OwnColor ? solidColor2.getRed() : shaderColor.getRed()), colorComponent(mode == Hands.Mode.OwnColor ? solidColor2.getGreen() : shaderColor.getGreen()), colorComponent(mode == Hands.Mode.OwnColor ? solidColor2.getBlue() : shaderColor.getBlue()));
        shader.set1f("effectAlpha", mode == Hands.Mode.OwnColor ? alpha : 1.0f);
        shader.set1f("chromaSpeed", 0.18f);
        shader.set1f("chromaSaturation", 0.86f);
        shader.set1f("chromaBrightness", 1.0f);
        shader.set1f("blurSize", blurStrength);
        shader.set1f("quality", quality);
        shader.set1f("direction", direction);
        shader.set1f("Direction", direction);
        shader.set1f("BlurSize", blurStrength);
        shader.set1f("Quality", quality);
        shader.set1f("refraction", transparent ? 0.025f : 0.015f);
        shader.set1f("brightness", transparent ? 1.08f : 1.0f);
        shader.set1i("enableChromatic", transparent ? 1 : 0);
        shader.set1i("enableDistortion", transparent ? 1 : 0);
        shader.set1i("hideHand", transparent ? 1 : 0);
        shader.set1f("backgroundBlur", transparent ? blurStrength : 0.12f);
        shader.set1i("fillGlow", 1);
        shader.set1f("glowRadius", 5.0f);
        shader.set1f("glowPower", 1.4f);
        shader.set1f("glowDispersion", 0.35f);
        shader.set3f("glowColor", 0.2f, 0.8f, 1.0f);
        shader.set3f("smokeColor", 0.5f, 0.52f, 0.62f);
        shader.set1f("smokeIntensity", 0.9f);
        shader.set3f("snowColor", 0.74f, 0.9f, 1.0f);
        shader.set1f("snowIntensity", 0.9f);
        shader.set1f("snowSpeed", 0.45f);
        shader.set3f("stripesColor1", 0.09f, 0.03f, 0.32f);
        shader.set3f("stripesColor2", 0.0f, 0.82f, 1.0f);
        shader.set1f("stripesWidth", 0.18f);
        shader.set1f("stripesSpeed", 0.22f);
        shader.set1f("nearPlane", 0.05f);
        shader.set1f("farPlane", farPlane);
    }

    private static float colorComponent(int value) {
        return Math.max(0.0f, Math.min(1.0f, value / 255.0f));
    }

    private static void ensureFramebuffer() {
        int width = Math.max(1, mc.getWindow().getFramebufferWidth() / RESOLUTION_SCALE);
        int height = Math.max(1, mc.getWindow().getFramebufferHeight() / RESOLUTION_SCALE);
        if (width <= 0 || height <= 0) return;

        if (handFramebuffer == null || handFramebuffer.textureWidth != width || handFramebuffer.textureHeight != height) {
            deleteFramebuffer(handFramebuffer);
            handFramebuffer = new SimpleFramebuffer(width, height, true);
            handFramebuffer.setTexFilter(GL11.GL_LINEAR);
        }
    }

    private static void drawFullscreenQuad() {
        BufferBuilder builder = RenderSystem.renderThreadTesselator().begin(VertexFormat.DrawMode.QUADS, VertexFormats.POSITION);
        builder.vertex(-1.0f, -1.0f, 0.0f);
        builder.vertex(1.0f, -1.0f, 0.0f);
        builder.vertex(1.0f, 1.0f, 0.0f);
        builder.vertex(-1.0f, 1.0f, 0.0f);
        BufferRenderer.draw(builder.end());
    }

    private static void bindTexture(int unit, int texture, int filter) {
        RenderSystem.activeTexture(unit);
        RenderSystem.bindTexture(texture);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, filter);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, filter);
    }

    private static void blitColorAndDepth(Framebuffer source, Framebuffer target) {
        if (source == null || target == null) return;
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
    }

    private static void deleteFramebuffer(Framebuffer framebuffer) {
        if (framebuffer != null) {
            framebuffer.delete();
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
            int location = uniform(name);
            if (location >= 0) GL20.glUniform1i(location, value);
        }

        private void set1f(String name, float value) {
            int location = uniform(name);
            if (location >= 0) GL20.glUniform1f(location, value);
        }

        private void set2f(String name, float x, float y) {
            int location = uniform(name);
            if (location >= 0) GL20.glUniform2f(location, x, y);
        }

        private void set3f(String name, float x, float y, float z) {
            int location = uniform(name);
            if (location >= 0) GL20.glUniform3f(location, x, y, z);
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
        try (InputStream inputStream = HandsRenderer.class.getResourceAsStream(normalized)) {
            if (inputStream == null) {
                throw new IllegalStateException("Shader file is missing: " + normalized);
            }
            return new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
        } catch (Exception exception) {
            throw new IllegalStateException("Unable to read shader: " + normalized, exception);
        }
    }
}
