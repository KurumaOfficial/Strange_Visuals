package kotakbaz.rain.render.shader;

import kotakbaz.rain.render.exception.DuplicateUniformException;
import kotakbaz.rain.render.exception.InvalidShaderLibraryException;
import kotakbaz.rain.render.exception.RenderErrorPrinter;
import kotakbaz.rain.render.uniform.UniformBuffer;
import kotakbaz.rain.render.uniform.UniformType;

import java.util.HashMap;
import java.util.function.Function;

public class ShaderLibraryBuilder<T> {
    private final Function<T, String> contentGetter;
    private final HashMap<String, UniformType<?>> uniforms = new HashMap();
    private T libraryPath;
    private String name;

    public ShaderLibraryBuilder<T> name(String var1) {
        this.name = var1;
        return this;
    }

    public ShaderLibraryBuilder<T> library(T var1) {
        this.libraryPath = (T) var1;
        return this;
    }

    public <S extends UniformBuffer> ShaderLibraryBuilder<T> uniform(
            String var1, UniformType<S> var2) {
        if (this.uniforms.containsKey(var1)) {
            RenderErrorPrinter.printAndExit(new DuplicateUniformException(var1));
        }

        this.uniforms.put(var1, var2);
        return this;
    }

    public ShaderLibraryBuilder<T> sampler(String var1) {
        this.uniform(var1, UniformType.SAMPLER);
        return this;
    }

    public ShaderLibraryBuilder(Function<T, String> var1, ProgramSnippet... var2) {
        for (ProgramSnippet var6 : var2) {
            var6.uniforms().forEach(this::uniform);
        }

        this.contentGetter = var1;
    }

    public GlShaderLibrary build() {
        if (this.name == null) {
            RenderErrorPrinter.printAndExit(
                    new InvalidShaderLibraryException("Missing name in shader library builder."));
        }

        if (this.libraryPath == null) {
            RenderErrorPrinter.printAndExit(
                    new InvalidShaderLibraryException(
                            String.format("Missing libraryPath in library '%s'.", this.name)));
        }

        return new GlShaderLibrary(
                new ShaderSource(this.name, (String) this.contentGetter.apply(this.libraryPath)),
                this.uniforms);
    }
}
