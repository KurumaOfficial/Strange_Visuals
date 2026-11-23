package kotakbaz.rain.event.impl;

import kotakbaz.rain.event.RenderEventData;

import kotlin.jvm.internal.Intrinsics;

import net.minecraft.client.util.math.MatrixStack;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Render3DEvent implements RenderEventData {
    private final float partialTicks;
    @NotNull private final MatrixStack matrices;

    @NotNull
    public final Render3DEvent copy(@NotNull MatrixStack var1, float var2) {
        Intrinsics.checkNotNullParameter(var1, "matrices");
        return new Render3DEvent(var1, var2);
    }

    @NotNull
    public String toString() {
        return "" + this.matrices + this.partialTicks;
    }

    public float getPartialTicks() {
        return this.partialTicks;
    }

    @NotNull
    public MatrixStack getMatrices() {
        return this.matrices;
    }

    public Render3DEvent(@NotNull MatrixStack var1, float var2) {
        this(prepareConstructor1(var1, var2), var1, var2);
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof Render3DEvent var2)) {
            return false;
        } else {
            return !Intrinsics.areEqual(this.matrices, var2.matrices)
                    ? false
                    : Float.compare(this.partialTicks, var2.partialTicks) == 0;
        }
    }

    public int hashCode() {
        int var1 = this.matrices.hashCode();
        return var1 * 31 + Float.hashCode(this.partialTicks);
    }

    @NotNull
    public final MatrixStack component1() {
        return this.matrices;
    }

    public final float component2() {
        return this.partialTicks;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(@NotNull MatrixStack var1, float var2) {

        Intrinsics.checkNotNullParameter(var1, "matrices");

        return null;
    }

    private Render3DEvent(
            ConstructorPrelude1 constructorPrelude, @NotNull MatrixStack var1, float var2) {
        super();
        this.matrices = var1;
        this.partialTicks = var2;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ Render3DEvent copy$default(
            Render3DEvent render3DEvent, MatrixStack matrixStack, float f, int n, Object object) {
        if ((n & 1) != 0) {
            matrixStack = render3DEvent.matrices;
        }
        if ((n & 2) != 0) {
            f = render3DEvent.partialTicks;
        }
        return render3DEvent.copy(matrixStack, f);
    }
}
