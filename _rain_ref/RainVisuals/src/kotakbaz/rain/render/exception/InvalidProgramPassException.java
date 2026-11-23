package kotakbaz.rain.render.exception;

import kotakbaz.rain.render.shader.ShaderException;

public class InvalidProgramPassException extends ShaderException {
    private static final long serialVersionUID = 4302183795332301227L;

    public InvalidProgramPassException(String var1) {
        super(
                "Illegal argument in program pass builder.",
                var1,
                new String[] {
                    "You did not specify all the required arguments before building program pass builder",
                    "The argument you specified in program pass builder is null"
                },
                new String[] {
                    "Check if you are specifying all arguments when building program pass builder.",
                    "Check if you are not passing any arguments that are null."
                });
    }
}
