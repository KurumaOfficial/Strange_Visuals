package kotakbaz.rain.render.uniform;

import kotakbaz.rain.render.shader.GlProgram;

import org.joml.Vector3i;
import org.lwjgl.opengl.GL20;

public class IVec3Uniform extends UniformUploader<Vector3i> {
    public IVec3Uniform(String var1, int var2, GlProgram var3) {
        super(var1, var2, var3);
    }

    public void upload() {
        GL20.glUniform3i(
                this.getLocation(),
                ((Vector3i) this.value).x,
                ((Vector3i) this.value).y,
                ((Vector3i) this.value).z);
    }
}
