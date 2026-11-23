package kotakbaz.rain.render.font;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;

import java.util.Map;
import java.util.Map.Entry;

public final class MsdfFontKerningLookup {
    private final int mask;
    @NotNull private final float[] values;
    @NotNull private final long[] keys;

    public final float get(int var1, int var2) {
        long var3 = this.pairKey(var1, var2);
        int var5 = this.index(var3);

        while (true) {
            long var6 = this.keys[var5];
            if (var6 == Long.MIN_VALUE) {
                return 0.0F;
            }

            if (var6 == var3) {
                return this.values[var5];
            }

            var5 = var5 + 1 & this.mask;
        }
    }

    private final long pairKey(int var1, int var2) {
        return (long) var1 << 32 | var2 & 4294967295L;
    }

    private final int index(long var1) {
        long var3 = var1 ^ var1 >>> 33;
        var3 *= -49064778989728563L;
        var3 ^= var3 >>> 33;
        return (int) var3 & this.mask;
    }

    private final void put(long var1, float var3) {
        int var4 = this.index(var1);

        while (this.keys[var4] != Long.MIN_VALUE && this.keys[var4] != var1) {
            var4 = var4 + 1 & this.mask;
        }

        this.keys[var4] = var1;
        this.values[var4] = var3;
    }

    public MsdfFontKerningLookup(@NotNull Map<Integer, ? extends Map<Integer, Float>> var1) {
        this(prepareConstructor1(var1), var1);
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull Map<Integer, ? extends Map<Integer, Float>> var1) {

        Intrinsics.checkNotNullParameter(var1, "source");

        return null;
    }

    private MsdfFontKerningLookup(
            ConstructorPrelude1 constructorPrelude,
            @NotNull Map<Integer, ? extends Map<Integer, Float>> var1) {
        super();
        int var2 = 0;

        for (Map var4 : var1.values()) {
            var2 += var4.size();
        }

        int var13 = 2;

        while (var13 < var2 * 2) {
            var13 <<= 1;
        }

        int var14 = 0;
        int var5 = var13;
        long[] var6 = new long[var5];
        MsdfFontKerningLookup var12 = this;

        while (var14 < var5) {
            int var7 = var14;
            var6[var7] = Long.MIN_VALUE;
            var14++;
        }

        this.keys = var6;
        this.values = new float[var13];
        this.mask = var13 + -1;

        for (Entry var16 : var1.entrySet()) {
            int var17 = ((Number) var16.getKey()).intValue();
            Map<?, ?> var18 = (Map) var16.getValue();

            for (Entry var9 : var18.entrySet()) {
                int var10 = ((Number) var9.getKey()).intValue();
                float var11 = ((Number) var9.getValue()).floatValue();
                this.put(this.pairKey(var17, var10), var11);
            }
        }
    }
}
