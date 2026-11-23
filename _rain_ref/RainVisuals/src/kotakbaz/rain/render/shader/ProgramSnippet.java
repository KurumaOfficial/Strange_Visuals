package kotakbaz.rain.render.shader;

import kotakbaz.rain.render.uniform.UniformType;

import java.util.HashMap;

public record ProgramSnippet(
        HashMap<GlShaderType, ShaderSource> shaders, HashMap<String, UniformType<?>> uniforms) {
    public <T> void applyTo(GlProgramBuilder<T> var1) {
        this.shaders.forEach((var1x, var2) -> var1.shader(var2, var1x));
        this.uniforms.forEach(var1::uniform);
    }
}
