package dev.kuruma.render;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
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
import com.mojang.blaze3d.textures.TextureFormat;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.util.OptionalInt;
import net.minecraft.client.renderer.GameRenderer;
import org.lwjgl.system.MemoryStack;

/** Two reduced-resolution passes followed by a depth-masked, colour-only composite. */
public final class WorldFogBlur implements AutoCloseable {

    /** Stable options from the current feature settings. */
    public record Look(float strength, float distance, boolean linearSampling, int color, boolean rainbow,
                       float rainbowOpacity, float rainbowSaturation, float rainbowBrightness, Focus focus) {

        public Look(float strength, float distance, boolean linearSampling, int color, boolean rainbow,
                    float rainbowOpacity, float rainbowSaturation, float rainbowBrightness) {
            this(strength, distance, linearSampling, color, rainbow, rainbowOpacity, rainbowSaturation, rainbowBrightness, null);
        }

        /** The same look with its depth of field replaced. */
        public Look withFocus(Focus focus) {
            return new Look(strength, distance, linearSampling, color, rainbow, rainbowOpacity, rainbowSaturation,
                rainbowBrightness, focus);
        }
    }

    /**
     * Depth of field: what lies within {@code range} blocks of {@code distance} blocks (measured along the view
     * axis) stays sharp; beyond it the blur comes in over {@code transition} blocks, in front of it too when
     * {@code near} is set. Replaces the far-only mask while it is given.
     */
    public record Focus(float distance, float range, float transition, boolean near) {
    }

    /** The view-space depth, in blocks, of a stored depth value under the game's perspective projection. */
    public static float viewDepth(float stored, float near, float far) {
        double n = near;
        double f = far;
        return (float) (n * f / (f - stored * (f - n)));
    }

    /** How much of the blur shows at {@code depth} blocks: 0 in the sharp zone, 1 well outside it. */
    public static float focusCoverage(Focus focus, float depth) {
        float offset = depth - focus.distance();
        if (offset < 0.0f) {
            offset = focus.near() ? -offset : 0.0f;
        }
        float t = (offset - focus.range()) / Math.max(focus.transition(), 0.001f);
        return Math.max(0.0f, Math.min(1.0f, t));
    }

    private static final String KERNEL = "FogKernel";
    private static final String MASK = "FogMask";
    private static final int MASK_BYTES = 80;
    private static final RenderPipeline GAUSSIAN = passBuilder("fog_gaussian", KERNEL)
        .withSampler("Source").withoutBlend().build();
    private static final RenderPipeline COMPOSITE = passBuilder("fog_depth_mask", MASK)
        .withSampler("Blurred").withSampler("SceneDepth").withColorWrite(true, false)
        .withBlend(BlendFunction.TRANSLUCENT).build();

    private final FogBlurKernel kernel = new FogBlurKernel();
    private Surface horizontal;
    private Surface vertical;
    private GpuBuffer horizontalKernel;
    private GpuBuffer verticalKernel;
    private GpuBuffer mask;
    private Look maskLook;
    private float maskFar;
    private float kernelStrength = Float.NaN;
    private float kernelScale;
    private boolean kernelPaired;

    private static RenderPipeline.Builder passBuilder(String name, String uniform) {
        return RenderPipeline.builder().withLocation(GuiPipelines.id("pipeline/" + name))
            .withVertexShader("core/screenquad").withFragmentShader(GuiPipelines.id("core/" + name))
            .withUniform(uniform, UniformType.UNIFORM_BUFFER).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withDepthWrite(false).withCull(false).withVertexFormat(DefaultVertexFormat.EMPTY, VertexFormat.Mode.TRIANGLES);
    }

    /** Applies the effect without attaching the target's depth image for writing. Render thread only. */
    public void render(RenderTarget target, Look look, float far, float yaw, float pitch) {
        GpuTextureView color = target.getColorTextureView();
        GpuTextureView depth = target.getDepthTextureView();
        if (color == null || depth == null || !Float.isFinite(far) || far <= GameRenderer.PROJECTION_Z_NEAR) {
            return;
        }
        float strength = Math.min(look.strength(), 14);
        float scale = FogBlurKernel.scale(strength);
        int width = Math.max(1, Math.round(target.width * scale));
        int height = Math.max(1, Math.round(target.height * scale));
        GpuDevice device = RenderSystem.getDevice();
        CommandEncoder commands = device.createCommandEncoder();
        fit(device, width, height, color.texture().getFormat());
        updateKernels(commands, strength, width / (float) target.width, look.linearSampling(), width, height);
        blur(commands, color, horizontal.view(), horizontalKernel);
        blur(commands, horizontal.view(), vertical.view(), verticalKernel);
        composite(commands, color, depth, look, far, yaw, pitch);
    }

    private void fit(GpuDevice device, int width, int height, TextureFormat format) {
        if (horizontal != null && horizontal.matches(width, height, format)) {
            return;
        }
        close();
        try {
            horizontal = Surface.create(device, "kuruma fog world horizontal", width, height, format);
            vertical = Surface.create(device, "kuruma fog world vertical", width, height, format);
            horizontalKernel = buffer(device, "kuruma fog horizontal kernel", FogBlurKernel.BYTES);
            verticalKernel = buffer(device, "kuruma fog vertical kernel", FogBlurKernel.BYTES);
            mask = buffer(device, "kuruma fog depth mask settings", MASK_BYTES);
        } catch (RuntimeException | Error failure) {
            close();
            throw failure;
        }
    }

    private static GpuBuffer buffer(GpuDevice device, String name, int bytes) {
        return device.createBuffer(() -> name, GpuBuffer.USAGE_UNIFORM | GpuBuffer.USAGE_COPY_DST, bytes);
    }

    private void updateKernels(CommandEncoder commands, float strength, float scale, boolean paired, int width, int height) {
        if (strength == kernelStrength && scale == kernelScale && paired == kernelPaired) {
            return;
        }
        kernel.compute(strength, scale, paired);
        uploadKernel(commands, horizontalKernel, 1f / width, 0);
        uploadKernel(commands, verticalKernel, 0, 1f / height);
        kernelStrength = strength;
        kernelScale = scale;
        kernelPaired = paired;
    }

    private void uploadKernel(CommandEncoder commands, GpuBuffer destination, float x, float y) {
        try (MemoryStack stack = MemoryStack.stackPush()) {
            var packed = Std140Builder.onStack(stack, FogBlurKernel.BYTES).putVec4(x, y, kernel.center(), kernel.count());
            for (int i = 0; i < FogBlurKernel.MAX_TAPS; i++) {
                packed.putVec4(kernel.offset(i), kernel.weight(i), 0f, 0f);
            }
            commands.writeToBuffer(destination.slice(), packed.get());
        }
    }

    private static void blur(CommandEncoder commands, GpuTextureView input, GpuTextureView output, GpuBuffer kernel) {
        try (var pass = commands.createRenderPass(() -> "kuruma fog Gaussian", output, OptionalInt.empty())) {
            pass.setPipeline(GAUSSIAN);
            pass.bindTexture("Source", input, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
            pass.setUniform(KERNEL, kernel);
            pass.draw(0, 3);
        }
    }

    private void composite(CommandEncoder commands, GpuTextureView color, GpuTextureView depth, Look look, float far,
                           float yaw, float pitch) {
        if (maskStale(look, maskLook, far, maskFar)) {
            uploadMask(commands, look, far, yaw, pitch);
            maskLook = look;
            maskFar = far;
        }
        try (var pass = commands.createRenderPass(() -> "kuruma fog depth composite", color, OptionalInt.empty())) {
            pass.setPipeline(COMPOSITE);
            pass.bindTexture("Blurred", vertical.view(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
            pass.bindTexture("SceneDepth", depth, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
            pass.setUniform(MASK, mask);
            pass.draw(0, 3);
        }
    }

    /**
     * Whether the mask block must be written again: its look or the far plane is not what it holds, or it runs a
     * rainbow, which moves with the clock. Compared by value: depth of field makes a new look every frame
     * (ADR-0321), and one that came out the same is not written again.
     */
    static boolean maskStale(Look look, Look held, float far, float heldFar) {
        return far != heldFar || look.rainbow() || !look.equals(held);
    }

    private void uploadMask(CommandEncoder commands, Look look, float far, float yaw, float pitch) {
        float distance = look.distance() / 100f;
        int tint = look.focus() == null ? look.color() : 0;
        float time = look.rainbow() ? (System.nanoTime() % 48_000_000_000L) / 48_000_000_000f : 0;
        try (MemoryStack stack = MemoryStack.stackPush()) {
            var packed = Std140Builder.onStack(stack, MASK_BYTES)
                .putVec4(GameRenderer.PROJECTION_Z_NEAR, far, distance * 0.10f, distance * 0.28f)
                .putVec4((tint >> 16 & 255) / 255f, (tint >> 8 & 255) / 255f, (tint & 255) / 255f, (tint >>> 24) / 255f)
                .putVec4(look.rainbowSaturation(), look.rainbowBrightness(), look.rainbowOpacity(), look.rainbow() ? 1 : 0)
                .putVec4(time, yaw / 360f, pitch / 180f, 0f);
            Focus focus = look.focus();
            packed.putVec4(focus == null ? 0f : focus.distance(), focus == null ? 0f : focus.range(),
                focus == null ? 0f : focus.transition(), focus == null ? 0f : focus.near() ? 2f : 1f);
            commands.writeToBuffer(mask.slice(), packed.get());
        }
    }

    @Override
    public void close() {
        if (horizontal != null) {
            horizontal.close();
            horizontal = null;
        }
        if (vertical != null) {
            vertical.close();
            vertical = null;
        }
        if (horizontalKernel != null) {
            horizontalKernel.close();
            horizontalKernel = null;
        }
        if (verticalKernel != null) {
            verticalKernel.close();
            verticalKernel = null;
        }
        if (mask != null) {
            mask.close();
            mask = null;
        }
        kernelStrength = Float.NaN;
        maskLook = null;
    }

    private record Surface(GpuTexture texture, GpuTextureView view) {

        static Surface create(GpuDevice device, String name, int width, int height, TextureFormat format) {
            var texture = device.createTexture(() -> name, GpuTexture.USAGE_RENDER_ATTACHMENT | GpuTexture.USAGE_TEXTURE_BINDING,
                format, width, height, 1, 1);
            try {
                return new Surface(texture, device.createTextureView(texture));
            } catch (RuntimeException | Error failure) {
                texture.close();
                throw failure;
            }
        }

        boolean matches(int width, int height, TextureFormat format) {
            return texture.getWidth(0) == width && texture.getHeight(0) == height && texture.getFormat() == format;
        }

        void close() {
            view.close();
            texture.close();
        }
    }
}
