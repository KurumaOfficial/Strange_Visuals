package kotakbaz.rain.render.mesh;

import kotakbaz.rain.render.buffer.GlDataType;

import java.util.ArrayList;
import java.util.List;

public final class VertexFormatBuilder {
    private final List<String> elementNames;
    private final List<VertexElement> vertexElements = new ArrayList();

    public VertexFormatBuilder element(String var1, GlDataType<?> var2, int var3) {
        int var4 = this.vertexElements.size();
        this.elementNames.add(var1);
        this.vertexElements.add(new VertexElement(var4, var3, var2));
        return this;
    }

    public VertexFormatBuilder() {
        this.elementNames = new ArrayList();
    }

    public MeshVertexFormat build() {
        return new MeshVertexFormat(this.vertexElements, this.elementNames);
    }
}
