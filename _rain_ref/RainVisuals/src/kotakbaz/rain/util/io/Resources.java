package kotakbaz.rain.util.io;

import kotakbaz.rain.client.RainClient;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.io.InputStream;

public final class Resources {
    @Nullable
    public static final InputStream fromAssets(@NotNull String var0) {
        Intrinsics.checkNotNullParameter(var0, "path");
        return RainClient.class.getClassLoader().getResourceAsStream(var0);
    }
}
