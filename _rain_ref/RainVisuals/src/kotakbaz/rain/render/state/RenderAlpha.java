package kotakbaz.rain.render.state;

public final class RenderAlpha {
    private static final ThreadLocal<Float> ALPHA;

    public static void withAlpha(float var0, Runnable var1) {
        float var2 = (Float) ALPHA.get();
        ALPHA.set(Math.max(0.0F, Math.min(1.0F, var0)));

        try {
            var1.run();
        } finally {
            ALPHA.set(var2);
        }
    }

    public static float currentAlpha() {
        return (Float) ALPHA.get();
    }

    private RenderAlpha() {}

    static {
        ALPHA = ThreadLocal.withInitial(() -> 1.0F);
    }
}
