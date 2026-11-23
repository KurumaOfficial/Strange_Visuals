package kotakbaz.rain.render.exception;

import kotakbaz.rain.render.shader.ShaderException;

public class MissingUniformException extends ShaderException {
    private static final long serialVersionUID = 1079198928491527937L;

    public MissingUniformException(String var1, String var2) {
        super(
                "No such uniform error.",
                String.format("Cannot find uniform '%s' in program '%s'.", var1, var2),
                new String[] {
                    "The uniform added to the program schema is not present in program itself",
                    "You are trying to find a uniform that is not in the program schema"
                },
                new String[] {
                    "Make sure the uniform is in both schema and program",
                    "Make sure you are search the right uniform and have not made a mistake in its name"
                });
    }
}
