package kotakbaz.rain.render.texture;

import java.util.List;

public class AnimatedTextureFrames {
    private final int delay;
    private final List<TexturePixels> textures;

    public List<TexturePixels> getTextures() {
        return this.textures;
    }

    public int getDelay() {
        return this.delay;
    }

    public AnimatedTextureFrames(List<TexturePixels> var1, int var2) {
        this.textures = var1;
        this.delay = var2;
    }
}
