package kotakbaz.rain.render.uniform;

import com.mojang.blaze3d.buffers.GpuBufferSlice;

import kotakbaz.rain.render.ChromaRenderer;
import kotakbaz.rain.render.buffer.BufferTarget;
import kotakbaz.rain.render.buffer.GlBuffer;

import net.minecraft.client.gl.GlGpuBuffer;

import org.lwjgl.opengl.GL32;

import java.util.function.BiConsumer;

public record BufferValueType<T>(BiConsumer<BufferUniform, T> uploadConsumer) {
    public static final BufferValueType<GlGpuBuffer> GL_GPU_BUFFER =
            new BufferValueType<>(
                    (var0, var1) ->
                            GL32.glBindBufferBase(
                                    BufferTarget.UNIFORM_BUFFER.glId,
                                    var0.getBufferIndex(),
                                    ChromaRenderer.getBufferIdGetter().applyAsInt(var1)));
    public static final BufferValueType<GpuBufferSlice> GPU_BUFFER_SLICE =
            new BufferValueType<>(
                    (var0, var1) ->
                            GL32.glBindBufferRange(
                                    BufferTarget.UNIFORM_BUFFER.glId,
                                    var0.getBufferIndex(),
                                    ChromaRenderer.getBufferIdGetter()
                                            .applyAsInt((GlGpuBuffer) var1.buffer()),
                                    var1.offset(),
                                    var1.length()));
    public static final BufferValueType<GlBuffer> GPU_BUFFER =
            new BufferValueType<>(
                    (var0, var1) ->
                            GL32.glBindBufferBase(
                                    BufferTarget.UNIFORM_BUFFER.glId,
                                    var0.getBufferIndex(),
                                    var1.getId()));
}
