package kotakbaz.rain.render.color;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

import org.jetbrains.annotations.NotNull;

import java.awt.Color;

public final class RenderColors {
    private static final int ALPHA_CACHE_MASK = 2047;
    private static final ThreadLocal<RenderColorsAlphaCache> alphaCache;
    @NotNull public static final RenderColors INSTANCE;
    private static final int ALPHA_CACHE_SIZE = 2048;

    public final void normalizeInto(@NotNull Color var1, @NotNull float[] var2) {
        Intrinsics.checkNotNullParameter(var1, "color");
        Intrinsics.checkNotNullParameter(var2, "buffer");
        var2[0] = var1.getRed() / 255.0F;
        var2[1] = var1.getGreen() / 255.0F;
        var2[2] = var1.getBlue() / 255.0F;
        var2[3] = var1.getAlpha() / 255.0F;
    }

    @NotNull
    public final Color interpolateColor(@NotNull Color var1, @NotNull Color var2, float var3) {
        Intrinsics.checkNotNullParameter(var1, "current");
        Intrinsics.checkNotNullParameter(var2, "target");
        float var4 = RangesKt.coerceIn(var3, 0.0F, 1.0F);
        int var5 =
                RangesKt.coerceIn(
                        (int) (var1.getRed() + (var2.getRed() - var1.getRed()) * var4), 0, 255);
        int var6 =
                RangesKt.coerceIn(
                        (int) (var1.getGreen() + (var2.getGreen() - var1.getGreen()) * var4),
                        0,
                        255);
        int var7 =
                RangesKt.coerceIn(
                        (int) (var1.getBlue() + (var2.getBlue() - var1.getBlue()) * var4), 0, 255);
        int var8 =
                RangesKt.coerceIn(
                        (int) (var1.getAlpha() + (var2.getAlpha() - var1.getAlpha()) * var4),
                        0,
                        255);
        return new Color(var5, var6, var7, var8);
    }

    @NotNull
    public final Color multiplyAlpha(@NotNull Color var1, float var2) {
        Intrinsics.checkNotNullParameter(var1, "color");
        int var3 = RangesKt.coerceIn((int) (var1.getAlpha() * var2), 0, 255);
        return ((RenderColorsAlphaCache) alphaCache.get()).get(var1, var3);
    }

    private RenderColors() {}

    @NotNull
    public final Color setAlpha(@NotNull Color var1, float var2) {
        Intrinsics.checkNotNullParameter(var1, "color");
        int var3 = RangesKt.coerceIn((int) (RangesKt.coerceIn(var2, 0.0F, 1.0F) * 255.0F), 0, 255);
        return ((RenderColorsAlphaCache) alphaCache.get()).get(var1, var3);
    }

    @NotNull
    public final float[] normalize(@NotNull Color var1) {
        Intrinsics.checkNotNullParameter(var1, "color");
        return new float[] {
            var1.getRed() / 255.0F,
            var1.getGreen() / 255.0F,
            var1.getBlue() / 255.0F,
            var1.getAlpha() / 255.0F
        };
    }

    static {
        INSTANCE = new RenderColors();
        alphaCache = ThreadLocal.withInitial(RenderColorsAlphaCache::new);
    }
}
