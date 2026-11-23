package kotakbaz.rain.render.shader;

import kotakbaz.rain.render.exception.RenderErrorPrinter;
import kotakbaz.rain.render.exception.ShaderLibraryLoadException;
import kotakbaz.rain.render.exception.ShaderSourceLoadException;

import java.util.function.Function;

public abstract class ShaderSourceLoader<T> {
    private final Function<T, String> glslContentGetter =
            var1 -> {
                String var2 = null;

                try {
                    var2 = this.getContent((T) var1);
                } catch (Exception var4) {
                    RenderErrorPrinter.printAndExit(new ShaderSourceLoadException(var4));
                }

                return var2;
            };
    private final Function<T, String> shaderLibraryContentGetter =
            var1 -> {
                String var2 = null;

                try {
                    var2 = this.getContent((T) var1);
                } catch (Exception var4) {
                    RenderErrorPrinter.printAndExit(new ShaderLibraryLoadException(var4));
                }

                return var2;
            };

    public ShaderSource createGlslFileEntry(String var1, T var2) {
        return new ShaderSource(var1, (String) this.glslContentGetter.apply(var2));
    }

    public ShaderLibraryBuilder<T> createShaderLibraryBuilder(ProgramSnippet... var1) {
        return new ShaderLibraryBuilder<>(this.shaderLibraryContentGetter, var1);
    }

    public GlProgramBuilder<T> createProgramBuilder(ProgramSnippet... var1) {
        return new GlProgramBuilder(this, var1);
    }

    public abstract String getContent(T var1) throws Exception;
}
