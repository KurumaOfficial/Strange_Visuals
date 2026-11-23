package kotakbaz.rain.render.texture;

public abstract class TextureSource<T> {
    public abstract TexturePixels load(
            T var1, TextureColorMode var2, TextureFiltering var3, TextureWrapping var4)
            throws Exception;

    public TextureBuilder<T> createTextureBuilder() {
        return new TextureBuilder<>(this);
    }
}
