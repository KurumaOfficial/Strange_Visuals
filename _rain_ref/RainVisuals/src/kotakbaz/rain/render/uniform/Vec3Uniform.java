package kotakbaz.rain.render.uniform;

import kotakbaz.rain.render.shader.GlProgram;

import org.joml.Vector3f;
import org.lwjgl.opengl.GL20;

public class Vec3Uniform extends UniformUploader<Vector3f> {
    public Vec3Uniform(String var1, int var2, GlProgram var3) {
        super(var1, var2, var3);
    }

    public void upload() {
        GL20.glUniform3f(
                this.getLocation(),
                ((Vector3f) this.value).x,
                ((Vector3f) this.value).y,
                ((Vector3f) this.value).z);
    }
}
