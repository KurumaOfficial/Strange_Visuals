package kotakbaz.rain.ui.hud;

import kotlin.jvm.internal.Intrinsics;

import net.minecraft.util.Identifier;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class DataLeadingResourceTexture implements DataLeading {
    @NotNull private final Identifier texture;

    public DataLeadingResourceTexture(@NotNull Identifier var1) {
        this(prepareConstructor1(var1), var1);
    }

    @NotNull
    public final Identifier component1() {
        return this.texture;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else {
            return !(var1 instanceof DataLeadingResourceTexture var2)
                    ? false
                    : Intrinsics.areEqual(this.texture, var2.texture);
        }
    }

    @NotNull
    public final Identifier getTexture() {
        return this.texture;
    }

    @NotNull
    public String toString() {
        return this.texture + "";
    }

    public int hashCode() {
        return this.texture.hashCode();
    }

    @NotNull
    public final DataLeadingResourceTexture copy(@NotNull Identifier var1) {
        Intrinsics.checkNotNullParameter(var1, "texture");
        return new DataLeadingResourceTexture(var1);
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(@NotNull Identifier var1) {

        Intrinsics.checkNotNullParameter(var1, "texture");

        return null;
    }

    private DataLeadingResourceTexture(
            ConstructorPrelude1 constructorPrelude, @NotNull Identifier var1) {
        super();
        this.texture = var1;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ DataLeadingResourceTexture copy$default(
            DataLeadingResourceTexture dataLeadingResourceTexture,
            Identifier identifier,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            identifier = dataLeadingResourceTexture.texture;
        }
        return dataLeadingResourceTexture.copy(identifier);
    }
}
