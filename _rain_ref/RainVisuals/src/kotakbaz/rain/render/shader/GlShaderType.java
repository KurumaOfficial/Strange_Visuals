package kotakbaz.rain.render.shader;

public enum GlShaderType {
    TessellateControl(36488),
    Geometry(36313),
    Fragment(35632),
    Compute(37305),
    Vertex(35633),
    TessellateEvaluation(36487);

    public final int glId;

    GlShaderType(int var3) {
        this.glId = var3;
    }
}
