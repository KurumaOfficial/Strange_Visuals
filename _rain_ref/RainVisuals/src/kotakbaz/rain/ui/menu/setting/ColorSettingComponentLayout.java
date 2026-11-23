package kotakbaz.rain.ui.menu.setting;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ColorSettingComponentLayout {
    @NotNull private final ColorSettingComponentRect hue;
    @NotNull private final ColorSettingComponentRect alpha;
    @NotNull private final ColorSettingComponentRect pasteButton;
    @NotNull private final ColorSettingComponentRect copyButton;
    @NotNull private final ColorSettingComponentRect picker;

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof ColorSettingComponentLayout var2)) {
            return false;
        } else if (!Intrinsics.areEqual(this.picker, var2.picker)) {
            return false;
        } else if (!Intrinsics.areEqual(this.hue, var2.hue)) {
            return false;
        } else if (!Intrinsics.areEqual(this.alpha, var2.alpha)) {
            return false;
        } else {
            return !Intrinsics.areEqual(this.copyButton, var2.copyButton)
                    ? false
                    : Intrinsics.areEqual(this.pasteButton, var2.pasteButton);
        }
    }

    public ColorSettingComponentLayout(
            @NotNull ColorSettingComponentRect var1,
            @NotNull ColorSettingComponentRect var2,
            @NotNull ColorSettingComponentRect var3,
            @NotNull ColorSettingComponentRect var4,
            @NotNull ColorSettingComponentRect var5) {
        this(prepareConstructor1(var1, var2, var3, var4, var5), var1, var2, var3, var4, var5);
    }

    @NotNull
    public final ColorSettingComponentRect component5() {
        return this.pasteButton;
    }

    @NotNull
    public final ColorSettingComponentRect getCopyButton() {
        return this.copyButton;
    }

    @NotNull
    public final ColorSettingComponentRect component4() {
        return this.copyButton;
    }

    @NotNull
    public final ColorSettingComponentRect component2() {
        return this.hue;
    }

    public int hashCode() {
        int var1 = this.picker.hashCode();
        var1 = var1 * 31 + this.hue.hashCode();
        var1 = var1 * 31 + this.alpha.hashCode();
        var1 = var1 * 31 + this.copyButton.hashCode();
        return var1 * 31 + this.pasteButton.hashCode();
    }

    @NotNull
    public final ColorSettingComponentRect getHue() {
        return this.hue;
    }

    @NotNull
    public final ColorSettingComponentLayout copy(
            @NotNull ColorSettingComponentRect var1,
            @NotNull ColorSettingComponentRect var2,
            @NotNull ColorSettingComponentRect var3,
            @NotNull ColorSettingComponentRect var4,
            @NotNull ColorSettingComponentRect var5) {
        Intrinsics.checkNotNullParameter(var1, "picker");
        Intrinsics.checkNotNullParameter(var2, "hue");
        Intrinsics.checkNotNullParameter(var3, "alpha");
        Intrinsics.checkNotNullParameter(var4, "copyButton");
        Intrinsics.checkNotNullParameter(var5, "pasteButton");
        return new ColorSettingComponentLayout(var1, var2, var3, var4, var5);
    }

    @NotNull
    public final ColorSettingComponentRect getPicker() {
        return this.picker;
    }

    @NotNull
    public final ColorSettingComponentRect component3() {
        return this.alpha;
    }

    @NotNull
    public final ColorSettingComponentRect component1() {
        return this.picker;
    }

    @NotNull
    public final ColorSettingComponentRect getAlpha() {
        return this.alpha;
    }

    @NotNull
    public final ColorSettingComponentRect getPasteButton() {
        return this.pasteButton;
    }

    @NotNull
    public String toString() {
        return "" + this.picker + this.hue + this.alpha + this.copyButton + this.pasteButton;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull ColorSettingComponentRect var1,
            @NotNull ColorSettingComponentRect var2,
            @NotNull ColorSettingComponentRect var3,
            @NotNull ColorSettingComponentRect var4,
            @NotNull ColorSettingComponentRect var5) {

        Intrinsics.checkNotNullParameter(var1, "picker");
        Intrinsics.checkNotNullParameter(var2, "hue");
        Intrinsics.checkNotNullParameter(var3, "alpha");
        Intrinsics.checkNotNullParameter(var4, "copyButton");
        Intrinsics.checkNotNullParameter(var5, "pasteButton");

        return null;
    }

    private ColorSettingComponentLayout(
            ConstructorPrelude1 constructorPrelude,
            @NotNull ColorSettingComponentRect var1,
            @NotNull ColorSettingComponentRect var2,
            @NotNull ColorSettingComponentRect var3,
            @NotNull ColorSettingComponentRect var4,
            @NotNull ColorSettingComponentRect var5) {
        super();
        this.picker = var1;
        this.hue = var2;
        this.alpha = var3;
        this.copyButton = var4;
        this.pasteButton = var5;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ ColorSettingComponentLayout copy$default(
            ColorSettingComponentLayout colorSettingComponentLayout,
            ColorSettingComponentRect colorSettingComponentRect,
            ColorSettingComponentRect colorSettingComponentRect2,
            ColorSettingComponentRect colorSettingComponentRect3,
            ColorSettingComponentRect colorSettingComponentRect4,
            ColorSettingComponentRect colorSettingComponentRect5,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            colorSettingComponentRect = colorSettingComponentLayout.picker;
        }
        if ((n & 2) != 0) {
            colorSettingComponentRect2 = colorSettingComponentLayout.hue;
        }
        if ((n & 4) != 0) {
            colorSettingComponentRect3 = colorSettingComponentLayout.alpha;
        }
        if ((n & 8) != 0) {
            colorSettingComponentRect4 = colorSettingComponentLayout.copyButton;
        }
        if ((n & 0x10) != 0) {
            colorSettingComponentRect5 = colorSettingComponentLayout.pasteButton;
        }
        return colorSettingComponentLayout.copy(
                colorSettingComponentRect,
                colorSettingComponentRect2,
                colorSettingComponentRect3,
                colorSettingComponentRect4,
                colorSettingComponentRect5);
    }
}
