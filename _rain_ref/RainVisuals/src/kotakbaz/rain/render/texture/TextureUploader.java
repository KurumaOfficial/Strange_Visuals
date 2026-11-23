package kotakbaz.rain.render.texture;

import org.lwjgl.stb.STBImageResize;
import org.lwjgl.system.MemoryUtil;

import java.nio.ByteBuffer;

public final class TextureUploader {
    private TextureUploader() {}

    public static void upload(
            TextureOperations var0, ByteBuffer var1, int var2, int var3, TextureColorMode var4) {
        int var5 = var4 == TextureColorMode.RGBA ? 4 : 3;
        int var6 = var5 == 4 ? 3 : -1;
        ByteBuffer var7 = var1;
        var0.pixelStore(3317, 1);

        try {
            for (int var8 = 1; var2 > 1 || var3 > 1; var8++) {
                int var9 = Math.max(1, var2 >> 1);
                int var10 = Math.max(1, var3 >> 1);
                ByteBuffer var11 = MemoryUtil.memAlloc(var9 * var10 * var5);

                try {
                    boolean var12 =
                            STBImageResize.stbir_resize_uint8_generic(
                                    var7, var2, var3, 0, var11, var9, var10, 0, var5, var6, 0, 1, 4,
                                    0);
                    if (!var12) {
                        throw new IllegalStateException(var8 + "");
                    }

                    var0.texImage2D(3553, var8, var4.glId, var9, var10, 0, var4.glId, 5121, var11);
                } catch (RuntimeException | Error var16) {
                    MemoryUtil.memFree(var11);
                    throw var16;
                }

                if (var7 != var1) {
                    MemoryUtil.memFree(var7);
                }

                var7 = var11;
                var2 = var9;
                var3 = var10;
            }
        } finally {
            if (var7 != var1) {
                MemoryUtil.memFree(var7);
            }

            var0.pixelStore(3317, 4);
        }
    }
}
