package kotakbaz.rain.render.texture;

import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.SeekableByteChannel;
import java.util.function.Consumer;

public class TextureBuffers {
    public static byte getGreen(int var0) {
        return (byte) (var0 >> 8 & 0xFF);
    }

    public static byte getBlue(int var0) {
        return (byte) (var0 & 0xFF);
    }

    public static ByteBuffer readChannel(ReadableByteChannel var0, int var1) throws IOException {
        ByteBuffer var2 = MemoryUtil.memAlloc(var1);

        try {
            while (var0.read(var2) != -1) {
                if (!var2.hasRemaining()) {
                    var2 = MemoryUtil.memRealloc(var2, var2.capacity() * 2);
                }
            }

            return var2;
        } catch (IOException var4) {
            MemoryUtil.memFree(var2);
            throw var4;
        }
    }

    public static ByteBuffer readStream(InputStream var0) throws IOException {
        ReadableByteChannel var1 = Channels.newChannel(var0);
        return var1 instanceof SeekableByteChannel var2
                ? readChannel(var1, (int) var2.size() + 1)
                : readChannel(var1, 8192);
    }

    public static byte getAlpha(int var0) {
        return (byte) (var0 >> 24 & 0xFF);
    }

    public static void tryGenerate(ByteBuffer var0, InputStream var1, Consumer<MemoryStack> var2)
            throws IOException {
        try {
            MemoryStack var3 = MemoryStack.stackPush();

            try {
                var2.accept(var3);
            } catch (Throwable var11) {
                if (var3 != null) {
                    try {
                        var3.close();
                    } catch (Throwable var10) {
                        var11.addSuppressed(var10);
                    }
                }

                throw var11;
            }

            if (var3 != null) {
                var3.close();
            }
        } finally {
            MemoryUtil.memFree(var0);
            if (var1 != null) {
                var1.close();
            }
        }
    }

    public static byte getRed(int var0) {
        return (byte) (var0 >> 16 & 0xFF);
    }
}
