package kotakbaz.rain.render.font;

import kotakbaz.rain.render.matrix.RenderMatrices;
import kotakbaz.rain.render.mesh.MeshBuilder;
import kotakbaz.rain.render.mesh.VertexElement;
import kotakbaz.rain.render.state.ScissorState;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.joml.Vector3f;
import org.joml.Vector4f;

public final class MsdfGlyph {
    @NotNull private final float[] colorBuffer;
    private final float height;
    private final float minV;
    private int cachedColor;
    private final float topPosition;
    private final float advance;
    @NotNull private final float[] outlineColorBuffer;
    private boolean colorCached;
    private final int code;
    private final float maxU;
    private final float width;
    private int cachedOutlineColor;
    private boolean outlineColorCached;
    private final float minU;
    private final float maxV;
    @NotNull private final Vector3f currentPos;

    public final float apply(
            @NotNull MeshBuilder var1,
            float var2,
            float var3,
            float var4,
            float var5,
            int var6,
            float var7,
            float var8,
            float var9,
            int var10,
            float var11,
            float var12,
            float var13,
            float var14,
            @NotNull VertexElement var15,
            @NotNull VertexElement var16,
            @NotNull VertexElement var17,
            @NotNull VertexElement var18,
            @NotNull VertexElement var19,
            @NotNull VertexElement var20) {
        Intrinsics.checkNotNullParameter(var1, "buffer");
        Intrinsics.checkNotNullParameter(var15, "eTexture");
        Intrinsics.checkNotNullParameter(var16, "eColor");
        Intrinsics.checkNotNullParameter(var17, "eStyle");
        Intrinsics.checkNotNullParameter(var18, "eOutlineColor");
        Intrinsics.checkNotNullParameter(var19, "eFade");
        Intrinsics.checkNotNullParameter(var20, "eScissor");
        float var21 = var3 - this.topPosition * var5;
        float var22 = this.width * var5;
        float var23 = this.height * var5;
        if (!this.colorCached || this.cachedColor != var6) {
            this.cachedColor = var6;
            this.colorCached = true;
            this.normalizeArgb(var6, this.colorBuffer);
        }

        if (!this.outlineColorCached || this.cachedOutlineColor != var10) {
            this.cachedOutlineColor = var10;
            this.outlineColorCached = true;
            this.normalizeArgb(var10, this.outlineColorBuffer);
        }

        Vector4f var24 = ScissorState.INSTANCE.getCurrentScissorValues();
        this.addVertex(
                var1, var2, var21, var4, this.minU, this.minV, var8, var7, var9, var11, var12,
                var13, var14, var15, var16, var17, var18, var19, var20, var24.x, var24.y, var24.z,
                var24.w);
        this.addVertex(
                var1,
                var2,
                var21 + var23,
                var4,
                this.minU,
                this.maxV,
                var8,
                var7,
                var9,
                var11,
                var12,
                var13,
                var14,
                var15,
                var16,
                var17,
                var18,
                var19,
                var20,
                var24.x,
                var24.y,
                var24.z,
                var24.w);
        this.addVertex(
                var1,
                var2 + var22,
                var21 + var23,
                var4,
                this.maxU,
                this.maxV,
                var8,
                var7,
                var9,
                var11,
                var12,
                var13,
                var14,
                var15,
                var16,
                var17,
                var18,
                var19,
                var20,
                var24.x,
                var24.y,
                var24.z,
                var24.w);
        this.addVertex(
                var1,
                var2 + var22,
                var21,
                var4,
                this.maxU,
                this.minV,
                var8,
                var7,
                var9,
                var11,
                var12,
                var13,
                var14,
                var15,
                var16,
                var17,
                var18,
                var19,
                var20,
                var24.x,
                var24.y,
                var24.z,
                var24.w);
        return this.advance * var5;
    }

    public final int getCode() {
        return this.code;
    }

    public MsdfGlyph(@NotNull FontDataGlyphData var1, float var2, float var3) {
        this(prepareConstructor1(var1, var2, var3), var1, var2, var3);
    }

    private final void addVertex(
            MeshBuilder var1,
            float var2,
            float var3,
            float var4,
            float var5,
            float var6,
            float var7,
            float var8,
            float var9,
            float var10,
            float var11,
            float var12,
            float var13,
            VertexElement var14,
            VertexElement var15,
            VertexElement var16,
            VertexElement var17,
            VertexElement var18,
            VertexElement var19,
            float var20,
            float var21,
            float var22,
            float var23) {
        this.currentPos.set(var2, var3, var4);
        RenderMatrices.INSTANCE.transformPosition(this.currentPos);
        var1.vertex(this.currentPos.x, this.currentPos.y, this.currentPos.z)
                .elementFloat(var14, var5, var6)
                .elementFloat(
                        var15,
                        this.colorBuffer[0],
                        this.colorBuffer[1],
                        this.colorBuffer[2],
                        this.colorBuffer[3])
                .elementFloat(var16, var8, var7, var9)
                .elementFloat(
                        var17,
                        this.outlineColorBuffer[0],
                        this.outlineColorBuffer[1],
                        this.outlineColorBuffer[2],
                        this.outlineColorBuffer[3])
                .elementFloat(var18, var10, var11, var12, var13)
                .elementFloat(var19, var20, var21, var22, var23);
    }

    public final float width(float var1) {
        return this.advance * var1;
    }

    private final void normalizeArgb(int var1, float[] var2) {
        var2[0] = (var1 >> 16 & 0xFF) / 255.0F;
        var2[1] = (var1 >> 8 & 0xFF) / 255.0F;
        var2[2] = (var1 & 0xFF) / 255.0F;
        var2[3] = (var1 >>> 24 & 0xFF) / 255.0F;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull FontDataGlyphData var1, float var2, float var3) {

        Intrinsics.checkNotNullParameter(var1, "data");

        return null;
    }

    private MsdfGlyph(
            ConstructorPrelude1 constructorPrelude,
            @NotNull FontDataGlyphData var1,
            float var2,
            float var3) {
        super();
        this.code = var1.getUnicode();
        this.advance = var1.getAdvance();
        this.currentPos = new Vector3f();
        this.colorBuffer = new float[4];
        this.outlineColorBuffer = new float[4];
        FontDataBoundsData var4 = var1.getAtlasBounds();
        if (var4 != null) {
            this.minU = var4.getLeft() / var2;
            this.maxU = var4.getRight() / var2;
            this.minV = 1.0F - var4.getTop() / var3;
            this.maxV = 1.0F - var4.getBottom() / var3;
        } else {
            this.minU = 0.0F;
            this.maxU = 0.0F;
            this.minV = 0.0F;
            this.maxV = 0.0F;
        }

        FontDataBoundsData var5 = var1.getPlaneBounds();
        if (var5 != null) {
            this.width = var5.getRight() - var5.getLeft();
            this.height = var5.getTop() - var5.getBottom();
            this.topPosition = var5.getTop();
        } else {
            this.width = 0.0F;
            this.height = 0.0F;
            this.topPosition = 0.0F;
        }
    }
}
