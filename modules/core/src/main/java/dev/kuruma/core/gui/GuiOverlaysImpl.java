package dev.kuruma.core.gui;

import dev.kuruma.api.gui.ChatBarView;
import dev.kuruma.api.gui.CosmeticsView;
import dev.kuruma.api.gui.GuiOverlayRenderer;
import dev.kuruma.api.gui.GuiOverlays;
import dev.kuruma.api.gui.GuiTheme;
import dev.kuruma.api.gui.GuiThemeContext;
import dev.kuruma.api.gui.ItemPreviewView;
import dev.kuruma.api.style.StyleSelection;
import java.util.function.Supplier;
import net.minecraft.client.gui.GuiGraphics;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Hands the client's parts outside the menu to the active GUI style. A style that fails while
 * drawing is reported once and skipped, so a broken style cannot break the chat or an inventory.
 */
public final class GuiOverlaysImpl implements GuiOverlays {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/overlays");

    private final StyleSelection<GuiTheme> themes;
    private final Supplier<GuiThemeContext> context;
    private String failed;

    public GuiOverlaysImpl(StyleSelection<GuiTheme> themes, Supplier<GuiThemeContext> context) {
        this.themes = themes;
        this.context = context;
    }

    private GuiOverlayRenderer renderer() {
        GuiTheme theme = themes.active().orElse(null);
        if (theme == null || context.get() == null || theme.id().equals(failed)) {
            return null;
        }
        return theme.overlays();
    }

    private void failed(RuntimeException e) {
        String id = themes.active().map(GuiTheme::id).orElse("");
        failed = id;
        LOGGER.error("GUI style '{}' failed to draw a part outside its menu; it is skipped", id, e);
    }

    @Override
    public void drawChatBar(GuiGraphics graphics, ChatBarView view, int mouseX, int mouseY, int width, int height) {
        GuiOverlayRenderer renderer = renderer();
        if (renderer != null) {
            try {
                renderer.drawChatBar(graphics, view, mouseX, mouseY, width, height, context.get());
            } catch (RuntimeException e) {
                failed(e);
            }
        }
    }

    @Override
    public boolean clickChatBar(ChatBarView view, double mouseX, double mouseY, int width, int height) {
        GuiOverlayRenderer renderer = renderer();
        if (renderer == null) {
            return false;
        }
        try {
            return renderer.clickChatBar(view, mouseX, mouseY, width, height, context.get());
        } catch (RuntimeException e) {
            failed(e);
            return false;
        }
    }

    @Override
    public void drawItemPreview(GuiGraphics graphics, ItemPreviewView view, int mouseX, int mouseY) {
        GuiOverlayRenderer renderer = renderer();
        if (renderer != null) {
            try {
                renderer.drawItemPreview(graphics, view, mouseX, mouseY, context.get());
            } catch (RuntimeException e) {
                failed(e);
            }
        }
    }

    @Override
    public void drawCosmetics(GuiGraphics graphics, CosmeticsView view) {
        GuiOverlayRenderer renderer = renderer();
        if (renderer != null) {
            try {
                renderer.drawCosmetics(graphics, view, context.get());
            } catch (RuntimeException e) {
                failed(e);
            }
        }
    }
}
