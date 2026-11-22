package dev.kuruma.api.gui;

import net.minecraft.client.gui.GuiGraphics;

/**
 * What a GUI style draws outside its own screen: the chat translator's bar and the preview of a
 * container item in inventories. One pool of client parts, every style draws all of them in its own
 * look (ADR-0026); the core hands them to the active style through {@link GuiOverlays}. Client
 * thread.
 */
public interface GuiOverlayRenderer {

    /**
     * Draws the bar over the chat line of a {@code width} by {@code height} chat screen (in GUI
     * units). The style keeps where it drew each chip for {@link #clickChatBar}.
     */
    void drawChatBar(GuiGraphics graphics, ChatBarView view, int mouseX, int mouseY, int width, int height,
        GuiThemeContext context);

    /** A left press on the chat screen; acts on the view and returns whether the bar took it. */
    boolean clickChatBar(ChatBarView view, double mouseX, double mouseY, int width, int height, GuiThemeContext context);

    /**
     * Draws the preview at the end of a container screen's frame, called every frame so it can come
     * and go smoothly: {@code view} is the hovered item's contents, or {@code null} when none.
     */
    void drawItemPreview(GuiGraphics graphics, ItemPreviewView view, int mouseX, int mouseY, GuiThemeContext context);

    /** Draws the chrome and controls of the pause menu's cosmetic panel. */
    void drawCosmetics(GuiGraphics graphics, CosmeticsView view, GuiThemeContext context);
}
