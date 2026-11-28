package dev.kuruma.menu.screens.style6;

import dev.kuruma.api.client.ClientBranding;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.start.StartScreenContext;
import dev.kuruma.menu.screens.UnitScreen;
import dev.kuruma.render.Draw;
import dev.kuruma.render.FontFamily;
import net.minecraft.SharedConstants;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/**
 * Style 6's question before leaving in PvP (ADR-0172), over the
 * scene dimmed to 160 of 255: the title, the question in dim text 16 under it, and 32 lower "Cancel"
 * and "Leave" (red when hovered), 150 by 24, 6 apart; the version in the bottom left and the client
 * mark in the bottom right. Escape and "Cancel" go back to the menu it came from.
 */
final class Style6LeaveScreen extends UnitScreen {

    private static final float BUTTON = 150;

    private final ClientBranding branding;
    private final LocalizationService lang;
    private final Screen back;
    private final Runnable leave;
    private final Runnable stay;
    private final Style6Kit.Hover cancel = new Style6Kit.Hover();
    private final Style6Kit.Hover confirm = new Style6Kit.Hover();
    private final String version = SharedConstants.getCurrentVersion().name();
    private String title = "";
    private String question = "";
    private String cancelLabel = "";
    private String leaveLabel = "";
    private String versionName = "";
    private String versionLine = "";

    Style6LeaveScreen(StartScreenContext context, Screen back, Runnable leave) {
        super(Component.literal(context.services().require(LocalizationService.class).get("startscreen.style6.leave.title")),
            context, 2);
        this.branding = context.services().require(ClientBranding.class);
        this.lang = context.services().require(LocalizationService.class);
        this.back = back;
        this.leave = leave;
        this.stay = this::onClose;
    }

    @Override
    protected void init() {
        title = lang.get("startscreen.style6.leave.title");
        question = lang.get("startscreen.style6.leave.question");
        cancelLabel = lang.get("startscreen.style6.leave.cancel");
        leaveLabel = lang.get("startscreen.style6.leave.confirm");
    }

    @Override
    public void onClose() {
        minecraft.setScreen(back);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    @Override
    public void renderBackground(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        Draw.rect(graphics, 0, 0, width, height, Style6Kit.DIM_SCENE);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        long now = System.currentTimeMillis();
        beginUnits(graphics, mouseX, mouseY);
        float titleHeight = Style6Kit.height(FontFamily.SF_PRO_MEDIUM, 16);
        float textHeight = Style6Kit.height(FontFamily.SF_PRO_MEDIUM, 8);
        float top = high / 2 - (titleHeight + 16 + textHeight + 32 + 24) / 2;
        float centre = wide / 2;
        Style6Kit.text(graphics, FontFamily.SF_PRO_MEDIUM, 16, title,
            centre - Style6Kit.width(FontFamily.SF_PRO_MEDIUM, 16, title) / 2, top, Style6Kit.WHITE);
        float line = top + titleHeight + 16;
        Style6Kit.text(graphics, FontFamily.SF_PRO_MEDIUM, 8, question,
            centre - Style6Kit.width(FontFamily.SF_PRO_MEDIUM, 8, question) / 2, line, Style6Kit.DIM);
        float y = line + textHeight + 32;
        button(graphics, centre - 3 - BUTTON, y, cancelLabel, null, false, cancel, stay, now);
        button(graphics, centre + 3, y, leaveLabel, Style6Kit.QUIT, true, confirm, leave, now);
        Style6Kit.version(graphics, versionLine(), high);
        float markWidth = Style6Kit.width(FontFamily.STYLE6_ICONS, 16, Style6Kit.LOGO);
        Style6Kit.mark(graphics, 16, wide - 16 - markWidth, high - 16 - Style6Kit.height(FontFamily.STYLE6_ICONS, 16), Style6Kit.MARK);
        endUnits(graphics);
        super.render(graphics, mouseX, mouseY, partialTick);
    }

    private void button(GuiGraphics graphics, float x, float y, String label, String glyph, boolean danger,
                        Style6Kit.Hover hover, Runnable action, long now) {
        boolean hovered = over(x, y, BUTTON, 24);
        float value = hover.update(hovered, now);
        if (hovered) {
            point();
        }
        region(x, y, BUTTON, 24, action);
        Style6Kit.wideButton(graphics, x, y, BUTTON, label, glyph, danger, value);
    }

    private String versionLine() {
        String name = branding.name();
        if (!name.equals(versionName)) {
            versionName = name;
            versionLine = name + " " + version;
        }
        return versionLine;
    }
}
