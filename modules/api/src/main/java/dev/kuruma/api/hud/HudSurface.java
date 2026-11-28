package dev.kuruma.api.hud;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;

/**
 * The HUD as vanilla drives it: drawing each frame, editing the layout in the chat screen, and
 * decorating items. Implemented by the core and called only by the hooks module, on the client
 * thread.
 */
public interface HudSurface {

    /**
     * Draws every shown element; called after vanilla's own HUD unless the HUD is hidden.
     *
     * @param editing whether the layout editor (the chat screen) is open
     */
    void render(GuiGraphics graphics, boolean editing);

    /** Moves the dragged element and draws its guides; called while the chat screen is open. */
    default void renderLayoutEditor(GuiGraphics graphics, int mouseX, int mouseY) {
        renderLayoutEditor(graphics, mouseX, mouseY, false);
    }

    /**
     * Moves the dragged element and draws its guides.
     *
     * @param free whether the player holds Alt: the element then goes where the mouse puts it, with no
     *     snapping to the grid, the other elements or the middle of the screen
     */
    void renderLayoutEditor(GuiGraphics graphics, int mouseX, int mouseY, boolean free);

    /** Draws the editor's own controls, the grid switch and a line of hints; chat screen, empty input. */
    void renderEditorControls(GuiGraphics graphics, int mouseX, int mouseY);

    /**
     * Offers a key of the chat screen to the editor: Ctrl+Z takes the last move back, Ctrl+Y and
     * Ctrl+Shift+Z put it again.
     *
     * @return whether the key did something and the chat must ignore it
     */
    boolean key(int key, boolean control, boolean shift);

    /**
     * Starts dragging the element under the mouse.
     *
     * @return whether an element was grabbed and the chat screen must ignore the click
     */
    boolean grab(double mouseX, double mouseY, int button);

    /** Ends any drag, for example when the chat screen closes. */
    void release();

    /** The size items are drawn at, 1 unless an item overlay changes it. */
    float itemScale();

    /** Draws an item's durability bar; {@code false} leaves it to vanilla. */
    boolean decorateBar(GuiGraphics graphics, ItemStack stack, int x, int y);

    /** Draws an item's count or text; {@code false} leaves it to vanilla. */
    boolean decorateCount(GuiGraphics graphics, Font font, ItemStack stack, int x, int y, String text);

    /** Draws an item's cooldown; {@code false} leaves it to vanilla. */
    boolean decorateCooldown(GuiGraphics graphics, ItemStack stack, int x, int y, float progress);
}
