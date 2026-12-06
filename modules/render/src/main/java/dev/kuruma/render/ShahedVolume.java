package dev.kuruma.render;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.platform.DestFactor;
import com.mojang.blaze3d.platform.SourceFactor;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import dev.kuruma.render.frame.FrameScratch;
import dev.kuruma.render.frame.NoiseAtlas;
import dev.kuruma.render.frame.Surface;
import java.nio.ByteBuffer;
import java.util.OptionalInt;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

/**
 * The volumetric blast of the drone scene (ADR-0374, ADR-0376): a ray march through dust, fuel fire, thrown soil and a
 * smoke column, run at reduced resolution into a scratch texture and brought onto the main target by a depth-aware
 * upsample, premultiplied. It runs in the late stage of the frame, where the main target's depth is still the world's, so
 * it reads that depth directly and needs no copy of it. Only the part of the screen the blast's bounds can reach is
 * drawn (both passes are scissored to it), and the whole pass is nothing but a return when the blast is off screen.
 * Render thread only.
 */
public final class ShahedVolume implements AutoCloseable {

    /** How many times the volume is smaller than the screen in each direction. */
    public static final int SCALE = 2;
    /** Size of the {@code ShahedFire} block, std140. */
    public static final int FIRE_BYTES = 416;
    /** Size of the {@code ShahedUp} block, std140. */
    public static final int UP_BYTES = 80;
    /** Pixels added around the bounds' screen rectangle, at full resolution (the upsample reads a texel beyond). */
    static final int MARGIN = 6;

    /** What the scene tells the shader, in the scene's own axes (the origin is the point on the ground under the target). */
    public static final class Params {
        /** The camera in the scene's axes. */
        public float cameraX;
        public float cameraY;
        public float cameraZ;
        /** Seconds after the blast. */
        public float tau;
        public float seed;
        /** Sky light at the place: 1 in day, less at night. */
        public float ambient;
        /** Unit vector to the sun (or the moon). */
        public float lightX;
        public float lightY;
        public float lightZ;
        /** Smoke drift, horizontal. */
        public float windX;
        public float windZ;
        /** The sphere that holds dome, puff, jets and smoke. */
        public float boundX;
        public float boundY;
        public float boundZ;
        public float boundR;
        /** The cylinder of the dust wave: centre x, z, radius, height. */
        public float surgeCx;
        public float surgeCz;
        public float surgeR;
        public float surgeH;
        /** The ground under the blast. */
        public float craterX;
        public float craterY;
        public float craterZ;
        public float domeX;
        public float domeY;
        public float domeZ;
        public float domeR;
        public float domeDensity;
        public float domeFire;
        public float domeFlash;
        public float puffX;
        public float puffY;
        public float puffZ;
        public float puffR;
        public float puffDensity;
        public float puffFire;
        /** The wave: front radius, height, density, width of the front. */
        public float surgeFront;
        public float surgeHeight;
        public float surgeDensity;
        public float surgeWidth;
        /** Eight jet tips: x, y, z and a thickness factor each. */
        public final float[] jet = new float[32];
        public float jetRoot;
        public float jetEnd;
        public float jetDensity;
        public float column;
        public float erode;

        /** Whether anything of the blast is left to draw. */
        public boolean visible() {
            return domeDensity > 0.0f || puffDensity > 0.0f || surgeDensity > 0.0f || jetDensity > 0.0f || column > 0.0f;
        }
    }

    private static final String FIRE_BLOCK = "ShahedFire";
    private static final String UP_BLOCK = "ShahedUp";
    private static final RenderPipeline FIRE = RenderPipeline.builder()
        .withLocation(GuiPipelines.id("pipeline/style6_kill_shahed_fire"))
        .withVertexShader("core/screenquad")
        .withFragmentShader(GuiPipelines.id("core/style6_kill_shahed_fire"))
        .withSampler("SceneDepth")
        .withSampler("NoiseAtlas")
        .withUniform(FIRE_BLOCK, UniformType.UNIFORM_BUFFER)
        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
        .withDepthWrite(false)
        .withCull(false)
        .withoutBlend()
        .withVertexFormat(DefaultVertexFormat.EMPTY, VertexFormat.Mode.TRIANGLES)
        .build();
    private static final RenderPipeline UP = RenderPipeline.builder()
        .withLocation(GuiPipelines.id("pipeline/style6_kill_shahed_up"))
        .withVertexShader("core/screenquad")
        .withFragmentShader(GuiPipelines.id("core/style6_kill_shahed_up"))
        .withSampler("Volume")
        .withSampler("SceneDepth")
        .withUniform(UP_BLOCK, UniformType.UNIFORM_BUFFER)
        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
        .withDepthWrite(false)
        .withCull(false)
        .withColorWrite(true, false)
        .withBlend(new BlendFunction(SourceFactor.ONE, DestFactor.ONE_MINUS_SRC_ALPHA))
        .withVertexFormat(DefaultVertexFormat.EMPTY, VertexFormat.Mode.TRIANGLES)
        .build();

    /**
     * Has the graphics device compile both passes now, ahead of the first blast (ADR-0493): compiled at the blast, the
     * march's long shader stopped the frame at the very moment of the hit. Asking again is a lookup until a resource reload.
     */
    public static void precompile() {
        GpuDevice device = RenderSystem.getDevice();
        device.precompilePipeline(FIRE);
        device.precompilePipeline(UP);
    }

    private final Matrix4f inverse = new Matrix4f();
    private final Vector4f corner = new Vector4f();
    private final int[] rect = new int[4];
    private GpuBuffer fireBlock;
    private GpuBuffer upBlock;

    /**
     * Draws the blast over the main target.
     *
     * @param viewProjection this frame's camera-relative projection times view
     * @param originX where the scene's origin is relative to the camera, in blocks
     * @return whether anything was drawn (false: nothing of it on screen, or the noise atlas is not ready yet)
     */
    public boolean draw(RenderTarget target, Matrix4f viewProjection, float originX, float originY, float originZ,
                        Params params) {
        GpuTextureView color = target.getColorTextureView();
        GpuTextureView depth = target.getDepthTextureView();
        int width = target.width;
        int height = target.height;
        if (color == null || depth == null || width <= 0 || height <= 0 || !params.visible()) {
            return false;
        }
        GpuTextureView noise = NoiseAtlas.view();
        if (noise == null || !screenRect(viewProjection, originX, originY, originZ, params, width, height, rect)) {
            return false;
        }
        int lowWidth = (width + SCALE - 1) / SCALE;
        int lowHeight = (height + SCALE - 1) / SCALE;
        GpuDevice device = RenderSystem.getDevice();
        CommandEncoder encoder = device.createCommandEncoder();
        if (fireBlock == null) {
            fireBlock = device.createBuffer(() -> "kuruma shahed fire block", GpuBuffer.USAGE_UNIFORM | GpuBuffer.USAGE_COPY_DST,
                FIRE_BYTES);
            upBlock = device.createBuffer(() -> "kuruma shahed up block", GpuBuffer.USAGE_UNIFORM | GpuBuffer.USAGE_COPY_DST,
                UP_BYTES);
        }
        viewProjection.invert(inverse);
        try (MemoryStack stack = MemoryStack.stackPush()) {
            ByteBuffer data = stack.malloc(FIRE_BYTES);
            writeFire(data, params, inverse, SCALE);
            encoder.writeToBuffer(fireBlock.slice(), data);
            ByteBuffer up = stack.malloc(UP_BYTES);
            writeUp(up, inverse, SCALE);
            encoder.writeToBuffer(upBlock.slice(), up);
        }
        Surface volume = FrameScratch.take(lowWidth, lowHeight, TextureFormat.RGBA8);
        try {
            var samplers = RenderSystem.getSamplerCache();
            int x0 = rect[0];
            int y0 = rect[1];
            int x1 = rect[2];
            int y1 = rect[3];
            try (RenderPass pass = encoder.createRenderPass(() -> "kuruma shahed volume", volume.view(), OptionalInt.of(0))) {
                pass.setPipeline(FIRE);
                pass.enableScissor(x0 / SCALE, y0 / SCALE, (x1 + SCALE - 1) / SCALE - x0 / SCALE,
                    (y1 + SCALE - 1) / SCALE - y0 / SCALE);
                pass.bindTexture("SceneDepth", depth, samplers.getClampToEdge(FilterMode.NEAREST));
                pass.bindTexture("NoiseAtlas", noise, NoiseAtlas.sampler());
                pass.setUniform(FIRE_BLOCK, fireBlock);
                pass.draw(0, 3);
            }
            try (RenderPass pass = encoder.createRenderPass(() -> "kuruma shahed up", color, OptionalInt.empty())) {
                pass.setPipeline(UP);
                pass.enableScissor(x0, y0, x1 - x0, y1 - y0);
                pass.bindTexture("Volume", volume.view(), samplers.getClampToEdge(FilterMode.NEAREST));
                pass.bindTexture("SceneDepth", depth, samplers.getClampToEdge(FilterMode.NEAREST));
                pass.setUniform(UP_BLOCK, upBlock);
                pass.draw(0, 3);
            }
        } finally {
            FrameScratch.give(volume);
        }
        return true;
    }

    /**
     * The pixel rectangle (x0, y0, x1, y1; origin at the lower left, as the scissor wants it) that the blast's bounds can
     * cover on a screen of {@code width} x {@code height}, with a margin; false when they are wholly outside the view.
     * A box with a corner at or behind the camera's plane covers the whole screen.
     */
    boolean screenRect(Matrix4f viewProjection, float originX, float originY, float originZ, Params p, int width, int height,
                       int[] out) {
        float[] box = BOX;
        box[0] = p.boundX - p.boundR;
        box[1] = p.boundY - p.boundR;
        box[2] = p.boundZ - p.boundR;
        box[3] = p.boundX + p.boundR;
        box[4] = p.boundY + p.boundR;
        box[5] = p.boundZ + p.boundR;
        float minX = Float.MAX_VALUE;
        float minY = Float.MAX_VALUE;
        float maxX = -Float.MAX_VALUE;
        float maxY = -Float.MAX_VALUE;
        boolean seen = project(viewProjection, originX, originY, originZ, box, EXTENT);
        if (seen) {
            minX = EXTENT[0];
            minY = EXTENT[1];
            maxX = EXTENT[2];
            maxY = EXTENT[3];
        }
        if (p.surgeDensity > 0.0f) {
            box[0] = p.surgeCx - p.surgeR;
            box[1] = p.craterY - 0.1f;
            box[2] = p.surgeCz - p.surgeR;
            box[3] = p.surgeCx + p.surgeR;
            box[4] = p.craterY + p.surgeH;
            box[5] = p.surgeCz + p.surgeR;
            if (project(viewProjection, originX, originY, originZ, box, EXTENT)) {
                seen = true;
                minX = Math.min(minX, EXTENT[0]);
                minY = Math.min(minY, EXTENT[1]);
                maxX = Math.max(maxX, EXTENT[2]);
                maxY = Math.max(maxY, EXTENT[3]);
            }
        }
        if (!seen) {
            return false;
        }
        out[0] = clampPixel((int) Math.floor((minX * 0.5f + 0.5f) * width) - MARGIN, width);
        out[1] = clampPixel((int) Math.floor((minY * 0.5f + 0.5f) * height) - MARGIN, height);
        out[2] = clampPixel((int) Math.ceil((maxX * 0.5f + 0.5f) * width) + MARGIN, width);
        out[3] = clampPixel((int) Math.ceil((maxY * 0.5f + 0.5f) * height) + MARGIN, height);
        return out[2] > out[0] && out[3] > out[1];
    }

    private static final float[] BOX = new float[6];
    private static final float[] EXTENT = new float[4];

    private static int clampPixel(int value, int size) {
        return Math.max(0, Math.min(size, value));
    }

    /**
     * The extent in NDC (minX, minY, maxX, maxY) of an axis-aligned box given in the scene's axes, or false when the box
     * is wholly outside the view. A corner at or behind the camera makes the extent the whole screen.
     */
    private boolean project(Matrix4f m, float ox, float oy, float oz, float[] box, float[] extent) {
        int outside = 0x3F;
        boolean behind = false;
        float minX = Float.MAX_VALUE;
        float minY = Float.MAX_VALUE;
        float maxX = -Float.MAX_VALUE;
        float maxY = -Float.MAX_VALUE;
        for (int i = 0; i < 8; i++) {
            float x = ox + ((i & 1) == 0 ? box[0] : box[3]);
            float y = oy + ((i & 2) == 0 ? box[1] : box[4]);
            float z = oz + ((i & 4) == 0 ? box[2] : box[5]);
            m.transform(x, y, z, 1.0f, corner);
            float w = corner.w;
            int code = 0;
            if (corner.x < -w) {
                code |= 1;
            }
            if (corner.x > w) {
                code |= 2;
            }
            if (corner.y < -w) {
                code |= 4;
            }
            if (corner.y > w) {
                code |= 8;
            }
            if (corner.z < -w) {
                code |= 16;
            }
            if (corner.z > w) {
                code |= 32;
            }
            outside &= code;
            if (w <= 1.0e-4f) {
                behind = true;
            } else {
                minX = Math.min(minX, corner.x / w);
                maxX = Math.max(maxX, corner.x / w);
                minY = Math.min(minY, corner.y / w);
                maxY = Math.max(maxY, corner.y / w);
            }
        }
        if (outside != 0) {
            return false;
        }
        if (behind) {
            extent[0] = -1.0f;
            extent[1] = -1.0f;
            extent[2] = 1.0f;
            extent[3] = 1.0f;
            return true;
        }
        extent[0] = Math.max(-1.0f, minX);
        extent[1] = Math.max(-1.0f, minY);
        extent[2] = Math.min(1.0f, maxX);
        extent[3] = Math.min(1.0f, maxY);
        return true;
    }

    /** Writes the {@code ShahedFire} block, std140, in the shader's member order. {@code out} is {@link #FIRE_BYTES} long. */
    public static void writeFire(ByteBuffer out, Params p, Matrix4f inverse, float scale) {
        Std140Builder.intoBuffer(out)
            .putMat4f(inverse)
            .putVec4(p.cameraX, p.cameraY, p.cameraZ, scale)
            .putVec4(p.tau, p.seed, p.ambient, 0.0f)
            .putVec4(p.lightX, p.lightY, p.lightZ, 0.0f)
            .putVec4(p.windX, 0.0f, p.windZ, 0.0f)
            .putVec4(p.boundX, p.boundY, p.boundZ, p.boundR)
            .putVec4(p.surgeCx, p.surgeCz, p.surgeR, p.surgeH)
            .putVec4(p.craterX, p.craterY, p.craterZ, 0.0f)
            .putVec4(p.domeX, p.domeY, p.domeZ, p.domeR)
            .putVec4(p.domeDensity, p.domeFire, p.domeFlash, 0.0f)
            .putVec4(p.puffX, p.puffY, p.puffZ, p.puffR)
            .putVec4(p.puffDensity, p.puffFire, 0.0f, 0.0f)
            .putVec4(p.surgeFront, p.surgeHeight, p.surgeDensity, p.surgeWidth);
        for (int i = 0; i < 8; i++) {
            out.putFloat(256 + i * 16, p.jet[i * 4]).putFloat(260 + i * 16, p.jet[i * 4 + 1])
                .putFloat(264 + i * 16, p.jet[i * 4 + 2]).putFloat(268 + i * 16, p.jet[i * 4 + 3]);
        }
        out.putFloat(384, p.jetRoot).putFloat(388, p.jetEnd).putFloat(392, p.jetDensity).putFloat(396, p.column)
            .putFloat(400, p.erode).putFloat(404, 0.0f).putFloat(408, 0.0f).putFloat(412, 0.0f);
        out.position(0).limit(FIRE_BYTES);
    }

    /** Writes the {@code ShahedUp} block. */
    public static void writeUp(ByteBuffer out, Matrix4f inverse, float scale) {
        Std140Builder.intoBuffer(out).putMat4f(inverse).putVec4(scale, 0.0f, 0.0f, 0.0f);
        out.position(0).limit(UP_BYTES);
    }

    @Override
    public void close() {
        if (fireBlock != null) {
            fireBlock.close();
            upBlock.close();
            fireBlock = null;
            upBlock = null;
        }
    }
}
