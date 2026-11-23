package kotakbaz.rain.render.mesh;

import kotakbaz.rain.render.buffer.GlBuffer;

public abstract class VertexFormatUploader {
    public abstract VertexFormatCache createVertexFormatBuffer(MeshVertexFormat var1);

    public abstract void applyFormatToBuffer(GlBuffer var1, MeshVertexFormat var2);
}
