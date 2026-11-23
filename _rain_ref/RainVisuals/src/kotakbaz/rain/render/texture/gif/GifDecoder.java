package kotakbaz.rain.render.texture.gif;

import kotakbaz.rain.render.texture.GifFrames;

import javax.imageio.stream.ImageInputStream;

public interface GifDecoder {
    public GifFrames decompile(ImageInputStream var1) throws Exception;
}
