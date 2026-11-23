package kotakbaz.rain.render.buffer;

public enum BufferUsage {
    STATIC_COPY(35046),
    STATIC_READ(35045),
    STREAM_READ(35041),
    STATIC_DRAW(35044),
    STREAM_DRAW(35040),
    STREAM_COPY(35042),
    DYNAMIC_DRAW(35048),
    DYNAMIC_COPY(35050),
    DYNAMIC_READ(35049);

    public final int glId;

    BufferUsage(int var3) {
        this.glId = var3;
    }
}
