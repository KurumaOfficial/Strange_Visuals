package kotakbaz.rain.ui.menu.layout;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ConfigActionRect {
    private final float width;
    private final float left;
    private final float top;
    private final float height;

    @NotNull
    public String toString() {
        return "" + this.left + this.top + this.width + this.height;
    }

    public int hashCode() {
        int var1 = Float.hashCode(this.left);
        var1 = var1 * 31 + Float.hashCode(this.top);
        var1 = var1 * 31 + Float.hashCode(this.width);
        return var1 * 31 + Float.hashCode(this.height);
    }

    public final float getLeft() {
        return this.left;
    }

    public final float component1() {
        return this.left;
    }

    public ConfigActionRect(float var1, float var2, float var3, float var4) {
        this.left = var1;
        this.top = var2;
        this.width = var3;
        this.height = var4;
    }

    public final float getHeight() {
        return this.height;
    }

    public final float component2() {
        return this.top;
    }

    public final float getWidth() {
        return this.width;
    }

    @NotNull
    public final ConfigActionRect copy(float var1, float var2, float var3, float var4) {
        return new ConfigActionRect(var1, var2, var3, var4);
    }

    public final float component3() {
        return this.width;
    }

    public final boolean contains(float var1, float var2) {
        return var1 >= this.left
                && var1 <= this.left + this.width
                && var2 >= this.top
                && var2 <= this.top + this.height;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof ConfigActionRect var2)) {
            return false;
        } else if (Float.compare(this.left, var2.left) != 0) {
            return false;
        } else if (Float.compare(this.top, var2.top) != 0) {
            return false;
        } else {
            return Float.compare(this.width, var2.width) != 0
                    ? false
                    : Float.compare(this.height, var2.height) == 0;
        }
    }

    public final float getTop() {
        return this.top;
    }

    public final float component4() {
        return this.height;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ ConfigActionRect copy$default(
            ConfigActionRect configActionRect,
            float f,
            float f2,
            float f3,
            float f4,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            f = configActionRect.left;
        }
        if ((n & 2) != 0) {
            f2 = configActionRect.top;
        }
        if ((n & 4) != 0) {
            f3 = configActionRect.width;
        }
        if ((n & 8) != 0) {
            f4 = configActionRect.height;
        }
        return configActionRect.copy(f, f2, f3, f4);
    }
}
