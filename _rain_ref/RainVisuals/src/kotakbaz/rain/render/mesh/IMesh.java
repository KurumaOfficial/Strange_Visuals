package kotakbaz.rain.render.mesh;

import kotakbaz.rain.render.buffer.GlBuffer;

public interface IMesh extends AutoCloseable {
    public MeshVertexFormat getVertexFormat();

    public GlBuffer getVertexBuffer();

    public GlBuffer getIndexBuffer();

    public int getIndexCount();

    public int getVertexCount();

    public PrimitiveDrawMode getDrawMode();

    public void close();
}
