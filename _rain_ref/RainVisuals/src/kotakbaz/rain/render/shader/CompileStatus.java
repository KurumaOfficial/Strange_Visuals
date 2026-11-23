package kotakbaz.rain.render.shader;

public enum CompileStatus {
    SUCCESSFUL(1),
    FAILURE(0);

    public final int id;

    public static CompileStatus fromStatusId(int var0) {
        for (CompileStatus var4 : values()) {
            if (var4.id == var0) {
                return var4;
            }
        }

        return null;
    }

    CompileStatus(int var3) {
        this.id = var3;
    }
}
