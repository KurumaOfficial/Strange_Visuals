package dev.kuruma.api.client;

import java.util.List;
import net.minecraft.client.gui.GuiGraphics;

/**
 * Things drawn over the survival inventory screen, after vanilla's own drawing, that may take the
 * mouse: the reference's Trinket is one. Each frame an overlay learns where the screen's solid
 * parts are (the inventory panel, the open recipe book, each status effect box), in GUI units, so it
 * can bump into them. Overlays run in the order they were added; client thread.
 */
public interface InventoryOverlays {

    /** A solid part of the inventory screen, in GUI units. */
    record Solid(float left, float top, float right, float bottom) {
    }

    interface Overlay {

        void render(GuiGraphics graphics, int mouseX, int mouseY, List<Solid> solids);

        /** A press; {@code true} takes it, so the inventory does not see it. */
        default boolean press(double mouseX, double mouseY, int button) {
            return false;
        }

        /** A release; the inventory sees it too. */
        default void release(double mouseX, double mouseY, int button) {
        }

        /** The mouse moved with a button held. */
        default void drag(double mouseX, double mouseY, int button) {
        }
    }

    void add(Overlay overlay);

    void remove(Overlay overlay);

    /** Called by the hooks module at the end of the inventory screen's drawing. */
    void render(GuiGraphics graphics, int mouseX, int mouseY, List<Solid> solids);

    /** Called by the hooks module before the inventory screen handles a press. */
    boolean press(double mouseX, double mouseY, int button);

    /** Called by the hooks module before the inventory screen handles a release. */
    void release(double mouseX, double mouseY, int button);

    /** Called by the hooks module before the inventory screen handles a drag. */
    void drag(double mouseX, double mouseY, int button);
}
