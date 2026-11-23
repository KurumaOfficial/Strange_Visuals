package kotakbaz.rain.module.modules.hud;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.awt.Color;

public final class NotifyModuleMessageSegment {
    @NotNull private final String text;
    @Nullable private final Color color;
    private final boolean isAction;

    @NotNull
    public String toString() {
        return this.text + this.color + this.isAction;
    }

    public final boolean component3() {
        return this.isAction;
    }

    @NotNull
    public final String component1() {
        return this.text;
    }

    @Nullable
    public final Color component2() {
        return this.color;
    }

    @Nullable
    public final Color getColor() {
        return this.color;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public NotifyModuleMessageSegment(@NotNull String var1, @Nullable Color var2, boolean var3) {
        this(prepareConstructor1(var1, var2, var3), var1, var2, var3);
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof NotifyModuleMessageSegment var2)) {
            return false;
        } else if (!Intrinsics.areEqual(this.text, var2.text)) {
            return false;
        } else {
            return !Intrinsics.areEqual(this.color, var2.color)
                    ? false
                    : this.isAction == var2.isAction;
        }
    }

    public int hashCode() {
        int var1 = this.text.hashCode();
        var1 = var1 * 31 + (this.color == null ? 0 : this.color.hashCode());
        return var1 * 31 + Boolean.hashCode(this.isAction);
    }

    @NotNull
    public final NotifyModuleMessageSegment copy(
            @NotNull String var1, @Nullable Color var2, boolean var3) {
        Intrinsics.checkNotNullParameter(var1, "text");
        return new NotifyModuleMessageSegment(var1, var2, var3);
    }

    public final boolean isAction() {
        return this.isAction;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull String var1, @Nullable Color var2, boolean var3) {

        Intrinsics.checkNotNullParameter(var1, "text");

        return null;
    }

    private NotifyModuleMessageSegment(
            ConstructorPrelude1 constructorPrelude,
            @NotNull String var1,
            @Nullable Color var2,
            boolean var3) {
        super();
        this.text = var1;
        this.color = var2;
        this.isAction = var3;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ NotifyModuleMessageSegment copy$default(
            NotifyModuleMessageSegment notifyModuleMessageSegment,
            String string,
            Color color,
            boolean bl,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            string = notifyModuleMessageSegment.text;
        }
        if ((n & 2) != 0) {
            color = notifyModuleMessageSegment.color;
        }
        if ((n & 4) != 0) {
            bl = notifyModuleMessageSegment.isAction;
        }
        return notifyModuleMessageSegment.copy(string, color, bl);
    }

    public /* synthetic */ NotifyModuleMessageSegment(
            String string,
            Color color,
            boolean bl,
            int n,
            DefaultConstructorMarker defaultConstructorMarker) {
        this(
                string,
                (((n & 2) != 0) ? (color = null) : color),
                (((n & 4) != 0) ? (bl = false) : bl));
    }
}
