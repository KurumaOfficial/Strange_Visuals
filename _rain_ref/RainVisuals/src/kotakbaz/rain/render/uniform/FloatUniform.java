package kotakbaz.rain.render.uniform;

import kotakbaz.rain.render.shader.GlProgram;

import org.lwjgl.opengl.GL20;

public class FloatUniform extends UniformUploader<Float> {
    private boolean hasPrimitiveValue;
    private float primitiveValue;

    public void set(float var1) {
        this.primitiveValue = var1;
        this.hasPrimitiveValue = true;
        this.program.addUpdatedUniform(this);
    }

    public FloatUniform(String var1, int var2, GlProgram var3) {
        super(var1, var2, var3);
    }

    public void upload() {
        GL20.glUniform1f(
                this.getLocation(), this.hasPrimitiveValue ? this.primitiveValue : this.value);
    }

    public void set(Float var1) {
        this.primitiveValue = var1;
        this.hasPrimitiveValue = true;
        this.program.addUpdatedUniform(this);
    }
}
