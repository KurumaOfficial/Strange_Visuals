package kotakbaz.rain.ui.hud;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class DataLeadingGlyph implements DataLeading {
    @NotNull private final String text;

    @NotNull
    public final String component1() {
        return this.text;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public DataLeadingGlyph(@NotNull String var1) {
        this(prepareConstructor1(var1), var1);
    }

    @NotNull
    public String toString() {
        return this.text + "";
    }

    public int hashCode() {
        return this.text.hashCode();
    }

    @NotNull
    public final DataLeadingGlyph copy(@NotNull String var1) {
        Intrinsics.checkNotNullParameter(var1, "text");
        return new DataLeadingGlyph(var1);
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else {
            return !(var1 instanceof DataLeadingGlyph var2)
                    ? false
                    : Intrinsics.areEqual(this.text, var2.text);
        }
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(@NotNull String var1) {

        Intrinsics.checkNotNullParameter(var1, "text");

        return null;
    }

    private DataLeadingGlyph(ConstructorPrelude1 constructorPrelude, @NotNull String var1) {
        super();
        this.text = var1;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ DataLeadingGlyph copy$default(
            DataLeadingGlyph dataLeadingGlyph, String string, int n, Object object) {
        if ((n & 1) != 0) {
            string = dataLeadingGlyph.text;
        }
        return dataLeadingGlyph.copy(string);
    }
}
