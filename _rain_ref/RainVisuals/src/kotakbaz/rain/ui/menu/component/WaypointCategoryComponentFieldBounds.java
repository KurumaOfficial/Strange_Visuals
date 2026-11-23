package kotakbaz.rain.ui.menu.component;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class WaypointCategoryComponentFieldBounds {
    private final float height;
    private final float x;
    private final float y;
    private final float width;
    @NotNull private final WaypointCategoryComponentInputField field;

    public final float getY() {
        return this.y;
    }

    public final float component3() {
        return this.y;
    }

    public final float component5() {
        return this.height;
    }

    public int hashCode() {
        int var1 = this.field.hashCode();
        var1 = var1 * 31 + Float.hashCode(this.x);
        var1 = var1 * 31 + Float.hashCode(this.y);
        var1 = var1 * 31 + Float.hashCode(this.width);
        return var1 * 31 + Float.hashCode(this.height);
    }

    @NotNull
    public String toString() {
        return "" + this.field + this.x + this.y + this.width + this.height;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof WaypointCategoryComponentFieldBounds var2)) {
            return false;
        } else if (this.field != var2.field) {
            return false;
        } else if (Float.compare(this.x, var2.x) != 0) {
            return false;
        } else if (Float.compare(this.y, var2.y) != 0) {
            return false;
        } else {
            return Float.compare(this.width, var2.width) != 0
                    ? false
                    : Float.compare(this.height, var2.height) == 0;
        }
    }

    public final float component2() {
        return this.x;
    }

    @NotNull
    public final WaypointCategoryComponentFieldBounds copy(
            @NotNull WaypointCategoryComponentInputField var1,
            float var2,
            float var3,
            float var4,
            float var5) {
        Intrinsics.checkNotNullParameter(var1, "field");
        return new WaypointCategoryComponentFieldBounds(var1, var2, var3, var4, var5);
    }

    public final float getWidth() {
        return this.width;
    }

    public WaypointCategoryComponentFieldBounds(
            @NotNull WaypointCategoryComponentInputField var1,
            float var2,
            float var3,
            float var4,
            float var5) {
        this(prepareConstructor1(var1, var2, var3, var4, var5), var1, var2, var3, var4, var5);
    }

    @NotNull
    public final WaypointCategoryComponentInputField component1() {
        return this.field;
    }

    public final float getHeight() {
        return this.height;
    }

    public final float component4() {
        return this.width;
    }

    @NotNull
    public final WaypointCategoryComponentInputField getField() {
        return this.field;
    }

    public final float getX() {
        return this.x;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull WaypointCategoryComponentInputField var1,
            float var2,
            float var3,
            float var4,
            float var5) {

        Intrinsics.checkNotNullParameter(var1, "field");

        return null;
    }

    private WaypointCategoryComponentFieldBounds(
            ConstructorPrelude1 constructorPrelude,
            @NotNull WaypointCategoryComponentInputField var1,
            float var2,
            float var3,
            float var4,
            float var5) {
        super();
        this.field = var1;
        this.x = var2;
        this.y = var3;
        this.width = var4;
        this.height = var5;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ WaypointCategoryComponentFieldBounds copy$default(
            WaypointCategoryComponentFieldBounds waypointCategoryComponentFieldBounds,
            WaypointCategoryComponentInputField waypointCategoryComponentInputField,
            float f,
            float f2,
            float f3,
            float f4,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            waypointCategoryComponentInputField = waypointCategoryComponentFieldBounds.field;
        }
        if ((n & 2) != 0) {
            f = waypointCategoryComponentFieldBounds.x;
        }
        if ((n & 4) != 0) {
            f2 = waypointCategoryComponentFieldBounds.y;
        }
        if ((n & 8) != 0) {
            f3 = waypointCategoryComponentFieldBounds.width;
        }
        if ((n & 0x10) != 0) {
            f4 = waypointCategoryComponentFieldBounds.height;
        }
        return waypointCategoryComponentFieldBounds.copy(
                waypointCategoryComponentInputField, f, f2, f3, f4);
    }
}
