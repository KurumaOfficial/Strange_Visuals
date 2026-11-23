package kotakbaz.rain.render.buffer;

public enum IndexType {
    SHORT(2, 5123),
    INT(4, 5125);

    public final int glId;
    public final int bytes;

    public static IndexType smallestFor(int var0) {
        return (var0 & -65536) != 0 ? INT : SHORT;
    }

    IndexType(int var3, int var4) {
        this.bytes = var3;
        this.glId = var4;
    }
}
