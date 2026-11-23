package kotakbaz.rain.ui.hud;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.awt.Color;

public final class HudEntrySecond {
    @NotNull private final String text;
    @NotNull private final Color color;

    @NotNull
    public String toString() {
        return this.text + this.color;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof HudEntrySecond var2)) {
            return false;
        } else {
            return !Intrinsics.areEqual(this.text, var2.text)
                    ? false
                    : Intrinsics.areEqual(this.color, var2.color);
        }
    }

    @NotNull
    public final String component1() {
        return this.text;
    }

    public int hashCode() {
        int var1 = this.text.hashCode();
        return var1 * 31 + this.color.hashCode();
    }

    @NotNull
    public final Color component2() {
        return this.color;
    }

    @NotNull
    public final HudEntrySecond copy(@NotNull String var1, @NotNull Color var2) {
        Intrinsics.checkNotNullParameter(var1, "text");
        Intrinsics.checkNotNullParameter(var2, "color");
        return new HudEntrySecond(var1, var2);
    }

    public HudEntrySecond(@NotNull String var1, @NotNull Color var2) {
        this(prepareConstructor1(var1, var2), var1, var2);
    }

    @NotNull
    public final Color getColor() {
        return this.color;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull String var1, @NotNull Color var2) {

        Intrinsics.checkNotNullParameter(var1, "text");
        Intrinsics.checkNotNullParameter(var2, "color");

        return null;
    }

    private HudEntrySecond(
            ConstructorPrelude1 constructorPrelude, @NotNull String var1, @NotNull Color var2) {
        super();
        this.text = var1;
        this.color = var2;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ HudEntrySecond copy$default(
            HudEntrySecond hudEntrySecond, String string, Color color, int n, Object object) {
        if ((n & 1) != 0) {
            string = hudEntrySecond.text;
        }
        if ((n & 2) != 0) {
            color = hudEntrySecond.color;
        }
        return hudEntrySecond.copy(string, color);
    }

    public /* synthetic */ HudEntrySecond(
            String string, Color color, int n, DefaultConstructorMarker defaultConstructorMarker) {
        this(string, (((n & 2) != 0) ? (color = HudStyle.INSTANCE.getVALUE_COLOR()) : color));
    }
}
