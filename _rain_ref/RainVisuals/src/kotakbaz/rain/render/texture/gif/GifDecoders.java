package kotakbaz.rain.render.texture.gif;

import kotakbaz.rain.render.texture.GifFrames;

import java.awt.Graphics;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.imageio.stream.ImageInputStream;

public class GifDecoders {
    public static GifFrames decompileFull(ImageInputStream imageInputStream) throws IOException {
        ArrayList<BufferedImage> arrayList = new ArrayList<BufferedImage>();
        GifFrames gifFrames = GifDecoders.decompileDeltas(imageInputStream);
        List<BufferedImage> list = gifFrames.images;
        arrayList.add(list.removeFirst());
        for (BufferedImage bufferedImage : list) {
            BufferedImage bufferedImage2 =
                    new BufferedImage(
                            ((BufferedImage) arrayList.getFirst()).getWidth(),
                            ((BufferedImage) arrayList.getFirst()).getHeight(),
                            1);
            Graphics graphics = bufferedImage2.getGraphics();
            graphics.drawImage((Image) arrayList.getLast(), 0, 0, null);
            graphics.drawImage(bufferedImage, 0, 0, null);
            arrayList.add(bufferedImage2);
        }
        return new GifFrames(arrayList, gifFrames.updateDelay);
    }

    public static GifFrames decompileDeltas(ImageInputStream imageInputStream) throws IOException {
        ArrayList<BufferedImage> arrayList = new ArrayList<BufferedImage>();
        GifImageReader gifImageReader = new GifImageReader(new GifImageReaderProvider());
        gifImageReader.setInput(imageInputStream);
        for (int i = 0; i < gifImageReader.getNumImages(true); ++i) {
            arrayList.add(gifImageReader.read(i));
        }
        return new GifFrames(
                arrayList, ((GifImageMetadata) gifImageReader.getImageMetadata((int) 0)).delayTime);
    }

    public GifDecoders() {
        super();
    }
}
