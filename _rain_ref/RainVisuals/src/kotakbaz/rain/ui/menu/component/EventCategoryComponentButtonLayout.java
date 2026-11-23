package kotakbaz.rain.ui.menu.component;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class EventCategoryComponentButtonLayout {
    private final float width;
    private final float startX;
    private final float y;

    public final float getWidth() {
        return this.width;
    }

    public final float getY() {
        return this.y;
    }

    public final float getStartX() {
        return this.startX;
    }

    public int hashCode() {
        int var1 = Float.hashCode(this.width);
        var1 = var1 * 31 + Float.hashCode(this.startX);
        return var1 * 31 + Float.hashCode(this.y);
    }

    @NotNull
    public final EventCategoryComponentButtonLayout copy(float var1, float var2, float var3) {
        return new EventCategoryComponentButtonLayout(var1, var2, var3);
    }

    public final float component3() {
        return this.y;
    }

    public EventCategoryComponentButtonLayout(float var1, float var2, float var3) {
        this.width = var1;
        this.startX = var2;
        this.y = var3;
    }

    @NotNull
    public String toString() {
        return "" + this.width + this.startX + this.y;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof EventCategoryComponentButtonLayout var2)) {
            return false;
        } else if (Float.compare(this.width, var2.width) != 0) {
            return false;
        } else {
            return Float.compare(this.startX, var2.startX) != 0
                    ? false
                    : Float.compare(this.y, var2.y) == 0;
        }
    }

    public final float component2() {
        return this.startX;
    }

    public final float component1() {
        return this.width;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ EventCategoryComponentButtonLayout copy$default(
            EventCategoryComponentButtonLayout eventCategoryComponentButtonLayout,
            float f,
            float f2,
            float f3,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            f = eventCategoryComponentButtonLayout.width;
        }
        if ((n & 2) != 0) {
            f2 = eventCategoryComponentButtonLayout.startX;
        }
        if ((n & 4) != 0) {
            f3 = eventCategoryComponentButtonLayout.y;
        }
        return eventCategoryComponentButtonLayout.copy(f, f2, f3);
    }
}
