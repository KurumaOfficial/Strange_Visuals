package kotakbaz.rain.ui.menu.catalog;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.net.ConnectException;

public final class CatalogPreviewState {
    @NotNull private static String mode;
    @NotNull public static final CatalogPreviewState INSTANCE;
    private static long retryUntil;

    public final void retry() {
        retryUntil = System.nanoTime() + 1500000000L;
    }

    private CatalogPreviewState() {}

    @Nullable
    public final Throwable error() {
        String var1 = mode;
        return Intrinsics.areEqual(var1, "network")
                ? (Throwable) (new ConnectException("Preview"))
                : (Intrinsics.areEqual(var1, "error")
                        ? (Throwable) (new IllegalStateException("Preview"))
                        : null);
    }

    public final boolean active() {
        return !Intrinsics.areEqual(mode, "off");
    }

    @JvmStatic
    public static final void select(@NotNull String var0) {
        Intrinsics.checkNotNullParameter(var0, "value");
        String[] var1 = new String[] {"off", "network", "error", "loading", "empty"};
        if (!CollectionsKt.listOf(var1).contains(var0)) {
            String var2 = "Failed requirement.";
            throw new IllegalArgumentException(var2.toString());
        }

        mode = var0;
        retryUntil = 0L;
    }

    public final boolean loading() {
        return Intrinsics.areEqual(mode, "loading") || System.nanoTime() < retryUntil;
    }

    static {
        INSTANCE = new CatalogPreviewState();
        mode = "off";
    }
}
