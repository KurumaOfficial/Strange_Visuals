package kotakbaz.rain.render.exception;

import kotakbaz.rain.render.shader.ShaderException;

public class InvalidProgramBuilderException extends ShaderException {
    private static final long serialVersionUID = 6021165256752908695L;

    public InvalidProgramBuilderException(String var1) {
        super(
                "Illegal argument in program builder.",
                var1,
                new String[] {
                    "You did not specify all the required arguments before building program builder",
                    "The argument you specified in program builder is null"
                },
                new String[] {
                    "Check if you are specifying all arguments when building library builder.",
                    "Check if you are not passing any arguments that are null."
                });
    }
}
