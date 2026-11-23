package kotakbaz.rain.render.texture;

import kotakbaz.rain.util.io.ResourcePathMode;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.stream.Collectors;

import javax.imageio.ImageIO;
import javax.imageio.stream.ImageInputStream;

public final class GifSources {
    public static Function<URL, GifSource> URL;
    public static final Function<InputStream, GifSource> INPUT_STREAM;
    public static BiFunction<String, ResourcePathMode, GifSource> PATH;

    static {
        INPUT_STREAM =
                var0 ->
                        var1 -> {
                            InputStream var2 = var0;

                            AnimatedTextureFrames var5;
                            try {
                                ImageInputStream var3 = ImageIO.createImageInputStream(var2);

                                try {
                                    GifFrames var4 = var1.gifDecompiler.decompile(var3);
                                    var5 =
                                            new AnimatedTextureFrames(
                                                    (List)
                                                            var4.images.stream()
                                                                    .map(
                                                                            var0xx -> {
                                                                                try {
                                                                                    return TextureSources
                                                                                            .BUFFERED_IMAGE
                                                                                            .load(
                                                                                                    var0xx,
                                                                                                    TextureColorMode
                                                                                                            .RGBA,
                                                                                                    TextureFiltering
                                                                                                            .DEFAULT,
                                                                                                    TextureWrapping
                                                                                                            .DEFAULT);
                                                                                } catch (
                                                                                        Exception
                                                                                                var2x) {
                                                                                    throw new RuntimeException(
                                                                                            var2x);
                                                                                }
                                                                            })
                                                                    .collect(Collectors.toList()),
                                                    var4.updateDelay);
                                } catch (Throwable var8) {
                                    if (var3 != null) {
                                        try {
                                            var3.close();
                                        } catch (Throwable var7) {
                                            var8.addSuppressed(var7);
                                        }
                                    }

                                    throw var8;
                                }

                                if (var3 != null) {
                                    var3.close();
                                }
                            } catch (Throwable var9) {
                                if (var2 != null) {
                                    try {
                                        var2.close();
                                    } catch (Throwable var6) {
                                        var9.addSuppressed(var6);
                                    }
                                }

                                throw var9;
                            }

                            if (var2 != null) {
                                var2.close();
                            }

                            return var5;
                        };
        PATH =
                (var0, var1) ->
                        (GifSource)
                                INPUT_STREAM.apply(
                                        (InputStream) var1.streamCreateFunction.apply(var0));
        URL =
                var0 -> {
                    try {
                        return (GifSource) GifSources.INPUT_STREAM.apply(var0.openStream());
                    } catch (IOException var2) {
                        throw new RuntimeException(var2);
                    }
                };
    }
}
