package kotakbaz.rain.render.uniform;

import kotakbaz.rain.render.shader.GlProgram;

import org.joml.Vector4i;
import org.lwjgl.opengl.GL20;

public class IVec4Uniform extends UniformUploader<Vector4i> {
    public void upload() {
        GL20.glUniform4i(
                this.getLocation(), this.value.x, this.value.y, this.value.z, this.value.w);
    }

    public IVec4Uniform(String var1, int var2, GlProgram var3) {
        super(var1, var2, var3);
    }
}
