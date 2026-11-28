package dev.kuruma.menu.screens.style2;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.Palette;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.start.StartScreenContext;
import java.util.List;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/**
 * Style 2's devlog (ADR-0235): a panel 420 by 280 at the top with the title, the client's name and
 * the entries, newest first, each a heading in the main colour and its lines as bullets, scrolling
 * by 24 a wheel notch, and a back button below.
 */
final class Style2DevlogsScreen extends Screen {

    private static final int PADDING = 14;
    private static final int GAP = 18;
    private static final int STEP = 24;

    private final Screen parent;
    private final ClientTheme theme;
    private final LocalizationService lang;
    private final String brand;
    private final List<Style2Devlogs> entries;
    private int scroll;

    Style2DevlogsScreen(StartScreenContext context, Screen parent, String brand) {
        super(Component.empty());
        this.parent = parent;
        this.theme = context.services().require(ClientTheme.class);
        this.lang = context.services().require(LocalizationService.class);
        this.brand = brand;
        this.entries = Style2Devlogs.read(lang);
    }

    @Override
    protected void init() {
        int buttonWidth = Math.min(120, Math.max(80, width - 24));
        addRenderableWidget(Button.builder(Component.literal(lang.get("startscreen.style2.back")), b -> onClose())
            .bounds(width / 2 - buttonWidth / 2, height - 28, buttonWidth, 20).build());
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        Palette palette = Style2Kit.palette(theme);
        float panelWidth = Math.min(420.0f, width - 24.0f);
        float panelHeight = Math.min(280.0f, height - 56.0f);
        float panelX = (width - panelWidth) / 2.0f;
        float panelY = 24.0f;
        Style2Kit.panel(graphics, panelX, panelY, panelWidth, panelHeight, 8.0f, 0.6f,
            Style2Kit.replace(palette.mainGui(), 210), Style2Kit.replace(palette.guiRect(), 120));
        Style2Kit.centered(graphics, 10, lang.get("startscreen.style2.devlogs.title"), width / 2.0f, panelY + 16.0f,
            palette.text());
        Style2Kit.centered(graphics, 6, lang.get("startscreen.style2.devlogs.subtitle").formatted(brand), width / 2.0f,
            panelY + 28.0f, Style2Kit.replace(palette.text(), 170));

        float contentX = panelX + PADDING;
        float contentWidth = panelWidth - PADDING * 2.0f;
        float top = panelY + 42.0f;
        float bottom = panelY + panelHeight - 10.0f;
        int maxScroll = Math.max(0, (int) (Style2Devlogs.total(entries) - (bottom - top)));
        scroll = Math.max(0, Math.min(scroll, maxScroll));
        graphics.enableScissor((int) contentX, (int) top, (int) (contentX + contentWidth), (int) bottom);
        float y = top - scroll;
        for (Style2Devlogs entry : entries) {
            if (y + 40.0f >= top && y <= bottom) {
                Style2Kit.text(graphics, 7, brand + "  ·  " + entry.date(), contentX, y + 8.0f, palette.guiRect());
                float lineY = y + 20.0f;
                for (String line : entry.lines()) {
                    Style2Kit.text(graphics, 6, "• " + line, contentX + 4.0f, lineY, palette.text());
                    lineY += 11.0f;
                }
            }
            y += entry.height() + GAP;
        }
        graphics.disableScissor();
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontal, double vertical) {
        scroll = Math.max(0, scroll - (int) (vertical * STEP));
        return true;
    }

    @Override
    public void onClose() {
        minecraft.setScreen(parent);
    }
}
