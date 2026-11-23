package kotakbaz.rain.render.exception;

import kotakbaz.rain.render.shader.ShaderException;

public class ShaderCompileException extends ShaderException {
    private static final long serialVersionUID = -3115145506278122458L;

    public ShaderCompileException(String var1, String var2) {
        super(
                "Compile shader error",
                String.format("Error compiling shader '%s', reason:\n%s", var1, var2),
                new String[] {"Error in shader structure", "Out of GPU Memory (Very Rare)"},
                new String[] {
                    "Check the shader structure for errors and fix them",
                    "Make sure you are not overloading the GPU memory (e.g. by loading something into the GPU in a infinity loop)"
                });
    }
}
