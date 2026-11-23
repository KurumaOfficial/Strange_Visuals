package kotakbaz.rain.render.shape;

import kotakbaz.rain.render.ChromaRenderer;
import kotakbaz.rain.render.Renderers;
import kotakbaz.rain.render.color.RenderColors;
import kotakbaz.rain.render.mesh.IMesh;
import kotakbaz.rain.render.mesh.MeshBuilder;
import kotakbaz.rain.render.mesh.MeshVertexFormat;
import kotakbaz.rain.render.mesh.MeshVertexFormats;
import kotakbaz.rain.render.mesh.PrimitiveDrawMode;
import kotakbaz.rain.render.mesh.VertexElement;
import kotakbaz.rain.render.pipeline.ClientRenderPipeline;
import kotakbaz.rain.render.pipeline.Renderable;
import kotakbaz.rain.render.shader.GlProgram;
import kotakbaz.rain.render.uniform.FloatUniform;
import kotakbaz.rain.render.uniform.SamplerUniform;
import kotakbaz.rain.render.uniform.UniformBuffer;
import kotakbaz.rain.render.uniform.UniformType;
import kotakbaz.rain.render.uniform.Vec2Uniform;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector2f;

import java.awt.Color;

public final class TexturedSectorRenderer extends Renderable {
    private Vec2Uniform radiiUniform;
    private Vec2Uniform shadowUniform;
    private VertexElement colorElement;
    private Vec2Uniform centerUniform;
    @NotNull private final Vector2f centerBuffer;
    @NotNull private final float[] colorBuffer;
    private FloatUniform mixUniform;
    private SamplerUniform textureUniform;
    @NotNull private final Vector2f radiiBuffer;
    private Vec2Uniform directionUniform;
    @NotNull private ClientRenderPipeline pipeline = ClientRenderPipeline.HUD_SPECIAL;
    private VertexElement textureElement;
    @NotNull private final Vector2f directionBuffer;
    private Vec2Uniform halfAnglesUniform;
    @NotNull private final Vector2f halfAnglesBuffer;
    @NotNull private final Vector2f shadowBuffer;

    private final void writeVertex(
            MeshBuilder var1, float var2, float var3, float var4, float var5) {
        MeshBuilder var10000 = var1.vertex(var2, var3, 0.0F);
        VertexElement var10001 = this.colorElement;
        if (this.colorElement == null) {
            Intrinsics.throwUninitializedPropertyAccessException("colorElement");
            var10001 = null;
        }

        var10000 =
                var10000.elementFloat(
                        var10001,
                        this.colorBuffer[0],
                        this.colorBuffer[1],
                        this.colorBuffer[2],
                        this.colorBuffer[3]);
        var10001 = this.textureElement;
        if (this.textureElement == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textureElement");
            var10001 = null;
        }

        var10000.elementFloat(var10001, var4, var5);
    }

    public TexturedSectorRenderer() {
        this.colorBuffer = new float[4];
        this.centerBuffer = new Vector2f();
        this.radiiBuffer = new Vector2f();
        this.directionBuffer = new Vector2f();
        this.halfAnglesBuffer = new Vector2f();
        this.shadowBuffer = new Vector2f();
    }

    public void load() {
        if (this.getGlProgram() == null) {
            this.setGlProgram(
                    this.createShaderBuilder(this.name(), this.shader(), this.shader())
                            .uniform("uMix", UniformType.FLOAT)
                            .uniform("uCenter", UniformType.VEC2)
                            .uniform("uRadii", UniformType.VEC2)
                            .uniform("uDirection", UniformType.VEC2)
                            .uniform("uHalfAngles", UniformType.VEC2)
                            .uniform("uShadow", UniformType.VEC2)
                            .sampler("uTexture")
                            .build());
        }

        MeshVertexFormat var1 = this.vertexFormat();
        VertexElement var10001 = var1.getVertexElement("Color");
        Intrinsics.checkNotNullExpressionValue(var10001, "getVertexElement(...)");
        this.colorElement = var10001;
        var10001 = var1.getVertexElement("Texture");
        Intrinsics.checkNotNullExpressionValue(var10001, "getVertexElement(...)");
        this.textureElement = var10001;
        GlProgram var3 = this.getGlProgram();
        Intrinsics.checkNotNull(var3);
        UniformBuffer var4 = var3.getUniform("uMix", UniformType.FLOAT);
        Intrinsics.checkNotNullExpressionValue(var4, "getUniform(...)");
        this.mixUniform = (FloatUniform) var4;
        GlProgram var5 = this.getGlProgram();
        Intrinsics.checkNotNull(var5);
        UniformBuffer var6 = var5.getUniform("uTexture", UniformType.SAMPLER);
        Intrinsics.checkNotNullExpressionValue(var6, "getUniform(...)");
        this.textureUniform = (SamplerUniform) var6;
        GlProgram var7 = this.getGlProgram();
        Intrinsics.checkNotNull(var7);
        UniformBuffer var8 = var7.getUniform("uCenter", UniformType.VEC2);
        Intrinsics.checkNotNullExpressionValue(var8, "getUniform(...)");
        this.centerUniform = (Vec2Uniform) var8;
        GlProgram var9 = this.getGlProgram();
        Intrinsics.checkNotNull(var9);
        UniformBuffer var10 = var9.getUniform("uRadii", UniformType.VEC2);
        Intrinsics.checkNotNullExpressionValue(var10, "getUniform(...)");
        this.radiiUniform = (Vec2Uniform) var10;
        GlProgram var11 = this.getGlProgram();
        Intrinsics.checkNotNull(var11);
        UniformBuffer var12 = var11.getUniform("uDirection", UniformType.VEC2);
        Intrinsics.checkNotNullExpressionValue(var12, "getUniform(...)");
        this.directionUniform = (Vec2Uniform) var12;
        GlProgram var13 = this.getGlProgram();
        Intrinsics.checkNotNull(var13);
        UniformBuffer var14 = var13.getUniform("uHalfAngles", UniformType.VEC2);
        Intrinsics.checkNotNullExpressionValue(var14, "getUniform(...)");
        this.halfAnglesUniform = (Vec2Uniform) var14;
        GlProgram var15 = this.getGlProgram();
        Intrinsics.checkNotNull(var15);
        UniformBuffer var16 = var15.getUniform("uShadow", UniformType.VEC2);
        Intrinsics.checkNotNullExpressionValue(var16, "getUniform(...)");
        this.shadowUniform = (Vec2Uniform) var16;
    }

    @NotNull
    public String name() {
        return "emote-preview-sector";
    }

    private final void ensureLoaded() {
        if (this.colorElement == null) {
            this.load();
        }
    }

    @NotNull
    public final TexturedSectorRenderer priority(@NotNull ClientRenderPipeline var1) {
        Intrinsics.checkNotNullParameter(var1, "pipeline");
        this.pipeline = var1;
        return this;
    }

    public PrimitiveDrawMode drawMode() {
        return PrimitiveDrawMode.TRIANGLES;
    }

    @NotNull
    public MeshVertexFormat vertexFormat() {
        MeshVertexFormat var10000 = MeshVertexFormats.POSITION_TEXTURE_COLOR;
        Intrinsics.checkNotNullExpressionValue(
                MeshVertexFormats.POSITION_TEXTURE_COLOR, "POSITION_TEXTURE_COLOR");
        return var10000;
    }

    @NotNull
    public String shader() {
        return "emote/polygon";
    }

    public final void draw(
            int var1,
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
            float var14) {
        if (var1 > 0 && !(var4 <= 1.0F) && !(var5 <= 1.0F) && !(var14 <= 0.001F)) {
            this.ensureLoaded();
            MeshBuilder var10000 =
                    Renderers.INSTANCE
                            .getDISPATCHER()
                            .getBuilder(
                                    this.pipeline,
                                    this,
                                    new TexturedSectorRendererState(
                                            var1, var6, var7, var8, var9, var10, var11, var12,
                                            var13));
            if (var10000 != null) {
                MeshBuilder var15 = var10000;
                RenderColors.INSTANCE.normalizeInto(
                        new Color(
                                255,
                                255,
                                255,
                                (int) (RangesKt.coerceIn(var14, 0.0F, 1.0F) * 255.0F)),
                        this.colorBuffer);
                this.writeVertex(var15, var2, var3, 0.0F, 1.0F);
                this.writeVertex(var15, var2, var3 + var5, 0.0F, 0.0F);
                this.writeVertex(var15, var2 + var4, var3 + var5, 1.0F, 0.0F);
                this.writeVertex(var15, var2 + var4, var3 + var5, 1.0F, 0.0F);
                this.writeVertex(var15, var2 + var4, var3, 1.0F, 1.0F);
                this.writeVertex(var15, var2, var3, 0.0F, 1.0F);
            }
        }
    }

    public void renderBatch(@Nullable IMesh var1, @Nullable Object var2) {
        TexturedSectorRendererState var10000 =
                var2 instanceof TexturedSectorRendererState
                        ? (TexturedSectorRendererState) var2
                        : null;
        if ((var2 instanceof TexturedSectorRendererState
                        ? (TexturedSectorRendererState) var2
                        : null)
                != null) {
            TexturedSectorRendererState var3 = var10000;
            this.setGlobalProgram(this.getGlProgram());
            this.initMatrix();
            FloatUniform var4 = this.mixUniform;
            if (this.mixUniform == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mixUniform");
                var4 = null;
            }

            var4.set(0.0F);
            SamplerUniform var5 = this.textureUniform;
            if (this.textureUniform == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textureUniform");
                var5 = null;
            }

            var5.set(var3.getTextureId());
            Vec2Uniform var6 = this.centerUniform;
            if (this.centerUniform == null) {
                Intrinsics.throwUninitializedPropertyAccessException("centerUniform");
                var6 = null;
            }

            var6.set(this.centerBuffer.set(var3.getCenterX(), var3.getCenterY()));
            Vec2Uniform var7 = this.radiiUniform;
            if (this.radiiUniform == null) {
                Intrinsics.throwUninitializedPropertyAccessException("radiiUniform");
                var7 = null;
            }

            var7.set(this.radiiBuffer.set(var3.getInnerRadius(), var3.getOuterRadius()));
            Vec2Uniform var8 = this.directionUniform;
            if (this.directionUniform == null) {
                Intrinsics.throwUninitializedPropertyAccessException("directionUniform");
                var8 = null;
            }

            var8.set(this.directionBuffer.set(var3.getDirectionX(), var3.getDirectionY()));
            Vec2Uniform var9 = this.halfAnglesUniform;
            if (this.halfAnglesUniform == null) {
                Intrinsics.throwUninitializedPropertyAccessException("halfAnglesUniform");
                var9 = null;
            }

            var9.set(this.halfAnglesBuffer.set(var3.getInnerHalfAngle(), var3.getOuterHalfAngle()));
            Vec2Uniform var10 = this.shadowUniform;
            if (this.shadowUniform == null) {
                Intrinsics.throwUninitializedPropertyAccessException("shadowUniform");
                var10 = null;
            }

            var10.set(this.shadowBuffer.zero());
            ChromaRenderer.draw(var1);
        }
    }
}
