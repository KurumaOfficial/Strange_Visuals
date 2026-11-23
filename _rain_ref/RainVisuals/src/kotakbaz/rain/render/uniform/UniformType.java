package kotakbaz.rain.render.uniform;

import kotakbaz.rain.render.shader.GlProgram;

import org.apache.commons.lang3.function.TriFunction;

public record UniformType<T extends UniformBuffer>(
        Class<T> clazz, TriFunction<String, Integer, GlProgram, UniformBuffer> uniformCreator) {
    public static final UniformType<MatrixUniformBuffer> MATRIX;
    public static final UniformType<IVec4Uniform> IVEC4;
    public static final UniformType<Vec2Uniform> VEC2;
    public static final UniformType<IntUniform> INT;
    public static final UniformType<BufferUniform> BUFFER;
    public static final UniformType<FloatArrayUniform> FLOAT_ARRAY;
    public static final UniformType<IVec3Uniform> IVEC3;
    public static final UniformType<IVec2Uniform> IVEC2;
    public static final UniformType<Vec3Uniform> VEC3;
    public static final UniformType<SamplerUniform> SAMPLER;
    public static final UniformType<IntArrayUniform> INT_ARRAY;
    public static final UniformType<FloatUniform> FLOAT;
    public static final UniformType<Vec4Uniform> VEC4;

    static {
        INT = new UniformType<>(IntUniform.class, IntUniform::new);
        FLOAT = new UniformType<>(FloatUniform.class, FloatUniform::new);
        INT_ARRAY = new UniformType<>(IntArrayUniform.class, IntArrayUniform::new);
        FLOAT_ARRAY = new UniformType<>(FloatArrayUniform.class, FloatArrayUniform::new);
        VEC2 = new UniformType<>(Vec2Uniform.class, Vec2Uniform::new);
        VEC3 = new UniformType<>(Vec3Uniform.class, Vec3Uniform::new);
        VEC4 = new UniformType<>(Vec4Uniform.class, Vec4Uniform::new);
        IVEC2 = new UniformType<>(IVec2Uniform.class, IVec2Uniform::new);
        IVEC3 = new UniformType<>(IVec3Uniform.class, IVec3Uniform::new);
        IVEC4 = new UniformType<>(IVec4Uniform.class, IVec4Uniform::new);
        MATRIX = new UniformType<>(MatrixUniformBuffer.class, MatrixUniformBuffer::new);
        BUFFER = new UniformType<>(BufferUniform.class, BufferUniform::new);
        SAMPLER = new UniformType<>(SamplerUniform.class, SamplerUniform::new);
    }
}
