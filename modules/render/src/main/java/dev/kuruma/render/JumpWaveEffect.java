package dev.kuruma.render;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.OptionalInt;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryStack;

/**
 * The sixth style's jump shockwave (ADR-0125): up to eight rings run out over the ground from
 * where the player jumped, bending the finished world image - each pixel is pushed up or down along
 * the ring's wave, with a slight colour split and a cool flash on the crest. The world's own colour
 * and depth are read right before the first-person hand is drawn; the sky is left alone.
 */
public final class JumpWaveEffect {

    static final int WAVES = 8;
    private static final int UNIFORM_SIZE = 64 * 2 + 16 + 16 * WAVES * 2;

    private static final RenderPipeline WAVE = RenderPipeline.builder()
        .withLocation(GuiPipelines.id("pipeline/world_jump_wave"))
        .withVertexShader("core/screenquad")
        .withFragmentShader(GuiPipelines.id("core/world_jump_wave"))
        .withSampler("InSampler")
        .withSampler("DepthSampler")
        .withUniform("Wave", UniformType.UNIFORM_BUFFER)
        .withDepthWrite(false)
        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
        .withCull(false)
        .withVertexFormat(DefaultVertexFormat.EMPTY, VertexFormat.Mode.TRIANGLES)
        .build();

    private record Wave(Vec3 at, long born, float amplitude) {
    }

    private static final Deque<Wave> RUNNING = new ArrayDeque<>();
    private static final Matrix4f VIEW_PROJECTION = new Matrix4f();
    private static final Matrix4f INVERSE = new Matrix4f();
    private static float lifetime = 1.4f;
    private static float radius = 24.0f;
    private static float thickness = 2.5f;
    private static float speed = 18.0f;
    private static TextureTarget copy;
    private static GpuBuffer uniform;

    private JumpWaveEffect() {
    }

    /** The waves' shape: seconds they last, blocks they reach, their width and their speed in blocks a second. */
    public static synchronized void shape(float seconds, float reach, float width, float blocksPerSecond) {
        lifetime = seconds;
        radius = reach;
        thickness = width;
        speed = blocksPerSecond;
    }

    /** A new wave from {@code at} of {@code amplitude}; the oldest of more than eight goes. */
    public static synchronized void add(Vec3 at, float amplitude) {
        RUNNING.addLast(new Wave(at, System.nanoTime(), amplitude));
        while (RUNNING.size() > WAVES) {
            RUNNING.removeFirst();
        }
    }

    public static synchronized void clear() {
        RUNNING.clear();
    }

    /** How long a wave is kept, in seconds: past its life and the time its ring takes to cross the reach. */
    static float kept(float seconds, float reach, float blocksPerSecond) {
        return seconds * 1.6f + reach / Math.max(blocksPerSecond, 0.1f) * 1.4f;
    }

    /** Keeps the world's matrices for this frame. */
    public static void matrices(Matrix4f view, Matrix4f projection) {
        VIEW_PROJECTION.set(projection).mul(view);
    }

    /** Bends the main frame by the running waves. Render thread, before the first-person hand. */
    public static void apply() {
        Wave[] waves = new Wave[WAVES];
        long now = System.nanoTime();
        float life;
        float reach;
        float width;
        float pace;
        synchronized (JumpWaveEffect.class) {
            if (RUNNING.isEmpty()) {
                return;
            }
            float keep = kept(lifetime, radius, speed);
            RUNNING.removeIf(wave -> (float) (now - wave.born()) / 1.0E9f > keep);
            if (RUNNING.isEmpty()) {
                return;
            }
            int index = 0;
            for (Wave wave : RUNNING) {
                waves[index++] = wave;
            }
            life = lifetime;
            reach = radius;
            width = thickness;
            pace = speed;
        }
        var main = Minecraft.getInstance().getMainRenderTarget();
        if (main.getColorTexture() == null || main.getDepthTextureView() == null) {
            return;
        }
        if (copy == null) {
            copy = new TextureTarget("kuruma jump wave copy", main.width, main.height, false);
        } else if (copy.width != main.width || copy.height != main.height) {
            copy.resize(main.width, main.height);
        }
        var device = RenderSystem.getDevice();
        CommandEncoder encoder = device.createCommandEncoder();
        encoder.copyTextureToTexture(main.getColorTexture(), copy.getColorTexture(), 0, 0, 0, 0, 0, copy.width, copy.height);
        if (uniform == null) {
            uniform = device.createBuffer(() -> "kuruma jump wave", GpuBuffer.USAGE_UNIFORM | GpuBuffer.USAGE_COPY_DST, UNIFORM_SIZE);
        }
        Vec3 eye = Minecraft.getInstance().gameRenderer.getMainCamera().position();
        INVERSE.set(VIEW_PROJECTION).invert();
        try (MemoryStack stack = MemoryStack.stackPush()) {
            Std140Builder data = Std140Builder.onStack(stack, UNIFORM_SIZE).putMat4f(INVERSE).putMat4f(VIEW_PROJECTION)
                .putVec4(life, reach, width, pace);
            for (Wave wave : waves) {
                if (wave == null) {
                    data.putVec4(0, 0, 0, 0);
                } else {
                    data.putVec4((float) (wave.at().x - eye.x), (float) (wave.at().y - eye.y), (float) (wave.at().z - eye.z),
                        (float) (now - wave.born()) / 1.0E9f);
                }
            }
            for (Wave wave : waves) {
                data.putVec4(wave == null ? 0.0f : wave.amplitude(), 0, 0, 0);
            }
            encoder.writeToBuffer(uniform.slice(), data.get());
        }
        try (RenderPass pass = encoder.createRenderPass(() -> "kuruma jump wave", main.getColorTextureView(), OptionalInt.empty())) {
            pass.setPipeline(WAVE);
            pass.setUniform("Wave", uniform);
            pass.bindTexture("InSampler", copy.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
            pass.bindTexture("DepthSampler", main.getDepthTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
            pass.draw(0, 3);
        }
    }
}
