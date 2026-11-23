package kotakbaz.rain.emote;

import kotakbaz.rain.render.framebuffer.ColorFramebuffer;
import kotakbaz.rain.render.framebuffer.CustomFramebuffer;

import net.minecraft.client.texture.GlTexture;

public final class EmoteControllerPreviewSurface {
    final CustomFramebuffer target =
            new ColorFramebuffer(EmoteController.surfaceSequence++ + "", 768, 768, true);
    final int textureId = ((GlTexture) this.target.getColorAttachment()).getGlId();
    boolean ready;

    public EmoteControllerPreviewSurface(String var1) {
        EmoteController.configureLinearFiltering(this.textureId);
        EmoteController.LOGGER.debug(
                "Created emote preview surface: id={}, texture={}", var1, this.textureId);
    }

    public void close() {
        this.target.delete();
    }
}
