package kotakbaz.rain.render.shader;

import com.mojang.blaze3d.opengl.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;

import kotakbaz.rain.module.modules.render.AspectRatioModule;
import kotakbaz.rain.render.ChromaRenderer;
import kotakbaz.rain.render.state.GlStateCache;
import kotakbaz.rain.render.state.GlStateCacheSnapshot;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.state.SkyRenderState;
import net.minecraft.client.world.ClientWorld;

import org.joml.Vector3fc;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public final class SkyShaderRenderer {
    private static boolean releaseRequested;
    private static final Logger LOGGER;
    private static final String VERTEX_SHADER = "assets/rain/shaders/core/sky/sky.vsh";
    private static final Map<String, SkyShaderUniforms> PROGRAMS;
    private static final String SHADER_DIRECTORY = "assets/rain/shaders/core/sky/";
    private static int vertexArray;
    private static final long START_NANOS;
    private static final Set<String> FAILED_PROGRAMS;

    private static void upload(int var0, float var1) {
        if (var0 >= 0) {
            GL20.glUniform1f(var0, var1);
        }
    }

    public static boolean render(String var0, SkyRenderState var1, int var2, float var3) {
        RenderSystem.assertOnRenderThread();
        if (releaseRequested) {
            releaseNow();
        }

        SkyShaderUniforms var4 = program(var0);
        if (var4 == null) {
            return false;
        }

        MinecraftClient var5 = MinecraftClient.getInstance();
        ClientWorld var6 = var5.world;
        Camera var7 = var5.gameRenderer.getCamera();
        if (var6 != null && var7.isReady()) {
            float var8 = var7.getLastTickProgress();
            float var9 = var5.gameRenderer.getFov(var7, var8, true);
            float var10 = (float) Math.tan(Math.toRadians(var9 * 0.5F));
            int var11 = Math.max(var5.getWindow().getFramebufferWidth(), 1);
            int var12 = Math.max(var5.getWindow().getFramebufferHeight(), 1);
            float var13 = (float) var11 / var12 / AspectRatioModule.worldRatio();
            float var14 = clamp01(1.0F - var1.rainGradient);
            float var15 = clamp01(var6.getThunderGradient(var8));
            float var16 = (float) (System.nanoTime() - START_NANOS) / 1.0E9F;
            float var17 = normalizeAngle(var1.sunAngle);
            float var18 = -((float) Math.sin(var1.sunAngle));
            float var19 = (float) Math.cos(var1.sunAngle);
            GlStateCacheSnapshot var20 = GlStateCache.snapshot();

            try {
                ChromaRenderer.bindMainFramebuffer();
                GlStateManager._disableDepthTest();
                GlStateManager._depthMask(false);
                GlStateManager._disableBlend();
                GlStateManager._disableCull();
                GlStateManager._disableScissorTest();
                GlStateManager._glUseProgram(var4.id());
                upload(var4.time(), var16);
                uploadColor(var4.skyColor(), var1.skyColor);
                upload(var4.cameraForward(), var7.getHorizontalPlane());
                upload(var4.cameraLeft(), var7.getDiagonalPlane());
                upload(var4.cameraUp(), var7.getVerticalPlane());
                upload(var4.sunDirection(), var18, var19, 0.0F);
                upload(var4.tanHalfFov(), var10);
                upload(var4.aspect(), var13);
                upload(var4.dayTime(), var17);
                upload(var4.rain(), var14);
                upload(var4.thunder(), var15);
                uploadColor(var4.fogColor(), var2);
                upload(var4.fogStrength(), clamp01(var3));
                GlStateManager._glBindVertexArray(vertexArray());
                GL11.glDrawArrays(4, 0, 3);
                return true;
            } catch (Throwable var26) {
                LOGGER.error("Failed to render custom sky shader '{}'", var0, var26);
                discard(var0);
                return false;
            } finally {
                GlStateCache.restore(var20);
            }
        } else {
            return false;
        }
    }

    private static void upload(int var0, Vector3fc var1) {
        upload(var0, var1.x(), var1.y(), var1.z());
    }

    private static String readResource(String var0) throws IOException {
        InputStream var1 = SkyShaderRenderer.class.getClassLoader().getResourceAsStream(var0);

        String var2;
        try {
            if (var1 == null) {
                throw new IOException(var0 + "");
            }

            var2 = new String(var1.readAllBytes(), StandardCharsets.UTF_8);
        } catch (Throwable var5) {
            if (var1 != null) {
                try {
                    var1.close();
                } catch (Throwable var4) {
                    var5.addSuppressed(var4);
                }
            }

            throw var5;
        }

        if (var1 != null) {
            var1.close();
        }

        return var2;
    }

    private static void releaseNow() {
        PROGRAMS.values().forEach(var0 -> GL20.glDeleteProgram(var0.id()));
        PROGRAMS.clear();
        FAILED_PROGRAMS.clear();
        if (vertexArray != 0) {
            GL30.glDeleteVertexArrays(vertexArray);
            vertexArray = 0;
        }

        releaseRequested = false;
    }

    private static void upload(int var0, float var1, float var2, float var3) {
        if (var0 >= 0) {
            GL20.glUniform3f(var0, var1, var2, var3);
        }
    }

    private static void uploadColor(int var0, int var1) {
        upload(
                var0,
                (var1 >> 16 & 0xFF) / 255.0F,
                (var1 >> 8 & 0xFF) / 255.0F,
                (var1 & 0xFF) / 255.0F);
    }

    private static SkyShaderUniforms compile(String var0) throws IOException {
        String var1 = readResource("assets/rain/shaders/core/sky/sky.vsh");
        String var2 = readResource(var0 + "");
        int var3 = compileShader(var0 + "", 35633, var1);
        int var4 = 0;
        int var5 = 0;

        try {
            var4 = compileShader(var0 + "", 35632, var2);
            var5 = GL20.glCreateProgram();
            GL20.glAttachShader(var5, var3);
            GL20.glAttachShader(var5, var4);
            GL20.glLinkProgram(var5);
            if (GL20.glGetProgrami(var5, 35714) == 0) {
                throw new IllegalStateException(GL20.glGetProgramInfoLog(var5).trim());
            } else {
                return new SkyShaderUniforms(
                        var5,
                        uniform(var5, "uTime"),
                        uniform(var5, "uSkyColor"),
                        uniform(var5, "uCameraForward"),
                        uniform(var5, "uCameraLeft"),
                        uniform(var5, "uCameraUp"),
                        uniform(var5, "uSunDirection"),
                        uniform(var5, "uTanHalfFov"),
                        uniform(var5, "uAspect"),
                        uniform(var5, "uDayTime"),
                        uniform(var5, "uRain"),
                        uniform(var5, "uThunder"),
                        uniform(var5, "uFogColor"),
                        uniform(var5, "uFogStrength"));
            }
        } catch (RuntimeException | Error var10) {
            if (var5 != 0) {
                GL20.glDeleteProgram(var5);
            }

            throw var10;
        } finally {
            GL20.glDeleteShader(var3);
            if (var4 != 0) {
                GL20.glDeleteShader(var4);
            }
        }
    }

    private SkyShaderRenderer() {}

    private static int compileShader(String var0, int var1, String var2) {
        int var3 = GL20.glCreateShader(var1);
        GL20.glShaderSource(var3, var2);
        GL20.glCompileShader(var3);
        if (GL20.glGetShaderi(var3, 35713) == 0) {
            String var4 = GL20.glGetShaderInfoLog(var3).trim();
            GL20.glDeleteShader(var3);
            throw new IllegalStateException(var0 + var4);
        } else {
            return var3;
        }
    }

    private static int vertexArray() {
        if (vertexArray == 0) {
            vertexArray = GL30.glGenVertexArrays();
        }

        return vertexArray;
    }

    private static float normalizeAngle(float var0) {
        float var1 = (float) (Math.PI * 2);
        float var2 = var0 % var1;
        if (var2 < 0.0F) {
            var2 += var1;
        }

        return var2 / var1;
    }

    public static void release() {
        if (RenderSystem.isOnRenderThread()) {
            releaseNow();
        } else {
            releaseRequested = true;
        }
    }

    private static void discard(String var0) {
        SkyShaderUniforms var1 = (SkyShaderUniforms) PROGRAMS.remove(var0);
        if (var1 != null) {
            GL20.glDeleteProgram(var1.id());
        }

        FAILED_PROGRAMS.add(var0);
    }

    private static SkyShaderUniforms program(String var0) {
        SkyShaderUniforms var1 = (SkyShaderUniforms) PROGRAMS.get(var0);
        if (var1 != null) {
            return var1;
        }

        if (FAILED_PROGRAMS.contains(var0)) {
            return null;
        }

        try {
            SkyShaderUniforms var2 = compile(var0);
            PROGRAMS.put(var0, var2);
            LOGGER.info("Loaded custom sky shader '{}'", var0);
            return var2;
        } catch (Throwable var3) {
            FAILED_PROGRAMS.add(var0);
            LOGGER.error("Failed to load custom sky shader '{}'", var0, var3);
            return null;
        }
    }

    private static float clamp01(float var0) {
        return Math.max(0.0F, Math.min(var0, 1.0F));
    }

    private static int uniform(int var0, String var1) {
        return GL20.glGetUniformLocation(var0, var1);
    }

    static {
        LOGGER = LoggerFactory.getLogger("Rain Custom Sky");
        START_NANOS = System.nanoTime();
        PROGRAMS = new HashMap();
        FAILED_PROGRAMS = new HashSet();
    }
}
