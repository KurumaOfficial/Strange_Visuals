package kotakbaz.rain.render.state;

public final class AlphaOverride {
    private static final ThreadLocal<Boolean> ACTIVE;
    private static final ThreadLocal<Float> ALPHA;

    public static int applyAlpha(int var0) {
        if (!(Boolean) ACTIVE.get()) {
            return var0;
        }

        int var1 = Math.round((Float) ALPHA.get() * 255.0F);
        return var0 & 16777215 | var1 << 24;
    }

    private AlphaOverride() {}

    public static void withAlpha(float var0, Runnable var1) {
        boolean var2 = (Boolean) ACTIVE.get();
        float var3 = (Float) ALPHA.get();
        ACTIVE.set(true);
        ALPHA.set(clamp(var0));

        try {
            var1.run();
        } finally {
            ACTIVE.set(var2);
            ALPHA.set(var3);
        }
    }

    private static float clamp(float var0) {
        return Math.max(0.0F, Math.min(1.0F, var0));
    }

    static {
        ACTIVE = ThreadLocal.withInitial(() -> false);
        ALPHA = ThreadLocal.withInitial(() -> 1.0F);
    }
}
