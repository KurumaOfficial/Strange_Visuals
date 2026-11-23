package kotakbaz.rain.render.shader;

import kotakbaz.rain.render.uniform.UniformType;

import java.util.HashMap;

public record GlShaderLibrary(
        ShaderSource libraryEntry, HashMap<String, UniformType<?>> uniforms) {}
