package kotakbaz.rain.event.impl;

import kotakbaz.rain.event.RenderEventData;

import kotlin.jvm.internal.Intrinsics;

import net.minecraft.client.util.math.MatrixStack;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class DepthRender3DEvent implements RenderEventData {
    @NotNull private final MatrixStack matrices;
    private final float partialTicks;

    @NotNull
    public final MatrixStack component1() {
        return this.matrices;
    }

    public final float component2() {
        return this.partialTicks;
    }

    public int hashCode() {
        int var1 = this.matrices.hashCode();
        return var1 * 31 + Float.hashCode(this.partialTicks);
    }

    @NotNull
    public String toString() {
        return "" + this.matrices + this.partialTicks;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof DepthRender3DEvent var2)) {
            return false;
        } else {
            return !Intrinsics.areEqual(this.matrices, var2.matrices)
                    ? false
                    : Float.compare(this.partialTicks, var2.partialTicks) == 0;
        }
    }

    @NotNull
    public final DepthRender3DEvent copy(@NotNull MatrixStack var1, float var2) {
        Intrinsics.checkNotNullParameter(var1, "matrices");
        return new DepthRender3DEvent(var1, var2);
    }

    public DepthRender3DEvent(@NotNull MatrixStack var1, float var2) {
        this(prepareConstructor1(var1, var2), var1, var2);
    }

    @NotNull
    @Override
    public MatrixStack getMatrices() {
        return this.matrices;
    }

    @Override
    public float getPartialTicks() {
        return this.partialTicks;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(@NotNull MatrixStack var1, float var2) {

        Intrinsics.checkNotNullParameter(var1, "matrices");

        return null;
    }

    private DepthRender3DEvent(
            ConstructorPrelude1 constructorPrelude, @NotNull MatrixStack var1, float var2) {
        super();
        this.matrices = var1;
        this.partialTicks = var2;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ DepthRender3DEvent copy$default(
            DepthRender3DEvent depthRender3DEvent,
            MatrixStack matrixStack,
            float f,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            matrixStack = depthRender3DEvent.matrices;
        }
        if ((n & 2) != 0) {
            f = depthRender3DEvent.partialTicks;
        }
        return depthRender3DEvent.copy(matrixStack, f);
    }
}
