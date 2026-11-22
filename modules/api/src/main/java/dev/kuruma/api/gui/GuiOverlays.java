package dev.kuruma.api.gui;

import net.minecraft.client.gui.GuiGraphics;

/**
 * The client's parts drawn outside its menu, handed to the active GUI style's
 * {@link GuiOverlayRenderer}. A service of the core; does nothing while no GUI style is installed.
 * Client thread.
 */
public interface GuiOverlays {

    void drawChatBar(GuiGraphics graphics, ChatBarView view, int mouseX, int mouseY, int width, int height);

    boolean clickChatBar(ChatBarView view, double mouseX, double mouseY, int width, int height);

    void drawItemPreview(GuiGraphics graphics, ItemPreviewView view, int mouseX, int mouseY);

    void drawCosmetics(GuiGraphics graphics, CosmeticsView view);
}
