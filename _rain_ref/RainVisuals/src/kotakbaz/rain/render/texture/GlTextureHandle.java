package kotakbaz.rain.render.texture;

public interface GlTextureHandle {
    public void delete();

    public int getHeight();

    public int getTexId();

    public int getWidth();

    public void bind();

    public void unBind();
}
