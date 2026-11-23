package kotakbaz.rain.ui.mainmenu;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class RainMainMenuScreenBottomActionLayout {
    @NotNull private final RainMainMenuScreenBottomAction action;
    private final float size;
    private final float width;
    private final float x;
    private final float y;

    public final float getY() {
        return this.y;
    }

    @NotNull
    public final RainMainMenuScreenBottomAction component1() {
        return this.action;
    }

    public int hashCode() {
        int var1 = this.action.hashCode();
        var1 = var1 * 31 + Float.hashCode(this.x);
        var1 = var1 * 31 + Float.hashCode(this.y);
        var1 = var1 * 31 + Float.hashCode(this.width);
        return var1 * 31 + Float.hashCode(this.size);
    }

    public final float component2() {
        return this.x;
    }

    public final float getX() {
        return this.x;
    }

    @NotNull
    public String toString() {
        return "" + this.action + this.x + this.y + this.width + this.size;
    }

    public final float component4() {
        return this.width;
    }

    @NotNull
    public final RainMainMenuScreenBottomActionLayout copy(
            @NotNull RainMainMenuScreenBottomAction var1,
            float var2,
            float var3,
            float var4,
            float var5) {
        Intrinsics.checkNotNullParameter(var1, "action");
        return new RainMainMenuScreenBottomActionLayout(var1, var2, var3, var4, var5);
    }

    @NotNull
    public final RainMainMenuScreenBottomAction getAction() {
        return this.action;
    }

    public final float component3() {
        return this.y;
    }

    public final float component5() {
        return this.size;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof RainMainMenuScreenBottomActionLayout var2)) {
            return false;
        } else if (!Intrinsics.areEqual(this.action, var2.action)) {
            return false;
        } else if (Float.compare(this.x, var2.x) != 0) {
            return false;
        } else if (Float.compare(this.y, var2.y) != 0) {
            return false;
        } else {
            return Float.compare(this.width, var2.width) != 0
                    ? false
                    : Float.compare(this.size, var2.size) == 0;
        }
    }

    public RainMainMenuScreenBottomActionLayout(
            @NotNull RainMainMenuScreenBottomAction var1,
            float var2,
            float var3,
            float var4,
            float var5) {
        this(prepareConstructor1(var1, var2, var3, var4, var5), var1, var2, var3, var4, var5);
    }

    public final float getWidth() {
        return this.width;
    }

    public final float getSize() {
        return this.size;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull RainMainMenuScreenBottomAction var1,
            float var2,
            float var3,
            float var4,
            float var5) {

        Intrinsics.checkNotNullParameter(var1, "action");

        return null;
    }

    private RainMainMenuScreenBottomActionLayout(
            ConstructorPrelude1 constructorPrelude,
            @NotNull RainMainMenuScreenBottomAction var1,
            float var2,
            float var3,
            float var4,
            float var5) {
        super();
        this.action = var1;
        this.x = var2;
        this.y = var3;
        this.width = var4;
        this.size = var5;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ RainMainMenuScreenBottomActionLayout copy$default(
            RainMainMenuScreenBottomActionLayout rainMainMenuScreenBottomActionLayout,
            RainMainMenuScreenBottomAction rainMainMenuScreenBottomAction,
            float f,
            float f2,
            float f3,
            float f4,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            rainMainMenuScreenBottomAction = rainMainMenuScreenBottomActionLayout.action;
        }
        if ((n & 2) != 0) {
            f = rainMainMenuScreenBottomActionLayout.x;
        }
        if ((n & 4) != 0) {
            f2 = rainMainMenuScreenBottomActionLayout.y;
        }
        if ((n & 8) != 0) {
            f3 = rainMainMenuScreenBottomActionLayout.width;
        }
        if ((n & 0x10) != 0) {
            f4 = rainMainMenuScreenBottomActionLayout.size;
        }
        return rainMainMenuScreenBottomActionLayout.copy(
                rainMainMenuScreenBottomAction, f, f2, f3, f4);
    }
}
