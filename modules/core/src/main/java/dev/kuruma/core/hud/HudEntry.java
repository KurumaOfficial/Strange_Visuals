package dev.kuruma.core.hud;

import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudElementType;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.HudStyle;
import dev.kuruma.api.hud.HudView;
import net.minecraft.client.gui.GuiGraphics;
import org.slf4j.Logger;

/**
 * One shown element: its view, its box and the renderer the active style gave it.
 *
 * @param <V> the view type of the element
 */
final class HudEntry<V extends HudView> {

    final HudElementType<V> type;
    final V view;
    final HudBox box = new HudBox();
    final HudAppear appear;
    private final String profileKey;
    private HudStyle rendererStyle;
    private HudRenderer<V> renderer;
    private HudStyle reportedStyle;

    HudEntry(HudElementType<V> type, V view, HudAppear appear) {
        this.type = type;
        this.view = view;
        this.appear = appear;
        this.profileKey = "hud/" + type.id();
    }

    /** The section this element's drawing is measured under. */
    String profileKey() {
        return profileKey;
    }

    /** The renderer of the element in {@code style}, looked up once per style. */
    HudRenderer<V> renderer(HudStyle style) {
        if (style != rendererStyle) {
            rendererStyle = style;
            renderer = style.renderer(type);
        }
        return renderer;
    }

    /** Reports once per style that it cannot draw this element. */
    void reportMissing(HudStyle style, Logger logger) {
        if (reportedStyle != style) {
            reportedStyle = style;
            logger.warn("HUD style '{}' does not draw element '{}'; it is not shown", style.id(), type.id());
        }
    }

    void measure(HudRenderer<V> with) {
        with.measure(view, box);
    }

    void draw(GuiGraphics graphics, HudRenderer<V> with) {
        with.draw(graphics, view, box);
    }
}
