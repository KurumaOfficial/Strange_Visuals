package kotakbaz.rain.render.uniform;

import com.mojang.blaze3d.buffers.GpuBufferSlice;

import kotakbaz.rain.render.buffer.GlBuffer;
import kotakbaz.rain.render.exception.MissingUniformException;
import kotakbaz.rain.render.exception.RenderErrorPrinter;
import kotakbaz.rain.render.shader.GlProgram;

import net.minecraft.client.gl.GlGpuBuffer;

import org.lwjgl.opengl.GL31;

public class BufferUniform extends UniformBuffer {
    private final int bufferIndex;
    private BufferValueType<Object> uploader = null;
    private Object buffer = null;

    public void set(GpuBufferSlice var1) {
        this.setUnchecked(BufferValueType.GPU_BUFFER_SLICE, var1);
    }

    public void set(GlGpuBuffer var1) {
        this.setUnchecked(BufferValueType.GL_GPU_BUFFER, var1);
    }

    public void set(GlBuffer var1) {
        this.setUnchecked(BufferValueType.GPU_BUFFER, var1);
    }

    public int getBufferIndex() {
        return this.bufferIndex;
    }

    private <T> void setUnchecked(BufferValueType<T> var1, T var2) {
        this.uploader = (BufferValueType) var1;
        this.buffer = var2;
        this.program.addUpdatedUniform(this);
    }

    public <T> void set(BufferValueType<T> var1, T var2) {
        this.setUnchecked(var1, var2);
    }

    public void upload() {
        if (this.uploader != null) {
            this.uploader.uploadConsumer().accept(this, this.buffer);
        }
    }

    public BufferUniform(String var1, int var2, GlProgram var3) {
        super(var1, var2, var3);
        int var4 = GL31.glGetUniformBlockIndex(var3.getId(), var1);
        if (var4 == -1) {
            RenderErrorPrinter.printAndExit(new MissingUniformException(var1, var3.getName()));
            this.bufferIndex = -1;
        } else {
            this.bufferIndex = var3.getBuffersIndexAmount() + 1;
            var3.setBuffersIndexAmount(this.bufferIndex);
            GL31.glUniformBlockBinding(var3.getId(), var4, this.bufferIndex);
        }
    }
}
