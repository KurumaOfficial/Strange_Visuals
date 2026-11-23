package kotakbaz.rain.ui.menu;

import kotakbaz.rain.ui.menu.layout.SquareBounds;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ClickGuiScreenCategoryDropdownState {
    private final float offsetY;
    @NotNull private final SquareBounds clip;

    @NotNull
    public final SquareBounds component1() {
        return this.clip;
    }

    public int hashCode() {
        int var1 = this.clip.hashCode();
        return var1 * 31 + Float.hashCode(this.offsetY);
    }

    public final float getOffsetY() {
        return this.offsetY;
    }

    public ClickGuiScreenCategoryDropdownState(@NotNull SquareBounds var1, float var2) {
        this(prepareConstructor1(var1, var2), var1, var2);
    }

    @NotNull
    public String toString() {
        return "CategoryDropdownState(clip=" + this.clip + ", offsetY=" + this.offsetY + ")";
    }

    @NotNull
    public final ClickGuiScreenCategoryDropdownState copy(@NotNull SquareBounds var1, float var2) {
        Intrinsics.checkNotNullParameter(var1, "clip");
        return new ClickGuiScreenCategoryDropdownState(var1, var2);
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof ClickGuiScreenCategoryDropdownState var2)) {
            return false;
        } else {
            return !Intrinsics.areEqual(this.clip, var2.clip)
                    ? false
                    : Float.compare(this.offsetY, var2.offsetY) == 0;
        }
    }

    @NotNull
    public final SquareBounds getClip() {
        return this.clip;
    }

    public final float component2() {
        return this.offsetY;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(@NotNull SquareBounds var1, float var2) {

        Intrinsics.checkNotNullParameter(var1, "clip");

        return null;
    }

    private ClickGuiScreenCategoryDropdownState(
            ConstructorPrelude1 constructorPrelude, @NotNull SquareBounds var1, float var2) {
        super();
        this.clip = var1;
        this.offsetY = var2;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ ClickGuiScreenCategoryDropdownState copy$default(
            ClickGuiScreenCategoryDropdownState clickGuiScreenCategoryDropdownState,
            SquareBounds squareBounds,
            float f,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            squareBounds = clickGuiScreenCategoryDropdownState.clip;
        }
        if ((n & 2) != 0) {
            f = clickGuiScreenCategoryDropdownState.offsetY;
        }
        return clickGuiScreenCategoryDropdownState.copy(squareBounds, f);
    }
}
