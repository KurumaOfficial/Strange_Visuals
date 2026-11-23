package kotakbaz.rain.render.exception;

import kotakbaz.rain.render.shader.ShaderException;

public class ProgramLinkException extends ShaderException {
    private static final long serialVersionUID = -8371118021144864550L;

    public ProgramLinkException(String var1, String var2) {
        super(
                "Compile program error.",
                String.format("Error compiling program '%s', reason:\n%s", var1, var2),
                new String[] {
                    "Renderer malfunction",
                    "OpenGL malfunction (Very Rare)",
                    "Out of GPU Memory (Very Rare)"
                },
                new String[] {
                    "Contact Ferra13671",
                    "Check the integrity of the OpenGL library",
                    "Make sure you are not overloading the GPU memory (e.g. by loading something into the GPU in a infinity loop)"
                });
    }
}
