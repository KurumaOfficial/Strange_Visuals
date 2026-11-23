package kotakbaz.rain.render.uniform;

import kotakbaz.rain.render.shader.GlProgram;

import org.joml.Vector2f;
import org.lwjgl.opengl.GL20;

public class Vec2Uniform extends UniformUploader<Vector2f> {
    public Vec2Uniform(String var1, int var2, GlProgram var3) {
        super(var1, var2, var3);
    }

    public void upload() {
        GL20.glUniform2f(this.getLocation(), this.value.x, this.value.y);
    }
}
