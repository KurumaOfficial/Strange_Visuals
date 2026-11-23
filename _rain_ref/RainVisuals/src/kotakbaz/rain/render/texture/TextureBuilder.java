package kotakbaz.rain.render.texture;

public class TextureBuilder<T> {
    private final TextureSource<T> loader;
    private T path;
    private TextureFiltering filtering;
    private TextureColorMode colorMode;
    private String name = null;
    private TextureWrapping wrapping;

    public TextureBuilder(TextureSource<T> var1) {
        this.path = null;
        this.colorMode = TextureColorMode.RGBA;
        this.filtering = null;
        this.wrapping = null;
        this.loader = var1;
    }

    public TextureBuilder<T> wrapping(TextureWrapping var1) {
        this.wrapping = var1;
        return this;
    }

    public TextureBuilder<T> filtering(TextureFiltering var1) {
        this.filtering = var1;
        return this;
    }

    public RainGlTexture build() {
        try {
            this.checkArguments();
            return RainGlTexture.of(
                    this.name,
                    this.loader.load(this.path, this.colorMode, this.filtering, this.wrapping));
        } catch (Exception var2) {
            throw new UnsupportedOperationException(var2);
        }
    }

    private void checkArguments() {
        if (this.name == null) {
            throw new IllegalArgumentException("Name cannot be null.");
        }

        if (this.loader == null) {
            throw new IllegalArgumentException(
                    String.format("Loader in texture '%s' cannot be null.", this.name));
        }

        if (this.path == null) {
            throw new IllegalArgumentException(
                    String.format("Path in texture '%s' cannot be null.", this.name));
        }

        if (this.colorMode == null) {
            throw new IllegalArgumentException(
                    String.format("ColorMode in texture '%s' cannot be null.", this.name));
        }

        if (this.filtering == null) {
            throw new IllegalArgumentException(
                    String.format("TextureFiltering in texture '%s' cannot be null.", this.name));
        }

        if (this.wrapping == null) {
            throw new IllegalArgumentException(
                    String.format("TextureWrapping in texture '%s' cannot be null.", this.name));
        }
    }

    public TextureBuilder<T> path(T var1) {
        this.path = (T) var1;
        return this;
    }

    public TextureBuilder<T> colorMode(TextureColorMode var1) {
        this.colorMode = var1;
        return this;
    }

    public TextureBuilder<T> name(String var1) {
        this.name = var1;
        return this;
    }
}
