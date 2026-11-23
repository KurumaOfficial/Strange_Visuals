package kotakbaz.rain.render.texture;

import java.util.HashMap;
import java.util.Map;

public class TextureRegistry {
    private static final Map<String, RainGlTexture> TEXTURES;

    public static RainGlTexture getTexture(String var0) {
        return (RainGlTexture) TEXTURES.get(var0);
    }

    public static boolean addTexture(String var0, RainGlTexture var1) {
        if (TEXTURES.containsKey(var0)) {
            return false;
        }

        TEXTURES.put(var0, var1);
        return true;
    }

    public static boolean removeTexture(String var0) {
        if (!TEXTURES.containsKey(var0)) {
            return false;
        }

        TEXTURES.remove(var0);
        return true;
    }

    private static RainGlTexture register(String var0, RainGlTexture var1) {
        TEXTURES.put(var0, var1);
        return var1;
    }

    static {
        TEXTURES = new HashMap();
    }
}
