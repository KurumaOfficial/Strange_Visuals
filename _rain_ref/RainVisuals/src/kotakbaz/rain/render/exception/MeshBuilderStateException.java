package kotakbaz.rain.render.exception;

import kotakbaz.rain.render.shader.ShaderException;

public class MeshBuilderStateException extends ShaderException {
    private static final long serialVersionUID = 6447527243741543095L;

    public MeshBuilderStateException(String var1, String[] var2, String[] var3) {
        super("Illegal MeshBuilder state.", var1, var2, var3);
    }
}
