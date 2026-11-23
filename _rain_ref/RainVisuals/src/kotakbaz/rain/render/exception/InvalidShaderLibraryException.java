package kotakbaz.rain.render.exception;

import kotakbaz.rain.render.shader.ShaderException;

public class InvalidShaderLibraryException extends ShaderException {
    private static final long serialVersionUID = 577228207931063158L;

    public InvalidShaderLibraryException(String var1) {
        super(
                "Illegal argument in library builder.",
                var1,
                new String[] {
                    "You did not specify all the required arguments before building library builder",
                    "The argument you specified in library builder is null"
                },
                new String[] {
                    "Check if you are specifying all arguments when building library builder.",
                    "Check if you are not passing any arguments that are null."
                });
    }
}
