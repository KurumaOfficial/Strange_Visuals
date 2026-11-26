package dev.kuruma.render;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.util.OptionalInt;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.lwjgl.system.MemoryStack;

/**
 * A full-screen pass over the world drawn so far that marches camera rays to effects placed in
 * the world: the colour is copied, then the effect is added where a ray meets it before the depth
 * buffer's surface. Nothing is seen through walls. Render thread only.
 */
public final class WorldLens implements AutoCloseable {

    /** What the pass draws and how many effects one frame takes. */
    public enum Kind {
        /** A gateway sphere ({@code phase.y = 0}) or a funnel ({@code phase.y = 1}). */
        DEATH(4, "death_lens", false),
        /** Soap bubbles refracting what is behind them. */
        BUBBLE(8, "bubble_lens", true),
        /** An outward distortion of visible world surfaces after a jump. */
        JUMP_DISTORTION(8, "jump_distortion", true);

        /** Effects at most per frame. */
        public final int limit;
        final RenderPipeline pipeline;
        final boolean forward;
        final int bytes;

        Kind(int limit, String shader, boolean forward) {
            this.limit = limit;
            this.forward = forward;
            bytes = 32 + limit * 32 + (forward ? 128 : 64);
            pipeline = RenderPipeline.builder()
                .withLocation(GuiPipelines.id("pipeline/" + shader))
                .withVertexShader("core/screenquad")
                .withFragmentShader(GuiPipelines.id("core/" + shader))
                .withSampler("SceneColor")
                .withSampler("SceneDepth")
                .withUniform("Lens", UniformType.UNIFORM_BUFFER)
                .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                .withDepthWrite(false)
                .withoutBlend()
                .withVertexFormat(DefaultVertexFormat.EMPTY, VertexFormat.Mode.TRIANGLES)
                .build();
        }
    }

    private final Kind kind;
    private final Matrix4f unproject = new Matrix4f();
    private GpuTexture copy;
    private GpuTextureView copyView;
    private GpuBuffer uniforms;

    public WorldLens(Kind kind) {
        this.kind = kind;
    }

    /**
     * Draws {@code count} effects into {@code target}.
     *
     * @param projectView this frame's projection times view, for camera-relative points
     * @param spots for each effect its camera-relative centre and size, four floats
     * @param phases for each effect four floats, as the kind reads them
     */
    public void draw(RenderTarget target, Matrix4fc projectView, float seconds, int rgb, float[] spots, float[] phases,
                     int count) {
        GpuTextureView color = target.getColorTextureView();
        GpuTextureView depth = target.getDepthTextureView();
        if (color == null || depth == null || count <= 0) {
            return;
        }
        GpuDevice device = RenderSystem.getDevice();
        CommandEncoder commands = device.createCommandEncoder();
        fit(device, target);
        commands.copyTextureToTexture(target.getColorTexture(), copy, 0, 0, 0, 0, 0, target.width, target.height);
        upload(commands, target, projectView, seconds, rgb, spots, phases, Math.min(count, kind.limit));
        try (var pass = commands.createRenderPass(() -> "kuruma world lens", color, OptionalInt.empty())) {
            pass.setPipeline(kind.pipeline);
            pass.bindTexture("SceneColor", copyView, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
            pass.bindTexture("SceneDepth", depth, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
            pass.setUniform("Lens", uniforms);
            pass.draw(0, 3);
        }
    }

    private void upload(CommandEncoder commands, RenderTarget target, Matrix4fc projectView, float seconds, int rgb,
                        float[] spots, float[] phases, int count) {
        projectView.invert(unproject);
        try (MemoryStack stack = MemoryStack.stackPush()) {
            var packed = Std140Builder.onStack(stack, kind.bytes).putMat4f(unproject);
            if (kind.forward) {
                packed.putMat4f(projectView);
            }
            packed.putVec4(target.width, target.height, seconds, count)
                .putVec4((rgb >> 16 & 0xFF) / 255.0f, (rgb >> 8 & 0xFF) / 255.0f, (rgb & 0xFF) / 255.0f, 1.0f);
            // Each effect takes two rows, its spot and its phase; unused rows are zero.
            for (int i = 0; i < kind.limit; i++) {
                row(packed, spots, i, count);
                row(packed, phases, i, count);
            }
            commands.writeToBuffer(uniforms.slice(), packed.get());
        }
    }

    private static void row(Std140Builder packed, float[] rows, int index, int count) {
        int at = index * 4;
        if (index < count) {
            packed.putVec4(rows[at], rows[at + 1], rows[at + 2], rows[at + 3]);
        } else {
            packed.putVec4(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    private void fit(GpuDevice device, RenderTarget target) {
        if (uniforms == null) {
            uniforms = device.createBuffer(() -> "kuruma world lens settings",
                GpuBuffer.USAGE_UNIFORM | GpuBuffer.USAGE_COPY_DST, kind.bytes);
        }
        GpuTexture source = target.getColorTexture();
        if (copy != null && copy.getWidth(0) == target.width && copy.getHeight(0) == target.height
            && copy.getFormat() == source.getFormat()) {
            return;
        }
        closeCopy();
        copy = device.createTexture(() -> "kuruma world lens scene",
            GpuTexture.USAGE_TEXTURE_BINDING | GpuTexture.USAGE_COPY_DST, source.getFormat(), target.width, target.height, 1, 1);
        copyView = device.createTextureView(copy);
    }

    private void closeCopy() {
        if (copyView != null) {
            copyView.close();
            copyView = null;
        }
        if (copy != null) {
            copy.close();
            copy = null;
        }
    }

    /** Frees the scene copy and the settings buffer; the next draw makes them again. */
    @Override
    public void close() {
        closeCopy();
        if (uniforms != null) {
            uniforms.close();
            uniforms = null;
        }
    }
}
