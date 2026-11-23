package kotakbaz.rain.ui.hud;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class DataLeadingTexture implements DataLeading {
    private final float u;
    private final float texH;
    private final float texW;
    private final int textureId;
    private final float v;

    public final float component3() {
        return this.v;
    }

    public final float getTexH() {
        return this.texH;
    }

    public final float component2() {
        return this.u;
    }

    public final float getTexW() {
        return this.texW;
    }

    public final int component1() {
        return this.textureId;
    }

    @NotNull
    public final DataLeadingTexture copy(int var1, float var2, float var3, float var4, float var5) {
        return new DataLeadingTexture(var1, var2, var3, var4, var5);
    }

    @NotNull
    public String toString() {
        return "" + this.textureId + this.u + this.v + this.texW + this.texH;
    }

    public final float component5() {
        return this.texH;
    }

    public final int getTextureId() {
        return this.textureId;
    }

    public final float getU() {
        return this.u;
    }

    public int hashCode() {
        int var1 = Integer.hashCode(this.textureId);
        var1 = var1 * 31 + Float.hashCode(this.u);
        var1 = var1 * 31 + Float.hashCode(this.v);
        var1 = var1 * 31 + Float.hashCode(this.texW);
        return var1 * 31 + Float.hashCode(this.texH);
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof DataLeadingTexture var2)) {
            return false;
        } else if (this.textureId != var2.textureId) {
            return false;
        } else if (Float.compare(this.u, var2.u) != 0) {
            return false;
        } else if (Float.compare(this.v, var2.v) != 0) {
            return false;
        } else {
            return Float.compare(this.texW, var2.texW) != 0
                    ? false
                    : Float.compare(this.texH, var2.texH) == 0;
        }
    }

    public final float getV() {
        return this.v;
    }

    public final float component4() {
        return this.texW;
    }

    public DataLeadingTexture(int var1, float var2, float var3, float var4, float var5) {
        this.textureId = var1;
        this.u = var2;
        this.v = var3;
        this.texW = var4;
        this.texH = var5;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ DataLeadingTexture copy$default(
            DataLeadingTexture dataLeadingTexture,
            int n,
            float f,
            float f2,
            float f3,
            float f4,
            int n2,
            Object object) {
        if ((n2 & 1) != 0) {
            n = dataLeadingTexture.textureId;
        }
        if ((n2 & 2) != 0) {
            f = dataLeadingTexture.u;
        }
        if ((n2 & 4) != 0) {
            f2 = dataLeadingTexture.v;
        }
        if ((n2 & 8) != 0) {
            f3 = dataLeadingTexture.texW;
        }
        if ((n2 & 0x10) != 0) {
            f4 = dataLeadingTexture.texH;
        }
        return dataLeadingTexture.copy(n, f, f2, f3, f4);
    }
}
