package kotakbaz.rain.render.uniform;

import kotakbaz.rain.render.shader.GlProgram;

import org.joml.Vector4f;
import org.lwjgl.opengl.GL20;

public class Vec4Uniform extends UniformUploader<Vector4f> {
    public Vec4Uniform(String var1, int var2, GlProgram var3) {
        super(var1, var2, var3);
    }

    public void upload() {
        GL20.glUniform4f(
                this.getLocation(),
                ((Vector4f) this.value).x,
                ((Vector4f) this.value).y,
                ((Vector4f) this.value).z,
                ((Vector4f) this.value).w);
    }
}
