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
    private HudStyle fallbackStyle;
    private HudRenderer<V> renderer;
    private HudStyle reportedStyle;
    private HudStyle failedStyle;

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

    /**
     * The renderer of the element in {@code style}, looked up once per style. A style that does not
     * draw the element leaves it to the first of {@code installed} that does, so switching styles
     * never hides an element; {@code null} only when no installed style draws it.
     */
    HudRenderer<V> renderer(HudStyle style, java.util.List<HudStyle> installed) {
        if (style != rendererStyle) {
            rendererStyle = style;
            HudElementType<V> rendererType = type.rendererType();
            renderer = style.renderer(rendererType);
            fallbackStyle = null;
            for (int index = 0; renderer == null && index < installed.size(); index++) {
                renderer = installed.get(index).renderer(rendererType);
                fallbackStyle = renderer == null ? null : installed.get(index);
            }
        }
        return renderer;
    }

    /** Reports once per style that it cannot draw this element, or which style draws it instead. */
    void reportMissing(HudStyle style, Logger logger) {
        if (reportedStyle != style) {
            reportedStyle = style;
            if (fallbackStyle != null) {
                logger.info("HUD style '{}' leaves element '{}' to style '{}'", style.id(), type.id(), fallbackStyle.id());
            } else {
                logger.warn("HUD style '{}' does not draw element '{}'; it is not shown", style.id(), type.id());
            }
        }
    }

    /** Whether the renderer last looked up belongs to another style than the active one. */
    boolean drawnByFallback() {
        return fallbackStyle != null;
    }

    /** Marks the element as failed in {@code style}: it is not drawn there any more. */
    void fail(HudStyle style) {
        failedStyle = style;
    }

    /** Whether the element failed in {@code style}; a new entry or another style draws it again. */
    boolean failedIn(HudStyle style) {
        return failedStyle == style;
    }

    void resetFailure() {
        failedStyle = null;
    }

    void measure(HudRenderer<V> with) {
        with.measure(view, box);
    }

    void draw(GuiGraphics graphics, HudRenderer<V> with) {
        with.draw(graphics, view, box);
    }
}
