package kotakbaz.rain.render.exception;

import kotakbaz.rain.render.shader.ShaderException;

public class InvalidVertexFormatException extends ShaderException {
    private static final long serialVersionUID = 8335265683030650497L;

    public InvalidVertexFormatException(String var1) {
        super(
                "Bad vertex structure.",
                var1 + "",
                new String[] {
                    "When building vertex in VertexBuilder, you missed one or more elements."
                },
                new String[] {"Check your vertex building method and fix it."});
    }
}
