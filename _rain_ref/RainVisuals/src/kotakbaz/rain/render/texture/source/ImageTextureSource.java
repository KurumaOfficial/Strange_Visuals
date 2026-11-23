package kotakbaz.rain.render.texture.source;

import kotakbaz.rain.render.texture.TextureBuffers;
import kotakbaz.rain.render.texture.TextureColorMode;
import kotakbaz.rain.render.texture.TextureFiltering;
import kotakbaz.rain.render.texture.TexturePixels;
import kotakbaz.rain.render.texture.TextureSource;
import kotakbaz.rain.render.texture.TextureWrapping;

import org.lwjgl.system.MemoryUtil;

import java.awt.image.BufferedImage;
import java.nio.ByteBuffer;

public class ImageTextureSource extends TextureSource<BufferedImage> {
    @Override
    public TexturePixels load(
            BufferedImage bufferedImage,
            TextureColorMode textureColorMode,
            TextureFiltering textureFiltering,
            TextureWrapping textureWrapping)
            throws Exception {
        int[] nArray = new int[bufferedImage.getWidth() * bufferedImage.getHeight()];
        bufferedImage.getRGB(
                0,
                0,
                bufferedImage.getWidth(),
                bufferedImage.getHeight(),
                nArray,
                0,
                bufferedImage.getWidth());
        ByteBuffer byteBuffer =
                MemoryUtil.memAlloc(bufferedImage.getWidth() * bufferedImage.getHeight() * 4);
        for (int i = 0; i < bufferedImage.getHeight(); ++i) {
            for (int j = 0; j < bufferedImage.getWidth(); ++j) {
                int n = nArray[i * bufferedImage.getWidth() + j];
                byteBuffer.put(TextureBuffers.getRed(n));
                byteBuffer.put(TextureBuffers.getGreen(n));
                byteBuffer.put(TextureBuffers.getBlue(n));
                byteBuffer.put(TextureBuffers.getAlpha(n));
            }
        }
        byteBuffer.flip();
        TexturePixels texturePixels =
                new TexturePixels(
                        byteBuffer,
                        bufferedImage.getWidth(),
                        bufferedImage.getHeight(),
                        textureColorMode,
                        textureFiltering,
                        textureWrapping,
                        false);
        return texturePixels;
    }

    public ImageTextureSource() {
        super();
    }
}
