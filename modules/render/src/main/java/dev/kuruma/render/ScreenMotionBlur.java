package dev.kuruma.render;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.util.OptionalInt;
import net.minecraft.client.multiplayer.ClientLevel;
import org.lwjgl.system.MemoryStack;

/** Temporal colour history of the world and hand. GPU resources are owned by the render thread. */
public final class ScreenMotionBlur implements AutoCloseable {
    private static final int UNIFORM_SIZE = 16;
    private static final int FRAME_USAGE =
        GpuTexture.USAGE_RENDER_ATTACHMENT | GpuTexture.USAGE_TEXTURE_BINDING
            | GpuTexture.USAGE_COPY_SRC | GpuTexture.USAGE_COPY_DST;
    private static final RenderPipeline PIPELINE = RenderPipeline.builder()
        .withLocation(GuiPipelines.id("pipeline/screen_motion_blur"))
        .withVertexShader("core/screenquad")
        .withFragmentShader(GuiPipelines.id("core/screen_motion_blur"))
        .withSampler("CurrentFrame")
        .withSampler("AccumulatedFrame")
        .withUniform("MotionBlur", UniformType.UNIFORM_BUFFER)
        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
        .withDepthWrite(false)
        .withoutBlend()
        .withVertexFormat(DefaultVertexFormat.EMPTY, VertexFormat.Mode.TRIANGLES)
        .build();

    private final History history = new History();
    private final Frame[] frames = new Frame[2];
    private GpuBuffer uniform;
    private float boundStrength = Float.NaN;

    /** Discards the old scene when a new world is selected, including travel to the title screen. */
    public void observeWorld(ClientLevel world) {
        if (world == null) {
            close();
        } else {
            history.observeWorld(world);
        }
    }

    GpuTextureView accumulate(GpuDevice device, CommandEncoder encoder, RenderTarget target, float strength) {
        GpuTexture source = target.getColorTexture();
        history.observeSource(source);
        fit(device, source);
        Frame output = frames[history.writeIndex()];
        if (history.readIndex() < 0) {
            copy(encoder, source, output.texture(), target);
        } else {
            draw(device, encoder, target.getColorTextureView(), frames[history.readIndex()].view(), output.view(), strength);
        }
        history.commitFrame();
        return output.view();
    }

    void present(CommandEncoder encoder, RenderTarget target, GpuTextureView result) {
        if (history.blended()) {
            copy(encoder, result.texture(), target.getColorTexture(), target);
        }
    }

    private static void copy(CommandEncoder encoder, GpuTexture from, GpuTexture to, RenderTarget target) {
        encoder.copyTextureToTexture(from, to, 0, 0, 0, 0, 0, target.width, target.height);
    }

    private void draw(GpuDevice device, CommandEncoder encoder, GpuTextureView current, GpuTextureView previous,
                      GpuTextureView output, float strength) {
        if (uniform == null) {
            uniform = device.createBuffer(() -> "kuruma motion blur uniform",
                GpuBuffer.USAGE_UNIFORM | GpuBuffer.USAGE_COPY_DST, UNIFORM_SIZE);
        }
        if (boundStrength != strength) {
            try (MemoryStack stack = MemoryStack.stackPush()) {
                var data = Std140Builder.onStack(stack, UNIFORM_SIZE).putVec4(strength, 0f, 0f, 0f).get();
                encoder.writeToBuffer(uniform.slice(), data);
            }
            boundStrength = strength;
        }
        var sampler = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST);
        try (RenderPass pass = encoder.createRenderPass(() -> "kuruma motion blur", output, OptionalInt.empty())) {
            pass.setPipeline(PIPELINE);
            pass.bindTexture("CurrentFrame", current, sampler);
            pass.bindTexture("AccumulatedFrame", previous, sampler);
            pass.setUniform("MotionBlur", uniform);
            pass.draw(0, 3);
        }
    }

    private void fit(GpuDevice device, GpuTexture source) {
        if (frames[0] != null && frames[1] != null && frames[0].matches(source)) {
            return;
        }
        releaseFrames();
        try {
            frames[0] = Frame.allocate(device, source, "kuruma motion history A");
            frames[1] = Frame.allocate(device, source, "kuruma motion history B");
        } catch (RuntimeException | Error failure) {
            releaseFrames();
            throw failure;
        }
    }

    private void releaseFrames() {
        for (int index = 0; index < frames.length; index++) {
            Frame frame = frames[index];
            if (frame != null) {
                frame.view().close();
                frame.texture().close();
                frames[index] = null;
            }
        }
    }

    @Override
    public void close() {
        history.clear();
        releaseFrames();
        if (uniform != null) {
            uniform.close();
            uniform = null;
        }
        boundStrength = Float.NaN;
    }

    private record Frame(GpuTexture texture, GpuTextureView view) {
        static Frame allocate(GpuDevice device, GpuTexture source, String label) {
            GpuTexture texture = device.createTexture(() -> label, FRAME_USAGE, source.getFormat(),
                source.getWidth(0), source.getHeight(0), 1, 1);
            try {
                return new Frame(texture, device.createTextureView(texture));
            } catch (RuntimeException | Error failure) {
                texture.close();
                throw failure;
            }
        }

        boolean matches(GpuTexture source) {
            return texture.getWidth(0) == source.getWidth(0) && texture.getHeight(0) == source.getHeight(0)
                && texture.getFormat() == source.getFormat();
        }
    }

    /** Tracks ownership and validity of the two alternating textures. */
    static final class History {
        private Object world;
        private Object source;
        private int read = -1;
        private boolean blended;

        void observeWorld(Object current) {
            if (world != current) {
                world = current;
                discard();
            }
        }

        void observeSource(Object current) {
            if (source != current) {
                source = current;
                discard();
            }
        }

        int readIndex() {
            return read;
        }

        int writeIndex() {
            return read == 0 ? 1 : 0;
        }

        void commitFrame() {
            blended = read >= 0;
            read = writeIndex();
        }

        boolean blended() {
            return blended;
        }

        void clear() {
            world = null;
            source = null;
            discard();
        }

        private void discard() {
            read = -1;
            blended = false;
        }
    }
}
