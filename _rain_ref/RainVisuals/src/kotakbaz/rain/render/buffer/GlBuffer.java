package kotakbaz.rain.render.buffer;

import kotakbaz.rain.render.state.BindableResource;

import org.lwjgl.opengl.GL15;

import java.nio.ByteBuffer;

public class GlBuffer implements AutoCloseable, BindableResource {
    private final int id;
    private final BufferTarget target;
    private final BufferUsage usage;
    private boolean closed = false;

    public void unbind() {
        GL15.glBindBuffer(this.target.glId, 0);
    }

    public int getId() {
        return this.id;
    }

    public void upload(ByteBuffer var1) {
        if (this.closed) {
            throw new IllegalStateException("Cannot upload data to a closed GPU buffer");
        }

        this.bind();
        GL15.glBufferData(this.target.glId, var1, this.usage.glId);
        GL15.glBindBuffer(this.target.glId, 0);
    }

    public void close() {
        if (!this.closed) {
            GL15.glDeleteBuffers(this.id);
        }

        this.closed = true;
    }

    public BufferTarget getTarget() {
        return this.target;
    }

    public GlBuffer(ByteBuffer var1, BufferUsage var2, BufferTarget var3) {
        this.id = GL15.glGenBuffers();
        this.usage = var2;
        this.target = var3;
        this.upload(var1);
    }

    public void bind() {
        GL15.glBindBuffer(this.target.glId, this.id);
    }

    public BufferUsage getUsage() {
        return this.usage;
    }
}
