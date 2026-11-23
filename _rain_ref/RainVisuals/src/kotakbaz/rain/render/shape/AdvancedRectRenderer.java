package kotakbaz.rain.render.shape;

import kotakbaz.rain.render.Renderers;
import kotakbaz.rain.render.buffer.GlDataType;
import kotakbaz.rain.render.color.RenderColors;
import kotakbaz.rain.render.matrix.RenderMatrices;
import kotakbaz.rain.render.mesh.IMesh;
import kotakbaz.rain.render.mesh.MeshBuilder;
import kotakbaz.rain.render.mesh.MeshVertexFormat;
import kotakbaz.rain.render.mesh.PrimitiveDrawMode;
import kotakbaz.rain.render.mesh.VertexElement;
import kotakbaz.rain.render.pipeline.RectType;
import kotakbaz.rain.render.pipeline.TextureSampler;
import kotakbaz.rain.render.shader.GlProgram;
import kotakbaz.rain.render.state.ScissorState;
import kotakbaz.rain.render.texture.GlTextureHandle;
import kotakbaz.rain.render.uniform.SamplerUniform;
import kotakbaz.rain.render.uniform.UniformType;
import kotakbaz.rain.util.color.QuadColor;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;
import org.joml.Vector4f;

import java.awt.Color;

public final class AdvancedRectRenderer extends AbstractRectRenderer {
    private SamplerUniform textureUniform;
    @NotNull private TextureSampler currentSampler;
    private float pixelGridSize;
    private VertexElement eBorderW;
    private VertexElement eTopLeft;
    private VertexElement eMix;
    private VertexElement eAlpha;
    @NotNull private final GlTextureHandle[] glTexKeys;
    @NotNull private final TextureSampler[] textureIdSamplers;
    private VertexElement eType;
    private VertexElement eRadius;
    private VertexElement eBorderC;
    @NotNull public static final AdvancedRectRendererCompanion Companion;
    private VertexElement eMode;
    @NotNull private RectType rectType = RectType.BASIC;
    @NotNull private final float[] colorBuffer;
    private float alpha = 1.0f;
    private VertexElement eTexture;
    private VertexElement eSize;
    @NotNull private final TextureSampler[] glTexSamplers;
    @NotNull private final float[] dataBuffer;
    private static final MeshVertexFormat VERTEX_FORMAT;
    private VertexElement eScissor;
    @NotNull private final Vector3f currentPos;
    private float borderWidth;
    private VertexElement eTopRight;
    @NotNull private static final Color TRANSPARENT;
    private VertexElement eBotLeft;
    private VertexElement eBotRight;
    private float mix;
    @NotNull private final int[] textureIdKeys = new int[64];
    @NotNull private Color borderColor;

    @NotNull
    public final AdvancedRectRenderer type(@NotNull RectType rectTypeValue2) {
        Intrinsics.checkNotNullParameter((Object) rectTypeValue2, "type");
        this.rectType = rectTypeValue2;
        return this;
    }

    @Override
    protected void uploadVertex(
            @NotNull MeshBuilder meshBuilder,
            float f,
            float f2,
            float f3,
            float f4,
            float f5,
            int n,
            @NotNull float[] fArray) {
        Intrinsics.checkNotNullParameter(meshBuilder, "builder");
        Intrinsics.checkNotNullParameter(fArray, "extra");
        float f6 = fArray[0];
        float f7 = fArray[1];
        float f8 = fArray[2];
        float f9 = fArray[3];
        float f10 = fArray[4];
        float f11 = fArray[5];
        float f12 = fArray[6];
        float f13 = fArray[7];
        float f14 = f8 + f10;
        float f15 = f9 + f11;
        float f16 = 0.0f;
        float f17 = 0.0f;
        switch (n) {
            case 0:
                {
                    f16 = f8;
                    f17 = f15;
                    break;
                }
            case 1:
                {
                    f16 = f8;
                    f17 = f9;
                    break;
                }
            case 2:
                {
                    f16 = f14;
                    f17 = f9;
                    break;
                }
            case 3:
                {
                    f16 = f14;
                    f17 = f15;
                    break;
                }
            default:
                {
                    f16 = 0.0f;
                    f17 = 0.0f;
                }
        }
        float f18 = fArray[28];
        float f19 = fArray[29];
        float f20 = fArray[30];
        float f21 = fArray[31];
        Vector4f vector4f = ScissorState.INSTANCE.getCurrentScissorValues();
        this.currentPos.set(f, f2, 0.0f);
        RenderMatrices.INSTANCE.transformPosition(this.currentPos);
        Object object = meshBuilder.vertex(this.currentPos.x, this.currentPos.y, this.currentPos.z);
        VertexElement vertexElement = this.eTopRight;
        if (vertexElement == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eTopRight");
            vertexElement = null;
        }
        MeshBuilder meshBuilder2 =
                ((MeshBuilder) object)
                        .elementFloat(
                                vertexElement, fArray[12], fArray[13], fArray[14], fArray[15]);
        VertexElement vertexElement2 = this.eTopLeft;
        if (vertexElement2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eTopLeft");
            vertexElement2 = null;
        }
        MeshBuilder meshBuilder3 =
                meshBuilder2.elementFloat(
                        vertexElement2, fArray[16], fArray[17], fArray[18], fArray[19]);
        VertexElement vertexElement3 = this.eBotRight;
        if (vertexElement3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eBotRight");
            vertexElement3 = null;
        }
        MeshBuilder meshBuilder4 =
                meshBuilder3.elementFloat(
                        vertexElement3, fArray[20], fArray[21], fArray[22], fArray[23]);
        VertexElement vertexElement4 = this.eBotLeft;
        if (vertexElement4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eBotLeft");
            vertexElement4 = null;
        }
        MeshBuilder meshBuilder5 =
                meshBuilder4.elementFloat(
                        vertexElement4, fArray[24], fArray[25], fArray[26], fArray[27]);
        VertexElement vertexElement5 = this.eTexture;
        if (vertexElement5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eTexture");
            vertexElement5 = null;
        }
        MeshBuilder meshBuilder6 = meshBuilder5.elementFloat(vertexElement5, f16, f17);
        VertexElement vertexElement6 = this.eSize;
        if (vertexElement6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eSize");
            vertexElement6 = null;
        }
        MeshBuilder meshBuilder7 = meshBuilder6.elementFloat(vertexElement6, f3, f4);
        VertexElement vertexElement7 = this.eRadius;
        if (vertexElement7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eRadius");
            vertexElement7 = null;
        }
        MeshBuilder meshBuilder8 = meshBuilder7.elementFloat(vertexElement7, f18, f20, f19, f21);
        VertexElement vertexElement8 = this.eMix;
        if (vertexElement8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eMix");
            vertexElement8 = null;
        }
        MeshBuilder meshBuilder9 = meshBuilder8.elementFloat(vertexElement8, f7);
        VertexElement vertexElement9 = this.eAlpha;
        if (vertexElement9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eAlpha");
            vertexElement9 = null;
        }
        MeshBuilder meshBuilder10 = meshBuilder9.elementFloat(vertexElement9, f12);
        VertexElement vertexElement10 = this.eMode;
        if (vertexElement10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eMode");
            vertexElement10 = null;
        }
        MeshBuilder meshBuilder11 = meshBuilder10.elementFloat(vertexElement10, f6);
        VertexElement vertexElement11 = this.eBorderW;
        if (vertexElement11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eBorderW");
            vertexElement11 = null;
        }
        MeshBuilder meshBuilder12 = meshBuilder11.elementFloat(vertexElement11, f13);
        VertexElement vertexElement12 = this.eBorderC;
        if (vertexElement12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eBorderC");
            vertexElement12 = null;
        }
        MeshBuilder meshBuilder13 =
                meshBuilder12.elementFloat(
                        vertexElement12, fArray[8], fArray[9], fArray[10], fArray[11]);
        VertexElement vertexElement13 = this.eType;
        if (vertexElement13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eType");
            vertexElement13 = null;
        }
        MeshBuilder meshBuilder14 =
                meshBuilder13.elementFloat(vertexElement13, this.rectType.getValue());
        VertexElement vertexElement14 = this.eScissor;
        if (vertexElement14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eScissor");
            vertexElement14 = null;
        }
        meshBuilder14.elementFloat(vertexElement14, vector4f.x, vector4f.y, vector4f.z, vector4f.w);
    }

    @NotNull
    public final AdvancedRectRenderer texture(@Nullable TextureSampler textureSampler) {
        if (textureSampler == null) {
            if (!this.currentSampler.hasTextureId(0)) {
                this.currentSampler = this.samplerFor(0);
            }
        } else if (!Intrinsics.areEqual(this.currentSampler, textureSampler)) {
            this.currentSampler = textureSampler;
        }
        this.rectType = RectType.TEXTURE;
        return this;
    }

    public final void drawRect(
            float f,
            float f2,
            float f3,
            float f4,
            @NotNull QuadColor quadColor,
            @NotNull Vector4f vector4f) {
        Intrinsics.checkNotNullParameter(quadColor, "color");
        Intrinsics.checkNotNullParameter(vector4f, "radius");
        this.drawRect(f, f2, f3, f4, quadColor, vector4f, 0.0f, TRANSPARENT);
    }

    public final void drawTexture(
            float f,
            float f2,
            float f3,
            float f4,
            @NotNull QuadColor quadColor,
            float f5,
            float f6,
            float f7,
            float f8,
            float f9,
            float f10,
            @NotNull Vector4f vector4f) {
        Intrinsics.checkNotNullParameter(quadColor, "color");
        Intrinsics.checkNotNullParameter(vector4f, "radius");
        this.rectType = RectType.TEXTURE;
        this.drawConst(
                f,
                f2,
                f3,
                f4,
                quadColor,
                vector4f,
                f5,
                f7,
                f8,
                f9,
                f10,
                f6,
                this.borderWidth,
                this.borderColor);
    }

    @Override
    public void load() {
        if (this.getGlProgram() == null) {
            this.setGlProgram(
                    this.createShaderBuilder(this.name(), this.shader(), this.shader())
                            .sampler("uTexture")
                            .build());
        }
        MeshVertexFormat meshVertexFormat = VERTEX_FORMAT;
        VertexElement vertexElement = meshVertexFormat.getVertexElement("TopRightColor");
        Intrinsics.checkNotNullExpressionValue(vertexElement, "getVertexElement(...)");
        this.eTopRight = vertexElement;
        VertexElement vertexElement2 = meshVertexFormat.getVertexElement("TopLeftColor");
        Intrinsics.checkNotNullExpressionValue(vertexElement2, "getVertexElement(...)");
        this.eTopLeft = vertexElement2;
        VertexElement vertexElement3 = meshVertexFormat.getVertexElement("BottomRightColor");
        Intrinsics.checkNotNullExpressionValue(vertexElement3, "getVertexElement(...)");
        this.eBotRight = vertexElement3;
        VertexElement vertexElement4 = meshVertexFormat.getVertexElement("BottomLeftColor");
        Intrinsics.checkNotNullExpressionValue(vertexElement4, "getVertexElement(...)");
        this.eBotLeft = vertexElement4;
        VertexElement vertexElement5 = meshVertexFormat.getVertexElement("Texture");
        Intrinsics.checkNotNullExpressionValue(vertexElement5, "getVertexElement(...)");
        this.eTexture = vertexElement5;
        VertexElement vertexElement6 = meshVertexFormat.getVertexElement("Size");
        Intrinsics.checkNotNullExpressionValue(vertexElement6, "getVertexElement(...)");
        this.eSize = vertexElement6;
        VertexElement vertexElement7 = meshVertexFormat.getVertexElement("Radius");
        Intrinsics.checkNotNullExpressionValue(vertexElement7, "getVertexElement(...)");
        this.eRadius = vertexElement7;
        VertexElement vertexElement8 = meshVertexFormat.getVertexElement("Mix");
        Intrinsics.checkNotNullExpressionValue(vertexElement8, "getVertexElement(...)");
        this.eMix = vertexElement8;
        VertexElement vertexElement9 = meshVertexFormat.getVertexElement("Alpha");
        Intrinsics.checkNotNullExpressionValue(vertexElement9, "getVertexElement(...)");
        this.eAlpha = vertexElement9;
        VertexElement vertexElement10 = meshVertexFormat.getVertexElement("Mode");
        Intrinsics.checkNotNullExpressionValue(vertexElement10, "getVertexElement(...)");
        this.eMode = vertexElement10;
        VertexElement vertexElement11 = meshVertexFormat.getVertexElement("BorderWidth");
        Intrinsics.checkNotNullExpressionValue(vertexElement11, "getVertexElement(...)");
        this.eBorderW = vertexElement11;
        VertexElement vertexElement12 = meshVertexFormat.getVertexElement("BorderColor");
        Intrinsics.checkNotNullExpressionValue(vertexElement12, "getVertexElement(...)");
        this.eBorderC = vertexElement12;
        VertexElement vertexElement13 = meshVertexFormat.getVertexElement("Type");
        Intrinsics.checkNotNullExpressionValue(vertexElement13, "getVertexElement(...)");
        this.eType = vertexElement13;
        VertexElement vertexElement14 = meshVertexFormat.getVertexElement("Scissor");
        Intrinsics.checkNotNullExpressionValue(vertexElement14, "getVertexElement(...)");
        this.eScissor = vertexElement14;
        GlProgram glProgram = this.getGlProgram();
        Intrinsics.checkNotNull(glProgram);
        SamplerUniform samplerUniform = glProgram.getUniform("uTexture", UniformType.SAMPLER);
        Intrinsics.checkNotNullExpressionValue(samplerUniform, "getUniform(...)");
        this.textureUniform = samplerUniform;
    }

    @Override
    public PrimitiveDrawMode drawMode() {
        return PrimitiveDrawMode.QUADS;
    }

    @NotNull
    public final AdvancedRectRenderer radialGradient() {
        this.pixelGridSize = -1.0f;
        return this;
    }

    public final void drawShadow(
            float f,
            float f2,
            float f3,
            float f4,
            @NotNull Vector4f vector4f,
            float f5,
            @NotNull Color color,
            float f6) {
        Intrinsics.checkNotNullParameter(vector4f, "radius");
        Intrinsics.checkNotNullParameter(color, "color");
        if (f3 <= 0.0f || f4 <= 0.0f || f5 <= 0.0f || color.getAlpha() == 0) {
            return;
        }
        float f7 = f5 * 0.5f;
        float f8 = RangesKt.coerceAtLeast(f6, 0.0f);
        float f9 = f7 * 3.0f + f8;
        float f10 = Math.min(f3, f4) * 0.5f;
        this.rectType = RectType.SHADOW;
        if (!this.currentSampler.hasTextureId(0)) {
            this.currentSampler = this.samplerFor(0);
        }
        this.getCachedColor().set(color);
        this.getCachedRadius()
                .set(
                        RangesKt.coerceIn(vector4f.x, 0.0f, f10),
                        RangesKt.coerceIn(vector4f.y, 0.0f, f10),
                        RangesKt.coerceIn(vector4f.z, 0.0f, f10),
                        RangesKt.coerceIn(vector4f.w, 0.0f, f10));
        this.pixelGridSize = f8;
        this.drawConst(
                f - f9,
                f2 - f9,
                f3 + f9 * 2.0f,
                f4 + f9 * 2.0f,
                this.getCachedColor(),
                this.getCachedRadius(),
                f7,
                0.0f,
                0.0f,
                0.0f,
                0.0f,
                1.0f,
                f9,
                TRANSPARENT);
        this.pixelGridSize = 0.0f;
    }

    @NotNull
    public final AdvancedRectRenderer pixelated(float f) {
        this.pixelGridSize = RangesKt.coerceAtLeast(f, 0.0f);
        return this;
    }

    @NotNull
    public final AdvancedRectRenderer border(float f, @NotNull Color color) {
        Intrinsics.checkNotNullParameter(color, "color");
        this.borderWidth = f;
        this.borderColor = color;
        return this;
    }

    public final void drawRect(
            float f,
            float f2,
            float f3,
            float f4,
            @NotNull Color color,
            @NotNull Vector4f vector4f) {
        QuadColor quadColor;
        Intrinsics.checkNotNullParameter(color, "color");
        Intrinsics.checkNotNullParameter(vector4f, "radius");
        QuadColor quadColor2 = quadColor = this.getCachedColor();
        float f5 = f4;
        float f6 = f3;
        float f7 = f2;
        float f8 = f;
        AdvancedRectRenderer advancedRectRenderer = this;
        boolean bl = false;
        quadColor2.set(color);
        Unit unit = Unit.INSTANCE;
        advancedRectRenderer.drawRect(f8, f7, f6, f5, quadColor, vector4f, 0.0f, TRANSPARENT);
    }

    private final TextureSampler samplerFor(int n) {
        TextureSampler textureSampler;
        int n2 = (n ^ n >>> 16) & this.textureIdSamplers.length - 1;
        TextureSampler textureSampler2 = this.textureIdSamplers[n2];
        if (textureSampler2 != null && this.textureIdKeys[n2] == n) {
            return textureSampler2;
        }
        TextureSampler textureSampler3 = textureSampler = new TextureSampler(n);
        boolean bl = false;
        this.textureIdKeys[n2] = n;
        this.textureIdSamplers[n2] = textureSampler3;
        return textureSampler;
    }

    @NotNull
    public final AdvancedRectRenderer round(@NotNull Vector4f vector4f) {
        Intrinsics.checkNotNullParameter(vector4f, "r");
        this.getCachedRadius().set(vector4f);
        return this;
    }

    @Override
    public void renderBatch(@Nullable IMesh iMesh, @Nullable Object object) {
        if (object instanceof TextureSampler) {
            TextureSampler textureSampler = (TextureSampler) object;
            SamplerUniform samplerUniform = this.textureUniform;
            if (samplerUniform == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textureUniform");
                samplerUniform = null;
            }
            textureSampler.apply(samplerUniform);
        } else if (object instanceof Integer) {
            SamplerUniform samplerUniform = this.textureUniform;
            if (samplerUniform == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textureUniform");
                samplerUniform = null;
            }
            samplerUniform.set(((Number) object).intValue());
        }
        super.renderBatch(iMesh, object);
    }

    @Override
    @NotNull
    public MeshVertexFormat vertexFormat() {
        MeshVertexFormat meshVertexFormat = VERTEX_FORMAT;
        Intrinsics.checkNotNullExpressionValue(meshVertexFormat, "VERTEX_FORMAT");
        return meshVertexFormat;
    }

    public final void drawRect(
            float f, float f2, float f3, float f4, @NotNull Color color, float f5) {
        Intrinsics.checkNotNullParameter(color, "color");
        this.getCachedColor().set(color);
        this.getCachedRadius().set(f5, f5, f5, f5);
        this.drawRect(
                f, f2, f3, f4, this.getCachedColor(), this.getCachedRadius(), 0.0f, TRANSPARENT);
    }

    public static /* synthetic */ void drawShadow$default(
            AdvancedRectRenderer advancedRectRenderer,
            float f,
            float f2,
            float f3,
            float f4,
            Vector4f vector4f,
            float f5,
            Color color,
            float f6,
            int n,
            Object object) {
        if ((n & 0x80) != 0) {
            f6 = 0.0f;
        }
        advancedRectRenderer.drawShadow(f, f2, f3, f4, vector4f, f5, color, f6);
    }

    @NotNull
    public final AdvancedRectRenderer color(
            @NotNull Color color,
            @NotNull Color color2,
            @NotNull Color color3,
            @NotNull Color color4) {
        Intrinsics.checkNotNullParameter(color, "c1");
        Intrinsics.checkNotNullParameter(color2, "c2");
        Intrinsics.checkNotNullParameter(color3, "c3");
        Intrinsics.checkNotNullParameter(color4, "c4");
        this.getCachedColor().set(color, color2, color3, color4);
        return this;
    }

    @NotNull
    public final AdvancedRectRenderer alpha(float f) {
        this.alpha = f;
        return this;
    }

    @Override
    @NotNull
    public String name() {
        return "advanced-rect";
    }

    public final void drawShadow(
            float f,
            float f2,
            float f3,
            float f4,
            float f5,
            float f6,
            @NotNull Color color,
            float f7) {
        Intrinsics.checkNotNullParameter(color, "color");
        this.getCachedRadius().set(f5);
        this.drawShadow(f, f2, f3, f4, this.getCachedRadius(), f6, color, f7);
    }

    @Override
    @NotNull
    public String shader() {
        return "rect/rectangle";
    }

    public final void drawTexture(
            float f,
            float f2,
            float f3,
            float f4,
            @NotNull Color color,
            float f5,
            float f6,
            float f7,
            float f8,
            float f9,
            float f10,
            float f11) {
        Intrinsics.checkNotNullParameter(color, "color");
        this.getCachedColor().set(color);
        this.getCachedRadius().set(f11, f11, f11, f11);
        this.drawTexture(
                f,
                f2,
                f3,
                f4,
                this.getCachedColor(),
                f5,
                f6,
                f7,
                f8,
                f9,
                f10,
                this.getCachedRadius());
    }

    private final void drawConst(
            float f,
            float f2,
            float f3,
            float f4,
            QuadColor quadColor,
            Vector4f vector4f,
            float f5,
            float f6,
            float f7,
            float f8,
            float f9,
            float f10,
            float f11,
            Color color) {
        MeshBuilder meshBuilder =
                Renderers.INSTANCE
                        .getDISPATCHER()
                        .getBuilder(this.getCurrentPipeline(), this, this.currentSampler);
        if (meshBuilder == null) {
            return;
        }
        MeshBuilder meshBuilder2 = meshBuilder;
        Vector4f vector4f2 = this.calcSmoothness(f, f2, f3, f4);
        RenderColors.INSTANCE.normalizeInto(quadColor.getColor1(), this.colorBuffer);
        System.arraycopy(this.colorBuffer, 0, this.dataBuffer, 12, 4);
        RenderColors.INSTANCE.normalizeInto(quadColor.getColor2(), this.colorBuffer);
        System.arraycopy(this.colorBuffer, 0, this.dataBuffer, 16, 4);
        RenderColors.INSTANCE.normalizeInto(quadColor.getColor3(), this.colorBuffer);
        System.arraycopy(this.colorBuffer, 0, this.dataBuffer, 20, 4);
        RenderColors.INSTANCE.normalizeInto(quadColor.getColor4(), this.colorBuffer);
        System.arraycopy(this.colorBuffer, 0, this.dataBuffer, 24, 4);
        RenderColors.INSTANCE.normalizeInto(color, this.colorBuffer);
        System.arraycopy(this.colorBuffer, 0, this.dataBuffer, 8, 4);
        this.dataBuffer[0] = this.pixelGridSize;
        this.dataBuffer[1] = f5;
        this.dataBuffer[2] = f6;
        this.dataBuffer[3] = f7;
        this.dataBuffer[4] = f8;
        this.dataBuffer[5] = f9;
        this.dataBuffer[6] = f10;
        this.dataBuffer[7] = f11;
        this.dataBuffer[28] = vector4f.x;
        this.dataBuffer[29] = vector4f.y;
        this.dataBuffer[30] = vector4f.z;
        this.dataBuffer[31] = vector4f.w;
        this.buildQuad(
                meshBuilder2,
                vector4f2.x,
                vector4f2.y,
                vector4f2.z,
                vector4f2.w,
                vector4f,
                this.dataBuffer);
    }

    public final void draw(float f, float f2, float f3, float f4) {
        if (this.rectType == RectType.TEXTURE) {
            this.drawTexture(
                    f,
                    f2,
                    f3,
                    f4,
                    this.getCachedColor(),
                    this.mix,
                    this.alpha,
                    0.0f,
                    0.0f,
                    1.0f,
                    1.0f,
                    this.getCachedRadius());
            return;
        }
        this.drawRect(
                f,
                f2,
                f3,
                f4,
                this.getCachedColor(),
                this.getCachedRadius(),
                this.borderWidth,
                this.borderColor);
    }

    @NotNull
    public final AdvancedRectRenderer borderColor(@NotNull Color color) {
        Intrinsics.checkNotNullParameter(color, "color");
        this.borderColor = color;
        return this;
    }

    @NotNull
    public final AdvancedRectRenderer round(float f) {
        this.getCachedRadius().set(f, f, f, f);
        return this;
    }

    @NotNull
    public final AdvancedRectRenderer texture(int n) {
        if (!this.currentSampler.hasTextureId(n)) {
            this.currentSampler = this.samplerFor(n);
        }
        this.rectType = RectType.TEXTURE;
        return this;
    }

    public final void drawPointerTexture(
            float f,
            float f2,
            float f3,
            float f4,
            float f5,
            float f6,
            @NotNull QuadColor quadColor,
            @NotNull Vector4f vector4f,
            float f7,
            float f8,
            float f9,
            float f10,
            float f11) {
        Intrinsics.checkNotNullParameter(quadColor, "color");
        Intrinsics.checkNotNullParameter(vector4f, "radius");
        this.rectType = RectType.POINTER;
        this.drawConst(
                f, f2, f3, f4 + f6, quadColor, vector4f, f5, f8, f9, f10, f11, f6, f7, TRANSPARENT);
    }

    public AdvancedRectRenderer() {
        super();
        this.textureIdSamplers = new TextureSampler[64];
        this.glTexKeys = new GlTextureHandle[16];
        this.glTexSamplers = new TextureSampler[16];
        this.currentSampler = this.samplerFor(0);
        this.borderColor = new Color(0, 0, 0, 0);
        this.currentPos = new Vector3f();
        this.dataBuffer = new float[32];
        this.colorBuffer = new float[4];
    }

    @NotNull
    public final AdvancedRectRenderer texture(@NotNull GlTextureHandle glTextureHandle) {
        Intrinsics.checkNotNullParameter(glTextureHandle, "tex");
        if (!this.currentSampler.hasGlTex(glTextureHandle)) {
            this.currentSampler = this.samplerFor(glTextureHandle);
        }
        this.rectType = RectType.TEXTURE;
        return this;
    }

    public final void drawTexture(
            float f,
            float f2,
            float f3,
            float f4,
            @NotNull Color color,
            float f5,
            float f6,
            float f7,
            float f8,
            float f9,
            float f10,
            @NotNull Vector4f vector4f) {
        Intrinsics.checkNotNullParameter(color, "color");
        Intrinsics.checkNotNullParameter(vector4f, "radius");
        this.getCachedColor().set(color);
        this.drawTexture(f, f2, f3, f4, this.getCachedColor(), f5, f6, f7, f8, f9, f10, vector4f);
    }

    @NotNull
    public final AdvancedRectRenderer color(@NotNull Color color) {
        Intrinsics.checkNotNullParameter(color, "color");
        this.getCachedColor().set(color);
        return this;
    }

    private final TextureSampler samplerFor(GlTextureHandle glTextureHandle) {
        TextureSampler textureSampler;
        int n = System.identityHashCode(glTextureHandle) & this.glTexSamplers.length - 1;
        TextureSampler textureSampler2 = this.glTexSamplers[n];
        if (this.glTexKeys[n] == glTextureHandle && textureSampler2 != null) {
            return textureSampler2;
        }
        TextureSampler textureSampler3 = textureSampler = new TextureSampler(glTextureHandle);
        boolean bl = false;
        this.glTexKeys[n] = glTextureHandle;
        this.glTexSamplers[n] = textureSampler3;
        return textureSampler;
    }

    public static /* synthetic */ void drawShadow$default(
            AdvancedRectRenderer advancedRectRenderer,
            float f,
            float f2,
            float f3,
            float f4,
            float f5,
            float f6,
            Color color,
            float f7,
            int n,
            Object object) {
        if ((n & 0x80) != 0) {
            f7 = 0.0f;
        }
        advancedRectRenderer.drawShadow(f, f2, f3, f4, f5, f6, color, f7);
    }

    @NotNull
    public final AdvancedRectRenderer borderWidth(float f) {
        this.borderWidth = f;
        return this;
    }

    public final void drawRect(
            float f,
            float f2,
            float f3,
            float f4,
            @NotNull QuadColor quadColor,
            @NotNull Vector4f vector4f,
            float f5,
            @NotNull Color color) {
        Intrinsics.checkNotNullParameter(quadColor, "color");
        Intrinsics.checkNotNullParameter(vector4f, "radius");
        Intrinsics.checkNotNullParameter(color, "borderColor");
        this.rectType = RectType.BASIC;
        if (!this.currentSampler.hasTextureId(0)) {
            this.currentSampler = this.samplerFor(0);
        }
        this.drawConst(
                f, f2, f3, f4, quadColor, vector4f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, f5, color);
    }

    static {
        Companion = new AdvancedRectRendererCompanion(null);
        TRANSPARENT = new Color(0, 0, 0, 0);
        VERTEX_FORMAT =
                MeshVertexFormat.builder()
                        .element("TopRightColor", GlDataType.FLOAT, 4)
                        .element("TopLeftColor", GlDataType.FLOAT, 4)
                        .element("BottomRightColor", GlDataType.FLOAT, 4)
                        .element("BottomLeftColor", GlDataType.FLOAT, 4)
                        .element("Texture", GlDataType.FLOAT, 2)
                        .element("Size", GlDataType.FLOAT, 2)
                        .element("Radius", GlDataType.FLOAT, 4)
                        .element("Mix", GlDataType.FLOAT, 1)
                        .element("Alpha", GlDataType.FLOAT, 1)
                        .element("Mode", GlDataType.FLOAT, 1)
                        .element("BorderWidth", GlDataType.FLOAT, 1)
                        .element("BorderColor", GlDataType.FLOAT, 4)
                        .element("Type", GlDataType.FLOAT, 1)
                        .element("Scissor", GlDataType.FLOAT, 4)
                        .build();
    }
}
