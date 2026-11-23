package kotakbaz.rain.render.uniform;

import kotakbaz.rain.render.shader.GlProgram;

import org.lwjgl.opengl.GL20;

public class IntUniform extends UniformUploader<Integer> {
    public IntUniform(String var1, int var2, GlProgram var3) {
        super(var1, var2, var3);
    }

    public void upload() {
        GL20.glUniform1i(this.getLocation(), (Integer) this.value);
    }
}
