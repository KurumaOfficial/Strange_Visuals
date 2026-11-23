package kotakbaz.rain.render.uniform;

public interface UniformValue {
    public default boolean shouldRemove() {
        return false;
    }

    public default void close() {}

    public default void init() {}

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ void access$init$jd(UniformValue uniformValue) {
        uniformValue.init();
    }

    public static /* synthetic */ boolean access$shouldRemove$jd(UniformValue uniformValue) {
        return uniformValue.shouldRemove();
    }

    public static /* synthetic */ void access$close$jd(UniformValue uniformValue) {
        uniformValue.close();
    }
}
