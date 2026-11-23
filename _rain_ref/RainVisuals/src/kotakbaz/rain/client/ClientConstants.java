package kotakbaz.rain.client;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;

import java.util.Locale;

public final class ClientConstants {
    @NotNull private static final String CLIENT_ID;
    @NotNull private static final String CLIENT_NAME = "Rain";

    static {
        String var10000 = CLIENT_NAME.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(var10000, "toLowerCase(...)");
        CLIENT_ID = var10000;
    }

    @NotNull
    public static final String getCLIENT_ID() {
        return CLIENT_ID;
    }

    @NotNull
    public static final String getCLIENT_NAME() {
        return CLIENT_NAME;
    }
}
