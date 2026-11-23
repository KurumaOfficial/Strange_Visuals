package kotakbaz.rain.render.texture;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class GlTextureRegistry {
    protected static final List<GlTextureHandle> ALL_TEXTURES;
    protected static TextureOperations glController;

    public static void removeTexture(GlTextureHandle var0) {
        ALL_TEXTURES.remove(var0);
    }

    public static void addTexture(GlTextureHandle var0) {
        ALL_TEXTURES.add(var0);
    }

    public static TextureOperations getGlController() {
        return glController;
    }

    public static void setGlController(TextureOperations var0) {
        glController = var0;
    }

    public static void close() {
        ALL_TEXTURES.forEach(GlTextureHandle::delete);
        ALL_TEXTURES.clear();
    }

    static {
        ALL_TEXTURES = new CopyOnWriteArrayList();
        glController = new GlTextureOperations();
    }
}
