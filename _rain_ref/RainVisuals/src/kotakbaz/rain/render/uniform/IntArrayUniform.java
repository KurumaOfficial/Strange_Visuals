package kotakbaz.rain.render.uniform;

import kotakbaz.rain.render.shader.GlProgram;

import org.lwjgl.opengl.GL20;

public class IntArrayUniform extends UniformUploader<int[]> {
    public void upload() {
        GL20.glUniform1iv(this.getLocation(), (int[]) this.value);
    }

    public IntArrayUniform(String var1, int var2, GlProgram var3) {
        super(var1, var2, var3);
    }
}
