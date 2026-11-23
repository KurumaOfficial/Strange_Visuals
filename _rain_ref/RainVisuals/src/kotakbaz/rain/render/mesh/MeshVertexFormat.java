package kotakbaz.rain.render.mesh;

import kotakbaz.rain.render.buffer.GlDataType;
import kotakbaz.rain.render.exception.MissingVertexElementException;
import kotakbaz.rain.render.exception.RenderErrorPrinter;

import java.util.HashMap;
import java.util.List;
import java.util.stream.Stream;

public class MeshVertexFormat {
    private final List<VertexElement> vertexElements;
    private final int elementsMask;
    private final int vertexSize;
    private final HashMap<String, VertexElement> vertexMap = new HashMap();
    private final int[] elementOffsets;
    private final HashMap<VertexElement, String> namesMap = new HashMap();
    private VertexFormatCache vertexFormatBuffer = null;

    public int getElementOffset(VertexElement var1) {
        return this.elementOffsets[var1.getId()];
    }

    public int getVertexSize() {
        return this.vertexSize;
    }

    public VertexFormatCache getVertexFormatBuffer() {
        return this.vertexFormatBuffer;
    }

    public Stream<VertexElement> getElementsFromMask(int var1) {
        return this.vertexElements.stream()
                .filter(var1x -> var1x != null && (var1 & var1x.mask()) != 0);
    }

    public String getVertexElementName(VertexElement var1) {
        return (String) this.namesMap.get(var1);
    }

    public MeshVertexFormat(List<VertexElement> var1, List<String> var2) {
        this.vertexElements = var1;
        this.elementOffsets = new int[this.vertexElements.size()];
        this.elementsMask =
                var1.stream()
                        .mapToInt(VertexElement::mask)
                        .reduce(0, (var0, var1x) -> var0 | var1x);
        int var3 = 0;
        int var4 = 0;

        for (int var5 = 0; var5 < var1.size(); var5++) {
            VertexElement var6 = (VertexElement) var1.get(var5);
            var3 += var6.getSize();
            if (var5 > 0) {
                this.elementOffsets[var5] = var4;
            } else {
                this.elementOffsets[var5] = 0;
            }

            var4 += var6.getSize();
            this.vertexMap.put((String) var2.get(var5), var6);
            this.namesMap.put(var6, (String) var2.get(var5));
        }

        this.vertexSize = var3;
    }

    public static VertexFormatBuilder builder() {
        return new VertexFormatBuilder().element("Position", GlDataType.FLOAT, 3);
    }

    public VertexElement getVertexElement(String var1) {
        VertexElement var2 = (VertexElement) this.vertexMap.get(var1);
        if (var2 == null) {
            RenderErrorPrinter.printAndExit(new MissingVertexElementException(var1));
        }

        return var2;
    }

    public List<VertexElement> getVertexElements() {
        return this.vertexElements;
    }

    public int getElementsMask() {
        return this.elementsMask;
    }

    public void setVertexFormatBuffer(VertexFormatCache var1) {
        this.vertexFormatBuffer = var1;
    }

    public int[] getElementOffsets() {
        return this.elementOffsets;
    }
}
