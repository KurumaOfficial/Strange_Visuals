package kotakbaz.rain.render.mesh;

import kotakbaz.rain.render.buffer.GlBuffer;

import java.util.concurrent.atomic.AtomicReference;

public record VertexFormatCache(
        int glId, MeshVertexFormat vertexFormat, AtomicReference<GlBuffer> buffer) {}
