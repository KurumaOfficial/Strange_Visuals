package kotakbaz.rain.render.shape;

import kotakbaz.rain.render.mesh.MeshBuilder;
import kotakbaz.rain.render.pipeline.ClientRenderPipeline;
import kotakbaz.rain.render.pipeline.Renderable;
import kotakbaz.rain.util.color.QuadColor;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.joml.Vector4f;

import java.awt.Color;

public abstract class AbstractRectRenderer extends Renderable {
    @NotNull private final QuadColor cachedColor;
    @NotNull private final Vector4f cachedRadius;
    @NotNull private final Vector4f cachedCoords;
    @NotNull private ClientRenderPipeline currentPipeline = ClientRenderPipeline.LOW;

    @NotNull
    protected final QuadColor getCachedColor() {
        return this.cachedColor;
    }

    protected final void buildQuad(
            @NotNull MeshBuilder var1,
            float var2,
            float var3,
            float var4,
            float var5,
            @NotNull Vector4f var6,
            @NotNull float[] var7) {
        Intrinsics.checkNotNullParameter(var1, "builder");
        Intrinsics.checkNotNullParameter(var6, "radius");
        Intrinsics.checkNotNullParameter(var7, "extra");
        this.uploadVertex(var1, var2, var3, var4, var5, var6.x, 0, var7);
        this.uploadVertex(var1, var2, var3 + var5, var4, var5, var6.z, 1, var7);
        this.uploadVertex(var1, var2 + var4, var3 + var5, var4, var5, var6.w, 2, var7);
        this.uploadVertex(var1, var2 + var4, var3, var4, var5, var6.y, 3, var7);
    }

    @NotNull
    protected final ClientRenderPipeline getCurrentPipeline() {
        return this.currentPipeline;
    }

    @NotNull
    protected final Vector4f calcSmoothness(float var1, float var2, float var3, float var4) {
        Vector4f var10000 = this.cachedCoords.set(var1, var2, var3, var4);
        Intrinsics.checkNotNullExpressionValue(var10000, "set(...)");
        return var10000;
    }

    @NotNull
    protected final Vector4f getCachedRadius() {
        return this.cachedRadius;
    }

    protected abstract void uploadVertex(
            @NotNull MeshBuilder var1,
            float var2,
            float var3,
            float var4,
            float var5,
            float var6,
            int var7,
            @NotNull float[] var8);

    @NotNull
    protected final Vector4f getCachedCoords() {
        return this.cachedCoords;
    }

    public AbstractRectRenderer() {
        this.cachedRadius = new Vector4f();
        Color var10003 = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(Color.WHITE, "WHITE");
        this.cachedColor = new QuadColor(var10003);
        this.cachedCoords = new Vector4f();
    }

    @NotNull
    public final AbstractRectRenderer priority(@NotNull ClientRenderPipeline var1) {
        Intrinsics.checkNotNullParameter(var1, "pipeline");
        this.currentPipeline = var1;
        return this;
    }

    protected final void setCurrentPipeline(@NotNull ClientRenderPipeline var1) {
        Intrinsics.checkNotNullParameter(var1, "<set-?>");
        this.currentPipeline = var1;
    }
}
