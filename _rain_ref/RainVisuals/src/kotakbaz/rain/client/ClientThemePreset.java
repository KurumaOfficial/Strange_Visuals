package kotakbaz.rain.client;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.awt.Color;

public final class ClientThemePreset {
    @NotNull private final String name;
    @NotNull private final Color color;

    @NotNull
    public final ClientThemePreset copy(@NotNull String var1, @NotNull Color var2) {
        Intrinsics.checkNotNullParameter(var1, "name");
        Intrinsics.checkNotNullParameter(var2, "color");
        return new ClientThemePreset(var1, var2);
    }

    @NotNull
    public String toString() {
        return this.name + this.color;
    }

    public int hashCode() {
        int var1 = this.name.hashCode();
        return var1 * 31 + this.color.hashCode();
    }

    @NotNull
    public final String component1() {
        return this.name;
    }

    @NotNull
    public final Color getColor() {
        return this.color;
    }

    public ClientThemePreset(@NotNull String var1, @NotNull Color var2) {
        this(prepareConstructor1(var1, var2), var1, var2);
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof ClientThemePreset var2)) {
            return false;
        } else {
            return !Intrinsics.areEqual(this.name, var2.name)
                    ? false
                    : Intrinsics.areEqual(this.color, var2.color);
        }
    }

    @NotNull
    public final Color component2() {
        return this.color;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull String var1, @NotNull Color var2) {

        Intrinsics.checkNotNullParameter(var1, "name");
        Intrinsics.checkNotNullParameter(var2, "color");

        return null;
    }

    private ClientThemePreset(
            ConstructorPrelude1 constructorPrelude, @NotNull String var1, @NotNull Color var2) {
        super();
        this.name = var1;
        this.color = var2;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ ClientThemePreset copy$default(
            ClientThemePreset clientThemePreset, String string, Color color, int n, Object object) {
        if ((n & 1) != 0) {
            string = clientThemePreset.name;
        }
        if ((n & 2) != 0) {
            color = clientThemePreset.color;
        }
        return clientThemePreset.copy(string, color);
    }
}
