package kotakbaz.rain.render.exception;

import kotakbaz.rain.render.shader.ShaderException;

public class MissingShaderLibraryException extends ShaderException {
    private static final long serialVersionUID = 7949722130111886738L;

    public MissingShaderLibraryException(String var1) {
        super(
                "No such shader library error.",
                String.format("Cannot find shader library '%s' in global library list.", var1),
                new String[] {
                    "Incorrect library name", "The library has not been added to global list"
                },
                new String[] {
                    "Make sure you entered the correct library name in shader",
                    "Make sure you add required library to global list before compiling shader"
                });
    }
}
