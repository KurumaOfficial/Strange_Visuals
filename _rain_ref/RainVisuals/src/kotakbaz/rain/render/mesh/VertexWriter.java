package kotakbaz.rain.render.mesh;

import kotakbaz.rain.render.buffer.GlDataType;

import org.joml.Matrix4f;

public interface VertexWriter<T, G extends IMesh> {
    public T vertex(Matrix4f var1, float var2, float var3, float var4);

    public G buildNullable();

    public G buildOrThrow();

    public <S> T element(String var1, GlDataType<S> var2, S... var3);

    public T vertex(float var1, float var2, float var3);
}
