package kotakbaz.rain.render.buffer;

import it.unimi.dsi.fastutil.ints.IntConsumer;

import net.minecraft.util.math.MathHelper;

import org.lwjgl.system.MemoryUtil;

import java.nio.ByteBuffer;

public final class AutoIndexBuffer {
    private GlBuffer indexBuffer;
    private final int vertexCountInTriangulated;
    private IndexType indexType = IndexType.SHORT;
    private final IndexGenerator triangulator;
    private final int vertexCountInShape;
    private int size;

    public GlBuffer getIndexBuffer(int var1, boolean var2) {
        if (var2) {
            return this.generateIndexBuffer(var1);
        }

        if (!this.isLargeEnough(var1)) {
            if (this.indexBuffer != null) {
                this.indexBuffer.close();
            }

            this.indexBuffer = this.generateIndexBuffer(var1);
            this.size = var1;
        }

        return this.indexBuffer;
    }

    public IndexType getIndexType() {
        return this.indexType;
    }

    public AutoIndexBuffer(int var1, int var2, IndexGenerator var3) {
        this.vertexCountInShape = var1;
        this.vertexCountInTriangulated = var2;
        this.triangulator = var3;
    }

    private IntConsumer getIndexConsumer(ByteBuffer var1) {
        return this.indexType == IndexType.SHORT
                ? var1x -> var1.putShort((short) var1x)
                : var1::putInt;
    }

    public boolean isLargeEnough(int var1) {
        return var1 <= this.size;
    }

    private GlBuffer generateIndexBuffer(int var1) {
        var1 = MathHelper.roundUpToMultiple(var1 * 2, this.vertexCountInTriangulated);
        int var2 = var1 / this.vertexCountInTriangulated;
        IndexType var3 = IndexType.smallestFor(var2 * this.vertexCountInShape);
        ByteBuffer var4 = MemoryUtil.memAlloc(MathHelper.roundUpToMultiple(var1 * var3.bytes, 4));

        try {
            this.indexType = var3;
            IntConsumer var5 = this.getIndexConsumer(var4);

            for (int var6 = 0; var6 < var1; var6 += this.vertexCountInTriangulated) {
                this.triangulator.accept(
                        var5, var6 * this.vertexCountInShape / this.vertexCountInTriangulated);
            }

            var4.flip();
            return new GlBuffer(var4, BufferUsage.STATIC_DRAW, BufferTarget.ELEMENT_ARRAY_BUFFER);
        } finally {
            MemoryUtil.memFree(var4);
        }
    }
}
