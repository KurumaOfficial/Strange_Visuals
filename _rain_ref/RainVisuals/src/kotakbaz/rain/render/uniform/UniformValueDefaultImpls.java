package kotakbaz.rain.render.uniform;

import org.jetbrains.annotations.NotNull;

public final class UniformValueDefaultImpls {
    @Deprecated
    public static void close(@NotNull UniformValue uniformValue) {
        UniformValue.access$close$jd(uniformValue);
    }

    @Deprecated
    public static void init(@NotNull UniformValue uniformValue) {
        UniformValue.access$init$jd(uniformValue);
    }

    @Deprecated
    public static boolean shouldRemove(@NotNull UniformValue uniformValue) {
        return UniformValue.access$shouldRemove$jd(uniformValue);
    }
}
