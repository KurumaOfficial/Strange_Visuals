package kotakbaz.rain.render.mesh;

import kotakbaz.rain.render.buffer.GlDataType;

public class VertexElement {
    private final int size;
    private final int id;
    private final int count;
    private final GlDataType<?> type;

    public GlDataType<?> getType() {
        return this.type;
    }

    public VertexElement(int var1, int var2, GlDataType<?> var3) {
        this.id = var1;
        this.count = var2;
        this.size = this.count * var3.byteSize();
        this.type = var3;
    }

    public int getId() {
        return this.id;
    }

    public int getSize() {
        return this.size;
    }

    public int getCount() {
        return this.count;
    }

    public int mask() {
        return 1 << this.id;
    }
}
