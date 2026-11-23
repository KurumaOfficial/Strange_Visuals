package kotakbaz.rain.render.uniform;

import kotakbaz.rain.render.shader.GlProgram;

import org.joml.Vector2i;
import org.lwjgl.opengl.GL20;

public class IVec2Uniform extends UniformUploader<Vector2i> {
    public IVec2Uniform(String var1, int var2, GlProgram var3) {
        super(var1, var2, var3);
    }

    public void upload() {
        GL20.glUniform2i(this.getLocation(), ((Vector2i) this.value).x, ((Vector2i) this.value).y);
    }
}
