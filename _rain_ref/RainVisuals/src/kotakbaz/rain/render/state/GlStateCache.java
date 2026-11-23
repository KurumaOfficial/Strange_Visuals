package kotakbaz.rain.render.state;

import com.mojang.blaze3d.opengl.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;

import kotakbaz.rain.mixin.GlCommandEncoderAccessor;
import kotakbaz.rain.render.ChromaRendererFramebufferState;
import kotakbaz.rain.render.shader.GlProgram;

import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

import java.nio.ByteBuffer;

public final class GlStateCache {
    private static int viewportWidth;
    private static int vertexArray;
    private static int program;
    private static int colorMask;
    private static boolean depthMask;
    private static boolean initialized;
    private static boolean depthTest;
    private static int viewportHeight;
    private static boolean scissor;
    private static int viewportY;
    private static boolean cull;
    private static boolean blend;
    private static int viewportX;

    public static GlStateCacheSnapshot snapshot() {
        ensureInitialized();
        return new GlStateCacheSnapshot(
                depthTest,
                blend,
                cull,
                scissor,
                depthMask,
                colorMask,
                program,
                vertexArray,
                GlStateManager.getFrameBuffer(36009),
                GlStateManager.getFrameBuffer(36008),
                viewportX,
                viewportY,
                viewportWidth,
                viewportHeight);
    }

    public static void onColorMask(boolean var0, boolean var1, boolean var2, boolean var3) {
        if (initialized) {
            colorMask = (var0 ? 1 : 0) | (var1 ? 2 : 0) | (var2 ? 4 : 0) | (var3 ? 8 : 0);
        }
    }

    private static void ensureInitialized() {
        if (!initialized) {
            RenderSystem.assertOnRenderThread();
            depthTest = GL11.glIsEnabled(2929);
            blend = GL11.glIsEnabled(3042);
            cull = GL11.glIsEnabled(2884);
            scissor = GL11.glIsEnabled(3089);
            depthMask = GL11.glGetBoolean(2930);
            ByteBuffer var0 = BufferUtils.createByteBuffer(4);
            GL11.glGetBooleanv(3107, var0);
            colorMask =
                    (var0.get(0) != 0 ? 1 : 0)
                            | (var0.get(1) != 0 ? 2 : 0)
                            | (var0.get(2) != 0 ? 4 : 0)
                            | (var0.get(3) != 0 ? 8 : 0);
            program = GL11.glGetInteger(35725);
            vertexArray = GL11.glGetInteger(34229);
            int[] var1 = new int[4];
            GL11.glGetIntegerv(2978, var1);
            viewportX = var1[0];
            viewportY = var1[1];
            viewportWidth = var1[2];
            viewportHeight = var1[3];
            initialized = true;
        }
    }

    public static void restore(GlStateCacheSnapshot var0) {
        if (var0 != null) {
            ensureInitialized();
            GlStateManager._glBindFramebuffer(36009, var0.drawFramebuffer());
            GlStateManager._glBindFramebuffer(36008, var0.readFramebuffer());
            if (viewportX != var0.viewportX()
                    || viewportY != var0.viewportY()
                    || viewportWidth != var0.viewportWidth()
                    || viewportHeight != var0.viewportHeight()) {
                GlStateManager._viewport(
                        var0.viewportX(),
                        var0.viewportY(),
                        var0.viewportWidth(),
                        var0.viewportHeight());
            }

            if (program != var0.program()) {
                GlStateManager._glUseProgram(var0.program());
            }

            if (vertexArray != var0.vertexArray()) {
                GlStateManager._glBindVertexArray(var0.vertexArray());
            }

            if (depthMask != var0.depthMask()) {
                GlStateManager._depthMask(var0.depthMask());
            }

            if (colorMask != var0.colorMask()) {
                int var1 = var0.colorMask();
                GlStateManager._colorMask(
                        (var1 & 1) != 0, (var1 & 2) != 0, (var1 & 4) != 0, (var1 & 8) != 0);
            }

            setDepthTest(var0.depthTest());
            setBlend(var0.blend());
            setCull(var0.cull());
            setScissor(var0.scissor());
            invalidateRenderCaches();
        }
    }

    public static void onDepthTest(boolean var0) {
        if (initialized) {
            depthTest = var0;
        }
    }

    public static void onDepthMask(boolean var0) {
        if (initialized) {
            depthMask = var0;
        }
    }

    public static void onScissor(boolean var0) {
        if (initialized) {
            scissor = var0;
        }
    }

    public static void onBlend(boolean var0) {
        if (initialized) {
            blend = var0;
        }
    }

    public static void copyFramebufferState(ChromaRendererFramebufferState var0) {
        if (var0 != null) {
            ensureInitialized();
            var0.framebufferId = GlStateManager.getFrameBuffer(36009);
            var0.readFramebufferId = GlStateManager.getFrameBuffer(36008);
            var0.viewportX = viewportX;
            var0.viewportY = viewportY;
            var0.viewportWidth = viewportWidth;
            var0.viewportHeight = viewportHeight;
        }
    }

    public static void onViewport(int var0, int var1, int var2, int var3) {
        if (initialized) {
            viewportX = var0;
            viewportY = var1;
            viewportWidth = var2;
            viewportHeight = var3;
        }
    }

    public static void preparePostProcess() {
        GlStateManager._disableDepthTest();
        GlStateManager._depthMask(false);
        GlStateManager._disableBlend();
        GlStateManager._disableCull();
        GlStateManager._disableScissorTest();
        GlStateManager._colorMask(true, true, true, true);
    }

    public static void onUseProgram(int var0) {
        if (initialized) {
            program = var0;
        }

        GlProgram var1 = GlProgram.ACTIVE_PROGRAM;
        if (var1 != null && var1.getId() != var0) {
            GlProgram.ACTIVE_PROGRAM = null;
        }
    }

    public static void onBindVertexArray(int var0) {
        if (initialized) {
            vertexArray = var0;
        }
    }

    private static void setScissor(boolean var0) {
        if (scissor != var0) {
            if (var0) {
                GlStateManager._enableScissorTest();
            } else {
                GlStateManager._disableScissorTest();
            }
        }
    }

    private GlStateCache() {}

    public static void invalidateRenderCaches() {
        GlProgram.ACTIVE_PROGRAM = null;
        if (RenderSystem.getDevice().createCommandEncoder()
                instanceof GlCommandEncoderAccessor var0) {
            var0.rain$setLastProgram(null);
            var0.rain$setLastPipeline(null);
        }
    }

    private static void setBlend(boolean var0) {
        if (blend != var0) {
            if (var0) {
                GlStateManager._enableBlend();
            } else {
                GlStateManager._disableBlend();
            }
        }
    }

    public static void onCull(boolean var0) {
        if (initialized) {
            cull = var0;
        }
    }

    private static void setDepthTest(boolean var0) {
        if (depthTest != var0) {
            if (var0) {
                GlStateManager._enableDepthTest();
            } else {
                GlStateManager._disableDepthTest();
            }
        }
    }

    private static void setCull(boolean var0) {
        if (cull != var0) {
            if (var0) {
                GlStateManager._enableCull();
            } else {
                GlStateManager._disableCull();
            }
        }
    }
}
