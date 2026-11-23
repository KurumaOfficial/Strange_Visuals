package kotakbaz.rain.render.texture;

public enum TextureColorMode {
    RGB(6407),
    RGBA(6408);

    public final int glId;

    TextureColorMode(int var3) {
        this.glId = var3;
    }
}
