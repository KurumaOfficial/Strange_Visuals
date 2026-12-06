package dev.kuruma.render;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.platform.DestFactor;
import com.mojang.blaze3d.platform.SourceFactor;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.EnumMap;
import java.util.Map;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;

/**
 * Draws the sixth style's effects built from custom triangles with their own shaders (ADR-0240 and
 * after): the kill effects that stand a copy of the dead model in the world (burning, freezing, a
 * black hole), the lotus jump flower, the trail's echo and the totem pop's wings and soul. The triangles are uploaded with their
 * extra attributes (pivots, random numbers, tints, normals, face coordinates); the vertex shader moves
 * them from the effect's progress, the fragment shader paints them. Parameters travel in one uniform
 * block per shader, laid out by it. Depth-tested against the world, translucent. Render thread.
 */
public final class ModelForms {

    /** The vertex layouts, made before the shaders that use them. */
    private static final class Formats {
        // The registration lives here, not in ModelForms: the enum Shader needs these formats while it
        // initialises, and ModelForms builds an EnumMap of Shader in its own initialiser, so a call back into
        // ModelForms from here read an enum that was still half made (a crash on first use in the game).
        private static VertexFormatElement element(int id, int count) {
            return VertexFormatElement.register(id, 0, VertexFormatElement.Type.FLOAT,
                VertexFormatElement.Usage.GENERIC, count);
        }

        static final VertexFormatElement PIVOT = element(20, 3);
        static final VertexFormatElement AUX = element(21, 4);
        static final VertexFormatElement EDGE = element(22, 3);
        static final VertexFormatElement TINT = element(23, 3);
        static final VertexFormatElement NORMAL = element(24, 3);
        static final VertexFormatElement FACE = element(25, 2);
        static final VertexFormatElement FACE4 = element(26, 4);
        static final VertexFormatElement MAT = element(27, 4);
        static final VertexFormatElement LOOK = element(28, 4);
        static final VertexFormatElement HULL = element(29, 3);
        static final VertexFormatElement LOCAL = element(30, 3);
        /** Position, uv, pivot, aux, edge, tint: the kill effects. */
        static final VertexFormat KILL = VertexFormat.builder()
            .add("Position", VertexFormatElement.POSITION)
            .add("UV0", VertexFormatElement.UV0)
            .add("Pivot", PIVOT)
            .add("Aux", AUX)
            .add("Edge", EDGE)
            .add("Tint", TINT)
            .build();
        /** Position, normal, face, material, look, hull, local: the prison's model (ADR-0270). */
        static final VertexFormat PRISON = VertexFormat.builder()
            .add("Position", VertexFormatElement.POSITION)
            .add("Normal", NORMAL)
            .add("Face", FACE4)
            .add("Mat", MAT)
            .add("Look", LOOK)
            .add("Hull", HULL)
            .add("Local", LOCAL)
            .build();
        /** Position, normal, material, local: the drone and its fragments (ADR-0271). */
        static final VertexFormat DRONE = VertexFormat.builder()
            .add("Position", VertexFormatElement.POSITION)
            .add("Normal", NORMAL)
            .add("Mat", MAT)
            .add("Local", LOCAL)
            .build();
        /** Position, uv, normal: the lotus. */
        static final VertexFormat LOTUS = VertexFormat.builder()
            .add("Position", VertexFormatElement.POSITION)
            .add("UV0", VertexFormatElement.UV0)
            .add("Normal", NORMAL)
            .build();
        /** Position, uv: the target scanner. */
        static final VertexFormat SKIN = VertexFormat.builder()
            .add("Position", VertexFormatElement.POSITION)
            .add("UV0", VertexFormatElement.UV0)
            .build();
        /** Position, uv, coordinate inside the face: the echo. */
        static final VertexFormat ECHO = VertexFormat.builder()
            .add("Position", VertexFormatElement.POSITION)
            .add("UV0", VertexFormatElement.UV0)
            .add("FaceUV", FACE)
            .build();

        private Formats() {
        }
    }

    /** The shaders: files {@code style6_<file>}, their uniform block and their vertex layout. */
    public enum Shader {
        SINGULARITY("kill_singularity", "KillFormParams", Formats.KILL, true),
        FREEZE("kill_freeze", "KillFormParams", Formats.KILL, true),
        BURN("kill_burn", "KillFormParams", Formats.KILL, true),
        LOTUS("jump_lotus", "LotusParams", Formats.LOTUS, false),
        ECHO("trail_echo", "EchoParams", Formats.ECHO, true),
        SCANNER("target_scanner", "ScannerParams", Formats.SKIN, true),
        PHOENIX("totem_phoenix", "TotemParams", Formats.KILL, false),
        SOUL("totem_soul", "TotemParams", Formats.KILL, true),
        CHAINS("totem_chains", "TotemParams", Formats.KILL, false),
        GLITCH("totem_glitch", "TotemParams", Formats.KILL, true),
        JOKER("totem_joker", "TotemParams", Formats.KILL, true),
        /** The prison's gate, cube, ribbons and spikes; the ground pass is the same files built for position and uv. */
        PRISON("kill_prison", "PrisonParams", Formats.PRISON, false),
        PRISON_GROUND("kill_prison", "PrisonParams", Formats.SKIN, false, "GROUND_FORMAT"),
        /** The drone and its fragments; the ground pass is the same files built for position and uv. */
        SHAHED("kill_shahed", "ShahedParams", Formats.DRONE, false),
        SHAHED_GROUND("kill_shahed", "ShahedParams", Formats.SKIN, false, "GROUND_FORMAT");

        final String file;
        final String block;
        final VertexFormat format;
        final boolean sampler;
        final String define;

        Shader(String file, String block, VertexFormat format, boolean sampler) {
            this(file, block, format, sampler, null);
        }

        Shader(String file, String block, VertexFormat format, boolean sampler, String define) {
            this.file = file;
            this.block = block;
            this.format = format;
            this.sampler = sampler;
            this.define = define;
        }

        /** Bytes of one vertex. */
        public int stride() {
            return format.getVertexSize();
        }
    }

    /**
     * How a draw writes: the body writes depth, the glows do not; flames blend premultiplied; the outline
     * pass culls front faces, so that a hull drawn with reversed triangles shows only its far side.
     */
    public enum Pass { SOLID, GLOW, PREMULTIPLIED, OUTLINE }

    private static final Vector4f WHITE = new Vector4f(1.0f, 1.0f, 1.0f, 1.0f);
    private static final Vector3f NO_OFFSET = new Vector3f();
    private static final Matrix4f IDENTITY = new Matrix4f();
    private static final Map<Shader, RenderPipeline[]> PIPELINES = new EnumMap<>(Shader.class);
    private static GpuBuffer params;
    private static int paramsSize;

    private ModelForms() {
    }

    /** A native-order buffer for {@code vertices} vertices of {@code shader}. */
    public static ByteBuffer allocate(Shader shader, int vertices) {
        return ByteBuffer.allocateDirect(vertices * shader.stride()).order(ByteOrder.nativeOrder());
    }

    private static ByteBuffer vertexScratch;
    private static ByteBuffer uniformScratch;

    /**
     * A cleared native-order buffer for {@code vertices} vertices of {@code shader}, for a draw of this frame only
     * ({@link #drawOnce}): the same memory every call, grown when a draw needs more, so a frame makes no direct
     * allocation (ADR-0319). It is valid until the next call of this method: write it, hand it to {@code drawOnce},
     * and only then ask again. Render thread only.
     */
    public static ByteBuffer scratchVertices(Shader shader, int vertices) {
        vertexScratch = scratch(vertexScratch, vertices * shader.stride());
        return vertexScratch;
    }

    /**
     * A cleared native-order buffer of at least {@code bytes} for one std140 block, the same memory every call
     * (ADR-0319); {@code Std140Builder.intoBuffer} writes it from the start. It is zeroed as a fresh buffer is, so
     * the padding between members holds what it always held. The draw reads it at once, so it is valid until the
     * next call of this method. Render thread only.
     */
    public static ByteBuffer scratchUniforms(int bytes) {
        ByteBuffer block = scratch(uniformScratch, bytes);
        uniformScratch = block;
        int at = 0;
        for (; at + Long.BYTES <= bytes; at += Long.BYTES) {
            block.putLong(at, 0L);
        }
        for (; at < bytes; at++) {
            block.put(at, (byte) 0);
        }
        return block;
    }

    /** {@code held} cleared with its limit at {@code bytes}, as a fresh buffer of that size would be; or a larger one. */
    private static ByteBuffer scratch(ByteBuffer held, int bytes) {
        if (held == null || held.capacity() < bytes) {
            held = ByteBuffer.allocateDirect(Math.max(bytes, 512)).order(ByteOrder.nativeOrder());
        }
        return held.clear().limit(bytes);
    }

    /** Appends one vertex of a kill effect's layout. */
    public static void put(ByteBuffer buffer, float x, float y, float z, float u, float v, float pivotX, float pivotY,
                           float pivotZ, float aux0, float aux1, float aux2, float aux3, float edge0, float edge1,
                           float edge2, float red, float green, float blue) {
        buffer.putFloat(x).putFloat(y).putFloat(z).putFloat(u).putFloat(v)
            .putFloat(pivotX).putFloat(pivotY).putFloat(pivotZ)
            .putFloat(aux0).putFloat(aux1).putFloat(aux2).putFloat(aux3)
            .putFloat(edge0).putFloat(edge1).putFloat(edge2)
            .putFloat(red).putFloat(green).putFloat(blue);
    }

    /** Floats in one vertex of the prison's layout. */
    public static final int PRISON_FLOATS = 3 + 3 + 4 + 4 + 4 + 3 + 3;
    /** Floats in one vertex of the drone's layout. */
    public static final int DRONE_FLOATS = 3 + 3 + 4 + 3;
    /** Floats in one vertex of the ground layout. */
    public static final int GROUND_FLOATS = 5;

    /** A copy of triangles of {@code floats} floats per vertex with each triangle's winding reversed. */
    public static float[] reversed(float[] vertices, int floats) {
        float[] out = vertices.clone();
        int triangles = vertices.length / floats / 3;
        for (int t = 0; t < triangles; t++) {
            int b = t * 3 * floats;
            System.arraycopy(vertices, b + floats, out, b + 2 * floats, floats);
            System.arraycopy(vertices, b + 2 * floats, out, b + floats, floats);
        }
        return out;
    }

    /** {@code floats} written into a new native buffer of {@code shader}'s layout, not yet flipped. */
    public static ByteBuffer pack(Shader shader, float[] floats, int count) {
        ByteBuffer buffer = allocate(shader, count);
        for (int i = 0; i < count * (shader.stride() / 4); i++) {
            buffer.putFloat(floats[i]);
        }
        return buffer;
    }

    /**
     * The first {@code count} vertices of {@code floats} written into {@link #scratchVertices} for a draw made at once
     * ({@link #drawOnce}), with the bytes {@link #pack} would give: the same memory every call and one bulk copy, so a
     * frame that rebuilds its model makes no direct buffer and no array (ADR-0323). {@code floats} may be longer than
     * {@code count} vertices. Valid until the next call of {@link #scratchVertices}; render thread only.
     */
    public static ByteBuffer packScratch(Shader shader, float[] floats, int count) {
        int per = shader.stride() / 4;
        ByteBuffer buffer = scratchVertices(shader, count);
        buffer.asFloatBuffer().put(floats, 0, count * per);
        buffer.position(count * shader.stride());
        return buffer;
    }

    /**
     * As {@link #packScratch}, with the winding of each whole triangle reversed (its second and third vertex swapped),
     * the bytes {@code pack(shader, reversed(floats, per), count)} give, without the copy of the array.
     */
    public static ByteBuffer packScratchReversed(Shader shader, float[] floats, int count) {
        int per = shader.stride() / 4;
        ByteBuffer buffer = scratchVertices(shader, count);
        java.nio.FloatBuffer out = buffer.asFloatBuffer();
        int triangles = count / 3;
        for (int t = 0; t < triangles; t++) {
            int at = t * 3 * per;
            out.put(floats, at, per).put(floats, at + 2 * per, per).put(floats, at + per, per);
        }
        int done = triangles * 3;
        out.put(floats, done * per, (count - done) * per);
        buffer.position(count * shader.stride());
        return buffer;
    }

    /** Vertices kept on the graphics card between frames. */
    public static final class Mesh implements AutoCloseable {

        private final GpuBuffer buffer;
        private final int count;

        private Mesh(GpuBuffer buffer, int count) {
            this.buffer = buffer;
            this.count = count;
        }

        /** The number of vertices. */
        public int count() {
            return count;
        }

        @Override
        public void close() {
            buffer.close();
        }
    }

    /** Uploads {@code count} vertices written to {@code vertices}, which is flipped here. */
    public static Mesh upload(ByteBuffer vertices, int count) {
        vertices.flip();
        GpuBuffer buffer = RenderSystem.getDevice().createBuffer(() -> "kuruma kill form", GpuBuffer.USAGE_VERTEX, vertices);
        return new Mesh(buffer, count);
    }

    private static RenderPipeline pipeline(Shader shader, Pass pass) {
        RenderPipeline[] row = PIPELINES.computeIfAbsent(shader, key -> new RenderPipeline[Pass.values().length]);
        if (row[pass.ordinal()] == null) {
            row[pass.ordinal()] = build(shader, pass);
        }
        return row[pass.ordinal()];
    }

    /**
     * Has the graphics device compile {@code shader} for {@code pass} now, so its first draw does not stop the frame to do
     * it (ADR-0493). The device keeps what it compiled until a resource reload; asking again is a lookup.
     */
    public static void precompile(Shader shader, Pass pass) {
        RenderSystem.getDevice().precompilePipeline(pipeline(shader, pass));
    }

    private static RenderPipeline build(Shader shader, Pass pass) {
        RenderPipeline.Builder builder = RenderPipeline.builder()
            .withLocation(GuiPipelines.id("pipeline/style6_" + shader.name().toLowerCase() + "_" + pass.name().toLowerCase()))
            .withVertexShader(GuiPipelines.id("core/style6_" + shader.file))
            .withFragmentShader(GuiPipelines.id("core/style6_" + shader.file))
            .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
            .withUniform("Projection", UniformType.UNIFORM_BUFFER)
            .withUniform(shader.block, UniformType.UNIFORM_BUFFER)
            .withBlend(pass == Pass.PREMULTIPLIED
                ? new BlendFunction(SourceFactor.ONE, DestFactor.ONE_MINUS_SRC_ALPHA) : BlendFunction.TRANSLUCENT)
            .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
            .withDepthWrite(pass == Pass.SOLID)
            .withCull(pass == Pass.OUTLINE)
            .withVertexFormat(shader.format, VertexFormat.Mode.TRIANGLES);
        if (shader.define != null) {
            builder.withShaderDefine(shader.define);
        }
        if (shader.sampler) {
            builder.withSampler("Sampler0");
        }
        return builder.build();
    }

    /**
     * Draws a range of a kept mesh now onto the main target.
     *
     * @param uniforms the shader's {@code KillFormParams} block, std140, flipped or not
     */
    public static void draw(Shader shader, Pass pass, Mesh mesh, int first, int count, Identifier skin,
                            ByteBuffer uniforms) {
        draw(shader, pass, mesh.buffer, first, count, skin, uniforms);
    }

    /** Draws vertices written to {@code vertices} for this frame only. */
    public static void drawOnce(Shader shader, Pass pass, ByteBuffer vertices, int count, Identifier skin,
                                ByteBuffer uniforms) {
        vertices.flip();
        GpuBuffer buffer = shader.format.uploadImmediateVertexBuffer(vertices);
        draw(shader, pass, buffer, 0, count, skin, uniforms);
    }

    private static void draw(Shader shader, Pass pass, GpuBuffer vertices, int first, int count, Identifier skin,
                             ByteBuffer uniforms) {
        if (count <= 0) {
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        RenderTarget main = minecraft.getMainRenderTarget();
        GpuTextureView color = RenderSystem.outputColorTextureOverride != null
            ? RenderSystem.outputColorTextureOverride : main.getColorTextureView();
        GpuTextureView depth = RenderSystem.outputDepthTextureOverride != null
            ? RenderSystem.outputDepthTextureOverride : main.getDepthTextureView();
        if (color == null || depth == null) {
            return;
        }
        GpuTextureView texture = shader.sampler ? minecraft.getTextureManager().getTexture(skin).getTextureView() : null;
        uniforms.rewind();
        int size = uniforms.remaining();
        CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
        if (params == null || paramsSize < size) {
            if (params != null) {
                params.close();
            }
            paramsSize = Math.max(size, 512);
            params = RenderSystem.getDevice().createBuffer(() -> "kuruma kill form uniforms",
                GpuBuffer.USAGE_UNIFORM | GpuBuffer.USAGE_COPY_DST, paramsSize);
        }
        GpuBufferSlice slice = params.slice(0, size);
        encoder.writeToBuffer(slice, uniforms);
        GpuBufferSlice transforms = RenderSystem.getDynamicUniforms()
            .writeTransform(RenderSystem.getModelViewMatrix(), WHITE, NO_OFFSET, IDENTITY);
        try (RenderPass renderPass = encoder.createRenderPass(() -> "kuruma kill form", color, OptionalInt.empty(),
            depth, OptionalDouble.empty())) {
            renderPass.setPipeline(pipeline(shader, pass));
            RenderSystem.bindDefaultUniforms(renderPass);
            renderPass.setUniform("DynamicTransforms", transforms);
            renderPass.setUniform(shader.block, slice);
            if (texture != null) {
                renderPass.bindTexture("Sampler0", texture, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
            }
            renderPass.setVertexBuffer(0, vertices);
            renderPass.draw(first, count);
        }
    }
}
