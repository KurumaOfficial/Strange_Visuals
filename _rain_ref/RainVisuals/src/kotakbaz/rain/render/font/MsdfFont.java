package kotakbaz.rain.render.font;

import kotakbaz.rain.render.ChromaRenderer;
import kotakbaz.rain.render.Renderers;
import kotakbaz.rain.render.buffer.GlDataType;
import kotakbaz.rain.render.mesh.IMesh;
import kotakbaz.rain.render.mesh.MeshBuilder;
import kotakbaz.rain.render.mesh.MeshVertexFormat;
import kotakbaz.rain.render.mesh.PrimitiveDrawMode;
import kotakbaz.rain.render.mesh.VertexElement;
import kotakbaz.rain.render.pipeline.ClientRenderPipeline;
import kotakbaz.rain.render.pipeline.Renderable;
import kotakbaz.rain.render.shader.GlProgram;
import kotakbaz.rain.render.shader.ShaderSourcesRegistry;
import kotakbaz.rain.render.texture.GlTextureHandle;
import kotakbaz.rain.render.uniform.FloatUniform;
import kotakbaz.rain.render.uniform.SamplerUniform;
import kotakbaz.rain.render.uniform.UniformType;
import kotakbaz.rain.util.text.SymbolReplacements;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

import net.minecraft.text.Text;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.awt.Color;
import java.util.List;
import java.util.Map;

public final class MsdfFont extends Renderable {
    private float stateOutlineThickness;
    private VertexElement eFade;
    private float stateSize;
    @NotNull private final FontDataAtlasData atlas;
    @NotNull private final MsdfFontKerningLookup kerningLookup;
    @NotNull private final FontDataMetricsData metrics;
    private float fadeLeftWidth;
    private float fadeRightWidth;
    private VertexElement eTexture;
    @NotNull private final MsdfFontInitializerSource widthCache;
    private VertexElement eScissor;
    private static final MeshVertexFormat VERTEX_FORMAT;
    @NotNull public static final MsdfFontCompanion Companion;
    private boolean stateCentered;
    private VertexElement eOutlineColor;
    @NotNull private final String fontName;
    private VertexElement eStyle;
    private static final int WIDTH_CACHE_LIMIT = 2048;
    @NotNull private final MsdfGlyph[] glyphLookup;
    private int stateOutlineColorArgb;
    private float stateThickness;
    private FloatUniform rangeUniform;
    private float stateGradientOffset;
    private float fadeMaxX;
    private float stateSmoothness;
    private static final int WIDTH_VARIANTS_PER_TEXT = 4;
    @NotNull private final GlTextureHandle texture;
    private SamplerUniform textureUniform;
    private float stateSpacing;
    private VertexElement eColor;
    private int stateColorArgb;
    private int stateGradientArgb;
    private static final float INFINITY = 1000000.0f;
    @Nullable private static GlProgram sharedProgram;
    private float fadeMinX;
    @NotNull private ClientRenderPipeline currentPipeline;

    public static /* synthetic */ float getWidth$default(
            MsdfFont msdfFont, String string, float f, float f2, int n, Object object) {
        if ((n & 4) != 0) {
            f2 = 0.0f;
        }
        return msdfFont.getWidth(string, f, f2);
    }

    private final void drawGradientRaw(
            String string,
            float f,
            float f2,
            float f3,
            int n,
            int n2,
            float f4,
            float f5,
            float f6,
            float f7,
            int n3,
            float f8) {
        float f9 = RangesKt.coerceAtLeast(this.getWidth(string, f3, f5), 1.0f);
        float f10 = f + f4;
        float f11 = f10 + f9;
        MeshBuilder meshBuilder =
                Renderers.INSTANCE.getDISPATCHER().getBuilder(this.currentPipeline, this, null);
        if (meshBuilder == null) {
            return;
        }
        MeshBuilder meshBuilder2 = meshBuilder;
        float f12 = f;
        float f13 = f2 + this.metrics.baselineHeight() * f3;
        int n4 = -1;
        float f14 = this.fadeMinX;
        float f15 = this.fadeMaxX;
        float f16 = this.fadeLeftWidth;
        float f17 = this.fadeRightWidth;
        int n5 = ((CharSequence) string).length();
        for (int i = 0; i < n5; ++i) {
            MsdfGlyph msdfGlyph;
            VertexElement vertexElement;
            VertexElement vertexElement2;
            VertexElement vertexElement3;
            VertexElement vertexElement4;
            VertexElement vertexElement5;
            char c = string.charAt(i);
            if ((msdfGlyph = this.glyph(c)) == null) continue;
            float f18 =
                    RangesKt.coerceIn(
                            ((f12 += this.kerningLookup.get(n4, c) * f3) - f10) / (f11 - f10),
                            0.0f,
                            1.0f);
            int n6 = this.lerpArgb(n, n2, f18);
            VertexElement vertexElement6 = this.eTexture;
            if (vertexElement6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eTexture");
                vertexElement6 = null;
            }
            if ((vertexElement5 = this.eColor) == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eColor");
                vertexElement5 = null;
            }
            if ((vertexElement4 = this.eStyle) == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eStyle");
                vertexElement4 = null;
            }
            if ((vertexElement3 = this.eOutlineColor) == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eOutlineColor");
                vertexElement3 = null;
            }
            if ((vertexElement2 = this.eFade) == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eFade");
                vertexElement2 = null;
            }
            if ((vertexElement = this.eScissor) == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eScissor");
                vertexElement = null;
            }
            f12 +=
                    msdfGlyph.apply(
                                    meshBuilder2,
                                    f12,
                                    f13,
                                    0.0f,
                                    f3,
                                    n6,
                                    f5,
                                    f6,
                                    f8,
                                    n3,
                                    f14,
                                    f15,
                                    f16,
                                    f17,
                                    vertexElement6,
                                    vertexElement5,
                                    vertexElement4,
                                    vertexElement3,
                                    vertexElement2,
                                    vertexElement)
                            + f7;
            n4 = c;
        }
    }

    @Override
    @NotNull
    public String shader() {
        return "font/text";
    }

    @NotNull
    public final MsdfFont spacing(float f) {
        this.stateSpacing = f;
        return this;
    }

    public static /* synthetic */ float getWidth$default(
            MsdfFont msdfFont, List list, float f, float f2, int n, Object object) {
        if ((n & 4) != 0) {
            f2 = 0.0f;
        }
        return msdfFont.getWidth(list, f, f2);
    }

    public final float getWidth(@NotNull List<MsdfGlyphColoredGlyph> list, float f, float f2) {
        Intrinsics.checkNotNullParameter(list, "text");
        int n = -1;
        float f3 = 0.0f;
        for (MsdfGlyphColoredGlyph msdfGlyphColoredGlyph : list) {
            MsdfGlyph msdfGlyph;
            char c = msdfGlyphColoredGlyph.getC();
            if ((msdfGlyph = this.glyph(c)) == null) continue;
            f3 += this.kerningLookup.get(n, c) * f * (1.0f + f2);
            f3 += msdfGlyph.width(f) * (1.0f + f2);
            n = c;
        }
        return f3;
    }

    public final void drawText(
            @NotNull String string,
            float f,
            float f2,
            float f3,
            @NotNull Color color,
            float f4,
            float f5,
            float f6,
            int n,
            float f7) {
        Intrinsics.checkNotNullParameter(string, "text");
        Intrinsics.checkNotNullParameter(color, "color");
        this.centered(false).size(f3).color(color).smoothness(f5).spacing(f6).thickness(f4);
        this.stateOutlineColorArgb = n;
        this.stateOutlineThickness = f7;
        this.drawText(string, f, f2);
    }

    private final MsdfGlyph glyph(int n) {
        return n >= 0 && n < this.glyphLookup.length ? this.glyphLookup[n] : null;
    }

    public MsdfFont(
            @NotNull String string,
            @NotNull GlTextureHandle glTextureHandle,
            @NotNull FontDataAtlasData fontDataAtlasData,
            @NotNull FontDataMetricsData fontDataMetricsData,
            @NotNull Map<Integer, MsdfGlyph> map,
            @NotNull Map<Integer, ? extends Map<Integer, Float>> map2) {
        this(
                prepareConstructor1(
                        string, glTextureHandle, fontDataAtlasData, fontDataMetricsData, map, map2),
                string,
                glTextureHandle,
                fontDataAtlasData,
                fontDataMetricsData,
                map,
                map2);
    }

    @Override
    public void load() {
        if (sharedProgram == null) {
            sharedProgram =
                    this.createShaderBuilder(this.name(), this.shader(), this.shader())
                            .uniform("uRange", UniformType.FLOAT)
                            .sampler("uTexture")
                            .build();
        }
        this.setGlProgram(sharedProgram);
        GlProgram glProgram = this.getGlProgram();
        Intrinsics.checkNotNull(glProgram);
        FloatUniform floatUniform = glProgram.getUniform("uRange", UniformType.FLOAT);
        Intrinsics.checkNotNullExpressionValue(floatUniform, "getUniform(...)");
        this.rangeUniform = floatUniform;
        GlProgram glProgram2 = this.getGlProgram();
        Intrinsics.checkNotNull(glProgram2);
        SamplerUniform samplerUniform = glProgram2.getUniform("uTexture", UniformType.SAMPLER);
        Intrinsics.checkNotNullExpressionValue(samplerUniform, "getUniform(...)");
        this.textureUniform = samplerUniform;
        MeshVertexFormat meshVertexFormat = VERTEX_FORMAT;
        VertexElement vertexElement = meshVertexFormat.getVertexElement("Texture");
        Intrinsics.checkNotNullExpressionValue(vertexElement, "getVertexElement(...)");
        this.eTexture = vertexElement;
        VertexElement vertexElement2 = meshVertexFormat.getVertexElement("Color");
        Intrinsics.checkNotNullExpressionValue(vertexElement2, "getVertexElement(...)");
        this.eColor = vertexElement2;
        VertexElement vertexElement3 = meshVertexFormat.getVertexElement("Style");
        Intrinsics.checkNotNullExpressionValue(vertexElement3, "getVertexElement(...)");
        this.eStyle = vertexElement3;
        VertexElement vertexElement4 = meshVertexFormat.getVertexElement("OutlineColor");
        Intrinsics.checkNotNullExpressionValue(vertexElement4, "getVertexElement(...)");
        this.eOutlineColor = vertexElement4;
        VertexElement vertexElement5 = meshVertexFormat.getVertexElement("Fade");
        Intrinsics.checkNotNullExpressionValue(vertexElement5, "getVertexElement(...)");
        this.eFade = vertexElement5;
        VertexElement vertexElement6 = meshVertexFormat.getVertexElement("Scissor");
        Intrinsics.checkNotNullExpressionValue(vertexElement6, "getVertexElement(...)");
        this.eScissor = vertexElement6;
    }

    private final void drawRawString(
            String string,
            float f,
            float f2,
            float f3,
            int n,
            float f4,
            float f5,
            float f6,
            int n2,
            float f7) {
        MeshBuilder meshBuilder =
                Renderers.INSTANCE.getDISPATCHER().getBuilder(this.currentPipeline, this, null);
        if (meshBuilder == null) {
            return;
        }
        MeshBuilder meshBuilder2 = meshBuilder;
        float f8 = f2 + this.metrics.baselineHeight() * f3;
        this.applyGlyphs(
                meshBuilder2,
                string,
                f3,
                (f4 + f7 * 0.5f) * 0.5f * f3,
                f6,
                f,
                f8,
                0.0f,
                n,
                f4,
                f5,
                f7,
                n2);
    }

    public final void drawText(@NotNull String string, float f, float f2) {
        Intrinsics.checkNotNullParameter(string, "text");
        String string2 = SymbolReplacements.INSTANCE.replaceSymbols(string);
        if (((CharSequence) string2).length() == 0) {
            return;
        }
        float f3 =
                this.stateCentered
                        ? f - this.getWidth(string2, this.stateSize, this.stateThickness) * 0.5f
                        : f;
        this.drawRawString(
                string2,
                f3,
                f2,
                this.stateSize,
                this.stateColorArgb,
                this.stateThickness,
                this.stateSmoothness,
                this.stateSpacing,
                this.stateOutlineColorArgb,
                this.stateOutlineThickness);
    }

    private final int lerpArgb(int n, int n2, float f) {
        float f2 = RangesKt.coerceIn(f, 0.0f, 1.0f);
        int n3 = n >>> 24 & 0xFF;
        int n4 = n >>> 16 & 0xFF;
        int n5 = n >>> 8 & 0xFF;
        int n6 = n & 0xFF;
        int n7 = n2 >>> 24 & 0xFF;
        int n8 = n2 >>> 16 & 0xFF;
        int n9 = n2 >>> 8 & 0xFF;
        int n10 = n2 & 0xFF;
        int n11 = (int) ((float) n3 + (float) (n7 - n3) * f2);
        int n12 = (int) ((float) n4 + (float) (n8 - n4) * f2);
        int n13 = (int) ((float) n5 + (float) (n9 - n5) * f2);
        int n14 = (int) ((float) n6 + (float) (n10 - n6) * f2);
        return n11 << 24 | n12 << 16 | n13 << 8 | n14;
    }

    private final void applyGlyphs(
            MeshBuilder meshBuilder,
            String string,
            float f,
            float f2,
            float f3,
            float f4,
            float f5,
            float f6,
            int n,
            float f7,
            float f8,
            float f9,
            int n2) {
        float f10 = f4;
        int n3 = -1;
        float f11 = this.fadeMinX;
        float f12 = this.fadeMaxX;
        float f13 = this.fadeLeftWidth;
        float f14 = this.fadeRightWidth;
        int n4 = ((CharSequence) string).length();
        for (int i = 0; i < n4; ++i) {
            MsdfGlyph msdfGlyph;
            VertexElement vertexElement;
            VertexElement vertexElement2;
            VertexElement vertexElement3;
            VertexElement vertexElement4;
            VertexElement vertexElement5;
            char c = string.charAt(i);
            if ((msdfGlyph = this.glyph(c)) == null) continue;
            f10 += this.kerningLookup.get(n3, c) * f;
            VertexElement vertexElement6 = this.eTexture;
            if (vertexElement6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eTexture");
                vertexElement6 = null;
            }
            if ((vertexElement5 = this.eColor) == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eColor");
                vertexElement5 = null;
            }
            if ((vertexElement4 = this.eStyle) == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eStyle");
                vertexElement4 = null;
            }
            if ((vertexElement3 = this.eOutlineColor) == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eOutlineColor");
                vertexElement3 = null;
            }
            if ((vertexElement2 = this.eFade) == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eFade");
                vertexElement2 = null;
            }
            if ((vertexElement = this.eScissor) == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eScissor");
                vertexElement = null;
            }
            f10 +=
                    msdfGlyph.apply(
                                    meshBuilder,
                                    f10,
                                    f5,
                                    f6,
                                    f,
                                    n,
                                    f7,
                                    f8,
                                    f9,
                                    n2,
                                    f11,
                                    f12,
                                    f13,
                                    f14,
                                    vertexElement6,
                                    vertexElement5,
                                    vertexElement4,
                                    vertexElement3,
                                    vertexElement2,
                                    vertexElement)
                            + f2
                            + f3;
            n3 = c;
        }
    }

    @NotNull
    public final String id() {
        return this.fontName;
    }

    @NotNull
    public final MsdfFont gradientOffset(float f) {
        this.stateGradientOffset = f;
        return this;
    }

    @NotNull
    public final MsdfFont thickness(float f, @NotNull Color color) {
        Intrinsics.checkNotNullParameter(color, "color");
        this.stateThickness = f;
        this.stateOutlineThickness = f;
        this.stateOutlineColorArgb = color.getRGB();
        return this;
    }

    @Override
    @NotNull
    public MeshVertexFormat vertexFormat() {
        MeshVertexFormat meshVertexFormat = VERTEX_FORMAT;
        Intrinsics.checkNotNullExpressionValue(meshVertexFormat, "VERTEX_FORMAT");
        return meshVertexFormat;
    }

    @Override
    @NotNull
    public String name() {
        return "font";
    }

    public static /* synthetic */ float getWidth$default(
            MsdfFont msdfFont, Text text, float f, float f2, int n, Object object) {
        if ((n & 4) != 0) {
            f2 = 0.0f;
        }
        return msdfFont.getWidth(text, f, f2);
    }

    @NotNull
    public final MsdfFont gradientColor(@NotNull Color color) {
        Intrinsics.checkNotNullParameter(color, "color");
        this.stateGradientArgb = color.getRGB();
        return this;
    }

    @NotNull
    public final MsdfFont size(float f) {
        this.stateSize = f;
        return this;
    }

    private final MsdfGlyph[] buildGlyphLookup(Map<Integer, MsdfGlyph> map) {
        int n = -1;
        java.util.Iterator<Integer> glyphIterator = map.keySet().iterator();
        while (glyphIterator.hasNext()) {
            int n2 = ((Number) glyphIterator.next()).intValue();
            boolean bl = 0 <= n2 ? n2 < 65536 : false;
            if (!bl || n2 <= n) continue;
            n = n2;
        }
        if (n < 0) {
            return new MsdfGlyph[0];
        }
        MsdfGlyph[] msdfGlyphArray = new MsdfGlyph[n + 1];
        for (Map.Entry<Integer, MsdfGlyph> entry : map.entrySet()) {
            int n3 = ((Number) entry.getKey()).intValue();
            MsdfGlyph msdfGlyph = entry.getValue();
            if (n3 < 0 || n3 >= msdfGlyphArray.length) continue;
            msdfGlyphArray[n3] = msdfGlyph;
        }
        return msdfGlyphArray;
    }

    public static /* synthetic */ void drawCenteredText$default(
            MsdfFont msdfFont,
            String string,
            float f,
            float f2,
            float f3,
            Color color,
            float f4,
            int n,
            Object object) {
        if ((n & 0x20) != 0) {
            f4 = 0.0f;
        }
        msdfFont.drawCenteredText(string, f, f2, f3, color, f4);
    }

    public static /* synthetic */ void drawGradientText$default(
            MsdfFont msdfFont,
            String string,
            float f,
            float f2,
            float f3,
            Color color,
            Color color2,
            float f4,
            float f5,
            float f6,
            float f7,
            int n,
            float f8,
            int n2,
            Object object) {
        if ((n2 & 0x80) != 0) {
            f5 = 0.0f;
        }
        if ((n2 & 0x100) != 0) {
            f6 = 0.5f;
        }
        if ((n2 & 0x200) != 0) {
            f7 = 0.0f;
        }
        if ((n2 & 0x400) != 0) {
            n = -1;
        }
        if ((n2 & 0x800) != 0) {
            f8 = f5;
        }
        msdfFont.drawGradientText(string, f, f2, f3, color, color2, f4, f5, f6, f7, n, f8);
    }

    static {
        Companion = new MsdfFontCompanion(null);
        VERTEX_FORMAT =
                MeshVertexFormat.builder()
                        .element("Texture", GlDataType.FLOAT, 2)
                        .element("Color", GlDataType.FLOAT, 4)
                        .element("Style", GlDataType.FLOAT, 3)
                        .element("OutlineColor", GlDataType.FLOAT, 4)
                        .element("Fade", GlDataType.FLOAT, 4)
                        .element("Scissor", GlDataType.FLOAT, 4)
                        .build();
    }

    @Override
    public void renderBatch(@Nullable IMesh iMesh, @Nullable Object object) {
        GlProgram glProgram = this.getGlProgram();
        if (glProgram == null) {
            return;
        }
        GlProgram glProgram2 = glProgram;
        FloatUniform floatUniform = this.rangeUniform;
        if (floatUniform == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rangeUniform");
            floatUniform = null;
        }
        floatUniform.set(this.atlas.getRange());
        SamplerUniform samplerUniform = this.textureUniform;
        if (samplerUniform == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textureUniform");
            samplerUniform = null;
        }
        samplerUniform.set(this.texture);
        ChromaRenderer.setGlobalProgram(glProgram2);
        ChromaRenderer.initMatrix();
        ChromaRenderer.draw(iMesh);
    }

    public final float getWidth(@NotNull String string, float f, float f2) {
        char c;
        float f3;
        Intrinsics.checkNotNullParameter(string, "text");
        if (((CharSequence) string).length() == 0) {
            return 0.0f;
        }
        long l = this.widthCacheKey(f, f2);
        MsdfFontWidthCacheEntry msdfFontWidthCacheEntry =
                (MsdfFontWidthCacheEntry) this.widthCache.get((Object) string);
        if (msdfFontWidthCacheEntry != null && !Float.isNaN(f3 = msdfFontWidthCacheEntry.get(l))) {
            return f3;
        }
        int n = -1;
        float f4 = 0.0f;
        int n2 = ((CharSequence) string).length();
        for (int i = 0; i < n2; ++i) {
            MsdfGlyph msdfGlyph;
            c = string.charAt(i);
            if ((msdfGlyph = this.glyph(c)) == null) continue;
            f4 += this.kerningLookup.get(n, c) * f * (1.0f + f2);
            f4 += msdfGlyph.width(f) * (1.0f + f2);
            n = c;
        }
        MsdfFontWidthCacheEntry msdfFontWidthCacheEntry2 = msdfFontWidthCacheEntry;
        if (msdfFontWidthCacheEntry2 == null) {
            MsdfFontWidthCacheEntry msdfFontWidthCacheEntry3;
            MsdfFontWidthCacheEntry msdfFontWidthCacheEntry4 =
                    msdfFontWidthCacheEntry3 = new MsdfFontWidthCacheEntry();
            c = '\u0000';
            ((Map) this.widthCache).put(string, msdfFontWidthCacheEntry4);
            msdfFontWidthCacheEntry2 = msdfFontWidthCacheEntry3;
        }
        msdfFontWidthCacheEntry2.put(l, f4);
        return f4;
    }

    @NotNull
    public final FontDataMetricsData getMetrics() {
        return this.metrics;
    }

    public final void drawGradient(@NotNull Text text, float f, float f2) {
        Intrinsics.checkNotNullParameter(text, "text");
        String string = text.getString();
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.drawGradient(string, f, f2);
    }

    public final float getWidth(@NotNull Text text, float f, float f2) {
        Intrinsics.checkNotNullParameter(text, "text");
        return this.getWidth(ShaderSourcesRegistry.INSTANCE.parseTextToColoredGlyphs(text), f, f2);
    }

    public final void drawText(@NotNull Text text, float f, float f2) {
        Intrinsics.checkNotNullParameter(text, "text");
        List<MsdfGlyphColoredGlyph> list =
                ShaderSourcesRegistry.INSTANCE.parseTextToColoredGlyphs(
                        SymbolReplacements.INSTANCE.replaceSymbols(text));
        if (list.isEmpty()) {
            return;
        }
        float f3 =
                this.stateCentered
                        ? f - this.getWidth(list, this.stateSize, this.stateThickness) * 0.5f
                        : f;
        this.drawColoredGlyphs(
                list,
                f3,
                f2,
                this.stateSize,
                this.stateThickness,
                this.stateSmoothness,
                this.stateSpacing,
                this.stateOutlineColorArgb,
                this.stateOutlineThickness);
    }

    private final long widthCacheKey(float f, float f2) {
        return (long) Float.floatToRawIntBits(f) << 32
                | (long) Float.floatToRawIntBits(f2) & 0xFFFFFFFFL;
    }

    @NotNull
    public final MsdfFont centered(boolean bl) {
        this.stateCentered = bl;
        return this;
    }

    public static /* synthetic */ void drawText$default(
            MsdfFont msdfFont,
            Text text,
            float f,
            float f2,
            float f3,
            Color color,
            float f4,
            int n,
            Object object) {
        if ((n & 0x20) != 0) {
            f4 = 0.0f;
        }
        msdfFont.drawText(text, f, f2, f3, color, f4);
    }

    @Override
    public PrimitiveDrawMode drawMode() {
        return PrimitiveDrawMode.QUADS;
    }

    public final void drawCenteredGradientText(
            @NotNull String string,
            float f,
            float f2,
            float f3,
            @NotNull Color color,
            @NotNull Color color2,
            float f4,
            float f5) {
        Intrinsics.checkNotNullParameter(string, "text");
        Intrinsics.checkNotNullParameter(color, "first");
        Intrinsics.checkNotNullParameter(color2, "second");
        boolean bl = this.stateCentered;
        this.centered(true)
                .size(f3)
                .color(color)
                .gradientColor(color2)
                .gradientOffset(f4)
                .thickness(f5)
                .drawGradient(string, f, f2);
        this.stateCentered = bl;
    }

    public final float getHeight(float f) {
        return f;
    }

    public final void drawGradient(@NotNull String string, float f, float f2) {
        Intrinsics.checkNotNullParameter(string, "text");
        String string2 = SymbolReplacements.INSTANCE.replaceSymbols(string);
        if (((CharSequence) string2).length() == 0) {
            return;
        }
        float f3 =
                this.stateCentered
                        ? f - this.getWidth(string2, this.stateSize, this.stateThickness) * 0.5f
                        : f;
        this.drawGradientRaw(
                string2,
                f3,
                f2,
                this.stateSize,
                this.stateColorArgb,
                this.stateGradientArgb,
                this.stateGradientOffset,
                this.stateThickness,
                this.stateSmoothness,
                this.stateSpacing,
                this.stateOutlineColorArgb,
                this.stateOutlineThickness);
    }

    public final void drawText(
            @NotNull Text text, float f, float f2, float f3, @NotNull Color color, float f4) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(color, "color");
        this.centered(false).size(f3).color(color).thickness(f4).drawText(text, f, f2);
    }

    @NotNull
    public final MsdfFont priority(@NotNull ClientRenderPipeline clientRenderPipeline) {
        Intrinsics.checkNotNullParameter((Object) clientRenderPipeline, "pipeline");
        this.currentPipeline = clientRenderPipeline;
        return this;
    }

    @NotNull
    public final MsdfFont resetFade() {
        return this.setFade(-1000000.0f, 1000000.0f, 0.0f, 0.0f);
    }

    @NotNull
    public final MsdfFont setFade(float f, float f2, float f3, float f4) {
        this.fadeMinX = f;
        this.fadeMaxX = f2;
        this.fadeLeftWidth = f3;
        this.fadeRightWidth = f4;
        return this;
    }

    private final void drawColoredGlyphs(
            List<MsdfGlyphColoredGlyph> list,
            float f,
            float f2,
            float f3,
            float f4,
            float f5,
            float f6,
            int n,
            float f7) {
        MeshBuilder meshBuilder =
                Renderers.INSTANCE.getDISPATCHER().getBuilder(this.currentPipeline, this, null);
        if (meshBuilder == null) {
            return;
        }
        MeshBuilder meshBuilder2 = meshBuilder;
        float f8 = f;
        float f9 = f2 + this.metrics.baselineHeight() * f3;
        float f10 = this.fadeMinX;
        float f11 = this.fadeMaxX;
        float f12 = this.fadeLeftWidth;
        float f13 = this.fadeRightWidth;
        float f14 = (f4 + f7 * 0.5f) * 0.5f * f3;
        int n2 = -1;
        for (MsdfGlyphColoredGlyph msdfGlyphColoredGlyph : list) {
            MsdfGlyph msdfGlyph;
            VertexElement vertexElement;
            VertexElement vertexElement2;
            VertexElement vertexElement3;
            VertexElement vertexElement4;
            VertexElement vertexElement5;
            char c = msdfGlyphColoredGlyph.getC();
            if ((msdfGlyph = this.glyph(c)) == null) continue;
            f8 += this.kerningLookup.get(n2, c) * f3;
            int n3 = msdfGlyphColoredGlyph.getColor();
            VertexElement vertexElement6 = this.eTexture;
            if (vertexElement6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eTexture");
                vertexElement6 = null;
            }
            if ((vertexElement5 = this.eColor) == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eColor");
                vertexElement5 = null;
            }
            if ((vertexElement4 = this.eStyle) == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eStyle");
                vertexElement4 = null;
            }
            if ((vertexElement3 = this.eOutlineColor) == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eOutlineColor");
                vertexElement3 = null;
            }
            if ((vertexElement2 = this.eFade) == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eFade");
                vertexElement2 = null;
            }
            if ((vertexElement = this.eScissor) == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eScissor");
                vertexElement = null;
            }
            f8 +=
                    msdfGlyph.apply(
                                    meshBuilder2,
                                    f8,
                                    f9,
                                    0.0f,
                                    f3,
                                    n3,
                                    f4,
                                    f5,
                                    f7,
                                    n,
                                    f10,
                                    f11,
                                    f12,
                                    f13,
                                    vertexElement6,
                                    vertexElement5,
                                    vertexElement4,
                                    vertexElement3,
                                    vertexElement2,
                                    vertexElement)
                            + f14
                            + f6;
            n2 = c;
        }
    }

    @NotNull
    public final MsdfFont thickness(float f) {
        this.stateThickness = f;
        this.stateOutlineThickness = f;
        return this;
    }

    @NotNull
    public final MsdfFont color(@NotNull Color color) {
        Intrinsics.checkNotNullParameter(color, "color");
        this.stateColorArgb = color.getRGB();
        return this;
    }

    @NotNull
    public final MsdfFont smoothness(float f) {
        this.stateSmoothness = f;
        return this;
    }

    public static /* synthetic */ void drawCenteredGradientText$default(
            MsdfFont msdfFont,
            String string,
            float f,
            float f2,
            float f3,
            Color color,
            Color color2,
            float f4,
            float f5,
            int n,
            Object object) {
        if ((n & 0x80) != 0) {
            f5 = 0.0f;
        }
        msdfFont.drawCenteredGradientText(string, f, f2, f3, color, color2, f4, f5);
    }

    public final void drawCenteredText(
            @NotNull String string, float f, float f2, float f3, @NotNull Color color, float f4) {
        Intrinsics.checkNotNullParameter(string, "text");
        Intrinsics.checkNotNullParameter(color, "color");
        boolean bl = this.stateCentered;
        this.centered(true).size(f3).color(color).thickness(f4).drawText(string, f, f2);
        this.stateCentered = bl;
    }

    public final void drawGradientText(
            @NotNull String string,
            float f,
            float f2,
            float f3,
            @NotNull Color color,
            @NotNull Color color2,
            float f4,
            float f5,
            float f6,
            float f7,
            int n,
            float f8) {
        Intrinsics.checkNotNullParameter(string, "text");
        Intrinsics.checkNotNullParameter(color, "first");
        Intrinsics.checkNotNullParameter(color2, "second");
        this.centered(false)
                .size(f3)
                .color(color)
                .gradientColor(color2)
                .gradientOffset(f4)
                .smoothness(f6)
                .spacing(f7)
                .thickness(f5);
        this.stateOutlineColorArgb = n;
        this.stateOutlineThickness = f8;
        this.drawGradient(string, f, f2);
    }

    @NotNull
    public final FontDataAtlasData getAtlas() {
        return this.atlas;
    }

    public static /* synthetic */ void drawText$default(
            MsdfFont msdfFont,
            String string,
            float f,
            float f2,
            float f3,
            Color color,
            float f4,
            float f5,
            float f6,
            int n,
            float f7,
            int n2,
            Object object) {
        if ((n2 & 0x20) != 0) {
            f4 = 0.0f;
        }
        if ((n2 & 0x40) != 0) {
            f5 = 0.7f;
        }
        if ((n2 & 0x80) != 0) {
            f6 = 0.0f;
        }
        if ((n2 & 0x100) != 0) {
            n = -1;
        }
        if ((n2 & 0x200) != 0) {
            f7 = f4;
        }
        msdfFont.drawText(string, f, f2, f3, color, f4, f5, f6, n, f7);
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull String string,
            @NotNull GlTextureHandle glTextureHandle,
            @NotNull FontDataAtlasData fontDataAtlasData,
            @NotNull FontDataMetricsData fontDataMetricsData,
            @NotNull Map<Integer, MsdfGlyph> map,
            @NotNull Map<Integer, ? extends Map<Integer, Float>> map2) {

        Intrinsics.checkNotNullParameter(string, "fontName");
        Intrinsics.checkNotNullParameter(glTextureHandle, "texture");
        Intrinsics.checkNotNullParameter(fontDataAtlasData, "atlas");
        Intrinsics.checkNotNullParameter(fontDataMetricsData, "metrics");
        Intrinsics.checkNotNullParameter(map, "glyphs");
        Intrinsics.checkNotNullParameter(map2, "kernings");

        return null;
    }

    private MsdfFont(
            ConstructorPrelude1 constructorPrelude,
            @NotNull String string,
            @NotNull GlTextureHandle glTextureHandle,
            @NotNull FontDataAtlasData fontDataAtlasData,
            @NotNull FontDataMetricsData fontDataMetricsData,
            @NotNull Map<Integer, MsdfGlyph> map,
            @NotNull Map<Integer, ? extends Map<Integer, Float>> map2) {
        super();
        this.fontName = string;
        this.texture = glTextureHandle;
        this.atlas = fontDataAtlasData;
        this.metrics = fontDataMetricsData;
        this.glyphLookup = this.buildGlyphLookup(map);
        this.kerningLookup = new MsdfFontKerningLookup(map2);
        this.currentPipeline = ClientRenderPipeline.LOW;
        this.fadeMinX = -1000000.0f;
        this.fadeMaxX = 1000000.0f;
        this.stateColorArgb = Color.WHITE.getRGB();
        this.stateGradientArgb = Color.WHITE.getRGB();
        this.stateSize = 1.0f;
        this.stateSmoothness = 0.5f;
        this.stateOutlineColorArgb = -1;
        this.widthCache = new MsdfFontInitializerSource();
    }
}
