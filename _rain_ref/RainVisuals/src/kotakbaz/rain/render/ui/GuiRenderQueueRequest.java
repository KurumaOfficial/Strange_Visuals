package kotakbaz.rain.render.ui;

import kotakbaz.rain.render.pipeline.ClientRenderPipeline;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class GuiRenderQueueRequest {
    private final float x;
    private final float size;
    @NotNull private final ClientRenderPipeline pipeline;
    private final int argb;
    private final float y;

    public GuiRenderQueueRequest(
            float var1, float var2, float var3, int var4, @NotNull ClientRenderPipeline var5) {
        this(prepareConstructor1(var1, var2, var3, var4, var5), var1, var2, var3, var4, var5);
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof GuiRenderQueueRequest var2)) {
            return false;
        } else if (Float.compare(this.x, var2.x) != 0) {
            return false;
        } else if (Float.compare(this.y, var2.y) != 0) {
            return false;
        } else if (Float.compare(this.size, var2.size) != 0) {
            return false;
        } else {
            return this.argb != var2.argb ? false : this.pipeline == var2.pipeline;
        }
    }

    public final float component1() {
        return this.x;
    }

    public final float getX() {
        return this.x;
    }

    @NotNull
    public final GuiRenderQueueRequest copy(
            float var1, float var2, float var3, int var4, @NotNull ClientRenderPipeline var5) {
        Intrinsics.checkNotNullParameter(var5, "pipeline");
        return new GuiRenderQueueRequest(var1, var2, var3, var4, var5);
    }

    @NotNull
    public final ClientRenderPipeline getPipeline() {
        return this.pipeline;
    }

    public final float component3() {
        return this.size;
    }

    public final int getArgb() {
        return this.argb;
    }

    @NotNull
    public final ClientRenderPipeline component5() {
        return this.pipeline;
    }

    public final int component4() {
        return this.argb;
    }

    public final float getY() {
        return this.y;
    }

    public int hashCode() {
        int var1 = Float.hashCode(this.x);
        var1 = var1 * 31 + Float.hashCode(this.y);
        var1 = var1 * 31 + Float.hashCode(this.size);
        var1 = var1 * 31 + Integer.hashCode(this.argb);
        return var1 * 31 + this.pipeline.hashCode();
    }

    public final float component2() {
        return this.y;
    }

    public final float getSize() {
        return this.size;
    }

    @NotNull
    public String toString() {
        return "" + this.x + this.y + this.size + this.argb + this.pipeline;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            float var1, float var2, float var3, int var4, @NotNull ClientRenderPipeline var5) {

        Intrinsics.checkNotNullParameter(var5, "pipeline");

        return null;
    }

    private GuiRenderQueueRequest(
            ConstructorPrelude1 constructorPrelude,
            float var1,
            float var2,
            float var3,
            int var4,
            @NotNull ClientRenderPipeline var5) {
        super();
        this.x = var1;
        this.y = var2;
        this.size = var3;
        this.argb = var4;
        this.pipeline = var5;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ GuiRenderQueueRequest copy$default(
            GuiRenderQueueRequest guiRenderQueueRequest,
            float f,
            float f2,
            float f3,
            int n,
            ClientRenderPipeline clientRenderPipeline,
            int n2,
            Object object) {
        if ((n2 & 1) != 0) {
            f = guiRenderQueueRequest.x;
        }
        if ((n2 & 2) != 0) {
            f2 = guiRenderQueueRequest.y;
        }
        if ((n2 & 4) != 0) {
            f3 = guiRenderQueueRequest.size;
        }
        if ((n2 & 8) != 0) {
            n = guiRenderQueueRequest.argb;
        }
        if ((n2 & 0x10) != 0) {
            clientRenderPipeline = guiRenderQueueRequest.pipeline;
        }
        return guiRenderQueueRequest.copy(f, f2, f3, n, clientRenderPipeline);
    }
}
