package kotakbaz.rain.render.exception;

import kotakbaz.rain.render.shader.ShaderException;

public class ShaderSourceLoadException extends ShaderException {
    private static final long serialVersionUID = -4206273236678422364L;

    public ShaderSourceLoadException(Exception var1) {
        super(
                "Load glsl content error.",
                "Cannot load glsl content. Reason:\n".concat(var1.getMessage()),
                new String[] {
                    "Error in content loader", "Inability to access content", "Another error"
                },
                new String[] {
                    "Make sure your content loader is working properly (if you are using a custom loader)",
                    "Make sure you store or have access to the glsl content",
                    "Check out the details"
                });
    }
}
