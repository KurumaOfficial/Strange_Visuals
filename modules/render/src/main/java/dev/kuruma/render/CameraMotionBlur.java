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
import net.minecraft.client.Minecraft;
import org.joml.Matrix4f;
import org.joml.Vector3d;
import org.lwjgl.system.MemoryStack;

/**
 * Camera motion blur over the world image, before the hand is drawn: every pixel is moved back
 * to where the previous frame's camera saw the same point (by its depth) and the colour is
 * smeared along that path. Only the camera's own motion blurs; moving entities do not. Render
 * thread only.
 */
public final class CameraMotionBlur implements AutoCloseable {

    /** A mat4 and a vec4, std140. */
    private static final int UNIFORM_SIZE = 80;
    private static final int SCENE_USAGE = GpuTexture.USAGE_COPY_DST | GpuTexture.USAGE_TEXTURE_BINDING;
    private static final RenderPipeline PIPELINE = RenderPipeline.builder()
        .withLocation(GuiPipelines.id("pipeline/camera_motion_blur"))
        .withVertexShader("core/screenquad")
        .withFragmentShader(GuiPipelines.id("core/camera_motion_blur"))
        .withSampler("SceneSampler")
        .withSampler("DepthSampler")
        .withUniform("CameraBlur", UniformType.UNIFORM_BUFFER)
        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
        .withDepthWrite(false)
        .withoutBlend()
        .withVertexFormat(DefaultVertexFormat.EMPTY, VertexFormat.Mode.TRIANGLES)
        .build();

    private final Reprojection reprojection = new Reprojection();
    private final Matrix4f reproject = new Matrix4f();
    private GpuTexture scene;
    private GpuTextureView sceneView;
    private GpuBuffer uniform;

    /** Forgets the previous frame: the next frame only records the camera (a new world, the effect switched on). */
    public void reset() {
        reprojection.reset();
    }

    /**
     * Blurs the main target in place by the camera's motion since the last call.
     *
     * @param viewProjection this frame's camera-relative projection times view
     * @param camera this frame's camera position
     * @param strength the strength in percent, 1 to 100
     */
    public void apply(Matrix4f viewProjection, Vector3d camera, float strength) {
        float scale = reprojection.step(viewProjection, camera.x, camera.y, camera.z, System.nanoTime(), strength, reproject);
        if (!(scale > 0)) {
            return;
        }
        RenderTarget target = Minecraft.getInstance().getMainRenderTarget();
        GpuTexture color = target.getColorTexture();
        GpuTextureView colorView = target.getColorTextureView();
        GpuTextureView depthView = target.getDepthTextureView();
        if (color == null || colorView == null || depthView == null || target.width <= 0 || target.height <= 0) {
            return;
        }
        GpuDevice device = RenderSystem.getDevice();
        CommandEncoder encoder = device.createCommandEncoder();
        fit(device, color);
        encoder.copyTextureToTexture(color, scene, 0, 0, 0, 0, 0, target.width, target.height);
        if (uniform == null) {
            uniform = device.createBuffer(() -> "kuruma camera motion blur uniform",
                GpuBuffer.USAGE_UNIFORM | GpuBuffer.USAGE_COPY_DST, UNIFORM_SIZE);
        }
        try (MemoryStack stack = MemoryStack.stackPush()) {
            var data = Std140Builder.onStack(stack, UNIFORM_SIZE).putMat4f(reproject).putVec4(scale, 0f, 0f, 0f).get();
            encoder.writeToBuffer(uniform.slice(), data);
        }
        var samplers = RenderSystem.getSamplerCache();
        try (RenderPass pass = encoder.createRenderPass(() -> "kuruma camera motion blur", colorView, OptionalInt.empty())) {
            pass.setPipeline(PIPELINE);
            pass.bindTexture("SceneSampler", sceneView, samplers.getClampToEdge(FilterMode.LINEAR));
            pass.bindTexture("DepthSampler", depthView, samplers.getClampToEdge(FilterMode.NEAREST));
            pass.setUniform("CameraBlur", uniform);
            pass.draw(0, 3);
        }
    }

    private void fit(GpuDevice device, GpuTexture color) {
        if (scene != null && scene.getWidth(0) == color.getWidth(0) && scene.getHeight(0) == color.getHeight(0)
            && scene.getFormat() == color.getFormat()) {
            return;
        }
        releaseScene();
        scene = device.createTexture(() -> "kuruma camera motion blur: scene", SCENE_USAGE, color.getFormat(),
            color.getWidth(0), color.getHeight(0), 1, 1);
        sceneView = device.createTextureView(scene);
    }

    private void releaseScene() {
        if (sceneView != null) {
            sceneView.close();
            sceneView = null;
        }
        if (scene != null) {
            scene.close();
            scene = null;
        }
    }

    /** Frees the GPU copies and forgets the previous frame. */
    @Override
    public void close() {
        reprojection.reset();
        releaseScene();
        if (uniform != null) {
            uniform.close();
            uniform = null;
        }
    }

    /**
     * The camera bookkeeping between frames: which matrix maps this frame's pixels back to the
     * previous one, and how far to smear them. Pure math, no GPU.
     */
    static final class Reprojection {
        /** A camera jump longer than this many blocks (a teleport) blurs nothing; the reference's 16, squared. */
        static final float JUMP_SQUARED = 256f;
        /** The frame time the strength is given for: one sixtieth of a second, as the reference rounds it. */
        static final float REFERENCE_FRAME = 0.0166667f;
        /** The largest smear scale. */
        static final float MAX_SCALE = 4f;
        static final float MIN_FRAME = 0.001f;
        static final float MAX_FRAME = 0.1f;

        private final Matrix4f previous = new Matrix4f();
        private final Matrix4f inverse = new Matrix4f();
        private boolean hasCamera;
        private double lastX;
        private double lastY;
        private double lastZ;
        private long lastNanos;

        void reset() {
            hasCamera = false;
            lastNanos = 0L;
        }

        /**
         * Records this frame's camera. Returns the smear scale for the shader, writing the
         * reprojection into {@code out}, or 0 when nothing is to be drawn this frame (the first
         * frame after a reset, or a teleport).
         */
        float step(Matrix4f current, double x, double y, double z, long nanos, float strength, Matrix4f out) {
            float seconds = lastNanos == 0L ? 0f : Math.clamp((nanos - lastNanos) / 1.0e9f, MIN_FRAME, MAX_FRAME);
            lastNanos = nanos;
            boolean had = hasCamera;
            double fromX = lastX;
            double fromY = lastY;
            double fromZ = lastZ;
            hasCamera = true;
            lastX = x;
            lastY = y;
            lastZ = z;
            if (!had || seconds <= 0f) {
                previous.set(current);
                return 0f;
            }
            float dx = (float) (x - fromX);
            float dy = (float) (y - fromY);
            float dz = (float) (z - fromZ);
            if (dx * dx + dy * dy + dz * dz > JUMP_SQUARED) {
                previous.set(current);
                return 0f;
            }
            // previous frame's projection, moved by the camera's step, after undoing this frame's.
            current.invert(inverse);
            out.set(previous).translate(dx, dy, dz).mul(inverse);
            previous.set(current);
            return Math.min(strength / 100f * REFERENCE_FRAME / seconds, MAX_SCALE);
        }
    }
}
