package dev.kuruma.menu.screens.style5;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.start.StartScreenContext;
import dev.kuruma.menu.screens.UnitScreen;
import dev.kuruma.render.Draw;
import dev.kuruma.render.FontFamily;
import dev.kuruma.render.Fonts;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/**
 * Style 5's question before leaving in PvP (ADR-0188), in its pause menu's window: a title, the
 * question, and two buttons - stay in the accent, leave in red. The reference has no such screen;
 * this one is made of its pause menu's parts.
 */
final class Style5LeaveScreen extends UnitScreen {

    private static final float WIDTH = 440;
    private static final float HEIGHT = 196;
    private static final float PAD = 22;
    private static final float ROW = 44;

    private final LocalizationService lang;
    private final Screen back;
    private final Runnable leave;
    private final Style5Kit.Hover stay = new Style5Kit.Hover();
    private final Style5Kit.Hover go = new Style5Kit.Hover();
    private String title = "";
    private String question = "";
    private String stayLabel = "";
    private String leaveLabel = "";

    Style5LeaveScreen(StartScreenContext context, Screen back, Runnable leave) {
        super(Component.literal(""), context, 1);
        this.lang = context.services().require(LocalizationService.class);
        this.back = back;
        this.leave = leave;
    }

    @Override
    protected float guiPerUnit(ClientTheme theme) {
        return height / Style5Kit.DESIGN_HEIGHT;
    }

    @Override
    protected void init() {
        title = lang.get("startscreen.style5.leave.title");
        question = lang.get("startscreen.style5.leave.question");
        stayLabel = lang.get("startscreen.style5.leave.cancel");
        leaveLabel = lang.get("startscreen.style5.leave.confirm");
    }

    @Override
    public void onClose() {
        minecraft.setScreen(back);
    }

    @Override
    public void renderBackground(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        renderBlurredBackground(graphics);
        graphics.fill(0, 0, width, height, 0x99050807);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        beginUnits(graphics, mouseX, mouseY);
        long now = System.currentTimeMillis();
        float x = (wide - WIDTH) / 2;
        float y = high / 2 - HEIGHT * 0.53f;
        Style5Kit.window(graphics, x, y, WIDTH, HEIGHT);
        Draw.text(graphics, FontFamily.INTER_BOLD, 17, title, x + PAD, y + 22, Style5Kit.TEXT);
        float size = 12.5f;
        Draw.text(graphics, FontFamily.INTER, size, question, x + PAD, y + 22 + Fonts.lineHeight(FontFamily.INTER_BOLD, 17) + 14,
            Style5Kit.MUTED);
        float row = y + HEIGHT - 22 - ROW;
        float half = (WIDTH - 2 * PAD - 8) / 2;
        boolean overStay = over(x + PAD, row, half, ROW);
        boolean overGo = over(x + PAD + half + 8, row, half, ROW);
        if (overStay || overGo) {
            point();
        }
        Style5Kit.button(graphics, x + PAD, row, half, ROW, true, Style5Kit.PLAYERS, stayLabel, Style5Kit.INK,
            stay.update(overStay, now), true, false);
        Style5Kit.button(graphics, x + PAD + half + 8, row, half, ROW, false, Style5Kit.POWER, leaveLabel, Style5Kit.DANGER,
            go.update(overGo, now), true, true);
        region(x + PAD, row, half, ROW, this::onClose);
        region(x + PAD + half + 8, row, half, ROW, leave);
        Style5Kit.brackets(graphics, x, y, WIDTH, HEIGHT);
        endUnits(graphics);
        super.render(graphics, mouseX, mouseY, partialTick);
    }
}
