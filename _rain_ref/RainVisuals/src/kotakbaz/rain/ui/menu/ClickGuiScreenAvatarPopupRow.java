package kotakbaz.rain.ui.menu;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ClickGuiScreenAvatarPopupRow {
    @NotNull private final String value;
    @NotNull private final String text;
    @NotNull private final String icon;

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof ClickGuiScreenAvatarPopupRow var2)) {
            return false;
        } else if (!Intrinsics.areEqual(this.icon, var2.icon)) {
            return false;
        } else {
            return !Intrinsics.areEqual(this.text, var2.text)
                    ? false
                    : Intrinsics.areEqual(this.value, var2.value);
        }
    }

    @NotNull
    public final String component2() {
        return this.text;
    }

    @NotNull
    public final ClickGuiScreenAvatarPopupRow copy(
            @NotNull String var1, @NotNull String var2, @NotNull String var3) {
        Intrinsics.checkNotNullParameter(var1, "icon");
        Intrinsics.checkNotNullParameter(var2, "text");
        Intrinsics.checkNotNullParameter(var3, "value");
        return new ClickGuiScreenAvatarPopupRow(var1, var2, var3);
    }

    public int hashCode() {
        int var1 = this.icon.hashCode();
        var1 = var1 * 31 + this.text.hashCode();
        return var1 * 31 + this.value.hashCode();
    }

    @NotNull
    public final String component3() {
        return this.value;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    @NotNull
    public final String getIcon() {
        return this.icon;
    }

    @NotNull
    public String toString() {
        return "AvatarPopupRow(icon="
                + this.icon
                + ", text="
                + this.text
                + ", value="
                + this.value
                + ")";
    }

    public ClickGuiScreenAvatarPopupRow(
            @NotNull String var1, @NotNull String var2, @NotNull String var3) {
        this(prepareConstructor1(var1, var2, var3), var1, var2, var3);
    }

    @NotNull
    public final String component1() {
        return this.icon;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull String var1, @NotNull String var2, @NotNull String var3) {

        Intrinsics.checkNotNullParameter(var1, "icon");
        Intrinsics.checkNotNullParameter(var2, "text");
        Intrinsics.checkNotNullParameter(var3, "value");

        return null;
    }

    private ClickGuiScreenAvatarPopupRow(
            ConstructorPrelude1 constructorPrelude,
            @NotNull String var1,
            @NotNull String var2,
            @NotNull String var3) {
        super();
        this.icon = var1;
        this.text = var2;
        this.value = var3;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ ClickGuiScreenAvatarPopupRow copy$default(
            ClickGuiScreenAvatarPopupRow clickGuiScreenAvatarPopupRow,
            String string,
            String string2,
            String string3,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            string = clickGuiScreenAvatarPopupRow.icon;
        }
        if ((n & 2) != 0) {
            string2 = clickGuiScreenAvatarPopupRow.text;
        }
        if ((n & 4) != 0) {
            string3 = clickGuiScreenAvatarPopupRow.value;
        }
        return clickGuiScreenAvatarPopupRow.copy(string, string2, string3);
    }
}
