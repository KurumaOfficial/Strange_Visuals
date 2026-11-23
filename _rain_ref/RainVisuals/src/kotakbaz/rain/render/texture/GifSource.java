package kotakbaz.rain.render.texture;

import kotakbaz.rain.render.texture.gif.GifDecodeMode;

public interface GifSource {
    public AnimatedTextureFrames load(GifDecodeMode var1) throws Exception;
}
