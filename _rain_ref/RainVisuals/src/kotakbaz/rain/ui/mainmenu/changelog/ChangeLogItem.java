package kotakbaz.rain.ui.mainmenu.changelog;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ChangeLogItem {
    @NotNull private final String text;
    @NotNull private final String type;

    @NotNull
    public final String getType() {
        return this.type;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof ChangeLogItem var2)) {
            return false;
        } else {
            return !Intrinsics.areEqual(this.type, var2.type)
                    ? false
                    : Intrinsics.areEqual(this.text, var2.text);
        }
    }

    @NotNull
    public final ChangeLogItem copy(@NotNull String var1, @NotNull String var2) {
        Intrinsics.checkNotNullParameter(var1, "type");
        Intrinsics.checkNotNullParameter(var2, "text");
        return new ChangeLogItem(var1, var2);
    }

    public ChangeLogItem(@NotNull String var1, @NotNull String var2) {
        this(prepareConstructor1(var1, var2), var1, var2);
    }

    @NotNull
    public String toString() {
        return this.type + this.text;
    }

    public int hashCode() {
        int var1 = this.type.hashCode();
        return var1 * 31 + this.text.hashCode();
    }

    @NotNull
    public final String component1() {
        return this.type;
    }

    @NotNull
    public final String component2() {
        return this.text;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull String var1, @NotNull String var2) {

        Intrinsics.checkNotNullParameter(var1, "type");
        Intrinsics.checkNotNullParameter(var2, "text");

        return null;
    }

    private ChangeLogItem(
            ConstructorPrelude1 constructorPrelude, @NotNull String var1, @NotNull String var2) {
        super();
        this.type = var1;
        this.text = var2;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ ChangeLogItem copy$default(
            ChangeLogItem changeLogItem, String string, String string2, int n, Object object) {
        if ((n & 1) != 0) {
            string = changeLogItem.type;
        }
        if ((n & 2) != 0) {
            string2 = changeLogItem.text;
        }
        return changeLogItem.copy(string, string2);
    }
}
