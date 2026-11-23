package kotakbaz.rain.render.uniform;

import kotakbaz.rain.render.shader.GlProgram;

public abstract class UniformBuffer implements AutoCloseable {
    protected final String name;
    protected final int location;
    protected final GlProgram program;

    public String getName() {
        return this.name;
    }

    public int getLocation() {
        return this.location;
    }

    public abstract void upload();

    public void close() {}

    public UniformBuffer(String var1, int var2, GlProgram var3) {
        this.name = var1;
        this.location = var2;
        this.program = var3;
    }

    public GlProgram getProgram() {
        return this.program;
    }
}
