package kotakbaz.rain.render.texture;

import kotakbaz.rain.render.texture.gif.GifDecodeMode;

public class GifBuilder {
    private GifSource loader;
    private String name = null;
    private GifDecodeMode decompileMode;

    private void checkArguments() {
        if (this.name == null) {
            throw new IllegalArgumentException("Name cannot be null.");
        }

        if (this.loader == null) {
            throw new IllegalArgumentException(
                    String.format("Loader in gif '%s' cannot be null.", this.name));
        }

        if (this.decompileMode == null) {
            throw new IllegalArgumentException(
                    String.format("DecompileMode in gif '%s' cannot be null.", this.name));
        }
    }

    public AnimatedGlTexture build() {
        try {
            this.checkArguments();
            return AnimatedGlTexture.of(this.name, this.loader.load(this.decompileMode));
        } catch (Exception var2) {
            throw new UnsupportedOperationException(var2);
        }
    }

    public static GifBuilder builder() {
        return new GifBuilder();
    }

    public GifBuilder loader(GifSource var1) {
        this.loader = var1;
        return this;
    }

    public GifBuilder name(String var1) {
        this.name = var1;
        return this;
    }

    private GifBuilder() {
        this.loader = null;
    }

    public GifBuilder decompileMode(GifDecodeMode var1) {
        this.decompileMode = var1;
        return this;
    }
}
