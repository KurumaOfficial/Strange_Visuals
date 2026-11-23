package kotakbaz.rain.render.uniform;

import kotakbaz.rain.render.shader.GlProgram;

import org.lwjgl.opengl.GL20;

public class FloatArrayUniform extends UniformUploader<float[]> {
    public void upload() {
        GL20.glUniform1fv(this.getLocation(), (float[]) this.value);
    }

    public FloatArrayUniform(String var1, int var2, GlProgram var3) {
        super(var1, var2, var3);
    }
}
