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
import ru.method.linkenvisuals.modules.impl.render.MotionBlur;
import ru.method.linkenvisuals.utils.Wrapper;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

/**
 * Мотион-блюр кадровым блендом (persistence-of-vision, как в OptiFine): каждый кадр смешивает
 * текущий кадр мира с накопленным предыдущим — {@code display = mix(current, prev, strength)} —
 * и сохраняет результат как предыдущий на следующий кадр. Чем больше strength, тем длиннее шлейф.
 *
 * <p>Гоняется в КОНЦЕ renderWorld (после мира, до HUD), поэтому смазывается только мир, а HUD/GUI
 * остаются чёткими. Читать и писать один FBO нельзя, поэтому есть {@code tempFbo} под результат.</p>
 */
public final class MotionBlurRenderer implements Wrapper {

    private static ShaderProgram shader;
    private static SimpleFramebuffer accumFbo; // накопленный (предыдущий) кадр — шлейф
    private static SimpleFramebuffer tempFbo;  // результат бленда (нельзя читать+писать один FBO)
    private static boolean accumPrimed;        // накопитель уже заполнен реальным кадром

    private MotionBlurRenderer() {}

    public static void render(float strength) {
        if (!isActive() || strength <= 0.001f) return;
        RenderSystem.assertOnRenderThread();
        try {
            MinecraftClient client = MinecraftClient.getInstance();
            Framebuffer main = client.getFramebuffer();
            ensureFramebuffers();
            if (main == null || accumFbo == null || tempFbo == null) return;

            // Первый кадр (или после ресайза) — заполняем накопитель текущим кадром, иначе первый
            // бленд смешал бы мир с чёрным и дал тёмную вспышку.
            if (!accumPrimed) {
                blitColor(main, accumFbo);
                accumPrimed = true;
            }

            // temp = mix(current=main, prev=accum, strength)
            tempFbo.beginWrite(false);
            RenderSystem.disableBlend();
            RenderSystem.disableDepthTest();
            RenderSystem.depthMask(false);
            RenderSystem.disableCull();

            shader.bind();
            bindTexture(GL30.GL_TEXTURE0, main.getColorAttachment(), GL11.GL_LINEAR);
            bindTexture(GL30.GL_TEXTURE1, accumFbo.getColorAttachment(), GL11.GL_LINEAR);
            shader.set1i("CurrentTexture", 0);
            shader.set1i("PrevTexture", 1);
            shader.set1f("strength", Math.max(0f, Math.min(0.95f, strength)));
            drawFullscreenQuad();
            shader.unbind();

            RenderSystem.activeTexture(GL30.GL_TEXTURE1);
            RenderSystem.bindTexture(0);
            RenderSystem.activeTexture(GL30.GL_TEXTURE0);
            RenderSystem.bindTexture(0);

            // temp -> main (показать на экран) и temp -> accum (сохранить как «предыдущий» на след. кадр)
            blitColor(tempFbo, main);
            blitColor(tempFbo, accumFbo);

            RenderSystem.depthMask(true);
            RenderSystem.enableDepthTest();
            RenderSystem.enableCull();
        } catch (Throwable t) {
            LinkenVisuals.LOGGER.warn("[LinkenVisuals] Motion blur pass failed.", t);
            release();
        } finally {
            if (mc != null && mc.getFramebuffer() != null) {
                mc.getFramebuffer().beginWrite(false);
            }
            RenderSystem.activeTexture(GL30.GL_TEXTURE0);
        }
    }

    public static void release() {
        if (shader != null) {
            shader.delete();
            shader = null;
        }
        deleteFramebuffer(accumFbo);
        deleteFramebuffer(tempFbo);
        accumFbo = null;
        tempFbo = null;
        accumPrimed = false;
    }

    public static boolean isActive() {
        if (mc == null || mc.player == null || mc.world == null) return false;
        LinkenVisuals instance = LinkenVisuals.getInstance();
        if (instance == null || instance.isPanic() || instance.getModuleManager() == null) return false;
        MotionBlur module = instance.getModuleManager().getModule(MotionBlur.class);
        return module != null && module.isToggled();
    }

    private static void ensureFramebuffers() {
        int width = Math.max(1, mc.getWindow().getFramebufferWidth());
        int height = Math.max(1, mc.getWindow().getFramebufferHeight());
        if (accumFbo == null || accumFbo.textureWidth != width || accumFbo.textureHeight != height) {
            deleteFramebuffer(accumFbo);
            deleteFramebuffer(tempFbo);
            accumFbo = new SimpleFramebuffer(width, height, false);
            tempFbo = new SimpleFramebuffer(width, height, false);
            accumFbo.setTexFilter(GL11.GL_LINEAR);
            tempFbo.setTexFilter(GL11.GL_LINEAR);
            accumPrimed = false;
        }
        if (shader == null) {
            shader = new ShaderProgram("effects/motionblur");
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

    /** Копирование только цвета между FBO одного размера. */
    private static void blitColor(Framebuffer source, Framebuffer target) {
        if (source == null || target == null) return;
        int previousRead = GL11.glGetInteger(GL30.GL_READ_FRAMEBUFFER_BINDING);
        int previousDraw = GL11.glGetInteger(GL30.GL_DRAW_FRAMEBUFFER_BINDING);
        GL30.glBindFramebuffer(GL30.GL_READ_FRAMEBUFFER, source.fbo);
        GL30.glBindFramebuffer(GL30.GL_DRAW_FRAMEBUFFER, target.fbo);
        GL30.glBlitFramebuffer(
                0, 0, source.textureWidth, source.textureHeight,
                0, 0, target.textureWidth, target.textureHeight,
                GL11.GL_COLOR_BUFFER_BIT, GL11.GL_NEAREST);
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
        try (InputStream inputStream = MotionBlurRenderer.class.getResourceAsStream(normalized)) {
            if (inputStream == null) {
                throw new IllegalStateException("Shader file is missing: " + normalized);
            }
            return new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
        } catch (Exception exception) {
            throw new IllegalStateException("Unable to read shader: " + normalized, exception);
        }
    }
}
