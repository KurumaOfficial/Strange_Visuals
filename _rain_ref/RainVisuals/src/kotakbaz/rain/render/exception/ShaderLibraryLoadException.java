package kotakbaz.rain.render.exception;

import kotakbaz.rain.render.shader.ShaderException;

public class ShaderLibraryLoadException extends ShaderException {
    private static final long serialVersionUID = -6809337209489732866L;

    public ShaderLibraryLoadException(Exception var1) {
        super(
                "Load library content error.",
                "Cannot load library content. Reason:\n".concat(var1.getMessage()),
                new String[] {
                    "Error in content loader", "Inability to access content", "Another error"
                },
                new String[] {
                    "Make sure your content loader is working properly (if you are using a custom loader)",
                    "Make sure you store or have access to the library content",
                    "Check out the details"
                });
    }
}
