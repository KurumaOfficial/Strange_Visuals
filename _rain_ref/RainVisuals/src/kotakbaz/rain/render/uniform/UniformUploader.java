package kotakbaz.rain.render.uniform;

import kotakbaz.rain.render.shader.GlProgram;

public abstract class UniformUploader<T> extends UniformBuffer {
    protected T value = (T) null;

    public void set(T var1) {
        this.value = (T) var1;
        this.program.addUpdatedUniform(this);
    }

    public UniformUploader(String var1, int var2, GlProgram var3) {
        super(var1, var2, var3);
    }
}
