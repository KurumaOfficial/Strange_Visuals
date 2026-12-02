package dev.kuruma.render.frame;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.OptionalInt;
import net.minecraft.resources.Identifier;
import org.lwjgl.system.MemoryStack;

/**
 * A development tool (ADR-0369), off unless the game runs with {@code -Dkuruma.depthprobe=FILE}: every frame the first word
 * of FILE ({@code terrain}, {@code scene}, {@code frame}, {@code main} or anything else for none) picks a depth image, and the
 * late stage replaces the frame with it as grey levels of distance (see {@code depth_probe.fsh}), so that the snapshots of
 * {@link FrameDepth} can be compared with the world by pixels. The leases of the three points are held while it is on.
 */
public final class FrameDepthProbe {

    private static final String FILE = System.getProperty("kuruma.depthprobe");
    /** Whether the probe is on; a constant, so that the hook costs nothing when it is off. */
    public static final boolean ENABLED = FILE != null;
    private static final RenderPipeline PIPELINE = RenderPipeline.builder()
        .withLocation(Identifier.fromNamespaceAndPath("kuruma", "pipeline/depth_probe"))
        .withVertexShader("core/screenquad").withFragmentShader(Identifier.fromNamespaceAndPath("kuruma", "core/depth_probe"))
        .withSampler("Depth").withUniform("ProbeParams", UniformType.UNIFORM_BUFFER)
        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withCull(false).withoutBlend()
        .withVertexFormat(DefaultVertexFormat.EMPTY, VertexFormat.Mode.TRIANGLES).build();
    private static FrameDepth.Lease[] leases;
    private static GpuBuffer params;

    private FrameDepthProbe() {
    }

    /** Draws the chosen depth image over the main target's colour; call in the late stage, only when {@link #ENABLED}. */
    public static void apply(RenderTarget target, float near, float far) {
        if (leases == null) {
            leases = new FrameDepth.Lease[] {FrameDepth.request(FrameDepth.Point.TERRAIN),
                FrameDepth.request(FrameDepth.Point.SCENE), FrameDepth.request(FrameDepth.Point.FRAME)};
        }
        String word;
        try {
            word = Files.readString(Path.of(FILE)).trim().toLowerCase();
        } catch (Exception missing) {
            return;
        }
        GpuTextureView depth = switch (word) {
            case "terrain" -> FrameDepth.view(FrameDepth.Point.TERRAIN);
            case "scene" -> FrameDepth.view(FrameDepth.Point.SCENE);
            case "frame" -> FrameDepth.view(FrameDepth.Point.FRAME);
            case "main" -> target.getDepthTextureView();
            default -> null;
        };
        GpuTextureView color = target.getColorTextureView();
        if (depth == null || color == null) {
            return;
        }
        CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
        if (params == null) {
            params = RenderSystem.getDevice().createBuffer(() -> "kuruma depth probe", GpuBuffer.USAGE_UNIFORM
                | GpuBuffer.USAGE_COPY_DST, 16);
        }
        try (MemoryStack stack = MemoryStack.stackPush()) {
            encoder.writeToBuffer(params.slice(), Std140Builder.onStack(stack, 16).putVec4(near, far, 64.0f, 0.0f).get());
        }
        try (RenderPass pass = encoder.createRenderPass(() -> "kuruma depth probe", color, OptionalInt.empty())) {
            pass.setPipeline(PIPELINE);
            pass.bindTexture("Depth", depth, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
            pass.setUniform("ProbeParams", params);
            pass.draw(0, 3);
        }
    }
}
