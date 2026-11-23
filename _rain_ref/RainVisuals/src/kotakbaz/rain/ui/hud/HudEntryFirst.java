package kotakbaz.rain.ui.hud;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class HudEntryFirst {
    @Nullable private final DataLeading leading;
    @NotNull private final String text;

    public int hashCode() {
        int var1 = this.text.hashCode();
        return var1 * 31 + (this.leading == null ? 0 : this.leading.hashCode());
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    @NotNull
    public final HudEntryFirst copy(@NotNull String var1, @Nullable DataLeading var2) {
        Intrinsics.checkNotNullParameter(var1, "text");
        return new HudEntryFirst(var1, var2);
    }

    @Nullable
    public final DataLeading component2() {
        return this.leading;
    }

    public HudEntryFirst(@NotNull String var1, @Nullable DataLeading var2) {
        this(prepareConstructor1(var1, var2), var1, var2);
    }

    @NotNull
    public String toString() {
        return this.text + this.leading;
    }

    @Nullable
    public final DataLeading getLeading() {
        return this.leading;
    }

    @NotNull
    public final String component1() {
        return this.text;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof HudEntryFirst var2)) {
            return false;
        } else {
            return !Intrinsics.areEqual(this.text, var2.text)
                    ? false
                    : Intrinsics.areEqual(this.leading, var2.leading);
        }
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull String var1, @Nullable DataLeading var2) {

        Intrinsics.checkNotNullParameter(var1, "text");

        return null;
    }

    private HudEntryFirst(
            ConstructorPrelude1 constructorPrelude,
            @NotNull String var1,
            @Nullable DataLeading var2) {
        super();
        this.text = var1;
        this.leading = var2;
    }

    // Restored omitted declarations from the independently decompiled class.
    public /* synthetic */ HudEntryFirst(
            String string,
            DataLeading dataLeading,
            int n,
            DefaultConstructorMarker defaultConstructorMarker) {
        this(string, (((n & 2) != 0) ? (dataLeading = null) : dataLeading));
    }

    public static /* synthetic */ HudEntryFirst copy$default(
            HudEntryFirst hudEntryFirst,
            String string,
            DataLeading dataLeading,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            string = hudEntryFirst.text;
        }
        if ((n & 2) != 0) {
            dataLeading = hudEntryFirst.leading;
        }
        return hudEntryFirst.copy(string, dataLeading);
    }
}
