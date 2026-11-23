package kotakbaz.rain.render.shape;

import com.mojang.blaze3d.opengl.GlStateManager;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;

import kotakbaz.rain.render.ChromaRenderer;
import kotakbaz.rain.render.framebuffer.CustomFramebuffer;
import kotakbaz.rain.render.mesh.IMesh;
import kotakbaz.rain.render.mesh.MeshBuilder;
import kotakbaz.rain.render.mesh.MeshVertexFormat;
import kotakbaz.rain.render.mesh.MeshVertexFormats;
import kotakbaz.rain.render.mesh.PrimitiveDrawMode;
import kotakbaz.rain.render.pipeline.Renderable;
import kotakbaz.rain.render.shader.GlProgram;
import kotakbaz.rain.render.state.GlStateCache;
import kotakbaz.rain.render.state.GlStateCacheSnapshot;
import kotakbaz.rain.render.uniform.FloatUniform;
import kotakbaz.rain.render.uniform.SamplerUniform;
import kotakbaz.rain.render.uniform.UniformType;
import kotakbaz.rain.render.uniform.Vec2Uniform;
import kotakbaz.rain.util.MinecraftAccess;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.texture.GlTexture;
import net.minecraft.client.texture.GlTextureView;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector2f;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public final class KawaseRenderer extends Renderable {
    @Nullable private GlProgram upscaleProgram;
    private Vec2Uniform upscaleOutputTexelUniform;
    private boolean initialized;
    private FloatUniform downscaleOffsetUniform;
    @NotNull private final Vector2f inputTexelSize;
    @NotNull private final Vector2f outputTexelSize;
    private int fullscreenWidth = -1;
    @Nullable private IMesh fullscreenMesh;
    private SamplerUniform downscaleTextureUniform;
    private FloatUniform upscaleOffsetUniform;
    private final int blurPasses;
    @Nullable private GlTexture blurredSource;
    private SamplerUniform upscaleTextureUniform;
    private Vec2Uniform downscaleTexelUniform;
    @NotNull private final ArrayList<CustomFramebuffer> fbos = new ArrayList();
    @NotNull private static final KawaseRendererCompanion Companion;
    private Vec2Uniform upscaleTexelUniform;
    @Nullable private GlProgram downscaleProgram;
    private int fullscreenHeight = -1;
    private Vec2Uniform downscaleOutputTexelUniform;
    private final float offset;
    @Deprecated public static final int BLUR_RESOLUTION_DIVISOR = 2;

    public final boolean needsUpdate() {
        return this.blurredSource == null
                || this.blurredSource
                        != MinecraftAccess.getMc().getFramebuffer().getColorAttachment()
                || this.fbos.isEmpty()
                || ((CustomFramebuffer) CollectionsKt.first((List) this.fbos)).textureWidth
                        != this.blurDimension(MinecraftAccess.getMc().getFramebuffer().textureWidth)
                || ((CustomFramebuffer) CollectionsKt.first((List) this.fbos)).textureHeight
                        != this.blurDimension(
                                MinecraftAccess.getMc().getFramebuffer().textureHeight);
    }

    @Override
    public void load() {
        if (this.initialized) {
            return;
        }
        this.createPrograms();
        if (this.hasValidWindowSize()) {
            this.createFramebuffers(
                    MinecraftAccess.getMc().getFramebuffer().textureWidth,
                    MinecraftAccess.getMc().getFramebuffer().textureHeight);
        }
        this.initialized = true;
    }

    @NotNull
    public final Framebuffer framebuffer() {
        return (Framebuffer) CollectionsKt.first((List) this.fbos);
    }

    @Override
    @NotNull
    public MeshVertexFormat vertexFormat() {
        MeshVertexFormat meshVertexFormat = MeshVertexFormats.POSITION;
        Intrinsics.checkNotNullExpressionValue(meshVertexFormat, "POSITION");
        return meshVertexFormat;
    }

    private final void createFramebuffers(int n, int n2) {
        int n3 = this.blurDimension(n);
        int n4 = this.blurDimension(n2);
        int n5 = 0;
        int n6 = this.blurPasses;
        if (n5 <= n6) {
            while (true) {
                CustomFramebuffer customFramebuffer;
                CustomFramebuffer customFramebuffer2 =
                        customFramebuffer =
                                new CustomFramebuffer("kawase_fbo_" + n5, n3, n4, false);
                ArrayList<CustomFramebuffer> arrayList = this.fbos;
                boolean bl = false;
                this.useLinearFiltering(customFramebuffer2);
                arrayList.add(customFramebuffer);
                if (n5 == n6) break;
                ++n5;
            }
        }
        GlStateManager._bindTexture(0);
    }

    @Override
    @NotNull
    public String shader() {
        return "kawase/";
    }

    private final boolean checkResize() {
        if (!this.hasValidWindowSize()) {
            return false;
        }
        int n = MinecraftAccess.getMc().getFramebuffer().textureWidth;
        int n2 = MinecraftAccess.getMc().getFramebuffer().textureHeight;
        int n3 = this.blurDimension(n);
        int n4 = this.blurDimension(n2);
        if (this.fbos.isEmpty()
                || ((CustomFramebuffer) CollectionsKt.first((List) this.fbos)).textureWidth != n3
                || ((CustomFramebuffer) CollectionsKt.first((List) this.fbos)).textureHeight
                        != n4) {
            this.blurredSource = null;
            Iterable iterable = this.fbos;
            boolean bl = false;
            for (Object t : iterable) {
                CustomFramebuffer customFramebuffer = (CustomFramebuffer) t;
                boolean bl2 = false;
                customFramebuffer.delete();
            }
            this.fbos.clear();
            this.createFramebuffers(n, n2);
        }
        return !((Collection) this.fbos).isEmpty();
    }

    private final boolean hasValidWindowSize() {
        return MinecraftAccess.getMc().getWindow().getFramebufferWidth() > 0
                && MinecraftAccess.getMc().getWindow().getFramebufferHeight() > 0
                && MinecraftAccess.getMc().getFramebuffer().textureWidth > 0
                && MinecraftAccess.getMc().getFramebuffer().textureHeight > 0;
    }

    @Override
    @NotNull
    public String name() {
        return "kawase";
    }

    private final void createPrograms() {
        String string = "downscale";
        String string2 = "upscale";
        String string3 = this.shader() + this.name();
        this.downscaleProgram =
                this.createShaderBuilder(string, this.shader() + string, string3)
                        .uniform("uHalfTexelSize", UniformType.VEC2)
                        .uniform("uOutputTexelSize", UniformType.VEC2)
                        .uniform("uOffset", UniformType.FLOAT)
                        .sampler("uTexture")
                        .build();
        this.upscaleProgram =
                this.createShaderBuilder(string2, this.shader() + string2, string3)
                        .uniform("uHalfTexelSize", UniformType.VEC2)
                        .uniform("uOutputTexelSize", UniformType.VEC2)
                        .uniform("uOffset", UniformType.FLOAT)
                        .sampler("uTexture")
                        .build();
        GlProgram glProgram = this.downscaleProgram;
        Intrinsics.checkNotNull(glProgram);
        Vec2Uniform vec2Uniform = glProgram.getUniform("uHalfTexelSize", UniformType.VEC2);
        Intrinsics.checkNotNullExpressionValue(vec2Uniform, "getUniform(...)");
        this.downscaleTexelUniform = vec2Uniform;
        GlProgram glProgram2 = this.downscaleProgram;
        Intrinsics.checkNotNull(glProgram2);
        Vec2Uniform vec2Uniform2 = glProgram2.getUniform("uOutputTexelSize", UniformType.VEC2);
        Intrinsics.checkNotNullExpressionValue(vec2Uniform2, "getUniform(...)");
        this.downscaleOutputTexelUniform = vec2Uniform2;
        GlProgram glProgram3 = this.downscaleProgram;
        Intrinsics.checkNotNull(glProgram3);
        FloatUniform floatUniform = glProgram3.getUniform("uOffset", UniformType.FLOAT);
        Intrinsics.checkNotNullExpressionValue(floatUniform, "getUniform(...)");
        this.downscaleOffsetUniform = floatUniform;
        GlProgram glProgram4 = this.downscaleProgram;
        Intrinsics.checkNotNull(glProgram4);
        SamplerUniform samplerUniform = glProgram4.getUniform("uTexture", UniformType.SAMPLER);
        Intrinsics.checkNotNullExpressionValue(samplerUniform, "getUniform(...)");
        this.downscaleTextureUniform = samplerUniform;
        GlProgram glProgram5 = this.upscaleProgram;
        Intrinsics.checkNotNull(glProgram5);
        Vec2Uniform vec2Uniform3 = glProgram5.getUniform("uHalfTexelSize", UniformType.VEC2);
        Intrinsics.checkNotNullExpressionValue(vec2Uniform3, "getUniform(...)");
        this.upscaleTexelUniform = vec2Uniform3;
        GlProgram glProgram6 = this.upscaleProgram;
        Intrinsics.checkNotNull(glProgram6);
        Vec2Uniform vec2Uniform4 = glProgram6.getUniform("uOutputTexelSize", UniformType.VEC2);
        Intrinsics.checkNotNullExpressionValue(vec2Uniform4, "getUniform(...)");
        this.upscaleOutputTexelUniform = vec2Uniform4;
        GlProgram glProgram7 = this.upscaleProgram;
        Intrinsics.checkNotNull(glProgram7);
        FloatUniform floatUniform2 = glProgram7.getUniform("uOffset", UniformType.FLOAT);
        Intrinsics.checkNotNullExpressionValue(floatUniform2, "getUniform(...)");
        this.upscaleOffsetUniform = floatUniform2;
        GlProgram glProgram8 = this.upscaleProgram;
        Intrinsics.checkNotNull(glProgram8);
        SamplerUniform samplerUniform2 = glProgram8.getUniform("uTexture", UniformType.SAMPLER);
        Intrinsics.checkNotNullExpressionValue(samplerUniform2, "getUniform(...)");
        this.upscaleTextureUniform = samplerUniform2;
        this.setGlProgram(this.downscaleProgram);
    }

    private final void useLinearFiltering(CustomFramebuffer customFramebuffer) {
        GpuTexture gpuTexture = customFramebuffer.getColorAttachment();
        GlTexture glTexture = gpuTexture instanceof GlTexture ? (GlTexture) gpuTexture : null;
        if (glTexture == null) {
            return;
        }
        GlTexture glTexture2 = glTexture;
        GlStateManager._bindTexture(glTexture2.getGlId());
        GlStateManager._texParameter(3553, 10241, 9729);
        GlStateManager._texParameter(3553, 10240, 9729);
        GlStateManager._texParameter(3553, 10242, 33071);
        GlStateManager._texParameter(3553, 10243, 33071);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final void applyBlur() {
        GlProgram glProgram = this.downscaleProgram;
        if (glProgram == null) {
            return;
        }
        GlProgram glProgram2 = glProgram;
        GlProgram glProgram3 = this.upscaleProgram;
        if (glProgram3 == null) {
            return;
        }
        GlProgram glProgram4 = glProgram3;
        GpuTexture gpuTexture = MinecraftAccess.getMc().getFramebuffer().getColorAttachment();
        GlTexture glTexture = gpuTexture instanceof GlTexture ? (GlTexture) gpuTexture : null;
        if (glTexture == null) {
            return;
        }
        GlTexture glTexture2 = glTexture;
        GlStateCacheSnapshot glStateCacheSnapshot = GlStateCache.snapshot();
        ChromaRenderer.beginDrawScope();
        try {
            int n;
            if (!this.checkResize()) {
                return;
            }
            GlStateCache.preparePostProcess();
            int n2 = Math.max(this.fbos.size() - 1, 1);
            Framebuffer framebuffer = MinecraftAccess.getMc().getFramebuffer();
            Intrinsics.checkNotNullExpressionValue(framebuffer, "getMainRenderTarget(...)");
            this.applyBlurPass(
                    glProgram2,
                    framebuffer,
                    (CustomFramebuffer) CollectionsKt.first((List) this.fbos),
                    0,
                    n2);
            for (n = 0; n < n2; ++n) {
                CustomFramebuffer customFramebuffer = this.fbos.get(n);
                Intrinsics.checkNotNullExpressionValue(customFramebuffer, "get(...)");
                Framebuffer framebuffer2 = customFramebuffer;
                CustomFramebuffer customFramebuffer2 = this.fbos.get(n + 1);
                Intrinsics.checkNotNullExpressionValue(customFramebuffer2, "get(...)");
                this.applyBlurPass(glProgram2, framebuffer2, customFramebuffer2, n + 1, n2);
            }
            for (n = n2; 0 < n; --n) {
                CustomFramebuffer customFramebuffer = this.fbos.get(n);
                Intrinsics.checkNotNullExpressionValue(customFramebuffer, "get(...)");
                Framebuffer framebuffer3 = customFramebuffer;
                CustomFramebuffer customFramebuffer3 = this.fbos.get(n - 1);
                Intrinsics.checkNotNullExpressionValue(customFramebuffer3, "get(...)");
                this.applyBlurPass(glProgram4, framebuffer3, customFramebuffer3, n, n2);
            }
            this.blurredSource = glTexture2;
        } finally {
            try {
                ChromaRenderer.endDrawScope();
            } finally {
                GlStateCache.restore(glStateCacheSnapshot);
            }
        }
    }

    @NotNull
    public final GlTextureView texture() {
        GpuTextureView gpuTextureView =
                ((CustomFramebuffer) CollectionsKt.first((List) this.fbos))
                        .getColorAttachmentView();
        GlTextureView glTextureView =
                gpuTextureView instanceof GlTextureView ? (GlTextureView) gpuTextureView : null;
        if (glTextureView == null) {
            throw new IllegalStateException("Kawase framebuffer has no GL texture view".toString());
        }
        return glTextureView;
    }

    public final boolean hasFramebuffer() {
        return !((Collection) this.fbos).isEmpty();
    }

    private final int blurDimension(int n) {
        return Math.max((n + 2 - 1) / 2, 1);
    }

    private final void applyBlurPass(
            GlProgram program,
            Framebuffer input,
            CustomFramebuffer output,
            int passIndex,
            int passCount) {
        ChromaRenderer.disableBlend();
        ChromaRenderer.bindFramebuffer(output);
        this.setGlobalProgram(program);
        this.initMatrix();
        boolean downscale = program == this.downscaleProgram;
        Vec2Uniform inputTexelUniform =
                downscale ? this.downscaleTexelUniform : this.upscaleTexelUniform;
        Vec2Uniform outputTexelUniform =
                downscale ? this.downscaleOutputTexelUniform : this.upscaleOutputTexelUniform;
        FloatUniform offsetUniform =
                downscale ? this.downscaleOffsetUniform : this.upscaleOffsetUniform;
        SamplerUniform textureUniform =
                downscale ? this.downscaleTextureUniform : this.upscaleTextureUniform;

        inputTexelUniform.set(
                this.inputTexelSize.set(1.0f / input.textureWidth, 1.0f / input.textureHeight));
        outputTexelUniform.set(
                this.outputTexelSize.set(1.0f / output.textureWidth, 1.0f / output.textureHeight));
        float resolutionScale =
                Math.min(
                        (float) input.textureWidth
                                / Math.max(
                                        MinecraftAccess.getMc().getFramebuffer().textureWidth, 1),
                        1.0f);
        offsetUniform.set(this.offset * 0.5f * ((float) passIndex / passCount) * resolutionScale);
        GpuTextureView textureView = input.getColorAttachmentView();
        if (textureView == null) {
            return;
        }
        if (textureView instanceof GlTextureView glTextureView) {
            textureUniform.set(glTextureView);
        } else {
            textureUniform.set((GlTexture) textureView.texture());
        }
        this.drawFullscreenQuad();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private final void drawFullscreenQuad() {
        int n = MinecraftAccess.getMc().getWindow().getScaledWidth();
        int n2 = MinecraftAccess.getMc().getWindow().getScaledHeight();
        IMesh iMesh = this.fullscreenMesh;
        if (iMesh == null || this.fullscreenWidth != n || this.fullscreenHeight != n2) {
            IMesh iMesh2;
            IMesh iMesh3 = iMesh;
            if (iMesh3 != null) {
                iMesh3.close();
            }
            MeshBuilder meshBuilder =
                    ChromaRenderer.borrowMeshBuilder(this.drawMode(), this.vertexFormat());
            try {
                meshBuilder.vertex(0.0f, 0.0f, 0.0f);
                meshBuilder.vertex(0.0f, n2, 0.0f);
                meshBuilder.vertex(n, n2, 0.0f);
                meshBuilder.vertex(n, 0.0f, 0.0f);
                iMesh2 = meshBuilder.buildNullable();
            } finally {
                ChromaRenderer.recycleMeshBuilder(meshBuilder);
            }
            this.fullscreenMesh = iMesh = iMesh2;
            this.fullscreenWidth = n;
            this.fullscreenHeight = n2;
        }
        if (iMesh != null) {
            ChromaRenderer.draw(iMesh, false);
        }
    }

    public KawaseRenderer() {
        super();
        this.blurPasses = 3;
        this.offset = 25.0f;
        this.inputTexelSize = new Vector2f();
        this.outputTexelSize = new Vector2f();
    }

    @Override
    public PrimitiveDrawMode drawMode() {
        return PrimitiveDrawMode.QUADS;
    }

    static {
        Companion = new KawaseRendererCompanion(null);
    }
}
