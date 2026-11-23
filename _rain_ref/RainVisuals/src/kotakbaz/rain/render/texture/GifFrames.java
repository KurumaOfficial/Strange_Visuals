package kotakbaz.rain.render.texture;

import java.awt.image.BufferedImage;
import java.util.List;

public class GifFrames {
    public final List<BufferedImage> images;
    public final int updateDelay;

    public GifFrames(List<BufferedImage> var1, int var2) {
        this.images = var1;
        this.updateDelay = var2;
    }
}
