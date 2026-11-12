package dev.kuruma.features.client.targetrender;

import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.util.ARGB;
import org.lwjgl.system.MemoryUtil;

import java.nio.ByteOrder;
import java.util.Objects;

/**
 * Writes ghost billboards directly into a pre-sized {@link ByteBufferBuilder}.
 *
 * <p>The ghost pipeline uses {@link DefaultVertexFormat#POSITION_TEX_COLOR}, whose layout is
 * position (three floats), packed ABGR color and UV0 (two floats). {@link com.mojang.blaze3d.vertex.BufferBuilder}
 * performs one element lookup and one reserve call per vertex for that format. This writer owns the
 * layout, reserves the whole frame's block once and emits each vertex with six native writes. The
 * resulting {@link MeshData} is built and drawn through the same {@link RenderType}, so the vertex
 * bytes, order and draw point are unchanged.</p>
 *
 * <p>Client-thread confined. The buffer is allocated lazily and reused across frames; the result of
 * each frame is closed by {@link RenderType#draw(MeshData)} which returns the buffer to its empty
 * state. Formats other than {@code POSITION_TEX_COLOR}, non-quad modes and render types that need
 * upload sorting must keep the vanilla {@code BufferBuilder} path.</p>
 */
final class GhostMeshWriter implements AutoCloseable {
    private static final int INITIAL_BUFFER_BYTES = 128 * 1024;
    private static final boolean LITTLE_ENDIAN = ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN;

    private ByteBufferBuilder buffer;
    private long base;
    private int vertexIndex;
    private int vertexCount;
    private int stride;
    private int positionOffset;
    private int colorOffset;
    private int uvOffset;
    private VertexFormat format;
    private VertexFormat.Mode mode;

    /**
     * Reserves one frame of POSITION_TEX_COLOR quads.
     *
     * @param format      render type vertex format
     * @param mode        render type primitive mode
     * @param vertexCount number of vertices that will be written
     * @return {@code true} when the fast path can be used
     */
    boolean begin(VertexFormat format, VertexFormat.Mode mode, int vertexCount) {
        Objects.requireNonNull(format, "format");
        Objects.requireNonNull(mode, "mode");
        if (!DefaultVertexFormat.POSITION_TEX_COLOR.equals(format)
            || mode != VertexFormat.Mode.QUADS
            || vertexCount <= 0) {
            return false;
        }
        int stride = format.getVertexSize();
        int positionOffset = format.getOffset(VertexFormatElement.POSITION);
        int colorOffset = format.getOffset(VertexFormatElement.COLOR);
        int uvOffset = format.getOffset(VertexFormatElement.UV0);
        if (positionOffset < 0 || colorOffset < 0 || uvOffset < 0 || stride <= 0) {
            return false;
        }
        if (buffer == null) {
            buffer = new ByteBufferBuilder(INITIAL_BUFFER_BYTES);
        }
        this.format = format;
        this.mode = mode;
        this.vertexCount = vertexCount;
        this.stride = stride;
        this.positionOffset = positionOffset;
        this.colorOffset = colorOffset;
        this.uvOffset = uvOffset;
        this.vertexIndex = 0;
        this.base = buffer.reserve(Math.multiplyExact(vertexCount, stride));
        return true;
    }

    /**
     * Writes one camera-facing quad vertex.
     *
     * @param x     camera-relative X
     * @param y     camera-relative Y
     * @param z     camera-relative Z
     * @param color ARGB color
     * @param u     atlas U
     * @param v     atlas V
     */
    void vertex(float x, float y, float z, int color, float u, float v) {
        if (vertexIndex >= vertexCount) {
            throw new IllegalStateException("Ghost vertex budget exceeded");
        }
        long address = base + (long) vertexIndex * stride;
        MemoryUtil.memPutFloat(address + positionOffset, x);
        MemoryUtil.memPutFloat(address + positionOffset + 4L, y);
        MemoryUtil.memPutFloat(address + positionOffset + 8L, z);
        MemoryUtil.memPutInt(address + colorOffset, colorBytes(color));
        MemoryUtil.memPutFloat(address + uvOffset, u);
        MemoryUtil.memPutFloat(address + uvOffset + 4L, v);
        vertexIndex++;
    }

    /**
     * Builds and draws the reserved mesh through the supplied render type.
     *
     * @param renderType render type whose format was passed to {@link #begin}
     */
    void draw(RenderType renderType) {
        Objects.requireNonNull(renderType, "renderType");
        if (vertexIndex != vertexCount) {
            throw new IllegalStateException(
                "Ghost vertex count mismatch: expected " + vertexCount + ", wrote " + vertexIndex
            );
        }
        MeshData mesh = buildMesh();
        if (mesh != null) {
            renderType.draw(mesh);
        }
    }

    MeshData buildMesh() {
        if (buffer == null || vertexIndex == 0) {
            return null;
        }
        ByteBufferBuilder.Result result = buffer.build();
        if (result == null) {
            return null;
        }
        return new MeshData(
            result,
            new MeshData.DrawState(
                format,
                vertexCount,
                mode.indexCount(vertexCount),
                mode,
                VertexFormat.IndexType.least(vertexCount)
            )
        );
    }

    private static int colorBytes(int color) {
        int abgr = ARGB.toABGR(color);
        return LITTLE_ENDIAN ? abgr : Integer.reverseBytes(abgr);
    }

    @Override
    public void close() {
        if (buffer != null) {
            buffer.close();
            buffer = null;
        }
        vertexIndex = 0;
        vertexCount = 0;
    }
}
