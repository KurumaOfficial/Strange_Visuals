package kotakbaz.rain.render.font;

import org.jetbrains.annotations.NotNull;

public final class MsdfFontWidthCacheEntry {
    @NotNull private final float[] values;
    private int nextIndex;
    @NotNull private final long[] keys;

    public final void put(long var1, float var3) {
        this.keys[this.nextIndex] = var1;
        this.values[this.nextIndex] = var3;
        this.nextIndex = (this.nextIndex + 1) % this.keys.length;
    }

    public MsdfFontWidthCacheEntry() {
        int var1 = 0;
        long[] var2 = new long[4];
        MsdfFontWidthCacheEntry var4 = this;

        while (var1 < 4) {
            int var3 = var1;
            var2[var3] = Long.MIN_VALUE;
            var1++;
        }

        this.keys = var2;
        this.values = new float[4];
    }

    public final float get(long var1) {
        int var3 = 0;

        for (int var4 = this.keys.length; var3 < var4; var3++) {
            if (this.keys[var3] == var1) {
                return this.values[var3];
            }
        }

        return Float.NaN;
    }
}
