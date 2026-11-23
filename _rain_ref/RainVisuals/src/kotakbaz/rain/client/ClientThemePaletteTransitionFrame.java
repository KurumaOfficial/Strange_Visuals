package kotakbaz.rain.client;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.awt.Color;

public final class ClientThemePaletteTransitionFrame {
    @NotNull private final ClientThemePalette palette;
    @NotNull private final Color accent;

    @NotNull
    public final Color component1() {
        return this.accent;
    }

    @NotNull
    public String toString() {
        return "" + this.accent + this.palette;
    }

    @NotNull
    public final ClientThemePalette component2() {
        return this.palette;
    }

    @NotNull
    public final Color getAccent() {
        return this.accent;
    }

    public int hashCode() {
        int var1 = this.accent.hashCode();
        return var1 * 31 + this.palette.hashCode();
    }

    @NotNull
    public final ClientThemePaletteTransitionFrame copy(
            @NotNull Color var1, @NotNull ClientThemePalette var2) {
        Intrinsics.checkNotNullParameter(var1, "accent");
        Intrinsics.checkNotNullParameter(var2, "palette");
        return new ClientThemePaletteTransitionFrame(var1, var2);
    }

    @NotNull
    public final ClientThemePalette getPalette() {
        return this.palette;
    }

    public ClientThemePaletteTransitionFrame(
            @NotNull Color var1, @NotNull ClientThemePalette var2) {
        this(prepareConstructor1(var1, var2), var1, var2);
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof ClientThemePaletteTransitionFrame var2)) {
            return false;
        } else {
            return !Intrinsics.areEqual(this.accent, var2.accent)
                    ? false
                    : Intrinsics.areEqual(this.palette, var2.palette);
        }
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull Color var1, @NotNull ClientThemePalette var2) {

        Intrinsics.checkNotNullParameter(var1, "accent");
        Intrinsics.checkNotNullParameter(var2, "palette");

        return null;
    }

    private ClientThemePaletteTransitionFrame(
            ConstructorPrelude1 constructorPrelude,
            @NotNull Color var1,
            @NotNull ClientThemePalette var2) {
        super();
        this.accent = var1;
        this.palette = var2;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ ClientThemePaletteTransitionFrame copy$default(
            ClientThemePaletteTransitionFrame clientThemePaletteTransitionFrame,
            Color color,
            ClientThemePalette clientThemePalette,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            color = clientThemePaletteTransitionFrame.accent;
        }
        if ((n & 2) != 0) {
            clientThemePalette = clientThemePaletteTransitionFrame.palette;
        }
        return clientThemePaletteTransitionFrame.copy(color, clientThemePalette);
    }
}
