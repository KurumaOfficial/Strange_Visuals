package kotakbaz.rain.render.texture;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class TextureLoaderTextureRequest {
    @NotNull private final String path;
    @NotNull private final TextureFiltering filtering;

    @NotNull
    public final TextureFiltering component2() {
        return this.filtering;
    }

    @NotNull
    public final TextureFiltering getFiltering() {
        return this.filtering;
    }

    public int hashCode() {
        int var1 = this.path.hashCode();
        return var1 * 31 + this.filtering.hashCode();
    }

    @NotNull
    public String toString() {
        return this.path + this.filtering;
    }

    public TextureLoaderTextureRequest(@NotNull String var1, @NotNull TextureFiltering var2) {
        this(prepareConstructor1(var1, var2), var1, var2);
    }

    @NotNull
    public final TextureLoaderTextureRequest copy(
            @NotNull String var1, @NotNull TextureFiltering var2) {
        Intrinsics.checkNotNullParameter(var1, "path");
        Intrinsics.checkNotNullParameter(var2, "filtering");
        return new TextureLoaderTextureRequest(var1, var2);
    }

    @NotNull
    public final String getPath() {
        return this.path;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof TextureLoaderTextureRequest var2)) {
            return false;
        } else {
            return !Intrinsics.areEqual(this.path, var2.path)
                    ? false
                    : this.filtering == var2.filtering;
        }
    }

    @NotNull
    public final String component1() {
        return this.path;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull String var1, @NotNull TextureFiltering var2) {

        Intrinsics.checkNotNullParameter(var1, "path");
        Intrinsics.checkNotNullParameter(var2, "filtering");

        return null;
    }

    private TextureLoaderTextureRequest(
            ConstructorPrelude1 constructorPrelude,
            @NotNull String var1,
            @NotNull TextureFiltering var2) {
        super();
        this.path = var1;
        this.filtering = var2;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ TextureLoaderTextureRequest copy$default(
            TextureLoaderTextureRequest textureLoaderTextureRequest,
            String string,
            TextureFiltering textureFiltering,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            string = textureLoaderTextureRequest.path;
        }
        if ((n & 2) != 0) {
            textureFiltering = textureLoaderTextureRequest.filtering;
        }
        return textureLoaderTextureRequest.copy(string, textureFiltering);
    }
}
