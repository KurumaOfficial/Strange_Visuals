package kotakbaz.rain.render.uniform;

import kotakbaz.rain.render.shader.GlProgram;

import org.joml.Matrix4f;
import org.lwjgl.opengl.GL20;
import org.lwjgl.system.MemoryUtil;

import java.nio.FloatBuffer;

public class MatrixUniformBuffer extends UniformBuffer {
    private final FloatBuffer buffer = MemoryUtil.memAllocFloat(16);
    private final Matrix4f cachedValue = new Matrix4f();
    private boolean initialized = false;
    private boolean closed = false;

    public MatrixUniformBuffer(String var1, int var2, GlProgram var3) {
        super(var1, var2, var3);
    }

    public void upload() {
        GL20.glUniformMatrix4fv(this.getLocation(), false, this.buffer);
    }

    public void set(Matrix4f var1) {
        if (!this.initialized || !this.cachedValue.equals(var1)) {
            this.cachedValue.set(var1);
            this.initialized = true;
            var1.get(this.buffer);
            this.program.addUpdatedUniform(this);
        }
    }

    public void close() {
        if (!this.closed) {
            MemoryUtil.memFree(this.buffer);
            this.closed = true;
        }
    }
}
