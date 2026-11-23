package kotakbaz.rain.render.color;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;

import java.awt.Color;

public final class RenderColorsAlphaCache {
    @NotNull private final Color[] values;
    @NotNull private final int[] keys = new int[2048];

    @NotNull
    public final Color get(@NotNull Color var1, int var2) {
        Intrinsics.checkNotNullParameter(var1, "color");
        if (var1.getAlpha() == var2) {
            return var1;
        }

        int var3 = var2 << 24 | var1.getRGB() & 16777215;
        int var4 = var3;
        var4 ^= var4 >>> 16;
        var4 *= -2048144789;
        var4 ^= var4 >>> 13;
        int var5 = var4 & 2047;
        Color var6 = this.values[var5];
        if (var6 != null && this.keys[var5] == var3) {
            return var6;
        }

        Color var7 = new Color(var3, true);
        this.keys[var5] = var3;
        this.values[var5] = var7;
        return var7;
    }

    public RenderColorsAlphaCache() {
        this.values = new Color[2048];
    }
}
