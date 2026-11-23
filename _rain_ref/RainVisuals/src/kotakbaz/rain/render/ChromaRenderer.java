package kotakbaz.rain.render;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.opengl.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;

import kotakbaz.rain.render.framebuffer.TextureAttachment;
import kotakbaz.rain.render.mesh.GpuMesh;
import kotakbaz.rain.render.mesh.IMesh;
import kotakbaz.rain.render.mesh.MeshBuilder;
import kotakbaz.rain.render.mesh.MeshVertexFormat;
import kotakbaz.rain.render.mesh.Meshes;
import kotakbaz.rain.render.mesh.PrimitiveDrawMode;
import kotakbaz.rain.render.shader.GlProgram;
import kotakbaz.rain.render.shader.ProgramSnippet;
import kotakbaz.rain.render.shader.ShaderSources;
import kotakbaz.rain.render.state.BlendEquation;
import kotakbaz.rain.render.state.BlendFactor;
import kotakbaz.rain.render.state.GlStateCache;
import kotakbaz.rain.render.state.ScissorStack;
import kotakbaz.rain.render.state.TextureBindingState;
import kotakbaz.rain.render.uniform.BufferUniform;
import kotakbaz.rain.render.uniform.MatrixUniformBuffer;
import kotakbaz.rain.render.uniform.UniformType;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.GlGpuBuffer;
import net.minecraft.client.util.BufferAllocator;

import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL14;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.reflect.Field;
import java.util.IdentityHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.IntSupplier;
import java.util.function.ToIntFunction;

public class ChromaRenderer {
    private static volatile int bufferPoolMisses;
    private static boolean initialized;
    private static ToIntFunction<GlGpuBuffer> bufferIdGetter;
    private static BufferUniform projectionUniform;
    private static final IdentityHashMap<GlProgram, Boolean> MATRIX_PROGRAMS_IN_SCOPE;
    private static volatile int bufferPoolHits;
    private static GlProgram globalProgram;
    private static final int SMALL_BUFFER_SIZE = 262144;
    private static final ConcurrentLinkedQueue<MeshBuilder> MESH_BUILDER_POOL;
    private static int drawScopeDepth;
    private static MatrixUniformBuffer modelViewUniform;
    private static final int DEFAULT_BUFFER_SIZE = 1048576;
    public static final ProgramSnippet matrixSnippet;
    public static final ScissorStack scissorStack;
    private static IntSupplier scaleGetter;
    private static final ConcurrentLinkedQueue<BufferAllocator> BUFFER_POOL;
    private static final Logger logger;
    private static final Field BUFFER_ALLOCATOR_SIZE_FIELD;

    public static void init(ToIntFunction<GlGpuBuffer> var0, IntSupplier var1) {
        if (initialized) {
            throw new IllegalStateException("Renderer has already initialized.");
        }

        bufferIdGetter = var0;
        scaleGetter = var1;
        initialized = true;
    }

    public static void disableBlend() {
        GlStateManager._disableBlend();
    }

    public static void recycleMeshBuilder(MeshBuilder var0) {
        if (var0 != null && MESH_BUILDER_POOL.size() < 8) {
            MESH_BUILDER_POOL.offer(var0);
        }
    }

    public static void bindMainFramebuffer() {
        bindFramebuffer(MinecraftClient.getInstance().getFramebuffer());
    }

    public static void applyBlend(BlendEquation var0, BlendFactor var1) {
        GlStateManager._enableBlend();
        GL11.glBlendFunc(var0.glId, var1.glId);
    }

    private static void returnBuffer(BufferAllocator var0) {
        if (var0 != null) {
            try {
                long var1 = getBufferCapacity(var0);
                if (var1 > 8388608L) {
                    var0.close();
                } else if (BUFFER_POOL.size() < 16) {
                    var0.clear();
                    BUFFER_POOL.offer(var0);
                } else {
                    var0.close();
                }
            } catch (IllegalStateException var4) {
                try {
                    var0.close();
                } catch (Exception var3) {
                }
            }
        }
    }

    public static void endDrawScope() {
        if (drawScopeDepth > 0) {
            if (--drawScopeDepth == 0) {
                MATRIX_PROGRAMS_IN_SCOPE.clear();
                GlProgram var0 = GlProgram.ACTIVE_PROGRAM;

                try {
                    if (var0 != null) {
                        var0.unbind();
                    }
                } finally {
                    try {
                        TextureBindingState.restore();
                    } finally {
                        GlStateCache.invalidateRenderCaches();
                    }
                }
            }
        }
    }

    public static IntSupplier getScaleGetter() {
        return scaleGetter;
    }

    public static <T> void draw(BiConsumer<T, Boolean> var0, T var1, boolean var2) {
        boolean var3 = drawScopeDepth == 0;
        if (var3) {
            beginDrawScope();
        }

        try {
            globalProgram.bind();
            var0.accept(var1, var2);
        } finally {
            if (var3) {
                endDrawScope();
            }
        }
    }

    public static void captureFramebufferState(ChromaRendererFramebufferState var0) {
        GlStateCache.copyFramebufferState(var0);
    }

    public static ChromaRendererFramebufferState captureFramebufferState() {
        ChromaRendererFramebufferState var0 = new ChromaRendererFramebufferState();
        captureFramebufferState(var0);
        return var0;
    }

    public static Logger getLogger() {
        return logger;
    }

    public static int getBufferPoolHits() {
        return bufferPoolHits;
    }

    public static void applyBlend(
            BlendEquation var0, BlendFactor var1, BlendEquation var2, BlendFactor var3) {
        GlStateManager._enableBlend();
        GL14.glBlendFuncSeparate(var0.glId, var1.glId, var2.glId, var3.glId);
    }

    public static GlProgram getGlobalProgram() {
        return globalProgram;
    }

    public static void bindFramebuffer(Framebuffer var0) {
        if (var0 != null && var0.getColorAttachmentView() != null) {
            bindFramebuffer(var0.getColorAttachmentView(), var0.getDepthAttachmentView());
        }
    }

    public static void setGlobalProgram(GlProgram var0) {
        if (globalProgram != var0) {
            globalProgram = var0;
            if (var0 == null) {
                projectionUniform = null;
                modelViewUniform = null;
            } else {
                projectionUniform = var0.getUniformNullable("ProjMat", UniformType.BUFFER);
                modelViewUniform = var0.getUniformNullable("ModelViewMat", UniformType.MATRIX);
            }
        }
    }

    public static void cleanup() {
        GpuMesh.clearVertexBufferPool();

        BufferAllocator var0;
        while ((var0 = (BufferAllocator) BUFFER_POOL.poll()) != null) {
            try {
                var0.close();
            } catch (Exception var2) {
            }
        }

        MESH_BUILDER_POOL.clear();
        bufferPoolHits = 0;
        bufferPoolMisses = 0;
    }

    private static BufferAllocator getPooledBuffer(int var0) {
        BufferAllocator var1 = (BufferAllocator) BUFFER_POOL.poll();
        if (var1 == null) {
            var1 = new BufferAllocator(var0);
            bufferPoolMisses++;
        } else {
            try {
                var1.clear();
                bufferPoolHits++;
            } catch (IllegalStateException var5) {
                try {
                    var1.close();
                } catch (Exception var4) {
                }

                var1 = new BufferAllocator(var0);
                bufferPoolMisses++;
            }
        }

        return var1;
    }

    public static void bindFramebuffer(GpuTextureView var0, GpuTextureView var1) {
        TextureAttachment.bindFrameBuffer(TextureAttachment.getFrameBufferId(var0, var1), var0);
    }

    public static void draw(IMesh var0) {
        draw(Meshes.CUSTOM_BUFFER, var0, true);
    }

    public static void applyDefaultBlend() {
        GlStateManager._enableBlend();
        GL11.glBlendFunc(BlendEquation.SRC_ALPHA.glId, BlendFactor.ONE_MINUS_SRC_ALPHA.glId);
    }

    public static GpuMesh createMesh(
            PrimitiveDrawMode var0, MeshVertexFormat var1, Consumer<MeshBuilder> var2) {
        MeshBuilder var3 = borrowMeshBuilder(var0, var1);
        BufferAllocator var4 = var3.getBufferAllocator();

        try {
            var2.accept(var3);
        } catch (Exception var10) {
            returnBuffer(var4);
            recycleMeshBuilder(var3);
            throw var10;
        }

        try {
            return var3.buildNullable();
        } finally {
            recycleMeshBuilder(var3);
        }
    }

    private static Field resolveBufferAllocatorSizeField() {
        try {
            String sizeField =
                    net.fabricmc.loader.api.FabricLoader.getInstance()
                            .getMappingResolver()
                            .mapFieldName(
                                    "intermediary", "net.minecraft.class_9799", "field_52083", "J");
            Field var0 = BufferAllocator.class.getDeclaredField(sizeField);
            var0.setAccessible(true);
            return var0;
        } catch (Exception var1) {
            return null;
        }
    }

    public static ToIntFunction<GlGpuBuffer> getBufferIdGetter() {
        return bufferIdGetter;
    }

    public static MeshBuilder borrowMeshBuilder(PrimitiveDrawMode var0, MeshVertexFormat var1) {
        MeshBuilder var2 = (MeshBuilder) MESH_BUILDER_POOL.poll();
        if (var2 == null) {
            BufferAllocator var3 = getPooledBuffer(1048576);
            var2 = new MeshBuilder(var3, var0, var1, false, ChromaRenderer::returnBuffer);
        } else {
            BufferAllocator var4 = getPooledBuffer(1048576);
            var2.set(var4, var0, var1, false, ChromaRenderer::returnBuffer);
        }

        return var2;
    }

    public static GpuMesh createSmallMesh(
            PrimitiveDrawMode var0, MeshVertexFormat var1, Consumer<MeshBuilder> var2) {
        BufferAllocator var3 = getPooledBuffer(262144);
        MeshBuilder var4 = new MeshBuilder(var3, var0, var1, false, ChromaRenderer::returnBuffer);

        try {
            var2.accept(var4);
        } catch (Exception var6) {
            returnBuffer(var3);
            throw var6;
        }

        return var4.buildNullable();
    }

    public static void beginDrawScope() {
        if (drawScopeDepth++ == 0) {
            MATRIX_PROGRAMS_IN_SCOPE.clear();
        }
    }

    private static long getBufferCapacity(BufferAllocator var0) {
        if (BUFFER_ALLOCATOR_SIZE_FIELD != null && var0 != null) {
            try {
                return BUFFER_ALLOCATOR_SIZE_FIELD.getLong(var0);
            } catch (Exception var2) {
                return -1L;
            }
        } else {
            return -1L;
        }
    }

    public static int getBufferPoolMisses() {
        return bufferPoolMisses;
    }

    public static void initMatrix() {
        if (drawScopeDepth <= 0
                || globalProgram == null
                || MATRIX_PROGRAMS_IN_SCOPE.put(globalProgram, Boolean.TRUE) == null) {
            if (projectionUniform != null) {
                GpuBufferSlice var0 = RenderSystem.getProjectionMatrixBuffer();
                projectionUniform.set(var0);
            }

            if (modelViewUniform != null) {
                modelViewUniform.set(RenderSystem.getModelViewMatrix());
            }
        }
    }

    public static void draw(IMesh var0, boolean var1) {
        draw(Meshes.CUSTOM_BUFFER, var0, var1);
    }

    public static void restoreFramebufferState(ChromaRendererFramebufferState var0) {
        if (var0 != null) {
            GlStateManager._glBindFramebuffer(36009, var0.framebufferId);
            GlStateManager._glBindFramebuffer(36008, var0.readFramebufferId);
            GlStateManager._viewport(
                    var0.viewportX, var0.viewportY, var0.viewportWidth, var0.viewportHeight);
            GlStateCache.invalidateRenderCaches();
        }
    }

    static {
        initialized = false;
        logger = LoggerFactory.getLogger("ChromaRenderer");
        matrixSnippet =
                ShaderSources.IN_JAR
                        .createProgramBuilder(new ProgramSnippet[0])
                        .uniform("ProjMat", UniformType.BUFFER)
                        .uniform("ModelViewMat", UniformType.MATRIX)
                        .buildSnippet();
        scissorStack = new ScissorStack();
        BUFFER_POOL = new ConcurrentLinkedQueue();
        MESH_BUILDER_POOL = new ConcurrentLinkedQueue();
        BUFFER_ALLOCATOR_SIZE_FIELD = resolveBufferAllocatorSizeField();
        MATRIX_PROGRAMS_IN_SCOPE = new IdentityHashMap();
        drawScopeDepth = 0;
        bufferPoolHits = 0;
        bufferPoolMisses = 0;
    }
}
