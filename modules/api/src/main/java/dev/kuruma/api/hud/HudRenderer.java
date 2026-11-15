package dev.kuruma.api.hud;

import net.minecraft.client.gui.GuiGraphics;

/**
 * Draws one element type in one style.
 *
 * <p>Every frame the core first asks for the size, places the box, then asks for the drawing.
 * Neither call may allocate.
 *
 * @param <V> the view of the element type
 */
public interface HudRenderer<V extends HudView> {

    /** Writes the size the element needs into {@code box}. */
    void measure(V view, HudBox box);

    /** Draws the element in {@code box}, with every colour multiplied by {@link HudBox#opacity()}. */
    void draw(GuiGraphics graphics, V view, HudBox box);
}
