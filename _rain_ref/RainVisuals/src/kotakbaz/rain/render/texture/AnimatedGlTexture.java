package kotakbaz.rain.render.texture;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class AnimatedGlTexture implements GlTextureHandle {
    private RainGlTexture currentTexture;
    private int updateDelayMillis;
    private long lastTime;
    private final String name;
    private final List<RainGlTexture> textures = new ArrayList();
    private Iterator<RainGlTexture> iterator;

    public String getName() {
        return this.name;
    }

    protected AnimatedGlTexture(String var1) {
        this.name = var1;
    }

    public static AnimatedGlTexture of(String var0, AnimatedTextureFrames var1) {
        return new AnimatedGlTexture(var0).create(var1);
    }

    public int getWidth() {
        return this.currentTexture.getWidth();
    }

    public int getTexId() {
        return this.currentTexture.getTexId();
    }

    protected AnimatedGlTexture create(AnimatedTextureFrames var1) {
        this.lastTime = System.currentTimeMillis();
        this.updateDelayMillis = var1.getDelay();

        for (int var2 = 0; var2 < var1.getTextures().size(); var2++) {
            this.textures.add(
                    RainGlTexture.of(
                            this.name.concat("_").concat(String.valueOf(var2)),
                            (TexturePixels) var1.getTextures().get(var2)));
        }

        this.iterator = this.textures.iterator();
        if (!this.textures.isEmpty()) {
            this.currentTexture = (RainGlTexture) this.textures.get(0);
        }

        return this;
    }

    public void unBind() {
        this.currentTexture.unBind();
    }

    public int getUpdateDelayMillis() {
        return this.updateDelayMillis;
    }

    public int getHeight() {
        return this.currentTexture.getHeight();
    }

    public void update() {
        if (System.currentTimeMillis() - this.lastTime >= this.updateDelayMillis) {
            if (!this.iterator.hasNext()) {
                this.iterator = this.textures.iterator();
            }

            this.currentTexture = (RainGlTexture) this.iterator.next();
            this.lastTime = System.currentTimeMillis();
        }
    }

    public void setUpdateDelayMillis(int var1) {
        this.updateDelayMillis = var1;
    }

    public void delete() {
        for (RainGlTexture var2 : this.textures) {
            var2.delete();
        }

        this.textures.clear();
    }

    public void bind() {
        this.currentTexture.bind();
    }
}
