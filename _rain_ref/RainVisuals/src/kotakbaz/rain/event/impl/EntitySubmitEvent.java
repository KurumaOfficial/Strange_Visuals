package kotakbaz.rain.event.impl;

import kotlin.jvm.internal.Intrinsics;

import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class EntitySubmitEvent {
    @NotNull private final OrderedRenderCommandQueue collector;
    private final float partialTicks;
    @NotNull private final MatrixStack matrices;
    @NotNull private final CameraRenderState cameraState;

    public final float getPartialTicks() {
        return this.partialTicks;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof EntitySubmitEvent var2)) {
            return false;
        } else if (!Intrinsics.areEqual(this.matrices, var2.matrices)) {
            return false;
        } else if (!Intrinsics.areEqual(this.cameraState, var2.cameraState)) {
            return false;
        } else {
            return !Intrinsics.areEqual(this.collector, var2.collector)
                    ? false
                    : Float.compare(this.partialTicks, var2.partialTicks) == 0;
        }
    }

    @NotNull
    public final EntitySubmitEvent copy(
            @NotNull MatrixStack var1,
            @NotNull CameraRenderState var2,
            @NotNull OrderedRenderCommandQueue var3,
            float var4) {
        Intrinsics.checkNotNullParameter(var1, "matrices");
        Intrinsics.checkNotNullParameter(var2, "cameraState");
        Intrinsics.checkNotNullParameter(var3, "collector");
        return new EntitySubmitEvent(var1, var2, var3, var4);
    }

    @NotNull
    public final MatrixStack component1() {
        return this.matrices;
    }

    @NotNull
    public final CameraRenderState getCameraState() {
        return this.cameraState;
    }

    @NotNull
    public String toString() {
        return "" + this.matrices + this.cameraState + this.collector + this.partialTicks;
    }

    @NotNull
    public final CameraRenderState component2() {
        return this.cameraState;
    }

    public int hashCode() {
        int var1 = this.matrices.hashCode();
        var1 = var1 * 31 + this.cameraState.hashCode();
        var1 = var1 * 31 + this.collector.hashCode();
        return var1 * 31 + Float.hashCode(this.partialTicks);
    }

    @NotNull
    public final OrderedRenderCommandQueue component3() {
        return this.collector;
    }

    @NotNull
    public final MatrixStack getMatrices() {
        return this.matrices;
    }

    @NotNull
    public final OrderedRenderCommandQueue getCollector() {
        return this.collector;
    }

    public final float component4() {
        return this.partialTicks;
    }

    public EntitySubmitEvent(
            @NotNull MatrixStack var1,
            @NotNull CameraRenderState var2,
            @NotNull OrderedRenderCommandQueue var3,
            float var4) {
        this(prepareConstructor1(var1, var2, var3, var4), var1, var2, var3, var4);
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull MatrixStack var1,
            @NotNull CameraRenderState var2,
            @NotNull OrderedRenderCommandQueue var3,
            float var4) {

        Intrinsics.checkNotNullParameter(var1, "matrices");
        Intrinsics.checkNotNullParameter(var2, "cameraState");
        Intrinsics.checkNotNullParameter(var3, "collector");

        return null;
    }

    private EntitySubmitEvent(
            ConstructorPrelude1 constructorPrelude,
            @NotNull MatrixStack var1,
            @NotNull CameraRenderState var2,
            @NotNull OrderedRenderCommandQueue var3,
            float var4) {
        super();
        this.matrices = var1;
        this.cameraState = var2;
        this.collector = var3;
        this.partialTicks = var4;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ EntitySubmitEvent copy$default(
            EntitySubmitEvent entitySubmitEvent,
            MatrixStack matrixStack,
            CameraRenderState cameraRenderState,
            OrderedRenderCommandQueue orderedRenderCommandQueue,
            float f,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            matrixStack = entitySubmitEvent.matrices;
        }
        if ((n & 2) != 0) {
            cameraRenderState = entitySubmitEvent.cameraState;
        }
        if ((n & 4) != 0) {
            orderedRenderCommandQueue = entitySubmitEvent.collector;
        }
        if ((n & 8) != 0) {
            f = entitySubmitEvent.partialTicks;
        }
        return entitySubmitEvent.copy(matrixStack, cameraRenderState, orderedRenderCommandQueue, f);
    }
}
