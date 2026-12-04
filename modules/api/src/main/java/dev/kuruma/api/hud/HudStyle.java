package dev.kuruma.api.hud;

import dev.kuruma.api.style.Style;
import net.minecraft.client.gui.GuiGraphics;

/** A look for the whole HUD: one renderer per supported element type. */
public interface HudStyle extends Style {

    /** The renderer of {@code type}, or {@code null} when this style does not draw it. */
    <V extends HudView> HudRenderer<V> renderer(HudElementType<V> type);

    /**
     * Draws one alignment guide while an element is dragged: a line the element snapped to, given as
     * a thin rectangle in GUI units.
     */
    void drawGuide(GuiGraphics graphics, float x, float y, float width, float height);

    /**
     * How much larger or smaller than drawn the element appears, about its top left corner: the host scales
     * what the renderer draws and takes the element's place and size as scaled. Read every frame.
     */
    default float elementScale(HudElementType<?> type) {
        return 1;
    }

    /** How this style decorates items, or {@code null} to leave them to vanilla. */
    default ItemDecorator itemDecorator() {
        return null;
    }
}
