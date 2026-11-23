package kotakbaz.rain.render.exception;

import kotakbaz.rain.render.shader.ShaderException;

public class BufferTargetException extends ShaderException {
    private static final long serialVersionUID = -1616138098256794198L;

    public BufferTargetException(int var1, int var2) {
        super(
                "Wrong gpu buffer target.",
                String.format(
                        "The received gpu buffer has target '%s', but '%s' was expected..",
                        var1, var2),
                new String[] {
                    "You are giving the method that caused the error an wrong gpu buffer"
                },
                new String[] {
                    "Recheck the method call that caused the error and fix the buffer issue"
                });
    }
}
