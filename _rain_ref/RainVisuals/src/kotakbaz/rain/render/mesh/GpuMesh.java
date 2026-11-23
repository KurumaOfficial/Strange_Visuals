package kotakbaz.rain.render.mesh;

import kotakbaz.rain.render.buffer.AutoIndexBuffer;
import kotakbaz.rain.render.buffer.BufferTarget;
import kotakbaz.rain.render.buffer.BufferUsage;
import kotakbaz.rain.render.buffer.GlBuffer;

import net.minecraft.client.util.BufferAllocator;

import java.nio.ByteBuffer;
import java.util.ArrayDeque;

public class GpuMesh implements IMesh {
    private static final ArrayDeque<GlBuffer> VERTEX_BUFFER_POOL;
    private PrimitiveDrawMode drawMode;
    private final GlBuffer vertexBuffer;
    private final int indexCount;
    private final int vertexCount;
    private boolean standalone = false;
    private boolean closed = false;
    private final MeshVertexFormat vertexFormat;
    private GlBuffer indexBuffer;
    private static final int MAX_POOLED_VERTEX_BUFFERS = 16;

    public int getIndexCount() {
        return this.indexCount;
    }

    public void close() {
        if (!this.closed) {
            this.closed = true;
            returnVertexBuffer(this.vertexBuffer);
            if (this.indexBuffer != null) {
                this.indexBuffer.close();
            }
        }
    }

    public GlBuffer getVertexBuffer() {
        return this.vertexBuffer;
    }

    public GpuMesh makeStandalone() {
        if (!this.standalone) {
            this.standalone = true;
            this.recreateIndexBuffer();
        }

        return this;
    }

    public GpuMesh(
            ByteBuffer var1, MeshVertexFormat var2, int var3, int var4, PrimitiveDrawMode var5) {
        this.vertexFormat = var2;
        this.vertexCount = var3;
        this.indexCount = var4;
        this.drawMode = var5;
        this.vertexBuffer = borrowVertexBuffer(var1);
    }

    public void changeDrawMode(PrimitiveDrawMode var1) {
        this.drawMode = var1;
        if (this.standalone) {
            this.recreateIndexBuffer();
        }
    }

    public GlBuffer getIndexBuffer() {
        return this.standalone
                ? this.indexBuffer
                : this.drawMode.indexBufferGenerator().getIndexBuffer(this.indexCount, false);
    }

    public static MeshBuilder builder(PrimitiveDrawMode var0, MeshVertexFormat var1) {
        return builder(786432, var0, var1);
    }

    public static MeshBuilder builder(
            BufferAllocator var0, PrimitiveDrawMode var1, MeshVertexFormat var2, boolean var3) {
        return new MeshBuilder(var0, var1, var2, var3);
    }

    public MeshVertexFormat getVertexFormat() {
        return this.vertexFormat;
    }

    public static MeshBuilder builder(int var0, PrimitiveDrawMode var1, MeshVertexFormat var2) {
        return builder(new BufferAllocator(var0), var1, var2, true);
    }

    public static void clearVertexBufferPool() {
        GlBuffer var0;
        while ((var0 = (GlBuffer) VERTEX_BUFFER_POOL.pollLast()) != null) {
            var0.close();
        }
    }

    public PrimitiveDrawMode getDrawMode() {
        return this.drawMode;
    }

    private static void returnVertexBuffer(GlBuffer var0) {
        if (VERTEX_BUFFER_POOL.size() < 16) {
            VERTEX_BUFFER_POOL.addLast(var0);
        } else {
            var0.close();
        }
    }

    private static GlBuffer borrowVertexBuffer(ByteBuffer var0) {
        GlBuffer var1 = (GlBuffer) VERTEX_BUFFER_POOL.pollLast();
        if (var1 == null) {
            return new GlBuffer(var0, BufferUsage.STREAM_DRAW, BufferTarget.ARRAY_BUFFER);
        }

        var1.upload(var0);
        return var1;
    }

    private void recreateIndexBuffer() {
        if (this.indexBuffer != null) {
            this.indexBuffer.close();
        }

        AutoIndexBuffer var1 = this.drawMode.indexBufferGenerator();
        if (var1 != null) {
            this.indexBuffer = var1.getIndexBuffer(this.indexCount, true);
        }
    }

    public int getVertexCount() {
        return this.vertexCount;
    }

    static {
        VERTEX_BUFFER_POOL = new ArrayDeque();
    }
}
