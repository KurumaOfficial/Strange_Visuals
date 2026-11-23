package kotakbaz.rain.ui.menu.component;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class FriendsCategoryComponentPanelArea {
    private final float width;
    private final float height;
    private final float top;
    private final float left;

    @NotNull
    public String toString() {
        return "" + this.left + this.top + this.width + this.height;
    }

    public final float component4() {
        return this.height;
    }

    @NotNull
    public final FriendsCategoryComponentPanelArea copy(
            float var1, float var2, float var3, float var4) {
        return new FriendsCategoryComponentPanelArea(var1, var2, var3, var4);
    }

    public final float getHeight() {
        return this.height;
    }

    public final float component1() {
        return this.left;
    }

    public final float getTop() {
        return this.top;
    }

    public final float component3() {
        return this.width;
    }

    public int hashCode() {
        int var1 = Float.hashCode(this.left);
        var1 = var1 * 31 + Float.hashCode(this.top);
        var1 = var1 * 31 + Float.hashCode(this.width);
        return var1 * 31 + Float.hashCode(this.height);
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof FriendsCategoryComponentPanelArea var2)) {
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

    public final float component2() {
        return this.top;
    }

    public FriendsCategoryComponentPanelArea(float var1, float var2, float var3, float var4) {
        this.left = var1;
        this.top = var2;
        this.width = var3;
        this.height = var4;
    }

    public final float getWidth() {
        return this.width;
    }

    public final float getLeft() {
        return this.left;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ FriendsCategoryComponentPanelArea copy$default(
            FriendsCategoryComponentPanelArea friendsCategoryComponentPanelArea,
            float f,
            float f2,
            float f3,
            float f4,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            f = friendsCategoryComponentPanelArea.left;
        }
        if ((n & 2) != 0) {
            f2 = friendsCategoryComponentPanelArea.top;
        }
        if ((n & 4) != 0) {
            f3 = friendsCategoryComponentPanelArea.width;
        }
        if ((n & 8) != 0) {
            f4 = friendsCategoryComponentPanelArea.height;
        }
        return friendsCategoryComponentPanelArea.copy(f, f2, f3, f4);
    }
}
