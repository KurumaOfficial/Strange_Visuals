package dev.kuruma.hooks.gui;

import java.util.List;
import net.minecraft.client.gui.components.AbstractWidget;

/**
 * Where the pause screen's key manager button goes, as style 6 places its own: in the row just
 * above the leave button, which moves down by a button and its gap together with everything under
 * it; with nothing above the leave button the new button goes under it.
 */
public final class PauseKeysRow {

    private static final int GAP = 4;

    private PauseKeysRow() {
    }

    /**
     * Moves the widgets for the new button and returns its top.
     *
     * @param widgets the screen's widgets, the leave button among them
     * @param leave the leave button, whose x, width and height the new button takes
     */
    public static int makeRoom(List<? extends AbstractWidget> widgets, AbstractWidget leave) {
        int step = leave.getHeight() + GAP;
        int above = Integer.MIN_VALUE;
        for (AbstractWidget widget : widgets) {
            if (widget != leave && widget.getY() < leave.getY() && widget.getY() > above) {
                above = widget.getY();
            }
        }
        if (above == Integer.MIN_VALUE) {
            return leave.getY() + step;
        }
        for (AbstractWidget widget : widgets) {
            if (widget.getY() >= above) {
                widget.setY(widget.getY() + step);
            }
        }
        return above;
    }
}
