package kotakbaz.rain.render.texture.source;

import kotakbaz.rain.render.texture.TextureBuffers;
import kotakbaz.rain.render.texture.TextureColorMode;
import kotakbaz.rain.render.texture.TextureFiltering;
import kotakbaz.rain.render.texture.TexturePixels;
import kotakbaz.rain.render.texture.TextureSource;
import kotakbaz.rain.render.texture.TextureWrapping;

import org.lwjgl.stb.STBImage;

import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.concurrent.atomic.AtomicReference;

public class StreamTextureSource extends TextureSource<InputStream> {
    @Override
    public TexturePixels load(
            InputStream inputStream,
            TextureColorMode textureColorMode,
            TextureFiltering textureFiltering,
            TextureWrapping textureWrapping)
            throws Exception {
        ByteBuffer byteBuffer = TextureBuffers.readStream(inputStream);
        byteBuffer.rewind();
        AtomicReference<TexturePixels> atomicReference = new AtomicReference<TexturePixels>(null);
        TextureBuffers.tryGenerate(
                byteBuffer,
                inputStream,
                memoryStack -> {
                    IntBuffer intBuffer;
                    IntBuffer intBuffer2;
                    IntBuffer intBuffer3 = memoryStack.mallocInt(1);
                    ByteBuffer byteBuffer2 =
                            STBImage.stbi_load_from_memory(
                                    byteBuffer,
                                    intBuffer3,
                                    intBuffer2 = memoryStack.mallocInt(1),
                                    intBuffer = memoryStack.mallocInt(1),
                                    textureColorMode == TextureColorMode.RGBA ? 4 : 3);
                    if (byteBuffer2 != null) {
                        atomicReference.set(
                                new TexturePixels(
                                        byteBuffer2,
                                        intBuffer3.get(0),
                                        intBuffer2.get(0),
                                        textureColorMode,
                                        textureFiltering,
                                        textureWrapping,
                                        true));
                    }
                });
        return atomicReference.get();
    }

    public StreamTextureSource() {
        super();
    }
}
