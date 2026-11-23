package kotakbaz.rain.server;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class AnarchyNavigatorMenuEntry {
    private final int slot;
    @NotNull private final String name;
    @NotNull private final String text;

    @NotNull
    public final String component2() {
        return this.name;
    }

    @NotNull
    public final AnarchyNavigatorMenuEntry copy(
            int var1, @NotNull String var2, @NotNull String var3) {
        Intrinsics.checkNotNullParameter(var2, "name");
        Intrinsics.checkNotNullParameter(var3, "text");
        return new AnarchyNavigatorMenuEntry(var1, var2, var3);
    }

    public final int component1() {
        return this.slot;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof AnarchyNavigatorMenuEntry var2)) {
            return false;
        } else if (this.slot != var2.slot) {
            return false;
        } else {
            return !Intrinsics.areEqual(this.name, var2.name)
                    ? false
                    : Intrinsics.areEqual(this.text, var2.text);
        }
    }

    public AnarchyNavigatorMenuEntry(int var1, @NotNull String var2, @NotNull String var3) {
        this(prepareConstructor1(var1, var2, var3), var1, var2, var3);
    }

    @NotNull
    public final String component3() {
        return this.text;
    }

    public int hashCode() {
        int var1 = Integer.hashCode(this.slot);
        var1 = var1 * 31 + this.name.hashCode();
        return var1 * 31 + this.text.hashCode();
    }

    public final int getSlot() {
        return this.slot;
    }

    @NotNull
    public String toString() {
        return this.slot + this.name + this.text;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            int var1, @NotNull String var2, @NotNull String var3) {

        Intrinsics.checkNotNullParameter(var2, "name");
        Intrinsics.checkNotNullParameter(var3, "text");

        return null;
    }

    private AnarchyNavigatorMenuEntry(
            ConstructorPrelude1 constructorPrelude,
            int var1,
            @NotNull String var2,
            @NotNull String var3) {
        super();
        this.slot = var1;
        this.name = var2;
        this.text = var3;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ AnarchyNavigatorMenuEntry copy$default(
            AnarchyNavigatorMenuEntry anarchyNavigatorMenuEntry,
            int n,
            String string,
            String string2,
            int n2,
            Object object) {
        if ((n2 & 1) != 0) {
            n = anarchyNavigatorMenuEntry.slot;
        }
        if ((n2 & 2) != 0) {
            string = anarchyNavigatorMenuEntry.name;
        }
        if ((n2 & 4) != 0) {
            string2 = anarchyNavigatorMenuEntry.text;
        }
        return anarchyNavigatorMenuEntry.copy(n, string, string2);
    }
}
