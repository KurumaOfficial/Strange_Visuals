package kotakbaz.rain.render.shader;

import kotakbaz.rain.render.exception.DuplicateShaderException;
import kotakbaz.rain.render.exception.DuplicateUniformException;
import kotakbaz.rain.render.exception.InvalidProgramBuilderException;
import kotakbaz.rain.render.exception.RenderErrorPrinter;
import kotakbaz.rain.render.uniform.UniformBuffer;
import kotakbaz.rain.render.uniform.UniformType;

import java.util.ArrayList;
import java.util.HashMap;

public class GlProgramBuilder<T> {
    private final HashMap<String, UniformType<?>> uniforms;
    private final HashMap<GlShaderType, ShaderSource> shaders = new HashMap();
    private final ShaderSourceLoader<T> loader;
    private final ProgramSnippet[] snippets;
    private String name;

    public ProgramSnippet buildSnippet() {
        return new ProgramSnippet(this.shaders, this.uniforms);
    }

    public GlProgramBuilder<T> shader(String var1, T var2, GlShaderType var3) {
        if (this.shaders.containsKey(var3)) {
            RenderErrorPrinter.printAndExit(
                    new DuplicateShaderException(
                            var1, var3, ((ShaderSource) this.shaders.get(var3)).name()));
        }

        this.shaders.put(var3, this.loader.createGlslFileEntry(var1, var2));
        return this;
    }

    public GlProgramBuilder<T> name(String var1) {
        this.name = var1;
        return this;
    }

    public GlProgramBuilder<T> shader(ShaderSource var1, GlShaderType var2) {
        if (this.shaders.containsKey(var2)) {
            RenderErrorPrinter.printAndExit(
                    new DuplicateShaderException(
                            var1.name(), var2, ((ShaderSource) this.shaders.get(var2)).name()));
        }

        this.shaders.put(var2, var1);
        return this;
    }

    public GlProgram build() {
        if (this.name == null) {
            RenderErrorPrinter.printAndExit(
                    new InvalidProgramBuilderException("Missing name in program builder."));
        }

        if (!this.shaders.containsKey(GlShaderType.Compute)) {
            if (!this.shaders.containsKey(GlShaderType.Vertex)) {
                RenderErrorPrinter.printAndExit(
                        new InvalidProgramBuilderException(
                                String.format(
                                        "Missing vertex shader in program '%s'.", this.name)));
            }

            if (!this.shaders.containsKey(GlShaderType.Fragment)) {
                RenderErrorPrinter.printAndExit(
                        new InvalidProgramBuilderException(
                                String.format(
                                        "Missing fragment shader in program '%s'.", this.name)));
            }
        }

        ArrayList var1 = new ArrayList();
        this.shaders.forEach((var1x, var2) -> var1.add(ShaderCompiler.compileShader(var2, var1x)));
        return ShaderCompiler.compileProgram(this.name, var1, this.snippets, this.uniforms);
    }

    public <S extends UniformBuffer> GlProgramBuilder<T> uniform(String var1, UniformType<S> var2) {
        if (this.uniforms.containsKey(var1)) {
            RenderErrorPrinter.printAndExit(new DuplicateUniformException(var1));
        }

        this.uniforms.put(var1, var2);
        return this;
    }

    public GlProgramBuilder(ShaderSourceLoader<T> var1, ProgramSnippet... var2) {
        this.uniforms = new HashMap();

        for (ProgramSnippet var6 : var2) {
            var6.applyTo(this);
        }

        this.loader = var1;
        this.snippets = var2;
    }

    public GlProgramBuilder<T> sampler(String var1) {
        this.uniform(var1, UniformType.SAMPLER);
        return this;
    }
}
