package kotakbaz.rain.render.texture;

import java.nio.ByteBuffer;

public class TexturePixels {
    private final TextureColorMode colorMode;
    private final TextureWrapping wrapping;
    private final ByteBuffer pixels;
    private final boolean usingStb;
    private final int width;
    private final int height;
    private final TextureFiltering filtering;

    public TextureColorMode getColorMode() {
        return this.colorMode;
    }

    public TexturePixels(
            ByteBuffer var1,
            int var2,
            int var3,
            TextureColorMode var4,
            TextureFiltering var5,
            TextureWrapping var6,
            boolean var7) {
        this.pixels = var1;
        this.width = var2;
        this.height = var3;
        this.colorMode = var4;
        this.filtering = var5;
        this.wrapping = var6;
        this.usingStb = var7;
    }

    public int getWidth() {
        return this.width;
    }

    public boolean isUsingStb() {
        return this.usingStb;
    }

    public TextureFiltering getFiltering() {
        return this.filtering;
    }

    public ByteBuffer getPixels() {
        return this.pixels;
    }

    public TextureWrapping getWrapping() {
        return this.wrapping;
    }

    public int getHeight() {
        return this.height;
    }
}
