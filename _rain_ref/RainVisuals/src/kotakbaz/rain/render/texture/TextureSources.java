package kotakbaz.rain.render.texture;

import kotakbaz.rain.render.shader.GlslFile;

import org.lwjgl.stb.STBImage;
import org.lwjgl.system.MemoryUtil;

import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.concurrent.atomic.AtomicReference;

public final class TextureSources {
    public static TextureSource<URL> URL;
    public static final TextureSource<BufferedImage> BUFFERED_IMAGE;
    public static final TextureSource<InputStream> INPUT_STREAM;
    public static TextureSource<GlslFile> FILE_ENTRY;

    static {
        INPUT_STREAM =
                new TextureSource<InputStream>() {
                    public TexturePixels load(
                            InputStream var1,
                            TextureColorMode var2,
                            TextureFiltering var3,
                            TextureWrapping var4)
                            throws Exception {
                        ByteBuffer var5 = TextureBuffers.readStream(var1);
                        var5.rewind();
                        AtomicReference var6 = new AtomicReference(null);
                        TextureBuffers.tryGenerate(
                                var5,
                                var1,
                                var5x -> {
                                    IntBuffer var6x = var5x.mallocInt(1);
                                    IntBuffer var7 = var5x.mallocInt(1);
                                    IntBuffer var8 = var5x.mallocInt(1);
                                    ByteBuffer var9 =
                                            STBImage.stbi_load_from_memory(
                                                    var5,
                                                    var6x,
                                                    var7,
                                                    var8,
                                                    var2 == TextureColorMode.RGBA ? 4 : 3);
                                    if (var9 != null) {
                                        var6.set(
                                                new TexturePixels(
                                                        var9,
                                                        var6x.get(0),
                                                        var7.get(0),
                                                        var2,
                                                        var3,
                                                        var4,
                                                        true));
                                    }
                                });
                        return (TexturePixels) var6.get();
                    }
                };
        FILE_ENTRY =
                new TextureSource<GlslFile>() {
                    public TexturePixels load(
                            GlslFile var1,
                            TextureColorMode var2,
                            TextureFiltering var3,
                            TextureWrapping var4)
                            throws Exception {
                        return TextureSources.INPUT_STREAM.load(
                                (InputStream)
                                        var1.getPathMode()
                                                .streamCreateFunction
                                                .apply(var1.getPath()),
                                var2,
                                var3,
                                var4);
                    }
                };
        URL =
                new TextureSource<URL>() {
                    public TexturePixels load(
                            URL var1,
                            TextureColorMode var2,
                            TextureFiltering var3,
                            TextureWrapping var4)
                            throws Exception {
                        return TextureSources.INPUT_STREAM.load(
                                var1.openStream(), var2, var3, var4);
                    }
                };
        BUFFERED_IMAGE =
                new TextureSource<BufferedImage>() {
                    public TexturePixels load(
                            BufferedImage var1,
                            TextureColorMode var2,
                            TextureFiltering var3,
                            TextureWrapping var4)
                            throws Exception {
                        int[] var6 = new int[var1.getWidth() * var1.getHeight()];
                        var1.getRGB(
                                0, 0, var1.getWidth(), var1.getHeight(), var6, 0, var1.getWidth());
                        ByteBuffer var7 =
                                MemoryUtil.memAlloc(var1.getWidth() * var1.getHeight() * 4);

                        for (int var8 = 0; var8 < var1.getHeight(); var8++) {
                            for (int var9 = 0; var9 < var1.getWidth(); var9++) {
                                int var10 = var6[var8 * var1.getWidth() + var9];
                                var7.put(TextureBuffers.getRed(var10));
                                var7.put(TextureBuffers.getGreen(var10));
                                var7.put(TextureBuffers.getBlue(var10));
                                var7.put(TextureBuffers.getAlpha(var10));
                            }
                        }

                        var7.flip();
                        return new TexturePixels(
                                var7, var1.getWidth(), var1.getHeight(), var2, var3, var4, false);
                    }
                };
    }
}
