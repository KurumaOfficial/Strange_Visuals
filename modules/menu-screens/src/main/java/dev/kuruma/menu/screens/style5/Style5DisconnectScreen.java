package dev.kuruma.menu.screens.style5;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.start.StartScreenContext;
import dev.kuruma.menu.screens.UnitScreen;
import dev.kuruma.render.Argb;
import dev.kuruma.render.Draw;
import dev.kuruma.render.FontFamily;
import dev.kuruma.render.Fonts;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;

/**
 * Style 5's screen for a lost connection (ADR-0225), in its pause menu's window over a dimmed
 * backdrop: a red tile with a struck-out ring, the title the game gave, a line saying the server
 * ended the connection, the reason in a framed box that scrolls when it is long, a button back to
 * the server list or the main menu, and - after a server's disconnect only - one to join it again.
 * Joining again is the player's click; nothing here retries by itself.
 */
final class Style5DisconnectScreen extends UnitScreen {

    private static final float WIDTH = 520;
    private static final float PAD = 36;
    private static final float PAD_BOTTOM = 28;
    private static final float TILE = 52;
    private static final float BUTTON = 44;
    private static final int REASON_LINES = 6;
    private static final float REASON_SIZE = 13;
    private static final long OPEN_MILLIS = 180;

    private final LocalizationService lang;
    private final Component reason;
    private final boolean toServerList;
    private final Runnable back;
    private final Runnable reconnect;
    private final Style5Kit.Hover backHover = new Style5Kit.Hover();
    private final Style5Kit.Hover reconnectHover = new Style5Kit.Hover();
    private List<String> lines = List.of();
    private float wrapWidth = -1;
    private float scroll;
    private float maxScroll;
    private long openedAt;

    /**
     * @param toServerList whether the way back leads to the server list (else the main menu)
     * @param back leaves for where the player came from
     * @param reconnect joins the same server again, or {@code null} when there is none to join
     */
    Style5DisconnectScreen(StartScreenContext context, Component title, Component reason, boolean toServerList,
                           Runnable back, Runnable reconnect) {
        super(title, context, 1);
        this.lang = context.services().require(LocalizationService.class);
        this.reason = reason;
        this.toServerList = toServerList;
        this.back = back;
        this.reconnect = reconnect;
    }

    @Override
    protected float guiPerUnit(ClientTheme theme) {
        return height / Style5Kit.DESIGN_HEIGHT;
    }

    @Override
    public void onClose() {
        back.run();
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    @Override
    public boolean keyPressed(KeyEvent event) {
        if (event.isConfirmation()) {
            back.run();
            return true;
        }
        return super.keyPressed(event);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        if (maxScroll > 0) {
            scroll = Mth.clamp(scroll - (float) scrollY * 16, 0, maxScroll);
            return true;
        }
        return super.mouseScrolled(mouseX, mouseY, scrollX, scrollY);
    }

    @Override
    public void renderBackground(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        graphics.fill(0, 0, width, height, 0xEB040706);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        beginUnits(graphics, mouseX, mouseY);
        long now = System.currentTimeMillis();
        if (openedAt == 0) {
            openedAt = now;
        }
        float contentWidth = WIDTH - 2 * PAD;
        wrap(contentWidth - 28);
        int shown = Math.min(lines.size(), REASON_LINES);
        float lineHeight = Fonts.lineHeight(FontFamily.INTER, REASON_SIZE) + 5;
        float labelHeight = Fonts.lineHeight(FontFamily.INTER_MEDIUM, 10);
        float boxHeight = 12 + labelHeight + 8 + shown * lineHeight + 12;
        float titleHeight = Fonts.lineHeight(FontFamily.INTER_BOLD, 22);
        float subHeight = Fonts.lineHeight(FontFamily.INTER, 13);
        float buttons = BUTTON + (reconnect != null ? 8 + BUTTON : 0);
        float height = PAD + TILE + 18 + titleHeight + 6 + subHeight + 22 + boxHeight + 22 + buttons + PAD_BOTTOM;
        float x = (wide - WIDTH) / 2;
        float y = high / 2 - height * 0.54f;

        float ease = Math.min(1, (now - openedAt) / (float) OPEN_MILLIS);
        float grow = 0.98f + 0.02f * (1 - (1 - ease) * (1 - ease));
        graphics.pose().pushMatrix();
        graphics.pose().translate(x + WIDTH / 2, y + height / 2);
        graphics.pose().scale(grow, grow);
        graphics.pose().translate(-(x + WIDTH / 2), -(y + height / 2));

        Style5Kit.window(graphics, x, y, WIDTH, height);
        float middle = x + WIDTH / 2;
        float top = y + PAD;
        tile(graphics, middle - TILE / 2, top);
        top += TILE + 18;

        String title = getTitle().getString();
        Draw.text(graphics, FontFamily.INTER_BOLD, 22, title, middle - Fonts.width(FontFamily.INTER_BOLD, 22, title) / 2, top,
            Style5Kit.TEXT);
        top += titleHeight + 6;
        String sub = lang.get("startscreen.style5.disconnect.sub");
        Draw.text(graphics, FontFamily.INTER, 13, sub, middle - Fonts.width(FontFamily.INTER, 13, sub) / 2, top, Style5Kit.MUTED2);
        top += subHeight + 22;

        float boxX = x + PAD;
        Draw.roundRect(graphics, boxX, top, contentWidth, boxHeight, 8, 0x08FFFFFF);
        Draw.shape(graphics, boxX, top, contentWidth, boxHeight, 8, 8, 8, 8, 0, 1, 0x12FFFFFF, 0x12FFFFFF, 0x12FFFFFF, 0x12FFFFFF);
        Style5Kit.spaced(graphics, FontFamily.INTER_MEDIUM, 10, lang.get("startscreen.style5.disconnect.reason"), boxX + 14, top + 12,
            Style5Kit.MUTED4, 1.4f, new Style5Kit.OneChar());
        float textTop = top + 12 + labelHeight + 8;
        float clip = shown * lineHeight;
        maxScroll = Math.max(0, lines.size() * lineHeight - clip);
        scroll = Mth.clamp(scroll, 0, maxScroll);
        graphics.enableScissor(Math.round(boxX + 1), Math.round(textTop - 1), Math.round(boxX + contentWidth - 1),
            Math.round(textTop + clip + 1));
        float lineY = textTop - scroll;
        for (String line : lines) {
            Draw.text(graphics, FontFamily.INTER, REASON_SIZE, line, boxX + 14, lineY, Style5Kit.TEXT3);
            lineY += lineHeight;
        }
        graphics.disableScissor();
        top += boxHeight + 22;

        boolean overBack = over(boxX, top, contentWidth, BUTTON);
        if (overBack) {
            point();
        }
        String backLabel = lang.get(toServerList ? "startscreen.style5.disconnect.list" : "startscreen.style5.disconnect.menu");
        Style5Kit.button(graphics, boxX, top, contentWidth, BUTTON, true, toServerList ? Style5Kit.PLAYERS : Style5Kit.PERSON,
            backLabel, Style5Kit.INK, backHover.update(overBack, now), true, false);
        region(boxX, top, contentWidth, BUTTON, back);
        if (reconnect != null) {
            top += BUTTON + 8;
            boolean overReconnect = over(boxX, top, contentWidth, BUTTON);
            if (overReconnect) {
                point();
            }
            Style5Kit.button(graphics, boxX, top, contentWidth, BUTTON, false, Style5Kit.POWER,
                lang.get("startscreen.style5.disconnect.reconnect"), Style5Kit.TEXT2, reconnectHover.update(overReconnect, now),
                true, false);
            region(boxX, top, contentWidth, BUTTON, reconnect);
        }
        Style5Kit.brackets(graphics, x, y, WIDTH, height);
        graphics.pose().popMatrix();

        footer(graphics, backLabel);
        endUnits(graphics);
        super.render(graphics, mouseX, mouseY, partialTick);
    }

    /** The red tile: a faint red fill and border, a glow, a ring struck through by a slash. */
    private void tile(GuiGraphics graphics, float x, float y) {
        int danger = Style5Kit.DANGER;
        Draw.glow(graphics, x, y, TILE, TILE, 12, 12, Argb.fade(danger, 0.24f), Argb.fade(danger, 0.24f), Argb.fade(danger, 0.24f),
            Argb.fade(danger, 0.24f));
        Draw.roundRect(graphics, x, y, TILE, TILE, 12, 0x14E06E6E);
        Draw.shape(graphics, x, y, TILE, TILE, 12, 12, 12, 12, 0, 1, 0x66E06E6E, 0x66E06E6E, 0x66E06E6E, 0x66E06E6E);
        float cx = x + TILE / 2;
        float cy = y + TILE / 2;
        int points = 40;
        for (int i = 0; i < points; i++) {
            double a0 = Math.PI * 2 * i / points;
            double a1 = Math.PI * 2 * (i + 1) / points;
            Draw.line(graphics, cx + (float) Math.cos(a0) * 10, cy + (float) Math.sin(a0) * 10, cx + (float) Math.cos(a1) * 10,
                cy + (float) Math.sin(a1) * 10, 2, danger);
        }
        Draw.line(graphics, cx - 10, cy + 10, cx + 10, cy - 10, 2, danger);
    }

    /** The key hint at the bottom of the screen: a keycap and what it does. */
    private void footer(GuiGraphics graphics, String label) {
        float capWidth = Fonts.width(FontFamily.INTER_MEDIUM, 10, "ESC") + 16;
        float capHeight = 22;
        float gap = 8;
        float total = capWidth + gap + Fonts.width(FontFamily.INTER, 11.5f, label);
        float x = (wide - total) / 2;
        float y = high - 44 - Fonts.lineHeight(FontFamily.INTER_MEDIUM, 9.5f) - 14 - capHeight;
        Draw.roundRect(graphics, x, y, capWidth, capHeight, 5, 0x08FFFFFF);
        Draw.shape(graphics, x, y, capWidth, capHeight, 5, 5, 5, 5, 0, 1, 0x24FFFFFF, 0x24FFFFFF, 0x24FFFFFF, 0x24FFFFFF);
        Draw.text(graphics, FontFamily.INTER_MEDIUM, 10, "ESC", x + 8, y + (capHeight - Fonts.lineHeight(FontFamily.INTER_MEDIUM, 10)) / 2,
            Style5Kit.MUTED);
        Draw.text(graphics, FontFamily.INTER, 11.5f, label, x + capWidth + gap,
            y + (capHeight - Fonts.lineHeight(FontFamily.INTER, 11.5f)) / 2, Style5Kit.MUTED3);
    }

    /** The reason broken into lines that fit {@code maxWidth}; kept while the width stays the same. */
    private void wrap(float maxWidth) {
        if (maxWidth == wrapWidth) {
            return;
        }
        wrapWidth = maxWidth;
        List<String> out = new ArrayList<>();
        for (String paragraph : reason.getString().split("\n", -1)) {
            StringBuilder current = new StringBuilder();
            for (String word : paragraph.split(" ")) {
                String probe = current.length() == 0 ? word : current + " " + word;
                if (current.length() == 0 || Fonts.width(FontFamily.INTER, REASON_SIZE, probe) <= maxWidth) {
                    current.setLength(0);
                    current.append(probe);
                } else {
                    out.add(current.toString());
                    current.setLength(0);
                    current.append(word);
                }
            }
            out.add(current.toString());
        }
        lines = out;
    }
}
