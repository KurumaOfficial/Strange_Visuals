package kotakbaz.rain.render.texture;

public enum TextureFiltering {
    MIPMAPPED(9987, 9729, true),
    DEFAULT(9728, 9728, false),
    SMOOTH(9729, 9729, false);

    public final boolean mipmapped;
    public final int magFilter;
    public final int minFilter;

    TextureFiltering(int var3, int var4, boolean var5) {
        this.minFilter = var3;
        this.magFilter = var4;
        this.mipmapped = var5;
    }
}
