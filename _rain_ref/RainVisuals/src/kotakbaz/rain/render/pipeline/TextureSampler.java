package kotakbaz.rain.render.pipeline;

import kotakbaz.rain.render.texture.GlTextureHandle;
import kotakbaz.rain.render.uniform.SamplerUniform;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.function.IntSupplier;

public final class TextureSampler {
    @Nullable private final GlTextureHandle glTex;
    private final int textureId;
    @Nullable private final IntSupplier textureSupplier;

    public final boolean hasTextureId(int var1) {
        return this.glTex == null && this.textureSupplier == null && this.textureId == var1;
    }

    public TextureSampler(@NotNull IntSupplier var1) {
        this(prepareConstructor1(var1), var1);
    }

    public int hashCode() {
        int var10000;
        if (this.textureSupplier != null) {
            IntSupplier var1 = this.textureSupplier;
            boolean var2 = false;
            var10000 = System.identityHashCode(var1);
        } else if (this.glTex != null) {
            GlTextureHandle var4 = this.glTex;
            boolean var3 = false;
            var10000 = System.identityHashCode(var4);
        } else {
            var10000 = this.textureId;
        }

        return var10000;
    }

    public final boolean hasGlTex(@NotNull GlTextureHandle var1) {
        Intrinsics.checkNotNullParameter(var1, "texture");
        return this.glTex == var1;
    }

    private TextureSampler(int var1, GlTextureHandle var2, IntSupplier var3) {
        this.textureId = var1;
        this.glTex = var2;
        this.textureSupplier = var3;
    }

    public final void apply(@NotNull SamplerUniform var1) {
        Intrinsics.checkNotNullParameter(var1, "uniform");
        GlTextureHandle var2 = this.glTex;
        if (this.textureSupplier != null) {
            var1.set(this.textureSupplier.getAsInt());
        } else if (var2 != null) {
            var1.set(var2);
        } else {
            var1.set(this.textureId);
        }
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof TextureSampler)) {
            return false;
        } else if (this.textureSupplier != null
                || ((TextureSampler) var1).textureSupplier != null) {
            return this.textureSupplier == ((TextureSampler) var1).textureSupplier;
        } else {
            return this.glTex == null && ((TextureSampler) var1).glTex == null
                    ? this.textureId == ((TextureSampler) var1).textureId
                    : this.glTex == ((TextureSampler) var1).glTex;
        }
    }

    public TextureSampler(@NotNull GlTextureHandle var1) {
        this(prepareConstructor2(var1), var1);
    }

    public TextureSampler(int var1) {
        this(var1, null, null);
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(@NotNull IntSupplier var1) {

        Intrinsics.checkNotNullParameter(var1, "textureSupplier");

        return null;
    }

    private TextureSampler(ConstructorPrelude1 constructorPrelude, @NotNull IntSupplier var1) {
        this(0, null, var1);
    }

    private static final class ConstructorPrelude2 {}

    private static ConstructorPrelude2 prepareConstructor2(@NotNull GlTextureHandle var1) {

        Intrinsics.checkNotNullParameter(var1, "glTex");

        return null;
    }

    private TextureSampler(ConstructorPrelude2 constructorPrelude, @NotNull GlTextureHandle var1) {
        this(0, var1, null);
    }
}
