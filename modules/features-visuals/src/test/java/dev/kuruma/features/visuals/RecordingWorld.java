package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.client.WorldRender;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.world.phys.Vec3;

/**
 * A frame's drawing state for oracle tests (ADR-0130): every buffer asked for and every vertex
 * attribute given is written to the trace, in order, with the numbers by their bits.
 */
final class RecordingWorld implements WorldRender.Context {

    private final OracleTrace trace;
    private final PoseStack pose;
    private final Vec3 camera;
    private final float partialTick;

    RecordingWorld(OracleTrace trace, PoseStack pose, Vec3 camera, float partialTick) {
        this.trace = trace;
        this.pose = pose;
        this.camera = camera;
        this.partialTick = partialTick;
    }

    /** Names for render types made by a test, which would otherwise print alike. */
    static final java.util.Map<RenderType, String> LABELS = new java.util.IdentityHashMap<>();

    /** A stand-in render type for a test, printed as {@code label}. */
    static RenderType stand(String label) {
        RenderType type = net.minecraft.client.renderer.rendertype.RenderTypes.entityTranslucent(
            net.minecraft.resources.Identifier.fromNamespaceAndPath("oracle", label));
        LABELS.put(type, label);
        return type;
    }

    static String name(RenderType type) {
        if (type == null) {
            return "null";
        }
        String label = LABELS.get(type);
        return label != null ? label : type.toString().replaceAll("@[0-9a-f]+", "");
    }

    @Override
    public PoseStack pose() {
        return pose;
    }

    @Override
    public MultiBufferSource buffers() {
        return type -> {
            trace.line("buffer", name(type));
            return new Recorder(trace);
        };
    }

    @Override
    public Vec3 camera() {
        return camera;
    }

    @Override
    public float partialTick() {
        return partialTick;
    }

    @Override
    public Frustum frustum() {
        return null;
    }

    @Override
    public void flush(RenderType type) {
        trace.line("flush", name(type));
    }

    /** A vertex consumer that writes each call down. */
    static final class Recorder implements VertexConsumer {
        private final OracleTrace trace;

        Recorder(OracleTrace trace) {
            this.trace = trace;
        }

        @Override
        public VertexConsumer addVertex(float x, float y, float z) {
            trace.line("pos", x, y, z);
            return this;
        }

        @Override
        public VertexConsumer setColor(int r, int g, int b, int a) {
            trace.line("rgba", r, g, b, a);
            return this;
        }

        @Override
        public VertexConsumer setColor(int argb) {
            trace.line("argb", Integer.toHexString(argb));
            return this;
        }

        @Override
        public VertexConsumer setUv(float u, float v) {
            trace.line("uv", u, v);
            return this;
        }

        @Override
        public VertexConsumer setUv1(int u, int v) {
            trace.line("uv1", u, v);
            return this;
        }

        @Override
        public VertexConsumer setUv2(int u, int v) {
            trace.line("uv2", u, v);
            return this;
        }

        @Override
        public VertexConsumer setNormal(float x, float y, float z) {
            trace.line("normal", x, y, z);
            return this;
        }

        @Override
        public VertexConsumer setLineWidth(float width) {
            trace.line("width", width);
            return this;
        }

        @Override
        public void addVertex(float x, float y, float z, int color, float u, float v, int overlay, int light, float nx,
                              float ny, float nz) {
            trace.line("vertex", x, y, z, Integer.toHexString(color), u, v, overlay, light, nx, ny, nz);
        }
    }
}
