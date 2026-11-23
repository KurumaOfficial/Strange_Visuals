package kotakbaz.rain.render.exception;

import kotakbaz.rain.render.shader.GlShaderType;
import kotakbaz.rain.render.shader.ShaderException;

public class DuplicateShaderException extends ShaderException {
    private static final long serialVersionUID = -4075887372988299959L;

    public DuplicateShaderException(String var1, GlShaderType var2, String var3) {
        super(
                "Double shader addition in program builder.",
                String.format(
                        "An attempt was made to add shader '%s' with type '%s', while shader '%s' with the same type had already been added.",
                        var1, var2.name(), var3),
                new String[] {
                    "Your program builder has an invalid structure.",
                    "You have added a program snippet to the program builder that already adds a shader of the required type."
                },
                new String[] {
                    "Check that your program builder structure is correct.",
                    "Check the program snippets you add to the program builder."
                });
    }
}
