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
import kotakbaz.rain.util.MinecraftAccess;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector2f;

import java.awt.Color;

public final class BlurredSectorRenderer extends Renderable {
    private VertexElement textureElement;
    private Vec2Uniform halfAnglesUniform;
    @NotNull private final KawaseRenderer kawase;
    @NotNull private final Vector2f centerBuffer;
    @NotNull private final Vector2f shadowBuffer;
    private VertexElement colorElement;
    private Vec2Uniform shadowUniform;
    @NotNull private final float[] colorBuffer;
    @NotNull private final Vector2f halfAnglesBuffer;
    @NotNull private ClientRenderPipeline pipeline;
    private Vec2Uniform directionUniform;
    private Vec2Uniform centerUniform;
    @NotNull private final Vector2f radiiBuffer;
    private Vec2Uniform radiiUniform;
    @NotNull private final Vector2f directionBuffer;
    private SamplerUniform textureUniform;
    private FloatUniform mixUniform;

    public final void drawSector(
            float var1,
            float var2,
            float var3,
            float var4,
            float var5,
            float var6,
            float var7,
            float var8,
            @NotNull Color var9,
            float var10,
            float var11,
            float var12) {
        Intrinsics.checkNotNullParameter(var9, "color");
        this.ensureLoaded();
        if (this.kawase.hasFramebuffer()) {
            MeshBuilder var10000 =
                    Renderers.INSTANCE
                            .getDISPATCHER()
                            .getBuilder(
                                    this.pipeline,
                                    this,
                                    new BlurredSectorRendererState(
                                            var10, var1, var2, var3, var4, var5, var6, var7, var8,
                                            var11, var12));
            if (var10000 != null) {
                MeshBuilder var13 = var10000;
                float var14 =
                        (float) MinecraftAccess.getMc().getFramebuffer().textureWidth
                                / MinecraftAccess.getMc().getWindow().getScaleFactor();
                float var15 =
                        (float) MinecraftAccess.getMc().getFramebuffer().textureHeight
                                / MinecraftAccess.getMc().getWindow().getScaleFactor();
                RenderColors.INSTANCE.normalizeInto(var9, this.colorBuffer);
                float var16 = var4 + var12 + var11 * 3.0F;
                float var17 = var1 - var16;
                float var18 = var2 - var16;
                float var19 = var16 * 2.0F;
                this.writeVertex(var13, var17, var18, var14, var15);
                this.writeVertex(var13, var17, var18 + var19, var14, var15);
                this.writeVertex(var13, var17 + var19, var18 + var19, var14, var15);
                this.writeVertex(var13, var17 + var19, var18 + var19, var14, var15);
                this.writeVertex(var13, var17 + var19, var18, var14, var15);
                this.writeVertex(var13, var17, var18, var14, var15);
            }
        }
    }

    @Override
    public void renderBatch(@Nullable IMesh var1, @Nullable Object var2) {
        BlurredSectorRendererState var10000 =
                var2 instanceof BlurredSectorRendererState
                        ? (BlurredSectorRendererState) var2
                        : null;
        if ((var2 instanceof BlurredSectorRendererState ? (BlurredSectorRendererState) var2 : null)
                != null) {
            BlurredSectorRendererState var3 = var10000;
            this.setGlobalProgram(this.getGlProgram());
            this.initMatrix();
            FloatUniform var4 = this.mixUniform;
            if (this.mixUniform == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mixUniform");
                var4 = null;
            }

            var4.set(var3.getMix());
            SamplerUniform var5 = this.textureUniform;
            if (this.textureUniform == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textureUniform");
                var5 = null;
            }

            var5.set(this.kawase.texture());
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

            var10.set(this.shadowBuffer.set(var3.getShadowBlur(), var3.getShadowSpread()));
            ChromaRenderer.draw(var1);
        }
    }

    @NotNull
    @Override
    public String shader() {
        return "emote/polygon";
    }

    @NotNull
    @Override
    public MeshVertexFormat vertexFormat() {
        MeshVertexFormat var10000 = MeshVertexFormats.POSITION_TEXTURE_COLOR;
        Intrinsics.checkNotNullExpressionValue(
                MeshVertexFormats.POSITION_TEXTURE_COLOR, "POSITION_TEXTURE_COLOR");
        return var10000;
    }

    @NotNull
    @Override
    public String name() {
        return "blurred-polygon";
    }

    public BlurredSectorRenderer(@NotNull KawaseRenderer var1) {
        this(prepareConstructor1(var1), var1);
    }

    @Override
    public PrimitiveDrawMode drawMode() {
        return PrimitiveDrawMode.TRIANGLES;
    }

    @NotNull
    public final BlurredSectorRenderer priority(@NotNull ClientRenderPipeline var1) {
        Intrinsics.checkNotNullParameter(var1, "pipeline");
        this.pipeline = var1;
        return this;
    }

    private final void ensureLoaded() {
        if (this.colorElement == null) {
            this.load();
        }
    }

    @Override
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

        var10000.elementFloat(var10001, var2 / var4, 1.0F - var3 / var5);
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(@NotNull KawaseRenderer var1) {

        Intrinsics.checkNotNullParameter(var1, "kawase");

        return null;
    }

    private BlurredSectorRenderer(
            ConstructorPrelude1 constructorPrelude, @NotNull KawaseRenderer var1) {
        super();
        this.kawase = var1;
        this.pipeline = ClientRenderPipeline.LOW;
        this.colorBuffer = new float[4];
        this.centerBuffer = new Vector2f();
        this.radiiBuffer = new Vector2f();
        this.directionBuffer = new Vector2f();
        this.halfAnglesBuffer = new Vector2f();
        this.shadowBuffer = new Vector2f();
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ void drawSector$default(
            BlurredSectorRenderer blurredSectorRenderer,
            float f,
            float f2,
            float f3,
            float f4,
            float f5,
            float f6,
            float f7,
            float f8,
            Color color,
            float f9,
            float f10,
            float f11,
            int n,
            Object object) {
        if ((n & 0x400) != 0) {
            f10 = 0.0f;
        }
        if ((n & 0x800) != 0) {
            f11 = 0.0f;
        }
        blurredSectorRenderer.drawSector(f, f2, f3, f4, f5, f6, f7, f8, color, f9, f10, f11);
    }
}
