package dev.kuruma.features.hud.playerinfo;

import dev.kuruma.render.text.KurumaFontFamily;
import dev.kuruma.render.text.KurumaFonts;
import net.minecraft.resources.Identifier;

/**
 * One cached PlayerInfo component value.
 *
 * <p>Text and its target width are rebuilt once per client tick; the render loop only eases the
 * smoothed width and submits draws.</p>
 */
final class PlayerInfoValue {
    private final PlayerInfoComponent component;
    private final Identifier icon;
    private String text = "";
    private float targetWidth = PlayerInfoRenderer.ICON_OFFSET;
    private float smoothedWidth;

    PlayerInfoValue(PlayerInfoComponent component, Identifier icon) {
        this.component = component;
        this.icon = icon;
    }

    PlayerInfoComponent component() {
        return component;
    }

    Identifier icon() {
        return icon;
    }

    String text() {
        return text;
    }

    float targetWidth() {
        return targetWidth;
    }

    float smoothedWidth() {
        return smoothedWidth;
    }

    void text(String value, boolean showIcons) {
        text = value;
        float iconOffset = showIcons ? PlayerInfoRenderer.ICON_OFFSET : 0.0f;
        targetWidth = iconOffset
            + KurumaFonts.width(value, PlayerInfoRenderer.FONT_SIZE, KurumaFontFamily.INTER);
    }

    void smooth(float partialTick) {
        smoothedWidth += (targetWidth - smoothedWidth) * partialTick;
    }

    void reset() {
        text = "";
        targetWidth = PlayerInfoRenderer.ICON_OFFSET;
        smoothedWidth = 0.0f;
    }
}
