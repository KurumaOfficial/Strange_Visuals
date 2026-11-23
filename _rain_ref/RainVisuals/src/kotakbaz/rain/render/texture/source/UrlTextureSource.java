package kotakbaz.rain.render.texture.source;

import kotakbaz.rain.render.texture.TextureColorMode;
import kotakbaz.rain.render.texture.TextureFiltering;
import kotakbaz.rain.render.texture.TexturePixels;
import kotakbaz.rain.render.texture.TextureSource;
import kotakbaz.rain.render.texture.TextureSources;
import kotakbaz.rain.render.texture.TextureWrapping;

import java.net.URL;

public class UrlTextureSource extends TextureSource<URL> {
    @Override
    public TexturePixels load(
            URL uRL,
            TextureColorMode textureColorMode,
            TextureFiltering textureFiltering,
            TextureWrapping textureWrapping)
            throws Exception {
        return TextureSources.INPUT_STREAM.load(
                uRL.openStream(), textureColorMode, textureFiltering, textureWrapping);
    }

    public UrlTextureSource() {
        super();
    }
}
