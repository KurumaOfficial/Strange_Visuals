package kotakbaz.rain.ui.menu.layout;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SearchRowLayout {
    private final float actionX;
    private final float searchWidth;
    private final float searchX;
    private final float rowWidth;
    private final float y;

    public final float component3() {
        return this.searchWidth;
    }

    @NotNull
    public final SearchRowLayout copy(float var1, float var2, float var3, float var4, float var5) {
        return new SearchRowLayout(var1, var2, var3, var4, var5);
    }

    public final float component5() {
        return this.rowWidth;
    }

    public final float getRowWidth() {
        return this.rowWidth;
    }

    public SearchRowLayout(float var1, float var2, float var3, float var4, float var5) {
        this.searchX = var1;
        this.y = var2;
        this.searchWidth = var3;
        this.actionX = var4;
        this.rowWidth = var5;
    }

    public final float getSearchX() {
        return this.searchX;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof SearchRowLayout var2)) {
            return false;
        } else if (Float.compare(this.searchX, var2.searchX) != 0) {
            return false;
        } else if (Float.compare(this.y, var2.y) != 0) {
            return false;
        } else if (Float.compare(this.searchWidth, var2.searchWidth) != 0) {
            return false;
        } else {
            return Float.compare(this.actionX, var2.actionX) != 0
                    ? false
                    : Float.compare(this.rowWidth, var2.rowWidth) == 0;
        }
    }

    public final float component2() {
        return this.y;
    }

    @NotNull
    public String toString() {
        return "" + this.searchX + this.y + this.searchWidth + this.actionX + this.rowWidth;
    }

    public final boolean isInsideAction(float var1, float var2) {
        float var3 = this.actionX;
        if (var1 <= this.actionX + 27.0F ? var3 <= var1 : false) {
            var3 = this.y;
            if (var2 <= this.y + 27.0F ? var3 <= var2 : false) {
                return true;
            }
        }

        return false;
    }

    public final boolean isInsideSearch(float var1, float var2) {
        float var3 = this.searchX;
        if (var1 <= this.searchX + this.searchWidth ? var3 <= var1 : false) {
            var3 = this.y;
            if (var2 <= this.y + 27.0F ? var3 <= var2 : false) {
                return true;
            }
        }

        return false;
    }

    public final float component4() {
        return this.actionX;
    }

    public final float getActionX() {
        return this.actionX;
    }

    public final float getY() {
        return this.y;
    }

    public final float getSearchWidth() {
        return this.searchWidth;
    }

    public int hashCode() {
        int var1 = Float.hashCode(this.searchX);
        var1 = var1 * 31 + Float.hashCode(this.y);
        var1 = var1 * 31 + Float.hashCode(this.searchWidth);
        var1 = var1 * 31 + Float.hashCode(this.actionX);
        return var1 * 31 + Float.hashCode(this.rowWidth);
    }

    public final float component1() {
        return this.searchX;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ SearchRowLayout copy$default(
            SearchRowLayout searchRowLayout,
            float f,
            float f2,
            float f3,
            float f4,
            float f5,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            f = searchRowLayout.searchX;
        }
        if ((n & 2) != 0) {
            f2 = searchRowLayout.y;
        }
        if ((n & 4) != 0) {
            f3 = searchRowLayout.searchWidth;
        }
        if ((n & 8) != 0) {
            f4 = searchRowLayout.actionX;
        }
        if ((n & 0x10) != 0) {
            f5 = searchRowLayout.rowWidth;
        }
        return searchRowLayout.copy(f, f2, f3, f4, f5);
    }
}
