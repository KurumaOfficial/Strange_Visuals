package kotakbaz.rain.render.texture.source;

import kotakbaz.rain.render.shader.GlslFile;
import kotakbaz.rain.render.texture.TextureColorMode;
import kotakbaz.rain.render.texture.TextureFiltering;
import kotakbaz.rain.render.texture.TexturePixels;
import kotakbaz.rain.render.texture.TextureSource;
import kotakbaz.rain.render.texture.TextureSources;
import kotakbaz.rain.render.texture.TextureWrapping;

public class ResourceTextureSource extends TextureSource<GlslFile> {
    @Override
    public TexturePixels load(
            GlslFile glslFile,
            TextureColorMode textureColorMode,
            TextureFiltering textureFiltering,
            TextureWrapping textureWrapping)
            throws Exception {
        return TextureSources.INPUT_STREAM.load(
                glslFile.getPathMode().streamCreateFunction.apply(glslFile.getPath()),
                textureColorMode,
                textureFiltering,
                textureWrapping);
    }

    public ResourceTextureSource() {
        super();
    }
}
